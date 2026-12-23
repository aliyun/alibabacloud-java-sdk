// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class AssumeRoleChain extends TeaModel {
    /**
     * <p>The list of authorization links.</p>
     */
    @NameInMap("Chain")
    public java.util.List<AssumeRoleChainNode> chain;

    /**
     * <p>The authorization policy.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;Statement&quot;: [
     *     {
     *       &quot;Action&quot;: &quot;oss:<em>&quot;,
     *       &quot;Effect&quot;: &quot;Allow&quot;,
     *       &quot;Resource&quot;: &quot;</em>&quot;
     *     }
     *   ],
     *   &quot;Version&quot;: &quot;1&quot;
     * }</p>
     */
    @NameInMap("Policy")
    public String policy;

    public static AssumeRoleChain build(java.util.Map<String, ?> map) throws Exception {
        AssumeRoleChain self = new AssumeRoleChain();
        return TeaModel.build(map, self);
    }

    public AssumeRoleChain setChain(java.util.List<AssumeRoleChainNode> chain) {
        this.chain = chain;
        return this;
    }
    public java.util.List<AssumeRoleChainNode> getChain() {
        return this.chain;
    }

    public AssumeRoleChain setPolicy(String policy) {
        this.policy = policy;
        return this;
    }
    public String getPolicy() {
        return this.policy;
    }

}
