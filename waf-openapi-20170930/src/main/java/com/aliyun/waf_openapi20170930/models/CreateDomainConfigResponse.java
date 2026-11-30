// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class CreateDomainConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDomainConfigResponseBody body;

    public static CreateDomainConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDomainConfigResponse self = new CreateDomainConfigResponse();
        return TeaModel.build(map, self);
    }

    public CreateDomainConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDomainConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDomainConfigResponse setBody(CreateDomainConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDomainConfigResponseBody getBody() {
        return this.body;
    }

}
