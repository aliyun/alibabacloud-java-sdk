// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIntegrationPolicyCollectorJobTargetsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListIntegrationPolicyCollectorJobTargetsResponseBody body;

    public static ListIntegrationPolicyCollectorJobTargetsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListIntegrationPolicyCollectorJobTargetsResponse self = new ListIntegrationPolicyCollectorJobTargetsResponse();
        return TeaModel.build(map, self);
    }

    public ListIntegrationPolicyCollectorJobTargetsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListIntegrationPolicyCollectorJobTargetsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListIntegrationPolicyCollectorJobTargetsResponse setBody(ListIntegrationPolicyCollectorJobTargetsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListIntegrationPolicyCollectorJobTargetsResponseBody getBody() {
        return this.body;
    }

}
