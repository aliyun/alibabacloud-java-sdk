// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class CreateSatelliteExtensionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateSatelliteExtensionResponseBody body;

    public static CreateSatelliteExtensionResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateSatelliteExtensionResponse self = new CreateSatelliteExtensionResponse();
        return TeaModel.build(map, self);
    }

    public CreateSatelliteExtensionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateSatelliteExtensionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateSatelliteExtensionResponse setBody(CreateSatelliteExtensionResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateSatelliteExtensionResponseBody getBody() {
        return this.body;
    }

}
