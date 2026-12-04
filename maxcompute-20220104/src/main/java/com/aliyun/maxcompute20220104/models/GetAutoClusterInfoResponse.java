// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoClusterInfoResponseBody body;

    public static GetAutoClusterInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterInfoResponse self = new GetAutoClusterInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoClusterInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoClusterInfoResponse setBody(GetAutoClusterInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoClusterInfoResponseBody getBody() {
        return this.body;
    }

}
