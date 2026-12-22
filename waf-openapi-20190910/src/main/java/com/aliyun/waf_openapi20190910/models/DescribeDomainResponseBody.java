// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeDomainResponseBody extends TeaModel {
    /**
     * <p>The configuration information of the domain name.</p>
     */
    @NameInMap("Domain")
    public DescribeDomainResponseBodyDomain domain;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D827FCFE-90A7-4330-9326-D33C8B4C7726</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeDomainResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainResponseBody self = new DescribeDomainResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDomainResponseBody setDomain(DescribeDomainResponseBodyDomain domain) {
        this.domain = domain;
        return this;
    }
    public DescribeDomainResponseBodyDomain getDomain() {
        return this.domain;
    }

    public DescribeDomainResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeDomainResponseBodyDomainCloudNativeInstancesProtocolPortConfigs extends TeaModel {
        /**
         * <p>The list of ports.</p>
         * 
         * <strong>example:</strong>
         * <p>[80]</p>
         */
        @NameInMap("Ports")
        public java.util.List<Integer> ports;

        /**
         * <p>The protocol type. Valid values:</p>
         * <ul>
         * <li><strong>http</strong>: HTTP.</li>
         * <li><strong>https</strong>: HTTPS.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>http</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        public static DescribeDomainResponseBodyDomainCloudNativeInstancesProtocolPortConfigs build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainResponseBodyDomainCloudNativeInstancesProtocolPortConfigs self = new DescribeDomainResponseBodyDomainCloudNativeInstancesProtocolPortConfigs();
            return TeaModel.build(map, self);
        }

        public DescribeDomainResponseBodyDomainCloudNativeInstancesProtocolPortConfigs setPorts(java.util.List<Integer> ports) {
            this.ports = ports;
            return this;
        }
        public java.util.List<Integer> getPorts() {
            return this.ports;
        }

        public DescribeDomainResponseBodyDomainCloudNativeInstancesProtocolPortConfigs setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class DescribeDomainResponseBodyDomainCloudNativeInstances extends TeaModel {
        /**
         * <p>The type of the cloud service instance. Valid values:</p>
         * <ul>
         * <li><strong>SLB</strong>: Classic Load Balancing (CLB) instance.</li>
         * <li><strong>ECS</strong>: cloud server ECS instance.</li>
         * <li><strong>ALB</strong>: Application Load Balancing (ALB) instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ALB</p>
         */
        @NameInMap("CloudNativeProductName")
        public String cloudNativeProductName;

        /**
         * <p>The list of public IP addresses of the cloud service instance.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;39.XX.XX.197&quot;]</p>
         */
        @NameInMap("IPAddressList")
        public java.util.List<String> IPAddressList;

        /**
         * <p>The ID of the cloud service instance.</p>
         * 
         * <strong>example:</strong>
         * <p>alb-s65nua68wdedsp****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The list of protocol and port configurations.</p>
         */
        @NameInMap("ProtocolPortConfigs")
        public java.util.List<DescribeDomainResponseBodyDomainCloudNativeInstancesProtocolPortConfigs> protocolPortConfigs;

        /**
         * <p>The type of the traffic redirection port. Valid values:</p>
         * <ul>
         * <li><strong>SLB-L4</strong>: traffic is redirected from a Layer 4 listening port of a Classic Load Balancing (CLB) instance to WAF for protection.</li>
         * <li><strong>SLB-L7</strong>: traffic is redirected from a Layer 7 listening port of a CLB instance to WAF for protection.</li>
         * <li><strong>ECS</strong>: traffic is redirected from a listening port of a cloud server ECS instance to WAF for protection.</li>
         * <li><strong>ALB</strong>: traffic is redirected from an HTTP or HTTPS listening port of an Application Load Balancing (ALB) instance to WAF for protection.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ALB</p>
         */
        @NameInMap("RedirectionTypeName")
        public String redirectionTypeName;

        public static DescribeDomainResponseBodyDomainCloudNativeInstances build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainResponseBodyDomainCloudNativeInstances self = new DescribeDomainResponseBodyDomainCloudNativeInstances();
            return TeaModel.build(map, self);
        }

        public DescribeDomainResponseBodyDomainCloudNativeInstances setCloudNativeProductName(String cloudNativeProductName) {
            this.cloudNativeProductName = cloudNativeProductName;
            return this;
        }
        public String getCloudNativeProductName() {
            return this.cloudNativeProductName;
        }

        public DescribeDomainResponseBodyDomainCloudNativeInstances setIPAddressList(java.util.List<String> IPAddressList) {
            this.IPAddressList = IPAddressList;
            return this;
        }
        public java.util.List<String> getIPAddressList() {
            return this.IPAddressList;
        }

        public DescribeDomainResponseBodyDomainCloudNativeInstances setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeDomainResponseBodyDomainCloudNativeInstances setProtocolPortConfigs(java.util.List<DescribeDomainResponseBodyDomainCloudNativeInstancesProtocolPortConfigs> protocolPortConfigs) {
            this.protocolPortConfigs = protocolPortConfigs;
            return this;
        }
        public java.util.List<DescribeDomainResponseBodyDomainCloudNativeInstancesProtocolPortConfigs> getProtocolPortConfigs() {
            return this.protocolPortConfigs;
        }

        public DescribeDomainResponseBodyDomainCloudNativeInstances setRedirectionTypeName(String redirectionTypeName) {
            this.redirectionTypeName = redirectionTypeName;
            return this;
        }
        public String getRedirectionTypeName() {
            return this.redirectionTypeName;
        }

    }

    public static class DescribeDomainResponseBodyDomainLogHeaders extends TeaModel {
        /**
         * <p>The name of the traffic marking field.</p>
         * 
         * <strong>example:</strong>
         * <p>ALIWAF-TAG</p>
         */
        @NameInMap("k")
        public String k;

        /**
         * <p>The value of the traffic marking field.</p>
         * 
         * <strong>example:</strong>
         * <p>Yes</p>
         */
        @NameInMap("v")
        public String v;

        public static DescribeDomainResponseBodyDomainLogHeaders build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainResponseBodyDomainLogHeaders self = new DescribeDomainResponseBodyDomainLogHeaders();
            return TeaModel.build(map, self);
        }

        public DescribeDomainResponseBodyDomainLogHeaders setK(String k) {
            this.k = k;
            return this;
        }
        public String getK() {
            return this.k;
        }

        public DescribeDomainResponseBodyDomainLogHeaders setV(String v) {
            this.v = v;
            return this;
        }
        public String getV() {
            return this.v;
        }

    }

    public static class DescribeDomainResponseBodyDomain extends TeaModel {
        /**
         * <p>The method that WAF uses to obtain the actual IP address of the client. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: WAF reads the first value of the X-Forwarded-For (XFF) field in the request header as the client IP address.</li>
         * <li><strong>1</strong>: WAF reads the value of a custom field that you specified in the request header as the client IP address.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when <strong>IsAccessProduct</strong> is set to <strong>1</strong> (which indicates that another Layer 7 proxy service is configured in front of WAF).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AccessHeaderMode")
        public Integer accessHeaderMode;

        /**
         * <p>The list of custom fields used to obtain the client IP address.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessHeaderMode</strong> is set to <strong>1</strong> (which indicates that WAF reads the value of a custom field that you specified in the request header as the client IP address).</p>
         * </blockquote>
         */
        @NameInMap("AccessHeaders")
        public java.util.List<String> accessHeaders;

        /**
         * <p>The Website Config method. Valid values:</p>
         * <ul>
         * <li><strong>waf-cloud-dns</strong>: CNAME record.</li>
         * <li><strong>waf-cloud-native</strong>: transparent proxy mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>waf-cloud-dns</p>
         */
        @NameInMap("AccessType")
        public String accessType;

        /**
         * <p>The list of configurations for transparent proxy mode.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-native</strong> (which indicates that the domain name is added to WAF in transparent proxy mode).</p>
         * </blockquote>
         */
        @NameInMap("CloudNativeInstances")
        public java.util.List<DescribeDomainResponseBodyDomainCloudNativeInstances> cloudNativeInstances;

        /**
         * <p>The type of the cluster that corresponds to the WAF instance. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: physical cluster.</li>
         * <li><strong>1</strong>: virtual cluster, which is a WAF exclusive cluster.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ClusterType")
        public Integer clusterType;

        /**
         * <p>The CNAME address assigned by WAF to the domain name.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>kdmqyi3ck7xogegxpiyfpb0fj21mgkxn.****.com</p>
         */
        @NameInMap("Cname")
        public String cname;

        /**
         * <p>The connection timeout period of the WAF cluster. Unit: seconds.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("ConnectionTime")
        public Integer connectionTime;

        /**
         * <p>The list of HTTP/2 ports.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record) and <strong>HttpsPort</strong> is not empty (which indicates that the domain name uses the HTTPS protocol).</p>
         * </blockquote>
         */
        @NameInMap("Http2Port")
        public java.util.List<Integer> http2Port;

        /**
         * <p>The list of HTTP ports.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
         * </blockquote>
         */
        @NameInMap("HttpPort")
        public java.util.List<Integer> httpPort;

        /**
         * <p>Specifies whether the HTTP back-to-origin feature is enabled. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled.</li>
         * <li><strong>1</strong>: enabled.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record) and <strong>HttpsPort</strong> is not empty (which indicates that the domain name uses the HTTPS protocol).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("HttpToUserIp")
        public Integer httpToUserIp;

        /**
         * <p>The list of HTTPS ports.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
         * </blockquote>
         */
        @NameInMap("HttpsPort")
        public java.util.List<Integer> httpsPort;

        /**
         * <p>Specifies whether HTTPS force redirect is enabled. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled.</li>
         * <li><strong>1</strong>: enabled.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record) and <strong>HttpsPort</strong> is not empty (which indicates that the domain name uses the HTTPS protocol).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("HttpsRedirect")
        public Integer httpsRedirect;

        /**
         * <p>Specifies whether protocol follow for IPv4 back-to-origin and origin fetch over IPv6 is enabled. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled.</li>
         * <li><strong>1</strong>: enabled.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IpFollowStatus")
        public Integer ipFollowStatus;

        /**
         * <p>Specifies whether another Layer 7 proxy, such as Anti-DDoS Pro or CDN, is configured in front of WAF for the domain name. This indicates whether client access traffic is forwarded by another Layer 7 proxy before it reaches WAF. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: no.</li>
         * <li><strong>1</strong>: yes.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IsAccessProduct")
        public Integer isAccessProduct;

        /**
         * <p>Specifies whether to maintain persistent connections. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: yes.</p>
         * </li>
         * <li><p><strong>false</strong>: no.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Keepalive")
        public Boolean keepalive;

        /**
         * <p>The number of requests that reuse a persistent connection. Valid values: 60 to 1000. Unit: requests.</p>
         * <blockquote>
         * <p>This parameter specifies the number of requests that can reuse a persistent connection after persistent connections are enabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("KeepaliveRequests")
        public Integer keepaliveRequests;

        /**
         * <p>The timeout period for idle persistent connections. Valid values: 1 to 60. Default value: 15. Unit: seconds.</p>
         * <blockquote>
         * <p>This parameter specifies the idle time after which a reused persistent connection is released.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("KeepaliveTimeout")
        public Integer keepaliveTimeout;

        /**
         * <p>The load balancing algorithm used for back-to-origin routing. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: IP hash algorithm.</li>
         * <li><strong>1</strong>: round-robin algorithm.</li>
         * <li><strong>2</strong>: least time algorithm.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("LoadBalancing")
        public Integer loadBalancing;

        /**
         * <p>The traffic marking field and value of the domain name, which are used to mark the traffic processed by WAF.</p>
         * <blockquote>
         * <p>This parameter is returned only when the traffic marking feature is enabled for the domain name.</p>
         * </blockquote>
         */
        @NameInMap("LogHeaders")
        public java.util.List<DescribeDomainResponseBodyDomainLogHeaders> logHeaders;

        /**
         * <p>The read connection timeout period of the WAF cluster. Unit: seconds.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("ReadTime")
        public Integer readTime;

        /**
         * <p>The ID of the resource group to which the WAF instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm2mkrunv****</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>Specifies whether to retry when WAF fails to forward requests to the origin server. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: yes.</p>
         * </li>
         * <li><p><strong>false</strong>: no.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Retry")
        public Boolean retry;

        /**
         * <p>The custom value of the SNI extension field. An empty value indicates that no custom SNI value is specified, and the value of the <strong>Host</strong> field in the request header is used as the value of the SNI extension field by default.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>SniStatus</strong> is set to <strong>1</strong> (which indicates that back-to-origin SNI is enabled).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>waf.example.com</p>
         */
        @NameInMap("SniHost")
        public String sniHost;

        /**
         * <p>Specifies whether back-to-origin SNI is enabled. Back-to-origin SNI indicates that when WAF forwards client requests to the origin server and performs a TLS handshake with the origin server, WAF specifies the host to be accessed by using the Server Name Indication (SNI) extension field and establishes an HTTPS connection to the host. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled.</li>
         * <li><strong>1</strong>: enabled.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record) and <strong>HttpsPort</strong> is not empty (which indicates that the domain name uses the HTTPS protocol).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SniStatus")
        public Integer sniStatus;

        /**
         * <p>The address of the origin server.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
         * </blockquote>
         */
        @NameInMap("SourceIps")
        public java.util.List<String> sourceIps;

        /**
         * <p>The version of the current domain name configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("Version")
        public Long version;

        /**
         * <p>The write connection timeout period of the WAF cluster. Unit: seconds.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong> (which indicates that the domain name is added to WAF by using the CNAME record).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("WriteTime")
        public Integer writeTime;

        public static DescribeDomainResponseBodyDomain build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainResponseBodyDomain self = new DescribeDomainResponseBodyDomain();
            return TeaModel.build(map, self);
        }

        public DescribeDomainResponseBodyDomain setAccessHeaderMode(Integer accessHeaderMode) {
            this.accessHeaderMode = accessHeaderMode;
            return this;
        }
        public Integer getAccessHeaderMode() {
            return this.accessHeaderMode;
        }

        public DescribeDomainResponseBodyDomain setAccessHeaders(java.util.List<String> accessHeaders) {
            this.accessHeaders = accessHeaders;
            return this;
        }
        public java.util.List<String> getAccessHeaders() {
            return this.accessHeaders;
        }

        public DescribeDomainResponseBodyDomain setAccessType(String accessType) {
            this.accessType = accessType;
            return this;
        }
        public String getAccessType() {
            return this.accessType;
        }

        public DescribeDomainResponseBodyDomain setCloudNativeInstances(java.util.List<DescribeDomainResponseBodyDomainCloudNativeInstances> cloudNativeInstances) {
            this.cloudNativeInstances = cloudNativeInstances;
            return this;
        }
        public java.util.List<DescribeDomainResponseBodyDomainCloudNativeInstances> getCloudNativeInstances() {
            return this.cloudNativeInstances;
        }

        public DescribeDomainResponseBodyDomain setClusterType(Integer clusterType) {
            this.clusterType = clusterType;
            return this;
        }
        public Integer getClusterType() {
            return this.clusterType;
        }

        public DescribeDomainResponseBodyDomain setCname(String cname) {
            this.cname = cname;
            return this;
        }
        public String getCname() {
            return this.cname;
        }

        public DescribeDomainResponseBodyDomain setConnectionTime(Integer connectionTime) {
            this.connectionTime = connectionTime;
            return this;
        }
        public Integer getConnectionTime() {
            return this.connectionTime;
        }

        public DescribeDomainResponseBodyDomain setHttp2Port(java.util.List<Integer> http2Port) {
            this.http2Port = http2Port;
            return this;
        }
        public java.util.List<Integer> getHttp2Port() {
            return this.http2Port;
        }

        public DescribeDomainResponseBodyDomain setHttpPort(java.util.List<Integer> httpPort) {
            this.httpPort = httpPort;
            return this;
        }
        public java.util.List<Integer> getHttpPort() {
            return this.httpPort;
        }

        public DescribeDomainResponseBodyDomain setHttpToUserIp(Integer httpToUserIp) {
            this.httpToUserIp = httpToUserIp;
            return this;
        }
        public Integer getHttpToUserIp() {
            return this.httpToUserIp;
        }

        public DescribeDomainResponseBodyDomain setHttpsPort(java.util.List<Integer> httpsPort) {
            this.httpsPort = httpsPort;
            return this;
        }
        public java.util.List<Integer> getHttpsPort() {
            return this.httpsPort;
        }

        public DescribeDomainResponseBodyDomain setHttpsRedirect(Integer httpsRedirect) {
            this.httpsRedirect = httpsRedirect;
            return this;
        }
        public Integer getHttpsRedirect() {
            return this.httpsRedirect;
        }

        public DescribeDomainResponseBodyDomain setIpFollowStatus(Integer ipFollowStatus) {
            this.ipFollowStatus = ipFollowStatus;
            return this;
        }
        public Integer getIpFollowStatus() {
            return this.ipFollowStatus;
        }

        public DescribeDomainResponseBodyDomain setIsAccessProduct(Integer isAccessProduct) {
            this.isAccessProduct = isAccessProduct;
            return this;
        }
        public Integer getIsAccessProduct() {
            return this.isAccessProduct;
        }

        public DescribeDomainResponseBodyDomain setKeepalive(Boolean keepalive) {
            this.keepalive = keepalive;
            return this;
        }
        public Boolean getKeepalive() {
            return this.keepalive;
        }

        public DescribeDomainResponseBodyDomain setKeepaliveRequests(Integer keepaliveRequests) {
            this.keepaliveRequests = keepaliveRequests;
            return this;
        }
        public Integer getKeepaliveRequests() {
            return this.keepaliveRequests;
        }

        public DescribeDomainResponseBodyDomain setKeepaliveTimeout(Integer keepaliveTimeout) {
            this.keepaliveTimeout = keepaliveTimeout;
            return this;
        }
        public Integer getKeepaliveTimeout() {
            return this.keepaliveTimeout;
        }

        public DescribeDomainResponseBodyDomain setLoadBalancing(Integer loadBalancing) {
            this.loadBalancing = loadBalancing;
            return this;
        }
        public Integer getLoadBalancing() {
            return this.loadBalancing;
        }

        public DescribeDomainResponseBodyDomain setLogHeaders(java.util.List<DescribeDomainResponseBodyDomainLogHeaders> logHeaders) {
            this.logHeaders = logHeaders;
            return this;
        }
        public java.util.List<DescribeDomainResponseBodyDomainLogHeaders> getLogHeaders() {
            return this.logHeaders;
        }

        public DescribeDomainResponseBodyDomain setReadTime(Integer readTime) {
            this.readTime = readTime;
            return this;
        }
        public Integer getReadTime() {
            return this.readTime;
        }

        public DescribeDomainResponseBodyDomain setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public DescribeDomainResponseBodyDomain setRetry(Boolean retry) {
            this.retry = retry;
            return this;
        }
        public Boolean getRetry() {
            return this.retry;
        }

        public DescribeDomainResponseBodyDomain setSniHost(String sniHost) {
            this.sniHost = sniHost;
            return this;
        }
        public String getSniHost() {
            return this.sniHost;
        }

        public DescribeDomainResponseBodyDomain setSniStatus(Integer sniStatus) {
            this.sniStatus = sniStatus;
            return this;
        }
        public Integer getSniStatus() {
            return this.sniStatus;
        }

        public DescribeDomainResponseBodyDomain setSourceIps(java.util.List<String> sourceIps) {
            this.sourceIps = sourceIps;
            return this;
        }
        public java.util.List<String> getSourceIps() {
            return this.sourceIps;
        }

        public DescribeDomainResponseBodyDomain setVersion(Long version) {
            this.version = version;
            return this;
        }
        public Long getVersion() {
            return this.version;
        }

        public DescribeDomainResponseBodyDomain setWriteTime(Integer writeTime) {
            this.writeTime = writeTime;
            return this;
        }
        public Integer getWriteTime() {
            return this.writeTime;
        }

    }

}
