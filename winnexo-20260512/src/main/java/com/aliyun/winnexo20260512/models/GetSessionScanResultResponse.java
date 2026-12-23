// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetSessionScanResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSessionScanResultResponseBody body;

    public static GetSessionScanResultResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSessionScanResultResponse self = new GetSessionScanResultResponse();
        return TeaModel.build(map, self);
    }

    public GetSessionScanResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSessionScanResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSessionScanResultResponse setBody(GetSessionScanResultResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSessionScanResultResponseBody getBody() {
        return this.body;
    }

}
