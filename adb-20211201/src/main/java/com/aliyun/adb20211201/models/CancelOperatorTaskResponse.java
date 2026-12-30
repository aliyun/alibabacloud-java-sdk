// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class CancelOperatorTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CancelOperatorTaskResponseBody body;

    public static CancelOperatorTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        CancelOperatorTaskResponse self = new CancelOperatorTaskResponse();
        return TeaModel.build(map, self);
    }

    public CancelOperatorTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CancelOperatorTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CancelOperatorTaskResponse setBody(CancelOperatorTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public CancelOperatorTaskResponseBody getBody() {
        return this.body;
    }

}
