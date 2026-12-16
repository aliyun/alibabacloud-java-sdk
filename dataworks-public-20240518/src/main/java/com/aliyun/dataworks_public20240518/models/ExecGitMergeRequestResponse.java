// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ExecGitMergeRequestResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ExecGitMergeRequestResponseBody body;

    public static ExecGitMergeRequestResponse build(java.util.Map<String, ?> map) throws Exception {
        ExecGitMergeRequestResponse self = new ExecGitMergeRequestResponse();
        return TeaModel.build(map, self);
    }

    public ExecGitMergeRequestResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ExecGitMergeRequestResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ExecGitMergeRequestResponse setBody(ExecGitMergeRequestResponseBody body) {
        this.body = body;
        return this;
    }
    public ExecGitMergeRequestResponseBody getBody() {
        return this.body;
    }

}
