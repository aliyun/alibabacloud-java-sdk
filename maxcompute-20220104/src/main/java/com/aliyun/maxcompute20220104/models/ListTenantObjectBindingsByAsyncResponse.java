// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTenantObjectBindingsByAsyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListTenantObjectBindingsByAsyncResponseBody body;

    public static ListTenantObjectBindingsByAsyncResponse build(java.util.Map<String, ?> map) throws Exception {
        ListTenantObjectBindingsByAsyncResponse self = new ListTenantObjectBindingsByAsyncResponse();
        return TeaModel.build(map, self);
    }

    public ListTenantObjectBindingsByAsyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListTenantObjectBindingsByAsyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListTenantObjectBindingsByAsyncResponse setBody(ListTenantObjectBindingsByAsyncResponseBody body) {
        this.body = body;
        return this;
    }
    public ListTenantObjectBindingsByAsyncResponseBody getBody() {
        return this.body;
    }

}
