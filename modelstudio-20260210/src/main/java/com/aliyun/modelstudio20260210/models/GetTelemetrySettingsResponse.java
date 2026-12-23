// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class GetTelemetrySettingsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTelemetrySettingsResponseBody body;

    public static GetTelemetrySettingsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTelemetrySettingsResponse self = new GetTelemetrySettingsResponse();
        return TeaModel.build(map, self);
    }

    public GetTelemetrySettingsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTelemetrySettingsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTelemetrySettingsResponse setBody(GetTelemetrySettingsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTelemetrySettingsResponseBody getBody() {
        return this.body;
    }

}
