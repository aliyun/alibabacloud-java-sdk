// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetSessionScanTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSessionScanTaskResponseBody body;

    public static GetSessionScanTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSessionScanTaskResponse self = new GetSessionScanTaskResponse();
        return TeaModel.build(map, self);
    }

    public GetSessionScanTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSessionScanTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSessionScanTaskResponse setBody(GetSessionScanTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSessionScanTaskResponseBody getBody() {
        return this.body;
    }

}
