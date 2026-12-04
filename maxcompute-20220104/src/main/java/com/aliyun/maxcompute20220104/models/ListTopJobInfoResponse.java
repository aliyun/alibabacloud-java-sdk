// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTopJobInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListTopJobInfoResponseBody body;

    public static ListTopJobInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        ListTopJobInfoResponse self = new ListTopJobInfoResponse();
        return TeaModel.build(map, self);
    }

    public ListTopJobInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListTopJobInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListTopJobInfoResponse setBody(ListTopJobInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public ListTopJobInfoResponseBody getBody() {
        return this.body;
    }

}
