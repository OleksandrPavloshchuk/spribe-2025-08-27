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
import tests.spribe.services.unit.UnitType;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class UnitRepositoryImpl implements UnitRepository {

    private final JdbcTemplate jdbcTemplate;
    private final PlatformTransactionManager transactionManager;
    private final NamedParameterJdbcTemplate namedParamTemplate;

    @Override
    public AddUnitResponse addUnit(AddUnitRequest addUnitRequest) {
        final TransactionDefinition transactionDefinition = new DefaultTransactionDefinition();
        final TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            jdbcTemplate.update("INSERT INTO units(name, description, floor, rooms_count, type, price) VALUES (?,?,?,?,?,?)",
                    addUnitRequest.getName(),
                    addUnitRequest.getDescription(),
                    addUnitRequest.getFloor(),
                    addUnitRequest.getRoomsCount(),
                    addUnitRequest.getType().name(),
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
    public SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest) {
        final SelectUnitsResponse result = new SelectUnitsResponse();

        final String sql = "SELECT name, description, floor, rooms_count, price, type FROM units "
                + " WHERE type in (:type) "
                + " AND (:priceFrom IS NULL OR price > :priceFrom) "
                + " AND (:priceTo IS NULL OR price < :priceTo) "
                + " AND NOT EXISTS ( "
                + " SELECT 1 FROM bookings b "
                + " WHERE b.unitname = u.name "
                + " AND (:dateFrom IS NULL OR b.ended > :dateFrom) "
                + " AND (:dateTo IS NULL OR b.started < :dateTo) "
                + " )";
        result.setUnits(namedParamTemplate.query(sql,
                Map.of(
                        "type", getUnitTypes(selectUnitsRequest),
                        "priceFrom", selectUnitsRequest.getPriceFrom(),
                        "priceTo", selectUnitsRequest.getPriceTo(),
                        "dateFrom", selectUnitsRequest.getDateFrom(),
                        "dateTo", selectUnitsRequest.getDateTo()
                ),
                (resultSet, rowNum) -> createSelectUnitsResponseItem(resultSet)
        ));
        return result;
    }

    @Override
    public BigDecimal getUnitPrice(String name) {
        final String sql = "SELECT price FROM units WHERE name = :name";
        return namedParamTemplate.queryForObject(sql,
                Map.of("name", name),
                BigDecimal.class);
    }

    private Set<UnitType> getUnitTypes(SelectUnitsRequest selectUnitsRequest) {
        return selectUnitsRequest.getUnitTypes().isEmpty()
                ? Arrays.stream(UnitType.values()).collect(Collectors.toSet())
                : selectUnitsRequest.getUnitTypes();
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
            result.setType(UnitType.valueOf(resultSet.getString("type")));
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
