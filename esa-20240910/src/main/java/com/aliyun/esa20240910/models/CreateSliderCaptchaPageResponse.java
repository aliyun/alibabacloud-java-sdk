// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateSliderCaptchaPageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateSliderCaptchaPageResponseBody body;

    public static CreateSliderCaptchaPageResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateSliderCaptchaPageResponse self = new CreateSliderCaptchaPageResponse();
        return TeaModel.build(map, self);
    }

    public CreateSliderCaptchaPageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateSliderCaptchaPageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateSliderCaptchaPageResponse setBody(CreateSliderCaptchaPageResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateSliderCaptchaPageResponseBody getBody() {
        return this.body;
    }

}
