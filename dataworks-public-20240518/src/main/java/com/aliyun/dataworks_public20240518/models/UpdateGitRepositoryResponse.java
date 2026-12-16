// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateGitRepositoryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateGitRepositoryResponseBody body;

    public static UpdateGitRepositoryResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateGitRepositoryResponse self = new UpdateGitRepositoryResponse();
        return TeaModel.build(map, self);
    }

    public UpdateGitRepositoryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateGitRepositoryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateGitRepositoryResponse setBody(UpdateGitRepositoryResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateGitRepositoryResponseBody getBody() {
        return this.body;
    }

}
