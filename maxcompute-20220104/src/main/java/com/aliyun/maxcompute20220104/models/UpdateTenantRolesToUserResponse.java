// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateTenantRolesToUserResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateTenantRolesToUserResponseBody body;

    public static UpdateTenantRolesToUserResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateTenantRolesToUserResponse self = new UpdateTenantRolesToUserResponse();
        return TeaModel.build(map, self);
    }

    public UpdateTenantRolesToUserResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateTenantRolesToUserResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateTenantRolesToUserResponse setBody(UpdateTenantRolesToUserResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateTenantRolesToUserResponseBody getBody() {
        return this.body;
    }

}
