// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CheckTenantCustomDomainResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CheckTenantCustomDomainResponseBody body;

    public static CheckTenantCustomDomainResponse build(java.util.Map<String, ?> map) throws Exception {
        CheckTenantCustomDomainResponse self = new CheckTenantCustomDomainResponse();
        return TeaModel.build(map, self);
    }

    public CheckTenantCustomDomainResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CheckTenantCustomDomainResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CheckTenantCustomDomainResponse setBody(CheckTenantCustomDomainResponseBody body) {
        this.body = body;
        return this;
    }
    public CheckTenantCustomDomainResponseBody getBody() {
        return this.body;
    }

}
