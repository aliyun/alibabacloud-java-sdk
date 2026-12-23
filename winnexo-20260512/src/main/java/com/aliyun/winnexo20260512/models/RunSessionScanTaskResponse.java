// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class RunSessionScanTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RunSessionScanTaskResponseBody body;

    public static RunSessionScanTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        RunSessionScanTaskResponse self = new RunSessionScanTaskResponse();
        return TeaModel.build(map, self);
    }

    public RunSessionScanTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RunSessionScanTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RunSessionScanTaskResponse setBody(RunSessionScanTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public RunSessionScanTaskResponseBody getBody() {
        return this.body;
    }

}
