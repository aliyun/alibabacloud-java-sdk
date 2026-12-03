// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RespondAgentActionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RespondAgentActionResponseBody body;

    public static RespondAgentActionResponse build(java.util.Map<String, ?> map) throws Exception {
        RespondAgentActionResponse self = new RespondAgentActionResponse();
        return TeaModel.build(map, self);
    }

    public RespondAgentActionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RespondAgentActionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RespondAgentActionResponse setBody(RespondAgentActionResponseBody body) {
        this.body = body;
        return this;
    }
    public RespondAgentActionResponseBody getBody() {
        return this.body;
    }

}
