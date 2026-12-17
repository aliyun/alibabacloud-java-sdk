// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateOptimizationProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateOptimizationProjectResponseBody body;

    public static CreateOptimizationProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateOptimizationProjectResponse self = new CreateOptimizationProjectResponse();
        return TeaModel.build(map, self);
    }

    public CreateOptimizationProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateOptimizationProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateOptimizationProjectResponse setBody(CreateOptimizationProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateOptimizationProjectResponseBody getBody() {
        return this.body;
    }

}
