// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateTenantRolePolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateTenantRolePolicyResponseBody body;

    public static UpdateTenantRolePolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateTenantRolePolicyResponse self = new UpdateTenantRolePolicyResponse();
        return TeaModel.build(map, self);
    }

    public UpdateTenantRolePolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateTenantRolePolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateTenantRolePolicyResponse setBody(UpdateTenantRolePolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateTenantRolePolicyResponseBody getBody() {
        return this.body;
    }

}
