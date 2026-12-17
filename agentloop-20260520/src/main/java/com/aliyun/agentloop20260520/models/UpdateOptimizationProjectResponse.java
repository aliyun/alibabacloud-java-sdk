// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class UpdateOptimizationProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateOptimizationProjectResponseBody body;

    public static UpdateOptimizationProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateOptimizationProjectResponse self = new UpdateOptimizationProjectResponse();
        return TeaModel.build(map, self);
    }

    public UpdateOptimizationProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateOptimizationProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateOptimizationProjectResponse setBody(UpdateOptimizationProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateOptimizationProjectResponseBody getBody() {
        return this.body;
    }

}
