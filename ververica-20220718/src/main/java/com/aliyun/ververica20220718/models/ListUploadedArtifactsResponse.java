// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class ListUploadedArtifactsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListUploadedArtifactsResponseBody body;

    public static ListUploadedArtifactsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListUploadedArtifactsResponse self = new ListUploadedArtifactsResponse();
        return TeaModel.build(map, self);
    }

    public ListUploadedArtifactsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListUploadedArtifactsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListUploadedArtifactsResponse setBody(ListUploadedArtifactsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListUploadedArtifactsResponseBody getBody() {
        return this.body;
    }

}
