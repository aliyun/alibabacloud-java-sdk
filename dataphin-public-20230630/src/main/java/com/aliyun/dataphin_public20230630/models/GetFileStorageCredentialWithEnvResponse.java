// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetFileStorageCredentialWithEnvResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetFileStorageCredentialWithEnvResponseBody body;

    public static GetFileStorageCredentialWithEnvResponse build(java.util.Map<String, ?> map) throws Exception {
        GetFileStorageCredentialWithEnvResponse self = new GetFileStorageCredentialWithEnvResponse();
        return TeaModel.build(map, self);
    }

    public GetFileStorageCredentialWithEnvResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetFileStorageCredentialWithEnvResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetFileStorageCredentialWithEnvResponse setBody(GetFileStorageCredentialWithEnvResponseBody body) {
        this.body = body;
        return this;
    }
    public GetFileStorageCredentialWithEnvResponseBody getBody() {
        return this.body;
    }

}
