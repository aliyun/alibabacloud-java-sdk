// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetAgentFilePreviewResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAgentFilePreviewResponseBody body;

    public static GetAgentFilePreviewResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAgentFilePreviewResponse self = new GetAgentFilePreviewResponse();
        return TeaModel.build(map, self);
    }

    public GetAgentFilePreviewResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAgentFilePreviewResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAgentFilePreviewResponse setBody(GetAgentFilePreviewResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAgentFilePreviewResponseBody getBody() {
        return this.body;
    }

}
