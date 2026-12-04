// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class UnbindSatelliteMachineResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UnbindSatelliteMachineResponseBody body;

    public static UnbindSatelliteMachineResponse build(java.util.Map<String, ?> map) throws Exception {
        UnbindSatelliteMachineResponse self = new UnbindSatelliteMachineResponse();
        return TeaModel.build(map, self);
    }

    public UnbindSatelliteMachineResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UnbindSatelliteMachineResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UnbindSatelliteMachineResponse setBody(UnbindSatelliteMachineResponseBody body) {
        this.body = body;
        return this;
    }
    public UnbindSatelliteMachineResponseBody getBody() {
        return this.body;
    }

}
