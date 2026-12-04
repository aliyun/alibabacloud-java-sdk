// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class GetSatelliteExtensionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSatelliteExtensionResponseBody body;

    public static GetSatelliteExtensionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSatelliteExtensionResponse self = new GetSatelliteExtensionResponse();
        return TeaModel.build(map, self);
    }

    public GetSatelliteExtensionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSatelliteExtensionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSatelliteExtensionResponse setBody(GetSatelliteExtensionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSatelliteExtensionResponseBody getBody() {
        return this.body;
    }

}
