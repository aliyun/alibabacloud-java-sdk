// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ApproveOsMigrationResponseBody extends TeaModel {
    @NameInMap("RequestId")
    public String requestId;

    public static ApproveOsMigrationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ApproveOsMigrationResponseBody self = new ApproveOsMigrationResponseBody();
        return TeaModel.build(map, self);
    }

    public ApproveOsMigrationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
