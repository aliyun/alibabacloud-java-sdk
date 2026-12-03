// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteTunnelRouteResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteTunnelRouteResponseBody body;

    public static DeleteTunnelRouteResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteTunnelRouteResponse self = new DeleteTunnelRouteResponse();
        return TeaModel.build(map, self);
    }

    public DeleteTunnelRouteResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteTunnelRouteResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteTunnelRouteResponse setBody(DeleteTunnelRouteResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteTunnelRouteResponseBody getBody() {
        return this.body;
    }

}
