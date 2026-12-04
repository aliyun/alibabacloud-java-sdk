// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetTenantSettingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTenantSettingResponseBody body;

    public static GetTenantSettingResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTenantSettingResponse self = new GetTenantSettingResponse();
        return TeaModel.build(map, self);
    }

    public GetTenantSettingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTenantSettingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTenantSettingResponse setBody(GetTenantSettingResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTenantSettingResponseBody getBody() {
        return this.body;
    }

}
