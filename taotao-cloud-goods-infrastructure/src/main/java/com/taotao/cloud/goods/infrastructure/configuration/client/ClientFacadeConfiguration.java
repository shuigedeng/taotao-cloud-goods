package com.taotao.cloud.goods.infrastructure.configuration.client;

import com.taotao.boot.web.httpexchange.interceptor.LogClientHttpRequestInterceptor;
import com.taotao.boot.web.httpexchange.ServiceCallException;
import com.taotao.boot.web.httpexchange.interceptor.TraceClientHttpRequestInterceptor;
import io.opentelemetry.api.OpenTelemetry;
import org.springframework.boot.restclient.RestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.core.type.AnnotationMetadata;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;
import org.springframework.web.service.registry.AbstractHttpServiceRegistrar;

import java.util.Set;

/**
 * HTTP Exchange 客户端配置类
 * <p>
 * 配置微服务间的 HTTP 声明式客户端，用于服务间调用
 * </p>
 *
 * @author shuigedeng
 * @version 2022.05
 * @since 2026/1/10
 */
@Configuration(proxyBeanMethods = false)
@Import(ClientFacadeConfiguration.SysServiceRegistrar.class)
public class ClientFacadeConfiguration {


	public static final String SYS_GROUP = "taotao-cloud-sys";
	public static final String STACKOVERFLOW_GROUP = "stackoverflow";
	public static final String GITHUB_GROUP = "github";

	public static class SysServiceRegistrar extends AbstractHttpServiceRegistrar {

		@Override
		protected void registerHttpServices(GroupRegistry registry, AnnotationMetadata importingClassMetadata) {
			Set<String> annotationTypes = importingClassMetadata.getAnnotationTypes();

			registry
				.forGroup(SYS_GROUP)
				.detectInBasePackages("com.taotao.cloud.sys.api.internal");

			registry
				.forGroup(STACKOVERFLOW_GROUP)
				.detectInBasePackages("com.taotao.cloud.goods.facade.stackoverflow");

			registry
				.forGroup(GITHUB_GROUP)
				.detectInBasePackages("com.taotao.cloud.goods.facade.github");
		}
	}


	/**
	 * restClientCustomizer 方法
	 *
	 * @return RestClientCustomizer
	 * @since 2022.03
	 */
	@Bean
	public RestClientCustomizer restClientCustomizer() {
		return new RestClientCustomizer() {
			@Override
			public void customize(RestClient.Builder restClientBuilder) {

			}
		};
	}


	/**
	 * sysGroupConfigurer 方法
	 *
	 * @param openTelemetry openTelemetry
	 * @return RestClientHttpServiceGroupConfigurer
	 * @since 2022.03
	 */
	@Bean
	public RestClientHttpServiceGroupConfigurer sysGroupConfigurer(OpenTelemetry openTelemetry) {
		return groups -> {

			// 1. 为所有组应用通用配置
			//groups.forEachClient((group, builder) -> {
			//	builder
			//		.defaultHeader("X-Request-ID", () -> UUID.randomUUID().toString())
			//		.defaultHeader("User-Agent", "HttpServiceGroupsDemo/1.0")
			//		.requestInterceptors(interceptors -> {
			//			interceptors.add(new LoggingInterceptor());
			//			interceptors.add(new MetricsInterceptor());
			//			interceptors.add(new TracingInterceptor());
			//		});
			//});

			groups
				.filterByName(SYS_GROUP)
				.forEachClient((group, builder) -> {
					String name = group.name();

					builder
						//.baseUrl("lb://taotao-cloud-sys")
						.baseUrl("http://127.0.0.1:33331")
						//.defaultHeader("Authorization", "Bearer 1111")
						.requestInterceptor(new TraceClientHttpRequestInterceptor(openTelemetry))
						.requestInterceptor(new LogClientHttpRequestInterceptor())
						.defaultStatusHandler(HttpStatusCode::isError, (request, response) -> {
							// 自定义错误处理
							String errorBody = new String(response.getBody().readAllBytes());
							throw new ServiceCallException("调用服务失败: " + response.getStatusCode() + " - " + errorBody);
						})
						.build();
				});

		};
	}


	/**
	 * githubGroupConfigurer 方法
	 *
	 * @return RestClientHttpServiceGroupConfigurer
	 * @since 2022.03
	 */
	@Bean
	public RestClientHttpServiceGroupConfigurer githubGroupConfigurer() {
		return groups -> {
			groups
				.filterByName(GITHUB_GROUP)
				.forEachClient((group, builder) -> {
					String name = group.name();

					builder
						//.baseUrl("lb://taotao-cloud-sys")
						.requestInterceptor(new LogClientHttpRequestInterceptor())
						.defaultStatusHandler(HttpStatusCode::isError, (request, response) -> {
							// 自定义错误处理
							String errorBody = new String(response.getBody().readAllBytes());
							throw new ServiceCallException(
								"调用服务失败: " + response.getStatusCode() + " - " + errorBody
							);
						})
						.build();
				});

		};
	}


	/**
	 * stackoverflowGroupConfigurer 方法
	 *
	 * @return RestClientHttpServiceGroupConfigurer
	 * @since 2022.03
	 */
	@Bean
	public RestClientHttpServiceGroupConfigurer stackoverflowGroupConfigurer() {
		return groups -> {
			groups
				.filterByName(STACKOVERFLOW_GROUP)
				.forEachClient((group, builder) -> {
					String name = group.name();

					builder
						//.baseUrl("lb://taotao-cloud-sys")
						//.defaultHeader("Authorization", "Bearer 1111")
						.requestInterceptor(new LogClientHttpRequestInterceptor())
						.defaultStatusHandler(HttpStatusCode::isError, (request, response) -> {
							// 自定义错误处理
							String errorBody = new String(response.getBody().readAllBytes());
							throw new ServiceCallException(
								"调用服务失败: " + response.getStatusCode() + " - " + errorBody
							);
						})
						.build();
				});

		};
	}

}
