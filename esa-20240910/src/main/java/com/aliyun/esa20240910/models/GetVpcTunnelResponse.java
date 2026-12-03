// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetVpcTunnelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetVpcTunnelResponseBody body;

    public static GetVpcTunnelResponse build(java.util.Map<String, ?> map) throws Exception {
        GetVpcTunnelResponse self = new GetVpcTunnelResponse();
        return TeaModel.build(map, self);
    }

    public GetVpcTunnelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetVpcTunnelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetVpcTunnelResponse setBody(GetVpcTunnelResponseBody body) {
        this.body = body;
        return this;
    }
    public GetVpcTunnelResponseBody getBody() {
        return this.body;
    }

}
