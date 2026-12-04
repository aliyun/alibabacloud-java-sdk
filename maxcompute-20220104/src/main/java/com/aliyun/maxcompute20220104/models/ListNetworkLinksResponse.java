// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListNetworkLinksResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListNetworkLinksResponseBody body;

    public static ListNetworkLinksResponse build(java.util.Map<String, ?> map) throws Exception {
        ListNetworkLinksResponse self = new ListNetworkLinksResponse();
        return TeaModel.build(map, self);
    }

    public ListNetworkLinksResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListNetworkLinksResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListNetworkLinksResponse setBody(ListNetworkLinksResponseBody body) {
        this.body = body;
        return this;
    }
    public ListNetworkLinksResponseBody getBody() {
        return this.body;
    }

}
