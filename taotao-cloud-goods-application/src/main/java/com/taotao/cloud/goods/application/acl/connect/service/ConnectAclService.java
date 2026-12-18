package com.taotao.cloud.goods.application.acl.connect.service;


import com.taotao.cloud.goods.application.acl.connect.dto.req.ConnectAclRequest;
import com.taotao.cloud.goods.application.acl.connect.dto.res.ConnectAclResponse;

public interface ConnectAclService {
	ConnectAclResponse connect(ConnectAclRequest connectAclRequest);
}
