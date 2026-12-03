// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListVpcTunnelsResponseBody extends TeaModel {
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
     * <p>100</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-1234-5678-9012-E1F2G3H4I5J6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    /**
     * <p>The total number of pages.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalPage")
    public Integer totalPage;

    /**
     * <p>The VPC tunnel list.</p>
     */
    @NameInMap("VpcTunnels")
    public java.util.List<ListVpcTunnelsResponseBodyVpcTunnels> vpcTunnels;

    public static ListVpcTunnelsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListVpcTunnelsResponseBody self = new ListVpcTunnelsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListVpcTunnelsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListVpcTunnelsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListVpcTunnelsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListVpcTunnelsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public ListVpcTunnelsResponseBody setTotalPage(Integer totalPage) {
        this.totalPage = totalPage;
        return this;
    }
    public Integer getTotalPage() {
        return this.totalPage;
    }

    public ListVpcTunnelsResponseBody setVpcTunnels(java.util.List<ListVpcTunnelsResponseBodyVpcTunnels> vpcTunnels) {
        this.vpcTunnels = vpcTunnels;
        return this;
    }
    public java.util.List<ListVpcTunnelsResponseBodyVpcTunnels> getVpcTunnels() {
        return this.vpcTunnels;
    }

    public static class ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesOriginPools extends TeaModel {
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

        public static ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesOriginPools build(java.util.Map<String, ?> map) throws Exception {
            ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesOriginPools self = new ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesOriginPools();
            return TeaModel.build(map, self);
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesOriginPools setOriginPoolId(Long originPoolId) {
            this.originPoolId = originPoolId;
            return this;
        }
        public Long getOriginPoolId() {
            return this.originPoolId;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesOriginPools setOriginPoolName(String originPoolName) {
            this.originPoolName = originPoolName;
            return this;
        }
        public String getOriginPoolName() {
            return this.originPoolName;
        }

    }

    public static class ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesRecords extends TeaModel {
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

        public static ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesRecords build(java.util.Map<String, ?> map) throws Exception {
            ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesRecords self = new ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesRecords();
            return TeaModel.build(map, self);
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesRecords setRecordId(Long recordId) {
            this.recordId = recordId;
            return this;
        }
        public Long getRecordId() {
            return this.recordId;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesRecords setRecordName(String recordName) {
            this.recordName = recordName;
            return this;
        }
        public String getRecordName() {
            return this.recordName;
        }

    }

    public static class ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences extends TeaModel {
        /**
         * <p>The list of origin pools that reference the tunnel route.</p>
         */
        @NameInMap("OriginPools")
        public java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesOriginPools> originPools;

        /**
         * <p>The list of DNS records that reference the tunnel route.</p>
         */
        @NameInMap("Records")
        public java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesRecords> records;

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

        public static ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences build(java.util.Map<String, ?> map) throws Exception {
            ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences self = new ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences();
            return TeaModel.build(map, self);
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences setOriginPools(java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesOriginPools> originPools) {
            this.originPools = originPools;
            return this;
        }
        public java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesOriginPools> getOriginPools() {
            return this.originPools;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences setRecords(java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesRecords> records) {
            this.records = records;
            return this;
        }
        public java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferencesRecords> getRecords() {
            return this.records;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences setSiteId(Long siteId) {
            this.siteId = siteId;
            return this;
        }
        public Long getSiteId() {
            return this.siteId;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences setSiteName(String siteName) {
            this.siteName = siteName;
            return this;
        }
        public String getSiteName() {
            return this.siteName;
        }

    }

    public static class ListVpcTunnelsResponseBodyVpcTunnelsRoutes extends TeaModel {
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
         * <p>The cloud resource identity. For ECS, ALB, NLB, CLB, and ENI, the value is the instance ID. For OSS, the value is the bucket name. For IpTarget, the value is the destination IP address in the VPC. For VpcDomain, the value is the domain name that can be parsed in the VPC. For RDS, the value is the internal network connection domain name of the RDS instance.</p>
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
        public java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences> references;

        /**
         * <p>The region where the cloud resource is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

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
         * <p>The instance ID of the VPC where the cloud resource is located. This parameter is empty if not specified.</p>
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

        public static ListVpcTunnelsResponseBodyVpcTunnelsRoutes build(java.util.Map<String, ?> map) throws Exception {
            ListVpcTunnelsResponseBodyVpcTunnelsRoutes self = new ListVpcTunnelsResponseBodyVpcTunnelsRoutes();
            return TeaModel.build(map, self);
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setReferences(java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences> references) {
            this.references = references;
            return this;
        }
        public java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutesReferences> getReferences() {
            return this.references;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setTunnelRouteId(Long tunnelRouteId) {
            this.tunnelRouteId = tunnelRouteId;
            return this;
        }
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public ListVpcTunnelsResponseBodyVpcTunnelsRoutes setVpcTunnelId(Long vpcTunnelId) {
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

    }

    public static class ListVpcTunnelsResponseBodyVpcTunnels extends TeaModel {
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
         * <p>The list of tunnel routes, where each route contains referenced resources.</p>
         */
        @NameInMap("Routes")
        public java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutes> routes;

        /**
         * <p>The status of the VPC tunnel.</p>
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

        public static ListVpcTunnelsResponseBodyVpcTunnels build(java.util.Map<String, ?> map) throws Exception {
            ListVpcTunnelsResponseBodyVpcTunnels self = new ListVpcTunnelsResponseBodyVpcTunnels();
            return TeaModel.build(map, self);
        }

        public ListVpcTunnelsResponseBodyVpcTunnels setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListVpcTunnelsResponseBodyVpcTunnels setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListVpcTunnelsResponseBodyVpcTunnels setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListVpcTunnelsResponseBodyVpcTunnels setRoutes(java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutes> routes) {
            this.routes = routes;
            return this;
        }
        public java.util.List<ListVpcTunnelsResponseBodyVpcTunnelsRoutes> getRoutes() {
            return this.routes;
        }

        public ListVpcTunnelsResponseBodyVpcTunnels setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListVpcTunnelsResponseBodyVpcTunnels setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public ListVpcTunnelsResponseBodyVpcTunnels setVpcTunnelId(Long vpcTunnelId) {
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

    }

}
