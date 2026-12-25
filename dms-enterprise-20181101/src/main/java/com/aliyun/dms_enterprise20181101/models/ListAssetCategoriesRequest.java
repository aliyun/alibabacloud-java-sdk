// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListAssetCategoriesRequest extends TeaModel {
    /**
     * <p>The parent folder ID to start from. Leave this parameter empty to start from the root folder.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("ParentCategoryId")
    public Long parentCategoryId;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can view the tenant ID by hovering over the profile icon in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static ListAssetCategoriesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAssetCategoriesRequest self = new ListAssetCategoriesRequest();
        return TeaModel.build(map, self);
    }

    public ListAssetCategoriesRequest setParentCategoryId(Long parentCategoryId) {
        this.parentCategoryId = parentCategoryId;
        return this;
    }
    public Long getParentCategoryId() {
        return this.parentCategoryId;
    }

    public ListAssetCategoriesRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
