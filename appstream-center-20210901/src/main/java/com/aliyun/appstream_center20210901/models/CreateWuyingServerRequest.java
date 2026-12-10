// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class CreateWuyingServerRequest extends TeaModel {
    /**
     * <p>The number of workstations to create. Default value: <code>1</code>. Valid values: 1 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Amount")
    public Integer amount;

    /**
     * <p>Specifies whether to enable automatic payment. Default value: <code>false</code>.</p>
     * <ul>
     * <li><code>true</code>: attempts to automatically pay when the order is placed.</li>
     * <li><code>false</code>: requires manual payment after the order is created.</li>
     * </ul>
     * <p>A returned workstation ID does not indicate that the resource has been created. You must still confirm that the order payment is completed and query the workstation status.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoPay")
    public Boolean autoPay;

    /**
     * <p>Specifies whether to enable auto-renewal. Default value: <code>false</code>.</p>
     * <ul>
     * <li><code>true</code>: enables auto-renewal.</li>
     * <li><code>false</code>: disables auto-renewal.</li>
     * </ul>
     * <p>Whether this parameter can be configured depends on the sales rules of the selected billing method.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoRenew")
    public Boolean autoRenew;

    /**
     * <p>The bandwidth. Unit: Mbit/s. If this parameter is specified, the value must be greater than 0 and cannot exceed 1000.</p>
     * <p>This parameter is required when <code>NetworkStrategyType</code> is set to <code>DirectIp</code>. The value must also meet the actual available configurations of the target region and office network.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Bandwidth")
    public Integer bandwidth;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BizRegionId")
    public String bizRegionId;

    /**
     * <p>The billing method. <strong>This parameter is required.</strong> If this parameter is not specified or an unrecognized value is specified, <code>InvalidParameter.chargeType</code> is returned.</p>
     * <ul>
     * <li><code>PrePaid</code>: subscription. You must specify both <code>Period</code> and <code>PeriodUnit</code>, and use the matching <code>SubPayType=prePaid</code>.</li>
     * <li><code>PostPaid</code>: pay-as-you-go. The sub-billing method and specification must support the corresponding sales method.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PrePaid</p>
     */
    @NameInMap("ChargeType")
    public String chargeType;

    /**
     * <p>The list of data cloud disks. This parameter is optional. You can configure up to 16 data cloud disks, and the number cannot exceed the maximum number supported by the selected workstation specification. The data cloud disk types and performance levels in the same request must be the same. The capacity of each data cloud disk is verified separately.</p>
     */
    @NameInMap("DataDisk")
    public java.util.List<CreateWuyingServerRequestDataDisk> dataDisk;

    /**
     * <p>Specifies whether to enable the dedicated eRDMA NIC.</p>
     * <ul>
     * <li><code>true</code>: enabled.</li>
     * <li><code>false</code>: disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ErdmaEnabled")
    public Boolean erdmaEnabled;

    /**
     * <p>The configuration version of the GPU driver, such as grid19.</p>
     * 
     * <strong>example:</strong>
     * <p>grid19</p>
     */
    @NameInMap("GpuDriverVersion")
    public String gpuDriverVersion;

    /**
     * <p>The hostname. The limits are as follows:</p>
     * <ul>
     * <li><p>The hostname cannot start or end with a period (.) or a hyphen (-). Consecutive periods or hyphens are not allowed.</p>
     * </li>
     * <li><p>Windows workstation: The hostname must be 2 to 15 characters in length. Periods (.) are not supported. Consecutive hyphens are not allowed. The hostname cannot contain only digits. It can contain uppercase and lowercase letters, digits, and hyphens (-).</p>
     * </li>
     * <li><p>Linux workstation:</p>
     * <ul>
     * <li><p>The hostname must be 2 to 64 characters in length. Multiple periods (.) are supported. The string between two periods is a segment, and each segment can contain uppercase and lowercase letters, digits, and hyphens (-).</p>
     * </li>
     * <li><p>You can use the <code>${instance_id}</code> placeholder to write the instance ID into the <code>HostName</code> parameter. For example, if <code>HostName</code> is set to <code>k8s-${instance_id}</code> and the created ECS instance ID is <code>i-123abc****</code>, the hostname of the instance is <code>k8s-i-123abc****</code>.</p>
     * </li>
     * </ul>
     * </li>
     * <li><p>When you create multiple workstation instances at a time, you can use the <code>name_prefix[begin_number,bits]name_suffix</code> naming format to uniformly name the workstations. For example, if <code>HostName</code> is set to <code>ecd-[1,4]-test</code>, the hostname of the first workstation is <code>ecd-0001-test</code>, the hostname of the second workstation is <code>ecd-0002-test</code>, and so on.</p>
     * <ul>
     * <li><p><code>name_prefix</code>: the prefix of the hostname.</p>
     * </li>
     * <li><p><code>[begin_number,bits]</code>: the sequential number in the hostname.</p>
     * <ul>
     * <li><p><code>begin_number</code>: the starting number. Valid values: 0 to 999999. Default value: 0. If the specified value is invalid, it is set to 0.</p>
     * </li>
     * <li><p><code>bits</code>: the number of digits. Valid values: 1 to 6. Default value: 6. If the specified value is invalid, it is set to 6.</p>
     * </li>
     * </ul>
     * </li>
     * <li><p><code>name_suffix</code>: the suffix of the hostname.</p>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>testhost</p>
     */
    @NameInMap("HostName")
    public String hostName;

    /**
     * <p>The idempotence token that ensures the uniqueness of the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>6a1b8c3d</p>
     */
    @NameInMap("IdempotenceToken")
    public String idempotenceToken;

    /**
     * <p>The ID of the workstation image. <strong>This parameter is required when you create a workstation by calling this operation.</strong> If this parameter is not specified, <code>InvalidParameter.imageId</code> is returned.</p>
     * <p>You can call <a href="~~ListImage~~">ListImage</a> to obtain the image ID applicable to the target workstation.</p>
     * 
     * <strong>example:</strong>
     * <p>img-bp13mu****</p>
     */
    @NameInMap("ImageId")
    public String imageId;

    /**
     * <p>The maximum bid for a preemptible workstation. This parameter is required when <code>ChargeType</code> is set to <code>PostPaid</code> and <code>SubPayType</code> is set to <code>spot</code>. If this parameter is not specified, <code>InvalidParameter.maxPrice</code> is returned. The final availability depends on the preemptible sales rules of the target specification.</p>
     * 
     * <strong>example:</strong>
     * <p>0.05</p>
     */
    @NameInMap("MaxPrice")
    public Float maxPrice;

    /**
     * <p>The model configuration of the model workstation. This parameter is required when <code>ProductType</code> is set to <code>WuyingModelServer</code>. It includes the model identifier, access method, and runtime configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ModelId&quot;:&quot;demo-model&quot;,&quot;ModelAccessMethod&quot;:&quot;Lan&quot;,&quot;ServerRunConfig&quot;:{&quot;SettingMode&quot;:&quot;Basic&quot;,&quot;MaxModelLen&quot;:16384,&quot;MaxNumSeqs&quot;:4}}</p>
     */
    @NameInMap("ModelConfig")
    public CreateWuyingServerRequestModelConfig modelConfig;

    /**
     * <p>The network policy type (invitational preview).</p>
     * 
     * <strong>example:</strong>
     * <p>DirectIp</p>
     */
    @NameInMap("NetworkStrategyType")
    public String networkStrategyType;

    /**
     * <p>The ID of the office network. To specify an office network, specify the ID of an available office network for the current account in the target region.</p>
     * <p>If this parameter is not specified, the service attempts to reuse a valid office network configured for the current account in the region. If no reusable network is available, a default office network is created. If this process fails, the workstation creation fails.</p>
     * <p>The office network ID is different from the region ID and zone ID. You cannot use the zone ID returned by <a href="~~ListZones~~">ListZones</a> as a substitute.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+dir-643067****</p>
     */
    @NameInMap("OfficeSiteId")
    public String officeSiteId;

    /**
     * <p>The logon password of the workstation. <strong>This parameter is required when you create a workstation by calling this operation.</strong> If this parameter is not specified, <code>InvalidParameter.password</code> is returned.</p>
     * <p>The password must be 8 to 30 characters in length and must contain at least three of the following character types: uppercase letters, lowercase letters, digits, and special characters. Spaces, Chinese characters, backslashes, and double quotation marks are not supported. The supported special characters are:</p>
     * <pre><code class="language-text">()`~!@#$%^&amp;*-_+=|{}[]:;\&quot;&lt;&gt;,.?/
     * </code></pre>
     * <p>The password of a Windows workstation cannot start with a forward slash <code>/</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>YourPassword123</p>
     */
    @NameInMap("Password")
    public String password;

    /**
     * <p>The numeric part of the subscription duration. This parameter is used together with <code>PeriodUnit</code>.</p>
     * <p><strong>This parameter is required when <code>ChargeType</code> is set to <code>PrePaid</code>, and <code>PeriodUnit</code> must also be specified. This parameter has no default value.</strong> If this parameter is not specified, <code>InvalidParameter.period</code> is returned (HTTP status code: 400). For example, <code>Period=1</code> and <code>PeriodUnit=Month</code> indicate a subscription duration of one month.</p>
     * <p>The numeric value and unit are verified based on the requested combination and are not automatically converted to other periods. The subscription duration must comply with the sales rules of the target workstation product. If the order verification determines that the combination exceeds the allowed range, <code>OrderPeriod.Invalid</code> is returned (HTTP status code: 400).</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Period")
    public Integer period;

    /**
     * <p>The unit of the subscription duration. This parameter is used together with <code>Period</code>.</p>
     * <p><strong>This parameter is required when <code>ChargeType</code> is set to <code>PrePaid</code>, and <code>Period</code> must also be specified.</strong> If this parameter is not specified or an unrecognized unit is specified, <code>InvalidParameter.periodUnit</code> is returned (HTTP status code: 400). The value is case-sensitive.</p>
     * <p>The following units are recognized by this operation:</p>
     * <ul>
     * <li><code>Hour</code>: hour.</li>
     * <li><code>Day</code>: day.</li>
     * <li><code>Week</code>: week.</li>
     * <li><code>Month</code>: month.</li>
     * <li><code>Year</code>: year.</li>
     * </ul>
     * <p>The actual combination of unit and numeric value that can be purchased must comply with the sales rules of the target workstation product. A recognized unit does not mean that the combination can definitely be purchased.</p>
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("PeriodUnit")
    public String periodUnit;

    /**
     * <p>The product type. For a model creation workstation, set this parameter to <code>WuyingModelServer</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>WuyingModelServer</p>
     */
    @NameInMap("ProductType")
    public String productType;

    /**
     * <p>The ID of the discount.</p>
     * <blockquote>
     * <p>If <code>PromotionId</code> is specified, the system attempts to apply the corresponding discount.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>17440009****</p>
     */
    @NameInMap("PromotionId")
    public String promotionId;

    /**
     * <p>The ID of the savings plan.</p>
     * 
     * <strong>example:</strong>
     * <p>spn-ce3f5b4fk**46CY</p>
     */
    @NameInMap("SavingPlanId")
    public String savingPlanId;

    /**
     * <p>The workstation specification. <strong>This parameter is required.</strong> If this parameter is not specified, <code>InvalidParameter.serverInstanceType</code> is returned.</p>
     * <p>You can call <a href="~~ListNodeInstanceType~~">ListNodeInstanceType</a> to query the specifications available for purchase in the target region and confirm that they support the selected billing method.</p>
     * 
     * <strong>example:</strong>
     * <p>eds.proworkstation_flagship_elite_ne.96c384g.192g4x</p>
     */
    @NameInMap("ServerInstanceType")
    public String serverInstanceType;

    /**
     * <p>The range of service ports.</p>
     * 
     * <strong>example:</strong>
     * <p>22/22</p>
     */
    @NameInMap("ServerPortRange")
    public String serverPortRange;

    /**
     * <p>The sub-billing method. This parameter must match <code>ChargeType</code> and the sales method of the target specification.</p>
     * <p>Billing combinations for Enterprise Edition workstations:</p>
     * <ul>
     * <li><code>ChargeType=PrePaid</code>: use <code>prePaid</code>, which indicates subscription. It cannot be used with <code>postPaid</code>.</li>
     * <li><code>ChargeType=PostPaid</code>: usually use <code>postPaid</code>, which indicates pay-as-you-go. If you use <code>spot</code> for preemptible billing, you must also specify <code>MaxPrice</code>, and the target specification must support this method.</li>
     * </ul>
     * <p>If this parameter is not specified, the default value is <code>prePaid</code> for <code>PrePaid</code> and <code>postPaid</code> for <code>PostPaid</code>. Incompatible combinations may return <code>InvalidOrder.CommodityCodeNotMatch</code>.</p>
     * <p>The enum values are as follows. The actual availability depends on the sales method of the target resource. You cannot arbitrarily combine different billing methods.</p>
     * <ul>
     * <li><code>prePaid</code>: subscription.</li>
     * <li><code>postPaid</code>: pay-as-you-go.</li>
     * <li><code>spot</code>: preemptible billing.</li>
     * <li><code>duration</code>: duration package.</li>
     * <li><code>mau</code>: pay-as-you-go based on monthly active users.</li>
     * <li><code>monthPackage</code>: monthly subscription.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>prePaid</p>
     */
    @NameInMap("SubPayType")
    public String subPayType;

    /**
     * <p>The type of the system cloud disk. Default value: <code>cloud_auto</code>.</p>
     * <ul>
     * <li><code>cloud</code>: basic cloud disk.</li>
     * <li><code>cloud_efficiency</code>: ultra disk.</li>
     * <li><code>cloud_ssd</code>: standard SSD.</li>
     * <li><code>cloud_essd</code>: ESSD.</li>
     * <li><code>cloud_auto</code>: ESSD AutoPL disk.</li>
     * </ul>
     * <p>If you set this parameter to <code>cloud_essd</code>, you must specify <code>SystemDiskPerformanceLevel</code>. The final availability is subject to the limits of the specification, region, and cloud disk capacity.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud_auto</p>
     */
    @NameInMap("SystemDiskCategory")
    public String systemDiskCategory;

    /**
     * <p>The performance level of the ESSD system cloud disk. This parameter is required when <code>SystemDiskCategory</code> is set to <code>cloud_essd</code>.</p>
     * <ul>
     * <li><code>PL0</code>: ESSD performance level 0.</li>
     * <li><code>PL1</code>: ESSD performance level 1.</li>
     * <li><code>PL2</code>: ESSD performance level 2.</li>
     * <li><code>PL3</code>: ESSD performance level 3.</li>
     * </ul>
     * <p>The capacity must also meet the 10 GiB step size for system cloud disks: at least 20 GiB for PL0 and PL1, at least 470 GiB for PL2, and at least 1270 GiB for PL3.</p>
     * 
     * <strong>example:</strong>
     * <p>PL0</p>
     */
    @NameInMap("SystemDiskPerformanceLevel")
    public String systemDiskPerformanceLevel;

    /**
     * <p>The size of the system cloud disk. Unit: GiB. Default value: <code>200</code>. The value must be a multiple of 10. The general valid range is 20 to 65536. The value must also meet the capacity limits of the selected cloud disk type and performance level.</p>
     * <p>The maximum size of a basic cloud disk is 2000 GiB. The maximum size of a standard SSD or ultra disk is 32768 GiB. If the system cloud disk capacity required by the selected image is greater than the requested value, the capacity required by the image is used during creation.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("SystemDiskSize")
    public Integer systemDiskSize;

    /**
     * <p>The list of vSwitches in the office network.</p>
     */
    @NameInMap("VSwitchIds")
    public java.util.List<String> vSwitchIds;

    /**
     * <p>The ID of the existing virtual node pool. This parameter is optional. If this parameter is specified, the node pool must exist and belong to the current account.</p>
     * <p>This operation associates the workstation with an existing node pool and does not create a node pool. If this parameter is not specified, no association is established.</p>
     * 
     * <strong>example:</strong>
     * <p>vnp-0b************gyw</p>
     */
    @NameInMap("VirtualNodePoolId")
    public String virtualNodePoolId;

    /**
     * <p>The name of the workstation. A numeric suffix is automatically added when multiple workstations are created.</p>
     * 
     * <strong>example:</strong>
     * <p>exampleServerName</p>
     */
    @NameInMap("WuyingServerName")
    public String wuyingServerName;

    public static CreateWuyingServerRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWuyingServerRequest self = new CreateWuyingServerRequest();
        return TeaModel.build(map, self);
    }

    public CreateWuyingServerRequest setAmount(Integer amount) {
        this.amount = amount;
        return this;
    }
    public Integer getAmount() {
        return this.amount;
    }

    public CreateWuyingServerRequest setAutoPay(Boolean autoPay) {
        this.autoPay = autoPay;
        return this;
    }
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    public CreateWuyingServerRequest setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    public CreateWuyingServerRequest setBandwidth(Integer bandwidth) {
        this.bandwidth = bandwidth;
        return this;
    }
    public Integer getBandwidth() {
        return this.bandwidth;
    }

    public CreateWuyingServerRequest setBizRegionId(String bizRegionId) {
        this.bizRegionId = bizRegionId;
        return this;
    }
    public String getBizRegionId() {
        return this.bizRegionId;
    }

    public CreateWuyingServerRequest setChargeType(String chargeType) {
        this.chargeType = chargeType;
        return this;
    }
    public String getChargeType() {
        return this.chargeType;
    }

    public CreateWuyingServerRequest setDataDisk(java.util.List<CreateWuyingServerRequestDataDisk> dataDisk) {
        this.dataDisk = dataDisk;
        return this;
    }
    public java.util.List<CreateWuyingServerRequestDataDisk> getDataDisk() {
        return this.dataDisk;
    }

    public CreateWuyingServerRequest setErdmaEnabled(Boolean erdmaEnabled) {
        this.erdmaEnabled = erdmaEnabled;
        return this;
    }
    public Boolean getErdmaEnabled() {
        return this.erdmaEnabled;
    }

    public CreateWuyingServerRequest setGpuDriverVersion(String gpuDriverVersion) {
        this.gpuDriverVersion = gpuDriverVersion;
        return this;
    }
    public String getGpuDriverVersion() {
        return this.gpuDriverVersion;
    }

    public CreateWuyingServerRequest setHostName(String hostName) {
        this.hostName = hostName;
        return this;
    }
    public String getHostName() {
        return this.hostName;
    }

    public CreateWuyingServerRequest setIdempotenceToken(String idempotenceToken) {
        this.idempotenceToken = idempotenceToken;
        return this;
    }
    public String getIdempotenceToken() {
        return this.idempotenceToken;
    }

    public CreateWuyingServerRequest setImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }
    public String getImageId() {
        return this.imageId;
    }

    public CreateWuyingServerRequest setMaxPrice(Float maxPrice) {
        this.maxPrice = maxPrice;
        return this;
    }
    public Float getMaxPrice() {
        return this.maxPrice;
    }

    public CreateWuyingServerRequest setModelConfig(CreateWuyingServerRequestModelConfig modelConfig) {
        this.modelConfig = modelConfig;
        return this;
    }
    public CreateWuyingServerRequestModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public CreateWuyingServerRequest setNetworkStrategyType(String networkStrategyType) {
        this.networkStrategyType = networkStrategyType;
        return this;
    }
    public String getNetworkStrategyType() {
        return this.networkStrategyType;
    }

    public CreateWuyingServerRequest setOfficeSiteId(String officeSiteId) {
        this.officeSiteId = officeSiteId;
        return this;
    }
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    public CreateWuyingServerRequest setPassword(String password) {
        this.password = password;
        return this;
    }
    public String getPassword() {
        return this.password;
    }

    public CreateWuyingServerRequest setPeriod(Integer period) {
        this.period = period;
        return this;
    }
    public Integer getPeriod() {
        return this.period;
    }

    public CreateWuyingServerRequest setPeriodUnit(String periodUnit) {
        this.periodUnit = periodUnit;
        return this;
    }
    public String getPeriodUnit() {
        return this.periodUnit;
    }

    public CreateWuyingServerRequest setProductType(String productType) {
        this.productType = productType;
        return this;
    }
    public String getProductType() {
        return this.productType;
    }

    public CreateWuyingServerRequest setPromotionId(String promotionId) {
        this.promotionId = promotionId;
        return this;
    }
    public String getPromotionId() {
        return this.promotionId;
    }

    public CreateWuyingServerRequest setSavingPlanId(String savingPlanId) {
        this.savingPlanId = savingPlanId;
        return this;
    }
    public String getSavingPlanId() {
        return this.savingPlanId;
    }

    public CreateWuyingServerRequest setServerInstanceType(String serverInstanceType) {
        this.serverInstanceType = serverInstanceType;
        return this;
    }
    public String getServerInstanceType() {
        return this.serverInstanceType;
    }

    public CreateWuyingServerRequest setServerPortRange(String serverPortRange) {
        this.serverPortRange = serverPortRange;
        return this;
    }
    public String getServerPortRange() {
        return this.serverPortRange;
    }

    public CreateWuyingServerRequest setSubPayType(String subPayType) {
        this.subPayType = subPayType;
        return this;
    }
    public String getSubPayType() {
        return this.subPayType;
    }

    public CreateWuyingServerRequest setSystemDiskCategory(String systemDiskCategory) {
        this.systemDiskCategory = systemDiskCategory;
        return this;
    }
    public String getSystemDiskCategory() {
        return this.systemDiskCategory;
    }

    public CreateWuyingServerRequest setSystemDiskPerformanceLevel(String systemDiskPerformanceLevel) {
        this.systemDiskPerformanceLevel = systemDiskPerformanceLevel;
        return this;
    }
    public String getSystemDiskPerformanceLevel() {
        return this.systemDiskPerformanceLevel;
    }

    public CreateWuyingServerRequest setSystemDiskSize(Integer systemDiskSize) {
        this.systemDiskSize = systemDiskSize;
        return this;
    }
    public Integer getSystemDiskSize() {
        return this.systemDiskSize;
    }

    public CreateWuyingServerRequest setVSwitchIds(java.util.List<String> vSwitchIds) {
        this.vSwitchIds = vSwitchIds;
        return this;
    }
    public java.util.List<String> getVSwitchIds() {
        return this.vSwitchIds;
    }

    public CreateWuyingServerRequest setVirtualNodePoolId(String virtualNodePoolId) {
        this.virtualNodePoolId = virtualNodePoolId;
        return this;
    }
    public String getVirtualNodePoolId() {
        return this.virtualNodePoolId;
    }

    public CreateWuyingServerRequest setWuyingServerName(String wuyingServerName) {
        this.wuyingServerName = wuyingServerName;
        return this;
    }
    public String getWuyingServerName() {
        return this.wuyingServerName;
    }

    public static class CreateWuyingServerRequestDataDisk extends TeaModel {
        /**
         * <p>The type of the data cloud disk.</p>
         * <ul>
         * <li><code>cloud</code>: basic cloud disk.</li>
         * <li><code>cloud_efficiency</code>: ultra disk.</li>
         * <li><code>cloud_ssd</code>: standard SSD.</li>
         * <li><code>cloud_essd</code>: ESSD.</li>
         * <li><code>cloud_auto</code>: ESSD AutoPL disk.</li>
         * </ul>
         * <p>If this parameter is not specified, <code>cloud</code> is used. The final availability is subject to the limits of the specification, region, and cloud disk capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_auto</p>
         */
        @NameInMap("DataDiskCategory")
        public String dataDiskCategory;

        /**
         * <p>The performance level of the ESSD data cloud disk. This parameter takes effect when <code>cloud_essd</code> is used. Default value: <code>PL1</code>.</p>
         * <ul>
         * <li><code>PL0</code>: ESSD performance level 0.</li>
         * <li><code>PL1</code>: ESSD performance level 1.</li>
         * <li><code>PL2</code>: ESSD performance level 2.</li>
         * <li><code>PL3</code>: ESSD performance level 3.</li>
         * </ul>
         * <p>Based on the 10 GiB step size for data cloud disks, the minimum capacity is 10 GiB for PL0, 20 GiB for PL1, 470 GiB for PL2, and 1270 GiB for PL3.</p>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        @NameInMap("DataDiskPerformanceLevel")
        public String dataDiskPerformanceLevel;

        /**
         * <p>The size of the data cloud disk. Unit: GiB. This parameter is required when you configure a data cloud disk. The value must be a positive integer and a multiple of 10, and cannot exceed 65536.</p>
         * <p>The value must also fall within the capacity range of the selected cloud disk type: up to 2000 GiB for basic cloud disks, 20 to 32768 GiB for standard SSDs and ultra disks. ESSDs must also meet the minimum capacity requirements of the performance level.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("DataDiskSize")
        public Integer dataDiskSize;

        public static CreateWuyingServerRequestDataDisk build(java.util.Map<String, ?> map) throws Exception {
            CreateWuyingServerRequestDataDisk self = new CreateWuyingServerRequestDataDisk();
            return TeaModel.build(map, self);
        }

        public CreateWuyingServerRequestDataDisk setDataDiskCategory(String dataDiskCategory) {
            this.dataDiskCategory = dataDiskCategory;
            return this;
        }
        public String getDataDiskCategory() {
            return this.dataDiskCategory;
        }

        public CreateWuyingServerRequestDataDisk setDataDiskPerformanceLevel(String dataDiskPerformanceLevel) {
            this.dataDiskPerformanceLevel = dataDiskPerformanceLevel;
            return this;
        }
        public String getDataDiskPerformanceLevel() {
            return this.dataDiskPerformanceLevel;
        }

        public CreateWuyingServerRequestDataDisk setDataDiskSize(Integer dataDiskSize) {
            this.dataDiskSize = dataDiskSize;
            return this;
        }
        public Integer getDataDiskSize() {
            return this.dataDiskSize;
        }

    }

    public static class CreateWuyingServerRequestModelConfigServerRunConfig extends TeaModel {
        /**
         * <p>The maximum context length of the model service. If this parameter is omitted, the default value of the selected specification is used. The value must be within the range allowed by the selected specification.</p>
         * 
         * <strong>example:</strong>
         * <p>16384</p>
         */
        @NameInMap("MaxModelLen")
        public Long maxModelLen;

        /**
         * <p>The maximum concurrency of the model service. If this parameter is omitted, the recommended value <code>RecommendedMaxNumSeqs</code> of the selected specification is used. The value must be within the range allowed by the selected specification.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("MaxNumSeqs")
        public Integer maxNumSeqs;

        /**
         * <p>The setting mode of the model service runtime configuration. <code>Basic</code> indicates basic settings, and <code>CustomStartupCommand</code> indicates a custom startup command. If this parameter is omitted or set to <code>null</code>, <code>Basic</code> is used.</p>
         * 
         * <strong>example:</strong>
         * <p>Basic</p>
         */
        @NameInMap("SettingMode")
        public String settingMode;

        public static CreateWuyingServerRequestModelConfigServerRunConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateWuyingServerRequestModelConfigServerRunConfig self = new CreateWuyingServerRequestModelConfigServerRunConfig();
            return TeaModel.build(map, self);
        }

        public CreateWuyingServerRequestModelConfigServerRunConfig setMaxModelLen(Long maxModelLen) {
            this.maxModelLen = maxModelLen;
            return this;
        }
        public Long getMaxModelLen() {
            return this.maxModelLen;
        }

        public CreateWuyingServerRequestModelConfigServerRunConfig setMaxNumSeqs(Integer maxNumSeqs) {
            this.maxNumSeqs = maxNumSeqs;
            return this;
        }
        public Integer getMaxNumSeqs() {
            return this.maxNumSeqs;
        }

        public CreateWuyingServerRequestModelConfigServerRunConfig setSettingMode(String settingMode) {
            this.settingMode = settingMode;
            return this;
        }
        public String getSettingMode() {
            return this.settingMode;
        }

    }

    public static class CreateWuyingServerRequestModelConfig extends TeaModel {
        /**
         * <p>The model access method. <code>Normal</code> indicates standard access, and <code>Lan</code> indicates LAN access. Default value: <code>Normal</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>Lan</p>
         */
        @NameInMap("ModelAccessMethod")
        public String modelAccessMethod;

        /**
         * <p>The actual model ID, which is obtained from the model list. This parameter is required for a model creation workstation.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-model</p>
         */
        @NameInMap("ModelId")
        public String modelId;

        /**
         * <p>The custom model ID defined by the tenant. If this parameter is not specified, <code>ModelId</code> is used.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-model</p>
         */
        @NameInMap("ServedModelName")
        public String servedModelName;

        /**
         * <p>The runtime configuration of the model service, which includes the Settings mode, maximum context, and maximum concurrent. This parameter is required for a model creation workstation. To use the default values of the specification, you can pass <code>{&quot;SettingMode&quot;:&quot;Basic&quot;}</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;SettingMode&quot;:&quot;Basic&quot;,&quot;MaxModelLen&quot;:16384,&quot;MaxNumSeqs&quot;:4}</p>
         */
        @NameInMap("ServerRunConfig")
        public CreateWuyingServerRequestModelConfigServerRunConfig serverRunConfig;

        public static CreateWuyingServerRequestModelConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateWuyingServerRequestModelConfig self = new CreateWuyingServerRequestModelConfig();
            return TeaModel.build(map, self);
        }

        public CreateWuyingServerRequestModelConfig setModelAccessMethod(String modelAccessMethod) {
            this.modelAccessMethod = modelAccessMethod;
            return this;
        }
        public String getModelAccessMethod() {
            return this.modelAccessMethod;
        }

        public CreateWuyingServerRequestModelConfig setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public CreateWuyingServerRequestModelConfig setServedModelName(String servedModelName) {
            this.servedModelName = servedModelName;
            return this;
        }
        public String getServedModelName() {
            return this.servedModelName;
        }

        public CreateWuyingServerRequestModelConfig setServerRunConfig(CreateWuyingServerRequestModelConfigServerRunConfig serverRunConfig) {
            this.serverRunConfig = serverRunConfig;
            return this;
        }
        public CreateWuyingServerRequestModelConfigServerRunConfig getServerRunConfig() {
            return this.serverRunConfig;
        }

    }

}
