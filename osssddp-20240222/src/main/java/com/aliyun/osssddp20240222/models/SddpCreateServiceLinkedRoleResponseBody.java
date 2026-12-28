// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpCreateServiceLinkedRoleResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the service-linked role is successfully activated. A value of true indicates that the role is activated. A value of false indicates that the role is not activated.</p>
     */
    @NameInMap("HasPermission")
    public Boolean hasPermission;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SddpCreateServiceLinkedRoleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpCreateServiceLinkedRoleResponseBody self = new SddpCreateServiceLinkedRoleResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpCreateServiceLinkedRoleResponseBody setHasPermission(Boolean hasPermission) {
        this.hasPermission = hasPermission;
        return this;
    }
    public Boolean getHasPermission() {
        return this.hasPermission;
    }

    public SddpCreateServiceLinkedRoleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
