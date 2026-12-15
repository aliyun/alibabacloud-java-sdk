// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class CreateDataConnectorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDataConnectorResponseBody body;

    public static CreateDataConnectorResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDataConnectorResponse self = new CreateDataConnectorResponse();
        return TeaModel.build(map, self);
    }

    public CreateDataConnectorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDataConnectorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDataConnectorResponse setBody(CreateDataConnectorResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDataConnectorResponseBody getBody() {
        return this.body;
    }

}
