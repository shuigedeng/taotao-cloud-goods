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

import com.taotao.boot.client.gateway.model.GatewayRequest;
import com.taotao.boot.client.gateway.service.GatewayRemoteCallBaseService;
import com.taotao.boot.common.model.request.Request;
import com.taotao.boot.ddd.acl.AclBaseService;
import com.taotao.boot.client.gateway.model.GatewayResponse;
import com.taotao.cloud.goods.application.acl.sys.dto.req.DictAclReq;
import com.taotao.cloud.goods.application.acl.sys.dto.res.DictAclRes;
import com.taotao.cloud.goods.application.acl.sys.service.SysAclService;
import com.taotao.cloud.goods.facade.sys.assembler.SysFacadeAssembler;
import com.taotao.cloud.goods.facade.sys.invoker.SysInvoker;
import com.taotao.cloud.sys.api.internal.dto.query.DictApiQuery;
import com.taotao.cloud.sys.api.internal.dto.response.DictApiResponse;
import com.taotao.cloud.sys.api.rpc.dto.query.DictRpcQuery;
import com.taotao.cloud.sys.api.rpc.dto.response.DictRpcResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
	public DictAclRes queryByCode(DictAclReq dictAclReq) {

//		Request<DictApiQuery> request = Request.from(facadeAssembler.toQuery(dictAclReq));
//		request.setBizNo("1111");
//		request.setOrderNo("1111");
//
//		GatewayResponse<DictApiResponse> response = sysInvoker.queryByCode(makeRequest(request));
		dictAclReq.setCode("aaaaa");

		Request<DictRpcQuery> request = Request.from(facadeAssembler.toRpcQuery(dictAclReq));
		request.setBizNo("1111");
		request.setOrderNo("1111");

		GatewayResponse<DictRpcResponse> response = sysInvoker.query(makeRequest(request));

		DictRpcResponse result = this.getResult(response);

		return facadeAssembler.toRes(result);
	}
}
