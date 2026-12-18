// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class RestoreDashboardVersionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RestoreDashboardVersionResponseBody body;

    public static RestoreDashboardVersionResponse build(java.util.Map<String, ?> map) throws Exception {
        RestoreDashboardVersionResponse self = new RestoreDashboardVersionResponse();
        return TeaModel.build(map, self);
    }

    public RestoreDashboardVersionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RestoreDashboardVersionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RestoreDashboardVersionResponse setBody(RestoreDashboardVersionResponseBody body) {
        this.body = body;
        return this;
    }
    public RestoreDashboardVersionResponseBody getBody() {
        return this.body;
    }

}
