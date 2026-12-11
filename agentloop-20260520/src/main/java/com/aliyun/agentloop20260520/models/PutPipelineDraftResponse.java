// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class PutPipelineDraftResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PutPipelineDraftResponseBody body;

    public static PutPipelineDraftResponse build(java.util.Map<String, ?> map) throws Exception {
        PutPipelineDraftResponse self = new PutPipelineDraftResponse();
        return TeaModel.build(map, self);
    }

    public PutPipelineDraftResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PutPipelineDraftResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PutPipelineDraftResponse setBody(PutPipelineDraftResponseBody body) {
        this.body = body;
        return this;
    }
    public PutPipelineDraftResponseBody getBody() {
        return this.body;
    }

}
