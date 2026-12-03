// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetTunnelRouteResponseBody extends TeaModel {
    /**
     * <p>The creation time in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-01-01T00:00:00Z</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>Production cluster</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The cloud resource identity. For ECS, ALB, NLB, CLB, and ENI, the value is the instance ID. For OSS, the value is the bucket name. For IpTarget, the value is the destination IP address in the VPC. For VpcDomain, the value is the domain name to parse in the VPC. For RDS, the value is the internal network connection domain name of the ApsaraDB RDS instance.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1xxxxxxxx</p>
     */
    @NameInMap("Endpoint")
    public String endpoint;

    /**
     * <p>The resources that reference the tunnel route, grouped by site. If no resources reference the route, an empty array is returned.</p>
     */
    @NameInMap("References")
    public java.util.List<GetTunnelRouteResponseBodyReferences> references;

    /**
     * <p>The region where the cloud resource is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-1234-5678-9012-E1F2G3H4I5J6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the tunnel route.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The tunnel route ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567891</p>
     */
    @NameInMap("TunnelRouteId")
    public Long tunnelRouteId;

    /**
     * <p>The type of the cloud resource.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The update time in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-01-01T00:00:00Z</p>
     */
    @NameInMap("UpdateTime")
    public String updateTime;

    /**
     * <p>The list of vSwitch IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;vsw-bp1xxxxxxxx&quot;]</p>
     */
    @NameInMap("VSwitchIds")
    public java.util.List<String> vSwitchIds;

    /**
     * <p>The instance ID of the VPC-connected instance where the cloud resource is located. This parameter is empty if not specified.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1xxxxxxxx</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    /**
     * <p>The parent VPC tunnel ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("VpcTunnelId")
    public Long vpcTunnelId;

    public static GetTunnelRouteResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTunnelRouteResponseBody self = new GetTunnelRouteResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTunnelRouteResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetTunnelRouteResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetTunnelRouteResponseBody setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
    public String getEndpoint() {
        return this.endpoint;
    }

    public GetTunnelRouteResponseBody setReferences(java.util.List<GetTunnelRouteResponseBodyReferences> references) {
        this.references = references;
        return this;
    }
    public java.util.List<GetTunnelRouteResponseBodyReferences> getReferences() {
        return this.references;
    }

    public GetTunnelRouteResponseBody setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetTunnelRouteResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetTunnelRouteResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetTunnelRouteResponseBody setTunnelRouteId(Long tunnelRouteId) {
        this.tunnelRouteId = tunnelRouteId;
        return this;
    }
    public Long getTunnelRouteId() {
        return this.tunnelRouteId;
    }

    public GetTunnelRouteResponseBody setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public GetTunnelRouteResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public GetTunnelRouteResponseBody setVSwitchIds(java.util.List<String> vSwitchIds) {
        this.vSwitchIds = vSwitchIds;
        return this;
    }
    public java.util.List<String> getVSwitchIds() {
        return this.vSwitchIds;
    }

    public GetTunnelRouteResponseBody setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public GetTunnelRouteResponseBody setVpcTunnelId(Long vpcTunnelId) {
        this.vpcTunnelId = vpcTunnelId;
        return this;
    }
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

    public static class GetTunnelRouteResponseBodyReferencesOriginPools extends TeaModel {
        /**
         * <p>The origin pool ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567893</p>
         */
        @NameInMap("OriginPoolId")
        public Long originPoolId;

        /**
         * <p>The origin pool name.</p>
         * 
         * <strong>example:</strong>
         * <p>pool-1</p>
         */
        @NameInMap("OriginPoolName")
        public String originPoolName;

        public static GetTunnelRouteResponseBodyReferencesOriginPools build(java.util.Map<String, ?> map) throws Exception {
            GetTunnelRouteResponseBodyReferencesOriginPools self = new GetTunnelRouteResponseBodyReferencesOriginPools();
            return TeaModel.build(map, self);
        }

        public GetTunnelRouteResponseBodyReferencesOriginPools setOriginPoolId(Long originPoolId) {
            this.originPoolId = originPoolId;
            return this;
        }
        public Long getOriginPoolId() {
            return this.originPoolId;
        }

        public GetTunnelRouteResponseBodyReferencesOriginPools setOriginPoolName(String originPoolName) {
            this.originPoolName = originPoolName;
            return this;
        }
        public String getOriginPoolName() {
            return this.originPoolName;
        }

    }

    public static class GetTunnelRouteResponseBodyReferencesRecords extends TeaModel {
        /**
         * <p>The record ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567892</p>
         */
        @NameInMap("RecordId")
        public Long recordId;

        /**
         * <p>The record name.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        @NameInMap("RecordName")
        public String recordName;

        public static GetTunnelRouteResponseBodyReferencesRecords build(java.util.Map<String, ?> map) throws Exception {
            GetTunnelRouteResponseBodyReferencesRecords self = new GetTunnelRouteResponseBodyReferencesRecords();
            return TeaModel.build(map, self);
        }

        public GetTunnelRouteResponseBodyReferencesRecords setRecordId(Long recordId) {
            this.recordId = recordId;
            return this;
        }
        public Long getRecordId() {
            return this.recordId;
        }

        public GetTunnelRouteResponseBodyReferencesRecords setRecordName(String recordName) {
            this.recordName = recordName;
            return this;
        }
        public String getRecordName() {
            return this.recordName;
        }

    }

    public static class GetTunnelRouteResponseBodyReferences extends TeaModel {
        /**
         * <p>The list of origin pools that reference the tunnel route.</p>
         */
        @NameInMap("OriginPools")
        public java.util.List<GetTunnelRouteResponseBodyReferencesOriginPools> originPools;

        /**
         * <p>The list of DNS records that reference the tunnel route.</p>
         */
        @NameInMap("Records")
        public java.util.List<GetTunnelRouteResponseBodyReferencesRecords> records;

        /**
         * <p>The site ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567894</p>
         */
        @NameInMap("SiteId")
        public Long siteId;

        /**
         * <p>The site name.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        @NameInMap("SiteName")
        public String siteName;

        public static GetTunnelRouteResponseBodyReferences build(java.util.Map<String, ?> map) throws Exception {
            GetTunnelRouteResponseBodyReferences self = new GetTunnelRouteResponseBodyReferences();
            return TeaModel.build(map, self);
        }

        public GetTunnelRouteResponseBodyReferences setOriginPools(java.util.List<GetTunnelRouteResponseBodyReferencesOriginPools> originPools) {
            this.originPools = originPools;
            return this;
        }
        public java.util.List<GetTunnelRouteResponseBodyReferencesOriginPools> getOriginPools() {
            return this.originPools;
        }

        public GetTunnelRouteResponseBodyReferences setRecords(java.util.List<GetTunnelRouteResponseBodyReferencesRecords> records) {
            this.records = records;
            return this;
        }
        public java.util.List<GetTunnelRouteResponseBodyReferencesRecords> getRecords() {
            return this.records;
        }

        public GetTunnelRouteResponseBodyReferences setSiteId(Long siteId) {
            this.siteId = siteId;
            return this;
        }
        public Long getSiteId() {
            return this.siteId;
        }

        public GetTunnelRouteResponseBodyReferences setSiteName(String siteName) {
            this.siteName = siteName;
            return this;
        }
        public String getSiteName() {
            return this.siteName;
        }

    }

}
