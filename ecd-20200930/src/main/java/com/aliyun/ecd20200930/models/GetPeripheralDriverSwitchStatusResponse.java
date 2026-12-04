// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetPeripheralDriverSwitchStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetPeripheralDriverSwitchStatusResponseBody body;

    public static GetPeripheralDriverSwitchStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        GetPeripheralDriverSwitchStatusResponse self = new GetPeripheralDriverSwitchStatusResponse();
        return TeaModel.build(map, self);
    }

    public GetPeripheralDriverSwitchStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetPeripheralDriverSwitchStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetPeripheralDriverSwitchStatusResponse setBody(GetPeripheralDriverSwitchStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public GetPeripheralDriverSwitchStatusResponseBody getBody() {
        return this.body;
    }

}
