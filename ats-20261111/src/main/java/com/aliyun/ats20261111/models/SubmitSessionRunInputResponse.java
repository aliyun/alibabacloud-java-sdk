// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class SubmitSessionRunInputResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitSessionRunInputResponseBody body;

    public static SubmitSessionRunInputResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitSessionRunInputResponse self = new SubmitSessionRunInputResponse();
        return TeaModel.build(map, self);
    }

    public SubmitSessionRunInputResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitSessionRunInputResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitSessionRunInputResponse setBody(SubmitSessionRunInputResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitSessionRunInputResponseBody getBody() {
        return this.body;
    }

}
