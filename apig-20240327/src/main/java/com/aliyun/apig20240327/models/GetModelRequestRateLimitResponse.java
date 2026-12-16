// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class GetModelRequestRateLimitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetModelRequestRateLimitResponseBody body;

    public static GetModelRequestRateLimitResponse build(java.util.Map<String, ?> map) throws Exception {
        GetModelRequestRateLimitResponse self = new GetModelRequestRateLimitResponse();
        return TeaModel.build(map, self);
    }

    public GetModelRequestRateLimitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetModelRequestRateLimitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetModelRequestRateLimitResponse setBody(GetModelRequestRateLimitResponseBody body) {
        this.body = body;
        return this;
    }
    public GetModelRequestRateLimitResponseBody getBody() {
        return this.body;
    }

}
