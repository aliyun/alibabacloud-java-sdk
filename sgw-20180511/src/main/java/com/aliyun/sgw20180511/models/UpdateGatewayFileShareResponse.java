// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class UpdateGatewayFileShareResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateGatewayFileShareResponseBody body;

    public static UpdateGatewayFileShareResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateGatewayFileShareResponse self = new UpdateGatewayFileShareResponse();
        return TeaModel.build(map, self);
    }

    public UpdateGatewayFileShareResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateGatewayFileShareResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateGatewayFileShareResponse setBody(UpdateGatewayFileShareResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateGatewayFileShareResponseBody getBody() {
        return this.body;
    }

}
