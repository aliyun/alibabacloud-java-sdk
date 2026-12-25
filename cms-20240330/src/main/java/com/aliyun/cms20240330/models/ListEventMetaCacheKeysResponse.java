// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventMetaCacheKeysResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListEventMetaCacheKeysResponseBody body;

    public static ListEventMetaCacheKeysResponse build(java.util.Map<String, ?> map) throws Exception {
        ListEventMetaCacheKeysResponse self = new ListEventMetaCacheKeysResponse();
        return TeaModel.build(map, self);
    }

    public ListEventMetaCacheKeysResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListEventMetaCacheKeysResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListEventMetaCacheKeysResponse setBody(ListEventMetaCacheKeysResponseBody body) {
        this.body = body;
        return this;
    }
    public ListEventMetaCacheKeysResponseBody getBody() {
        return this.body;
    }

}
