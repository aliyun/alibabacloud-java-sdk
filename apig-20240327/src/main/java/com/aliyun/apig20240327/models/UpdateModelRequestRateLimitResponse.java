// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateModelRequestRateLimitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateModelRequestRateLimitResponseBody body;

    public static UpdateModelRequestRateLimitResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateModelRequestRateLimitResponse self = new UpdateModelRequestRateLimitResponse();
        return TeaModel.build(map, self);
    }

    public UpdateModelRequestRateLimitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateModelRequestRateLimitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateModelRequestRateLimitResponse setBody(UpdateModelRequestRateLimitResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateModelRequestRateLimitResponseBody getBody() {
        return this.body;
    }

}
