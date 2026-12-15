// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class CreateRevisionsResponseBody extends TeaModel {
    /**
     * <p>The request ID, which can be used to locate and troubleshoot request issues.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateRevisionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateRevisionsResponseBody self = new CreateRevisionsResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateRevisionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
