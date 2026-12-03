// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class PushGitAsyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PushGitAsyncResponseBody body;

    public static PushGitAsyncResponse build(java.util.Map<String, ?> map) throws Exception {
        PushGitAsyncResponse self = new PushGitAsyncResponse();
        return TeaModel.build(map, self);
    }

    public PushGitAsyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PushGitAsyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PushGitAsyncResponse setBody(PushGitAsyncResponseBody body) {
        this.body = body;
        return this;
    }
    public PushGitAsyncResponseBody getBody() {
        return this.body;
    }

}
