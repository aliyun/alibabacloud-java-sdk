// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class UpdateGlobalConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateGlobalConfigResponseBody body;

    public static UpdateGlobalConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateGlobalConfigResponse self = new UpdateGlobalConfigResponse();
        return TeaModel.build(map, self);
    }

    public UpdateGlobalConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateGlobalConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateGlobalConfigResponse setBody(UpdateGlobalConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateGlobalConfigResponseBody getBody() {
        return this.body;
    }

}
