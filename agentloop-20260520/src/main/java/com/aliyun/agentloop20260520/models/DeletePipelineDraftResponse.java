// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class DeletePipelineDraftResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeletePipelineDraftResponseBody body;

    public static DeletePipelineDraftResponse build(java.util.Map<String, ?> map) throws Exception {
        DeletePipelineDraftResponse self = new DeletePipelineDraftResponse();
        return TeaModel.build(map, self);
    }

    public DeletePipelineDraftResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeletePipelineDraftResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeletePipelineDraftResponse setBody(DeletePipelineDraftResponseBody body) {
        this.body = body;
        return this;
    }
    public DeletePipelineDraftResponseBody getBody() {
        return this.body;
    }

}
