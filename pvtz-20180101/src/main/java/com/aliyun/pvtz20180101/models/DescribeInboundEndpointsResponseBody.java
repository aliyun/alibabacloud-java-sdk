// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class DescribeInboundEndpointsResponseBody extends TeaModel {
    @NameInMap("InboundEndpoints")
    public DescribeInboundEndpointsResponseBodyInboundEndpoints inboundEndpoints;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The page size.</p>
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
     * <p>39CB16E5-4180-49F2-A060-23C0ECEB80D9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of items.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("TotalItems")
    public Integer totalItems;

    /**
     * <p>The total number of pages.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalPages")
    public Integer totalPages;

    public static DescribeInboundEndpointsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeInboundEndpointsResponseBody self = new DescribeInboundEndpointsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeInboundEndpointsResponseBody setInboundEndpoints(DescribeInboundEndpointsResponseBodyInboundEndpoints inboundEndpoints) {
        this.inboundEndpoints = inboundEndpoints;
        return this;
    }
    public DescribeInboundEndpointsResponseBodyInboundEndpoints getInboundEndpoints() {
        return this.inboundEndpoints;
    }

    public DescribeInboundEndpointsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeInboundEndpointsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeInboundEndpointsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeInboundEndpointsResponseBody setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
        return this;
    }
    public Integer getTotalItems() {
        return this.totalItems;
    }

    public DescribeInboundEndpointsResponseBody setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
        return this;
    }
    public Integer getTotalPages() {
        return this.totalPages;
    }

    public static class DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig extends TeaModel {
        @NameInMap("AzId")
        public String azId;

        @NameInMap("CidrBlock")
        public String cidrBlock;

        @NameInMap("Ip")
        public String ip;

        @NameInMap("VSwitchId")
        public String vSwitchId;

        public static DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig build(java.util.Map<String, ?> map) throws Exception {
            DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig self = new DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig();
            return TeaModel.build(map, self);
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig setAzId(String azId) {
            this.azId = azId;
            return this;
        }
        public String getAzId() {
            return this.azId;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig setCidrBlock(String cidrBlock) {
            this.cidrBlock = cidrBlock;
            return this;
        }
        public String getCidrBlock() {
            return this.cidrBlock;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

    }

    public static class DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigs extends TeaModel {
        @NameInMap("IpConfig")
        public java.util.List<DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig> ipConfig;

        public static DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigs build(java.util.Map<String, ?> map) throws Exception {
            DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigs self = new DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigs();
            return TeaModel.build(map, self);
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigs setIpConfig(java.util.List<DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig> ipConfig) {
            this.ipConfig = ipConfig;
            return this;
        }
        public java.util.List<DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigsIpConfig> getIpConfig() {
            return this.ipConfig;
        }

    }

    public static class DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint extends TeaModel {
        @NameInMap("CreateTime")
        public String createTime;

        @NameInMap("CreateTimestamp")
        public Long createTimestamp;

        @NameInMap("EndpointType")
        public String endpointType;

        @NameInMap("Id")
        public String id;

        @NameInMap("IpConfigs")
        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigs ipConfigs;

        @NameInMap("Name")
        public String name;

        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        @NameInMap("SpecVersion")
        public String specVersion;

        @NameInMap("Status")
        public String status;

        @NameInMap("UpdateTime")
        public String updateTime;

        @NameInMap("UpdateTimestamp")
        public Long updateTimestamp;

        @NameInMap("VpcId")
        public String vpcId;

        @NameInMap("VpcName")
        public String vpcName;

        @NameInMap("VpcRegionId")
        public String vpcRegionId;

        public static DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint build(java.util.Map<String, ?> map) throws Exception {
            DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint self = new DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint();
            return TeaModel.build(map, self);
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setCreateTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setEndpointType(String endpointType) {
            this.endpointType = endpointType;
            return this;
        }
        public String getEndpointType() {
            return this.endpointType;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setIpConfigs(DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigs ipConfigs) {
            this.ipConfigs = ipConfigs;
            return this;
        }
        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpointIpConfigs getIpConfigs() {
            return this.ipConfigs;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setSpecVersion(String specVersion) {
            this.specVersion = specVersion;
            return this;
        }
        public String getSpecVersion() {
            return this.specVersion;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setUpdateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }
        public Long getUpdateTimestamp() {
            return this.updateTimestamp;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setVpcName(String vpcName) {
            this.vpcName = vpcName;
            return this;
        }
        public String getVpcName() {
            return this.vpcName;
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint setVpcRegionId(String vpcRegionId) {
            this.vpcRegionId = vpcRegionId;
            return this;
        }
        public String getVpcRegionId() {
            return this.vpcRegionId;
        }

    }

    public static class DescribeInboundEndpointsResponseBodyInboundEndpoints extends TeaModel {
        @NameInMap("InboundEndpoint")
        public java.util.List<DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint> inboundEndpoint;

        public static DescribeInboundEndpointsResponseBodyInboundEndpoints build(java.util.Map<String, ?> map) throws Exception {
            DescribeInboundEndpointsResponseBodyInboundEndpoints self = new DescribeInboundEndpointsResponseBodyInboundEndpoints();
            return TeaModel.build(map, self);
        }

        public DescribeInboundEndpointsResponseBodyInboundEndpoints setInboundEndpoint(java.util.List<DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint> inboundEndpoint) {
            this.inboundEndpoint = inboundEndpoint;
            return this;
        }
        public java.util.List<DescribeInboundEndpointsResponseBodyInboundEndpointsInboundEndpoint> getInboundEndpoint() {
            return this.inboundEndpoint;
        }

    }

}
