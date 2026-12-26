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

package com.taotao.cloud.goods.common.constant;

/** 代码生成通用常量 */
public interface GoodsConstants {

	public static String SYSTEM_CODE = "001";
	public static String CATEGORY_CODE = "001";

    /** 单表（增删改查） */
    String TPL_CRUD = "crud";

    /** 树表（增删改查） */
    String TPL_TREE = "tree";

    /** 主子表（增删改查） */
    String TPL_SUB = "sub";

    /** 树编码字段 */
    String TREE_CODE = "treeCode";

    /** 树父编码字段 */
    String TREE_PARENT_CODE = "treeParentCode";

    /** 树名称字段 */
    String TREE_NAME = "treeName";

    /** 上级菜单ID字段 */
    String PARENT_MENU_ID = "parentMenuId";

    /** 上级菜单名称字段 */
    String PARENT_MENU_NAME = "parentMenuName";

    /** 数据库字符串类型 */
    String[] COLUMNTYPE_STR = {"char", "varchar", "nvarchar", "varchar2"};

    /** 数据库文本类型 */
    String[] COLUMNTYPE_TEXT = {"tinytext", "text", "mediumtext", "longtext"};

    /** 数据库时间类型 */
    String[] COLUMNTYPE_TIME = {"datetime", "time", "date", "timestamp"};

    /** 数据库数字类型 */
    String[] COLUMNTYPE_NUMBER = {
        "tinyint",
        "smallint",
        "mediumint",
        "int",
        "number",
        "integer",
        "bigint",
        "float",
        "double",
        "decimal"
    };


}
