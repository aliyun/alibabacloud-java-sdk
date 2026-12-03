// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetSliderCaptchaPageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSliderCaptchaPageResponseBody body;

    public static GetSliderCaptchaPageResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSliderCaptchaPageResponse self = new GetSliderCaptchaPageResponse();
        return TeaModel.build(map, self);
    }

    public GetSliderCaptchaPageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSliderCaptchaPageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSliderCaptchaPageResponse setBody(GetSliderCaptchaPageResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSliderCaptchaPageResponseBody getBody() {
        return this.body;
    }

}
