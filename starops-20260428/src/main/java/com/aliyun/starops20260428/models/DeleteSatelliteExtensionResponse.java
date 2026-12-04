// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class DeleteSatelliteExtensionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteSatelliteExtensionResponseBody body;

    public static DeleteSatelliteExtensionResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteSatelliteExtensionResponse self = new DeleteSatelliteExtensionResponse();
        return TeaModel.build(map, self);
    }

    public DeleteSatelliteExtensionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteSatelliteExtensionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteSatelliteExtensionResponse setBody(DeleteSatelliteExtensionResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteSatelliteExtensionResponseBody getBody() {
        return this.body;
    }

}
