// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class UpdateDashboardResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateDashboardResponseBody body;

    public static UpdateDashboardResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateDashboardResponse self = new UpdateDashboardResponse();
        return TeaModel.build(map, self);
    }

    public UpdateDashboardResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateDashboardResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateDashboardResponse setBody(UpdateDashboardResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateDashboardResponseBody getBody() {
        return this.body;
    }

}
