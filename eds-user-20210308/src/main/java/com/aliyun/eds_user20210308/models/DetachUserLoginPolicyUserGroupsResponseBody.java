// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DetachUserLoginPolicyUserGroupsResponseBody extends TeaModel {
    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DetachUserLoginPolicyUserGroupsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DetachUserLoginPolicyUserGroupsResponseBody self = new DetachUserLoginPolicyUserGroupsResponseBody();
        return TeaModel.build(map, self);
    }

    public DetachUserLoginPolicyUserGroupsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
