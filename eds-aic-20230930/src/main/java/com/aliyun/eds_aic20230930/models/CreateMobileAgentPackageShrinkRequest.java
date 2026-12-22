// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_aic20230930.models;

import com.aliyun.tea.*;

public class CreateMobileAgentPackageShrinkRequest extends TeaModel {
    /**
     * <p>The number of resource plans.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Amount")
    public String amount;

    /**
     * <p>Specifies whether to enable automatic payment. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Automatic payment is enabled. Make sure that your account balance is sufficient.</li>
     * <li><strong>false</strong> (default): An order is generated but no payment is deducted.</li>
     * </ul>
     * <blockquote>
     * <p>If the balance of your payment method is insufficient, you can set this parameter to false. In this case, an unpaid order is generated. You can log on to the WUYING Cloud Phone console to complete the payment.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoPay")
    public Boolean autoPay;

    /**
     * <p>Specifies whether to enable auto-renewal for the instance. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Yes.</li>
     * <li><strong>false</strong> (default): No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoRenew")
    public Boolean autoRenew;

    /**
     * <p>The bandwidth plan ID.</p>
     * 
     * <strong>example:</strong>
     * <p>np-791ncq8qcuoop9hta</p>
     */
    @NameInMap("BandwidthPackageId")
    public String bandwidthPackageId;

    /**
     * <p>The region where the instance resides. Only cn-hangzhou is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BizRegionId")
    public String bizRegionId;

    /**
     * <p>The channel cookie, which is passed through to the sales system when an order is placed.</p>
     * 
     * <strong>example:</strong>
     * <p>JYL02g1WNiOzMFtNd0wapOUP6zbrMSJxjY1qmGvwNI4Z****5M6ApO6PeZBRMsj1JY1QMgv4ni4zmFTndmW6pO%3E%3R</p>
     */
    @NameInMap("ChannelCookie")
    public String channelCookie;

    /**
     * <p>The order channel type.</p>
     * 
     * <strong>example:</strong>
     * <p>MobileAgent</p>
     */
    @NameInMap("CloudPhoneType")
    public String cloudPhoneType;

    /**
     * <p>The credit amount.</p>
     * 
     * <strong>example:</strong>
     * <p>10000.0</p>
     */
    @NameInMap("CreditAmount")
    public String creditAmount;

    /**
     * <p>The credit limit configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CreditConfig")
    public String creditConfig;

    /**
     * <p>The custom display configuration. This parameter is optional. If this parameter is not specified, the existing default display configuration is used. ResolutionWidth and ResolutionHeight must be specified in pairs. If only one of them is specified, InvalidDisplayConfig is returned. Dpi is supported only for the matrix (CPS) form. The instance group (VM) form does not support display density. If Dpi is specified for the VM form, InvalidDpi is returned because the display density for this form is derived from the resolution.</p>
     */
    @NameInMap("DisplayConfig")
    public String displayConfigShrink;

    /**
     * <p>The image ID.</p>
     * 
     * <strong>example:</strong>
     * <p>imgc-075cllfeuazh0****</p>
     */
    @NameInMap("ImageId")
    public String imageId;

    /**
     * <p>The name of the node instance.</p>
     * 
     * <strong>example:</strong>
     * <p>CloudPhone</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The specification of the resource plan.</p>
     * 
     * <strong>example:</strong>
     * <p>advanced</p>
     */
    @NameInMap("MobileAgentPackageSpec")
    public String mobileAgentPackageSpec;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated. You do not need to specify this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PackageSpecId")
    public Long packageSpecId;

    /**
     * <p>The redirect URL for the payment success page.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://aim.wuying.aliyun.com/nodes">https://aim.wuying.aliyun.com/nodes</a></p>
     */
    @NameInMap("PaidCallbackUrl")
    public String paidCallbackUrl;

    /**
     * <p>The subscription period of the resource. The unit is specified by PeriodUnit.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Period")
    public Integer period;

    /**
     * <p>The unit of the subscription period of the resource. Valid values:</p>
     * <ul>
     * <li><strong>Month</strong>: Month.</li>
     * <li><strong>Year</strong>: Year.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("PeriodUnit")
    public String periodUnit;

    /**
     * <p>The promotion ID.</p>
     * 
     * <strong>example:</strong>
     * <p>50003308011****</p>
     */
    @NameInMap("PromotionId")
    public String promotionId;

