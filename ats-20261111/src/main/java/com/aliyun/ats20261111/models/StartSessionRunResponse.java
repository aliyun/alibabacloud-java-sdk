// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class StartSessionRunResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public StartSessionRunResponseBody body;

    public static StartSessionRunResponse build(java.util.Map<String, ?> map) throws Exception {
        StartSessionRunResponse self = new StartSessionRunResponse();
        return TeaModel.build(map, self);
    }

    public StartSessionRunResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public StartSessionRunResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public StartSessionRunResponse setBody(StartSessionRunResponseBody body) {
        this.body = body;
        return this;
    }
    public StartSessionRunResponseBody getBody() {
        return this.body;
    }

}
