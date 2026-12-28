// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListDataPermissionCustomerIdentitiesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDataPermissionCustomerIdentitiesResponseBody body;

    public static ListDataPermissionCustomerIdentitiesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDataPermissionCustomerIdentitiesResponse self = new ListDataPermissionCustomerIdentitiesResponse();
        return TeaModel.build(map, self);
    }

    public ListDataPermissionCustomerIdentitiesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDataPermissionCustomerIdentitiesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDataPermissionCustomerIdentitiesResponse setBody(ListDataPermissionCustomerIdentitiesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDataPermissionCustomerIdentitiesResponseBody getBody() {
        return this.body;
    }

}
