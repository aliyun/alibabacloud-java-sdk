// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteSliderCaptchaPageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteSliderCaptchaPageResponseBody body;

    public static DeleteSliderCaptchaPageResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteSliderCaptchaPageResponse self = new DeleteSliderCaptchaPageResponse();
        return TeaModel.build(map, self);
    }

    public DeleteSliderCaptchaPageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteSliderCaptchaPageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteSliderCaptchaPageResponse setBody(DeleteSliderCaptchaPageResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteSliderCaptchaPageResponseBody getBody() {
        return this.body;
    }

}
