// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateAgentFileDownloadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAgentFileDownloadResponseBody body;

    public static CreateAgentFileDownloadResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAgentFileDownloadResponse self = new CreateAgentFileDownloadResponse();
        return TeaModel.build(map, self);
    }

    public CreateAgentFileDownloadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAgentFileDownloadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAgentFileDownloadResponse setBody(CreateAgentFileDownloadResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAgentFileDownloadResponseBody getBody() {
        return this.body;
    }

}
