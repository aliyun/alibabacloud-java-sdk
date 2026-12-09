// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class CreateFirewallPolicyRequest extends TeaModel {
    /**
     * <p>The description of the firewall policy.</p>
     * 
     * <strong>example:</strong>
     * <p>firewall1</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The array of firewall rules.</p>
     */
    @NameInMap("FirewallRules")
    public java.util.List<CreateFirewallPolicyRequestFirewallRules> firewallRules;

    /**
     * <p>The firewall Policy Name.</p>
     * 
     * <strong>example:</strong>
     * <p>firewall1</p>
     */
    @NameInMap("Name")
    public String name;

    public static CreateFirewallPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateFirewallPolicyRequest self = new CreateFirewallPolicyRequest();
        return TeaModel.build(map, self);
    }

    public CreateFirewallPolicyRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateFirewallPolicyRequest setFirewallRules(java.util.List<CreateFirewallPolicyRequestFirewallRules> firewallRules) {
        this.firewallRules = firewallRules;
        return this;
    }
    public java.util.List<CreateFirewallPolicyRequestFirewallRules> getFirewallRules() {
        return this.firewallRules;
    }

    public CreateFirewallPolicyRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public static class CreateFirewallPolicyRequestFirewallRules extends TeaModel {
        /**
         * <p>The description of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Rule1</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The network layer or transport layer protocol.</p>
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

        public static CreateFirewallPolicyRequestFirewallRules build(java.util.Map<String, ?> map) throws Exception {
            CreateFirewallPolicyRequestFirewallRules self = new CreateFirewallPolicyRequestFirewallRules();
            return TeaModel.build(map, self);
        }

        public CreateFirewallPolicyRequestFirewallRules setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateFirewallPolicyRequestFirewallRules setIpProtocol(String ipProtocol) {
            this.ipProtocol = ipProtocol;
            return this;
        }
        public String getIpProtocol() {
            return this.ipProtocol;
        }

        public CreateFirewallPolicyRequestFirewallRules setPortRange(String portRange) {
            this.portRange = portRange;
            return this;
        }
        public String getPortRange() {
            return this.portRange;
        }

        public CreateFirewallPolicyRequestFirewallRules setSourceCidrIp(String sourceCidrIp) {
            this.sourceCidrIp = sourceCidrIp;
            return this;
        }
        public String getSourceCidrIp() {
            return this.sourceCidrIp;
        }

    }

}
