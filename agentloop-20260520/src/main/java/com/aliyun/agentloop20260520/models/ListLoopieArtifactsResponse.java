// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListLoopieArtifactsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListLoopieArtifactsResponseBody body;

    public static ListLoopieArtifactsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListLoopieArtifactsResponse self = new ListLoopieArtifactsResponse();
        return TeaModel.build(map, self);
    }

    public ListLoopieArtifactsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListLoopieArtifactsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListLoopieArtifactsResponse setBody(ListLoopieArtifactsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListLoopieArtifactsResponseBody getBody() {
        return this.body;
    }

}
