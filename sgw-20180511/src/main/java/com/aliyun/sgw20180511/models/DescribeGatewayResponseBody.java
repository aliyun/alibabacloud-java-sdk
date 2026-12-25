// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayResponseBody extends TeaModel {
    /**
     * <p>The time when the gateway was activated. The timestamp is in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1578986214</p>
     */
    @NameInMap("ActivatedTime")
    public Long activatedTime;

    /**
     * <p>The purchase and payment URL for the subscription gateway when the payment is incomplete.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://expense.console.aliyun.com/?returnExpense=true#/order/list/">https://expense.console.aliyun.com/?returnExpense=true#/order/list/</a></p>
     */
    @NameInMap("BuyURL")
    public String buyURL;

    /**
     * <p><strong>[Deprecated]</strong></p>
     * 
     * <strong>example:</strong>
     * <p>500</p>
     */
    @NameInMap("Capacity")
    public Integer capacity;

    /**
     * <p>The category of the gateway. Default value: <code>Aliyun</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>Aliyun</p>
     */
    @NameInMap("Category")
    public String category;

    /**
     * <p>The status code. A status code of 200 indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The instance ID of the subscription gateway in the sales system.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000fhosecoziy6ri****</p>
     */
    @NameInMap("CommonBuyInstanceId")
    public String commonBuyInstanceId;

    /**
     * <p>The time when the gateway was created. The timestamp is in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1532099461</p>
     */
    @NameInMap("CreatedTime")
    public Long createdTime;

    /**
     * <p><strong>[Deprecated]</strong></p>
     * 
     * <strong>example:</strong>
     * <p>120</p>
     */
    @NameInMap("DataLoadInterval")
    public Integer dataLoadInterval;

    /**
     * <p><strong>[Deprecated]</strong></p>
     * 
     * <strong>example:</strong>
     * <p>Deprecated</p>
     */
    @NameInMap("DataLoadType")
    public String dataLoadType;

    /**
     * <p>The description of the gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>For testing</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ECS instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i-uf62406gy5vyao4y8***</p>
     */
    @NameInMap("EcsInstanceId")
    public String ecsInstanceId;

    /**
     * <p><strong>[Deprecated]</strong></p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ElasticGateway")
    public Boolean elasticGateway;

    @NameInMap("ElasticNodes")
    public DescribeGatewayResponseBodyElasticNodes elasticNodes;

    /**
     * <p>The expiration status of the subscription gateway. Valid values:</p>
     * <ul>
     * <li><p>0: normal</p>
     * </li>
     * <li><p>1: expiring</p>
     * </li>
     * <li><p>2: expired</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ExpireStatus")
    public Integer expireStatus;

    /**
     * <p>The expiration time of the subscription gateway. The timestamp is in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1532530021</p>
     */
    @NameInMap("ExpiredTime")
    public Long expiredTime;

    /**
     * <p>The specifications of the gateway. This parameter is returned only if the gateway is a cloud gateway. Valid values:</p>
     * <ul>
     * <li><p>Basic: basic</p>
     * </li>
     * <li><p>Standard: standard</p>
     * </li>
     * <li><p>Enhanced: enhanced</p>
     * </li>
     * <li><p>Advanced: advanced</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Basic</p>
     */
    @NameInMap("GatewayClass")
    public String gatewayClass;

    /**
     * <p>The gateway ID.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-0000ewknguw5o96vn***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The region of the gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("GatewayRegionId")
    public String gatewayRegionId;

    /**
     * <p>The type of the gateway. Valid values:</p>
     * <ul>
     * <li><p>File: file gateway</p>
     * </li>
     * <li><p>Iscsi: block gateway</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>File</p>
     */
    @NameInMap("GatewayType")
    public String gatewayType;

    /**
     * <p>The version of the gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>1.0.39</p>
     */
    @NameInMap("GatewayVersion")
    public String gatewayVersion;

    /**
     * <p>Indicates whether the gateway is a high-availability gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("HighAvailability")
    public Boolean highAvailability;

    /**
     * <p>The mount IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>172.19.55.65</p>
     */
    @NameInMap("InnerIp")
    public String innerIp;

    /**
     * <p>The IPv6 address.</p>
     * 
     * <strong>example:</strong>
     * <p>2408:4004::ffff:ffff:ffff:ffff:ffff:ffff</p>
     */
    @NameInMap("InnerIpv6Ip")
    public String innerIpv6Ip;

    /**
     * <p>The public IP address.</p>
     * 
     * <strong>example:</strong>
     * <p><code>47.101.**.**</code></p>
     */
    @NameInMap("Ip")
    public String ip;

    /**
     * <p>Indicates whether the gateway is a pay-as-you-go gateway. Valid values:</p>
     * <ul>
     * <li><p>true: The gateway is a pay-as-you-go gateway.</p>
     * </li>
     * <li><p>false: The gateway is a subscription gateway.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsPostPaid")
    public Boolean isPostPaid;

    /**
     * <p>Indicates whether an upfront gateway is released upon expiration. Valid values:</p>
     * <ul>
     * <li><p>true: The gateway is automatically released and directly accepted.</p>
     * </li>
     * <li><p>false: The billing method of the upfront gateway is automatically changed to the pay-as-you-go pattern upon expiration.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsReleaseAfterExpiration")
    public Boolean isReleaseAfterExpiration;

    /**
     * <p>The error keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>InternalError</p>
     */
    @NameInMap("LastErrorKey")
    public String lastErrorKey;

    /**
     * <p>The location of the gateway. Valid values:</p>
     * <ul>
     * <li><p>Cloud: cloud gateway</p>
     * </li>
     * <li><p>On_Premise: on-premises gateway</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Cloud</p>
     */
    @NameInMap("Location")
    public String location;

    /**
     * <p><strong>[Deprecated]</strong></p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("MaxThroughput")
    public Integer maxThroughput;

    /**
     * <p>The description of the request result.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The name of the gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>alex***</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The Internet bandwidth for data, in Mbit/s. This parameter is returned if the gateway is a cloud gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("PublicNetworkBandwidth")
    public Integer publicNetworkBandwidth;

    /**
     * <p>The renewal URL for the subscription gateway.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://common-buy.aliyun.com/?commodityCode=hcs_sgw_csg_pre&orderType=RENEW&instanceId=ca-0007va9bnideidndn***#/renew">https://common-buy.aliyun.com/?commodityCode=hcs_sgw_csg_pre&amp;orderType=RENEW&amp;instanceId=ca-0007va9bnideidndn***#/renew</a></p>
     */
    @NameInMap("RenewURL")
    public String renewURL;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>736C7733-FCED-4AFB-8407-C325F210CE03</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The vSwitch ID of the secondary node for the high-availability gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1xw499jo5****</p>
     */
    @NameInMap("SecondaryVSwitchId")
    public String secondaryVSwitchId;

    /**
     * <p>The status of the gateway. Valid values:</p>
     * <ul>
     * <li><p>Initialized: initialized</p>
     * </li>
     * <li><p>Deactivated: deactivated</p>
     * </li>
     * <li><p>Activated: activated</p>
     * </li>
     * <li><p>Deploying: deploying</p>
     * </li>
     * <li><p>Running: running</p>
     * </li>
     * <li><p>Stopping: stopping</p>
     * </li>
     * <li><p>Stopped: stopped</p>
     * </li>
     * <li><p>Starting: starting</p>
     * </li>
     * <li><p>Rebooting: rebooting</p>
     * </li>
     * <li><p>Deleting: deleting</p>
     * </li>
     * <li><p>Failed: failed</p>
     * </li>
     * <li><p>Upgrading: upgrading</p>
     * </li>
     * <li><p>Modifying: modifying</p>
     * </li>
     * <li><p>Unknown: no heartbeat received for a long time</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Initialized</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The ID of the gateway cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>sb-000dt67z4ijqfocpy***</p>
     */
    @NameInMap("StorageBundleId")
    public String storageBundleId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><p>true: yes</p>
     * </li>
     * <li><p>false: no</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>t-0000iwdggbharrw6r***</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>See the GatewayType parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>File</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;The actual specifications of the gateway in untrusted (<a href="https://www.alibabacloud.com/help/en/csg/user-guide/whatis-csg-on-cloud-box">Cloud Box</a>) scenarios.</p>
     * <p>&lt;props=&quot;intl&quot;&gt;The actual specifications of the gateway in untrusted (<a href="https://www.alibabacloud.com/help/zh/csg/product-overview/whatis-csg-on-cloud-box">Cloud Box</a>) scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.g6.large</p>
     */
    @NameInMap("UntrustedEnvInstanceType")
    public String untrustedEnvInstanceType;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;The OSS endpoint of the gateway in untrusted (<a href="https://www.alibabacloud.com/help/en/csg/user-guide/whatis-csg-on-cloud-box">Cloud Box</a>) scenarios.</p>
     * <p>&lt;props=&quot;intl&quot;&gt;The OSS endpoint of the gateway in untrusted (<a href="https://www.alibabacloud.com/help/zh/csg/product-overview/whatis-csg-on-cloud-box">Cloud Box</a>) scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>oss-cn-hangzhou.aliyuncs.com</p>
     */
    @NameInMap("UntrustedEnvOssEndpoint")
    public String untrustedEnvOssEndpoint;

    /**
     * <p>The vSwitch ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1b3mvml55ziekq7e***</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The VPC ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-uf6j237kxmsw08auey***</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static DescribeGatewayResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayResponseBody self = new DescribeGatewayResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayResponseBody setActivatedTime(Long activatedTime) {
        this.activatedTime = activatedTime;
        return this;
    }
    public Long getActivatedTime() {
        return this.activatedTime;
    }

    public DescribeGatewayResponseBody setBuyURL(String buyURL) {
        this.buyURL = buyURL;
        return this;
    }
    public String getBuyURL() {
        return this.buyURL;
    }

    public DescribeGatewayResponseBody setCapacity(Integer capacity) {
        this.capacity = capacity;
        return this;
    }
    public Integer getCapacity() {
        return this.capacity;
    }

    public DescribeGatewayResponseBody setCategory(String category) {
        this.category = category;
        return this;
    }
    public String getCategory() {
        return this.category;
    }

    public DescribeGatewayResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewayResponseBody setCommonBuyInstanceId(String commonBuyInstanceId) {
        this.commonBuyInstanceId = commonBuyInstanceId;
        return this;
    }
    public String getCommonBuyInstanceId() {
        return this.commonBuyInstanceId;
    }

    public DescribeGatewayResponseBody setCreatedTime(Long createdTime) {
        this.createdTime = createdTime;
        return this;
    }
    public Long getCreatedTime() {
        return this.createdTime;
    }

    public DescribeGatewayResponseBody setDataLoadInterval(Integer dataLoadInterval) {
        this.dataLoadInterval = dataLoadInterval;
        return this;
    }
    public Integer getDataLoadInterval() {
        return this.dataLoadInterval;
    }

    public DescribeGatewayResponseBody setDataLoadType(String dataLoadType) {
        this.dataLoadType = dataLoadType;
        return this;
    }
    public String getDataLoadType() {
        return this.dataLoadType;
    }

    public DescribeGatewayResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public DescribeGatewayResponseBody setEcsInstanceId(String ecsInstanceId) {
        this.ecsInstanceId = ecsInstanceId;
        return this;
    }
    public String getEcsInstanceId() {
        return this.ecsInstanceId;
    }

    public DescribeGatewayResponseBody setElasticGateway(Boolean elasticGateway) {
        this.elasticGateway = elasticGateway;
        return this;
    }
    public Boolean getElasticGateway() {
        return this.elasticGateway;
    }

    public DescribeGatewayResponseBody setElasticNodes(DescribeGatewayResponseBodyElasticNodes elasticNodes) {
        this.elasticNodes = elasticNodes;
        return this;
    }
    public DescribeGatewayResponseBodyElasticNodes getElasticNodes() {
        return this.elasticNodes;
    }

    public DescribeGatewayResponseBody setExpireStatus(Integer expireStatus) {
        this.expireStatus = expireStatus;
        return this;
    }
    public Integer getExpireStatus() {
        return this.expireStatus;
    }

    public DescribeGatewayResponseBody setExpiredTime(Long expiredTime) {
        this.expiredTime = expiredTime;
        return this;
    }
    public Long getExpiredTime() {
        return this.expiredTime;
    }

    public DescribeGatewayResponseBody setGatewayClass(String gatewayClass) {
        this.gatewayClass = gatewayClass;
        return this;
    }
    public String getGatewayClass() {
        return this.gatewayClass;
    }

    public DescribeGatewayResponseBody setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public DescribeGatewayResponseBody setGatewayRegionId(String gatewayRegionId) {
        this.gatewayRegionId = gatewayRegionId;
        return this;
    }
    public String getGatewayRegionId() {
        return this.gatewayRegionId;
    }

    public DescribeGatewayResponseBody setGatewayType(String gatewayType) {
        this.gatewayType = gatewayType;
        return this;
    }
    public String getGatewayType() {
        return this.gatewayType;
    }

    public DescribeGatewayResponseBody setGatewayVersion(String gatewayVersion) {
        this.gatewayVersion = gatewayVersion;
        return this;
    }
    public String getGatewayVersion() {
        return this.gatewayVersion;
    }

    public DescribeGatewayResponseBody setHighAvailability(Boolean highAvailability) {
        this.highAvailability = highAvailability;
        return this;
    }
    public Boolean getHighAvailability() {
        return this.highAvailability;
    }

    public DescribeGatewayResponseBody setInnerIp(String innerIp) {
        this.innerIp = innerIp;
        return this;
    }
    public String getInnerIp() {
        return this.innerIp;
    }

    public DescribeGatewayResponseBody setInnerIpv6Ip(String innerIpv6Ip) {
        this.innerIpv6Ip = innerIpv6Ip;
        return this;
    }
    public String getInnerIpv6Ip() {
        return this.innerIpv6Ip;
    }

    public DescribeGatewayResponseBody setIp(String ip) {
        this.ip = ip;
        return this;
    }
    public String getIp() {
        return this.ip;
    }

    public DescribeGatewayResponseBody setIsPostPaid(Boolean isPostPaid) {
        this.isPostPaid = isPostPaid;
        return this;
    }
    public Boolean getIsPostPaid() {
        return this.isPostPaid;
    }

    public DescribeGatewayResponseBody setIsReleaseAfterExpiration(Boolean isReleaseAfterExpiration) {
        this.isReleaseAfterExpiration = isReleaseAfterExpiration;
        return this;
    }
    public Boolean getIsReleaseAfterExpiration() {
        return this.isReleaseAfterExpiration;
    }

    public DescribeGatewayResponseBody setLastErrorKey(String lastErrorKey) {
        this.lastErrorKey = lastErrorKey;
        return this;
    }
    public String getLastErrorKey() {
        return this.lastErrorKey;
    }

    public DescribeGatewayResponseBody setLocation(String location) {
        this.location = location;
        return this;
    }
    public String getLocation() {
        return this.location;
    }

    public DescribeGatewayResponseBody setMaxThroughput(Integer maxThroughput) {
        this.maxThroughput = maxThroughput;
        return this;
    }
    public Integer getMaxThroughput() {
        return this.maxThroughput;
    }

    public DescribeGatewayResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewayResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeGatewayResponseBody setPublicNetworkBandwidth(Integer publicNetworkBandwidth) {
        this.publicNetworkBandwidth = publicNetworkBandwidth;
        return this;
    }
    public Integer getPublicNetworkBandwidth() {
        return this.publicNetworkBandwidth;
    }

    public DescribeGatewayResponseBody setRenewURL(String renewURL) {
        this.renewURL = renewURL;
        return this;
    }
    public String getRenewURL() {
        return this.renewURL;
    }

    public DescribeGatewayResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewayResponseBody setSecondaryVSwitchId(String secondaryVSwitchId) {
        this.secondaryVSwitchId = secondaryVSwitchId;
        return this;
    }
    public String getSecondaryVSwitchId() {
        return this.secondaryVSwitchId;
    }

    public DescribeGatewayResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeGatewayResponseBody setStorageBundleId(String storageBundleId) {
        this.storageBundleId = storageBundleId;
        return this;
    }
    public String getStorageBundleId() {
        return this.storageBundleId;
    }

    public DescribeGatewayResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeGatewayResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public DescribeGatewayResponseBody setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public DescribeGatewayResponseBody setUntrustedEnvInstanceType(String untrustedEnvInstanceType) {
        this.untrustedEnvInstanceType = untrustedEnvInstanceType;
        return this;
    }
    public String getUntrustedEnvInstanceType() {
        return this.untrustedEnvInstanceType;
    }

    public DescribeGatewayResponseBody setUntrustedEnvOssEndpoint(String untrustedEnvOssEndpoint) {
        this.untrustedEnvOssEndpoint = untrustedEnvOssEndpoint;
        return this;
    }
    public String getUntrustedEnvOssEndpoint() {
        return this.untrustedEnvOssEndpoint;
    }

    public DescribeGatewayResponseBody setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public DescribeGatewayResponseBody setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public static class DescribeGatewayResponseBodyElasticNodes extends TeaModel {
        @NameInMap("ElasticNode")
        public java.util.List<String> elasticNode;

        public static DescribeGatewayResponseBodyElasticNodes build(java.util.Map<String, ?> map) throws Exception {
            DescribeGatewayResponseBodyElasticNodes self = new DescribeGatewayResponseBodyElasticNodes();
            return TeaModel.build(map, self);
        }

        public DescribeGatewayResponseBodyElasticNodes setElasticNode(java.util.List<String> elasticNode) {
            this.elasticNode = elasticNode;
            return this;
        }
        public java.util.List<String> getElasticNode() {
            return this.elasticNode;
        }

    }

}
