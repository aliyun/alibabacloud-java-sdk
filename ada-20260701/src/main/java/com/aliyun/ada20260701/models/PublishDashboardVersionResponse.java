// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class PublishDashboardVersionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PublishDashboardVersionResponseBody body;

    public static PublishDashboardVersionResponse build(java.util.Map<String, ?> map) throws Exception {
        PublishDashboardVersionResponse self = new PublishDashboardVersionResponse();
        return TeaModel.build(map, self);
    }

    public PublishDashboardVersionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PublishDashboardVersionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PublishDashboardVersionResponse setBody(PublishDashboardVersionResponseBody body) {
        this.body = body;
        return this;
    }
    public PublishDashboardVersionResponseBody getBody() {
        return this.body;
    }

}
