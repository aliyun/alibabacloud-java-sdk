// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwen2bscan20261109.models;

import com.aliyun.tea.*;

public class QwenScanOcrResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QwenScanOcrResponseBody body;

    public static QwenScanOcrResponse build(java.util.Map<String, ?> map) throws Exception {
        QwenScanOcrResponse self = new QwenScanOcrResponse();
        return TeaModel.build(map, self);
    }

    public QwenScanOcrResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QwenScanOcrResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QwenScanOcrResponse setBody(QwenScanOcrResponseBody body) {
        this.body = body;
        return this;
    }
    public QwenScanOcrResponseBody getBody() {
        return this.body;
    }

}
