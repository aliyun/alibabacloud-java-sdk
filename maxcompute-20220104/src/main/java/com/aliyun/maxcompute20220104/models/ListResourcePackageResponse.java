// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListResourcePackageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListResourcePackageResponseBody body;

    public static ListResourcePackageResponse build(java.util.Map<String, ?> map) throws Exception {
        ListResourcePackageResponse self = new ListResourcePackageResponse();
        return TeaModel.build(map, self);
    }

    public ListResourcePackageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListResourcePackageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListResourcePackageResponse setBody(ListResourcePackageResponseBody body) {
        this.body = body;
        return this;
    }
    public ListResourcePackageResponseBody getBody() {
        return this.body;
    }

}
