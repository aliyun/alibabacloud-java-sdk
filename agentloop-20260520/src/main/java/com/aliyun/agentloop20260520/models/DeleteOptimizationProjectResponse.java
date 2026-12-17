// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class DeleteOptimizationProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteOptimizationProjectResponseBody body;

    public static DeleteOptimizationProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteOptimizationProjectResponse self = new DeleteOptimizationProjectResponse();
        return TeaModel.build(map, self);
    }

    public DeleteOptimizationProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteOptimizationProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteOptimizationProjectResponse setBody(DeleteOptimizationProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteOptimizationProjectResponseBody getBody() {
        return this.body;
    }

}
