// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class RecheckSatelliteExtensionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RecheckSatelliteExtensionResponseBody body;

    public static RecheckSatelliteExtensionResponse build(java.util.Map<String, ?> map) throws Exception {
        RecheckSatelliteExtensionResponse self = new RecheckSatelliteExtensionResponse();
        return TeaModel.build(map, self);
    }

    public RecheckSatelliteExtensionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RecheckSatelliteExtensionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RecheckSatelliteExtensionResponse setBody(RecheckSatelliteExtensionResponseBody body) {
        this.body = body;
        return this;
    }
    public RecheckSatelliteExtensionResponseBody getBody() {
        return this.body;
    }

}
