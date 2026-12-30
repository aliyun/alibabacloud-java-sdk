// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetOperatorTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetOperatorTaskResponseBody body;

    public static GetOperatorTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        GetOperatorTaskResponse self = new GetOperatorTaskResponse();
        return TeaModel.build(map, self);
    }

    public GetOperatorTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetOperatorTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetOperatorTaskResponse setBody(GetOperatorTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public GetOperatorTaskResponseBody getBody() {
        return this.body;
    }

}
