// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CancelAgentFileUploadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CancelAgentFileUploadResponseBody body;

    public static CancelAgentFileUploadResponse build(java.util.Map<String, ?> map) throws Exception {
        CancelAgentFileUploadResponse self = new CancelAgentFileUploadResponse();
        return TeaModel.build(map, self);
    }

    public CancelAgentFileUploadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CancelAgentFileUploadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CancelAgentFileUploadResponse setBody(CancelAgentFileUploadResponseBody body) {
        this.body = body;
        return this;
    }
    public CancelAgentFileUploadResponseBody getBody() {
        return this.body;
    }

}
