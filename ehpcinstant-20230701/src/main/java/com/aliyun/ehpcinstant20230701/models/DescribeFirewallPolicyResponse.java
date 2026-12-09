// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DescribeFirewallPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeFirewallPolicyResponseBody body;

    public static DescribeFirewallPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeFirewallPolicyResponse self = new DescribeFirewallPolicyResponse();
        return TeaModel.build(map, self);
    }

    public DescribeFirewallPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeFirewallPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeFirewallPolicyResponse setBody(DescribeFirewallPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeFirewallPolicyResponseBody getBody() {
        return this.body;
    }

}
