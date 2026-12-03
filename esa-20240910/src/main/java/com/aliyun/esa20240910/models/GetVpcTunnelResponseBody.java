// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetVpcTunnelResponseBody extends TeaModel {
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
     * <p>Office VPC back-to-origin tunnel</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The VPC tunnel name.</p>
     * 
     * <strong>example:</strong>
     * <p>my-vpc-tunnel</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-1234-5678-9012-E1F2G3H4I5J6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of tunnel routes, including the referenced resources for each route.</p>
     */
    @NameInMap("Routes")
    public java.util.List<GetVpcTunnelResponseBodyRoutes> routes;

    /**
     * <p>The VPC tunnel status.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The update time in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-01-01T00:00:00Z</p>
     */
    @NameInMap("UpdateTime")
    public String updateTime;

    /**
     * <p>The VPC tunnel ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("VpcTunnelId")
    public Long vpcTunnelId;

    public static GetVpcTunnelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetVpcTunnelResponseBody self = new GetVpcTunnelResponseBody();
        return TeaModel.build(map, self);
    }

    public GetVpcTunnelResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetVpcTunnelResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetVpcTunnelResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetVpcTunnelResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetVpcTunnelResponseBody setRoutes(java.util.List<GetVpcTunnelResponseBodyRoutes> routes) {
        this.routes = routes;
        return this;
    }
    public java.util.List<GetVpcTunnelResponseBodyRoutes> getRoutes() {
        return this.routes;
    }

    public GetVpcTunnelResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetVpcTunnelResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public GetVpcTunnelResponseBody setVpcTunnelId(Long vpcTunnelId) {
        this.vpcTunnelId = vpcTunnelId;
        return this;
    }
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

    public static class GetVpcTunnelResponseBodyRoutesReferencesOriginPools extends TeaModel {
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

        public static GetVpcTunnelResponseBodyRoutesReferencesOriginPools build(java.util.Map<String, ?> map) throws Exception {
            GetVpcTunnelResponseBodyRoutesReferencesOriginPools self = new GetVpcTunnelResponseBodyRoutesReferencesOriginPools();
            return TeaModel.build(map, self);
        }

        public GetVpcTunnelResponseBodyRoutesReferencesOriginPools setOriginPoolId(Long originPoolId) {
            this.originPoolId = originPoolId;
            return this;
        }
        public Long getOriginPoolId() {
            return this.originPoolId;
        }

        public GetVpcTunnelResponseBodyRoutesReferencesOriginPools setOriginPoolName(String originPoolName) {
            this.originPoolName = originPoolName;
            return this;
        }
        public String getOriginPoolName() {
            return this.originPoolName;
        }

    }

    public static class GetVpcTunnelResponseBodyRoutesReferencesRecords extends TeaModel {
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

        public static GetVpcTunnelResponseBodyRoutesReferencesRecords build(java.util.Map<String, ?> map) throws Exception {
            GetVpcTunnelResponseBodyRoutesReferencesRecords self = new GetVpcTunnelResponseBodyRoutesReferencesRecords();
            return TeaModel.build(map, self);
        }

        public GetVpcTunnelResponseBodyRoutesReferencesRecords setRecordId(Long recordId) {
            this.recordId = recordId;
            return this;
        }
        public Long getRecordId() {
            return this.recordId;
        }

        public GetVpcTunnelResponseBodyRoutesReferencesRecords setRecordName(String recordName) {
            this.recordName = recordName;
            return this;
        }
        public String getRecordName() {
            return this.recordName;
        }

    }

    public static class GetVpcTunnelResponseBodyRoutesReferences extends TeaModel {
        /**
         * <p>The list of origin pools that reference the tunnel route.</p>
         */
        @NameInMap("OriginPools")
        public java.util.List<GetVpcTunnelResponseBodyRoutesReferencesOriginPools> originPools;

        /**
         * <p>The list of DNS records that reference the tunnel route.</p>
         */
        @NameInMap("Records")
        public java.util.List<GetVpcTunnelResponseBodyRoutesReferencesRecords> records;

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

        public static GetVpcTunnelResponseBodyRoutesReferences build(java.util.Map<String, ?> map) throws Exception {
            GetVpcTunnelResponseBodyRoutesReferences self = new GetVpcTunnelResponseBodyRoutesReferences();
            return TeaModel.build(map, self);
        }

        public GetVpcTunnelResponseBodyRoutesReferences setOriginPools(java.util.List<GetVpcTunnelResponseBodyRoutesReferencesOriginPools> originPools) {
            this.originPools = originPools;
            return this;
        }
        public java.util.List<GetVpcTunnelResponseBodyRoutesReferencesOriginPools> getOriginPools() {
            return this.originPools;
        }

        public GetVpcTunnelResponseBodyRoutesReferences setRecords(java.util.List<GetVpcTunnelResponseBodyRoutesReferencesRecords> records) {
            this.records = records;
            return this;
        }
        public java.util.List<GetVpcTunnelResponseBodyRoutesReferencesRecords> getRecords() {
            return this.records;
        }

        public GetVpcTunnelResponseBodyRoutesReferences setSiteId(Long siteId) {
            this.siteId = siteId;
            return this;
        }
        public Long getSiteId() {
            return this.siteId;
        }

        public GetVpcTunnelResponseBodyRoutesReferences setSiteName(String siteName) {
            this.siteName = siteName;
            return this;
        }
        public String getSiteName() {
            return this.siteName;
        }

    }

    public static class GetVpcTunnelResponseBodyRoutes extends TeaModel {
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
         * <p>The cloud resource identity. For ECS, ALB, NLB, CLB, and ENI, it is the instance ID. For OSS, it is the bucket name. For IpTarget, it is the destination IP address in the VPC. For VpcDomain, it is the domain name that can be parsed in the VPC. For RDS, it is the RDS internal network connection domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1xxxxxxxx</p>
         */
        @NameInMap("Endpoint")
        public String endpoint;

        /**
         * <p>The resources that reference the tunnel route, grouped by site. An empty array is returned if no resources reference the route.</p>
         */
        @NameInMap("References")
        public java.util.List<GetVpcTunnelResponseBodyRoutesReferences> references;

        /**
         * <p>The region where the cloud resource is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The tunnel route status.</p>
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
         * <p>The cloud resource type.</p>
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
         * <p>The instance ID of the VPC-connected instance where the cloud resource resides. This field is empty if not specified.</p>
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

        public static GetVpcTunnelResponseBodyRoutes build(java.util.Map<String, ?> map) throws Exception {
            GetVpcTunnelResponseBodyRoutes self = new GetVpcTunnelResponseBodyRoutes();
            return TeaModel.build(map, self);
        }

        public GetVpcTunnelResponseBodyRoutes setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetVpcTunnelResponseBodyRoutes setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetVpcTunnelResponseBodyRoutes setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public GetVpcTunnelResponseBodyRoutes setReferences(java.util.List<GetVpcTunnelResponseBodyRoutesReferences> references) {
            this.references = references;
            return this;
        }
        public java.util.List<GetVpcTunnelResponseBodyRoutesReferences> getReferences() {
            return this.references;
        }

        public GetVpcTunnelResponseBodyRoutes setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public GetVpcTunnelResponseBodyRoutes setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetVpcTunnelResponseBodyRoutes setTunnelRouteId(Long tunnelRouteId) {
            this.tunnelRouteId = tunnelRouteId;
            return this;
        }
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        public GetVpcTunnelResponseBodyRoutes setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetVpcTunnelResponseBodyRoutes setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public GetVpcTunnelResponseBodyRoutes setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public GetVpcTunnelResponseBodyRoutes setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public GetVpcTunnelResponseBodyRoutes setVpcTunnelId(Long vpcTunnelId) {
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

    }

}
