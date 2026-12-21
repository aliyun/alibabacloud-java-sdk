// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class GetModelConcurrencyLimitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetModelConcurrencyLimitResponseBody body;

    public static GetModelConcurrencyLimitResponse build(java.util.Map<String, ?> map) throws Exception {
        GetModelConcurrencyLimitResponse self = new GetModelConcurrencyLimitResponse();
        return TeaModel.build(map, self);
    }

    public GetModelConcurrencyLimitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetModelConcurrencyLimitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetModelConcurrencyLimitResponse setBody(GetModelConcurrencyLimitResponseBody body) {
        this.body = body;
        return this;
    }
    public GetModelConcurrencyLimitResponseBody getBody() {
        return this.body;
    }

}
