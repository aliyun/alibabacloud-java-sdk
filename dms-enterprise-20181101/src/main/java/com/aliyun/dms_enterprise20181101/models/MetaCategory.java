// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class MetaCategory extends TeaModel {
    /**
     * <p>The ID of the category.</p>
     * 
     * <strong>example:</strong>
     * <p>30000181325</p>
     */
    @NameInMap("CategoryId")
    public Long categoryId;

    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-08-13 10:02:02</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The category level. The root category is 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Depth")
    public Integer depth;

    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The category name.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The user IDs of the owners. Multiple user IDs are separated by commas. You can obtain the UserId value by calling the <a href="https://help.aliyun.com/document_detail/147098.html">GetUser</a> or <a href="https://help.aliyun.com/document_detail/141938.html">ListUsers</a> operation.</p>
     * <blockquote>
     * <p>The parameter name for the user ID is UserId.</p>
     * </blockquote>
     */
    @NameInMap("OwnerIds")
    public java.util.List<Long> ownerIds;

    /**
     * <p>The nickname of the owner.</p>
     */
    @NameInMap("OwnerNickNames")
    public java.util.List<String> ownerNickNames;

    /**
     * <p>The parent category ID. This value is empty for the root category.</p>
     * 
     * <strong>example:</strong>
     * <p>30000322682</p>
     */
    @NameInMap("ParentCategoryId")
    public Long parentCategoryId;

    /**
     * <p>The remarks.</p>
     * 
     * <strong>example:</strong>
     * <p>asdasdasda</p>
     */
    @NameInMap("Remark")
    public String remark;

    public static MetaCategory build(java.util.Map<String, ?> map) throws Exception {
        MetaCategory self = new MetaCategory();
        return TeaModel.build(map, self);
    }

    public MetaCategory setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
        return this;
    }
    public Long getCategoryId() {
        return this.categoryId;
    }

    public MetaCategory setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public MetaCategory setDepth(Integer depth) {
        this.depth = depth;
        return this;
    }
    public Integer getDepth() {
        return this.depth;
    }

    public MetaCategory setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public MetaCategory setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public MetaCategory setOwnerIds(java.util.List<Long> ownerIds) {
        this.ownerIds = ownerIds;
        return this;
    }
    public java.util.List<Long> getOwnerIds() {
        return this.ownerIds;
    }

    public MetaCategory setOwnerNickNames(java.util.List<String> ownerNickNames) {
        this.ownerNickNames = ownerNickNames;
        return this;
    }
    public java.util.List<String> getOwnerNickNames() {
        return this.ownerNickNames;
    }

    public MetaCategory setParentCategoryId(Long parentCategoryId) {
        this.parentCategoryId = parentCategoryId;
        return this;
    }
    public Long getParentCategoryId() {
        return this.parentCategoryId;
    }

    public MetaCategory setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

}
