// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DeleteFirewallPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteFirewallPolicyResponseBody body;

    public static DeleteFirewallPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteFirewallPolicyResponse self = new DeleteFirewallPolicyResponse();
        return TeaModel.build(map, self);
    }

    public DeleteFirewallPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteFirewallPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteFirewallPolicyResponse setBody(DeleteFirewallPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteFirewallPolicyResponseBody getBody() {
        return this.body;
    }

}
