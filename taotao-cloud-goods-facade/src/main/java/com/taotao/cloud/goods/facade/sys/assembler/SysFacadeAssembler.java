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

package com.taotao.cloud.goods.facade.sys.assembler;

import com.taotao.cloud.goods.application.acl.sys.dto.req.DictAclRequest;
import com.taotao.cloud.goods.application.acl.sys.dto.res.DictAclResponse;
import com.taotao.cloud.sys.api.internal.dto.query.DictApiQuery;
import com.taotao.cloud.sys.api.internal.dto.response.DictApiResponse;
import com.taotao.cloud.sys.api.rpc.dto.query.DictRpcQuery;
import com.taotao.cloud.sys.api.rpc.dto.response.DictRpcResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.factory.Mappers;

/**
 * 系统门面装配器
 * <p>
 * 负责系统模块 Command 与应用层对象之间的转换
 * </p>
 *
 * @author shuigedeng
 * @version 2022.04
 * @since 2022-04-27 16:58:27
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SysFacadeAssembler {

    /** 实例 */
    SysFacadeAssembler INSTANCE = Mappers.getMapper(SysFacadeAssembler.class);

	DictAclResponse toRes(DictApiResponse dictApiResponse);
	DictAclResponse toRes(DictRpcResponse dictApiResponse);

	DictApiQuery toQuery(DictAclRequest dictAclRequest);
	DictRpcQuery toRpcQuery(DictAclRequest dictAclRequest);
}
