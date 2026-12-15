// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class UpdateCopilotSessionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateCopilotSessionResponseBody body;

    public static UpdateCopilotSessionResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateCopilotSessionResponse self = new UpdateCopilotSessionResponse();
        return TeaModel.build(map, self);
    }

    public UpdateCopilotSessionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateCopilotSessionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateCopilotSessionResponse setBody(UpdateCopilotSessionResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateCopilotSessionResponseBody getBody() {
        return this.body;
    }

}
