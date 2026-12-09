// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class CreateFirewallPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateFirewallPolicyResponseBody body;

    public static CreateFirewallPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateFirewallPolicyResponse self = new CreateFirewallPolicyResponse();
        return TeaModel.build(map, self);
    }

    public CreateFirewallPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateFirewallPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateFirewallPolicyResponse setBody(CreateFirewallPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateFirewallPolicyResponseBody getBody() {
        return this.body;
    }

}
