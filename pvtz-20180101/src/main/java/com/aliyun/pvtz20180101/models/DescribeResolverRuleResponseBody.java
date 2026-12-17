// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class DescribeResolverRuleResponseBody extends TeaModel {
    /**
     * <p>The list of associated self-managed DNS clusters.</p>
     */
    @NameInMap("BindEdgeDnsClusters")
    public java.util.List<DescribeResolverRuleResponseBodyBindEdgeDnsClusters> bindEdgeDnsClusters;

    /**
     * <p>The list of VPCs associated with the forwarding rule.</p>
     */
    @NameInMap("BindVpcs")
    public java.util.List<DescribeResolverRuleResponseBodyBindVpcs> bindVpcs;

    /**
     * <p>The creation time. The format is yyyy-MM-dd HH:mm:ss.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-07-13 10:51:44</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The creation timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1594608704000</p>
     */
    @NameInMap("CreateTimestamp")
    public Long createTimestamp;

    /**
     * <p>The ID of the endpoint.</p>
     * 
     * <strong>example:</strong>
     * <p>hr****</p>
     */
    @NameInMap("EndpointId")
    public String endpointId;

    /**
     * <p>The name of the endpoint.</p>
     * 
     * <strong>example:</strong>
     * <p>Endpoint-test</p>
     */
    @NameInMap("EndpointName")
    public String endpointName;

    /**
     * <p>The list of destination IP addresses.</p>
     */
    @NameInMap("ForwardIps")
    public java.util.List<DescribeResolverRuleResponseBodyForwardIps> forwardIps;

    /**
     * <p>The ID of the forwarding rule.</p>
     * 
     * <strong>example:</strong>
     * <p>hr****</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The name of the forwarding rule.</p>
     * 
     * <strong>example:</strong>
     * <p>Forwarding rule-test</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>13D5113B-7E34-407F-A9C1-D96CD2B04277</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The type of the forwarding rule. Only forwarding to external IP addresses is supported. Valid values:</p>
     * <p>OUTBOUND: forwards traffic to external IP addresses.</p>
     * 
     * <strong>example:</strong>
     * <p>OUTBOUND</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The update time. The format is yyyy-MM-dd HH:mm:ss.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-07-13 10:51:44</p>
     */
    @NameInMap("UpdateTime")
    public String updateTime;

    /**
     * <p>The update timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1594608704000</p>
     */
    @NameInMap("UpdateTimestamp")
    public Long updateTimestamp;

    /**
     * <p>The name of the forwarding zone.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("ZoneName")
    public String zoneName;

    public static DescribeResolverRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeResolverRuleResponseBody self = new DescribeResolverRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeResolverRuleResponseBody setBindEdgeDnsClusters(java.util.List<DescribeResolverRuleResponseBodyBindEdgeDnsClusters> bindEdgeDnsClusters) {
        this.bindEdgeDnsClusters = bindEdgeDnsClusters;
        return this;
    }
    public java.util.List<DescribeResolverRuleResponseBodyBindEdgeDnsClusters> getBindEdgeDnsClusters() {
        return this.bindEdgeDnsClusters;
    }

    public DescribeResolverRuleResponseBody setBindVpcs(java.util.List<DescribeResolverRuleResponseBodyBindVpcs> bindVpcs) {
        this.bindVpcs = bindVpcs;
        return this;
    }
    public java.util.List<DescribeResolverRuleResponseBodyBindVpcs> getBindVpcs() {
        return this.bindVpcs;
    }

    public DescribeResolverRuleResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public DescribeResolverRuleResponseBody setCreateTimestamp(Long createTimestamp) {
        this.createTimestamp = createTimestamp;
        return this;
    }
    public Long getCreateTimestamp() {
        return this.createTimestamp;
    }

    public DescribeResolverRuleResponseBody setEndpointId(String endpointId) {
        this.endpointId = endpointId;
        return this;
    }
    public String getEndpointId() {
        return this.endpointId;
    }

    public DescribeResolverRuleResponseBody setEndpointName(String endpointName) {
        this.endpointName = endpointName;
        return this;
    }
    public String getEndpointName() {
        return this.endpointName;
    }

    public DescribeResolverRuleResponseBody setForwardIps(java.util.List<DescribeResolverRuleResponseBodyForwardIps> forwardIps) {
        this.forwardIps = forwardIps;
        return this;
    }
    public java.util.List<DescribeResolverRuleResponseBodyForwardIps> getForwardIps() {
        return this.forwardIps;
    }

    public DescribeResolverRuleResponseBody setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public DescribeResolverRuleResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeResolverRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeResolverRuleResponseBody setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public DescribeResolverRuleResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public DescribeResolverRuleResponseBody setUpdateTimestamp(Long updateTimestamp) {
        this.updateTimestamp = updateTimestamp;
        return this;
    }
    public Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public DescribeResolverRuleResponseBody setZoneName(String zoneName) {
        this.zoneName = zoneName;
        return this;
    }
    public String getZoneName() {
        return this.zoneName;
    }

    public static class DescribeResolverRuleResponseBodyBindEdgeDnsClusters extends TeaModel {
        /**
         * <p>The ID of the self-managed DNS cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>1344387</p>
         */
        @NameInMap("ClusterId")
        public String clusterId;

        /**
         * <p>The name of the self-managed DNS cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>Test 1</p>
         */
        @NameInMap("ClusterName")
        public String clusterName;

        /**
         * <p>The ID of the owner of the self-managed DNS cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>52352345</p>
         */
        @NameInMap("ClusterUserId")
        public Long clusterUserId;

        public static DescribeResolverRuleResponseBodyBindEdgeDnsClusters build(java.util.Map<String, ?> map) throws Exception {
            DescribeResolverRuleResponseBodyBindEdgeDnsClusters self = new DescribeResolverRuleResponseBodyBindEdgeDnsClusters();
            return TeaModel.build(map, self);
        }

        public DescribeResolverRuleResponseBodyBindEdgeDnsClusters setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public DescribeResolverRuleResponseBodyBindEdgeDnsClusters setClusterName(String clusterName) {
            this.clusterName = clusterName;
            return this;
        }
        public String getClusterName() {
            return this.clusterName;
        }

        public DescribeResolverRuleResponseBodyBindEdgeDnsClusters setClusterUserId(Long clusterUserId) {
            this.clusterUserId = clusterUserId;
            return this;
        }
        public Long getClusterUserId() {
            return this.clusterUserId;
        }

    }

    public static class DescribeResolverRuleResponseBodyBindVpcs extends TeaModel {
        /**
         * <p>The ID of the region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The name of the region.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou test</p>
         */
        @NameInMap("RegionName")
        public String regionName;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-f8zvrvr1payllgz38****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        /**
         * <p>The name of the VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-name-test</p>
         */
        @NameInMap("VpcName")
        public String vpcName;

        /**
         * <p>The type of the VPC. Valid values:</p>
         * <ul>
         * <li><p>STANDARD: standard VPC.</p>
         * </li>
         * <li><p>EDS: Elastic Desktop Service (EDS) workspace VPC.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("VpcType")
        public String vpcType;

        /**
         * <p>The ID of the VPC owner.</p>
         * 
         * <strong>example:</strong>
         * <p>32454****</p>
         */
        @NameInMap("VpcUserId")
        public String vpcUserId;

        public static DescribeResolverRuleResponseBodyBindVpcs build(java.util.Map<String, ?> map) throws Exception {
            DescribeResolverRuleResponseBodyBindVpcs self = new DescribeResolverRuleResponseBodyBindVpcs();
            return TeaModel.build(map, self);
        }

        public DescribeResolverRuleResponseBodyBindVpcs setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeResolverRuleResponseBodyBindVpcs setRegionName(String regionName) {
            this.regionName = regionName;
            return this;
        }
        public String getRegionName() {
            return this.regionName;
        }

        public DescribeResolverRuleResponseBodyBindVpcs setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public DescribeResolverRuleResponseBodyBindVpcs setVpcName(String vpcName) {
            this.vpcName = vpcName;
            return this;
        }
        public String getVpcName() {
            return this.vpcName;
        }

        public DescribeResolverRuleResponseBodyBindVpcs setVpcType(String vpcType) {
            this.vpcType = vpcType;
            return this;
        }
        public String getVpcType() {
            return this.vpcType;
        }

        public DescribeResolverRuleResponseBodyBindVpcs setVpcUserId(String vpcUserId) {
            this.vpcUserId = vpcUserId;
            return this;
        }
        public String getVpcUserId() {
            return this.vpcUserId;
        }

    }

    public static class DescribeResolverRuleResponseBodyForwardIps extends TeaModel {
        /**
         * <p>The destination IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.XX.XX</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The destination port number.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("Port")
        public Integer port;

        public static DescribeResolverRuleResponseBodyForwardIps build(java.util.Map<String, ?> map) throws Exception {
            DescribeResolverRuleResponseBodyForwardIps self = new DescribeResolverRuleResponseBodyForwardIps();
            return TeaModel.build(map, self);
        }

        public DescribeResolverRuleResponseBodyForwardIps setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeResolverRuleResponseBodyForwardIps setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

    }

}
