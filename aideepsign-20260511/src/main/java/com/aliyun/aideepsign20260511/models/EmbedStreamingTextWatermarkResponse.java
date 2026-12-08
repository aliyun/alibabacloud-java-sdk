// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class EmbedStreamingTextWatermarkResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EmbedStreamingTextWatermarkResponseBody body;

    public static EmbedStreamingTextWatermarkResponse build(java.util.Map<String, ?> map) throws Exception {
        EmbedStreamingTextWatermarkResponse self = new EmbedStreamingTextWatermarkResponse();
        return TeaModel.build(map, self);
    }

    public EmbedStreamingTextWatermarkResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EmbedStreamingTextWatermarkResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EmbedStreamingTextWatermarkResponse setBody(EmbedStreamingTextWatermarkResponseBody body) {
        this.body = body;
        return this;
    }
    public EmbedStreamingTextWatermarkResponseBody getBody() {
        return this.body;
    }

}
