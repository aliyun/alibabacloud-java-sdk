// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class UpdateDataIngestionResponseBody extends TeaModel {
    /**
     * <p>The request message ID.</p>
     * 
     * <strong>example:</strong>
     * <p>6276D891-*****-55B2-87B9-74D413F7****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateDataIngestionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateDataIngestionResponseBody self = new UpdateDataIngestionResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateDataIngestionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
