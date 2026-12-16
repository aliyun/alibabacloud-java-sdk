// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ForceDeleteSourceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ForceDeleteSourceResponseBody body;

    public static ForceDeleteSourceResponse build(java.util.Map<String, ?> map) throws Exception {
        ForceDeleteSourceResponse self = new ForceDeleteSourceResponse();
        return TeaModel.build(map, self);
    }

    public ForceDeleteSourceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ForceDeleteSourceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ForceDeleteSourceResponse setBody(ForceDeleteSourceResponseBody body) {
        this.body = body;
        return this;
    }
    public ForceDeleteSourceResponseBody getBody() {
        return this.body;
    }

}
