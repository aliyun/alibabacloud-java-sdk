// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpDeleteTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpDeleteTaskResponseBody body;

    public static SddpDeleteTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpDeleteTaskResponse self = new SddpDeleteTaskResponse();
        return TeaModel.build(map, self);
    }

    public SddpDeleteTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpDeleteTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpDeleteTaskResponse setBody(SddpDeleteTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpDeleteTaskResponseBody getBody() {
        return this.body;
    }

}
