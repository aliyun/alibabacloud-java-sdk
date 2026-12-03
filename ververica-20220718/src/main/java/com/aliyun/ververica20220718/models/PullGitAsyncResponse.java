// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class PullGitAsyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PullGitAsyncResponseBody body;

    public static PullGitAsyncResponse build(java.util.Map<String, ?> map) throws Exception {
        PullGitAsyncResponse self = new PullGitAsyncResponse();
        return TeaModel.build(map, self);
    }

    public PullGitAsyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PullGitAsyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PullGitAsyncResponse setBody(PullGitAsyncResponseBody body) {
        this.body = body;
        return this;
    }
    public PullGitAsyncResponseBody getBody() {
        return this.body;
    }

}
