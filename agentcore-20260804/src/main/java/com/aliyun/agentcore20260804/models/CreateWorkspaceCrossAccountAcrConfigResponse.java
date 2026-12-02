// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateWorkspaceCrossAccountAcrConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateWorkspaceCrossAccountAcrConfigResponseBody body;

    public static CreateWorkspaceCrossAccountAcrConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkspaceCrossAccountAcrConfigResponse self = new CreateWorkspaceCrossAccountAcrConfigResponse();
        return TeaModel.build(map, self);
    }

    public CreateWorkspaceCrossAccountAcrConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateWorkspaceCrossAccountAcrConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateWorkspaceCrossAccountAcrConfigResponse setBody(CreateWorkspaceCrossAccountAcrConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateWorkspaceCrossAccountAcrConfigResponseBody getBody() {
        return this.body;
    }

}
