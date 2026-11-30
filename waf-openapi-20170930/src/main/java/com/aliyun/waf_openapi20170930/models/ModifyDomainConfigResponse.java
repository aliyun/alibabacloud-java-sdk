// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class ModifyDomainConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyDomainConfigResponseBody body;

    public static ModifyDomainConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyDomainConfigResponse self = new ModifyDomainConfigResponse();
        return TeaModel.build(map, self);
    }

    public ModifyDomainConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyDomainConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyDomainConfigResponse setBody(ModifyDomainConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyDomainConfigResponseBody getBody() {
        return this.body;
    }

}
