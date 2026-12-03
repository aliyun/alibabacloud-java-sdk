// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetTunnelRouteResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTunnelRouteResponseBody body;

    public static GetTunnelRouteResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTunnelRouteResponse self = new GetTunnelRouteResponse();
        return TeaModel.build(map, self);
    }

    public GetTunnelRouteResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTunnelRouteResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTunnelRouteResponse setBody(GetTunnelRouteResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTunnelRouteResponseBody getBody() {
        return this.body;
    }

}
