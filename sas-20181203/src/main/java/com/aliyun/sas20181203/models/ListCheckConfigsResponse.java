// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCheckConfigsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCheckConfigsResponseBody body;

    public static ListCheckConfigsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCheckConfigsResponse self = new ListCheckConfigsResponse();
        return TeaModel.build(map, self);
    }

    public ListCheckConfigsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCheckConfigsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCheckConfigsResponse setBody(ListCheckConfigsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCheckConfigsResponseBody getBody() {
        return this.body;
    }

}
