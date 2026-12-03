// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteVpcTunnelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteVpcTunnelResponseBody body;

    public static DeleteVpcTunnelResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteVpcTunnelResponse self = new DeleteVpcTunnelResponse();
        return TeaModel.build(map, self);
    }

    public DeleteVpcTunnelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteVpcTunnelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteVpcTunnelResponse setBody(DeleteVpcTunnelResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteVpcTunnelResponseBody getBody() {
        return this.body;
    }

}
