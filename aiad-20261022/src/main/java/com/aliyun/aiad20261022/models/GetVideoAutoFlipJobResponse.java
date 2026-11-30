// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetVideoAutoFlipJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetVideoAutoFlipJobResponseBody body;

    public static GetVideoAutoFlipJobResponse build(java.util.Map<String, ?> map) throws Exception {
        GetVideoAutoFlipJobResponse self = new GetVideoAutoFlipJobResponse();
        return TeaModel.build(map, self);
    }

    public GetVideoAutoFlipJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetVideoAutoFlipJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetVideoAutoFlipJobResponse setBody(GetVideoAutoFlipJobResponseBody body) {
        this.body = body;
        return this;
    }
    public GetVideoAutoFlipJobResponseBody getBody() {
        return this.body;
    }

}
