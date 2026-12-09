// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class UpdateFirewallPolicyRequest extends TeaModel {
    /**
     * <p>The description of the firewall policy.</p>
     * 
     * <strong>example:</strong>
     * <p>firewall1</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The firewall policy ID.</p>
     * 
     * <strong>example:</strong>
     * <p>fw-xxx</p>
     */
    @NameInMap("FirewallPolicyId")
    public String firewallPolicyId;

    /**
     * <p>The array of firewall policy rules.</p>
     */
    @NameInMap("FirewallRules")
    public java.util.List<UpdateFirewallPolicyRequestFirewallRules> firewallRules;

    /**
     * <p>The firewall policy name.</p>
     * 
     * <strong>example:</strong>
     * <p>firewall1</p>
     */
    @NameInMap("Name")
    public String name;

    public static UpdateFirewallPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateFirewallPolicyRequest self = new UpdateFirewallPolicyRequest();
        return TeaModel.build(map, self);
    }

    public UpdateFirewallPolicyRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateFirewallPolicyRequest setFirewallPolicyId(String firewallPolicyId) {
        this.firewallPolicyId = firewallPolicyId;
        return this;
    }
    public String getFirewallPolicyId() {
        return this.firewallPolicyId;
    }

    public UpdateFirewallPolicyRequest setFirewallRules(java.util.List<UpdateFirewallPolicyRequestFirewallRules> firewallRules) {
        this.firewallRules = firewallRules;
        return this;
    }
    public java.util.List<UpdateFirewallPolicyRequestFirewallRules> getFirewallRules() {
        return this.firewallRules;
    }

    public UpdateFirewallPolicyRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public static class UpdateFirewallPolicyRequestFirewallRules extends TeaModel {
        /**
         * <p>The description of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Rule1</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The network or transport layer protocol.</p>
         * 
         * <strong>example:</strong>
         * <p>TCP</p>
         */
        @NameInMap("IpProtocol")
        public String ipProtocol;

        /**
         * <p>The port range.</p>
         * 
         * <strong>example:</strong>
         * <p>22/22</p>
         */
        @NameInMap("PortRange")
        public String portRange;

        /**
         * <p>The source CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.0/8</p>
         */
        @NameInMap("SourceCidrIp")
        public String sourceCidrIp;

        public static UpdateFirewallPolicyRequestFirewallRules build(java.util.Map<String, ?> map) throws Exception {
            UpdateFirewallPolicyRequestFirewallRules self = new UpdateFirewallPolicyRequestFirewallRules();
            return TeaModel.build(map, self);
        }

        public UpdateFirewallPolicyRequestFirewallRules setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateFirewallPolicyRequestFirewallRules setIpProtocol(String ipProtocol) {
            this.ipProtocol = ipProtocol;
            return this;
        }
        public String getIpProtocol() {
            return this.ipProtocol;
        }

        public UpdateFirewallPolicyRequestFirewallRules setPortRange(String portRange) {
            this.portRange = portRange;
            return this;
        }
        public String getPortRange() {
            return this.portRange;
        }

        public UpdateFirewallPolicyRequestFirewallRules setSourceCidrIp(String sourceCidrIp) {
            this.sourceCidrIp = sourceCidrIp;
            return this;
        }
        public String getSourceCidrIp() {
            return this.sourceCidrIp;
        }

    }

}
