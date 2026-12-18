// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CreateDashboardSourceUploadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDashboardSourceUploadResponseBody body;

    public static CreateDashboardSourceUploadResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDashboardSourceUploadResponse self = new CreateDashboardSourceUploadResponse();
        return TeaModel.build(map, self);
    }

    public CreateDashboardSourceUploadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDashboardSourceUploadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDashboardSourceUploadResponse setBody(CreateDashboardSourceUploadResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDashboardSourceUploadResponseBody getBody() {
        return this.body;
    }

}
