// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class DisableGitRepositoryCodeSyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DisableGitRepositoryCodeSyncResponseBody body;

    public static DisableGitRepositoryCodeSyncResponse build(java.util.Map<String, ?> map) throws Exception {
        DisableGitRepositoryCodeSyncResponse self = new DisableGitRepositoryCodeSyncResponse();
        return TeaModel.build(map, self);
    }

    public DisableGitRepositoryCodeSyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DisableGitRepositoryCodeSyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DisableGitRepositoryCodeSyncResponse setBody(DisableGitRepositoryCodeSyncResponseBody body) {
        this.body = body;
        return this;
    }
    public DisableGitRepositoryCodeSyncResponseBody getBody() {
        return this.body;
    }

}
