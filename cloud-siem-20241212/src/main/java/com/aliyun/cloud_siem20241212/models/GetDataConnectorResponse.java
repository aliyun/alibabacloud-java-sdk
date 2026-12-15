// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetDataConnectorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDataConnectorResponseBody body;

    public static GetDataConnectorResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDataConnectorResponse self = new GetDataConnectorResponse();
        return TeaModel.build(map, self);
    }

    public GetDataConnectorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDataConnectorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDataConnectorResponse setBody(GetDataConnectorResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDataConnectorResponseBody getBody() {
        return this.body;
    }

}
