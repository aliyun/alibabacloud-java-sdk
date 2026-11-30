// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ListVideoAutoFlipJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListVideoAutoFlipJobResponseBody body;

    public static ListVideoAutoFlipJobResponse build(java.util.Map<String, ?> map) throws Exception {
        ListVideoAutoFlipJobResponse self = new ListVideoAutoFlipJobResponse();
        return TeaModel.build(map, self);
    }

    public ListVideoAutoFlipJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListVideoAutoFlipJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListVideoAutoFlipJobResponse setBody(ListVideoAutoFlipJobResponseBody body) {
        this.body = body;
        return this;
    }
    public ListVideoAutoFlipJobResponseBody getBody() {
        return this.body;
    }

}
