// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CreateDashboardResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDashboardResponseBody body;

    public static CreateDashboardResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDashboardResponse self = new CreateDashboardResponse();
        return TeaModel.build(map, self);
    }

    public CreateDashboardResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDashboardResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDashboardResponse setBody(CreateDashboardResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDashboardResponseBody getBody() {
        return this.body;
    }

}
