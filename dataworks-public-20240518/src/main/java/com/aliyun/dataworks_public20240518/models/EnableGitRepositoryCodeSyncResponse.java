// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class EnableGitRepositoryCodeSyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableGitRepositoryCodeSyncResponseBody body;

    public static EnableGitRepositoryCodeSyncResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableGitRepositoryCodeSyncResponse self = new EnableGitRepositoryCodeSyncResponse();
        return TeaModel.build(map, self);
    }

    public EnableGitRepositoryCodeSyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableGitRepositoryCodeSyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableGitRepositoryCodeSyncResponse setBody(EnableGitRepositoryCodeSyncResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableGitRepositoryCodeSyncResponseBody getBody() {
        return this.body;
    }

}
