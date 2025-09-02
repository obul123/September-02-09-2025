package com.projectOne.projectOne.config;

import java.time.Duration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;

@Configuration
public class CacheMaganerConfig {
	
	@Bean
	public RedisCacheManager cacheManager(RedisConnectionFactory connectionFactory)
	{
		RedisCacheConfiguration configuration = 
				RedisCacheConfiguration.defaultCacheConfig();
		configuration.entryTtl(Duration.ofHours(1));
		configuration.disableCachingNullValues();
		
		return RedisCacheManager.builder(connectionFactory).cacheDefaults(configuration).build();
		
		
	}
	
	

}
