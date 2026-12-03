// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class InvokeAiFunctionAsyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public InvokeAiFunctionAsyncResponseBody body;

    public static InvokeAiFunctionAsyncResponse build(java.util.Map<String, ?> map) throws Exception {
        InvokeAiFunctionAsyncResponse self = new InvokeAiFunctionAsyncResponse();
        return TeaModel.build(map, self);
    }

    public InvokeAiFunctionAsyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public InvokeAiFunctionAsyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public InvokeAiFunctionAsyncResponse setBody(InvokeAiFunctionAsyncResponseBody body) {
        this.body = body;
        return this;
    }
    public InvokeAiFunctionAsyncResponseBody getBody() {
        return this.body;
    }

}
