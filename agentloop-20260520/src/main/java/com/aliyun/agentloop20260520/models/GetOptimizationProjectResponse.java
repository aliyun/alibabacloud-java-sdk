// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetOptimizationProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetOptimizationProjectResponseBody body;

    public static GetOptimizationProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetOptimizationProjectResponse self = new GetOptimizationProjectResponse();
        return TeaModel.build(map, self);
    }

    public GetOptimizationProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetOptimizationProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetOptimizationProjectResponse setBody(GetOptimizationProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetOptimizationProjectResponseBody getBody() {
        return this.body;
    }

}
