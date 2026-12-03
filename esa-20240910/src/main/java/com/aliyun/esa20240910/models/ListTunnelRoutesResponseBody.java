// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListTunnelRoutesResponseBody extends TeaModel {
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
     * <p>A1B2C3D4-1234-5678-9012-E1F2G3H4I5J6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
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
     * <p>The tunnel routes.</p>
     */
    @NameInMap("TunnelRoutes")
    public java.util.List<ListTunnelRoutesResponseBodyTunnelRoutes> tunnelRoutes;

    public static ListTunnelRoutesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTunnelRoutesResponseBody self = new ListTunnelRoutesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTunnelRoutesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListTunnelRoutesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListTunnelRoutesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListTunnelRoutesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public ListTunnelRoutesResponseBody setTotalPage(Integer totalPage) {
        this.totalPage = totalPage;
        return this;
    }
    public Integer getTotalPage() {
        return this.totalPage;
    }

    public ListTunnelRoutesResponseBody setTunnelRoutes(java.util.List<ListTunnelRoutesResponseBodyTunnelRoutes> tunnelRoutes) {
        this.tunnelRoutes = tunnelRoutes;
        return this;
    }
    public java.util.List<ListTunnelRoutesResponseBodyTunnelRoutes> getTunnelRoutes() {
        return this.tunnelRoutes;
    }

    public static class ListTunnelRoutesResponseBodyTunnelRoutesReferencesOriginPools extends TeaModel {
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

        public static ListTunnelRoutesResponseBodyTunnelRoutesReferencesOriginPools build(java.util.Map<String, ?> map) throws Exception {
            ListTunnelRoutesResponseBodyTunnelRoutesReferencesOriginPools self = new ListTunnelRoutesResponseBodyTunnelRoutesReferencesOriginPools();
            return TeaModel.build(map, self);
        }

        public ListTunnelRoutesResponseBodyTunnelRoutesReferencesOriginPools setOriginPoolId(Long originPoolId) {
            this.originPoolId = originPoolId;
            return this;
        }
        public Long getOriginPoolId() {
            return this.originPoolId;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutesReferencesOriginPools setOriginPoolName(String originPoolName) {
            this.originPoolName = originPoolName;
            return this;
        }
        public String getOriginPoolName() {
            return this.originPoolName;
        }

    }

    public static class ListTunnelRoutesResponseBodyTunnelRoutesReferencesRecords extends TeaModel {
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

        public static ListTunnelRoutesResponseBodyTunnelRoutesReferencesRecords build(java.util.Map<String, ?> map) throws Exception {
            ListTunnelRoutesResponseBodyTunnelRoutesReferencesRecords self = new ListTunnelRoutesResponseBodyTunnelRoutesReferencesRecords();
            return TeaModel.build(map, self);
        }

        public ListTunnelRoutesResponseBodyTunnelRoutesReferencesRecords setRecordId(Long recordId) {
            this.recordId = recordId;
            return this;
        }
        public Long getRecordId() {
            return this.recordId;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutesReferencesRecords setRecordName(String recordName) {
            this.recordName = recordName;
            return this;
        }
        public String getRecordName() {
            return this.recordName;
        }

    }

    public static class ListTunnelRoutesResponseBodyTunnelRoutesReferences extends TeaModel {
        /**
         * <p>The list of origin pools that reference the tunnel route.</p>
         */
        @NameInMap("OriginPools")
        public java.util.List<ListTunnelRoutesResponseBodyTunnelRoutesReferencesOriginPools> originPools;

        /**
         * <p>The list of DNS records that reference the tunnel route.</p>
         */
        @NameInMap("Records")
        public java.util.List<ListTunnelRoutesResponseBodyTunnelRoutesReferencesRecords> records;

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

        public static ListTunnelRoutesResponseBodyTunnelRoutesReferences build(java.util.Map<String, ?> map) throws Exception {
            ListTunnelRoutesResponseBodyTunnelRoutesReferences self = new ListTunnelRoutesResponseBodyTunnelRoutesReferences();
            return TeaModel.build(map, self);
        }

        public ListTunnelRoutesResponseBodyTunnelRoutesReferences setOriginPools(java.util.List<ListTunnelRoutesResponseBodyTunnelRoutesReferencesOriginPools> originPools) {
            this.originPools = originPools;
            return this;
        }
        public java.util.List<ListTunnelRoutesResponseBodyTunnelRoutesReferencesOriginPools> getOriginPools() {
            return this.originPools;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutesReferences setRecords(java.util.List<ListTunnelRoutesResponseBodyTunnelRoutesReferencesRecords> records) {
            this.records = records;
            return this;
        }
        public java.util.List<ListTunnelRoutesResponseBodyTunnelRoutesReferencesRecords> getRecords() {
            return this.records;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutesReferences setSiteId(Long siteId) {
            this.siteId = siteId;
            return this;
        }
        public Long getSiteId() {
            return this.siteId;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutesReferences setSiteName(String siteName) {
            this.siteName = siteName;
            return this;
        }
        public String getSiteName() {
            return this.siteName;
        }

    }

    public static class ListTunnelRoutesResponseBodyTunnelRoutes extends TeaModel {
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
         * <p>The cloud resource identity. For ECS, ALB, NLB, CLB, and ENI, this is the instance ID. For OSS, this is the bucket name. For IpTarget, this is the destination IP address in the VPC. For VpcDomain, this is the domain name that can be parsed in the VPC. For RDS, this is the internal network connection domain name of the RDS instance.</p>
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
        public java.util.List<ListTunnelRoutesResponseBodyTunnelRoutesReferences> references;

        /**
         * <p>The region where the cloud resource resides.</p>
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
         * <p>The instance ID of the VPC-connected instance where the cloud resource resides. This parameter is empty if not specified.</p>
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

        public static ListTunnelRoutesResponseBodyTunnelRoutes build(java.util.Map<String, ?> map) throws Exception {
            ListTunnelRoutesResponseBodyTunnelRoutes self = new ListTunnelRoutesResponseBodyTunnelRoutes();
            return TeaModel.build(map, self);
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setReferences(java.util.List<ListTunnelRoutesResponseBodyTunnelRoutesReferences> references) {
            this.references = references;
            return this;
        }
        public java.util.List<ListTunnelRoutesResponseBodyTunnelRoutesReferences> getReferences() {
            return this.references;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setTunnelRouteId(Long tunnelRouteId) {
            this.tunnelRouteId = tunnelRouteId;
            return this;
        }
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public ListTunnelRoutesResponseBodyTunnelRoutes setVpcTunnelId(Long vpcTunnelId) {
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

    }

}
