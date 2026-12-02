// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class UnregisterServerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UnregisterServerResponseBody body;

    public static UnregisterServerResponse build(java.util.Map<String, ?> map) throws Exception {
        UnregisterServerResponse self = new UnregisterServerResponse();
        return TeaModel.build(map, self);
    }

    public UnregisterServerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UnregisterServerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UnregisterServerResponse setBody(UnregisterServerResponseBody body) {
        this.body = body;
        return this;
    }
    public UnregisterServerResponseBody getBody() {
        return this.body;
    }

}
