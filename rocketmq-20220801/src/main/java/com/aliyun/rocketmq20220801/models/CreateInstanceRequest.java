// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rocketmq20220801.models;

import com.aliyun.tea.*;

public class CreateInstanceRequest extends TeaModel {
    /**
     * <p>The access control information.</p>
     */
    @NameInMap("aclInfo")
    public CreateInstanceRequestAclInfo aclInfo;

    /**
     * <p>Specifies whether to enable auto-renewal. This parameter takes effect only when the billing method of the instance is set to Subscription.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("autoRenew")
    public Boolean autoRenew;

    /**
     * <p>The auto-renewal epoch. This parameter takes effect only when auto-renewal is enabled. Unit: months.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>By month: 1, 2, 3, 6, and 12.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("autoRenewPeriod")
    public Integer autoRenewPeriod;

    /**
     * <p>The commodity code.</p>
     * <p>&lt;props=&quot;china&quot;&gt;- ons_rmqsub_public_cn: Subscription instance</p>
     * <p>&lt;props=&quot;china&quot;&gt;- ons_rmqpost_public_cn: Pay-as-you-go instance</p>
     * <p>&lt;props=&quot;china&quot;&gt;- ons_rmqsrvlesspost_public_cn: Serverless instance</p>
     * <p>&lt;props=&quot;intl&quot;&gt;- ons_rmqpost_public_intl: Pay-as-you-go</p>
     * <p>&lt;props=&quot;intl&quot;&gt;- ons_rmqsub_public_intl: Subscription
     * &lt;props=&quot;intl&quot;&gt;- ons_rmqsrvlesspost_public_intl: Serverless instance
     * This parameter is required for Serverless instances.</p>
     * 
     * <strong>example:</strong>
     * <p>ons_ rmqpost_public_cn</p>
     */
    @NameInMap("commodityCode")
    @Deprecated
    public String commodityCode;

    /**
     * <p>The name of the instance to be created.</p>
     * <p>If you do not specify this parameter, the instance ID is used as the instance name.</p>
     * 
     * <strong>example:</strong>
     * <p>rmq-cn-72u3048uxxx</p>
     */
    @NameInMap("instanceName")
    public String instanceName;

    /**
     * <p>The network configuration information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("networkInfo")
    public CreateInstanceRequestNetworkInfo networkInfo;

    /**
     * <p>The billing method of the instance. ApsaraMQ for RocketMQ supports subscription and pay-as-you-go billing methods.</p>
     * <p>For more information, see <a href="https://help.aliyun.com/document_detail/427234.html">Billable methods</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Subscription</p>
     */
    @NameInMap("paymentType")
    public String paymentType;

    /**
     * <p>The subscription duration. This parameter takes effect only when the billing method of the instance is set to Subscription.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li><p>By month: 1, 2, 3, 4, 5, and 6.</p>
     * </li>
     * <li><p>By year: 1, 2, and 3.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("period")
    public Integer period;

    /**
     * <p>The minimum unit of the subscription duration.</p>
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("periodUnit")
    public String periodUnit;

    /**
     * <p>The specification information of the instance.</p>
     */
    @NameInMap("productInfo")
    public CreateInstanceRequestProductInfo productInfo;

    /**
     * <p>The remarks of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>This is the remark for test.</p>
     */
    @NameInMap("remark")
    public String remark;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aekzy6pist7uuna</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The primary series code of the instance. For more information about the differences between primary series, see <a href="https://help.aliyun.com/document_detail/444722.html">Product selection</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("seriesCode")
    public String seriesCode;

    /**
     * <p>The service code of the service to which the instance belongs. The service code for ApsaraMQ for RocketMQ is rmq.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rmq</p>
     */
    @NameInMap("serviceCode")
    public String serviceCode;

