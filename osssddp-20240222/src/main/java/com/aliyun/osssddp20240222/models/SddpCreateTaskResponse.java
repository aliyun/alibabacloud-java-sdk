// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpCreateTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpCreateTaskResponseBody body;

    public static SddpCreateTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpCreateTaskResponse self = new SddpCreateTaskResponse();
        return TeaModel.build(map, self);
    }

    public SddpCreateTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpCreateTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpCreateTaskResponse setBody(SddpCreateTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpCreateTaskResponseBody getBody() {
        return this.body;
    }

}
