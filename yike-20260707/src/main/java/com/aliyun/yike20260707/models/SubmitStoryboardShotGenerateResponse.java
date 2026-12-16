// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardShotGenerateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitStoryboardShotGenerateResponseBody body;

    public static SubmitStoryboardShotGenerateResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardShotGenerateResponse self = new SubmitStoryboardShotGenerateResponse();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardShotGenerateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitStoryboardShotGenerateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitStoryboardShotGenerateResponse setBody(SubmitStoryboardShotGenerateResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitStoryboardShotGenerateResponseBody getBody() {
        return this.body;
    }

}
