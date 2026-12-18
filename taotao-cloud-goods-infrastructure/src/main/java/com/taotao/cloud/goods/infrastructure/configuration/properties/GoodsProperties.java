package com.taotao.cloud.goods.infrastructure.configuration.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * GoodsProperties
 *
 * @author shuigedeng
 * @version 2026.04
 * @since 2025-12-19 09:30:45
 */
@Data
@Configuration(proxyBeanMethods = false)
@ConfigurationProperties(prefix = "taotao.cloud.goods")
@EnableConfigurationProperties({
	GoodsProperties.class,
})
public class GoodsProperties {

	private String no;
}
