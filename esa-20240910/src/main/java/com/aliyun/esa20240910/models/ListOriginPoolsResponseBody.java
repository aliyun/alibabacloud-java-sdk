// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListOriginPoolsResponseBody extends TeaModel {
    /**
     * <p>The list of origin address pools.</p>
     */
    @NameInMap("OriginPools")
    public java.util.List<ListOriginPoolsResponseBodyOriginPools> originPools;

    /**
     * <p>The current page number.</p>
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
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>15C66C7B-671A-4297-9187-2C4477247A74</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>16</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    /**
     * <p>The total number of pages.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TotalPage")
    public Integer totalPage;

    public static ListOriginPoolsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListOriginPoolsResponseBody self = new ListOriginPoolsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListOriginPoolsResponseBody setOriginPools(java.util.List<ListOriginPoolsResponseBodyOriginPools> originPools) {
        this.originPools = originPools;
        return this;
    }
    public java.util.List<ListOriginPoolsResponseBodyOriginPools> getOriginPools() {
        return this.originPools;
    }

    public ListOriginPoolsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListOriginPoolsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListOriginPoolsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListOriginPoolsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public ListOriginPoolsResponseBody setTotalPage(Integer totalPage) {
        this.totalPage = totalPage;
        return this;
    }
    public Integer getTotalPage() {
        return this.totalPage;
    }

    public static class ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf extends TeaModel {
        /**
         * <p>The AccessKey required for private authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>yourAccessKeyID</p>
         */
        @NameInMap("AccessKey")
        public String accessKey;

        /**
         * <p>The authentication type. Valid values:</p>
         * <ul>
         * <li>public: Public read/write. Used when the origin is an OSS or S3 origin with public read/write permissions.</li>
         * <li>private_same_account: Private same-account. Used when the origin is an OSS origin and the authentication type is same-account private authentication.</li>
         * <li>private_cross_account: Private cross-account. Used when the origin is an OSS origin and the authentication type is cross-account private authentication.</li>
         * <li>private: Private. Used when the origin is an S3 origin and the authentication type is private.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>The region of the origin required when the origin is an AWS S3 origin.</p>
         * 
         * <strong>example:</strong>
         * <p>us-east-1</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The SecretKey required for private authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>yourAccessKeySecret</p>
         */
        @NameInMap("SecretKey")
        public String secretKey;

        /**
         * <p>The signature version required when the origin is an AWS S3 origin.</p>
         * 
         * <strong>example:</strong>
         * <p>v2</p>
         */
        @NameInMap("Version")
        public String version;

        public static ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf build(java.util.Map<String, ?> map) throws Exception {
            ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf self = new ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf();
            return TeaModel.build(map, self);
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf setAccessKey(String accessKey) {
            this.accessKey = accessKey;
            return this;
        }
        public String getAccessKey() {
            return this.accessKey;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf setSecretKey(String secretKey) {
            this.secretKey = secretKey;
            return this;
        }
        public String getSecretKey() {
            return this.secretKey;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo extends TeaModel {
        /**
         * <p>The identifier of the cloud resource for the tunnel route, such as the instance ID, bucket name, IP address, or domain name.</p>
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
         * <p>The cloud resource type of the tunnel route, such as ECS or NLB. This value is different from the tunnel_route value of the origin Type.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The list of vSwitch IDs specified for the tunnel route. This field is empty if no vSwitch is specified.</p>
         */
        @NameInMap("VSwitchIds")
        public java.util.List<String> vSwitchIds;

        /**
         * <p>The ID of the VPC instance specified for the tunnel route. This parameter is empty if no VPC instance is specified.</p>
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

        public static ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo build(java.util.Map<String, ?> map) throws Exception {
            ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo self = new ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo();
            return TeaModel.build(map, self);
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo setTunnelRouteId(Long tunnelRouteId) {
            this.tunnelRouteId = tunnelRouteId;
            return this;
        }
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo setVpcTunnelId(Long vpcTunnelId) {
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

    }

    public static class ListOriginPoolsResponseBodyOriginPoolsOrigins extends TeaModel {
        /**
         * <p>The address of the origin server, such as <a href="http://www.example.com">www.example.com</a>. If Type is set to tunnel_route, this parameter indicates the ID of the referenced tunnel route.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        @NameInMap("Address")
        public String address;

        /**
         * <p>The authentication information. If the origin is an OSS or S3 origin that requires authentication, you must provide the authentication configuration.</p>
         */
        @NameInMap("AuthConf")
        public ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf authConf;

        /**
         * <p>Indicates whether the origin is enabled. Valid values:</p>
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
         * <p>The request header included in back-to-origin requests. Only the Host header is supported.</p>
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
         * <p>The ID of the origin.</p>
         * 
         * <strong>example:</strong>
         * <p>997502094872132</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The internal type of the origin. This field is read-only and generated by the server. If Type is set to tunnel_route, tunnel_route is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>tunnel_route</p>
         */
        @NameInMap("InnerType")
        public String innerType;

        /**
         * <p>The IP protocol version used for back-to-origin requests. Valid values:</p>
         * <ul>
         * <li>round_robin: The default policy. Randomly polls IPv4 or IPv6 origins.</li>
         * <li>ipv4_first: Prioritizes IPv4 origins.</li>
         * <li>ipv6_first: Prioritizes IPv6 origins.</li>
         * <li>follow: Prioritizes the IP version used by the client.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>round_robin</p>
         */
        @NameInMap("IpVersionPolicy")
        public String ipVersionPolicy;

        /**
         * <p>The name of the origin.</p>
         * 
         * <strong>example:</strong>
         * <p>origin1</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The source information of the origin. This field is read-only. If Type is set to tunnel_route, the server queries and populates this field based on the tunnel route ID in Address. You do not need to specify this field when creating or updating an origin.</p>
         */
        @NameInMap("SourceInfo")
        public ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo sourceInfo;

        /**
         * <p>The type of the origin. Valid values:</p>
         * <ul>
         * <li>ip_domain: An origin that uses an IP address or a domain name.</li>
         * <li>OSS: An OSS origin.</li>
         * <li>S3: An AWS S3 origin.</li>
         * <li>tunnel_route: A tunnel route origin. For the actual cloud resource type, see SourceInfo.Type.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>S3</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The weight. The value must be an integer from 0 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("Weight")
        public Integer weight;

        public static ListOriginPoolsResponseBodyOriginPoolsOrigins build(java.util.Map<String, ?> map) throws Exception {
            ListOriginPoolsResponseBodyOriginPoolsOrigins self = new ListOriginPoolsResponseBodyOriginPoolsOrigins();
            return TeaModel.build(map, self);
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setAuthConf(ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf authConf) {
            this.authConf = authConf;
            return this;
        }
        public ListOriginPoolsResponseBodyOriginPoolsOriginsAuthConf getAuthConf() {
            return this.authConf;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setHeader(Object header) {
            this.header = header;
            return this;
        }
        public Object getHeader() {
            return this.header;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setInnerType(String innerType) {
            this.innerType = innerType;
            return this;
        }
        public String getInnerType() {
            return this.innerType;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setIpVersionPolicy(String ipVersionPolicy) {
            this.ipVersionPolicy = ipVersionPolicy;
            return this;
        }
        public String getIpVersionPolicy() {
            return this.ipVersionPolicy;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setSourceInfo(ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo sourceInfo) {
            this.sourceInfo = sourceInfo;
            return this;
        }
        public ListOriginPoolsResponseBodyOriginPoolsOriginsSourceInfo getSourceInfo() {
            return this.sourceInfo;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListOriginPoolsResponseBodyOriginPoolsOrigins setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

    public static class ListOriginPoolsResponseBodyOriginPoolsReferencesDnsRecords extends TeaModel {
        /**
         * <p>The ID of the record.</p>
         * 
         * <strong>example:</strong>
         * <p>1042852886352704</p>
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

        public static ListOriginPoolsResponseBodyOriginPoolsReferencesDnsRecords build(java.util.Map<String, ?> map) throws Exception {
            ListOriginPoolsResponseBodyOriginPoolsReferencesDnsRecords self = new ListOriginPoolsResponseBodyOriginPoolsReferencesDnsRecords();
            return TeaModel.build(map, self);
        }

        public ListOriginPoolsResponseBodyOriginPoolsReferencesDnsRecords setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListOriginPoolsResponseBodyOriginPoolsReferencesDnsRecords setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListOriginPoolsResponseBodyOriginPoolsReferencesIPARecords extends TeaModel {
        /**
         * <p>The ID of the record.</p>
         * 
         * <strong>example:</strong>
         * <p>1042852886352704</p>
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

        public static ListOriginPoolsResponseBodyOriginPoolsReferencesIPARecords build(java.util.Map<String, ?> map) throws Exception {
            ListOriginPoolsResponseBodyOriginPoolsReferencesIPARecords self = new ListOriginPoolsResponseBodyOriginPoolsReferencesIPARecords();
            return TeaModel.build(map, self);
        }

        public ListOriginPoolsResponseBodyOriginPoolsReferencesIPARecords setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListOriginPoolsResponseBodyOriginPoolsReferencesIPARecords setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListOriginPoolsResponseBodyOriginPoolsReferencesLoadBalancers extends TeaModel {
        /**
         * <p>The ID of the load balancer.</p>
         * 
         * <strong>example:</strong>
         * <p>998740660522624</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The name of the load balancer.</p>
         * 
         * <strong>example:</strong>
         * <p>lb1.example.com</p>
         */
        @NameInMap("Name")
        public String name;

        public static ListOriginPoolsResponseBodyOriginPoolsReferencesLoadBalancers build(java.util.Map<String, ?> map) throws Exception {
            ListOriginPoolsResponseBodyOriginPoolsReferencesLoadBalancers self = new ListOriginPoolsResponseBodyOriginPoolsReferencesLoadBalancers();
            return TeaModel.build(map, self);
        }

        public ListOriginPoolsResponseBodyOriginPoolsReferencesLoadBalancers setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListOriginPoolsResponseBodyOriginPoolsReferencesLoadBalancers setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListOriginPoolsResponseBodyOriginPoolsReferences extends TeaModel {
        /**
         * <p>The list of Layer 7 records that use this origin address pool as the origin.</p>
         */
        @NameInMap("DnsRecords")
        public java.util.List<ListOriginPoolsResponseBodyOriginPoolsReferencesDnsRecords> dnsRecords;

        /**
         * <p>The list of Layer 4 records that use this origin address pool as the origin.</p>
         */
        @NameInMap("IPARecords")
        public java.util.List<ListOriginPoolsResponseBodyOriginPoolsReferencesIPARecords> IPARecords;

        /**
         * <p>The list of load balancers that use this origin address pool.</p>
         */
        @NameInMap("LoadBalancers")
        public java.util.List<ListOriginPoolsResponseBodyOriginPoolsReferencesLoadBalancers> loadBalancers;

        public static ListOriginPoolsResponseBodyOriginPoolsReferences build(java.util.Map<String, ?> map) throws Exception {
            ListOriginPoolsResponseBodyOriginPoolsReferences self = new ListOriginPoolsResponseBodyOriginPoolsReferences();
            return TeaModel.build(map, self);
        }

        public ListOriginPoolsResponseBodyOriginPoolsReferences setDnsRecords(java.util.List<ListOriginPoolsResponseBodyOriginPoolsReferencesDnsRecords> dnsRecords) {
            this.dnsRecords = dnsRecords;
            return this;
        }
        public java.util.List<ListOriginPoolsResponseBodyOriginPoolsReferencesDnsRecords> getDnsRecords() {
            return this.dnsRecords;
        }

        public ListOriginPoolsResponseBodyOriginPoolsReferences setIPARecords(java.util.List<ListOriginPoolsResponseBodyOriginPoolsReferencesIPARecords> IPARecords) {
            this.IPARecords = IPARecords;
            return this;
        }
        public java.util.List<ListOriginPoolsResponseBodyOriginPoolsReferencesIPARecords> getIPARecords() {
            return this.IPARecords;
        }

        public ListOriginPoolsResponseBodyOriginPoolsReferences setLoadBalancers(java.util.List<ListOriginPoolsResponseBodyOriginPoolsReferencesLoadBalancers> loadBalancers) {
            this.loadBalancers = loadBalancers;
            return this;
        }
        public java.util.List<ListOriginPoolsResponseBodyOriginPoolsReferencesLoadBalancers> getLoadBalancers() {
            return this.loadBalancers;
        }

    }

    public static class ListOriginPoolsResponseBodyOriginPools extends TeaModel {
        /**
         * <p>Indicates whether the origin address pool is enabled. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>The ID of the origin address pool.</p>
         * 
         * <strong>example:</strong>
         * <p>1038520525196928</p>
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
         * <p>The information about the origins added to the origin address pool.</p>
         */
        @NameInMap("Origins")
        public java.util.List<ListOriginPoolsResponseBodyOriginPoolsOrigins> origins;

        /**
         * <p>The domain name allocated to the origin address pool. This domain name can be used as the origin address for records under the site.</p>
         * 
         * <strong>example:</strong>
         * <p>pool1.example.com</p>
         */
        @NameInMap("RecordName")
        public String recordName;

        /**
         * <p>The number of load balancers that reference the origin address pool.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("ReferenceLBCount")
        public Integer referenceLBCount;

        /**
         * <p>The reference information of the origin address pool. An origin address pool is considered referenced when it is configured in a load balancer or configured as an origin for a record.</p>
         */
        @NameInMap("References")
        public ListOriginPoolsResponseBodyOriginPoolsReferences references;

        /**
         * <p>The ID of the site to which the origin address pool belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>216558609793952</p>
         */
        @NameInMap("SiteId")
        public Long siteId;

        public static ListOriginPoolsResponseBodyOriginPools build(java.util.Map<String, ?> map) throws Exception {
            ListOriginPoolsResponseBodyOriginPools self = new ListOriginPoolsResponseBodyOriginPools();
            return TeaModel.build(map, self);
        }

        public ListOriginPoolsResponseBodyOriginPools setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListOriginPoolsResponseBodyOriginPools setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListOriginPoolsResponseBodyOriginPools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListOriginPoolsResponseBodyOriginPools setOrigins(java.util.List<ListOriginPoolsResponseBodyOriginPoolsOrigins> origins) {
            this.origins = origins;
            return this;
        }
        public java.util.List<ListOriginPoolsResponseBodyOriginPoolsOrigins> getOrigins() {
            return this.origins;
        }

        public ListOriginPoolsResponseBodyOriginPools setRecordName(String recordName) {
            this.recordName = recordName;
            return this;
        }
        public String getRecordName() {
            return this.recordName;
        }

        public ListOriginPoolsResponseBodyOriginPools setReferenceLBCount(Integer referenceLBCount) {
            this.referenceLBCount = referenceLBCount;
            return this;
        }
        public Integer getReferenceLBCount() {
            return this.referenceLBCount;
        }

        public ListOriginPoolsResponseBodyOriginPools setReferences(ListOriginPoolsResponseBodyOriginPoolsReferences references) {
            this.references = references;
            return this;
        }
        public ListOriginPoolsResponseBodyOriginPoolsReferences getReferences() {
            return this.references;
        }

        public ListOriginPoolsResponseBodyOriginPools setSiteId(Long siteId) {
            this.siteId = siteId;
            return this;
        }
        public Long getSiteId() {
            return this.siteId;
        }

    }

}
