// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateProjectSecurityResponseBody extends TeaModel {
    /**
     * <p>The returned result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0b57ff7c16642728926458587eb983</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateProjectSecurityResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateProjectSecurityResponseBody self = new UpdateProjectSecurityResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateProjectSecurityResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public UpdateProjectSecurityResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
