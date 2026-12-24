// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwen2bscan20261109.models;

import com.aliyun.tea.*;

public class QwenScanDocResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QwenScanDocResponseBody body;

    public static QwenScanDocResponse build(java.util.Map<String, ?> map) throws Exception {
        QwenScanDocResponse self = new QwenScanDocResponse();
        return TeaModel.build(map, self);
    }

    public QwenScanDocResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QwenScanDocResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QwenScanDocResponse setBody(QwenScanDocResponseBody body) {
        this.body = body;
        return this;
    }
    public QwenScanDocResponseBody getBody() {
        return this.body;
    }

}
