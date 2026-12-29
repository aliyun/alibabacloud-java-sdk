// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentImpactRegionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListIncidentImpactRegionsResponseBody body;

    public static ListIncidentImpactRegionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentImpactRegionsResponse self = new ListIncidentImpactRegionsResponse();
        return TeaModel.build(map, self);
    }

    public ListIncidentImpactRegionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListIncidentImpactRegionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListIncidentImpactRegionsResponse setBody(ListIncidentImpactRegionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListIncidentImpactRegionsResponseBody getBody() {
        return this.body;
    }

}
