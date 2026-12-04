// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateTenantSettingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateTenantSettingResponseBody body;

    public static UpdateTenantSettingResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateTenantSettingResponse self = new UpdateTenantSettingResponse();
        return TeaModel.build(map, self);
    }

    public UpdateTenantSettingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateTenantSettingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateTenantSettingResponse setBody(UpdateTenantSettingResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateTenantSettingResponseBody getBody() {
        return this.body;
    }

}
