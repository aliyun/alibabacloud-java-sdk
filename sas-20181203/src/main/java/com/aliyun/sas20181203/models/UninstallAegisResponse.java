// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UninstallAegisResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UninstallAegisResponseBody body;

    public static UninstallAegisResponse build(java.util.Map<String, ?> map) throws Exception {
        UninstallAegisResponse self = new UninstallAegisResponse();
        return TeaModel.build(map, self);
    }

    public UninstallAegisResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UninstallAegisResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UninstallAegisResponse setBody(UninstallAegisResponseBody body) {
        this.body = body;
        return this;
    }
    public UninstallAegisResponseBody getBody() {
        return this.body;
    }

}
