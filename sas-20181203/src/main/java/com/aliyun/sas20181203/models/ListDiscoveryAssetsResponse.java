// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListDiscoveryAssetsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDiscoveryAssetsResponseBody body;

    public static ListDiscoveryAssetsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDiscoveryAssetsResponse self = new ListDiscoveryAssetsResponse();
        return TeaModel.build(map, self);
    }

    public ListDiscoveryAssetsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDiscoveryAssetsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDiscoveryAssetsResponse setBody(ListDiscoveryAssetsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDiscoveryAssetsResponseBody getBody() {
        return this.body;
    }

}
