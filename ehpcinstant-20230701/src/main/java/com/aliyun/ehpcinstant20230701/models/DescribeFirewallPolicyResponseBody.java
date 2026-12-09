// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DescribeFirewallPolicyResponseBody extends TeaModel {
    /**
     * <p>The time when the firewall policy was created.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-25 16:25:31</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The description of the firewall policy.</p>
     * 
     * <strong>example:</strong>
     * <p>firewall1</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the firewall policy.</p>
     * 
     * <strong>example:</strong>
     * <p>fw-xxx</p>
     */
    @NameInMap("FirewallPolicyId")
    public String firewallPolicyId;

    /**
     * <p>The firewall rules.</p>
     */
    @NameInMap("FirewallRules")
    public java.util.List<DescribeFirewallPolicyResponseBodyFirewallRules> firewallRules;

    /**
     * <p>The firewall policy name.</p>
     * 
     * <strong>example:</strong>
     * <p>firewall1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the firewall policy.</p>
     * 
     * <strong>example:</strong>
     * <p>Available</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The time when the firewall policy was updated.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-25 16:25:31</p>
     */
    @NameInMap("UpdateTime")
    public String updateTime;

    public static DescribeFirewallPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeFirewallPolicyResponseBody self = new DescribeFirewallPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeFirewallPolicyResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public DescribeFirewallPolicyResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public DescribeFirewallPolicyResponseBody setFirewallPolicyId(String firewallPolicyId) {
        this.firewallPolicyId = firewallPolicyId;
        return this;
    }
    public String getFirewallPolicyId() {
        return this.firewallPolicyId;
    }

    public DescribeFirewallPolicyResponseBody setFirewallRules(java.util.List<DescribeFirewallPolicyResponseBodyFirewallRules> firewallRules) {
        this.firewallRules = firewallRules;
        return this;
    }
    public java.util.List<DescribeFirewallPolicyResponseBodyFirewallRules> getFirewallRules() {
        return this.firewallRules;
    }

    public DescribeFirewallPolicyResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeFirewallPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeFirewallPolicyResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeFirewallPolicyResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static class DescribeFirewallPolicyResponseBodyFirewallRules extends TeaModel {
        /**
         * <p>The description of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>rule1</p>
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

        public static DescribeFirewallPolicyResponseBodyFirewallRules build(java.util.Map<String, ?> map) throws Exception {
            DescribeFirewallPolicyResponseBodyFirewallRules self = new DescribeFirewallPolicyResponseBodyFirewallRules();
            return TeaModel.build(map, self);
        }

        public DescribeFirewallPolicyResponseBodyFirewallRules setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeFirewallPolicyResponseBodyFirewallRules setIpProtocol(String ipProtocol) {
            this.ipProtocol = ipProtocol;
            return this;
        }
        public String getIpProtocol() {
            return this.ipProtocol;
        }

        public DescribeFirewallPolicyResponseBodyFirewallRules setPortRange(String portRange) {
            this.portRange = portRange;
            return this;
        }
        public String getPortRange() {
            return this.portRange;
        }

        public DescribeFirewallPolicyResponseBodyFirewallRules setSourceCidrIp(String sourceCidrIp) {
            this.sourceCidrIp = sourceCidrIp;
            return this;
        }
        public String getSourceCidrIp() {
            return this.sourceCidrIp;
        }

    }

}
