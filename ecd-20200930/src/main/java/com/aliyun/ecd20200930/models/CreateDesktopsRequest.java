// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CreateDesktopsRequest extends TeaModel {
    /**
     * <p>The number of cloud desktops to create. Valid values: 1 to 300. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Amount")
    public Integer amount;

    /**
     * <p>The ID of the application control policy.</p>
     * 
     * <strong>example:</strong>
     * <p>bwr-245d4e0e6b7d42f5afa97eb3fbc7e488</p>
     */
    @NameInMap("AppRuleId")
    public String appRuleId;

    /**
     * <p>Specifies whether to enable automatic payment.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoPay")
    public Boolean autoPay;

    /**
     * <p>Specifies whether to enable auto-renewal. This parameter takes effect only when <code>ChargeType</code> is set to <code>PrePaid</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoRenew")
    public Boolean autoRenew;

    /**
     * <p>The ID of the cloud desktop template. If no template ID is selected, you can complete the creation by populating the required fields.</p>
     * 
     * <strong>example:</strong>
     * <p>b-je9hani001wfn****</p>
     */
    @NameInMap("BundleId")
    public String bundleId;

    /**
     * <p>The list of cloud desktop templates.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("BundleModels")
    public java.util.List<CreateDesktopsRequestBundleModels> bundleModels;

    /**
     * <blockquote>
     * <p>This field is currently not available for public use.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>PBKB1QbqEl2tslEuU6gRrLxvCFBU2M%2FVD0Eru6Oo%2FI9LTU3XQhvq3PGMWarE%2BPJdkNvCqT3blqlRSthNy4A%2BJQ%3D%3D</p>
     */
    @NameInMap("ChannelCookie")
    public String channelCookie;

    /**
     * <p>The billing method of the cloud desktop.</p>
     * 
     * <strong>example:</strong>
     * <p>PrePaid</p>
     */
    @NameInMap("ChargeType")
    public String chargeType;

    /**
     * <p>The parameters for creating a cloud desktop without a template. This parameter is invalid if the BundleId parameter is specified.</p>
     */
    @NameInMap("DesktopAttachment")
    public CreateDesktopsRequestDesktopAttachment desktopAttachment;

    /**
     * <p>The private IP address of the cloud desktop.</p>
     * 
     * <strong>example:</strong>
     * <p>10.0.0.1</p>
     */
    @NameInMap("DesktopMemberIp")
    public String desktopMemberIp;

    /**
     * <p>The name of the cloud desktop. The name must meet the following requirements:</p>
     * <ul>
     * <li>The name cannot exceed 64 characters in length.</li>
     * <li>The name must start with a letter or a Chinese character, and cannot start with <code>http://</code> or <code>https://</code>.</li>
     * <li>The name can contain Chinese characters, letters, digits, colons (:), underscores (_), periods (.), and hyphens (-).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DemoComputer01</p>
     */
    @NameInMap("DesktopName")
    public String desktopName;

    /**
     * <p>The format of the cloud desktop name.</p>
     */
    @NameInMap("DesktopNameModel")
    public CreateDesktopsRequestDesktopNameModel desktopNameModel;

    /**
     * <p>Specifies whether to automatically add a suffix to the cloud desktop name when you create multiple cloud desktops.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DesktopNameSuffix")
    public Boolean desktopNameSuffix;

    /**
     * <p>The details of the scheduled tasks for the cloud desktop. <strong>[Deprecated]</strong> This parameter is being deprecated. Use the TimerGroupId parameter instead.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("DesktopTimers")
    public java.util.List<CreateDesktopsRequestDesktopTimers> desktopTimers;

    /**
     * <blockquote>
     * <p>This parameter is not available for use.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+dir-300943****</p>
     */
    @NameInMap("DirectoryId")
    public String directoryId;

    /**
     * <p>The IDs of the authorized users to be added to the cloud desktop. You can specify 1 to 100 user IDs.</p>
     */
    @NameInMap("EndUserId")
    public java.util.List<String> endUserId;

    /**
     * <p>The extended information in JSON string format. This parameter is available only for internal customers.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("ExtendInfo")
    public String extendInfo;

    /**
     * <p>The ID of the cloud desktop pool.</p>
     * 
     * <strong>example:</strong>
     * <p>dg-boyczi8enfyc5****</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The GPU driver version of the host.</p>
     * 
     * <strong>example:</strong>
     * <p>Grid19</p>
     */
    @NameInMap("HostGpuDriverVersion")
    public String hostGpuDriverVersion;

    /**
     * <p>Custom Settings for the cloud desktop hostname. This parameter is supported only for cloud desktops that are connected to an AD office network and run the Windows operating system.</p>
     * <p>The hostname must meet the following requirements:</p>
     * <ul>
     * <li>The hostname must be 2 to 15 characters in length.</li>
     * <li>The hostname can contain letters, digits, and hyphens (-). It cannot start or end with a hyphen, contain consecutive hyphens, or contain only digits.</li>
     * </ul>
     * <p>When you create multiple cloud desktops, you can use the <code>name_prefix[begin_number,bits]name_suffix</code> format to name the cloud desktops in a unified manner. For example, if you set Hostname to ecd-[1,4]-test, the hostname of the first cloud desktop is ecd-0001-test, the hostname of the second cloud desktop is ecd-0002-test, and so on.</p>
     * <ul>
     * <li><code> name_prefix</code>: the prefix of the hostname.</li>
     * <li><code> [begin_number,bits]</code>: the sequential number in the hostname. <code>begin_number</code> is the starting number. Valid values: 0 to 999999. Default value: 0. <code>bits</code> is the number of digits. Valid values: 1 to 6. Default value: 6.</li>
     * <li><code>name_suffix</code>: the suffix of the hostname.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>testhost</p>
     */
    @NameInMap("Hostname")
    public String hostname;

    /**
     * <p>The purchase parameters for the monthly package.</p>
     */
    @NameInMap("MonthDesktopSetting")
    public CreateDesktopsRequestMonthDesktopSetting monthDesktopSetting;

    /**
     * <p>The ID of the office network.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+dir-387822****</p>
     */
    @NameInMap("OfficeSiteId")
    public String officeSiteId;

    /**
     * <p>The OU path. After this parameter is specified, the cloud desktop joins the corresponding organizational unit (OU) in Active Directory (AD).</p>
     * 
     * <strong>example:</strong>
     * <p>test.com/wuyingtest/computers</p>
     */
    @NameInMap("OuPath")
    public String ouPath;

    /**
     * <p>The subscription period of the resource. The unit is specified by <code>PeriodUnit</code>. This parameter takes effect and is required only when <code>ChargeType</code> is set to <code>PrePaid</code>.</p>
     * <ul>
     * <li><p>If <code>PeriodUnit</code> is set to <code>Month</code>, valid values of this parameter are:</p>
     * <ul>
     * <li>1</li>
     * <li>2</li>
     * <li>3</li>
     * <li>6</li>
     * </ul>
     * </li>
     * <li><p>If <code>PeriodUnit</code> is set to <code>Year</code>, valid values of this parameter are:</p>
     * <ul>
     * <li>1</li>
     * <li>2</li>
     * <li>3</li>
     * <li>4</li>
     * <li>5</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Period")
    public Integer period;

    /**
     * <p>The time unit of the subscription billing method.</p>
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("PeriodUnit")
    public String periodUnit;

    /**
     * <p>The ID of the policy.</p>
     * 
     * <strong>example:</strong>
     * <p>system-all-enabled-policy</p>
     */
    @NameInMap("PolicyGroupId")
    public String policyGroupId;

    /**
     * <p>The ID of the promotional event.</p>
     * 
     * <strong>example:</strong>
     * <p>23141</p>
     */
    @NameInMap("PromotionId")
    public String promotionId;

    /**
     * <p>The additional parameters for specific purchase types.</p>
     */
    @NameInMap("PurchaseOptions")
    public CreateDesktopsRequestPurchaseOptions purchaseOptions;

    /**
     * <p>The ID of the public network throttling rule.</p>
     * 
     * <strong>example:</strong>
     * <p>qos-52fqmg6kvyro7zu4l</p>
     */
    @NameInMap("QosRuleId")
    public String qosRuleId;

    /**
     * <p>The region ID. You can call the <a href="https://help.aliyun.com/document_detail/196646.html">DescribeRegions</a> operation to query the regions supported by WUYING Workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the user for resource ownership in the reseller pattern. This parameter is not required in the non-reseller pattern.</p>
     * 
     * <strong>example:</strong>
     * <p>1828644634819902</p>
     */
    @NameInMap("ResellerOwnerUid")
    public Long resellerOwnerUid;

    /**
     * <p>The ID of compute resource pool (rp-xxx). This parameter is optional. If this parameter is specified, the cloud desktop is created from compute resource pool, and computing resources are provided by compute resource pool without generating computing fee orders. If the ZoneId parameter is explicitly specified, it must be the same as the zone of compute resource pool.</p>
     * 
     * <strong>example:</strong>
     * <p>rp-xxx</p>
     */
    @NameInMap("ReservePoolId")
    public String reservePoolId;

    /**
     * <p>The ID of the WUYING Workspace resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-3mtuc28rx95lx****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <blockquote>
     * <p>This field is currently not available for public use.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>spn-26c1b7bcrjcI****</p>
     */
    @NameInMap("SavingPlanId")
    public String savingPlanId;

    /**
     * <p>The ID of the automatic snapshot policy for WUYING Workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>sp-28mp6my0l6zow****</p>
     */
    @NameInMap("SnapshotPolicyId")
    public String snapshotPolicyId;

    /**
     * <p>The billing method of the cloud desktop. Valid values:</p>
     * <ul>
     * <li>prePaid: subscription.</li>
     * <li>postPaid: pay-as-you-go.</li>
     * <li>monthPackage: monthly package.</li>
     * <li>jvsAgentPackage: JVS agent package.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>monthPackage</p>
     */
    @NameInMap("SubPayType")
    public String subPayType;

    /**
     * <p>The subnet ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1m*****</p>
     */
    @NameInMap("SubnetId")
    public String subnetId;

    /**
     * <p>The tags.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateDesktopsRequestTag> tag;

    /**
     * <p>The ID of the scheduled task group.</p>
     * 
     * <strong>example:</strong>
     * <p>ccg-0caoeogrk9m5****</p>
     */
    @NameInMap("TimerGroupId")
    public String timerGroupId;

    /**
     * <p>The assignment mode of the cloud desktop.</p>
     * <blockquote>
     * <p>If <code>EndUserId</code> is not specified, the created cloud desktop is not assigned to any user.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ALL</p>
     */
    @NameInMap("UserAssignMode")
    public String userAssignMode;

    /**
     * <p>The custom command script data.</p>
     */
    @NameInMap("UserCommands")
    public java.util.List<CreateDesktopsRequestUserCommands> userCommands;

    /**
     * <blockquote>
     * <p>This parameter is not available for use.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>username</p>
     */
    @NameInMap("UserName")
    public String userName;

    /**
     * <p>Specifies whether to enable cloud disk encryption.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("VolumeEncryptionEnabled")
    public Boolean volumeEncryptionEnabled;

    /**
     * <p>The ID of the Key Management Service (KMS) key used when cloud disk encryption is enabled. You can obtain the key ID by calling the <a href="https://help.aliyun.com/document_detail/28951.html">ListKeys</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>08c33a6f-4e0a-4a1b-a3fa-7ddfa1d4****</p>
     */
    @NameInMap("VolumeEncryptionKey")
    public String volumeEncryptionKey;

    /**
     * <blockquote>
     * <p>This parameter is not available for use.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>vpc-uf6w8u60n8xbkg5el****</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static CreateDesktopsRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDesktopsRequest self = new CreateDesktopsRequest();
        return TeaModel.build(map, self);
    }

    public CreateDesktopsRequest setAmount(Integer amount) {
        this.amount = amount;
        return this;
    }
    public Integer getAmount() {
        return this.amount;
    }

    public CreateDesktopsRequest setAppRuleId(String appRuleId) {
        this.appRuleId = appRuleId;
        return this;
    }
    public String getAppRuleId() {
        return this.appRuleId;
    }

    public CreateDesktopsRequest setAutoPay(Boolean autoPay) {
        this.autoPay = autoPay;
        return this;
    }
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    public CreateDesktopsRequest setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    public CreateDesktopsRequest setBundleId(String bundleId) {
        this.bundleId = bundleId;
        return this;
    }
    public String getBundleId() {
        return this.bundleId;
    }

    public CreateDesktopsRequest setBundleModels(java.util.List<CreateDesktopsRequestBundleModels> bundleModels) {
        this.bundleModels = bundleModels;
        return this;
    }
    public java.util.List<CreateDesktopsRequestBundleModels> getBundleModels() {
        return this.bundleModels;
    }

    public CreateDesktopsRequest setChannelCookie(String channelCookie) {
        this.channelCookie = channelCookie;
        return this;
    }
    public String getChannelCookie() {
        return this.channelCookie;
    }

    public CreateDesktopsRequest setChargeType(String chargeType) {
        this.chargeType = chargeType;
        return this;
    }
    public String getChargeType() {
        return this.chargeType;
    }

    public CreateDesktopsRequest setDesktopAttachment(CreateDesktopsRequestDesktopAttachment desktopAttachment) {
        this.desktopAttachment = desktopAttachment;
        return this;
    }
    public CreateDesktopsRequestDesktopAttachment getDesktopAttachment() {
        return this.desktopAttachment;
    }

    public CreateDesktopsRequest setDesktopMemberIp(String desktopMemberIp) {
        this.desktopMemberIp = desktopMemberIp;
        return this;
    }
    public String getDesktopMemberIp() {
        return this.desktopMemberIp;
    }

    public CreateDesktopsRequest setDesktopName(String desktopName) {
        this.desktopName = desktopName;
        return this;
    }
    public String getDesktopName() {
        return this.desktopName;
    }

    public CreateDesktopsRequest setDesktopNameModel(CreateDesktopsRequestDesktopNameModel desktopNameModel) {
        this.desktopNameModel = desktopNameModel;
        return this;
    }
    public CreateDesktopsRequestDesktopNameModel getDesktopNameModel() {
        return this.desktopNameModel;
    }

    public CreateDesktopsRequest setDesktopNameSuffix(Boolean desktopNameSuffix) {
        this.desktopNameSuffix = desktopNameSuffix;
        return this;
    }
    public Boolean getDesktopNameSuffix() {
        return this.desktopNameSuffix;
    }

    public CreateDesktopsRequest setDesktopTimers(java.util.List<CreateDesktopsRequestDesktopTimers> desktopTimers) {
        this.desktopTimers = desktopTimers;
        return this;
    }
    public java.util.List<CreateDesktopsRequestDesktopTimers> getDesktopTimers() {
        return this.desktopTimers;
    }

    public CreateDesktopsRequest setDirectoryId(String directoryId) {
        this.directoryId = directoryId;
        return this;
    }
    public String getDirectoryId() {
        return this.directoryId;
    }

    public CreateDesktopsRequest setEndUserId(java.util.List<String> endUserId) {
        this.endUserId = endUserId;
        return this;
    }
    public java.util.List<String> getEndUserId() {
        return this.endUserId;
    }

    public CreateDesktopsRequest setExtendInfo(String extendInfo) {
        this.extendInfo = extendInfo;
        return this;
    }
    public String getExtendInfo() {
        return this.extendInfo;
    }

    public CreateDesktopsRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public CreateDesktopsRequest setHostGpuDriverVersion(String hostGpuDriverVersion) {
        this.hostGpuDriverVersion = hostGpuDriverVersion;
        return this;
    }
    public String getHostGpuDriverVersion() {
        return this.hostGpuDriverVersion;
    }

    public CreateDesktopsRequest setHostname(String hostname) {
        this.hostname = hostname;
        return this;
    }
    public String getHostname() {
        return this.hostname;
    }

    public CreateDesktopsRequest setMonthDesktopSetting(CreateDesktopsRequestMonthDesktopSetting monthDesktopSetting) {
        this.monthDesktopSetting = monthDesktopSetting;
        return this;
    }
    public CreateDesktopsRequestMonthDesktopSetting getMonthDesktopSetting() {
        return this.monthDesktopSetting;
    }

    public CreateDesktopsRequest setOfficeSiteId(String officeSiteId) {
        this.officeSiteId = officeSiteId;
        return this;
    }
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    public CreateDesktopsRequest setOuPath(String ouPath) {
        this.ouPath = ouPath;
        return this;
    }
    public String getOuPath() {
        return this.ouPath;
    }

    public CreateDesktopsRequest setPeriod(Integer period) {
        this.period = period;
        return this;
    }
    public Integer getPeriod() {
        return this.period;
    }

    public CreateDesktopsRequest setPeriodUnit(String periodUnit) {
        this.periodUnit = periodUnit;
        return this;
    }
    public String getPeriodUnit() {
        return this.periodUnit;
    }

    public CreateDesktopsRequest setPolicyGroupId(String policyGroupId) {
        this.policyGroupId = policyGroupId;
        return this;
    }
    public String getPolicyGroupId() {
        return this.policyGroupId;
    }

    public CreateDesktopsRequest setPromotionId(String promotionId) {
        this.promotionId = promotionId;
        return this;
    }
    public String getPromotionId() {
        return this.promotionId;
    }

    public CreateDesktopsRequest setPurchaseOptions(CreateDesktopsRequestPurchaseOptions purchaseOptions) {
        this.purchaseOptions = purchaseOptions;
        return this;
    }
    public CreateDesktopsRequestPurchaseOptions getPurchaseOptions() {
        return this.purchaseOptions;
    }

    public CreateDesktopsRequest setQosRuleId(String qosRuleId) {
        this.qosRuleId = qosRuleId;
        return this;
    }
    public String getQosRuleId() {
        return this.qosRuleId;
    }

    public CreateDesktopsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateDesktopsRequest setResellerOwnerUid(Long resellerOwnerUid) {
        this.resellerOwnerUid = resellerOwnerUid;
        return this;
    }
    public Long getResellerOwnerUid() {
        return this.resellerOwnerUid;
    }

    public CreateDesktopsRequest setReservePoolId(String reservePoolId) {
        this.reservePoolId = reservePoolId;
        return this;
    }
    public String getReservePoolId() {
        return this.reservePoolId;
    }

    public CreateDesktopsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateDesktopsRequest setSavingPlanId(String savingPlanId) {
        this.savingPlanId = savingPlanId;
        return this;
    }
    public String getSavingPlanId() {
        return this.savingPlanId;
    }

    public CreateDesktopsRequest setSnapshotPolicyId(String snapshotPolicyId) {
        this.snapshotPolicyId = snapshotPolicyId;
        return this;
    }
    public String getSnapshotPolicyId() {
        return this.snapshotPolicyId;
    }

    public CreateDesktopsRequest setSubPayType(String subPayType) {
        this.subPayType = subPayType;
        return this;
    }
    public String getSubPayType() {
        return this.subPayType;
    }

    public CreateDesktopsRequest setSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }
    public String getSubnetId() {
        return this.subnetId;
    }

    public CreateDesktopsRequest setTag(java.util.List<CreateDesktopsRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateDesktopsRequestTag> getTag() {
        return this.tag;
    }

    public CreateDesktopsRequest setTimerGroupId(String timerGroupId) {
        this.timerGroupId = timerGroupId;
        return this;
    }
    public String getTimerGroupId() {
        return this.timerGroupId;
    }

    public CreateDesktopsRequest setUserAssignMode(String userAssignMode) {
        this.userAssignMode = userAssignMode;
        return this;
    }
    public String getUserAssignMode() {
        return this.userAssignMode;
    }

    public CreateDesktopsRequest setUserCommands(java.util.List<CreateDesktopsRequestUserCommands> userCommands) {
        this.userCommands = userCommands;
        return this;
    }
    public java.util.List<CreateDesktopsRequestUserCommands> getUserCommands() {
        return this.userCommands;
    }

    public CreateDesktopsRequest setUserName(String userName) {
        this.userName = userName;
        return this;
    }
    public String getUserName() {
        return this.userName;
    }

    public CreateDesktopsRequest setVolumeEncryptionEnabled(Boolean volumeEncryptionEnabled) {
        this.volumeEncryptionEnabled = volumeEncryptionEnabled;
        return this;
    }
    public Boolean getVolumeEncryptionEnabled() {
        return this.volumeEncryptionEnabled;
    }

    public CreateDesktopsRequest setVolumeEncryptionKey(String volumeEncryptionKey) {
        this.volumeEncryptionKey = volumeEncryptionKey;
        return this;
    }
    public String getVolumeEncryptionKey() {
        return this.volumeEncryptionKey;
    }

    public CreateDesktopsRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public static class CreateDesktopsRequestBundleModels extends TeaModel {
        /**
         * <p>The number of cloud desktops to create. Valid values: 1 to 300. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Amount")
        public Integer amount;

        /**
         * <p>The ID of the cloud desktop template.</p>
         * 
         * <strong>example:</strong>
         * <p>b-je9hani001wfn****</p>
         */
        @NameInMap("BundleId")
        public String bundleId;

        /**
         * <p>The name of the cloud desktop. The name must meet the following requirements:</p>
         * <ul>
         * <li>The name cannot exceed 64 characters in length.</li>
         * <li>The name must start with a letter or a Chinese character, and cannot start with <code>http://</code> or <code>https://</code>.</li>
         * <li>The name can contain Chinese characters, letters, digits, colons (:), underscores (_), periods (.), and hyphens (-).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DemoComputer02</p>
         */
        @NameInMap("DesktopName")
        public String desktopName;

        /**
         * <p>The list of users to whom the cloud desktop is assigned.</p>
         */
        @NameInMap("EndUserIds")
        public java.util.List<String> endUserIds;

        /**
         * <p>Custom Settings for the cloud desktop hostname. This parameter is supported only for cloud desktops that are connected to an AD office network and run the Windows operating system.</p>
         * <p>The hostname must meet the following requirements:</p>
         * <ul>
         * <li>The hostname must be 2 to 15 characters in length.</li>
         * <li>The hostname can contain letters, digits, and hyphens (-). It cannot start or end with a hyphen, contain consecutive hyphens, or contain only digits.</li>
         * </ul>
         * <p>When you create multiple cloud desktops, you can use the <code>name_prefix[begin_number,bits]name_suffix</code> format to name the cloud desktops in a unified manner. For example, if you set Hostname to ecd-[1,4]-test, the hostname of the first cloud desktop is ecd-0001-test, the hostname of the second cloud desktop is ecd-0002-test, and so on.</p>
         * <ul>
         * <li><code> name_prefix</code>: the prefix of the hostname.</li>
         * <li><code> [begin_number,bits]</code>: the sequential number in the hostname. <code>begin_number</code> is the starting number. Valid values: 0 to 999999. Default value: 0. <code>bits</code> is the number of digits. Valid values: 1 to 6. Default value: 6.</li>
         * <li><code>name_suffix</code>: the suffix of the hostname.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>testhost</p>
         */
        @NameInMap("Hostname")
        public String hostname;

        /**
         * <p>Specifies whether to enable cloud disk encryption.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("VolumeEncryptionEnabled")
        public Boolean volumeEncryptionEnabled;

        /**
         * <p>The ID of the Key Management Service (KMS) key used when cloud disk encryption is enabled. You can obtain the key ID by calling the <a href="https://help.aliyun.com/document_detail/28951.html">ListKeys</a> operation.</p>
         * 
         * <strong>example:</strong>
         * <p>08c33a6f-4e0a-4a1b-a3fa-7ddfa1d4****</p>
         */
        @NameInMap("VolumeEncryptionKey")
        public String volumeEncryptionKey;

        public static CreateDesktopsRequestBundleModels build(java.util.Map<String, ?> map) throws Exception {
            CreateDesktopsRequestBundleModels self = new CreateDesktopsRequestBundleModels();
            return TeaModel.build(map, self);
        }

        public CreateDesktopsRequestBundleModels setAmount(Integer amount) {
            this.amount = amount;
            return this;
        }
        public Integer getAmount() {
            return this.amount;
        }

        public CreateDesktopsRequestBundleModels setBundleId(String bundleId) {
            this.bundleId = bundleId;
            return this;
        }
        public String getBundleId() {
            return this.bundleId;
        }

        public CreateDesktopsRequestBundleModels setDesktopName(String desktopName) {
            this.desktopName = desktopName;
            return this;
        }
        public String getDesktopName() {
            return this.desktopName;
        }

        public CreateDesktopsRequestBundleModels setEndUserIds(java.util.List<String> endUserIds) {
            this.endUserIds = endUserIds;
            return this;
        }
        public java.util.List<String> getEndUserIds() {
            return this.endUserIds;
        }

        public CreateDesktopsRequestBundleModels setHostname(String hostname) {
            this.hostname = hostname;
            return this;
        }
        public String getHostname() {
            return this.hostname;
        }

        public CreateDesktopsRequestBundleModels setVolumeEncryptionEnabled(Boolean volumeEncryptionEnabled) {
            this.volumeEncryptionEnabled = volumeEncryptionEnabled;
            return this;
        }
        public Boolean getVolumeEncryptionEnabled() {
            return this.volumeEncryptionEnabled;
        }

        public CreateDesktopsRequestBundleModels setVolumeEncryptionKey(String volumeEncryptionKey) {
            this.volumeEncryptionKey = volumeEncryptionKey;
            return this;
        }
        public String getVolumeEncryptionKey() {
            return this.volumeEncryptionKey;
        }

    }

    public static class CreateDesktopsRequestDesktopAttachment extends TeaModel {
        /**
         * <p>The category of the data cloud disk. The system cloud disk and data cloud disk must be of the same category. Valid values:</p>
         * <ul>
         * <li>cloud_auto: standard SSD.</li>
         * <li>cloud_essd: ESSD cloud disk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cloud_auto</p>
         */
        @NameInMap("DataDiskCategory")
        public String dataDiskCategory;

        /**
         * <p>The performance level of the ESSD cloud disk. This parameter is required if the disk category is ESSD. Valid values:</p>
         * <ul>
         * <li>PL0</li>
         * <li>PL1</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        @NameInMap("DataDiskPerLevel")
        public String dataDiskPerLevel;

        /**
         * <p>The size of the user disk. Valid values: 40 to 2040, in increments of 10 GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("DataDiskSize")
        public Integer dataDiskSize;

        /**
         * <p>The default language. Valid values:</p>
         * <ul>
         * <li>zh-CN</li>
         * <li>zh-HK</li>
         * <li>en-US</li>
         * <li>ja-JP</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        @NameInMap("DefaultLanguage")
        public String defaultLanguage;

        /**
         * <p>The specifications of the cloud desktop. You can call the <a href="https://help.aliyun.com/document_detail/188882.html">DescribeDesktopTypes</a> operation to query the supported specification IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>eds.enterprise_office.8c16g</p>
         */
        @NameInMap("DesktopType")
        public String desktopType;

        /**
         * <p>The ID of the image.</p>
         * 
         * <strong>example:</strong>
         * <p>m-39ddhdb0ggzjx*****</p>
         */
        @NameInMap("ImageId")
        public String imageId;

        /**
         * <p>The category of the system cloud disk. The system cloud disk and data cloud disk must be of the same category. Valid values:</p>
         * <ul>
         * <li>cloud_auto: standard SSD.</li>
         * <li>cloud_essd: ESSD cloud disk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cloud_auto</p>
         */
        @NameInMap("SystemDiskCategory")
        public String systemDiskCategory;

        /**
         * <p>The performance level of the ESSD cloud disk. This parameter is required if the disk category is ESSD. Valid values:</p>
         * <ul>
         * <li>PL0</li>
         * <li>PL1</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        @NameInMap("SystemDiskPerLevel")
        public String systemDiskPerLevel;

        /**
         * <p>The size of the system cloud disk. Valid values: 40 to 2040, in increments of 10 GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("SystemDiskSize")
        public Integer systemDiskSize;

        public static CreateDesktopsRequestDesktopAttachment build(java.util.Map<String, ?> map) throws Exception {
            CreateDesktopsRequestDesktopAttachment self = new CreateDesktopsRequestDesktopAttachment();
            return TeaModel.build(map, self);
        }

        public CreateDesktopsRequestDesktopAttachment setDataDiskCategory(String dataDiskCategory) {
            this.dataDiskCategory = dataDiskCategory;
            return this;
        }
        public String getDataDiskCategory() {
            return this.dataDiskCategory;
        }

        public CreateDesktopsRequestDesktopAttachment setDataDiskPerLevel(String dataDiskPerLevel) {
            this.dataDiskPerLevel = dataDiskPerLevel;
            return this;
        }
        public String getDataDiskPerLevel() {
            return this.dataDiskPerLevel;
        }

        public CreateDesktopsRequestDesktopAttachment setDataDiskSize(Integer dataDiskSize) {
            this.dataDiskSize = dataDiskSize;
            return this;
        }
        public Integer getDataDiskSize() {
            return this.dataDiskSize;
        }

        public CreateDesktopsRequestDesktopAttachment setDefaultLanguage(String defaultLanguage) {
            this.defaultLanguage = defaultLanguage;
            return this;
        }
        public String getDefaultLanguage() {
            return this.defaultLanguage;
        }

        public CreateDesktopsRequestDesktopAttachment setDesktopType(String desktopType) {
            this.desktopType = desktopType;
            return this;
        }
        public String getDesktopType() {
            return this.desktopType;
        }

        public CreateDesktopsRequestDesktopAttachment setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public CreateDesktopsRequestDesktopAttachment setSystemDiskCategory(String systemDiskCategory) {
            this.systemDiskCategory = systemDiskCategory;
            return this;
        }
        public String getSystemDiskCategory() {
            return this.systemDiskCategory;
        }

        public CreateDesktopsRequestDesktopAttachment setSystemDiskPerLevel(String systemDiskPerLevel) {
            this.systemDiskPerLevel = systemDiskPerLevel;
            return this;
        }
        public String getSystemDiskPerLevel() {
            return this.systemDiskPerLevel;
        }

        public CreateDesktopsRequestDesktopAttachment setSystemDiskSize(Integer systemDiskSize) {
            this.systemDiskSize = systemDiskSize;
            return this;
        }
        public Integer getSystemDiskSize() {
            return this.systemDiskSize;
        }

    }

    public static class CreateDesktopsRequestDesktopNameModel extends TeaModel {
        /**
         * <p>Specifies whether to automatically add a suffix to the cloud desktop name when you create multiple cloud desktops. Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DesktopNameIsSuffix")
        public Boolean desktopNameIsSuffix;

        public static CreateDesktopsRequestDesktopNameModel build(java.util.Map<String, ?> map) throws Exception {
            CreateDesktopsRequestDesktopNameModel self = new CreateDesktopsRequestDesktopNameModel();
            return TeaModel.build(map, self);
        }

        public CreateDesktopsRequestDesktopNameModel setDesktopNameIsSuffix(Boolean desktopNameIsSuffix) {
            this.desktopNameIsSuffix = desktopNameIsSuffix;
            return this;
        }
        public Boolean getDesktopNameIsSuffix() {
            return this.desktopNameIsSuffix;
        }

    }

    public static class CreateDesktopsRequestDesktopTimers extends TeaModel {
        /**
         * <p>Specifies whether to allow end users to configure scheduled tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("AllowClientSetting")
        public Boolean allowClientSetting;

        /**
         * <p>The cron expression of the scheduled node.</p>
         * <blockquote>
         * <p>Notice: You must specify the time in UTC. For example, to schedule a node at 00:00:00 UTC+8 every day, specify 0 0 16 ? * 1,2,3,4,5,6,7.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0 40 7 ? * 1,2,3,4,5,6,7</p>
         */
        @NameInMap("CronExpression")
        public String cronExpression;

        /**
         * <p>Specifies whether to forcibly execute the task.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Enforce")
        public Boolean enforce;

        /**
         * <p>The time interval, in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Interval")
        public Integer interval;

        /**
         * <p>The operation type of the scheduled task. Currently, only disconnect scheduled tasks are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>Shutdown</p>
         */
        @NameInMap("OperationType")
        public String operationType;

        /**
         * <p>The reset type of the cloud desktop.</p>
         * 
         * <strong>example:</strong>
         * <p>RESET_TYPE_SYSTEM</p>
         */
        @NameInMap("ResetType")
        public String resetType;

        /**
         * <p>The type of the scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>NoOperationReboot</p>
         */
        @NameInMap("TimerType")
        public String timerType;

        public static CreateDesktopsRequestDesktopTimers build(java.util.Map<String, ?> map) throws Exception {
            CreateDesktopsRequestDesktopTimers self = new CreateDesktopsRequestDesktopTimers();
            return TeaModel.build(map, self);
        }

        public CreateDesktopsRequestDesktopTimers setAllowClientSetting(Boolean allowClientSetting) {
            this.allowClientSetting = allowClientSetting;
            return this;
        }
        public Boolean getAllowClientSetting() {
            return this.allowClientSetting;
        }

        public CreateDesktopsRequestDesktopTimers setCronExpression(String cronExpression) {
            this.cronExpression = cronExpression;
            return this;
        }
        public String getCronExpression() {
            return this.cronExpression;
        }

        public CreateDesktopsRequestDesktopTimers setEnforce(Boolean enforce) {
            this.enforce = enforce;
            return this;
        }
        public Boolean getEnforce() {
            return this.enforce;
        }

        public CreateDesktopsRequestDesktopTimers setInterval(Integer interval) {
            this.interval = interval;
            return this;
        }
        public Integer getInterval() {
            return this.interval;
        }

        public CreateDesktopsRequestDesktopTimers setOperationType(String operationType) {
            this.operationType = operationType;
            return this;
        }
        public String getOperationType() {
            return this.operationType;
        }

        public CreateDesktopsRequestDesktopTimers setResetType(String resetType) {
            this.resetType = resetType;
            return this;
        }
        public String getResetType() {
            return this.resetType;
        }

        public CreateDesktopsRequestDesktopTimers setTimerType(String timerType) {
            this.timerType = timerType;
            return this;
        }
        public String getTimerType() {
            return this.timerType;
        }

    }

    public static class CreateDesktopsRequestMonthDesktopSetting extends TeaModel {
        /**
         * <blockquote>
         * <p>This field is currently not available for public use.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("BuyerId")
        public Long buyerId;

        /**
         * <blockquote>
         * <p>This field is currently not available for public use.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("DesktopId")
        public String desktopId;

        /**
         * <p>The package option selected when purchasing the monthly package. Valid values: 120, 250, and 360.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("UseDuration")
        public Integer useDuration;

        public static CreateDesktopsRequestMonthDesktopSetting build(java.util.Map<String, ?> map) throws Exception {
            CreateDesktopsRequestMonthDesktopSetting self = new CreateDesktopsRequestMonthDesktopSetting();
            return TeaModel.build(map, self);
        }

        public CreateDesktopsRequestMonthDesktopSetting setBuyerId(Long buyerId) {
            this.buyerId = buyerId;
            return this;
        }
        public Long getBuyerId() {
            return this.buyerId;
        }

        public CreateDesktopsRequestMonthDesktopSetting setDesktopId(String desktopId) {
            this.desktopId = desktopId;
            return this;
        }
        public String getDesktopId() {
            return this.desktopId;
        }

        public CreateDesktopsRequestMonthDesktopSetting setUseDuration(Integer useDuration) {
            this.useDuration = useDuration;
            return this;
        }
        public Integer getUseDuration() {
            return this.useDuration;
        }

    }

    public static class CreateDesktopsRequestPurchaseOptions extends TeaModel {
        /**
         * <p>The quota of the WUYING Workspace credit package.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("CreditPackageAmountSpec")
        public Integer creditPackageAmountSpec;

        /**
         * <p>The duration of the WUYING Workspace credit package.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CreditPackagePeriod")
        public Integer creditPackagePeriod;

        /**
         * <p>The unit of the credit package duration.</p>
         * 
         * <strong>example:</strong>
         * <p>Month</p>
         */
        @NameInMap("CreditPackagePeriodUnit")
        public String creditPackagePeriodUnit;

        /**
         * <p>The monthly credit package used to select a credit plan when purchasing agent resources. Valid values: 200, 1600, and 4000.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("MonthlyCredits")
        public Integer monthlyCredits;

        public static CreateDesktopsRequestPurchaseOptions build(java.util.Map<String, ?> map) throws Exception {
            CreateDesktopsRequestPurchaseOptions self = new CreateDesktopsRequestPurchaseOptions();
            return TeaModel.build(map, self);
        }

        public CreateDesktopsRequestPurchaseOptions setCreditPackageAmountSpec(Integer creditPackageAmountSpec) {
            this.creditPackageAmountSpec = creditPackageAmountSpec;
            return this;
        }
        public Integer getCreditPackageAmountSpec() {
            return this.creditPackageAmountSpec;
        }

        public CreateDesktopsRequestPurchaseOptions setCreditPackagePeriod(Integer creditPackagePeriod) {
            this.creditPackagePeriod = creditPackagePeriod;
            return this;
        }
        public Integer getCreditPackagePeriod() {
            return this.creditPackagePeriod;
        }

        public CreateDesktopsRequestPurchaseOptions setCreditPackagePeriodUnit(String creditPackagePeriodUnit) {
            this.creditPackagePeriodUnit = creditPackagePeriodUnit;
            return this;
        }
        public String getCreditPackagePeriodUnit() {
            return this.creditPackagePeriodUnit;
        }

        public CreateDesktopsRequestPurchaseOptions setMonthlyCredits(Integer monthlyCredits) {
            this.monthlyCredits = monthlyCredits;
            return this;
        }
        public Integer getMonthlyCredits() {
            return this.monthlyCredits;
        }

    }

    public static class CreateDesktopsRequestTag extends TeaModel {
        /**
         * <p>The tag key. You can specify 1 to 20 tag keys.</p>
         * 
         * <strong>example:</strong>
         * <p>TestKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value. You can specify 1 to 20 tag values.</p>
         * 
         * <strong>example:</strong>
         * <p>TestValue</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateDesktopsRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateDesktopsRequestTag self = new CreateDesktopsRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateDesktopsRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateDesktopsRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateDesktopsRequestUserCommands extends TeaModel {
        /**
         * <p>The command content.</p>
         * 
         * <strong>example:</strong>
         * <p>bmV3LWl0ZW0gZDpcdGVzdF91c2VyX2NvbW1hbmRzLnR4dCAtdHlwZSBm****</p>
         */
        @NameInMap("Content")
        public String content;

        /**
         * <p>The encoding method of the command content.</p>
         * 
         * <strong>example:</strong>
         * <p>Base64</p>
         */
        @NameInMap("ContentEncoding")
        public String contentEncoding;

        /**
         * <p>The language type of the command.</p>
         * 
         * <strong>example:</strong>
         * <p>RunPowerShellScript</p>
         */
        @NameInMap("ContentType")
        public String contentType;

        public static CreateDesktopsRequestUserCommands build(java.util.Map<String, ?> map) throws Exception {
            CreateDesktopsRequestUserCommands self = new CreateDesktopsRequestUserCommands();
            return TeaModel.build(map, self);
        }

        public CreateDesktopsRequestUserCommands setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public CreateDesktopsRequestUserCommands setContentEncoding(String contentEncoding) {
            this.contentEncoding = contentEncoding;
            return this;
        }
        public String getContentEncoding() {
            return this.contentEncoding;
        }

        public CreateDesktopsRequestUserCommands setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

    }

}
