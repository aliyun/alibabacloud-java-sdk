// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventLabelCacheKeysResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListEventLabelCacheKeysResponseBody body;

    public static ListEventLabelCacheKeysResponse build(java.util.Map<String, ?> map) throws Exception {
        ListEventLabelCacheKeysResponse self = new ListEventLabelCacheKeysResponse();
        return TeaModel.build(map, self);
    }

    public ListEventLabelCacheKeysResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListEventLabelCacheKeysResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListEventLabelCacheKeysResponse setBody(ListEventLabelCacheKeysResponseBody body) {
        this.body = body;
        return this;
    }
    public ListEventLabelCacheKeysResponseBody getBody() {
        return this.body;
    }

}
