// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class UpdateResolverRuleRequest extends TeaModel {
    /**
     * <p>The ID of the endpoint.</p>
     * 
     * <strong>example:</strong>
     * <p>hr****</p>
     */
    @NameInMap("EndpointId")
    public String endpointId;

    /**
     * <p>The list of IP addresses and ports of external DNS servers. These are the IP addresses and ports of the destination servers to which DNS query traffic is forwarded. You can specify up to six destination servers. Both private and public IP addresses are supported.</p>
     * <blockquote>
     * <p>If the specified external DNS server uses a public IP address and the ECS instances in the VPC of your outbound endpoint are not assigned public IP addresses, activate NAT Gateway and create and manage SNAT entries for the VPC NAT gateway.</p>
     * </blockquote>
     */
    @NameInMap("ForwardIp")
    public java.util.List<UpdateResolverRuleRequestForwardIp> forwardIp;

    /**
     * <p>The language of the response. Valid values:</p>
     * <ul>
     * <li>zh: Chinese.</li>
     * <li>en: English.
     * Default value: en.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The name of the forwarding rule.</p>
     * 
     * <strong>example:</strong>
     * <p>ForwardingRule-test</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The list of priority forwarding configurations.</p>
     */
    @NameInMap("PriorityForwardConfigs")
    public java.util.List<UpdateResolverRuleRequestPriorityForwardConfigs> priorityForwardConfigs;

    /**
     * <p>The ID of the forwarding rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hr****</p>
     */
    @NameInMap("RuleId")
    public String ruleId;

    public static UpdateResolverRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateResolverRuleRequest self = new UpdateResolverRuleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateResolverRuleRequest setEndpointId(String endpointId) {
        this.endpointId = endpointId;
        return this;
    }
    public String getEndpointId() {
        return this.endpointId;
    }

    public UpdateResolverRuleRequest setForwardIp(java.util.List<UpdateResolverRuleRequestForwardIp> forwardIp) {
        this.forwardIp = forwardIp;
        return this;
    }
    public java.util.List<UpdateResolverRuleRequestForwardIp> getForwardIp() {
        return this.forwardIp;
    }

    public UpdateResolverRuleRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateResolverRuleRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateResolverRuleRequest setPriorityForwardConfigs(java.util.List<UpdateResolverRuleRequestPriorityForwardConfigs> priorityForwardConfigs) {
        this.priorityForwardConfigs = priorityForwardConfigs;
        return this;
    }
    public java.util.List<UpdateResolverRuleRequestPriorityForwardConfigs> getPriorityForwardConfigs() {
        return this.priorityForwardConfigs;
    }

    public UpdateResolverRuleRequest setRuleId(String ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public String getRuleId() {
        return this.ruleId;
    }

    public static class UpdateResolverRuleRequestForwardIp extends TeaModel {
        /**
         * <p>The destination IP address for forwarding.</p>
         * <blockquote>
         * <p>IP addresses in the following ranges are reserved for the system and cannot be configured as IP addresses of the external DNS system:
         *  100.100.2.136-100.100.2.138
         *  100.100.2.116-100.100.2.118</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>172.16.XX.XX</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The port number of the destination IP address for forwarding.</p>
         * 
         * <strong>example:</strong>
         * <p>8080</p>
         */
        @NameInMap("Port")
        public Integer port;

        public static UpdateResolverRuleRequestForwardIp build(java.util.Map<String, ?> map) throws Exception {
            UpdateResolverRuleRequestForwardIp self = new UpdateResolverRuleRequestForwardIp();
            return TeaModel.build(map, self);
        }

        public UpdateResolverRuleRequestForwardIp setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public UpdateResolverRuleRequestForwardIp setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

    }

    public static class UpdateResolverRuleRequestPriorityForwardConfigs extends TeaModel {
        /**
         * <p>The list of DNS over HTTPS (DoH) service addresses provided by Alibaba Cloud DNS.</p>
         */
        @NameInMap("AlidnsServiceAddresses")
        public java.util.List<String> alidnsServiceAddresses;

        /**
         * <p>The list of custom DoH service addresses.</p>
         */
        @NameInMap("CustomAddresses")
        public java.util.List<String> customAddresses;

        /**
         * <p>The enabling status of the priority forwarding configuration. Valid values:</p>
         * <ul>
         * <li>enable: Enabled.</li>
         * <li>disable: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        @NameInMap("EnableStatus")
        public String enableStatus;

        /**
         * <p>The priority of the priority forwarding configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        /**
         * <p>The protocol used for priority forwarding.</p>
         * 
         * <strong>example:</strong>
         * <p>doh</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        public static UpdateResolverRuleRequestPriorityForwardConfigs build(java.util.Map<String, ?> map) throws Exception {
            UpdateResolverRuleRequestPriorityForwardConfigs self = new UpdateResolverRuleRequestPriorityForwardConfigs();
            return TeaModel.build(map, self);
        }

        public UpdateResolverRuleRequestPriorityForwardConfigs setAlidnsServiceAddresses(java.util.List<String> alidnsServiceAddresses) {
            this.alidnsServiceAddresses = alidnsServiceAddresses;
            return this;
        }
        public java.util.List<String> getAlidnsServiceAddresses() {
            return this.alidnsServiceAddresses;
        }

        public UpdateResolverRuleRequestPriorityForwardConfigs setCustomAddresses(java.util.List<String> customAddresses) {
            this.customAddresses = customAddresses;
            return this;
        }
        public java.util.List<String> getCustomAddresses() {
            return this.customAddresses;
        }

        public UpdateResolverRuleRequestPriorityForwardConfigs setEnableStatus(String enableStatus) {
            this.enableStatus = enableStatus;
            return this;
        }
        public String getEnableStatus() {
            return this.enableStatus;
        }

        public UpdateResolverRuleRequestPriorityForwardConfigs setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public UpdateResolverRuleRequestPriorityForwardConfigs setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

}
