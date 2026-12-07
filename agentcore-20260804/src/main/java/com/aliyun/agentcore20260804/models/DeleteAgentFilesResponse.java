// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class DeleteAgentFilesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteAgentFilesResponseBody body;

    public static DeleteAgentFilesResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteAgentFilesResponse self = new DeleteAgentFilesResponse();
        return TeaModel.build(map, self);
    }

    public DeleteAgentFilesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteAgentFilesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteAgentFilesResponse setBody(DeleteAgentFilesResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteAgentFilesResponseBody getBody() {
        return this.body;
    }

}
