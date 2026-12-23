// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class GetTelemetryStoreInstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTelemetryStoreInstanceResponseBody body;

    public static GetTelemetryStoreInstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTelemetryStoreInstanceResponse self = new GetTelemetryStoreInstanceResponse();
        return TeaModel.build(map, self);
    }

    public GetTelemetryStoreInstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTelemetryStoreInstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTelemetryStoreInstanceResponse setBody(GetTelemetryStoreInstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTelemetryStoreInstanceResponseBody getBody() {
        return this.body;
    }

}
