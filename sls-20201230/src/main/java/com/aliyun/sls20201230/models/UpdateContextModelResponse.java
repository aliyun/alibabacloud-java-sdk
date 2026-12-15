// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateContextModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateContextModelResponseBody body;

    public static UpdateContextModelResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateContextModelResponse self = new UpdateContextModelResponse();
        return TeaModel.build(map, self);
    }

    public UpdateContextModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateContextModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateContextModelResponse setBody(UpdateContextModelResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateContextModelResponseBody getBody() {
        return this.body;
    }

}
