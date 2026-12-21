// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateModelConcurrencyLimitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateModelConcurrencyLimitResponseBody body;

    public static UpdateModelConcurrencyLimitResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateModelConcurrencyLimitResponse self = new UpdateModelConcurrencyLimitResponse();
        return TeaModel.build(map, self);
    }

    public UpdateModelConcurrencyLimitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateModelConcurrencyLimitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateModelConcurrencyLimitResponse setBody(UpdateModelConcurrencyLimitResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateModelConcurrencyLimitResponseBody getBody() {
        return this.body;
    }

}
