// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class DescribeInboundEndpointResponseBody extends TeaModel {
    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>2018-01-23T03:15Z</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The creation timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1516775741000</p>
     */
    @NameInMap("CreateTimestamp")
    public Long createTimestamp;

    /**
     * <p>The endpoint type. Valid values:</p>
     * <ul>
     * <li><strong>public</strong>: Internet-facing endpoint. Currently, only public endpoints are supported.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>src</p>
     */
    @NameInMap("EndpointType")
    public String endpointType;

    /**
     * <p>The endpoint ID, which uniquely identifies the endpoint.</p>
     * 
     * <strong>example:</strong>
     * <p>6726</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The list of IP configurations.</p>
     */
    @NameInMap("IpConfigs")
    public java.util.List<DescribeInboundEndpointResponseBodyIpConfigs> ipConfigs;

    /**
     * <p>The endpoint name.</p>
     * 
     * <strong>example:</strong>
     * <p>endpoint-test-name</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F0FCB52A-D512-41A0-8595-40234EDCFD8B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The security group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-8vb3sigz86xc-group-test</p>
     */
    @NameInMap("SecurityGroupId")
    public String securityGroupId;

    /**
     * <p>The specification version.</p>
     * <ul>
     * <li>standard: Standard Edition.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("SpecVersion")
    public String specVersion;

    /**
     * <p>The endpoint status. Valid values:</p>
     * <ul>
     * <li>SUCCESS: Normal.</li>
     * <li>INIT: Creating.</li>
     * <li>FAILED: Creation failed.</li>
     * <li>CHANGE_INIT: Modifying.</li>
     * <li>CHANGE_FAILED: Modification failed.</li>
     * <li>EXCEPTION: Abnormal.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The update time.</p>
     * 
     * <strong>example:</strong>
     * <p>2018-01-24T06:35Z</p>
     */
    @NameInMap("UpdateTime")
    public String updateTime;

    /**
     * <p>The update timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1516775741000</p>
     */
    @NameInMap("UpdateTimestamp")
    public Long updateTimestamp;

    /**
     * <p>The inbound VPC ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-1111</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    /**
     * <p>The inbound VPC name.</p>
     * 
     * <strong>example:</strong>
     * <p>daily-vpc-name</p>
     */
    @NameInMap("VpcName")
    public String vpcName;

    /**
     * <p>The region ID of the inbound VPC.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("VpcRegionId")
    public String vpcRegionId;

    public static DescribeInboundEndpointResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeInboundEndpointResponseBody self = new DescribeInboundEndpointResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeInboundEndpointResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public DescribeInboundEndpointResponseBody setCreateTimestamp(Long createTimestamp) {
        this.createTimestamp = createTimestamp;
        return this;
    }
    public Long getCreateTimestamp() {
        return this.createTimestamp;
    }

    public DescribeInboundEndpointResponseBody setEndpointType(String endpointType) {
        this.endpointType = endpointType;
        return this;
    }
    public String getEndpointType() {
        return this.endpointType;
    }

    public DescribeInboundEndpointResponseBody setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public DescribeInboundEndpointResponseBody setIpConfigs(java.util.List<DescribeInboundEndpointResponseBodyIpConfigs> ipConfigs) {
        this.ipConfigs = ipConfigs;
        return this;
    }
    public java.util.List<DescribeInboundEndpointResponseBodyIpConfigs> getIpConfigs() {
        return this.ipConfigs;
    }

    public DescribeInboundEndpointResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeInboundEndpointResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeInboundEndpointResponseBody setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
        return this;
    }
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public DescribeInboundEndpointResponseBody setSpecVersion(String specVersion) {
        this.specVersion = specVersion;
        return this;
    }
    public String getSpecVersion() {
        return this.specVersion;
    }

    public DescribeInboundEndpointResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeInboundEndpointResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public DescribeInboundEndpointResponseBody setUpdateTimestamp(Long updateTimestamp) {
        this.updateTimestamp = updateTimestamp;
        return this;
    }
    public Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public DescribeInboundEndpointResponseBody setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public DescribeInboundEndpointResponseBody setVpcName(String vpcName) {
        this.vpcName = vpcName;
        return this;
    }
    public String getVpcName() {
        return this.vpcName;
    }

    public DescribeInboundEndpointResponseBody setVpcRegionId(String vpcRegionId) {
        this.vpcRegionId = vpcRegionId;
        return this;
    }
    public String getVpcRegionId() {
        return this.vpcRegionId;
    }

    public static class DescribeInboundEndpointResponseBodyIpConfigs extends TeaModel {
        /**
         * <p>The zone ID of the vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-a</p>
         */
        @NameInMap("AzId")
        public String azId;

        /**
         * <p>The IPv4 CIDR block of the vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.0.0/24</p>
         */
        @NameInMap("CidrBlock")
        public String cidrBlock;

        /**
         * <p>The IPv4 address.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.xx.xx</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-8vbmks7hzrmk-vswitch-id</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        public static DescribeInboundEndpointResponseBodyIpConfigs build(java.util.Map<String, ?> map) throws Exception {
            DescribeInboundEndpointResponseBodyIpConfigs self = new DescribeInboundEndpointResponseBodyIpConfigs();
            return TeaModel.build(map, self);
        }

        public DescribeInboundEndpointResponseBodyIpConfigs setAzId(String azId) {
            this.azId = azId;
            return this;
        }
        public String getAzId() {
            return this.azId;
        }

        public DescribeInboundEndpointResponseBodyIpConfigs setCidrBlock(String cidrBlock) {
            this.cidrBlock = cidrBlock;
            return this;
        }
        public String getCidrBlock() {
            return this.cidrBlock;
        }

        public DescribeInboundEndpointResponseBodyIpConfigs setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeInboundEndpointResponseBodyIpConfigs setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

    }

}
