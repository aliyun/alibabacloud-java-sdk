// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetTestingTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTestingTaskResponseBody body;

    public static GetTestingTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTestingTaskResponse self = new GetTestingTaskResponse();
        return TeaModel.build(map, self);
    }

    public GetTestingTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTestingTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTestingTaskResponse setBody(GetTestingTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTestingTaskResponseBody getBody() {
        return this.body;
    }

}
