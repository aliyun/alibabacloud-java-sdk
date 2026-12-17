// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListOptimizationProjectsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListOptimizationProjectsResponseBody body;

    public static ListOptimizationProjectsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListOptimizationProjectsResponse self = new ListOptimizationProjectsResponse();
        return TeaModel.build(map, self);
    }

    public ListOptimizationProjectsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListOptimizationProjectsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListOptimizationProjectsResponse setBody(ListOptimizationProjectsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListOptimizationProjectsResponseBody getBody() {
        return this.body;
    }

}
