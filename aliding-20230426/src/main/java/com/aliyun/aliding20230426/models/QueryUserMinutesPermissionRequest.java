// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class QueryUserMinutesPermissionRequest extends TeaModel {
    @NameInMap("TenantContext")
    public QueryUserMinutesPermissionRequestTenantContext tenantContext;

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

    public static QueryUserMinutesPermissionRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryUserMinutesPermissionRequest self = new QueryUserMinutesPermissionRequest();
        return TeaModel.build(map, self);
    }

    public QueryUserMinutesPermissionRequest setTenantContext(QueryUserMinutesPermissionRequestTenantContext tenantContext) {
        this.tenantContext = tenantContext;
        return this;
    }
    public QueryUserMinutesPermissionRequestTenantContext getTenantContext() {
        return this.tenantContext;
    }

    public QueryUserMinutesPermissionRequest setStaffId(String staffId) {
        this.staffId = staffId;
        return this;
    }
    public String getStaffId() {
        return this.staffId;
    }

    public QueryUserMinutesPermissionRequest setTaskUuid(String taskUuid) {
        this.taskUuid = taskUuid;
        return this;
    }
    public String getTaskUuid() {
        return this.taskUuid;
    }

    public static class QueryUserMinutesPermissionRequestTenantContext extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>xxxxxx</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        public static QueryUserMinutesPermissionRequestTenantContext build(java.util.Map<String, ?> map) throws Exception {
            QueryUserMinutesPermissionRequestTenantContext self = new QueryUserMinutesPermissionRequestTenantContext();
            return TeaModel.build(map, self);
        }

        public QueryUserMinutesPermissionRequestTenantContext setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

    }

}
