package tests.spribe.repositories.booking;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.OverrideAutoConfiguration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import tests.spribe.dto.booking.AddBookingRequest;

import java.time.Instant;
import java.util.Date;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;

/**
 * This unit test does not cover logic in SQL. We need to implement integration test with test container
 * and PostgreSQL with it, because I use custom SQL.
 *
 * TODO create testing of rollbacks.
 * TODO use this class as sample for tests of another repositories.
 */
@ExtendWith(MockitoExtension.class)
@OverrideAutoConfiguration(enabled = false)
public class BookingRepositoryImplUnitTest {

    @Mock
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    // Do not remove this, because it's necessary for NamedParameterJdbcTemplate
    @Mock
    private JdbcTemplate jdbcTemplate;
    @Mock
    private PlatformTransactionManager transactionManager;

    @Test
    public void getBooking() {
        // I do not use autowiring, because application context is not complete here
        final BookingRepositoryImpl bookingRepository = new BookingRepositoryImpl(namedParameterJdbcTemplate, transactionManager);
        bookingRepository.getBooking(-451L);
        final ArgumentCaptor<Map<String,Object>> captor = ArgumentCaptor.forClass(Map.class);
        verify(namedParameterJdbcTemplate).query(any(), captor.capture(), any(RowMapper.class));
        final Map<?, ?> map = captor.getValue();
        Assertions.assertEquals(-451L, map.get("id"));
    }

    @Test
    public void isUnitAvailable() {
        final BookingRepositoryImpl bookingRepository = new BookingRepositoryImpl(namedParameterJdbcTemplate, transactionManager);
        doReturn(0 ).when(namedParameterJdbcTemplate).queryForObject(any(), any(Map.class), any(Class.class));
        final AddBookingRequest  addBookingRequest = new AddBookingRequest();
        addBookingRequest.setUnitName("unit - 1");
        addBookingRequest.setStarted(Date.from(Instant.parse("2025-04-01T01:00:00Z")));
        addBookingRequest.setEnded(Date.from(Instant.parse("2025-05-01T07:00:00Z")));
        Assertions.assertTrue(bookingRepository.isUnitAvailable(addBookingRequest));
        final ArgumentCaptor<Map<String,Object>> captor = ArgumentCaptor.forClass(Map.class);
        verify(namedParameterJdbcTemplate).queryForObject(any(), captor.capture(), any(Class.class));
        final Map<?, ?> map = captor.getValue();
        Assertions.assertEquals(addBookingRequest.getUnitName(), map.get("unitName"));
        Assertions.assertEquals(addBookingRequest.getStarted(), map.get("newStart"));
        Assertions.assertEquals(addBookingRequest.getEnded(), map.get("newEnd"));
    }

    @Test
    public void isUnitNotAvailable() {
        final BookingRepositoryImpl bookingRepository = new BookingRepositoryImpl(namedParameterJdbcTemplate, transactionManager);
        doReturn(3 ).when(namedParameterJdbcTemplate).queryForObject(any(), any(Map.class), any(Class.class));
        final AddBookingRequest  addBookingRequest = new AddBookingRequest();
        addBookingRequest.setUnitName("unit - 1");
        addBookingRequest.setStarted(Date.from(Instant.parse("2025-04-01T01:00:00Z")));
        addBookingRequest.setEnded(Date.from(Instant.parse("2025-05-01T07:00:00Z")));
        Assertions.assertFalse(bookingRepository.isUnitAvailable(addBookingRequest));
    }

    @Test
    public void addBooking() {
        final AddBookingRequest  addBookingRequest = new AddBookingRequest();
        addBookingRequest.setUnitName("OLD");
        addBookingRequest.setUserName("me");
        addBookingRequest.setStarted(Date.from(Instant.parse("2027-04-02T01:00:00Z")));
        addBookingRequest.setEnded(Date.from(Instant.parse("2027-04-12T17:00:00Z")));

        final BookingRepositoryImpl bookingRepository = new BookingRepositoryImpl(namedParameterJdbcTemplate, transactionManager);
        bookingRepository.addBooking(addBookingRequest);

        final ArgumentCaptor<MapSqlParameterSource> captor = ArgumentCaptor.forClass(MapSqlParameterSource.class);
        verify(transactionManager).getTransaction(any());
        verify(transactionManager).commit(any());
        verify(namedParameterJdbcTemplate).queryForObject(any(), captor.capture(), any(Class.class));
        final MapSqlParameterSource expected = captor.getValue();
        Assertions.assertEquals(addBookingRequest.getUnitName(), expected.getValue("unitName"));
        Assertions.assertEquals(addBookingRequest.getStarted(), expected.getValue("started"));
        Assertions.assertEquals(addBookingRequest.getEnded(), expected.getValue("ended"));
        Assertions.assertEquals(addBookingRequest.getUserName(), expected.getValue("userName"));
    }

    @Test
    public void deleteBooking() {
        final BookingRepositoryImpl bookingRepository = new BookingRepositoryImpl(namedParameterJdbcTemplate, transactionManager);
        bookingRepository.deleteBooking(4096L);
        verify(transactionManager).getTransaction(any());
        verify(transactionManager).commit(any());
        final ArgumentCaptor<MapSqlParameterSource> captor = ArgumentCaptor.forClass(MapSqlParameterSource.class);
        verify(namedParameterJdbcTemplate).update(any(), captor.capture());
        Assertions.assertEquals(4096L, captor.getValue().getValue("id"));
    }

    @Test
    public void deleteObsoleteBookings() {
        final BookingRepositoryImpl bookingRepository = new BookingRepositoryImpl(namedParameterJdbcTemplate, transactionManager);
        bookingRepository.deleteObsoleteBookings(21);
        verify(transactionManager).getTransaction(any());
        verify(transactionManager).commit(any());
        final ArgumentCaptor<MapSqlParameterSource> captor = ArgumentCaptor.forClass(MapSqlParameterSource.class);
        verify(namedParameterJdbcTemplate).update(any(), captor.capture());
        final MapSqlParameterSource expected = captor.getValue();
        Assertions.assertEquals(21L, expected.getValue("minutes"));

    }

}
