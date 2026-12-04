// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class CreateSatelliteResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateSatelliteResponseBody body;

    public static CreateSatelliteResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateSatelliteResponse self = new CreateSatelliteResponse();
        return TeaModel.build(map, self);
    }

    public CreateSatelliteResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateSatelliteResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateSatelliteResponse setBody(CreateSatelliteResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateSatelliteResponseBody getBody() {
        return this.body;
    }

}
