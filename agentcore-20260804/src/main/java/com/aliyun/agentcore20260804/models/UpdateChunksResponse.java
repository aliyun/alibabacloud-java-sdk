// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateChunksResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateChunksResponseBody body;

    public static UpdateChunksResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateChunksResponse self = new UpdateChunksResponse();
        return TeaModel.build(map, self);
    }

    public UpdateChunksResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateChunksResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateChunksResponse setBody(UpdateChunksResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateChunksResponseBody getBody() {
        return this.body;
    }

}
