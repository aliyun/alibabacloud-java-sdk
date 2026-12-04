// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CheckRamRoleResponseBody extends TeaModel {
    /**
     * <p>The check result. A value of true indicates that MaxCompute can assume the specified role. A value of false indicates that MaxCompute cannot assume the role.</p>
     */
    @NameInMap("data")
    public Boolean data;

    /**
     * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CheckRamRoleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CheckRamRoleResponseBody self = new CheckRamRoleResponseBody();
        return TeaModel.build(map, self);
    }

    public CheckRamRoleResponseBody setData(Boolean data) {
        this.data = data;
        return this;
    }
    public Boolean getData() {
        return this.data;
    }

    public CheckRamRoleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
