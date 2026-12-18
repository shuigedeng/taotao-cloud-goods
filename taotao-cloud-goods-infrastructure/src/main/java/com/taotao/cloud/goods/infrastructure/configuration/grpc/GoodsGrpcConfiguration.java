package com.taotao.cloud.goods.infrastructure.configuration.grpc;

import org.springframework.context.annotation.Configuration;
import org.springframework.grpc.client.ImportGrpcClients;
import org.springframework.stereotype.Component;

/**
 * GrpcTest 类
 *
 * @author shuigedeng
 * @version 2022.05
 * @since 2026/1/9
 */
@Configuration(proxyBeanMethods = false)
@ImportGrpcClients(basePackages = "com.taotao.cloud.sys.api.grpc",target = "sys")
@ImportGrpcClients(basePackages = "com.taotao.cloud.goods.api.grpc",target = "local")
public class GoodsGrpcConfiguration {

//	@Bean
//	DictGrpcServiceGrpc.DictGrpcServiceBlockingStub stub( GrpcChannelFactory channels) {
//		return DictGrpcServiceGrpc.newBlockingStub(channels.createChannel("local"));
//	}

//	@Bean
//	@GlobalServerInterceptor
//	AuthenticationProcessInterceptor jwtSecurityFilterChain( GrpcSecurity grpc) throws Exception {
//		return grpc
//			.authorizeRequests(requests ->
//				requests.allRequests().permitAll())
//			.build();
//	}
}
