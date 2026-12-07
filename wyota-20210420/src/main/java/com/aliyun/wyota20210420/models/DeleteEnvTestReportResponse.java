// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteEnvTestReportResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteEnvTestReportResponseBody body;

    public static DeleteEnvTestReportResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteEnvTestReportResponse self = new DeleteEnvTestReportResponse();
        return TeaModel.build(map, self);
    }

    public DeleteEnvTestReportResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteEnvTestReportResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteEnvTestReportResponse setBody(DeleteEnvTestReportResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteEnvTestReportResponseBody getBody() {
        return this.body;
    }

}