    /**
     * <p>The tags.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateMobileAgentPackageShrinkRequestTag> tag;

    /**
     * <p>The zone ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-b</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static CreateMobileAgentPackageShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMobileAgentPackageShrinkRequest self = new CreateMobileAgentPackageShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateMobileAgentPackageShrinkRequest setAmount(String amount) {
        this.amount = amount;
        return this;
    }
    public String getAmount() {
        return this.amount;
    }

    public CreateMobileAgentPackageShrinkRequest setAutoPay(Boolean autoPay) {
        this.autoPay = autoPay;
        return this;
    }
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    public CreateMobileAgentPackageShrinkRequest setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    public CreateMobileAgentPackageShrinkRequest setBandwidthPackageId(String bandwidthPackageId) {
        this.bandwidthPackageId = bandwidthPackageId;
        return this;
    }
    public String getBandwidthPackageId() {
        return this.bandwidthPackageId;
    }

    public CreateMobileAgentPackageShrinkRequest setBizRegionId(String bizRegionId) {
        this.bizRegionId = bizRegionId;
        return this;
    }
    public String getBizRegionId() {
        return this.bizRegionId;
    }

    public CreateMobileAgentPackageShrinkRequest setChannelCookie(String channelCookie) {
        this.channelCookie = channelCookie;
        return this;
    }
    public String getChannelCookie() {
        return this.channelCookie;
    }

    public CreateMobileAgentPackageShrinkRequest setCloudPhoneType(String cloudPhoneType) {
        this.cloudPhoneType = cloudPhoneType;
        return this;
    }
    public String getCloudPhoneType() {
        return this.cloudPhoneType;
    }

    public CreateMobileAgentPackageShrinkRequest setCreditAmount(String creditAmount) {
        this.creditAmount = creditAmount;
        return this;
    }
    public String getCreditAmount() {
        return this.creditAmount;
    }

    public CreateMobileAgentPackageShrinkRequest setCreditConfig(String creditConfig) {
        this.creditConfig = creditConfig;
        return this;
    }
    public String getCreditConfig() {
        return this.creditConfig;
    }

    public CreateMobileAgentPackageShrinkRequest setDisplayConfigShrink(String displayConfigShrink) {
        this.displayConfigShrink = displayConfigShrink;
        return this;
    }
    public String getDisplayConfigShrink() {
        return this.displayConfigShrink;
    }

    public CreateMobileAgentPackageShrinkRequest setImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }
    public String getImageId() {
        return this.imageId;
    }

    public CreateMobileAgentPackageShrinkRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public CreateMobileAgentPackageShrinkRequest setMobileAgentPackageSpec(String mobileAgentPackageSpec) {
        this.mobileAgentPackageSpec = mobileAgentPackageSpec;
        return this;
    }
    public String getMobileAgentPackageSpec() {
        return this.mobileAgentPackageSpec;
    }

    public CreateMobileAgentPackageShrinkRequest setPackageSpecId(Long packageSpecId) {
        this.packageSpecId = packageSpecId;
        return this;
    }
    public Long getPackageSpecId() {
        return this.packageSpecId;
    }

    public CreateMobileAgentPackageShrinkRequest setPaidCallbackUrl(String paidCallbackUrl) {
        this.paidCallbackUrl = paidCallbackUrl;
        return this;
    }
    public String getPaidCallbackUrl() {
        return this.paidCallbackUrl;
    }

    public CreateMobileAgentPackageShrinkRequest setPeriod(Integer period) {
        this.period = period;
        return this;
    }
    public Integer getPeriod() {
        return this.period;
    }

    public CreateMobileAgentPackageShrinkRequest setPeriodUnit(String periodUnit) {
        this.periodUnit = periodUnit;
        return this;
    }
    public String getPeriodUnit() {
        return this.periodUnit;
    }

    public CreateMobileAgentPackageShrinkRequest setPromotionId(String promotionId) {
        this.promotionId = promotionId;
        return this;
    }
    public String getPromotionId() {
        return this.promotionId;
    }

    public CreateMobileAgentPackageShrinkRequest setTag(java.util.List<CreateMobileAgentPackageShrinkRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateMobileAgentPackageShrinkRequestTag> getTag() {
        return this.tag;
    }

    public CreateMobileAgentPackageShrinkRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

    public static class CreateMobileAgentPackageShrinkRequestTag extends TeaModel {
        /**
         * <p>The tag key. This parameter cannot be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>key</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>value</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateMobileAgentPackageShrinkRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateMobileAgentPackageShrinkRequestTag self = new CreateMobileAgentPackageShrinkRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateMobileAgentPackageShrinkRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateMobileAgentPackageShrinkRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
