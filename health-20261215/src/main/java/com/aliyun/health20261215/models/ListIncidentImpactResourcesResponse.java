// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentImpactResourcesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListIncidentImpactResourcesResponseBody body;

    public static ListIncidentImpactResourcesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentImpactResourcesResponse self = new ListIncidentImpactResourcesResponse();
        return TeaModel.build(map, self);
    }

    public ListIncidentImpactResourcesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListIncidentImpactResourcesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListIncidentImpactResourcesResponse setBody(ListIncidentImpactResourcesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListIncidentImpactResourcesResponseBody getBody() {
        return this.body;
    }

}
