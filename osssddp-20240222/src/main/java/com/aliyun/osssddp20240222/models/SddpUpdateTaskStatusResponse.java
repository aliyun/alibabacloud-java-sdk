// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpUpdateTaskStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpUpdateTaskStatusResponseBody body;

    public static SddpUpdateTaskStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpUpdateTaskStatusResponse self = new SddpUpdateTaskStatusResponse();
        return TeaModel.build(map, self);
    }

    public SddpUpdateTaskStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpUpdateTaskStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpUpdateTaskStatusResponse setBody(SddpUpdateTaskStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpUpdateTaskStatusResponseBody getBody() {
        return this.body;
    }

}
