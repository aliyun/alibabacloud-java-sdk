// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class UpdateGlobalConfigResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>4A15D31E-B38B-5F7F-8DC0-1C74408875AA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateGlobalConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateGlobalConfigResponseBody self = new UpdateGlobalConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateGlobalConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
