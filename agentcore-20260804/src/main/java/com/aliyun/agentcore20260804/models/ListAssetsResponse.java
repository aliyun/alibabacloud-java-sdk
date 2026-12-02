// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListAssetsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAssetsResponseBody body;

    public static ListAssetsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAssetsResponse self = new ListAssetsResponse();
        return TeaModel.build(map, self);
    }

    public ListAssetsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAssetsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAssetsResponse setBody(ListAssetsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAssetsResponseBody getBody() {
        return this.body;
    }

}
