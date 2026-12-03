// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class FetchGitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public FetchGitResponseBody body;

    public static FetchGitResponse build(java.util.Map<String, ?> map) throws Exception {
        FetchGitResponse self = new FetchGitResponse();
        return TeaModel.build(map, self);
    }

    public FetchGitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public FetchGitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public FetchGitResponse setBody(FetchGitResponseBody body) {
        this.body = body;
        return this;
    }
    public FetchGitResponseBody getBody() {
        return this.body;
    }

}
