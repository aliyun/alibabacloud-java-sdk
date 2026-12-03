// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListTransportLayerApplicationsResponseBody extends TeaModel {
    /**
     * <p>The list of Layer 4 applications.</p>
     */
    @NameInMap("Applications")
    public java.util.List<ListTransportLayerApplicationsResponseBodyApplications> applications;

    /**
     * <p>The current page number, which is the same as the PageNumber request parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CB1A380B-09F0-41BB-A198-72F8FD6DA2FE</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of Layer 4 applications.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListTransportLayerApplicationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTransportLayerApplicationsResponseBody self = new ListTransportLayerApplicationsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTransportLayerApplicationsResponseBody setApplications(java.util.List<ListTransportLayerApplicationsResponseBodyApplications> applications) {
        this.applications = applications;
        return this;
    }
    public java.util.List<ListTransportLayerApplicationsResponseBodyApplications> getApplications() {
        return this.applications;
    }

    public ListTransportLayerApplicationsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListTransportLayerApplicationsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListTransportLayerApplicationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListTransportLayerApplicationsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListTransportLayerApplicationsResponseBodyApplicationsRules extends TeaModel {
        /**
         * <p>The protocol used to pass through the client IP address. Valid values:</p>
         * <ul>
         * <li><strong>off</strong>: Does not pass through the client IP address.</li>
         * <li><strong>PPv1</strong>: PROXY protocol version 1, which supports passing through the client IP address over TCP.</li>
         * <li><strong>PPv2</strong>: PROXY protocol version 2, which supports passing through the client IP address over TCP and UDP.</li>
         * <li><strong>SPP</strong>: Simple Proxy Protocol, which supports passing through the client IP address over UDP.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>off</p>
         */
        @NameInMap("ClientIPPassThroughMode")
        public String clientIPPassThroughMode;

        /**
         * <p>The description of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Test</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>The edge port. Valid values:</p>
         * <ul>
         * <li>A single port, such as 80.</li>
         * <li>A port range, such as 81-85, which represents ports 81, 82, 83, 84, and 85.</li>
         * <li>A combination of ports and port ranges, separated by commas, such as 80,81-85,90, which represents ports 80, 81, 82, 83, 84, 85, and 90.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("EdgePort")
        public String edgePort;

        /**
         * <p>The protocol of the forwarding rule. Valid values:</p>
         * <ul>
         * <li>TCP: TCP</li>
         * <li>UDP: UDP</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>TCP</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        /**
         * <p>The ID of the Layer 4 acceleration rule.</p>
         * 
         * <strong>example:</strong>
         * <p>20258028****</p>
         */
        @NameInMap("RuleId")
        public Long ruleId;

        /**
         * <p>The specific value of the origin server, which must match the origin server type.</p>
         * 
         * <strong>example:</strong>
         * <p>1.1.1.1</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The origin server port. Valid values:</p>
         * <ul>
         * <li>A single port. If the origin server port is a single port, any valid combination of edge ports is supported.</li>
         * <li>A port range. The origin server port can be set to a port range only when the edge port is a port range, and the range size must be the same as that of the edge port. For example, if the edge port is 90-93, you cannot set the origin server port to 81-85 because the origin server port range includes 5 ports and the edge port range includes 4 ports, which do not match.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("SourcePort")
        public String sourcePort;

        /**
         * <p>The origin server type. Valid values:</p>
         * <ul>
         * <li><strong>ip</strong>: IP address.</li>
         * <li><strong>domain</strong>: domain name.</li>
         * <li><strong>OP</strong>: origin IPAM pool.</li>
         * <li><strong>LB</strong>: load balancing.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ip</p>
         */
        @NameInMap("SourceType")
        public String sourceType;

        public static ListTransportLayerApplicationsResponseBodyApplicationsRules build(java.util.Map<String, ?> map) throws Exception {
            ListTransportLayerApplicationsResponseBodyApplicationsRules self = new ListTransportLayerApplicationsResponseBodyApplicationsRules();
            return TeaModel.build(map, self);
        }

        public ListTransportLayerApplicationsResponseBodyApplicationsRules setClientIPPassThroughMode(String clientIPPassThroughMode) {
            this.clientIPPassThroughMode = clientIPPassThroughMode;
            return this;
        }
        public String getClientIPPassThroughMode() {
            return this.clientIPPassThroughMode;
        }

        public ListTransportLayerApplicationsResponseBodyApplicationsRules setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public ListTransportLayerApplicationsResponseBodyApplicationsRules setEdgePort(String edgePort) {
            this.edgePort = edgePort;
            return this;
        }
        public String getEdgePort() {
            return this.edgePort;
        }

        public ListTransportLayerApplicationsResponseBodyApplicationsRules setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public ListTransportLayerApplicationsResponseBodyApplicationsRules setRuleId(Long ruleId) {
            this.ruleId = ruleId;
            return this;
        }
        public Long getRuleId() {
            return this.ruleId;
        }

        public ListTransportLayerApplicationsResponseBodyApplicationsRules setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public ListTransportLayerApplicationsResponseBodyApplicationsRules setSourcePort(String sourcePort) {
            this.sourcePort = sourcePort;
            return this;
        }
        public String getSourcePort() {
            return this.sourcePort;
        }

        public ListTransportLayerApplicationsResponseBodyApplicationsRules setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

    }

    public static class ListTransportLayerApplicationsResponseBodyApplicationsStaticIpV4List extends TeaModel {
        /**
         * <p>The IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>1.1.1.2</p>
         */
        @NameInMap("Address")
        public String address;

        /**
         * <p>The status of the IP address. Valid values:</p>
         * <ul>
         * <li>healthy: Healthy.</li>
         * <li>unhealthy: Unhealthy.</li>
         * <li>unknown: The IP address is being prepared.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>healthy</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListTransportLayerApplicationsResponseBodyApplicationsStaticIpV4List build(java.util.Map<String, ?> map) throws Exception {
            ListTransportLayerApplicationsResponseBodyApplicationsStaticIpV4List self = new ListTransportLayerApplicationsResponseBodyApplicationsStaticIpV4List();
            return TeaModel.build(map, self);
        }

        public ListTransportLayerApplicationsResponseBodyApplicationsStaticIpV4List setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public ListTransportLayerApplicationsResponseBodyApplicationsStaticIpV4List setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListTransportLayerApplicationsResponseBodyApplications extends TeaModel {
        /**
         * <p>The ID of the Layer 4 application.</p>
         * 
         * <strong>example:</strong>
         * <p>170997271816****</p>
         */
        @NameInMap("ApplicationId")
        public Long applicationId;

        /**
         * <p>The CNAME domain name corresponding to the Layer 4 acceleration application. This field is not empty only when the site is onboarded by using a CNAME record.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com.ialicdn.com</p>
         */
        @NameInMap("Cname")
        public String cname;

        /**
         * <p>Specifies whether to enable network access optimization for the Chinese mainland. Default value: off. Valid values:</p>
         * <ul>
         * <li>on: Enabled.</li>
         * <li>off: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("CrossBorderOptimization")
        public String crossBorderOptimization;

        /**
         * <p>Specifies whether to enable the IP access rule. After this feature is enabled, the IP access rules in WAF take effect for the Layer 4 application. Valid values:</p>
         * <ul>
         * <li>on: Enabled.</li>
         * <li>off: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("IpAccessRule")
        public String ipAccessRule;

        /**
         * <p>Specifies whether to enable IPv6. Valid values:</p>
         * <ul>
         * <li>on: Enabled.</li>
         * <li>off: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("Ipv6")
        public String ipv6;

        /**
         * <p>Specifies whether to enable connection keep-alive protection. Default value: off. Valid values:</p>
         * <ul>
         * <li>on: Enabled.</li>
         * <li>off: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>off</p>
         */
        @NameInMap("KeepAliveProtection")
        public String keepAliveProtection;

        /**
         * <p>The domain name of the Layer 4 application.</p>
         * 
         * <strong>example:</strong>
         * <p>test.example.com</p>
         */
        @NameInMap("RecordName")
        public String recordName;

        /**
         * <p>The list of forwarding rules.</p>
         */
        @NameInMap("Rules")
        public java.util.List<ListTransportLayerApplicationsResponseBodyApplicationsRules> rules;

        /**
         * <p>The number of forwarding rules included in the Layer 4 acceleration application.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RulesCount")
        public Integer rulesCount;

        /**
         * <p>The site ID.</p>
         * 
         * <strong>example:</strong>
         * <p>36556540048****</p>
         */
        @NameInMap("SiteId")
        public Long siteId;

        /**
         * <p>Specifies whether to enable the static IP address feature. Default value: off. Valid values:</p>
         * <ul>
         * <li>on: Enabled.</li>
         * <li>off: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("StaticIp")
        public String staticIp;

        /**
         * <p>The list of static IPv4 addresses assigned to the Layer 4 application after the static IP address feature is enabled.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("StaticIpV4List")
        public java.util.List<ListTransportLayerApplicationsResponseBodyApplicationsStaticIpV4List> staticIpV4List;

        /**
         * <p>The status of the Layer 4 application. Valid values:</p>
         * <ul>
         * <li><strong>deploying</strong>: Deploying. In this state, modification and deletion are not allowed.</li>
         * <li><strong>active</strong>: Active.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListTransportLayerApplicationsResponseBodyApplications build(java.util.Map<String, ?> map) throws Exception {
            ListTransportLayerApplicationsResponseBodyApplications self = new ListTransportLayerApplicationsResponseBodyApplications();
            return TeaModel.build(map, self);
        }

        public ListTransportLayerApplicationsResponseBodyApplications setApplicationId(Long applicationId) {
            this.applicationId = applicationId;
            return this;
        }
        public Long getApplicationId() {
            return this.applicationId;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setCname(String cname) {
            this.cname = cname;
            return this;
        }
        public String getCname() {
            return this.cname;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setCrossBorderOptimization(String crossBorderOptimization) {
            this.crossBorderOptimization = crossBorderOptimization;
            return this;
        }
        public String getCrossBorderOptimization() {
            return this.crossBorderOptimization;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setIpAccessRule(String ipAccessRule) {
            this.ipAccessRule = ipAccessRule;
            return this;
        }
        public String getIpAccessRule() {
            return this.ipAccessRule;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setIpv6(String ipv6) {
            this.ipv6 = ipv6;
            return this;
        }
        public String getIpv6() {
            return this.ipv6;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setKeepAliveProtection(String keepAliveProtection) {
            this.keepAliveProtection = keepAliveProtection;
            return this;
        }
        public String getKeepAliveProtection() {
            return this.keepAliveProtection;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setRecordName(String recordName) {
            this.recordName = recordName;
            return this;
        }
        public String getRecordName() {
            return this.recordName;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setRules(java.util.List<ListTransportLayerApplicationsResponseBodyApplicationsRules> rules) {
            this.rules = rules;
            return this;
        }
        public java.util.List<ListTransportLayerApplicationsResponseBodyApplicationsRules> getRules() {
            return this.rules;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setRulesCount(Integer rulesCount) {
            this.rulesCount = rulesCount;
            return this;
        }
        public Integer getRulesCount() {
            return this.rulesCount;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setSiteId(Long siteId) {
            this.siteId = siteId;
            return this;
        }
        public Long getSiteId() {
            return this.siteId;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setStaticIp(String staticIp) {
            this.staticIp = staticIp;
            return this;
        }
        public String getStaticIp() {
            return this.staticIp;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setStaticIpV4List(java.util.List<ListTransportLayerApplicationsResponseBodyApplicationsStaticIpV4List> staticIpV4List) {
            this.staticIpV4List = staticIpV4List;
            return this;
        }
        public java.util.List<ListTransportLayerApplicationsResponseBodyApplicationsStaticIpV4List> getStaticIpV4List() {
            return this.staticIpV4List;
        }

        public ListTransportLayerApplicationsResponseBodyApplications setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
