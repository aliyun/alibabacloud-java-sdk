// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ExecuteDashboardQueriesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ExecuteDashboardQueriesResponseBody body;

    public static ExecuteDashboardQueriesResponse build(java.util.Map<String, ?> map) throws Exception {
        ExecuteDashboardQueriesResponse self = new ExecuteDashboardQueriesResponse();
        return TeaModel.build(map, self);
    }

    public ExecuteDashboardQueriesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ExecuteDashboardQueriesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ExecuteDashboardQueriesResponse setBody(ExecuteDashboardQueriesResponseBody body) {
        this.body = body;
        return this;
    }
    public ExecuteDashboardQueriesResponseBody getBody() {
        return this.body;
    }

}
