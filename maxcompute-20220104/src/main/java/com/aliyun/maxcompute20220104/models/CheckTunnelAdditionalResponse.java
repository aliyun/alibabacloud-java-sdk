// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CheckTunnelAdditionalResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CheckTunnelAdditionalResponseBody body;

    public static CheckTunnelAdditionalResponse build(java.util.Map<String, ?> map) throws Exception {
        CheckTunnelAdditionalResponse self = new CheckTunnelAdditionalResponse();
        return TeaModel.build(map, self);
    }

    public CheckTunnelAdditionalResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CheckTunnelAdditionalResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CheckTunnelAdditionalResponse setBody(CheckTunnelAdditionalResponseBody body) {
        this.body = body;
        return this;
    }
    public CheckTunnelAdditionalResponseBody getBody() {
        return this.body;
    }

}
