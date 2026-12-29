// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentImpactProductsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListIncidentImpactProductsResponseBody body;

    public static ListIncidentImpactProductsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentImpactProductsResponse self = new ListIncidentImpactProductsResponse();
        return TeaModel.build(map, self);
    }

    public ListIncidentImpactProductsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListIncidentImpactProductsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListIncidentImpactProductsResponse setBody(ListIncidentImpactProductsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListIncidentImpactProductsResponseBody getBody() {
        return this.body;
    }

}
