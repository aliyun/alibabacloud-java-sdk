// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateVpcTunnelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateVpcTunnelResponseBody body;

    public static CreateVpcTunnelResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateVpcTunnelResponse self = new CreateVpcTunnelResponse();
        return TeaModel.build(map, self);
    }

    public CreateVpcTunnelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateVpcTunnelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateVpcTunnelResponse setBody(CreateVpcTunnelResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateVpcTunnelResponseBody getBody() {
        return this.body;
    }

}
