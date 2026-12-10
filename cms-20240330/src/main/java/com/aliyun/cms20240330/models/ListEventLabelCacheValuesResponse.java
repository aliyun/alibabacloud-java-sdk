// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventLabelCacheValuesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListEventLabelCacheValuesResponseBody body;

    public static ListEventLabelCacheValuesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListEventLabelCacheValuesResponse self = new ListEventLabelCacheValuesResponse();
        return TeaModel.build(map, self);
    }

    public ListEventLabelCacheValuesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListEventLabelCacheValuesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListEventLabelCacheValuesResponse setBody(ListEventLabelCacheValuesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListEventLabelCacheValuesResponseBody getBody() {
        return this.body;
    }

}
