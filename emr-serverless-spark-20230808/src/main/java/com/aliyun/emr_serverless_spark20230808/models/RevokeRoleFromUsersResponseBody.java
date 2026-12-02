// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class RevokeRoleFromUsersResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A21B33-6F92-11E7-BFAF-CB64****AC9C</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RevokeRoleFromUsersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RevokeRoleFromUsersResponseBody self = new RevokeRoleFromUsersResponseBody();
        return TeaModel.build(map, self);
    }

    public RevokeRoleFromUsersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
