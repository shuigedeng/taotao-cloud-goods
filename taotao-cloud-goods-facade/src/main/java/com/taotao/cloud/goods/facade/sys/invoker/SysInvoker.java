package com.taotao.cloud.goods.facade.sys.invoker;

import com.taotao.boot.client.gateway.interceptor.LogInterceptor;
import com.taotao.boot.common.model.request.Request;
import com.taotao.boot.client.gateway.invoker.GatewayInvokeBuilder;
import com.taotao.boot.client.gateway.model.GatewayRequest;
import com.taotao.boot.client.gateway.model.GatewayResponse;
import com.taotao.boot.common.model.response.Response;
import com.taotao.cloud.goods.facade.sys.interceptor.RemoteCallExceptionInterceptor;
import com.taotao.cloud.goods.facade.sys.interceptor.SysInterceptor;
import com.taotao.cloud.sys.api.internal.dto.query.DictApiQuery;
import com.taotao.cloud.sys.api.internal.dto.response.DictApiResponse;
import com.taotao.cloud.sys.api.internal.query.DictQueryApi;
import com.taotao.cloud.sys.api.rpc.dto.query.DictRpcQuery;
import com.taotao.cloud.sys.api.rpc.dto.response.DictRpcResponse;
import com.taotao.cloud.sys.api.rpc.query.DictQueryRpcService;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Component;

/**
 * SysInvoker
 *
 * @author shuigedeng
 * @version 2026.04
 * @since 2025-12-19 09:30:45
 */
@Component
@RequiredArgsConstructor
public class SysInvoker {

    private final DictQueryApi dictQueryApi;

    @DubboReference
    private final DictQueryRpcService dictQueryRpcService;

    public GatewayResponse<DictApiResponse> queryByCode(GatewayRequest<Request<DictApiQuery>> gatewayRequest ) {
        return new GatewayInvokeBuilder<Request<DictApiQuery>, DictApiResponse>()
                .description("sys系统-字典信息查询")
                .gatewayRouter(dictQueryApi::query)
                .addLast(RemoteCallExceptionInterceptor.getInstance())
                .addLast(SysInterceptor.getInstance())
                .build()
                .invoke(gatewayRequest);
    }

	public GatewayResponse<DictRpcResponse> query(GatewayRequest<Request<DictRpcQuery>> gatewayRequest ) {
		return new GatewayInvokeBuilder<Request<DictRpcQuery>, DictRpcResponse>()
			.description("sys系统-字典信息查询")
			.gatewayRouter(dictQueryRpcService::query)
			.addLast(RemoteCallExceptionInterceptor.getInstance())
			.addLast(SysInterceptor.getInstance())
			.build()
			.invoke(gatewayRequest);
	}
}
