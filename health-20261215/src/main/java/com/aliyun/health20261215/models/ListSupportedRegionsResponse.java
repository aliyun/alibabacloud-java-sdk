// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListSupportedRegionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSupportedRegionsResponseBody body;

    public static ListSupportedRegionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSupportedRegionsResponse self = new ListSupportedRegionsResponse();
        return TeaModel.build(map, self);
    }

    public ListSupportedRegionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSupportedRegionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSupportedRegionsResponse setBody(ListSupportedRegionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSupportedRegionsResponseBody getBody() {
        return this.body;
    }

}
