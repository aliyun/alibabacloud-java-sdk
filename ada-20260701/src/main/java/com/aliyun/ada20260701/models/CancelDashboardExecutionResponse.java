// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CancelDashboardExecutionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CancelDashboardExecutionResponseBody body;

    public static CancelDashboardExecutionResponse build(java.util.Map<String, ?> map) throws Exception {
        CancelDashboardExecutionResponse self = new CancelDashboardExecutionResponse();
        return TeaModel.build(map, self);
    }

    public CancelDashboardExecutionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CancelDashboardExecutionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CancelDashboardExecutionResponse setBody(CancelDashboardExecutionResponseBody body) {
        this.body = body;
        return this;
    }
    public CancelDashboardExecutionResponseBody getBody() {
        return this.body;
    }

}
