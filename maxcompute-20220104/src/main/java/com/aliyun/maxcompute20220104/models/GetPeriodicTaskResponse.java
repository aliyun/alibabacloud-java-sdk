// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetPeriodicTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetPeriodicTaskResponseBody body;

    public static GetPeriodicTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        GetPeriodicTaskResponse self = new GetPeriodicTaskResponse();
        return TeaModel.build(map, self);
    }

    public GetPeriodicTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetPeriodicTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetPeriodicTaskResponse setBody(GetPeriodicTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public GetPeriodicTaskResponseBody getBody() {
        return this.body;
    }

}
