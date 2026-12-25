// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DeleteResourceReportTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteResourceReportTaskResponseBody body;

    public static DeleteResourceReportTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteResourceReportTaskResponse self = new DeleteResourceReportTaskResponse();
        return TeaModel.build(map, self);
    }

    public DeleteResourceReportTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteResourceReportTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteResourceReportTaskResponse setBody(DeleteResourceReportTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteResourceReportTaskResponseBody getBody() {
        return this.body;
    }

}
