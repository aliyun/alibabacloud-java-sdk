// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateTenantRoleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateTenantRoleResponseBody body;

    public static CreateTenantRoleResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateTenantRoleResponse self = new CreateTenantRoleResponse();
        return TeaModel.build(map, self);
    }

    public CreateTenantRoleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateTenantRoleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateTenantRoleResponse setBody(CreateTenantRoleResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateTenantRoleResponseBody getBody() {
        return this.body;
    }

}
