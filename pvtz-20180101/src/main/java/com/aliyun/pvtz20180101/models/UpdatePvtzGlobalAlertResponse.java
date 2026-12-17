// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class UpdatePvtzGlobalAlertResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdatePvtzGlobalAlertResponseBody body;

    public static UpdatePvtzGlobalAlertResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdatePvtzGlobalAlertResponse self = new UpdatePvtzGlobalAlertResponse();
        return TeaModel.build(map, self);
    }

    public UpdatePvtzGlobalAlertResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdatePvtzGlobalAlertResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdatePvtzGlobalAlertResponse setBody(UpdatePvtzGlobalAlertResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdatePvtzGlobalAlertResponseBody getBody() {
        return this.body;
    }

}
