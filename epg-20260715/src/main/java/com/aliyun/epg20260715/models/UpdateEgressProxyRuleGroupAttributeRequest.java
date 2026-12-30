// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class UpdateEgressProxyRuleGroupAttributeRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request.</p>
     * <p>You can use the client to generate the value. Make sure that the value is unique across different requests. The ClientToken parameter can contain only ASCII characters.</p>
     * <blockquote>
     * <p>Note If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId of each API request is different.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>5A2CFF0E-5718-45B5-9D4D-70B******</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The description of the egress rule group. The description must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
     * 
     * <strong>example:</strong>
     * <p>testEpg</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Specifies whether to perform only a dry run on the request. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: sends a check request and does not update the rule group. The system checks whether the required parameters are specified, the request format is valid, and the service limits are met. If the request fails the check, the system returns an error. If the request passes the check, the system returns the DryRunOperation error code.</p>
     * </li>
     * <li><p><strong>false</strong> (default): sends a regular request. If the request passes the check, the system returns an HTTP 2xx status code and performs the operation.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the egress IP pool associated with the egress rule group. After you specify this parameter, the egress IP pool is associated with the egress rule group.</p>
     * 
     * <strong>example:</strong>
     * <p>eppool-gw80d96a96ca0b00****</p>
     */
    @NameInMap("EgressProxyIpPoolId")
    public String egressProxyIpPoolId;

    /**
     * <p>The ID of the egress rule group to be updated.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>eprg-uf60966a9633667c****</p>
     */
    @NameInMap("EgressProxyRuleGroupId")
    public String egressProxyRuleGroupId;

    /**
     * <p>The name of the egress proxy rule group. The name must be 2 to 128 characters in length and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>testEpg</p>
     */
    @NameInMap("EgressProxyRuleGroupName")
    public String egressProxyRuleGroupName;

    /**
     * <p>The forwarding rule.</p>
     */
    @NameInMap("ForwardPolicy")
    public UpdateEgressProxyRuleGroupAttributeRequestForwardPolicy forwardPolicy;

    public static UpdateEgressProxyRuleGroupAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateEgressProxyRuleGroupAttributeRequest self = new UpdateEgressProxyRuleGroupAttributeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateEgressProxyRuleGroupAttributeRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateEgressProxyRuleGroupAttributeRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateEgressProxyRuleGroupAttributeRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public UpdateEgressProxyRuleGroupAttributeRequest setEgressProxyIpPoolId(String egressProxyIpPoolId) {
        this.egressProxyIpPoolId = egressProxyIpPoolId;
        return this;
    }
    public String getEgressProxyIpPoolId() {
        return this.egressProxyIpPoolId;
    }

    public UpdateEgressProxyRuleGroupAttributeRequest setEgressProxyRuleGroupId(String egressProxyRuleGroupId) {
        this.egressProxyRuleGroupId = egressProxyRuleGroupId;
        return this;
    }
    public String getEgressProxyRuleGroupId() {
        return this.egressProxyRuleGroupId;
    }

    public UpdateEgressProxyRuleGroupAttributeRequest setEgressProxyRuleGroupName(String egressProxyRuleGroupName) {
        this.egressProxyRuleGroupName = egressProxyRuleGroupName;
        return this;
    }
    public String getEgressProxyRuleGroupName() {
        return this.egressProxyRuleGroupName;
    }

    public UpdateEgressProxyRuleGroupAttributeRequest setForwardPolicy(UpdateEgressProxyRuleGroupAttributeRequestForwardPolicy forwardPolicy) {
        this.forwardPolicy = forwardPolicy;
        return this;
    }
    public UpdateEgressProxyRuleGroupAttributeRequestForwardPolicy getForwardPolicy() {
        return this.forwardPolicy;
    }

    public static class UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyAddUpstreamProxies extends TeaModel {
        /**
         * <p>The ID of the upstream proxy. This ID is required for each list item when AddUpstreamProxies is specified.</p>
         * 
         * <strong>example:</strong>
         * <p>epus-bp1ab2cd3ef4gh****</p>
         */
        @NameInMap("EgressProxyUpstreamId")
        public String egressProxyUpstreamId;

        public static UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyAddUpstreamProxies build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyAddUpstreamProxies self = new UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyAddUpstreamProxies();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyAddUpstreamProxies setEgressProxyUpstreamId(String egressProxyUpstreamId) {
            this.egressProxyUpstreamId = egressProxyUpstreamId;
            return this;
        }
        public String getEgressProxyUpstreamId() {
            return this.egressProxyUpstreamId;
        }

    }

    public static class UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyRemoveUpstreamProxies extends TeaModel {
        /**
         * <p>The ID of the upstream proxy. This ID is required for each list item when RemoveUpstreamProxies is specified.</p>
         * 
         * <strong>example:</strong>
         * <p>epus-bp1ab2cd3ef4gh****</p>
         */
        @NameInMap("EgressProxyUpstreamId")
        public String egressProxyUpstreamId;

        public static UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyRemoveUpstreamProxies build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyRemoveUpstreamProxies self = new UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyRemoveUpstreamProxies();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyRemoveUpstreamProxies setEgressProxyUpstreamId(String egressProxyUpstreamId) {
            this.egressProxyUpstreamId = egressProxyUpstreamId;
            return this;
        }
        public String getEgressProxyUpstreamId() {
            return this.egressProxyUpstreamId;
        }

    }

    public static class UpdateEgressProxyRuleGroupAttributeRequestForwardPolicy extends TeaModel {
        /**
         * <p>The list of upstream proxies to be added.</p>
         */
        @NameInMap("AddUpstreamProxies")
        public java.util.List<UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyAddUpstreamProxies> addUpstreamProxies;

        /**
         * <p>Required when ForwardPolicy is specified. Direct indicates direct forwarding and clears all upstream proxy associations. UpstreamProxy indicates forwarding through an upstream proxy. You must specify AddUpstreamProxies or RemoveUpstreamProxies, and at least one upstream proxy must be retained after the update.</p>
         * 
         * <strong>example:</strong>
         * <p>Direct</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The list of upstream proxies to be disassociated.</p>
         */
        @NameInMap("RemoveUpstreamProxies")
        public java.util.List<UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyRemoveUpstreamProxies> removeUpstreamProxies;

        public static UpdateEgressProxyRuleGroupAttributeRequestForwardPolicy build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyRuleGroupAttributeRequestForwardPolicy self = new UpdateEgressProxyRuleGroupAttributeRequestForwardPolicy();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyRuleGroupAttributeRequestForwardPolicy setAddUpstreamProxies(java.util.List<UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyAddUpstreamProxies> addUpstreamProxies) {
            this.addUpstreamProxies = addUpstreamProxies;
            return this;
        }
        public java.util.List<UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyAddUpstreamProxies> getAddUpstreamProxies() {
            return this.addUpstreamProxies;
        }

        public UpdateEgressProxyRuleGroupAttributeRequestForwardPolicy setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public UpdateEgressProxyRuleGroupAttributeRequestForwardPolicy setRemoveUpstreamProxies(java.util.List<UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyRemoveUpstreamProxies> removeUpstreamProxies) {
            this.removeUpstreamProxies = removeUpstreamProxies;
            return this;
        }
        public java.util.List<UpdateEgressProxyRuleGroupAttributeRequestForwardPolicyRemoveUpstreamProxies> getRemoveUpstreamProxies() {
            return this.removeUpstreamProxies;
        }

    }

}
