// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateSliderCaptchaPageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateSliderCaptchaPageResponseBody body;

    public static UpdateSliderCaptchaPageResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateSliderCaptchaPageResponse self = new UpdateSliderCaptchaPageResponse();
        return TeaModel.build(map, self);
    }

    public UpdateSliderCaptchaPageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateSliderCaptchaPageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateSliderCaptchaPageResponse setBody(UpdateSliderCaptchaPageResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateSliderCaptchaPageResponseBody getBody() {
        return this.body;
    }

}
