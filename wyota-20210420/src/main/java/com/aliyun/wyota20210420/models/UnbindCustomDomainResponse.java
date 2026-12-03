// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class UnbindCustomDomainResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UnbindCustomDomainResponseBody body;

    public static UnbindCustomDomainResponse build(java.util.Map<String, ?> map) throws Exception {
        UnbindCustomDomainResponse self = new UnbindCustomDomainResponse();
        return TeaModel.build(map, self);
    }

    public UnbindCustomDomainResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UnbindCustomDomainResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UnbindCustomDomainResponse setBody(UnbindCustomDomainResponseBody body) {
        this.body = body;
        return this;
    }
    public UnbindCustomDomainResponseBody getBody() {
        return this.body;
    }

}
