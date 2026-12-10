// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetTestObjectCaseResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTestObjectCaseResponseBody body;

    public static GetTestObjectCaseResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTestObjectCaseResponse self = new GetTestObjectCaseResponse();
        return TeaModel.build(map, self);
    }

    public GetTestObjectCaseResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTestObjectCaseResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTestObjectCaseResponse setBody(GetTestObjectCaseResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTestObjectCaseResponseBody getBody() {
        return this.body;
    }

}
