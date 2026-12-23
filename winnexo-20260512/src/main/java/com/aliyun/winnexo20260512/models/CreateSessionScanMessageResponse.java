// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateSessionScanMessageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateSessionScanMessageResponseBody body;

    public static CreateSessionScanMessageResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionScanMessageResponse self = new CreateSessionScanMessageResponse();
        return TeaModel.build(map, self);
    }

    public CreateSessionScanMessageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateSessionScanMessageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateSessionScanMessageResponse setBody(CreateSessionScanMessageResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateSessionScanMessageResponseBody getBody() {
        return this.body;
    }

}
