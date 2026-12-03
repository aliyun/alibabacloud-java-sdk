// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class AuthorizeSaseResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AuthorizeSaseResponseBody body;

    public static AuthorizeSaseResponse build(java.util.Map<String, ?> map) throws Exception {
        AuthorizeSaseResponse self = new AuthorizeSaseResponse();
        return TeaModel.build(map, self);
    }

    public AuthorizeSaseResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AuthorizeSaseResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AuthorizeSaseResponse setBody(AuthorizeSaseResponseBody body) {
        this.body = body;
        return this;
    }
    public AuthorizeSaseResponseBody getBody() {
        return this.body;
    }

}
