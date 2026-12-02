// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateWorkspaceCrossAccountAcrConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateWorkspaceCrossAccountAcrConfigResponseBody body;

    public static UpdateWorkspaceCrossAccountAcrConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateWorkspaceCrossAccountAcrConfigResponse self = new UpdateWorkspaceCrossAccountAcrConfigResponse();
        return TeaModel.build(map, self);
    }

    public UpdateWorkspaceCrossAccountAcrConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateWorkspaceCrossAccountAcrConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateWorkspaceCrossAccountAcrConfigResponse setBody(UpdateWorkspaceCrossAccountAcrConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateWorkspaceCrossAccountAcrConfigResponseBody getBody() {
        return this.body;
    }

}
