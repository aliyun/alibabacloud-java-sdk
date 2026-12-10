// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListTransformersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListTransformersResponseBody body;

    public static ListTransformersResponse build(java.util.Map<String, ?> map) throws Exception {
        ListTransformersResponse self = new ListTransformersResponse();
        return TeaModel.build(map, self);
    }

    public ListTransformersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListTransformersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListTransformersResponse setBody(ListTransformersResponseBody body) {
        this.body = body;
        return this;
    }
    public ListTransformersResponseBody getBody() {
        return this.body;
    }

}
