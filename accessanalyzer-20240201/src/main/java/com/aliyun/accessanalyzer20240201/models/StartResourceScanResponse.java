// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class StartResourceScanResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public StartResourceScanResponseBody body;

    public static StartResourceScanResponse build(java.util.Map<String, ?> map) throws Exception {
        StartResourceScanResponse self = new StartResourceScanResponse();
        return TeaModel.build(map, self);
    }

    public StartResourceScanResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public StartResourceScanResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public StartResourceScanResponse setBody(StartResourceScanResponseBody body) {
        this.body = body;
        return this;
    }
    public StartResourceScanResponseBody getBody() {
        return this.body;
    }

}
