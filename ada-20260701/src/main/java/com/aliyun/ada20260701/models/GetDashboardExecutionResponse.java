// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetDashboardExecutionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDashboardExecutionResponseBody body;

    public static GetDashboardExecutionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDashboardExecutionResponse self = new GetDashboardExecutionResponse();
        return TeaModel.build(map, self);
    }

    public GetDashboardExecutionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDashboardExecutionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDashboardExecutionResponse setBody(GetDashboardExecutionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDashboardExecutionResponseBody getBody() {
        return this.body;
    }

}
