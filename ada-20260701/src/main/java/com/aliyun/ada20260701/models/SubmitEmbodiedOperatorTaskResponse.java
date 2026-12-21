// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class SubmitEmbodiedOperatorTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitEmbodiedOperatorTaskResponseBody body;

    public static SubmitEmbodiedOperatorTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitEmbodiedOperatorTaskResponse self = new SubmitEmbodiedOperatorTaskResponse();
        return TeaModel.build(map, self);
    }

    public SubmitEmbodiedOperatorTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitEmbodiedOperatorTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitEmbodiedOperatorTaskResponse setBody(SubmitEmbodiedOperatorTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitEmbodiedOperatorTaskResponseBody getBody() {
        return this.body;
    }

}
