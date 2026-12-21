// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CancelEmbodiedOperatorTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CancelEmbodiedOperatorTaskResponseBody body;

    public static CancelEmbodiedOperatorTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        CancelEmbodiedOperatorTaskResponse self = new CancelEmbodiedOperatorTaskResponse();
        return TeaModel.build(map, self);
    }

    public CancelEmbodiedOperatorTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CancelEmbodiedOperatorTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CancelEmbodiedOperatorTaskResponse setBody(CancelEmbodiedOperatorTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public CancelEmbodiedOperatorTaskResponseBody getBody() {
        return this.body;
    }

}