    /**
     * <p>The subseries code of the instance. For more information about the differences between subseries, see <a href="https://help.aliyun.com/document_detail/444722.html">Product selection</a>.</p>
     * <p>If the primary series is set to ultimate (Platinum Edition), the subseries can only be set to cluster_ha (Cluster High-availability Edition).</p>
     * <blockquote>
     * <p>Notice: After the instance is created, the subseries cannot be changed.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cluster_ha</p>
     */
    @NameInMap("subSeriesCode")
    public String subSeriesCode;

    /**
     * <p>The list of resource tags.</p>
     */
    @NameInMap("tags")
    public java.util.List<CreateInstanceRequestTags> tags;

    /**
     * <p>Ensures the idempotence of the request. The value is generated by the client and must be unique across different requests. The value can be up to 64 ASCII characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>c2c5d1274a8d4317a13bc5b0d4******</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateInstanceRequest self = new CreateInstanceRequest();
        return TeaModel.build(map, self);
    }

    public CreateInstanceRequest setAclInfo(CreateInstanceRequestAclInfo aclInfo) {
        this.aclInfo = aclInfo;
        return this;
    }
    public CreateInstanceRequestAclInfo getAclInfo() {
        return this.aclInfo;
    }

    public CreateInstanceRequest setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    public CreateInstanceRequest setAutoRenewPeriod(Integer autoRenewPeriod) {
        this.autoRenewPeriod = autoRenewPeriod;
        return this;
    }
    public Integer getAutoRenewPeriod() {
        return this.autoRenewPeriod;
    }

    @Deprecated
    public CreateInstanceRequest setCommodityCode(String commodityCode) {
        this.commodityCode = commodityCode;
        return this;
    }
    public String getCommodityCode() {
        return this.commodityCode;
    }

    public CreateInstanceRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public CreateInstanceRequest setNetworkInfo(CreateInstanceRequestNetworkInfo networkInfo) {
        this.networkInfo = networkInfo;
        return this;
    }
    public CreateInstanceRequestNetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    public CreateInstanceRequest setPaymentType(String paymentType) {
        this.paymentType = paymentType;
        return this;
    }
    public String getPaymentType() {
        return this.paymentType;
    }

    public CreateInstanceRequest setPeriod(Integer period) {
        this.period = period;
        return this;
    }
    public Integer getPeriod() {
        return this.period;
    }

    public CreateInstanceRequest setPeriodUnit(String periodUnit) {
        this.periodUnit = periodUnit;
        return this;
    }
    public String getPeriodUnit() {
        return this.periodUnit;
    }

    public CreateInstanceRequest setProductInfo(CreateInstanceRequestProductInfo productInfo) {
        this.productInfo = productInfo;
        return this;
    }
    public CreateInstanceRequestProductInfo getProductInfo() {
        return this.productInfo;
    }

    public CreateInstanceRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public CreateInstanceRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateInstanceRequest setSeriesCode(String seriesCode) {
        this.seriesCode = seriesCode;
        return this;
    }
    public String getSeriesCode() {
        return this.seriesCode;
    }

    public CreateInstanceRequest setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
        return this;
    }
    public String getServiceCode() {
        return this.serviceCode;
    }

    public CreateInstanceRequest setSubSeriesCode(String subSeriesCode) {
        this.subSeriesCode = subSeriesCode;
        return this;
    }
    public String getSubSeriesCode() {
        return this.subSeriesCode;
    }

    public CreateInstanceRequest setTags(java.util.List<CreateInstanceRequestTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<CreateInstanceRequestTags> getTags() {
        return this.tags;
    }

    public CreateInstanceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class CreateInstanceRequestAclInfo extends TeaModel {
        /**
         * <p>Specifies whether to enable password-free access for VPC connections under the intelligent identity recognition type.</p>
         * <ul>
         * <li>true: Enables password-free access.</li>
         * <li>false: Disables password-free access.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("defaultVpcAuthFree")
        public Boolean defaultVpcAuthFree;

        public static CreateInstanceRequestAclInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateInstanceRequestAclInfo self = new CreateInstanceRequestAclInfo();
            return TeaModel.build(map, self);
        }

        public CreateInstanceRequestAclInfo setDefaultVpcAuthFree(Boolean defaultVpcAuthFree) {
            this.defaultVpcAuthFree = defaultVpcAuthFree;
            return this;
        }
        public Boolean getDefaultVpcAuthFree() {
            return this.defaultVpcAuthFree;
        }

    }

    public static class CreateInstanceRequestNetworkInfoInternetInfo extends TeaModel {
        /**
         * <p>The Internet bandwidth. Unit: Mbit/s.</p>
         * <p>This parameter is required only when the Internet billing method is pay-by-bandwidth.</p>
         * <p>Valid values: 1 to 1000.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("flowOutBandwidth")
        public Integer flowOutBandwidth;

        /**
         * <p>The Internet billing method.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>uninvolved</p>
         */
        @NameInMap("flowOutType")
        public String flowOutType;

