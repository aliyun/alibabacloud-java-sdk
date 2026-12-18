// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetDashboardExecutionResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDashboardExecutionResultResponseBody body;

    public static GetDashboardExecutionResultResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDashboardExecutionResultResponse self = new GetDashboardExecutionResultResponse();
        return TeaModel.build(map, self);
    }

    public GetDashboardExecutionResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDashboardExecutionResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDashboardExecutionResultResponse setBody(GetDashboardExecutionResultResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDashboardExecutionResultResponseBody getBody() {
        return this.body;
    }

}
