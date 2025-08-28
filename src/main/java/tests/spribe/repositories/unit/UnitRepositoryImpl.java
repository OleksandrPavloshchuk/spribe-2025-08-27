package tests.spribe.repositories.unit;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import tests.spribe.services.unit.AddUnitRequest;
import tests.spribe.services.unit.AddUnitResponse;
import tests.spribe.services.unit.SelectUnitsRequest;
import tests.spribe.services.unit.SelectUnitsResponse;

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
