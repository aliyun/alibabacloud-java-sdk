// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ProcessProtectedOriginalResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ProcessProtectedOriginalResponseBody body;

    public static ProcessProtectedOriginalResponse build(java.util.Map<String, ?> map) throws Exception {
        ProcessProtectedOriginalResponse self = new ProcessProtectedOriginalResponse();
        return TeaModel.build(map, self);
    }

    public ProcessProtectedOriginalResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ProcessProtectedOriginalResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ProcessProtectedOriginalResponse setBody(ProcessProtectedOriginalResponseBody body) {
        this.body = body;
        return this;
    }
    public ProcessProtectedOriginalResponseBody getBody() {
        return this.body;
    }

}
