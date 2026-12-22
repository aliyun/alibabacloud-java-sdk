// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class ModifyDomainRequest extends TeaModel {
    /**
     * <p>The method that WAF uses to obtain the actual IP address of the client. Valid values:</p>
     * <ul>
     * <li><strong>0</strong> (default): WAF reads the first value of the X-Forwarded-For (XFF) header field as the client IP address.</li>
     * <li><strong>1</strong>: WAF reads the value of a custom header field that you specify as the client IP address.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when <strong>IsAccessProduct</strong> is set to <strong>1</strong>, which indicates that a Layer 7 proxy is configured in front of WAF.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("AccessHeaderMode")
    public Integer accessHeaderMode;

    /**
     * <p>The list of custom header fields used to obtain the client IP address. Specify the fields in the <code>[&quot;header1&quot;,&quot;header2&quot;,...]</code> format.</p>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessHeaderMode</strong> is set to <strong>1</strong>, which indicates that WAF reads the value of a custom header field that you specify as the client IP address.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[&quot;X-Client-IP&quot;]</p>
     */
    @NameInMap("AccessHeaders")
    public String accessHeaders;

    /**
     * <p>The access mode of the domain name. Valid values:</p>
     * <ul>
     * <li><p><strong>waf-cloud-dns</strong> (default): CNAME record mode.</p>
     * </li>
     * <li><p><strong>waf-cloud-native</strong>: transparent proxy mode.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>waf-cloud-dns</p>
     */
    @NameInMap("AccessType")
    public String accessType;

    /**
     * <p>The list of server and port configurations for transparent proxy mode. The value is a string that represents a JSON array. Each element in the JSON array is a struct that contains the following fields:</p>
     * <ul>
     * <li><strong>ProtocolPortConfigs</strong>: JSON array | Required | The list of protocol and port configurations. Each element in the JSON array is a struct that contains the following fields:<ul>
     * <li><strong>Ports</strong>: Array | Required | The list of ports. Specify the ports in the <code>[port1,port2,...]</code> format.</li>
     * <li><strong>Protocol</strong>: String | Required | The protocol type. Valid values: <strong>http</strong> and <strong>https</strong>.</li>
     * </ul>
     * </li>
     * <li><strong>CloudNativeProductName</strong>: String | Required | The type of the cloud service instance. Valid values: <strong>ECS</strong>, <strong>SLB</strong>, and <strong>ALB</strong>.</li>
     * <li><strong>RedirectionTypeName</strong>: String | Required | The type of the traffic redirection port. Valid values: <strong>ECS</strong> (ECS port), <strong>SLB-L4</strong> (Layer 4 SLB port), <strong>SLB-L7</strong> (Layer 7 SLB port), and <strong>ALB</strong> (ALB port).</li>
     * <li><strong>InstanceId</strong>: String | Required | The ID of the cloud service instance.</li>
     * <li><strong>IPAddressList</strong>: Array | Required | The list of public IP addresses of the cloud service instance. Specify the IP addresses in the <code>[&quot;ip1&quot;,&quot;ip2&quot;,...]</code> format.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-native</strong>, which indicates that the domain name is added to WAF in transparent proxy mode.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;ProtocolPortConfigs&quot;:[{&quot;Ports&quot;:[80],&quot;Protocol&quot;:&quot;http&quot;}],&quot;RedirectionTypeName&quot;:&quot;ALB&quot;,&quot;InstanceId&quot;:&quot;alb-s65nua68wdedsp****&quot;,&quot;IPAddressList&quot;:[&quot;182.XX.XX.113&quot;],&quot;CloudNativeProductName&quot;:&quot;ALB&quot;}]</p>
     */
    @NameInMap("CloudNativeInstances")
    public String cloudNativeInstances;

    /**
     * <p>The type of the WAF protection cluster. Valid values:</p>
     * <ul>
     * <li><strong>0</strong> (default): physical cluster.</li>
     * <li><strong>1</strong>: virtual cluster, which is a WAF exclusive cluster.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ClusterType")
    public Integer clusterType;

    /**
     * <p>The connection timeout period for the WAF exclusive cluster. Unit: seconds.</p>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>ClusterType</strong> is set to <strong>1</strong>, which indicates that a WAF exclusive cluster is used.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("ConnectionTime")
    public Integer connectionTime;

    /**
     * <p>The domain name to be managed.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86373.html">DescribeDomainNames</a> operation to query all domain names that are added to WAF for protection.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The list of HTTP/2 ports. Specify the ports in the <code>[port1,port2,...]</code> format.</p>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>HttpsPort</strong> is not empty, which indicates that the domain name uses the HTTPS protocol.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[443]</p>
     */
    @NameInMap("Http2Port")
    public String http2Port;

    /**
     * <p>The list of HTTP ports. Specify the ports in the <code>[port1,port2,...]</code> format.</p>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode. If you specify this parameter, the domain name uses the HTTP protocol. <strong>HttpPort</strong> and <strong>HttpsPort</strong> cannot be left empty at the same time.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[80]</p>
     */
    @NameInMap("HttpPort")
    public String httpPort;

    /**
     * <p>Specifies whether to enable HTTP back-to-origin routing. After this feature is enabled, HTTPS requests are forwarded to the origin server over HTTP. The default back-to-origin port is 80. Valid values:</p>
     * <ul>
     * <li><strong>0</strong> (default): disables HTTP back-to-origin routing.</li>
     * <li><strong>1</strong>: enables HTTP back-to-origin routing.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>HttpsPort</strong> is not empty, which indicates that the domain name uses the HTTPS protocol.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("HttpToUserIp")
    public Integer httpToUserIp;

    /**
     * <p>The list of HTTPS ports. Specify the ports in the <code>[port1,port2,...]</code> format.</p>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode. If you specify this parameter, the domain name uses the HTTPS protocol. <strong>HttpPort</strong> and <strong>HttpsPort</strong> cannot be left empty at the same time.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[443]</p>
     */
    @NameInMap("HttpsPort")
    public String httpsPort;

    /**
     * <p>Specifies whether to enable forced HTTPS redirection. After this feature is enabled, HTTP requests from clients are forcibly redirected to HTTPS requests. The default redirection port is 443. Valid values:</p>
     * <ul>
     * <li><strong>0</strong> (default): disables forced HTTPS redirection.</li>
     * <li><strong>1</strong>: enables forced HTTPS redirection.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>HttpsPort</strong> is not empty, which indicates that the domain name uses the HTTPS protocol.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("HttpsRedirect")
    public Integer httpsRedirect;

    /**
     * <p>The ID of the WAF instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> operation to query the ID of the current WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-7pp26f1****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>Specifies whether to enable the IPv4/IPv6 back-to-origin protocol follow feature when the origin server addresses include both IPv4 and IPv6 addresses. After this feature is enabled, WAF forwards requests from IPv4 addresses to IPv4 origin servers and requests from IPv6 addresses to IPv6 origin servers. Valid values:</p>
     * <ul>
     * <li><strong>0</strong> (default): disabled.</li>
     * <li><strong>1</strong>: enabled.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("IpFollowStatus")
    public Integer ipFollowStatus;

    /**
     * <p>Specifies whether a Layer 7 proxy, such as Anti-DDoS Pro or CDN, is configured in front of WAF for the domain name. This indicates whether client traffic is forwarded by another Layer 7 proxy before it reaches WAF. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: no.</li>
     * <li><strong>1</strong>: yes.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("IsAccessProduct")
    public Integer isAccessProduct;

    /**
     * <p>Specifies whether to keep persistent connections alive. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong> (default): keeps persistent connections alive.</p>
     * </li>
     * <li><p><strong>false</strong>: does not keep persistent connections alive.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Keepalive")
    public Boolean keepalive;

    /**
     * <p>The number of requests that can be reused over a persistent connection. Valid values: 60 to 1000. Unit: requests.</p>
     * <blockquote>
     * <p>This parameter specifies the number of requests that can be reused over a persistent connection after persistent connections are enabled.</p>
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
     * <p>This parameter specifies the period of time after which an idle persistent connection is released.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("KeepaliveTimeout")
    public Integer keepaliveTimeout;

    /**
     * <p>The load balancing algorithm used for back-to-origin routing. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: IP hash.</li>
     * <li><strong>1</strong>: Round-robin.</li>
     * <li><strong>2</strong>: Least time.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("LoadBalancing")
    public Integer loadBalancing;

    /**
     * <p>The traffic marking field and value for the domain name, which are used to mark the traffic processed by WAF.</p>
     * <p>The value of this parameter is in the <code>[{&quot;k&quot;:&quot;_key_&quot;,&quot;v&quot;:&quot;_value_&quot;}]</code> format. <code>_key_</code> specifies the custom request header field, and <code>_value_</code> specifies the value of the field.</p>
     * <p>By specifying a custom request header field and its value, WAF automatically adds the specified custom field and value to the request header as a traffic mark when the access traffic of the domain name passes through WAF. This facilitates statistics collection by backend services.</p>
     * <blockquote>
     * <p>If the custom header field already exists in the request, the system overwrites the value of the custom field in the request with the specified traffic mark value.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;k&quot;:&quot;ALIWAF-TAG&quot;,&quot;v&quot;:&quot;Yes&quot;}]</p>
     */
    @NameInMap("LogHeaders")
    public String logHeaders;

    /**
     * <p>The read connection timeout period for the WAF exclusive cluster. Unit: seconds.</p>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>ClusterType</strong> is set to <strong>1</strong>, which indicates that a WAF exclusive cluster is used.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>120</p>
     */
    @NameInMap("ReadTime")
    public Integer readTime;

    /**
     * <p>The region where the WAF instance resides. Valid values:</p>
     * <ul>
     * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
     * </li>
     * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group to which the WAF instance belongs in Resource Management.</p>
     * <p>If you do not specify this parameter, the default resource group is used.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-atstuj3rtop****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>Specifies whether to retry when WAF fails to forward requests to the origin server. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong> (default): retries.</p>
     * </li>
     * <li><p><strong>false</strong>: does not retry.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Retry")
    public Boolean retry;

    /**
     * <p>The custom value of the SNI extension field. If you do not specify this parameter, the value of the <strong>Host</strong> field in the request header is used as the value of the SNI extension field by default.</p>
     * <p>In most cases, you do not need to customize the SNI value unless your business has special configuration requirements and you want WAF to use an SNI value that is different from the actual request host in back-to-origin requests. This parameter specifies the custom SNI value.</p>
     * <blockquote>
     * <p>This parameter is required only when <strong>SniStatus</strong> is set to <strong>1</strong>, which indicates that back-to-origin SNI is enabled.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>waf.example.com</p>
     */
    @NameInMap("SniHost")
    public String sniHost;

    /**
     * <p>Specifies whether to enable back-to-origin SNI. Back-to-origin SNI means that when WAF forwards client requests to the origin server and performs a TLS handshake with the origin server, WAF specifies the host to be accessed by using the Server Name Indication (SNI) extension field and establishes an HTTPS connection to the host. If your origin server has multiple virtual hosts that correspond to different domain names, you must enable back-to-origin SNI. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: disables back-to-origin SNI.</li>
     * <li><strong>1</strong>: enables back-to-origin SNI.</li>
     * </ul>
     * <p>By default, back-to-origin SNI is disabled for WAF instances in the Chinese mainland and enabled for WAF instances outside the Chinese mainland.</p>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>HttpsPort</strong> is not empty, which indicates that the domain name uses the HTTPS protocol.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SniStatus")
    public Integer sniStatus;

    /**
     * <p>The IP addresses of the origin server or the back-to-origin domain name for the domain name. You can specify only one of the following items:</p>
     * <ul>
     * <li>To specify the IP addresses of the origin server, use the <code>[&quot;ip1&quot;,&quot;ip2&quot;,...]</code> format. You can add up to 20 IP addresses.</li>
     * <li>To specify the back-to-origin domain name, use the <code>[&quot;domain&quot;]</code> format. You can specify only one domain name.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[&quot;39.XX.XX.197&quot;]</p>
     */
    @NameInMap("SourceIps")
    public String sourceIps;

    /**
     * <p>The write connection timeout period for the WAF exclusive cluster. Unit: seconds.</p>
     * <blockquote>
     * <p>This parameter is required only when <strong>AccessType</strong> is set to <strong>waf-cloud-dns</strong>, which indicates that the domain name is added to WAF in CNAME record mode, and <strong>ClusterType</strong> is set to <strong>1</strong>, which indicates that a WAF exclusive cluster is used.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>120</p>
     */
    @NameInMap("WriteTime")
    public Integer writeTime;

    public static ModifyDomainRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDomainRequest self = new ModifyDomainRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDomainRequest setAccessHeaderMode(Integer accessHeaderMode) {
        this.accessHeaderMode = accessHeaderMode;
        return this;
    }
    public Integer getAccessHeaderMode() {
        return this.accessHeaderMode;
    }

    public ModifyDomainRequest setAccessHeaders(String accessHeaders) {
        this.accessHeaders = accessHeaders;
        return this;
    }
    public String getAccessHeaders() {
        return this.accessHeaders;
    }

    public ModifyDomainRequest setAccessType(String accessType) {
        this.accessType = accessType;
        return this;
    }
    public String getAccessType() {
        return this.accessType;
    }

    public ModifyDomainRequest setCloudNativeInstances(String cloudNativeInstances) {
        this.cloudNativeInstances = cloudNativeInstances;
        return this;
    }
    public String getCloudNativeInstances() {
        return this.cloudNativeInstances;
    }

    public ModifyDomainRequest setClusterType(Integer clusterType) {
        this.clusterType = clusterType;
        return this;
    }
    public Integer getClusterType() {
        return this.clusterType;
    }

    public ModifyDomainRequest setConnectionTime(Integer connectionTime) {
        this.connectionTime = connectionTime;
        return this;
    }
    public Integer getConnectionTime() {
        return this.connectionTime;
    }

    public ModifyDomainRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public ModifyDomainRequest setHttp2Port(String http2Port) {
        this.http2Port = http2Port;
        return this;
    }
    public String getHttp2Port() {
        return this.http2Port;
    }

    public ModifyDomainRequest setHttpPort(String httpPort) {
        this.httpPort = httpPort;
        return this;
    }
    public String getHttpPort() {
        return this.httpPort;
    }

    public ModifyDomainRequest setHttpToUserIp(Integer httpToUserIp) {
        this.httpToUserIp = httpToUserIp;
        return this;
    }
    public Integer getHttpToUserIp() {
        return this.httpToUserIp;
    }

    public ModifyDomainRequest setHttpsPort(String httpsPort) {
        this.httpsPort = httpsPort;
        return this;
    }
    public String getHttpsPort() {
        return this.httpsPort;
    }

    public ModifyDomainRequest setHttpsRedirect(Integer httpsRedirect) {
        this.httpsRedirect = httpsRedirect;
        return this;
    }
    public Integer getHttpsRedirect() {
        return this.httpsRedirect;
    }

    public ModifyDomainRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyDomainRequest setIpFollowStatus(Integer ipFollowStatus) {
        this.ipFollowStatus = ipFollowStatus;
        return this;
    }
    public Integer getIpFollowStatus() {
        return this.ipFollowStatus;
    }

    public ModifyDomainRequest setIsAccessProduct(Integer isAccessProduct) {
        this.isAccessProduct = isAccessProduct;
        return this;
    }
    public Integer getIsAccessProduct() {
        return this.isAccessProduct;
    }

    public ModifyDomainRequest setKeepalive(Boolean keepalive) {
        this.keepalive = keepalive;
        return this;
    }
    public Boolean getKeepalive() {
        return this.keepalive;
    }

    public ModifyDomainRequest setKeepaliveRequests(Integer keepaliveRequests) {
        this.keepaliveRequests = keepaliveRequests;
        return this;
    }
    public Integer getKeepaliveRequests() {
        return this.keepaliveRequests;
    }

    public ModifyDomainRequest setKeepaliveTimeout(Integer keepaliveTimeout) {
        this.keepaliveTimeout = keepaliveTimeout;
        return this;
    }
    public Integer getKeepaliveTimeout() {
        return this.keepaliveTimeout;
    }

    public ModifyDomainRequest setLoadBalancing(Integer loadBalancing) {
        this.loadBalancing = loadBalancing;
        return this;
    }
    public Integer getLoadBalancing() {
        return this.loadBalancing;
    }

    public ModifyDomainRequest setLogHeaders(String logHeaders) {
        this.logHeaders = logHeaders;
        return this;
    }
    public String getLogHeaders() {
        return this.logHeaders;
    }

    public ModifyDomainRequest setReadTime(Integer readTime) {
        this.readTime = readTime;
        return this;
    }
    public Integer getReadTime() {
        return this.readTime;
    }

    public ModifyDomainRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyDomainRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ModifyDomainRequest setRetry(Boolean retry) {
        this.retry = retry;
        return this;
    }
    public Boolean getRetry() {
        return this.retry;
    }

    public ModifyDomainRequest setSniHost(String sniHost) {
        this.sniHost = sniHost;
        return this;
    }
    public String getSniHost() {
        return this.sniHost;
    }

    public ModifyDomainRequest setSniStatus(Integer sniStatus) {
        this.sniStatus = sniStatus;
        return this;
    }
    public Integer getSniStatus() {
        return this.sniStatus;
    }

    public ModifyDomainRequest setSourceIps(String sourceIps) {
        this.sourceIps = sourceIps;
        return this;
    }
    public String getSourceIps() {
        return this.sourceIps;
    }

    public ModifyDomainRequest setWriteTime(Integer writeTime) {
        this.writeTime = writeTime;
        return this;
    }
    public Integer getWriteTime() {
        return this.writeTime;
    }

}
