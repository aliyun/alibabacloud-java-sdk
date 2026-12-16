// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class DeleteGitRepositoryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteGitRepositoryResponseBody body;

    public static DeleteGitRepositoryResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteGitRepositoryResponse self = new DeleteGitRepositoryResponse();
        return TeaModel.build(map, self);
    }

    public DeleteGitRepositoryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteGitRepositoryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteGitRepositoryResponse setBody(DeleteGitRepositoryResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteGitRepositoryResponseBody getBody() {
        return this.body;
    }

}