        /**
         * <p>Specifies whether to enable public network access.</p>
         * <p>By default, instances support VPC access. If public network access is enabled, ApsaraMQ for RocketMQ (MSMQ) queue charges for public network downstream bandwidth. For billing details, see <a href="https://help.aliyun.com/document_detail/427240.html">Public network access fees</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>disable</p>
         */
        @NameInMap("internetSpec")
        public String internetSpec;

        /**
         * <p>The IP address whitelist for public network access. Only public network endpoints support IP address whitelists. VPC endpoints do not support this feature.</p>
         * <ul>
         * <li>If you do not configure an IP address whitelist, all CIDR blocks are allowed to access the ApsaraMQ for RocketMQ (MSMQ) queue broker over the public network by default.</li>
         * <li>If you configure an IP address whitelist, only the IP addresses in the whitelist are allowed to access the ApsaraMQ for RocketMQ (MSMQ) queue broker over the public network.</li>
         * </ul>
         */
        @NameInMap("ipWhitelist")
        @Deprecated
        public java.util.List<String> ipWhitelist;

        public static CreateInstanceRequestNetworkInfoInternetInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateInstanceRequestNetworkInfoInternetInfo self = new CreateInstanceRequestNetworkInfoInternetInfo();
            return TeaModel.build(map, self);
        }

        public CreateInstanceRequestNetworkInfoInternetInfo setFlowOutBandwidth(Integer flowOutBandwidth) {
            this.flowOutBandwidth = flowOutBandwidth;
            return this;
        }
        public Integer getFlowOutBandwidth() {
            return this.flowOutBandwidth;
        }

        public CreateInstanceRequestNetworkInfoInternetInfo setFlowOutType(String flowOutType) {
            this.flowOutType = flowOutType;
            return this;
        }
        public String getFlowOutType() {
            return this.flowOutType;
        }

        public CreateInstanceRequestNetworkInfoInternetInfo setInternetSpec(String internetSpec) {
            this.internetSpec = internetSpec;
            return this;
        }
        public String getInternetSpec() {
            return this.internetSpec;
        }

        @Deprecated
        public CreateInstanceRequestNetworkInfoInternetInfo setIpWhitelist(java.util.List<String> ipWhitelist) {
            this.ipWhitelist = ipWhitelist;
            return this;
        }
        public java.util.List<String> getIpWhitelist() {
            return this.ipWhitelist;
        }

    }

    public static class CreateInstanceRequestNetworkInfoVpcInfoVSwitches extends TeaModel {
        /**
         * <p>The ID of the vSwitch to which the instance is associated.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-uf6gwtbn6etadpv*******</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        public static CreateInstanceRequestNetworkInfoVpcInfoVSwitches build(java.util.Map<String, ?> map) throws Exception {
            CreateInstanceRequestNetworkInfoVpcInfoVSwitches self = new CreateInstanceRequestNetworkInfoVpcInfoVSwitches();
            return TeaModel.build(map, self);
        }

        public CreateInstanceRequestNetworkInfoVpcInfoVSwitches setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

    }

    public static class CreateInstanceRequestNetworkInfoVpcInfo extends TeaModel {
        /**
         * <p>The IDs of the security groups.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp17hpmgz96tvnsdy6so</p>
         */
        @NameInMap("securityGroupIds")
        public String securityGroupIds;

        /**
         * <p>The ID of the vSwitch to which the instance is associated. If multiple vSwitches are specified, separate the IDs with vertical bars (|).</p>
         * <blockquote>
         * <p>After an ApsaraMQ for RocketMQ (MSMQ) queue instance is created, the selected vSwitch cannot be changed. To change the associated vSwitch, you must release the purchased ApsaraMQ for RocketMQ (MSMQ) queue instance and purchase a new one.</p>
         * </blockquote>
         * <p><notice>This field is deprecated. Use the vSwitches field instead.</notice></p>
         * 
         * <strong>example:</strong>
         * <p>vsw-uf6gwtbn6etadpv*******</p>
         */
        @NameInMap("vSwitchId")
        @Deprecated
        public String vSwitchId;

        /**
         * <p>The list of vSwitches.</p>
         * <blockquote>
         * <p>After an ApsaraMQ for RocketMQ (MSMQ) queue instance is created, the selected vSwitch cannot be changed. To change the associated vSwitch, you must release the purchased ApsaraMQ for RocketMQ (MSMQ) queue instance and purchase a new one.</p>
         * </blockquote>
         * <p><notice>Required field. Because the vSwitchId field is deprecated, use this field to configure the vSwitch Settings.</notice></p>
         */
        @NameInMap("vSwitches")
        public java.util.List<CreateInstanceRequestNetworkInfoVpcInfoVSwitches> vSwitches;

        /**
         * <p>The ID of the VPC to which the instance to be created is associated.</p>
         * <blockquote>
         * <p>After an ApsaraMQ for RocketMQ (MSMQ) queue instance is created, the selected VPC cannot be changed. To change the associated VPC, you must release the purchased ApsaraMQ for RocketMQ (MSMQ) queue instance and purchase a new one.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-wz9qt50xhtj9krb******</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static CreateInstanceRequestNetworkInfoVpcInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateInstanceRequestNetworkInfoVpcInfo self = new CreateInstanceRequestNetworkInfoVpcInfo();
            return TeaModel.build(map, self);
        }

        public CreateInstanceRequestNetworkInfoVpcInfo setSecurityGroupIds(String securityGroupIds) {
            this.securityGroupIds = securityGroupIds;
            return this;
        }
        public String getSecurityGroupIds() {
            return this.securityGroupIds;
        }

        @Deprecated
        public CreateInstanceRequestNetworkInfoVpcInfo setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateInstanceRequestNetworkInfoVpcInfo setVSwitches(java.util.List<CreateInstanceRequestNetworkInfoVpcInfoVSwitches> vSwitches) {
            this.vSwitches = vSwitches;
            return this;
        }
        public java.util.List<CreateInstanceRequestNetworkInfoVpcInfoVSwitches> getVSwitches() {
            return this.vSwitches;
        }

        public CreateInstanceRequestNetworkInfoVpcInfo setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateInstanceRequestNetworkInfo extends TeaModel {
        /**
         * <p>The public network configuration information.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("internetInfo")
        public CreateInstanceRequestNetworkInfoInternetInfo internetInfo;

        /**
         * <p>The VPC configuration information.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("vpcInfo")
        public CreateInstanceRequestNetworkInfoVpcInfo vpcInfo;

        public static CreateInstanceRequestNetworkInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateInstanceRequestNetworkInfo self = new CreateInstanceRequestNetworkInfo();
            return TeaModel.build(map, self);
        }

        public CreateInstanceRequestNetworkInfo setInternetInfo(CreateInstanceRequestNetworkInfoInternetInfo internetInfo) {
            this.internetInfo = internetInfo;
            return this;
        }
        public CreateInstanceRequestNetworkInfoInternetInfo getInternetInfo() {
            return this.internetInfo;
        }

        public CreateInstanceRequestNetworkInfo setVpcInfo(CreateInstanceRequestNetworkInfoVpcInfo vpcInfo) {
            this.vpcInfo = vpcInfo;
            return this;
        }
        public CreateInstanceRequestNetworkInfoVpcInfo getVpcInfo() {
            return this.vpcInfo;
        }

    }

    public static class CreateInstanceRequestProductInfo extends TeaModel {
        /**
         * <p>Specifies whether to enable the adaptive elasticity capability. A value of true indicates that the capability is enabled, and a value of false indicates that the capability is disabled.</p>
         */
        @NameInMap("adaptiveElasticity")
        public Boolean adaptiveElasticity;

        /**
         * <p>Specifies is the burstable elastic capability beyond the base specification enabled.</p>
         * <p>After you enable the burstable elastic capability, ApsaraMQ for RocketMQ allows the instance to exceed the TPS limit of the base specification within a certain range. You are charged additional fees for the burstable specification that exceeds the base specification. For more information about billing, see <a href="https://help.aliyun.com/document_detail/427237.html">Computing capability fees</a>.</p>
         * <blockquote>
         * <p>Only instances of specific specifications support the burstable elastic specification capability. For more information about the supported instances, see <a href="https://help.aliyun.com/document_detail/444715.html">Instance specifications</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("autoScaling")
        public Boolean autoScaling;

        /**
         * <p>The capacity mode.</p>
         * 
         * <strong>example:</strong>
         * <p>provisioned</p>
         */
        @NameInMap("capacityType")
        public String capacityType;

        /**
         * <p>The CPU architecture. This parameter is supported only by non-Serverless instances (subscription and pay-as-you-go instances). Among them, only Professional Edition and Platinum Edition instances support Hygon.</p>
         * 
         * <strong>example:</strong>
         * <p>general</p>
         */
        @NameInMap("chipType")
        public String chipType;

        /**
         * <p>The cross-region replication mode.</p>
         * 
         * <strong>example:</strong>
         * <p>async_cross_az</p>
         */
        @NameInMap("drReplicationMode")
        public String drReplicationMode;

        /**
         * <p>The message retention period. Unit: hours.</p>
         * <p>For more information about the valid values, see the limit value for the message retention period in Resource quotas in <a href="https://help.aliyun.com/document_detail/440347.html">Limits</a>.</p>
         * <p>The log broker in ApsaraMQ for RocketMQ is fully serverless and elastic, and you are charged based on the actual storage space used. You can control the storage capacity of messages by adjusting the message retention period. For more information, see <a href="https://help.aliyun.com/document_detail/427238.html">Storage fees</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>72</p>
         */
        @NameInMap("messageRetentionTime")
        public Integer messageRetentionTime;

        /**
         * <p>The computing specification for sending and receiving messages. For more information about the maximum TPS for sending and receiving messages, see <a href="https://help.aliyun.com/document_detail/444715.html">Instance specifications</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>rmq.s2.2xlarge</p>
         */
        @NameInMap("msgProcessSpec")
        public String msgProcessSpec;

        /**
         * <p>The provisioned capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>5000</p>
         */
        @NameInMap("provisionedCapacity")
        public Long provisionedCapacity;

        /**
         * <p>The ratio of the message sending TPS to the total message sending and receiving TPS of the instance.</p>
         * <p>For example, if the maximum message sending and receiving TPS of the instance is 1,000 messages per second and the message sending ratio is 0.8, the maximum message sending TPS is 800 messages per second, and the maximum message receiving TPS is 200 messages per second.</p>
         * <p>Valid values: 0.05 to 0.95. Default value: 0.5.</p>
         * 
         * <strong>example:</strong>
         * <p>0.5</p>
         */
        @NameInMap("sendReceiveRatio")
        public Float sendReceiveRatio;

        /**
         * <p>Specifies whether to enable storage encryption.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("storageEncryption")
        public Boolean storageEncryption;

        /**
         * <p>The storage encryption key.</p>
         * 
         * <strong>example:</strong>
         * <p>key-abcdefgh12345678ijkl</p>
         */
        @NameInMap("storageSecretKey")
        public String storageSecretKey;

        /**
         * <p>Specifies whether to enable the message trace feature. Valid values: true: enables the message trace feature. false: disables the message trace feature. This parameter takes effect only for Serverless instances. If you enable the message trace feature, you are charged for message traces. For more information about billing, see the Serverless billing documentation. For pay-as-you-go and subscription instances, this parameter does not take effect, and the message trace feature is enabled by default regardless of the parameter value.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("traceOn")
        public Boolean traceOn;

        public static CreateInstanceRequestProductInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateInstanceRequestProductInfo self = new CreateInstanceRequestProductInfo();
            return TeaModel.build(map, self);
        }

        public CreateInstanceRequestProductInfo setAdaptiveElasticity(Boolean adaptiveElasticity) {
            this.adaptiveElasticity = adaptiveElasticity;
            return this;
        }
        public Boolean getAdaptiveElasticity() {
            return this.adaptiveElasticity;
        }

        public CreateInstanceRequestProductInfo setAutoScaling(Boolean autoScaling) {
            this.autoScaling = autoScaling;
            return this;
        }
        public Boolean getAutoScaling() {
            return this.autoScaling;
        }

        public CreateInstanceRequestProductInfo setCapacityType(String capacityType) {
            this.capacityType = capacityType;
            return this;
        }
        public String getCapacityType() {
            return this.capacityType;
        }

        public CreateInstanceRequestProductInfo setChipType(String chipType) {
            this.chipType = chipType;
            return this;
        }
        public String getChipType() {
            return this.chipType;
        }

        public CreateInstanceRequestProductInfo setDrReplicationMode(String drReplicationMode) {
            this.drReplicationMode = drReplicationMode;
            return this;
        }
        public String getDrReplicationMode() {
            return this.drReplicationMode;
        }

        public CreateInstanceRequestProductInfo setMessageRetentionTime(Integer messageRetentionTime) {
            this.messageRetentionTime = messageRetentionTime;
            return this;
        }
        public Integer getMessageRetentionTime() {
            return this.messageRetentionTime;
        }

        public CreateInstanceRequestProductInfo setMsgProcessSpec(String msgProcessSpec) {
            this.msgProcessSpec = msgProcessSpec;
            return this;
        }
        public String getMsgProcessSpec() {
            return this.msgProcessSpec;
        }

        public CreateInstanceRequestProductInfo setProvisionedCapacity(Long provisionedCapacity) {
            this.provisionedCapacity = provisionedCapacity;
            return this;
        }
        public Long getProvisionedCapacity() {
            return this.provisionedCapacity;
        }

        public CreateInstanceRequestProductInfo setSendReceiveRatio(Float sendReceiveRatio) {
            this.sendReceiveRatio = sendReceiveRatio;
            return this;
        }
        public Float getSendReceiveRatio() {
            return this.sendReceiveRatio;
        }

        public CreateInstanceRequestProductInfo setStorageEncryption(Boolean storageEncryption) {
            this.storageEncryption = storageEncryption;
            return this;
        }
        public Boolean getStorageEncryption() {
            return this.storageEncryption;
        }

        public CreateInstanceRequestProductInfo setStorageSecretKey(String storageSecretKey) {
            this.storageSecretKey = storageSecretKey;
            return this;
        }
        public String getStorageSecretKey() {
            return this.storageSecretKey;
        }

        public CreateInstanceRequestProductInfo setTraceOn(Boolean traceOn) {
            this.traceOn = traceOn;
            return this;
        }
        public Boolean getTraceOn() {
            return this.traceOn;
        }

    }

    public static class CreateInstanceRequestTags extends TeaModel {
        /**
         * <p>The key of the resource tag.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxKey</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The value of the resource tag.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxValue</p>
         */
        @NameInMap("value")
        public String value;

        public static CreateInstanceRequestTags build(java.util.Map<String, ?> map) throws Exception {
            CreateInstanceRequestTags self = new CreateInstanceRequestTags();
            return TeaModel.build(map, self);
        }

        public CreateInstanceRequestTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateInstanceRequestTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
