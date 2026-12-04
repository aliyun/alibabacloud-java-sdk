// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class UpdateSatelliteExtensionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateSatelliteExtensionResponseBody body;

    public static UpdateSatelliteExtensionResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateSatelliteExtensionResponse self = new UpdateSatelliteExtensionResponse();
        return TeaModel.build(map, self);
    }

    public UpdateSatelliteExtensionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateSatelliteExtensionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateSatelliteExtensionResponse setBody(UpdateSatelliteExtensionResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateSatelliteExtensionResponseBody getBody() {
        return this.body;
    }

}
