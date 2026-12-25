// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetChunkMediaUrlResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetChunkMediaUrlResponseBody body;

    public static GetChunkMediaUrlResponse build(java.util.Map<String, ?> map) throws Exception {
        GetChunkMediaUrlResponse self = new GetChunkMediaUrlResponse();
        return TeaModel.build(map, self);
    }

    public GetChunkMediaUrlResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetChunkMediaUrlResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetChunkMediaUrlResponse setBody(GetChunkMediaUrlResponseBody body) {
        this.body = body;
        return this;
    }
    public GetChunkMediaUrlResponseBody getBody() {
        return this.body;
    }

}
