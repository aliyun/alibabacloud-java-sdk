// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ApplyAutoClusterResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ApplyAutoClusterResponseBody body;

    public static ApplyAutoClusterResponse build(java.util.Map<String, ?> map) throws Exception {
        ApplyAutoClusterResponse self = new ApplyAutoClusterResponse();
        return TeaModel.build(map, self);
    }

    public ApplyAutoClusterResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ApplyAutoClusterResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ApplyAutoClusterResponse setBody(ApplyAutoClusterResponseBody body) {
        this.body = body;
        return this;
    }
    public ApplyAutoClusterResponseBody getBody() {
        return this.body;
    }

}
