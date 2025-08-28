package tests.spribe.services.unit;

import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

@Service
@AllArgsConstructor
public class UnitServiceImpl implements UnitService {

    private final JdbcTemplate jdbcTemplate;
    private final PlatformTransactionManager transactionManager;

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
            return createResponse(addUnitRequest);
        } catch (Exception ex) {
            transactionManager.rollback(transactionStatus);
            throw ex;
        }
    }

    @Override
    public SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest) {
        // TODO
        return new SelectUnitsResponse();
    }

    private AddUnitResponse createResponse(AddUnitRequest addUnitRequest) {
        final AddUnitResponse result = new AddUnitResponse();
        result.setName(addUnitRequest.getName());
        result.setDescription(addUnitRequest.getDescription());
        result.setFloor(addUnitRequest.getFloor());
        result.setRoomsCount(addUnitRequest.getRoomsCount());
        result.setType(addUnitRequest.getType());
        result.setPrice(addUnitRequest.getPrice());
        return result;
    }
}

/*
    public List<String> findAllNames() {
        return jdbc.query(
                "SELECT name FROM users",
                (rs, rowNum) -> rs.getString("name")
        );
    }

NamedParameterJdbcTemplate namedTemplate = new NamedParameterJdbcTemplate(jdbcTemplate);

List<Long> ids = List.of(1L, 2L, 3L);

String sql = "SELECT * FROM users WHERE id IN (:ids)";

List<User> users = namedTemplate.query(
    sql,
    Map.of("ids", ids),
    new BeanPropertyRowMapper<>(User.class)
);

 */