// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class RemoveMemberResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A21B37-A236-1DD4-A131-B194***F77BB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RemoveMemberResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveMemberResponseBody self = new RemoveMemberResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveMemberResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
