// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateGitMergeRequestResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateGitMergeRequestResponseBody body;

    public static CreateGitMergeRequestResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateGitMergeRequestResponse self = new CreateGitMergeRequestResponse();
        return TeaModel.build(map, self);
    }

    public CreateGitMergeRequestResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateGitMergeRequestResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateGitMergeRequestResponse setBody(CreateGitMergeRequestResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateGitMergeRequestResponseBody getBody() {
        return this.body;
    }

}
