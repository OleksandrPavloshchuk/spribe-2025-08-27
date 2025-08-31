package tests.spribe.repositories.unit;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import tests.spribe.dto.unit.*;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Repository
@RequiredArgsConstructor
public class UnitRepositoryImpl implements UnitRepository {

    private final String[] DEFAULT_TYPES = {
            "APARTMENTS", "HOME", "FLAT"
    };

    private final PlatformTransactionManager transactionManager;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    @Override
    public AddUnitResponse addUnit(AddUnitRequest addUnitRequest) {
        final TransactionDefinition transactionDefinition = new DefaultTransactionDefinition();
        final TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            namedParameterJdbcTemplate.update("INSERT INTO units(name, description, floor, rooms_count, unittype, price) " +
                            "VALUES (:name,:description,:floor,:rooms_count,:unittype,:price)",
                    new MapSqlParameterSource()
                            .addValue("name", addUnitRequest.getName())
                            .addValue("description", addUnitRequest.getDescription())
                            .addValue("floor", addUnitRequest.getFloor())
                            .addValue("rooms_count", addUnitRequest.getRoomsCount())
                            .addValue("type", addUnitRequest.getType())
                            .addValue("price", addUnitRequest.getPrice())
            );
            transactionManager.commit(transactionStatus);
            return createAddUnitResponse(addUnitRequest);
        } catch (Exception ex) {
            transactionManager.rollback(transactionStatus);
            throw ex;
        }
    }

    @Override
    public BigDecimal getUnitPrice(String name) {
        return namedParameterJdbcTemplate.queryForObject("SELECT price FROM units WHERE name = :name",
                Map.of("name", name),
                BigDecimal.class);
    }

    @Override
    public SelectFreeUnitsResponse selectFreeUnits(SelectFreeUnitsRequest selectFreeUnitsRequest) {
        // Set correct value for price to:
        amendPriceTo(selectFreeUnitsRequest);
        final Integer totalCount = getCountFreeUnits(selectFreeUnitsRequest);
        final SelectFreeUnitsResponse result = new SelectFreeUnitsResponse();
        result.setTotalCount(totalCount);
        result.setUnits(totalCount == 0 ? Collections.emptyList() : retrieveFreeUnitsPage(selectFreeUnitsRequest));
        return result;
    }

    private void amendPriceTo(SelectFreeUnitsRequest selectFreeUnitsRequest) {
        if (selectFreeUnitsRequest.getPriceTo() == null) {
            // Set big price instead of 0 after the JSON deserialization
            selectFreeUnitsRequest.setPriceTo(BigDecimal.valueOf(1000000L));
        }
    }

    private Integer getCountFreeUnits(SelectFreeUnitsRequest selectFreeUnitsRequest) {
        final String sql = "SELECT count(1) FROM units u "
                + createCondition(selectFreeUnitsRequest);
        return namedParameterJdbcTemplate.queryForObject(sql,
                getNamedParamsForFreeUnitsSelect(selectFreeUnitsRequest),
                Integer.class);
    }

    private List<SelectFreeUnitsResponseItem> retrieveFreeUnitsPage(SelectFreeUnitsRequest selectFreeUnitsRequest) {
        // TODO concatenation of SQL may not be allowed by some checking systems
        // because of fear of SQL injection.
        String sql = "SELECT name, description, floor, rooms_count, price, unittype FROM units u "
                + createCondition(selectFreeUnitsRequest);
        if (selectFreeUnitsRequest.isSort()) {
            sql += " ORDER BY ";
            sql += selectFreeUnitsRequest.getSortableField();
            sql += " ";
            sql += selectFreeUnitsRequest.getSortOrder();
        }

        sql += " OFFSET :offset LIMIT :limit";

        final Map<String, Object> params = getNamedParamsForFreeUnitsSelect(selectFreeUnitsRequest);
        params.put("offset", selectFreeUnitsRequest.getOffset());
        params.put("limit", selectFreeUnitsRequest.getLimit());

        return namedParameterJdbcTemplate.query(sql,
                params,
                (resultSet, rowNum) -> createSelectFreeUnitsResponseItem(resultSet)
        );
    }

    private Map<String, Object> getNamedParamsForFreeUnitsSelect(SelectFreeUnitsRequest selectFreeUnitsRequest) {
        final Map<String, Object> result = new HashMap<>();
        result.put("unittypes", getUnitTypes(selectFreeUnitsRequest));
        result.put("priceFrom", selectFreeUnitsRequest.getPriceFrom());
        if (selectFreeUnitsRequest.getPriceTo() != null) {
            result.put("priceTo", selectFreeUnitsRequest.getPriceTo());
        }
        if (selectFreeUnitsRequest.getDateFrom() != null) {
            result.put("dateFrom", selectFreeUnitsRequest.getDateFrom());
        }
        if (selectFreeUnitsRequest.getDateTo() != null) {
            result.put("dateTo", selectFreeUnitsRequest.getDateTo());
        }
        return result;
    }

    private Set<String> getUnitTypes(SelectFreeUnitsRequest selectFreeUnitsRequest) {
        final Stream<String> types = selectFreeUnitsRequest.getUnitTypes().isEmpty()
                ? Stream.of(DEFAULT_TYPES)
                : selectFreeUnitsRequest.getUnitTypes().stream();
        return types.collect(Collectors.toUnmodifiableSet());
    }

    private String createCondition(SelectFreeUnitsRequest selectFreeUnitsRequest) {
        final StringBuilder result = new StringBuilder();
        result.append("WHERE unittype in (:unittypes) ");
        result.append(" AND price > :priceFrom ");
        if (selectFreeUnitsRequest.getPriceTo() != null) {
            result.append(" AND price < :priceTo ");
        }
        result.append(" AND NOT EXISTS ( SELECT 1 FROM bookings b WHERE b.unitname=u.name ");
        if (selectFreeUnitsRequest.getDateFrom() != null) {
            result.append(" AND b.ended > :dateFrom ");
        }
        if (selectFreeUnitsRequest.getDateTo() != null) {
            result.append(" AND b.started < :dateTo ");
        }
        result.append(" ) ");
        return result.toString();
    }

    private AddUnitResponse createAddUnitResponse(AddUnitRequest addUnitRequest) {
        final AddUnitResponse result = new AddUnitResponse();
        result.setName(addUnitRequest.getName());
        result.setDescription(addUnitRequest.getDescription());
        result.setFloor(addUnitRequest.getFloor());
        result.setRoomsCount(addUnitRequest.getRoomsCount());
        result.setType(addUnitRequest.getType());
        result.setPrice(addUnitRequest.getPrice());
        return result;
    }

    private SelectFreeUnitsResponseItem createSelectFreeUnitsResponseItem(ResultSet resultSet) {
        try {
            final SelectFreeUnitsResponseItem result = new SelectFreeUnitsResponseItem();
            result.setName(resultSet.getString("name"));
            result.setDescription(resultSet.getString("description"));
            result.setFloor(resultSet.getInt("floor"));
            result.setRoomsCount(resultSet.getInt("rooms_count"));
            result.setPrice(resultSet.getBigDecimal("price"));
            result.setType(resultSet.getString("type"));
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
