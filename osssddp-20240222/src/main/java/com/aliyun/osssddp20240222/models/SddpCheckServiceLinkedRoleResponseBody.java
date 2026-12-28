// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpCheckServiceLinkedRoleResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the service-linked role exists. Valid values:</p>
     * <ul>
     * <li>true: The role exists.</li>
     * <li>false: The role does not exist.</li>
     * </ul>
     */
    @NameInMap("Exists")
    public Boolean exists;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SddpCheckServiceLinkedRoleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpCheckServiceLinkedRoleResponseBody self = new SddpCheckServiceLinkedRoleResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpCheckServiceLinkedRoleResponseBody setExists(Boolean exists) {
        this.exists = exists;
        return this;
    }
    public Boolean getExists() {
        return this.exists;
    }

    public SddpCheckServiceLinkedRoleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
