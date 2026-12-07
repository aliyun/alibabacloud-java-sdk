// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CommitAgentFileUploadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CommitAgentFileUploadResponseBody body;

    public static CommitAgentFileUploadResponse build(java.util.Map<String, ?> map) throws Exception {
        CommitAgentFileUploadResponse self = new CommitAgentFileUploadResponse();
        return TeaModel.build(map, self);
    }

    public CommitAgentFileUploadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CommitAgentFileUploadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CommitAgentFileUploadResponse setBody(CommitAgentFileUploadResponseBody body) {
        this.body = body;
        return this;
    }
    public CommitAgentFileUploadResponseBody getBody() {
        return this.body;
    }

}
