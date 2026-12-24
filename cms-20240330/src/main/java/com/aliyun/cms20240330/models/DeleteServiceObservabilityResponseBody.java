// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteServiceObservabilityResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>7F3E2D1C-6B4A-4C8D-9E0F-1234567890AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteServiceObservabilityResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteServiceObservabilityResponseBody self = new DeleteServiceObservabilityResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteServiceObservabilityResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
