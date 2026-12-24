// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventMetaCacheValuesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListEventMetaCacheValuesResponseBody body;

    public static ListEventMetaCacheValuesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListEventMetaCacheValuesResponse self = new ListEventMetaCacheValuesResponse();
        return TeaModel.build(map, self);
    }

    public ListEventMetaCacheValuesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListEventMetaCacheValuesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListEventMetaCacheValuesResponse setBody(ListEventMetaCacheValuesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListEventMetaCacheValuesResponseBody getBody() {
        return this.body;
    }

}
