// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class QueryUserMinutesPermissionShrinkRequest extends TeaModel {
    @NameInMap("TenantContext")
    public String tenantContextShrink;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>352519</p>
     */
    @NameInMap("staffId")
    public String staffId;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>76327569xxxxxxx3633305f35</p>
     */
    @NameInMap("taskUuid")
    public String taskUuid;

    public static QueryUserMinutesPermissionShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryUserMinutesPermissionShrinkRequest self = new QueryUserMinutesPermissionShrinkRequest();
        return TeaModel.build(map, self);
    }

    public QueryUserMinutesPermissionShrinkRequest setTenantContextShrink(String tenantContextShrink) {
        this.tenantContextShrink = tenantContextShrink;
        return this;
    }
    public String getTenantContextShrink() {
        return this.tenantContextShrink;
    }

    public QueryUserMinutesPermissionShrinkRequest setStaffId(String staffId) {
        this.staffId = staffId;
        return this;
    }
    public String getStaffId() {
        return this.staffId;
    }

    public QueryUserMinutesPermissionShrinkRequest setTaskUuid(String taskUuid) {
        this.taskUuid = taskUuid;
        return this;
    }
    public String getTaskUuid() {
        return this.taskUuid;
    }

}
