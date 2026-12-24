// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpGetTaskResponseBody body;

    public static SddpGetTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpGetTaskResponse self = new SddpGetTaskResponse();
        return TeaModel.build(map, self);
    }

    public SddpGetTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpGetTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpGetTaskResponse setBody(SddpGetTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpGetTaskResponseBody getBody() {
        return this.body;
    }

}
