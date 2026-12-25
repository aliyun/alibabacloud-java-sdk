// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListCategoryMountedTablesRequest extends TeaModel {
    /**
     * <p>The category ID. Typically, set this parameter to L1. The response recursively includes all mounted tables under this category and its descendant categories.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("CategoryId")
    public Long categoryId;

    /**
     * <p>The database ID used to filter results. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>66317185</p>
     */
    @NameInMap("DbId")
    public Integer dbId;

    /**
     * <p>The pagination offset. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Offset")
    public Integer offset;

    /**
     * <p>The number of entries per page. Default value: 100. Maximum value: 500.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Size")
    public Integer size;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>Move the pointer over the profile picture in the upper-right corner of the console to view the tenant ID. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>10****</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static ListCategoryMountedTablesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCategoryMountedTablesRequest self = new ListCategoryMountedTablesRequest();
        return TeaModel.build(map, self);
    }

    public ListCategoryMountedTablesRequest setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
        return this;
    }
    public Long getCategoryId() {
        return this.categoryId;
    }

    public ListCategoryMountedTablesRequest setDbId(Integer dbId) {
        this.dbId = dbId;
        return this;
    }
    public Integer getDbId() {
        return this.dbId;
    }

    public ListCategoryMountedTablesRequest setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }
    public Integer getOffset() {
        return this.offset;
    }

    public ListCategoryMountedTablesRequest setSize(Integer size) {
        this.size = size;
        return this;
    }
    public Integer getSize() {
        return this.size;
    }

    public ListCategoryMountedTablesRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
