package com.taotao.cloud.goods.application.acl.credit.service;


import com.taotao.cloud.goods.application.acl.credit.dto.req.CreditAclRequest;
import com.taotao.cloud.goods.application.acl.credit.dto.res.CreditAclResponse;

public interface CreditAclService {
	CreditAclResponse credit(CreditAclRequest creditAclRequest);
}
