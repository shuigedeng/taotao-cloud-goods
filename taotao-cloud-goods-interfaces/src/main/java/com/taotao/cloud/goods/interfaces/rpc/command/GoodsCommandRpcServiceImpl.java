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

package com.taotao.cloud.goods.interfaces.rpc.command;

import com.taotao.boot.common.model.request.Request;
import com.taotao.boot.common.model.response.Response;
import com.taotao.cloud.goods.api.rpc.command.GoodsCommandRpcService;
import com.taotao.cloud.goods.api.rpc.dto.command.CreateGoodsRpcCommand;
import com.taotao.cloud.goods.api.rpc.dto.query.GoodsRpcQuery;
import com.taotao.cloud.goods.api.rpc.dto.response.CreateGoodsRpcResponse;
import com.taotao.cloud.goods.api.rpc.dto.response.GoodsRpcResponse;
import lombok.RequiredArgsConstructor;
//import org.apache.dubbo.config.annotation.DubboService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Service;

/**
 * DictServiceImpl
 *
 * @author shuigedeng
 * @version 2021.10
 * @since 2021-10-09 20:26:36
 */
//@Service
@DubboService(interfaceClass = GoodsCommandRpcService.class, validation = "true")
@RequiredArgsConstructor
public class GoodsCommandRpcServiceImpl implements GoodsCommandRpcService {

	@Override
	public Response<CreateGoodsRpcResponse> createGoods(Request<CreateGoodsRpcCommand> request) {
		return null;
	}
}
