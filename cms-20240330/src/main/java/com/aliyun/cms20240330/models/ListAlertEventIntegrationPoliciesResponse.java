// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertEventIntegrationPoliciesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAlertEventIntegrationPoliciesResponseBody body;

    public static ListAlertEventIntegrationPoliciesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAlertEventIntegrationPoliciesResponse self = new ListAlertEventIntegrationPoliciesResponse();
        return TeaModel.build(map, self);
    }

    public ListAlertEventIntegrationPoliciesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAlertEventIntegrationPoliciesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAlertEventIntegrationPoliciesResponse setBody(ListAlertEventIntegrationPoliciesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAlertEventIntegrationPoliciesResponseBody getBody() {
        return this.body;
    }

}
