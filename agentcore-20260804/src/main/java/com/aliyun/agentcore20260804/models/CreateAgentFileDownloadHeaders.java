// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateAgentFileDownloadHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The idempotency key for the operation. When retrying a timed-out request, reuse the original key and parameters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>file-op-01</p>
     */
    @NameInMap("Idempotency-Key")
    public String idempotencyKey;

    public static CreateAgentFileDownloadHeaders build(java.util.Map<String, ?> map) throws Exception {
        CreateAgentFileDownloadHeaders self = new CreateAgentFileDownloadHeaders();
        return TeaModel.build(map, self);
    }

    public CreateAgentFileDownloadHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public CreateAgentFileDownloadHeaders setIdempotencyKey(String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
        return this;
    }
    public String getIdempotencyKey() {
        return this.idempotencyKey;
    }

}
