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

package com.taotao.cloud.goods.application.service.query.impl;

import com.taotao.boot.common.model.result.PageResult;
import com.taotao.cloud.goods.application.acl.sys.dto.req.DictAclRequest;
import com.taotao.cloud.goods.application.acl.sys.dto.res.DictAclResponse;
import com.taotao.cloud.goods.application.acl.sys.service.SysAclService;
import com.taotao.cloud.goods.application.dto.brand.query.BrandPageQuery;
import com.taotao.cloud.goods.application.dto.brand.result.BrandResult;
import com.taotao.cloud.goods.application.adapter.BrandQueryPort;
import com.taotao.cloud.goods.application.service.query.BrandQueryService;

import java.util.List;
import java.util.Map;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 商品品牌业务层实现
 *
 * @author shuigedeng
 * @version 2022.04
 * @since 2022-04-27 17:01:19
 */
@Service
@RequiredArgsConstructor
public class BrandQueryServiceImpl implements BrandQueryService {

	private final BrandQueryPort brandQueryPort;
	private final SysAclService sysAclService;

	@Override
	public List<Map<String, Object>> queryBrandsMapsByCategory(List<Long> categoryIds, String columns) {
		return List.of();
	}

	@Override
	public BrandResult queryDetail(Long id) {
		BrandResult result = brandQueryPort.queryDetail(id);

		try {
			DictAclResponse dictAclResponse = sysAclService.queryByCode(DictAclRequest.builder().code("123").build());
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		return result;
	}

	//	private final BrandMapper brandMapper;
	//
	//	@Override
	//	public IPage<BrandPO> brandsQueryPage(BrandPageQry page) {
	//		return
	// brandMapper.findBrandPage(BrandPageParam.builder().name(page.name()).pageQuery(page.pageQuery()).build());
	//	}
	//
	//	@Override
	//	public List<BrandPO> getBrandsByCategory(Long categoryId) {
	//		QueryWrapper<CategoryBrandPO> queryWrapper = new QueryWrapper<>();
	//		queryWrapper.eq("category_id", categoryId);
	//		List<CategoryBrandPO> list = categoryBrandService.list(queryWrapper);
	//		if (list != null && !list.isEmpty()) {
	//			List<Long> collect = list.stream().map(CategoryBrandPO::brandId).toList();
	//			return this.list(new LambdaQueryWrapper<BrandPO>().in(BrandPO::getId, collect));
	//		}
	//		return new ArrayList<>();
	//	}
	//
	//	@Override
	//	public List<Map<String, Object>> getBrandsMapsByCategory(List<Long> categoryIds,
	//															 String columns) {
	//		return null;
	//	}
	//
	//	@Override
	//	public List<BrandPO> getBrandsByCategorys(Long categoryIds) {
	//		// Map<String,  List<Brand>> map = this.baseMapper.selectBrandsByCategorysAsMap(categoryIds)
	//
	//		QueryWrapper<CategoryBrandPO> queryWrapper = new QueryWrapper<>();
	//		queryWrapper.in("category_id", categoryIds);
	//		List<CategoryBrandPO> list = categoryBrandService.list(queryWrapper);
	//		if (list != null && !list.isEmpty()) {
	//			List<Long> collect = list.stream().map(CategoryBrandPO::brandId).toList();
	//			return this.list(new LambdaQueryWrapper<BrandPO>().in(BrandPO::getId, collect));
	//		}
	//		return new ArrayList<>();
	//	}
	//
	//
	//
	//
	//
	@Override
	public List<BrandResult> queryAllAvailable() {
		return brandQueryPort.queryAllAvailable();

	}

	@Override
	public List<BrandResult> queryBrandsByCategory(Long categoryId) {
		return List.of();
	}

	@Override
	public PageResult<BrandResult> queryPage(BrandPageQuery page) {
		return brandQueryPort.queryPage(page);
	}
	//
	//
	//	/**
	//	 * 校验绑定关系
	//	 *
	//	 * @param brandIds 品牌Ids
	//	 */
	//	//private void checkBind(List<Long> brandIds) {
	//	//	// 绑定关系查询
	//	//	List<CategoryBrand> categoryBrands = categoryBrandService.getCategoryBrandListByBrandId(
	//	//		brandIds);
	//	//
	//	//	if (!categoryBrands.isEmpty()) {
	//	//		List<Long> categoryIds =
	//	//			categoryBrands.stream().map(CategoryBrand::getCategoryId).toList();
	//	//		throw new BusinessException(
	//	//			ResultEnum.BRAND_USE_DISABLE_ERROR.getCode(),
	//	//			JSONUtil.toJsonStr(categoryService.getCategoryNameByIds(categoryIds)));
	//	//	}
	//	//
	//	//	// 商品绑定关系查询
	//	//	List<Goods> goods = goodsService.getByBrandIds(brandIds);
	//	//	if (!goods.isEmpty()) {
	//	//		List<String> goodsNames = goods.stream().map(Goods::getGoodsName).toList();
	//	//		throw new BusinessException(ResultEnum.BRAND_BIND_GOODS_ERROR.getCode(),
	//	//			JSONUtil.toJsonStr(goodsNames));
	//	//	}
	//	//}
	//
	//	/**
	//	 * 校验是否存在
	//	 *
	//	 * @param brandId 品牌ID
	//	 * @return 品牌
	//	 */
	//	private BrandPO checkExist(Long brandId) {
	//		BrandPO brand = getById(brandId);
	//		if (brand == null) {
	//			LogUtils.error("品牌ID为" + brandId + "的品牌不存在");
	//			throw new BusinessException(ResultEnum.BRAND_NOT_EXIST);
	//		}
	//		return brand;
	//	}
}
