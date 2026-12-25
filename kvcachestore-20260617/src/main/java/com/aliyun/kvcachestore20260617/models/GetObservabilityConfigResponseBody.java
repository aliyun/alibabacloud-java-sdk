// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class GetObservabilityConfigResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>kvcs-insight-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("ObservabilityTag")
    public String observabilityTag;

    /**
     * <strong>example:</strong>
     * <p>request-id-xxx</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>Active</p>
     */
    @NameInMap("Status")
    public String status;

    public static GetObservabilityConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetObservabilityConfigResponseBody self = new GetObservabilityConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public GetObservabilityConfigResponseBody setObservabilityTag(String observabilityTag) {
        this.observabilityTag = observabilityTag;
        return this;
    }
    public String getObservabilityTag() {
        return this.observabilityTag;
    }

    public GetObservabilityConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetObservabilityConfigResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
