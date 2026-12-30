// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class ClaimCodeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ClaimCodeResponseBody body;

    public static ClaimCodeResponse build(java.util.Map<String, ?> map) throws Exception {
        ClaimCodeResponse self = new ClaimCodeResponse();
        return TeaModel.build(map, self);
    }

    public ClaimCodeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ClaimCodeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ClaimCodeResponse setBody(ClaimCodeResponseBody body) {
        this.body = body;
        return this;
    }
    public ClaimCodeResponseBody getBody() {
        return this.body;
    }

}
