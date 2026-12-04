// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveTenantUsersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveTenantUsersResponseBody body;

    public static RemoveTenantUsersResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveTenantUsersResponse self = new RemoveTenantUsersResponse();
        return TeaModel.build(map, self);
    }

    public RemoveTenantUsersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveTenantUsersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveTenantUsersResponse setBody(RemoveTenantUsersResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveTenantUsersResponseBody getBody() {
        return this.body;
    }

}
