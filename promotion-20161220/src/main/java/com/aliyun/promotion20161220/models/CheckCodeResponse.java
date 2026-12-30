// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class CheckCodeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CheckCodeResponseBody body;

    public static CheckCodeResponse build(java.util.Map<String, ?> map) throws Exception {
        CheckCodeResponse self = new CheckCodeResponse();
        return TeaModel.build(map, self);
    }

    public CheckCodeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CheckCodeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CheckCodeResponse setBody(CheckCodeResponseBody body) {
        this.body = body;
        return this;
    }
    public CheckCodeResponseBody getBody() {
        return this.body;
    }

}
