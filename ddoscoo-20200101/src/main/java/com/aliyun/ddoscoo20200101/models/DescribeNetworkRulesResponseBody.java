// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class DescribeNetworkRulesResponseBody extends TeaModel {
    /**
     * <p>The port forwarding rules.</p>
     */
    @NameInMap("NetworkRules")
    public java.util.List<DescribeNetworkRulesResponseBodyNetworkRules> networkRules;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>8597F235-FA5E-4FC7-BAD9-E4C0B01BC771</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of port forwarding rules.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeNetworkRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeNetworkRulesResponseBody self = new DescribeNetworkRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeNetworkRulesResponseBody setNetworkRules(java.util.List<DescribeNetworkRulesResponseBodyNetworkRules> networkRules) {
        this.networkRules = networkRules;
        return this;
    }
    public java.util.List<DescribeNetworkRulesResponseBodyNetworkRules> getNetworkRules() {
        return this.networkRules;
    }

    public DescribeNetworkRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeNetworkRulesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeNetworkRulesResponseBodyNetworkRules extends TeaModel {
        /**
         * <p>The origin server port.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("BackendPort")
        public Integer backendPort;

        /**
         * <p>The redirection port.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("FrontendPort")
        public Integer frontendPort;

        /**
         * <p>The ID of the Anti-DDoS Pro or Anti-DDoS Premium instance.</p>
         * 
         * <strong>example:</strong>
         * <p>ddoscoo-cn-mp91j1ao****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The IP forwarding mode. Valid values:</p>
         * <ul>
         * <li><strong>v6tov4</strong>: The IP versions of the origin server and the client are the same. Requests from IPv4 clients are forwarded to IPv4 origin servers, and requests from IPv6 clients are forwarded to IPv6 origin servers.</li>
         * <li><strong>fnat</strong>: Requests from IPv6 clients are forwarded to IPv4 origin servers.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>fnat</p>
         */
        @NameInMap("IpMode")
        public String ipMode;

        /**
         * <p>Specifies whether automatic creation is enabled. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: yes</li>
         * <li><strong>false</strong>: no</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsAutoCreate")
        public Boolean isAutoCreate;

        /**
         * <p>The switch for the payload policy module. Valid values:</p>
         * <ul>
         * <li>1: enabled</li>
         * <li>0: disabled</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PayloadRuleEnable")
        public Long payloadRuleEnable;

        /**
         * <p>The forwarding protocol. Valid values:</p>
         * <ul>
         * <li><strong>tcp</strong></li>
         * <li><strong>udp</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>tcp</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        /**
         * <p>The traffic redirection switch. Valid values:</p>
         * <ul>
         * <li>0: enabled</li>
         * <li>1: disabled</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ProxyEnable")
        public Long proxyEnable;

        /**
         * <p>The traffic redirection status. Valid values:</p>
         * <ul>
         * <li>on: effective</li>
         * <li>off: ineffective</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("ProxyStatus")
        public String proxyStatus;

        /**
         * <p>The IP addresses of the origin servers.</p>
         */
        @NameInMap("RealServers")
        public java.util.List<String> realServers;

        /**
         * <p>The remarks for the port forwarding rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Test</p>
         */
        @NameInMap("Remark")
        public String remark;

        public static DescribeNetworkRulesResponseBodyNetworkRules build(java.util.Map<String, ?> map) throws Exception {
            DescribeNetworkRulesResponseBodyNetworkRules self = new DescribeNetworkRulesResponseBodyNetworkRules();
            return TeaModel.build(map, self);
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setBackendPort(Integer backendPort) {
            this.backendPort = backendPort;
            return this;
        }
        public Integer getBackendPort() {
            return this.backendPort;
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setFrontendPort(Integer frontendPort) {
            this.frontendPort = frontendPort;
            return this;
        }
        public Integer getFrontendPort() {
            return this.frontendPort;
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setIpMode(String ipMode) {
            this.ipMode = ipMode;
            return this;
        }
        public String getIpMode() {
            return this.ipMode;
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setIsAutoCreate(Boolean isAutoCreate) {
            this.isAutoCreate = isAutoCreate;
            return this;
        }
        public Boolean getIsAutoCreate() {
            return this.isAutoCreate;
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setPayloadRuleEnable(Long payloadRuleEnable) {
            this.payloadRuleEnable = payloadRuleEnable;
            return this;
        }
        public Long getPayloadRuleEnable() {
            return this.payloadRuleEnable;
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setProxyEnable(Long proxyEnable) {
            this.proxyEnable = proxyEnable;
            return this;
        }
        public Long getProxyEnable() {
            return this.proxyEnable;
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setProxyStatus(String proxyStatus) {
            this.proxyStatus = proxyStatus;
            return this;
        }
        public String getProxyStatus() {
            return this.proxyStatus;
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setRealServers(java.util.List<String> realServers) {
            this.realServers = realServers;
            return this;
        }
        public java.util.List<String> getRealServers() {
            return this.realServers;
        }

        public DescribeNetworkRulesResponseBodyNetworkRules setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

    }

}
