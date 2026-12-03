// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetOriginPoolResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the origin address pool is enabled. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Enabled")
    public Boolean enabled;

    /**
     * <p>The origin address pool ID.</p>
     * 
     * <strong>example:</strong>
     * <p>103852052519****</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The name of the origin address pool. The name must be unique within a site.</p>
     * 
     * <strong>example:</strong>
     * <p>pool1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The information about the origin servers added to the origin address pool.</p>
     */
    @NameInMap("Origins")
    public java.util.List<GetOriginPoolResponseBodyOrigins> origins;

    /**
     * <p>The domain name allocated to the origin IPAM pool, which can be used as the addresses of the origin server for records under the site.</p>
     * 
     * <strong>example:</strong>
     * <p>pool1.example.com</p>
     */
    @NameInMap("RecordName")
    public String recordName;

    /**
     * <p>The number of load balancing that reference this origin IPAM pool.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("ReferenceLBCount")
    public Integer referenceLBCount;

    /**
     * <p>The reference information of the origin IPAM pool. An origin IPAM pool is considered referenced when it is configured in load balancing or configured as an origin server in a record.</p>
     */
    @NameInMap("References")
    public GetOriginPoolResponseBodyReferences references;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>04F0F334-1335-436C-A1D7-6C044FE73368</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the site to which the origin address pool belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>21655860979****</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static GetOriginPoolResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetOriginPoolResponseBody self = new GetOriginPoolResponseBody();
        return TeaModel.build(map, self);
    }

    public GetOriginPoolResponseBody setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public GetOriginPoolResponseBody setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public GetOriginPoolResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetOriginPoolResponseBody setOrigins(java.util.List<GetOriginPoolResponseBodyOrigins> origins) {
        this.origins = origins;
        return this;
    }
    public java.util.List<GetOriginPoolResponseBodyOrigins> getOrigins() {
        return this.origins;
    }

    public GetOriginPoolResponseBody setRecordName(String recordName) {
        this.recordName = recordName;
        return this;
    }
    public String getRecordName() {
        return this.recordName;
    }

    public GetOriginPoolResponseBody setReferenceLBCount(Integer referenceLBCount) {
        this.referenceLBCount = referenceLBCount;
        return this;
    }
    public Integer getReferenceLBCount() {
        return this.referenceLBCount;
    }

    public GetOriginPoolResponseBody setReferences(GetOriginPoolResponseBodyReferences references) {
        this.references = references;
        return this;
    }
    public GetOriginPoolResponseBodyReferences getReferences() {
        return this.references;
    }

    public GetOriginPoolResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetOriginPoolResponseBody setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public static class GetOriginPoolResponseBodyOriginsAuthConf extends TeaModel {
        /**
         * <p>The AccessKey required when AuthType is set to private_cross_account or private.</p>
         * 
         * <strong>example:</strong>
         * <p>yourAccessKeyID</p>
         */
        @NameInMap("AccessKey")
        public String accessKey;

        /**
         * <p>The authentication type. Valid values:</p>
         * <ul>
         * <li>public: Public read/write. Used when the origin server is OSS or S3 and has public read/write permissions.</li>
         * <li>private_same_account: Private same-account. Used when the origin server is OSS and the authentication type is same-account private authentication.</li>
         * <li>private_cross_account: Private cross-account. Used when the origin server is OSS and the authentication type is cross-account private authentication.</li>
         * <li>private: Private. Used when the origin server is S3 and the authentication type is private.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>The region of the origin server required when the origin server is AWS S3.</p>
         * 
         * <strong>example:</strong>
         * <p>us-east-1</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The SecretKey required when AuthType is set to private_cross_account or private.</p>
         * 
         * <strong>example:</strong>
         * <p>yourAccessKeySecret</p>
         */
        @NameInMap("SecretKey")
        public String secretKey;

        /**
         * <p>The signature version required when the origin server is AWS S3.</p>
         * 
         * <strong>example:</strong>
         * <p>v4</p>
         */
        @NameInMap("Version")
        public String version;

        public static GetOriginPoolResponseBodyOriginsAuthConf build(java.util.Map<String, ?> map) throws Exception {
            GetOriginPoolResponseBodyOriginsAuthConf self = new GetOriginPoolResponseBodyOriginsAuthConf();
            return TeaModel.build(map, self);
        }

        public GetOriginPoolResponseBodyOriginsAuthConf setAccessKey(String accessKey) {
            this.accessKey = accessKey;
            return this;
        }
        public String getAccessKey() {
            return this.accessKey;
        }

        public GetOriginPoolResponseBodyOriginsAuthConf setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public GetOriginPoolResponseBodyOriginsAuthConf setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public GetOriginPoolResponseBodyOriginsAuthConf setSecretKey(String secretKey) {
            this.secretKey = secretKey;
            return this;
        }
        public String getSecretKey() {
            return this.secretKey;
        }

        public GetOriginPoolResponseBodyOriginsAuthConf setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetOriginPoolResponseBodyOriginsSourceInfo extends TeaModel {
        /**
         * <p>The identifier of the cloud resource of the tunnel route, such as the instance ID, bucket name, IP address, or domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1xxxxxxxx</p>
         */
        @NameInMap("Endpoint")
        public String endpoint;

        /**
         * <p>The region where the cloud resource of the tunnel route is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The ID of the referenced tunnel route.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567891</p>
         */
        @NameInMap("TunnelRouteId")
        public Long tunnelRouteId;

        /**
         * <p>The cloud resource type of the tunnel route, such as ECS or NLB. This is different from the tunnel_route value of the origin server Type.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The list of vSwitch IDs specified for the tunnel route. This parameter is empty if not specified.</p>
         */
        @NameInMap("VSwitchIds")
        public java.util.List<String> vSwitchIds;

        /**
         * <p>The instance ID of the VPC-connected instance specified for the tunnel routing. This parameter is empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1xxxxxxxx</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        /**
         * <p>The ID of the VPC tunnel to which the tunnel route belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        @NameInMap("VpcTunnelId")
        public Long vpcTunnelId;

        public static GetOriginPoolResponseBodyOriginsSourceInfo build(java.util.Map<String, ?> map) throws Exception {
            GetOriginPoolResponseBodyOriginsSourceInfo self = new GetOriginPoolResponseBodyOriginsSourceInfo();
            return TeaModel.build(map, self);
        }

        public GetOriginPoolResponseBodyOriginsSourceInfo setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public GetOriginPoolResponseBodyOriginsSourceInfo setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public GetOriginPoolResponseBodyOriginsSourceInfo setTunnelRouteId(Long tunnelRouteId) {
            this.tunnelRouteId = tunnelRouteId;
            return this;
        }
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        public GetOriginPoolResponseBodyOriginsSourceInfo setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetOriginPoolResponseBodyOriginsSourceInfo setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public GetOriginPoolResponseBodyOriginsSourceInfo setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public GetOriginPoolResponseBodyOriginsSourceInfo setVpcTunnelId(Long vpcTunnelId) {
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

    }

    public static class GetOriginPoolResponseBodyOrigins extends TeaModel {
        /**
         * <p>The addresses of the origin server, such as <a href="http://www.example.com">www.example.com</a>. If Type is set to tunnel_route, this parameter indicates the ID of the referenced tunnel routing.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        @NameInMap("Address")
        public String address;

        /**
         * <p>The authentication information. If the origin server is OSS or S3 and requires authentication, you must pass the authentication configuration information.</p>
         */
        @NameInMap("AuthConf")
        public GetOriginPoolResponseBodyOriginsAuthConf authConf;

        /**
         * <p>Indicates whether the origin server is enabled. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>The request header included in back-to-origin requests. Only Host is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *         &quot;Host&quot;: [
         *           &quot;example.com&quot;
         *         ]
         *       }</p>
         */
        @NameInMap("Header")
        public Object header;

        /**
         * <p>The ID of the origin server.</p>
         * 
         * <strong>example:</strong>
         * <p>99750209487****</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The internal type of the origin server. This parameter is read-only and generated by the server. If Type is set to tunnel_route, tunnel_route is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>tunnel_route</p>
         */
        @NameInMap("InnerType")
        public String innerType;

        /**
         * <p>The IP protocol version used for back-to-origin requests. Valid values:</p>
         * <ul>
         * <li>round_robin: Default policy. Randomly polls IPv4 or IPv6 origin servers.</li>
         * <li>ipv4_first: Prioritizes IPv4 origin servers.</li>
         * <li>ipv6_first: Prioritizes IPv6 origin servers.</li>
         * <li>follow: Prioritizes the IP version used by the client.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>round_robin</p>
         */
        @NameInMap("IpVersionPolicy")
        public String ipVersionPolicy;

        /**
         * <p>The name of the origin server.</p>
         * 
         * <strong>example:</strong>
         * <p>origin1</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The source information of the origin server. This parameter is read-only. If Type is set to tunnel_route, the server queries and populates this parameter based on the tunnel route ID in Address. You do not need to specify this parameter when creating or updating an origin server.</p>
         */
        @NameInMap("SourceInfo")
        public GetOriginPoolResponseBodyOriginsSourceInfo sourceInfo;

        /**
         * <p>The type of the origin server. Valid values:</p>
         * <ul>
         * <li>ip_domain: IP address or domain name origin server.</li>
         * <li>OSS: OSS address origin server.</li>
         * <li>S3: AWS S3 origin server.</li>
         * <li>tunnel_route: Tunnel route origin server. For the actual cloud resource type, see SourceInfo.Type.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ip_domain</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The weight. Valid values: integers from 0 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("Weight")
        public Integer weight;

        public static GetOriginPoolResponseBodyOrigins build(java.util.Map<String, ?> map) throws Exception {
            GetOriginPoolResponseBodyOrigins self = new GetOriginPoolResponseBodyOrigins();
            return TeaModel.build(map, self);
        }

        public GetOriginPoolResponseBodyOrigins setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public GetOriginPoolResponseBodyOrigins setAuthConf(GetOriginPoolResponseBodyOriginsAuthConf authConf) {
            this.authConf = authConf;
            return this;
        }
        public GetOriginPoolResponseBodyOriginsAuthConf getAuthConf() {
            return this.authConf;
        }

        public GetOriginPoolResponseBodyOrigins setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetOriginPoolResponseBodyOrigins setHeader(Object header) {
            this.header = header;
            return this;
        }
        public Object getHeader() {
            return this.header;
        }

        public GetOriginPoolResponseBodyOrigins setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetOriginPoolResponseBodyOrigins setInnerType(String innerType) {
            this.innerType = innerType;
            return this;
        }
        public String getInnerType() {
            return this.innerType;
        }

        public GetOriginPoolResponseBodyOrigins setIpVersionPolicy(String ipVersionPolicy) {
            this.ipVersionPolicy = ipVersionPolicy;
            return this;
        }
        public String getIpVersionPolicy() {
            return this.ipVersionPolicy;
        }

        public GetOriginPoolResponseBodyOrigins setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetOriginPoolResponseBodyOrigins setSourceInfo(GetOriginPoolResponseBodyOriginsSourceInfo sourceInfo) {
            this.sourceInfo = sourceInfo;
            return this;
        }
        public GetOriginPoolResponseBodyOriginsSourceInfo getSourceInfo() {
            return this.sourceInfo;
        }

        public GetOriginPoolResponseBodyOrigins setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetOriginPoolResponseBodyOrigins setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

    public static class GetOriginPoolResponseBodyReferencesDnsRecords extends TeaModel {
        /**
         * <p>The ID of the record.</p>
         * 
         * <strong>example:</strong>
         * <p>104285288635****</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The name of the record.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        @NameInMap("Name")
        public String name;

        public static GetOriginPoolResponseBodyReferencesDnsRecords build(java.util.Map<String, ?> map) throws Exception {
            GetOriginPoolResponseBodyReferencesDnsRecords self = new GetOriginPoolResponseBodyReferencesDnsRecords();
            return TeaModel.build(map, self);
        }

        public GetOriginPoolResponseBodyReferencesDnsRecords setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetOriginPoolResponseBodyReferencesDnsRecords setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetOriginPoolResponseBodyReferencesIPARecords extends TeaModel {
        /**
         * <p>The ID of the record.</p>
         * 
         * <strong>example:</strong>
         * <p>104285288635****</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The name of the record.</p>
         * 
         * <strong>example:</strong>
         * <p>ipa.example.com</p>
         */
        @NameInMap("Name")
        public String name;

        public static GetOriginPoolResponseBodyReferencesIPARecords build(java.util.Map<String, ?> map) throws Exception {
            GetOriginPoolResponseBodyReferencesIPARecords self = new GetOriginPoolResponseBodyReferencesIPARecords();
            return TeaModel.build(map, self);
        }

        public GetOriginPoolResponseBodyReferencesIPARecords setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetOriginPoolResponseBodyReferencesIPARecords setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetOriginPoolResponseBodyReferencesLoadBalancers extends TeaModel {
        /**
         * <p>The load balancing ID.</p>
         * 
         * <strong>example:</strong>
         * <p>99874066052****</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The load balancing name.</p>
         * 
         * <strong>example:</strong>
         * <p>lb1.example.com</p>
         */
        @NameInMap("Name")
        public String name;

        public static GetOriginPoolResponseBodyReferencesLoadBalancers build(java.util.Map<String, ?> map) throws Exception {
            GetOriginPoolResponseBodyReferencesLoadBalancers self = new GetOriginPoolResponseBodyReferencesLoadBalancers();
            return TeaModel.build(map, self);
        }

        public GetOriginPoolResponseBodyReferencesLoadBalancers setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetOriginPoolResponseBodyReferencesLoadBalancers setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetOriginPoolResponseBodyReferences extends TeaModel {
        /**
         * <p>The list of Layer 7 records that use this origin address pool as the origin server.</p>
         */
        @NameInMap("DnsRecords")
        public java.util.List<GetOriginPoolResponseBodyReferencesDnsRecords> dnsRecords;

        /**
         * <p>The list of Layer 4 records that use this origin address pool as the origin server.</p>
         */
        @NameInMap("IPARecords")
        public java.util.List<GetOriginPoolResponseBodyReferencesIPARecords> IPARecords;

        /**
         * <p>The list of load balancing that use this origin IPAM pool.</p>
         */
        @NameInMap("LoadBalancers")
        public java.util.List<GetOriginPoolResponseBodyReferencesLoadBalancers> loadBalancers;

        public static GetOriginPoolResponseBodyReferences build(java.util.Map<String, ?> map) throws Exception {
            GetOriginPoolResponseBodyReferences self = new GetOriginPoolResponseBodyReferences();
            return TeaModel.build(map, self);
        }

        public GetOriginPoolResponseBodyReferences setDnsRecords(java.util.List<GetOriginPoolResponseBodyReferencesDnsRecords> dnsRecords) {
            this.dnsRecords = dnsRecords;
            return this;
        }
        public java.util.List<GetOriginPoolResponseBodyReferencesDnsRecords> getDnsRecords() {
            return this.dnsRecords;
        }

        public GetOriginPoolResponseBodyReferences setIPARecords(java.util.List<GetOriginPoolResponseBodyReferencesIPARecords> IPARecords) {
            this.IPARecords = IPARecords;
            return this;
        }
        public java.util.List<GetOriginPoolResponseBodyReferencesIPARecords> getIPARecords() {
            return this.IPARecords;
        }

        public GetOriginPoolResponseBodyReferences setLoadBalancers(java.util.List<GetOriginPoolResponseBodyReferencesLoadBalancers> loadBalancers) {
            this.loadBalancers = loadBalancers;
            return this;
        }
        public java.util.List<GetOriginPoolResponseBodyReferencesLoadBalancers> getLoadBalancers() {
            return this.loadBalancers;
        }

    }

}
