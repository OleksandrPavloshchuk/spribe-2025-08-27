package tests.spribe.configuration;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.RedisSerializer;
import tests.spribe.services.booking.BookingTimeToLiveProvider;

import java.time.Duration;

@Configuration
@RequiredArgsConstructor
public class RedisConfiguration {

    private final BookingTimeToLiveProvider bookingTimeToLiveProvider;

    @Value("${app.obsolete-booking-remove-schedule}")
    private String cronSchedule;

    @Bean
    public RedisCacheConfiguration cacheConfiguration() {
        final long ttlMins = bookingTimeToLiveProvider.extractMinutesFromCronSchedule();
        // TODO This causes to auto remove both paid and non-paid bookings.
        // Some more sophisticated logic may be useful here.
        return RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(ttlMins));
    }

    /**
     * Serialize into JSON format
     * @param factory
     * @return
     */
    @Bean
    public RedisCacheManager cacheManager(RedisConnectionFactory factory) {
        final RedisSerializer<Object> serializer = new GenericJackson2JsonRedisSerializer();
        final RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig()
                .serializeValuesWith(
                        RedisSerializationContext.SerializationPair.fromSerializer(serializer)
                );
        return RedisCacheManager.builder(factory)
                .cacheDefaults(config)
                .build();
    }
}
