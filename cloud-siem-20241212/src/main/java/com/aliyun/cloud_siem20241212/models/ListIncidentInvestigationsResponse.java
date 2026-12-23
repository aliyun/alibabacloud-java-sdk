// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class ListIncidentInvestigationsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListIncidentInvestigationsResponseBody body;

    public static ListIncidentInvestigationsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentInvestigationsResponse self = new ListIncidentInvestigationsResponse();
        return TeaModel.build(map, self);
    }

    public ListIncidentInvestigationsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListIncidentInvestigationsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListIncidentInvestigationsResponse setBody(ListIncidentInvestigationsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListIncidentInvestigationsResponseBody getBody() {
        return this.body;
    }

}
