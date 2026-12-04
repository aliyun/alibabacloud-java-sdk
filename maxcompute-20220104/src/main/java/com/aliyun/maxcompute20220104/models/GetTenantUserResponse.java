// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetTenantUserResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTenantUserResponseBody body;

    public static GetTenantUserResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTenantUserResponse self = new GetTenantUserResponse();
        return TeaModel.build(map, self);
    }

    public GetTenantUserResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTenantUserResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTenantUserResponse setBody(GetTenantUserResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTenantUserResponseBody getBody() {
        return this.body;
    }

}
