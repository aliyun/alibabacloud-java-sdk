// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetPullGitResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetPullGitResultResponseBody body;

    public static GetPullGitResultResponse build(java.util.Map<String, ?> map) throws Exception {
        GetPullGitResultResponse self = new GetPullGitResultResponse();
        return TeaModel.build(map, self);
    }

    public GetPullGitResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetPullGitResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetPullGitResultResponse setBody(GetPullGitResultResponseBody body) {
        this.body = body;
        return this;
    }
    public GetPullGitResultResponseBody getBody() {
        return this.body;
    }

}
