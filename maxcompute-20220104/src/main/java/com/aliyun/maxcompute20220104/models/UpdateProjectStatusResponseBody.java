// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateProjectStatusResponseBody extends TeaModel {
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
     * <p>0b57ff8516661753149027084eadb8</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateProjectStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateProjectStatusResponseBody self = new UpdateProjectStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateProjectStatusResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public UpdateProjectStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
