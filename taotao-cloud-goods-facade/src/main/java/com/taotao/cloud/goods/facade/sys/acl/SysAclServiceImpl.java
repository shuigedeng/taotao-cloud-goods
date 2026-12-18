/*
 * Copyright (c) 2020-2030, Shuigedeng (981376577@qq.com & https://blog.taotaocloud.top/).
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.taotao.cloud.goods.facade.sys.acl;

import cn.hutool.core.thread.AsyncUtil;
import com.taotao.boot.client.gateway.service.GatewayRemoteCallBaseService;
import com.taotao.boot.common.model.request.Request;
import com.taotao.boot.ddd.acl.AclBaseService;
import com.taotao.boot.client.gateway.model.GatewayResponse;
import com.taotao.cloud.goods.application.acl.sys.dto.req.DictAclRequest;
import com.taotao.cloud.goods.application.acl.sys.dto.res.DictAclResponse;
import com.taotao.cloud.goods.application.acl.sys.service.SysAclService;
import com.taotao.cloud.goods.facade.sys.assembler.SysFacadeAssembler;
import com.taotao.cloud.goods.facade.sys.invoker.SysInvoker;
import com.taotao.cloud.sys.api.grpc.dto.query.DictGrpcQuery;
import com.taotao.cloud.sys.api.grpc.dto.response.DictGrpcResponse;
import com.taotao.cloud.sys.api.internal.dto.query.DictApiQuery;
import com.taotao.cloud.sys.api.internal.dto.query.DictApiQueryBuilder;
import com.taotao.cloud.sys.api.internal.dto.response.DictApiResponse;
import com.taotao.cloud.sys.api.rpc.dto.query.DictRpcQuery;
import com.taotao.cloud.sys.api.rpc.dto.response.DictRpcResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * SysAclServiceImpl
 *
 * @author shuigedeng
 * @version 2026.04
 * @since 2025-12-19 09:30:45
 */
@Service
@RequiredArgsConstructor
public class SysAclServiceImpl extends AclBaseService implements SysAclService, GatewayRemoteCallBaseService {

	private final SysFacadeAssembler facadeAssembler;
	private final SysInvoker sysInvoker;

	@Override
	public DictAclResponse queryByCode(DictAclRequest dictAclRequest) {

//		Request<DictApiQuery> request = Request.from(facadeAssembler.toQuery(dictAclReq));
//		request.setBizNo("1111");
//		request.setOrderNo("1111");
//
//		GatewayResponse<DictApiResponse> response = sysInvoker.queryByCode(makeRequest(request));
		dictAclRequest.setCode("1111");

		Request<DictRpcQuery> request = Request.from(facadeAssembler.toRpcQuery(dictAclRequest));
		request.setBizNo("1111");
		request.setOrderNo("1111");

		Request<DictApiQuery> apiRequest = Request.from(DictApiQueryBuilder.builder().code("123").build());
		apiRequest.setBizNo("1111");
		apiRequest.setOrderNo("1111");
		GatewayResponse<DictApiResponse> dictApiResponse = sysInvoker.queryWithApi(makeRequest(apiRequest));

		DictGrpcQuery grpcRequest = DictGrpcQuery.newBuilder().setCode("123").build();
		GatewayResponse<DictGrpcResponse> dictGrpcResponse = sysInvoker.queryWithGrpc(makeRequest(grpcRequest));

		GatewayResponse<DictRpcResponse> response = sysInvoker.queryWithRpc(makeRequest(request));

		DictRpcResponse result = this.getResult(response);

//		CompletableFuture<GatewayResponse<DictApiResponse>> f1 = CompletableFuture.supplyAsync(
//				() -> sysInvoker.queryWithApi(makeRequest(apiRequest))
//			)
//			.orTimeout(5000, TimeUnit.MILLISECONDS)
//			.exceptionally(ex -> new GatewayResponse<>());
//
//		AsyncUtil.waitAll(f1);
//
//		GatewayResponse<DictApiResponse> join = f1.join();

		return facadeAssembler.toRes(result);
	}
}
