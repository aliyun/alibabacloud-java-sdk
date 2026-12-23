// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class DisableTelemetryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DisableTelemetryResponseBody body;

    public static DisableTelemetryResponse build(java.util.Map<String, ?> map) throws Exception {
        DisableTelemetryResponse self = new DisableTelemetryResponse();
        return TeaModel.build(map, self);
    }

    public DisableTelemetryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DisableTelemetryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DisableTelemetryResponse setBody(DisableTelemetryResponseBody body) {
        this.body = body;
        return this;
    }
    public DisableTelemetryResponseBody getBody() {
        return this.body;
    }

}
