package com.taotao.cloud.goods.facade.sys.invoker;

import com.taotao.boot.common.model.request.Request;
import com.taotao.boot.client.gateway.invoker.GatewayInvokeBuilder;
import com.taotao.boot.client.gateway.model.GatewayRequest;
import com.taotao.boot.client.gateway.model.GatewayResponse;
import com.taotao.cloud.goods.facade.sys.interceptor.RemoteCallExceptionInterceptor;
import com.taotao.cloud.goods.facade.sys.interceptor.SysInterceptor;
import com.taotao.cloud.sys.api.grpc.DictQueryGrpcServiceGrpc;
import com.taotao.cloud.sys.api.grpc.dto.query.DictGrpcQuery;
import com.taotao.cloud.sys.api.grpc.dto.response.DictGrpcResponse;
import com.taotao.cloud.sys.api.internal.dto.query.DictApiQuery;
import com.taotao.cloud.sys.api.internal.dto.response.DictApiResponse;
import com.taotao.cloud.sys.api.internal.query.DictQueryApi;
import com.taotao.cloud.sys.api.rpc.dto.query.DictRpcQuery;
import com.taotao.cloud.sys.api.rpc.dto.response.DictRpcResponse;
import com.taotao.cloud.sys.api.rpc.query.DictQueryRpcService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Component;

/**
 * SysInvoker
 *
 * @author shuigedeng
 * @version 2026.04
 * @since 2025-12-19 09:30:45
 */
@Getter
@Setter
@Component
@RequiredArgsConstructor
public class SysInvoker {

    private final DictQueryApi dictQueryApi;

    private final DictQueryGrpcServiceGrpc.DictQueryGrpcServiceBlockingStub dictQueryGrpcServiceBlockingStub;

    @DubboReference(group = "taotao-cloud-sys", version = "${dubbo.consumer.version}", check = false )
    private DictQueryRpcService dictQueryRpcService;

    public GatewayResponse<DictApiResponse> queryWithApi(GatewayRequest<Request<DictApiQuery>> gatewayRequest ) {
        return new GatewayInvokeBuilder<Request<DictApiQuery>, DictApiResponse>()
                .description("sys系统-字典信息查询")
                .gatewayRouter(dictQueryApi::query)
                .addLast(RemoteCallExceptionInterceptor.getInstance())
                .addLast(SysInterceptor.getInstance())
                .build()
                .invoke(gatewayRequest);
    }

	public GatewayResponse<DictRpcResponse> queryWithRpc(GatewayRequest<Request<DictRpcQuery>> gatewayRequest ) {
		com.taotao.cloud.sys.api.grpc.dto.query.DictGrpcQuery request = DictGrpcQuery.newBuilder().setCode("1123").build();
		DictGrpcResponse dictGrpcResponse = dictQueryGrpcServiceBlockingStub.queryByCode(request);
		return new GatewayInvokeBuilder<Request<DictRpcQuery>, DictRpcResponse>()
			.description("sys系统-字典信息查询")
			.gatewayRouter(dictQueryRpcService::query)
			.addLast(RemoteCallExceptionInterceptor.getInstance())
			.addLast(SysInterceptor.getInstance())
			.build()
			.invoke(gatewayRequest);
	}

	public GatewayResponse<DictGrpcResponse> queryWithGrpc(GatewayRequest<DictGrpcQuery> gatewayRequest ) {
		return new GatewayInvokeBuilder<DictGrpcQuery, DictGrpcResponse>()
			.description("sys系统-字典信息查询")
			.gatewayRouter(dictQueryGrpcServiceBlockingStub::queryByCode)
			.addLast(RemoteCallExceptionInterceptor.getInstance())
			.addLast(SysInterceptor.getInstance())
			.build()
			.invoke(gatewayRequest);
	}
}
