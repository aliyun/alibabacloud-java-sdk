// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardScriptGenerateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitStoryboardScriptGenerateResponseBody body;

    public static SubmitStoryboardScriptGenerateResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardScriptGenerateResponse self = new SubmitStoryboardScriptGenerateResponse();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardScriptGenerateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitStoryboardScriptGenerateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitStoryboardScriptGenerateResponse setBody(SubmitStoryboardScriptGenerateResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitStoryboardScriptGenerateResponseBody getBody() {
        return this.body;
    }

}
