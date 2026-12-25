// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ImageTranslationGenerativeAsyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ImageTranslationGenerativeAsyncResponseBody body;

    public static ImageTranslationGenerativeAsyncResponse build(java.util.Map<String, ?> map) throws Exception {
        ImageTranslationGenerativeAsyncResponse self = new ImageTranslationGenerativeAsyncResponse();
        return TeaModel.build(map, self);
    }

    public ImageTranslationGenerativeAsyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ImageTranslationGenerativeAsyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ImageTranslationGenerativeAsyncResponse setBody(ImageTranslationGenerativeAsyncResponseBody body) {
        this.body = body;
        return this;
    }
    public ImageTranslationGenerativeAsyncResponseBody getBody() {
        return this.body;
    }

}
