// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwen2bscan20261109.models;

import com.aliyun.tea.*;

public class OpenQwenScanServiceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OpenQwenScanServiceResponseBody body;

    public static OpenQwenScanServiceResponse build(java.util.Map<String, ?> map) throws Exception {
        OpenQwenScanServiceResponse self = new OpenQwenScanServiceResponse();
        return TeaModel.build(map, self);
    }

    public OpenQwenScanServiceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OpenQwenScanServiceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OpenQwenScanServiceResponse setBody(OpenQwenScanServiceResponseBody body) {
        this.body = body;
        return this;
    }
    public OpenQwenScanServiceResponseBody getBody() {
        return this.body;
    }

}
