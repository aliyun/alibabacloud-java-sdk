// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetLoopieThreadDataResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetLoopieThreadDataResponseBody body;

    public static GetLoopieThreadDataResponse build(java.util.Map<String, ?> map) throws Exception {
        GetLoopieThreadDataResponse self = new GetLoopieThreadDataResponse();
        return TeaModel.build(map, self);
    }

    public GetLoopieThreadDataResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetLoopieThreadDataResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetLoopieThreadDataResponse setBody(GetLoopieThreadDataResponseBody body) {
        this.body = body;
        return this;
    }
    public GetLoopieThreadDataResponseBody getBody() {
        return this.body;
    }

}
