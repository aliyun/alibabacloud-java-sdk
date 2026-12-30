// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aligeniewear_1_0.models;

import com.aliyun.tea.*;

public class PushTaskMessageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PushTaskMessageResponseBody body;

    public static PushTaskMessageResponse build(java.util.Map<String, ?> map) throws Exception {
        PushTaskMessageResponse self = new PushTaskMessageResponse();
        return TeaModel.build(map, self);
    }

    public PushTaskMessageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PushTaskMessageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PushTaskMessageResponse setBody(PushTaskMessageResponseBody body) {
        this.body = body;
        return this;
    }
    public PushTaskMessageResponseBody getBody() {
        return this.body;
    }

}
