// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetFindingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetFindingResponseBody body;

    public static GetFindingResponse build(java.util.Map<String, ?> map) throws Exception {
        GetFindingResponse self = new GetFindingResponse();
        return TeaModel.build(map, self);
    }

    public GetFindingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetFindingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetFindingResponse setBody(GetFindingResponseBody body) {
        this.body = body;
        return this;
    }
    public GetFindingResponseBody getBody() {
        return this.body;
    }

}
