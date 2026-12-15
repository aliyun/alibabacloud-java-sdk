// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetSourceModelStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSourceModelStatusResponseBody body;

    public static GetSourceModelStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSourceModelStatusResponse self = new GetSourceModelStatusResponse();
        return TeaModel.build(map, self);
    }

    public GetSourceModelStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSourceModelStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSourceModelStatusResponse setBody(GetSourceModelStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSourceModelStatusResponseBody getBody() {
        return this.body;
    }

}
