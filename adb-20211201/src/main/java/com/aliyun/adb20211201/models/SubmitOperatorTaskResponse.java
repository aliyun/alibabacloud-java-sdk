// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class SubmitOperatorTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitOperatorTaskResponseBody body;

    public static SubmitOperatorTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitOperatorTaskResponse self = new SubmitOperatorTaskResponse();
        return TeaModel.build(map, self);
    }

    public SubmitOperatorTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitOperatorTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitOperatorTaskResponse setBody(SubmitOperatorTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitOperatorTaskResponseBody getBody() {
        return this.body;
    }

}
