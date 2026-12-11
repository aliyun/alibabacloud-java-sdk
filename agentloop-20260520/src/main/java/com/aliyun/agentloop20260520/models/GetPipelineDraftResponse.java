// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetPipelineDraftResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetPipelineDraftResponseBody body;

    public static GetPipelineDraftResponse build(java.util.Map<String, ?> map) throws Exception {
        GetPipelineDraftResponse self = new GetPipelineDraftResponse();
        return TeaModel.build(map, self);
    }

    public GetPipelineDraftResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetPipelineDraftResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetPipelineDraftResponse setBody(GetPipelineDraftResponseBody body) {
        this.body = body;
        return this;
    }
    public GetPipelineDraftResponseBody getBody() {
        return this.body;
    }

}
