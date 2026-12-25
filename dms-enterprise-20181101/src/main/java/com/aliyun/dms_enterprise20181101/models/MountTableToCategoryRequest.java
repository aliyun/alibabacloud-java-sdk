// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class MountTableToCategoryRequest extends TeaModel {
    /**
     * <p>The ID of the target leaf category. This parameter and CategoryPath are mutually exclusive, and CategoryId takes precedence. You can call the ListAssetCategories operation to query the ID. If neither CategoryId nor CategoryPath is specified, the table is only unmounted from its existing categories.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("CategoryId")
    public Long categoryId;

    /**
     * <p>The path of the target category. Separate levels with forward slashes (/). The system locates existing categories level by level, up to four levels deep. The final category must be a leaf category.</p>
     * 
     * <strong>example:</strong>
     * <p>Business domain/Transaction/Order</p>
     */
    @NameInMap("CategoryPath")
    public String categoryPath;

    /**
     * <p>Specifies whether to create the categories in the CategoryPath level by level if they do not exist. Default value: false. If this parameter is set to false and the categories do not exist, a 404 error is returned to prevent accidental creation of categories due to incorrect paths.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("CreateMissingCategory")
    public Boolean createMissingCategory;

    /**
     * <p>The database ID. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the database ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1***</p>
     */
    @NameInMap("DbId")
    public String dbId;

    /**
     * <p>The ID of the starting parent category for CategoryPath. If you leave this parameter empty, the search starts from the root category.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("ParentCategoryId")
    public Long parentCategoryId;

    /**
     * <p>The table name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>order_info</p>
     */
    @NameInMap("TableName")
    public String tableName;

    /**
     * <p>The tenant ID. You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static MountTableToCategoryRequest build(java.util.Map<String, ?> map) throws Exception {
        MountTableToCategoryRequest self = new MountTableToCategoryRequest();
        return TeaModel.build(map, self);
    }

    public MountTableToCategoryRequest setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
        return this;
    }
    public Long getCategoryId() {
        return this.categoryId;
    }

    public MountTableToCategoryRequest setCategoryPath(String categoryPath) {
        this.categoryPath = categoryPath;
        return this;
    }
    public String getCategoryPath() {
        return this.categoryPath;
    }

    public MountTableToCategoryRequest setCreateMissingCategory(Boolean createMissingCategory) {
        this.createMissingCategory = createMissingCategory;
        return this;
    }
    public Boolean getCreateMissingCategory() {
        return this.createMissingCategory;
    }

    public MountTableToCategoryRequest setDbId(String dbId) {
        this.dbId = dbId;
        return this;
    }
    public String getDbId() {
        return this.dbId;
    }

    public MountTableToCategoryRequest setParentCategoryId(Long parentCategoryId) {
        this.parentCategoryId = parentCategoryId;
        return this;
    }
    public Long getParentCategoryId() {
        return this.parentCategoryId;
    }

    public MountTableToCategoryRequest setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

    public MountTableToCategoryRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
