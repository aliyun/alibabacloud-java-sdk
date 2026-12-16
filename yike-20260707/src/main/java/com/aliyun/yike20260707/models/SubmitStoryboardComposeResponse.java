// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardComposeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitStoryboardComposeResponseBody body;

    public static SubmitStoryboardComposeResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardComposeResponse self = new SubmitStoryboardComposeResponse();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardComposeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitStoryboardComposeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitStoryboardComposeResponse setBody(SubmitStoryboardComposeResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitStoryboardComposeResponseBody getBody() {
        return this.body;
    }

}
