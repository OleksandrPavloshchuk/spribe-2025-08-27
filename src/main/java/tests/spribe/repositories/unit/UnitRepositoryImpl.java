package tests.spribe.repositories.unit;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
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

    private final JdbcTemplate jdbcTemplate;
    private final PlatformTransactionManager transactionManager;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    @Override
    public AddUnitResponse addUnit(AddUnitRequest addUnitRequest) {
        final TransactionDefinition transactionDefinition = new DefaultTransactionDefinition();
        final TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            jdbcTemplate.update("INSERT INTO units(name, description, floor, rooms_count, unittype, price) VALUES (?,?,?,?,?,?)",
                    addUnitRequest.getName(),
                    addUnitRequest.getDescription(),
                    addUnitRequest.getFloor(),
                    addUnitRequest.getRoomsCount(),
                    addUnitRequest.getType(),
                    addUnitRequest.getPrice()
            );
            transactionManager.commit(transactionStatus);
            return createAddBookingResponse(addUnitRequest);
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
    public SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest) {
        // Set correct value for price to:
        amendPriceTo(selectUnitsRequest);
        final Integer totalCount = getCountFreeUnits(selectUnitsRequest);
        final SelectUnitsResponse result = new SelectUnitsResponse();
        result.setTotalCount(totalCount);
        result.setUnits(totalCount == 0 ? Collections.emptyList() : retrieveFreeUnitsPage(selectUnitsRequest));
        return result;
    }

    private void amendPriceTo(SelectUnitsRequest selectUnitsRequest) {
        if (selectUnitsRequest.getPriceTo() == null) {
            // Set big price
            selectUnitsRequest.setPriceTo(BigDecimal.valueOf(1000000L));
        }
    }

    private Integer getCountFreeUnits(SelectUnitsRequest selectUnitsRequest) {
        final String sql = "SELECT count(1) FROM units u "
                + createCondition(selectUnitsRequest);
        return namedParameterJdbcTemplate.queryForObject(sql,
                getNamedParamsForFreeUnitsSelect(selectUnitsRequest),
                Integer.class);
    }

    private List<SelectUnitsResponseItem> retrieveFreeUnitsPage(SelectUnitsRequest selectUnitsRequest) {
        // TODO concatenation of SQL may not be allowed by some checking systems
        // because of fear of SQL injection.
        String sql = "SELECT name, description, floor, rooms_count, price, unittype FROM units u "
                + createCondition(selectUnitsRequest);
        if (selectUnitsRequest.isSort()) {
            sql += " ORDER BY ";
            sql += selectUnitsRequest.getSortableField();
            sql += " ";
            sql += selectUnitsRequest.getSortOrder();
        }

        sql += " OFFSET :offset LIMIT :limit";

        final Map<String, Object> params = getNamedParamsForFreeUnitsSelect(selectUnitsRequest);
        params.put("offset", selectUnitsRequest.getOffset());
        params.put("limit", selectUnitsRequest.getLimit());

        return namedParameterJdbcTemplate.query(sql,
                params,
                (resultSet, rowNum) -> createSelectUnitsResponseItem(resultSet)
        );
    }

    private Map<String, Object> getNamedParamsForFreeUnitsSelect(SelectUnitsRequest selectUnitsRequest) {
        final Map<String, Object> result = new HashMap<>();
        result.put("unittypes", getUnitTypes(selectUnitsRequest));
        result.put("priceFrom", selectUnitsRequest.getPriceFrom());
        if (selectUnitsRequest.getPriceTo() != null) {
            result.put("priceTo", selectUnitsRequest.getPriceTo());
        }
        if (selectUnitsRequest.getDateFrom() != null) {
            result.put("dateFrom", selectUnitsRequest.getDateFrom());
        }
        if (selectUnitsRequest.getDateTo() != null) {
            result.put("dateTo", selectUnitsRequest.getDateTo());
        }
        return result;
    }

    private Set<String> getUnitTypes(SelectUnitsRequest selectUnitsRequest) {
        final Stream<String> types = selectUnitsRequest.getUnitTypes().isEmpty()
                ? Stream.of(DEFAULT_TYPES)
                : selectUnitsRequest.getUnitTypes().stream();
        return types.collect(Collectors.toUnmodifiableSet());
    }

    private String createCondition(SelectUnitsRequest selectUnitsRequest) {
        final StringBuilder result = new StringBuilder();
        result.append("WHERE unittype in (:unittypes) ");
        result.append(" AND price > :priceFrom ");
        if (selectUnitsRequest.getPriceTo() != null) {
            result.append(" AND price < :priceTo ");
        }
        result.append(" AND NOT EXISTS ( SELECT 1 FROM bookings b WHERE b.unitname=u.name ");
        if (selectUnitsRequest.getDateFrom() != null) {
            result.append(" AND b.ended > :dateFrom ");
        }
        if (selectUnitsRequest.getDateTo() != null) {
            result.append(" AND b.started < :dateTo ");
        }
        result.append(" ) ");
        return result.toString();
    }

    private AddUnitResponse createAddBookingResponse(AddUnitRequest addUnitRequest) {
        final AddUnitResponse result = new AddUnitResponse();
        result.setName(addUnitRequest.getName());
        result.setDescription(addUnitRequest.getDescription());
        result.setFloor(addUnitRequest.getFloor());
        result.setRoomsCount(addUnitRequest.getRoomsCount());
        result.setType(addUnitRequest.getType());
        result.setPrice(addUnitRequest.getPrice());
        return result;
    }

    private SelectUnitsResponseItem createSelectUnitsResponseItem(ResultSet resultSet) {
        try {
            final SelectUnitsResponseItem result = new SelectUnitsResponseItem();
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
