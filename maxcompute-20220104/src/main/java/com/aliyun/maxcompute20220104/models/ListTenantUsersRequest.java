// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTenantUsersRequest extends TeaModel {
    /**
     * <p>The MaxCompute tenant ID. If omitted, the tenant of the current caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static ListTenantUsersRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTenantUsersRequest self = new ListTenantUsersRequest();
        return TeaModel.build(map, self);
    }

    public ListTenantUsersRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
