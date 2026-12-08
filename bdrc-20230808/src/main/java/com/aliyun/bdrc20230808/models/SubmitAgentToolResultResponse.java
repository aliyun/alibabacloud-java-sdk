// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class SubmitAgentToolResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitAgentToolResultResponseBody body;

    public static SubmitAgentToolResultResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitAgentToolResultResponse self = new SubmitAgentToolResultResponse();
        return TeaModel.build(map, self);
    }

    public SubmitAgentToolResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitAgentToolResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitAgentToolResultResponse setBody(SubmitAgentToolResultResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitAgentToolResultResponseBody getBody() {
        return this.body;
    }

}
