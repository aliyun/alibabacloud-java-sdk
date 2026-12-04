// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ApproveOsMigrationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ApproveOsMigrationResponseBody body;

    public static ApproveOsMigrationResponse build(java.util.Map<String, ?> map) throws Exception {
        ApproveOsMigrationResponse self = new ApproveOsMigrationResponse();
        return TeaModel.build(map, self);
    }

    public ApproveOsMigrationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ApproveOsMigrationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ApproveOsMigrationResponse setBody(ApproveOsMigrationResponseBody body) {
        this.body = body;
        return this;
    }
    public ApproveOsMigrationResponseBody getBody() {
        return this.body;
    }

}
