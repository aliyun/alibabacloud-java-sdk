// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetGitMergeRequestResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetGitMergeRequestResponseBody body;

    public static GetGitMergeRequestResponse build(java.util.Map<String, ?> map) throws Exception {
        GetGitMergeRequestResponse self = new GetGitMergeRequestResponse();
        return TeaModel.build(map, self);
    }

    public GetGitMergeRequestResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetGitMergeRequestResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetGitMergeRequestResponse setBody(GetGitMergeRequestResponseBody body) {
        this.body = body;
        return this;
    }
    public GetGitMergeRequestResponseBody getBody() {
        return this.body;
    }

}
