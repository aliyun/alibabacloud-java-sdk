// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class GetSatelliteResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSatelliteResponseBody body;

    public static GetSatelliteResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSatelliteResponse self = new GetSatelliteResponse();
        return TeaModel.build(map, self);
    }

    public GetSatelliteResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSatelliteResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSatelliteResponse setBody(GetSatelliteResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSatelliteResponseBody getBody() {
        return this.body;
    }

}
