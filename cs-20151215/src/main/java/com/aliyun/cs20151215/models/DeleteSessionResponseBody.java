// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class DeleteSessionResponseBody extends TeaModel {
    /**
     * <p>The request ID used to locate and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>01A2BA7D-C6B9-1234-ABCD-0123456789AB</p>
     */
    @NameInMap("request_id")
    public String requestId;

    public static DeleteSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteSessionResponseBody self = new DeleteSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
