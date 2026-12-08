// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class EmbedTextWatermarkResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EmbedTextWatermarkResponseBody body;

    public static EmbedTextWatermarkResponse build(java.util.Map<String, ?> map) throws Exception {
        EmbedTextWatermarkResponse self = new EmbedTextWatermarkResponse();
        return TeaModel.build(map, self);
    }

    public EmbedTextWatermarkResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EmbedTextWatermarkResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EmbedTextWatermarkResponse setBody(EmbedTextWatermarkResponseBody body) {
        this.body = body;
        return this;
    }
    public EmbedTextWatermarkResponseBody getBody() {
        return this.body;
    }

}
