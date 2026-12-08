// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class ExtractTextWatermarkResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ExtractTextWatermarkResponseBody body;

    public static ExtractTextWatermarkResponse build(java.util.Map<String, ?> map) throws Exception {
        ExtractTextWatermarkResponse self = new ExtractTextWatermarkResponse();
        return TeaModel.build(map, self);
    }

    public ExtractTextWatermarkResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ExtractTextWatermarkResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ExtractTextWatermarkResponse setBody(ExtractTextWatermarkResponseBody body) {
        this.body = body;
        return this;
    }
    public ExtractTextWatermarkResponseBody getBody() {
        return this.body;
    }

}
