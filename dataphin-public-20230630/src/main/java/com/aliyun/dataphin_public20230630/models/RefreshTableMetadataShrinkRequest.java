// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class RefreshTableMetadataShrinkRequest extends TeaModel {
    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator user.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Refreshes a single table at a time, which can be used for source tables that are not yet recorded. Specify only one of ProjectName, CatalogName, or BizUnitName based on the table type. If the source table has been deleted, residual records in the asset inventory may be cleared and a response indicating that the table does not exist may be returned.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RefreshCommand")
    public String refreshCommandShrink;

    public static RefreshTableMetadataShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        RefreshTableMetadataShrinkRequest self = new RefreshTableMetadataShrinkRequest();
        return TeaModel.build(map, self);
    }

    public RefreshTableMetadataShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public RefreshTableMetadataShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public RefreshTableMetadataShrinkRequest setRefreshCommandShrink(String refreshCommandShrink) {
        this.refreshCommandShrink = refreshCommandShrink;
        return this;
    }
    public String getRefreshCommandShrink() {
        return this.refreshCommandShrink;
    }

}
