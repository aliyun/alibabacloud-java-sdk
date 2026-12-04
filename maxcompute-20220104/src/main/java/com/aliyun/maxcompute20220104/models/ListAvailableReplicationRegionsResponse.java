// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAvailableReplicationRegionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAvailableReplicationRegionsResponseBody body;

    public static ListAvailableReplicationRegionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAvailableReplicationRegionsResponse self = new ListAvailableReplicationRegionsResponse();
        return TeaModel.build(map, self);
    }

    public ListAvailableReplicationRegionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAvailableReplicationRegionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAvailableReplicationRegionsResponse setBody(ListAvailableReplicationRegionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAvailableReplicationRegionsResponseBody getBody() {
        return this.body;
    }

}
