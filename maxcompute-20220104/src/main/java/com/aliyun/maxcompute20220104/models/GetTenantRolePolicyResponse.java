// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetTenantRolePolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTenantRolePolicyResponseBody body;

    public static GetTenantRolePolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTenantRolePolicyResponse self = new GetTenantRolePolicyResponse();
        return TeaModel.build(map, self);
    }

    public GetTenantRolePolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTenantRolePolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTenantRolePolicyResponse setBody(GetTenantRolePolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTenantRolePolicyResponseBody getBody() {
        return this.body;
    }

}
