// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetAiFunctionResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAiFunctionResultResponseBody body;

    public static GetAiFunctionResultResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAiFunctionResultResponse self = new GetAiFunctionResultResponse();
        return TeaModel.build(map, self);
    }

    public GetAiFunctionResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAiFunctionResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAiFunctionResultResponse setBody(GetAiFunctionResultResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAiFunctionResultResponseBody getBody() {
        return this.body;
    }

}
