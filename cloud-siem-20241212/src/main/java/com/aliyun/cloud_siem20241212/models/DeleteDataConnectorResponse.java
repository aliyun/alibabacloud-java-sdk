// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class DeleteDataConnectorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteDataConnectorResponseBody body;

    public static DeleteDataConnectorResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteDataConnectorResponse self = new DeleteDataConnectorResponse();
        return TeaModel.build(map, self);
    }

    public DeleteDataConnectorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteDataConnectorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteDataConnectorResponse setBody(DeleteDataConnectorResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteDataConnectorResponseBody getBody() {
        return this.body;
    }

}
