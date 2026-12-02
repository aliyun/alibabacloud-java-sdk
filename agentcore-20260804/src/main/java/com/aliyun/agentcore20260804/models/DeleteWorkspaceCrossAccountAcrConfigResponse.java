// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class DeleteWorkspaceCrossAccountAcrConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteWorkspaceCrossAccountAcrConfigResponseBody body;

    public static DeleteWorkspaceCrossAccountAcrConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteWorkspaceCrossAccountAcrConfigResponse self = new DeleteWorkspaceCrossAccountAcrConfigResponse();
        return TeaModel.build(map, self);
    }

    public DeleteWorkspaceCrossAccountAcrConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteWorkspaceCrossAccountAcrConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteWorkspaceCrossAccountAcrConfigResponse setBody(DeleteWorkspaceCrossAccountAcrConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteWorkspaceCrossAccountAcrConfigResponseBody getBody() {
        return this.body;
    }

}
