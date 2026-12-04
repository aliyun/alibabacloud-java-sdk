// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTenantUsersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListTenantUsersResponseBody body;

    public static ListTenantUsersResponse build(java.util.Map<String, ?> map) throws Exception {
        ListTenantUsersResponse self = new ListTenantUsersResponse();
        return TeaModel.build(map, self);
    }

    public ListTenantUsersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListTenantUsersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListTenantUsersResponse setBody(ListTenantUsersResponseBody body) {
        this.body = body;
        return this;
    }
    public ListTenantUsersResponseBody getBody() {
        return this.body;
    }

}
