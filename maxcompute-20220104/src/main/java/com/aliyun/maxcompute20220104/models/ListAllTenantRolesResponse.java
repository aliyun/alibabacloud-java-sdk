// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAllTenantRolesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAllTenantRolesResponseBody body;

    public static ListAllTenantRolesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAllTenantRolesResponse self = new ListAllTenantRolesResponse();
        return TeaModel.build(map, self);
    }

    public ListAllTenantRolesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAllTenantRolesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAllTenantRolesResponse setBody(ListAllTenantRolesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAllTenantRolesResponseBody getBody() {
        return this.body;
    }

}
