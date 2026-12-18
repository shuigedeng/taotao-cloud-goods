package com.taotao.cloud.goods.facade.credit.acl;

import com.taotao.cloud.goods.application.acl.credit.dto.req.CreditAclRequest;
import com.taotao.cloud.goods.application.acl.credit.dto.res.CreditAclResponse;
import com.taotao.cloud.goods.application.acl.credit.service.CreditAclService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * CreditAclServiceImpl
 *
 * @author shuigedeng
 * @version 2026.04
 * @since 2025-12-19 09:30:45
 */
@RequiredArgsConstructor
@Service
public class CreditAclServiceImpl implements CreditAclService {

    @Override
    public CreditAclResponse credit(CreditAclRequest creditAclRequest) {
        return null;
    }
}
