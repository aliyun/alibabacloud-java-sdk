// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class UpdateSatelliteResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateSatelliteResponseBody body;

    public static UpdateSatelliteResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateSatelliteResponse self = new UpdateSatelliteResponse();
        return TeaModel.build(map, self);
    }

    public UpdateSatelliteResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateSatelliteResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateSatelliteResponse setBody(UpdateSatelliteResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateSatelliteResponseBody getBody() {
        return this.body;
    }

}
