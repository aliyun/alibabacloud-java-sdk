// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class AddTenantUsersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddTenantUsersResponseBody body;

    public static AddTenantUsersResponse build(java.util.Map<String, ?> map) throws Exception {
        AddTenantUsersResponse self = new AddTenantUsersResponse();
        return TeaModel.build(map, self);
    }

    public AddTenantUsersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddTenantUsersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddTenantUsersResponse setBody(AddTenantUsersResponseBody body) {
        this.body = body;
        return this;
    }
    public AddTenantUsersResponseBody getBody() {
        return this.body;
    }

}
