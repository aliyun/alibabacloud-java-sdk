// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateSessionScanTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateSessionScanTaskResponseBody body;

    public static CreateSessionScanTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionScanTaskResponse self = new CreateSessionScanTaskResponse();
        return TeaModel.build(map, self);
    }

    public CreateSessionScanTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateSessionScanTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateSessionScanTaskResponse setBody(CreateSessionScanTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateSessionScanTaskResponseBody getBody() {
        return this.body;
    }

}
