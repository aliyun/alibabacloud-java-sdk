// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class ListFirewallPoliciesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListFirewallPoliciesResponseBody body;

    public static ListFirewallPoliciesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListFirewallPoliciesResponse self = new ListFirewallPoliciesResponse();
        return TeaModel.build(map, self);
    }

    public ListFirewallPoliciesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListFirewallPoliciesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListFirewallPoliciesResponse setBody(ListFirewallPoliciesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListFirewallPoliciesResponseBody getBody() {
        return this.body;
    }

}
