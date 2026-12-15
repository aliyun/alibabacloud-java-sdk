// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class RegenerateSourceModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RegenerateSourceModelResponseBody body;

    public static RegenerateSourceModelResponse build(java.util.Map<String, ?> map) throws Exception {
        RegenerateSourceModelResponse self = new RegenerateSourceModelResponse();
        return TeaModel.build(map, self);
    }

    public RegenerateSourceModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RegenerateSourceModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RegenerateSourceModelResponse setBody(RegenerateSourceModelResponseBody body) {
        this.body = body;
        return this;
    }
    public RegenerateSourceModelResponseBody getBody() {
        return this.body;
    }

}
