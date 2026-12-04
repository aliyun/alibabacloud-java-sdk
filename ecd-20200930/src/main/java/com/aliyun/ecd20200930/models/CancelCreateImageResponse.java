// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CancelCreateImageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CancelCreateImageResponseBody body;

    public static CancelCreateImageResponse build(java.util.Map<String, ?> map) throws Exception {
        CancelCreateImageResponse self = new CancelCreateImageResponse();
        return TeaModel.build(map, self);
    }

    public CancelCreateImageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CancelCreateImageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CancelCreateImageResponse setBody(CancelCreateImageResponseBody body) {
        this.body = body;
        return this;
    }
    public CancelCreateImageResponseBody getBody() {
        return this.body;
    }

}
