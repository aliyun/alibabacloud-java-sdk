// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class InvokeSkillShrinkHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    @NameInMap("AccountContext")
    public String accountContextShrink;

    @NameInMap("Agent-Identity-Token")
    public String agentIdentityToken;

    @NameInMap("Agent-Proof-Token")
    public String agentProofToken;

    public static InvokeSkillShrinkHeaders build(java.util.Map<String, ?> map) throws Exception {
        InvokeSkillShrinkHeaders self = new InvokeSkillShrinkHeaders();
        return TeaModel.build(map, self);
    }

    public InvokeSkillShrinkHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public InvokeSkillShrinkHeaders setAccountContextShrink(String accountContextShrink) {
        this.accountContextShrink = accountContextShrink;
        return this;
    }
    public String getAccountContextShrink() {
        return this.accountContextShrink;
    }

    public InvokeSkillShrinkHeaders setAgentIdentityToken(String agentIdentityToken) {
        this.agentIdentityToken = agentIdentityToken;
        return this;
    }
    public String getAgentIdentityToken() {
        return this.agentIdentityToken;
    }

    public InvokeSkillShrinkHeaders setAgentProofToken(String agentProofToken) {
        this.agentProofToken = agentProofToken;
        return this;
    }
    public String getAgentProofToken() {
        return this.agentProofToken;
    }

}
