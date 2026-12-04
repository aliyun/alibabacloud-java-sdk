// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveTenantRoleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveTenantRoleResponseBody body;

    public static RemoveTenantRoleResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveTenantRoleResponse self = new RemoveTenantRoleResponse();
        return TeaModel.build(map, self);
    }

    public RemoveTenantRoleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveTenantRoleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveTenantRoleResponse setBody(RemoveTenantRoleResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveTenantRoleResponseBody getBody() {
        return this.body;
    }

}
