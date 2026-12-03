// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateTunnelRouteResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateTunnelRouteResponseBody body;

    public static UpdateTunnelRouteResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateTunnelRouteResponse self = new UpdateTunnelRouteResponse();
        return TeaModel.build(map, self);
    }

    public UpdateTunnelRouteResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateTunnelRouteResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateTunnelRouteResponse setBody(UpdateTunnelRouteResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateTunnelRouteResponseBody getBody() {
        return this.body;
    }

}
