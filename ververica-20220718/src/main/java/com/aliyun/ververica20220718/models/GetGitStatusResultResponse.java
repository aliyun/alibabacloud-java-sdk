// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetGitStatusResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetGitStatusResultResponseBody body;

    public static GetGitStatusResultResponse build(java.util.Map<String, ?> map) throws Exception {
        GetGitStatusResultResponse self = new GetGitStatusResultResponse();
        return TeaModel.build(map, self);
    }

    public GetGitStatusResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetGitStatusResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetGitStatusResultResponse setBody(GetGitStatusResultResponseBody body) {
        this.body = body;
        return this;
    }
    public GetGitStatusResultResponseBody getBody() {
        return this.body;
    }

}
