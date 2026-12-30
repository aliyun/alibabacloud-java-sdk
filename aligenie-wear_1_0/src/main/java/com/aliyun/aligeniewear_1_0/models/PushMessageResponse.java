// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aligeniewear_1_0.models;

import com.aliyun.tea.*;

public class PushMessageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PushMessageResponseBody body;

    public static PushMessageResponse build(java.util.Map<String, ?> map) throws Exception {
        PushMessageResponse self = new PushMessageResponse();
        return TeaModel.build(map, self);
    }

    public PushMessageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PushMessageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PushMessageResponse setBody(PushMessageResponseBody body) {
        this.body = body;
        return this;
    }
    public PushMessageResponseBody getBody() {
        return this.body;
    }

}
