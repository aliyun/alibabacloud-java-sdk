// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListDashboardVersionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDashboardVersionsResponseBody body;

    public static ListDashboardVersionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDashboardVersionsResponse self = new ListDashboardVersionsResponse();
        return TeaModel.build(map, self);
    }

    public ListDashboardVersionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDashboardVersionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDashboardVersionsResponse setBody(ListDashboardVersionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDashboardVersionsResponseBody getBody() {
        return this.body;
    }

}
