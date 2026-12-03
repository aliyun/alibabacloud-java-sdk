// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class InvokeDesktopServiceHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    @NameInMap("Agent-Identity-Token")
    public String agentIdentityToken;

    @NameInMap("Agent-Proof-Token")
    public String agentProofToken;

    public static InvokeDesktopServiceHeaders build(java.util.Map<String, ?> map) throws Exception {
        InvokeDesktopServiceHeaders self = new InvokeDesktopServiceHeaders();
        return TeaModel.build(map, self);
    }

    public InvokeDesktopServiceHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public InvokeDesktopServiceHeaders setAgentIdentityToken(String agentIdentityToken) {
        this.agentIdentityToken = agentIdentityToken;
        return this;
    }
    public String getAgentIdentityToken() {
        return this.agentIdentityToken;
    }

    public InvokeDesktopServiceHeaders setAgentProofToken(String agentProofToken) {
        this.agentProofToken = agentProofToken;
        return this;
    }
    public String getAgentProofToken() {
        return this.agentProofToken;
    }

}
