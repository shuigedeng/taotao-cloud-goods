package com.taotao.cloud.goods.application.acl.sys.dto.req;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * DictReq
 *
 * @author shuigedeng
 * @version 2026.04
 * @since 2025-12-19 09:30:45
 */
@Builder
@Setter
@Getter
@ToString
public class DictAclRequest {

    private String code;

}
