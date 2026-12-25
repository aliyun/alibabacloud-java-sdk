// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ClearCategoryMountedTablesRequest extends TeaModel {
    /**
     * <p>The ID of the category to be cleared. The category level is not limited. This operation only unmounts all tables under the specified category, including all its descendant categories. The category itself and its hierarchical structure remain unchanged. If the category does not exist, a 404 error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("CategoryId")
    public Long categoryId;

    /**
     * <p>Specifies whether to perform a dry run. If this parameter is set to true, the system only counts the number of mount relationships and tables to be cleared without actually clearing them. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    public static ClearCategoryMountedTablesRequest build(java.util.Map<String, ?> map) throws Exception {
        ClearCategoryMountedTablesRequest self = new ClearCategoryMountedTablesRequest();
        return TeaModel.build(map, self);
    }

    public ClearCategoryMountedTablesRequest setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
        return this;
    }
    public Long getCategoryId() {
        return this.categoryId;
    }

    public ClearCategoryMountedTablesRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

}
