// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class GetAccessControlSettingsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAccessControlSettingsResponseBody body;

    public static GetAccessControlSettingsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAccessControlSettingsResponse self = new GetAccessControlSettingsResponse();
        return TeaModel.build(map, self);
    }

    public GetAccessControlSettingsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAccessControlSettingsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAccessControlSettingsResponse setBody(GetAccessControlSettingsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAccessControlSettingsResponseBody getBody() {
        return this.body;
    }

}
