// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetSessionScanExecutionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSessionScanExecutionResponseBody body;

    public static GetSessionScanExecutionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSessionScanExecutionResponse self = new GetSessionScanExecutionResponse();
        return TeaModel.build(map, self);
    }

    public GetSessionScanExecutionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSessionScanExecutionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSessionScanExecutionResponse setBody(GetSessionScanExecutionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSessionScanExecutionResponseBody getBody() {
        return this.body;
    }

}
