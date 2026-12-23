// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class EnableTelemetryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableTelemetryResponseBody body;

    public static EnableTelemetryResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableTelemetryResponse self = new EnableTelemetryResponse();
        return TeaModel.build(map, self);
    }

    public EnableTelemetryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableTelemetryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableTelemetryResponse setBody(EnableTelemetryResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableTelemetryResponseBody getBody() {
        return this.body;
    }

}
