// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListPeriodicTaskJobsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListPeriodicTaskJobsResponseBody body;

    public static ListPeriodicTaskJobsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListPeriodicTaskJobsResponse self = new ListPeriodicTaskJobsResponse();
        return TeaModel.build(map, self);
    }

    public ListPeriodicTaskJobsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListPeriodicTaskJobsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListPeriodicTaskJobsResponse setBody(ListPeriodicTaskJobsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListPeriodicTaskJobsResponseBody getBody() {
        return this.body;
    }

}
