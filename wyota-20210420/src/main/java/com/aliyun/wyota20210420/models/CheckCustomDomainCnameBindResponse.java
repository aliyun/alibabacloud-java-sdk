// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CheckCustomDomainCnameBindResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CheckCustomDomainCnameBindResponseBody body;

    public static CheckCustomDomainCnameBindResponse build(java.util.Map<String, ?> map) throws Exception {
        CheckCustomDomainCnameBindResponse self = new CheckCustomDomainCnameBindResponse();
        return TeaModel.build(map, self);
    }

    public CheckCustomDomainCnameBindResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CheckCustomDomainCnameBindResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CheckCustomDomainCnameBindResponse setBody(CheckCustomDomainCnameBindResponseBody body) {
        this.body = body;
        return this;
    }
    public CheckCustomDomainCnameBindResponseBody getBody() {
        return this.body;
    }

}
