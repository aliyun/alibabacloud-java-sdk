// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class EmbedMultiChannelTextWatermarkResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EmbedMultiChannelTextWatermarkResponseBody body;

    public static EmbedMultiChannelTextWatermarkResponse build(java.util.Map<String, ?> map) throws Exception {
        EmbedMultiChannelTextWatermarkResponse self = new EmbedMultiChannelTextWatermarkResponse();
        return TeaModel.build(map, self);
    }

    public EmbedMultiChannelTextWatermarkResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EmbedMultiChannelTextWatermarkResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EmbedMultiChannelTextWatermarkResponse setBody(EmbedMultiChannelTextWatermarkResponseBody body) {
        this.body = body;
        return this;
    }
    public EmbedMultiChannelTextWatermarkResponseBody getBody() {
        return this.body;
    }

}
