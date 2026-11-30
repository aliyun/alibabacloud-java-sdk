// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class ModifyDomainPackageCountResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyDomainPackageCountResponseBody body;

    public static ModifyDomainPackageCountResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyDomainPackageCountResponse self = new ModifyDomainPackageCountResponse();
        return TeaModel.build(map, self);
    }

    public ModifyDomainPackageCountResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyDomainPackageCountResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyDomainPackageCountResponse setBody(ModifyDomainPackageCountResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyDomainPackageCountResponseBody getBody() {
        return this.body;
    }

}
