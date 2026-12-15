// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetContextModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetContextModelResponseBody body;

    public static GetContextModelResponse build(java.util.Map<String, ?> map) throws Exception {
        GetContextModelResponse self = new GetContextModelResponse();
        return TeaModel.build(map, self);
    }

    public GetContextModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetContextModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetContextModelResponse setBody(GetContextModelResponseBody body) {
        this.body = body;
        return this;
    }
    public GetContextModelResponseBody getBody() {
        return this.body;
    }

}
