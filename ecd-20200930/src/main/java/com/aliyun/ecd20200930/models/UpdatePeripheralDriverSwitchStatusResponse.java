// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class UpdatePeripheralDriverSwitchStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdatePeripheralDriverSwitchStatusResponseBody body;

    public static UpdatePeripheralDriverSwitchStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdatePeripheralDriverSwitchStatusResponse self = new UpdatePeripheralDriverSwitchStatusResponse();
        return TeaModel.build(map, self);
    }

    public UpdatePeripheralDriverSwitchStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdatePeripheralDriverSwitchStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdatePeripheralDriverSwitchStatusResponse setBody(UpdatePeripheralDriverSwitchStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdatePeripheralDriverSwitchStatusResponseBody getBody() {
        return this.body;
    }

}
