// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class PreviewTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PreviewTableResponseBody body;

    public static PreviewTableResponse build(java.util.Map<String, ?> map) throws Exception {
        PreviewTableResponse self = new PreviewTableResponse();
        return TeaModel.build(map, self);
    }

    public PreviewTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PreviewTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PreviewTableResponse setBody(PreviewTableResponseBody body) {
        this.body = body;
        return this;
    }
    public PreviewTableResponseBody getBody() {
        return this.body;
    }

}
