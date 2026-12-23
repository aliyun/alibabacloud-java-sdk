// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateLoopieArtifactUploadTokenResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateLoopieArtifactUploadTokenResponseBody body;

    public static CreateLoopieArtifactUploadTokenResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateLoopieArtifactUploadTokenResponse self = new CreateLoopieArtifactUploadTokenResponse();
        return TeaModel.build(map, self);
    }

    public CreateLoopieArtifactUploadTokenResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateLoopieArtifactUploadTokenResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateLoopieArtifactUploadTokenResponse setBody(CreateLoopieArtifactUploadTokenResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateLoopieArtifactUploadTokenResponseBody getBody() {
        return this.body;
    }

}
