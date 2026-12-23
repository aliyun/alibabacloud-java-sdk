// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetLoopieArtifactDownloadUrlResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetLoopieArtifactDownloadUrlResponseBody body;

    public static GetLoopieArtifactDownloadUrlResponse build(java.util.Map<String, ?> map) throws Exception {
        GetLoopieArtifactDownloadUrlResponse self = new GetLoopieArtifactDownloadUrlResponse();
        return TeaModel.build(map, self);
    }

    public GetLoopieArtifactDownloadUrlResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetLoopieArtifactDownloadUrlResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetLoopieArtifactDownloadUrlResponse setBody(GetLoopieArtifactDownloadUrlResponseBody body) {
        this.body = body;
        return this;
    }
    public GetLoopieArtifactDownloadUrlResponseBody getBody() {
        return this.body;
    }

}
