// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetTaskTypeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTaskTypeResponseBody body;

    public static GetTaskTypeResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTaskTypeResponse self = new GetTaskTypeResponse();
        return TeaModel.build(map, self);
    }

    public GetTaskTypeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTaskTypeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTaskTypeResponse setBody(GetTaskTypeResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTaskTypeResponseBody getBody() {
        return this.body;
    }

}
