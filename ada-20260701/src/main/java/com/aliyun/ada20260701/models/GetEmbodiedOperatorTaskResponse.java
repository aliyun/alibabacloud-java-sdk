// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetEmbodiedOperatorTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetEmbodiedOperatorTaskResponseBody body;

    public static GetEmbodiedOperatorTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        GetEmbodiedOperatorTaskResponse self = new GetEmbodiedOperatorTaskResponse();
        return TeaModel.build(map, self);
    }

    public GetEmbodiedOperatorTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetEmbodiedOperatorTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetEmbodiedOperatorTaskResponse setBody(GetEmbodiedOperatorTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public GetEmbodiedOperatorTaskResponseBody getBody() {
        return this.body;
    }

}
