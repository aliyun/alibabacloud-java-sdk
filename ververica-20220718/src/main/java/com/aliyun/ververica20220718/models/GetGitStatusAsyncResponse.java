// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetGitStatusAsyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetGitStatusAsyncResponseBody body;

    public static GetGitStatusAsyncResponse build(java.util.Map<String, ?> map) throws Exception {
        GetGitStatusAsyncResponse self = new GetGitStatusAsyncResponse();
        return TeaModel.build(map, self);
    }

    public GetGitStatusAsyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetGitStatusAsyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetGitStatusAsyncResponse setBody(GetGitStatusAsyncResponseBody body) {
        this.body = body;
        return this;
    }
    public GetGitStatusAsyncResponseBody getBody() {
        return this.body;
    }

}
