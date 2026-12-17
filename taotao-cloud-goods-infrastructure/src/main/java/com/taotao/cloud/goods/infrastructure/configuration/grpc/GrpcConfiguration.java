package com.taotao.cloud.goods.infrastructure.configuration.grpc;

import org.springframework.context.annotation.Bean;
import org.springframework.grpc.client.GrpcChannelFactory;
import org.springframework.grpc.client.ImportGrpcClients;
import org.springframework.grpc.server.GlobalServerInterceptor;
import org.springframework.grpc.server.security.AuthenticationProcessInterceptor;
import org.springframework.grpc.server.security.GrpcSecurity;
import org.springframework.stereotype.Component;

/**
 * GrpcTest 类
 *
 * @author shuigedeng
 * @version 2022.05
 * @since 2026/1/9
 */
@Component
@ImportGrpcClients(basePackages = "com.taotao.cloud.sys.api.grpc",target = "sys")
@ImportGrpcClients(basePackages = "com.taotao.cloud.goods.api.grpc",target = "local")
public class GrpcConfiguration {
//	@Bean
//	DictGrpcServiceGrpc.DictGrpcServiceBlockingStub stub( GrpcChannelFactory channels) {
//		return DictGrpcServiceGrpc.newBlockingStub(channels.createChannel("local"));
//	}

	@Bean
	@GlobalServerInterceptor
	AuthenticationProcessInterceptor jwtSecurityFilterChain( GrpcSecurity grpc) throws Exception {
		return grpc
			.authorizeRequests(requests ->
				requests.allRequests().permitAll())
			.build();
	}
}
