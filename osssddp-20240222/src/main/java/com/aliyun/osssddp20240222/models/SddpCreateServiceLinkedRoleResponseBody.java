// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpCreateServiceLinkedRoleResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the service-linked role is successfully activated. Valid values:</p>
     * <ul>
     * <li>true: Activated.</li>
     * <li>false: Not activated.</li>
     * </ul>
     */
    @NameInMap("HasPermission")
    public Boolean hasPermission;

    /**
     * <p>The unique ID of the request. You can use the ID to query call records.</p>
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
