// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class ResolveGitConflictAsyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ResolveGitConflictAsyncResponseBody body;

    public static ResolveGitConflictAsyncResponse build(java.util.Map<String, ?> map) throws Exception {
        ResolveGitConflictAsyncResponse self = new ResolveGitConflictAsyncResponse();
        return TeaModel.build(map, self);
    }

    public ResolveGitConflictAsyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ResolveGitConflictAsyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ResolveGitConflictAsyncResponse setBody(ResolveGitConflictAsyncResponseBody body) {
        this.body = body;
        return this;
    }
    public ResolveGitConflictAsyncResponseBody getBody() {
        return this.body;
    }

}
