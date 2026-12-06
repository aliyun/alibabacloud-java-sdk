// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ListAppLoginMethodsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAppLoginMethodsResponseBody body;

    public static ListAppLoginMethodsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAppLoginMethodsResponse self = new ListAppLoginMethodsResponse();
        return TeaModel.build(map, self);
    }

    public ListAppLoginMethodsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAppLoginMethodsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAppLoginMethodsResponse setBody(ListAppLoginMethodsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAppLoginMethodsResponseBody getBody() {
        return this.body;
    }

}
