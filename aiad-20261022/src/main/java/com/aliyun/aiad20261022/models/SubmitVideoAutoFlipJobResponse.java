// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitVideoAutoFlipJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitVideoAutoFlipJobResponseBody body;

    public static SubmitVideoAutoFlipJobResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoAutoFlipJobResponse self = new SubmitVideoAutoFlipJobResponse();
        return TeaModel.build(map, self);
    }

    public SubmitVideoAutoFlipJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitVideoAutoFlipJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitVideoAutoFlipJobResponse setBody(SubmitVideoAutoFlipJobResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitVideoAutoFlipJobResponseBody getBody() {
        return this.body;
    }

}
