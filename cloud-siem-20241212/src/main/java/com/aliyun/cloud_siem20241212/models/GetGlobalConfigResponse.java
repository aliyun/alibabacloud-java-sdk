// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetGlobalConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetGlobalConfigResponseBody body;

    public static GetGlobalConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        GetGlobalConfigResponse self = new GetGlobalConfigResponse();
        return TeaModel.build(map, self);
    }

    public GetGlobalConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetGlobalConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetGlobalConfigResponse setBody(GetGlobalConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public GetGlobalConfigResponseBody getBody() {
        return this.body;
    }

}
