// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetGitRepositoryLogResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetGitRepositoryLogResponseBody body;

    public static GetGitRepositoryLogResponse build(java.util.Map<String, ?> map) throws Exception {
        GetGitRepositoryLogResponse self = new GetGitRepositoryLogResponse();
        return TeaModel.build(map, self);
    }

    public GetGitRepositoryLogResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetGitRepositoryLogResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetGitRepositoryLogResponse setBody(GetGitRepositoryLogResponseBody body) {
        this.body = body;
        return this;
    }
    public GetGitRepositoryLogResponseBody getBody() {
        return this.body;
    }

}
