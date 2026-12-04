// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wss20211221.models;

import com.aliyun.tea.*;

public class CreateMultiOrderRequest extends TeaModel {
    /**
     * <p>The cookie information used for channel attribution. Specify this parameter if channel attribution information exists. Otherwise, you can leave it empty.</p>
     * 
     * <strong>example:</strong>
     * <p>channel=example</p>
     */
    @NameInMap("ChannelCookie")
    public String channelCookie;

    /**
     * <p>The product information.</p>
     */
    @NameInMap("OrderItems")
    public java.util.List<CreateMultiOrderRequestOrderItems> orderItems;

    /**
     * <p>The order type.</p>
     * 
     * <strong>example:</strong>
     * <p>create</p>
     */
    @NameInMap("OrderType")
    public String orderType;

    /**
     * <p>The extended properties.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;PackageUsedUpStrategyKey&quot;:&quot;Postpaid&quot;}</p>
     */
    @NameInMap("Properties")
    public java.util.Map<String, String> properties;

    /**
     * <p>The ID of the actual end user. This parameter is required when a reseller partner places an order.</p>
     * 
     * <strong>example:</strong>
     * <p>100000000001</p>
     */
    @NameInMap("ResellerOwnerUid")
    public Long resellerOwnerUid;

    public static CreateMultiOrderRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMultiOrderRequest self = new CreateMultiOrderRequest();
        return TeaModel.build(map, self);
    }

    public CreateMultiOrderRequest setChannelCookie(String channelCookie) {
        this.channelCookie = channelCookie;
        return this;
    }
    public String getChannelCookie() {
        return this.channelCookie;
    }

    public CreateMultiOrderRequest setOrderItems(java.util.List<CreateMultiOrderRequestOrderItems> orderItems) {
        this.orderItems = orderItems;
        return this;
    }
    public java.util.List<CreateMultiOrderRequestOrderItems> getOrderItems() {
        return this.orderItems;
    }

    public CreateMultiOrderRequest setOrderType(String orderType) {
        this.orderType = orderType;
        return this;
    }
    public String getOrderType() {
        return this.orderType;
    }

    public CreateMultiOrderRequest setProperties(java.util.Map<String, String> properties) {
        this.properties = properties;
        return this;
    }
    public java.util.Map<String, String> getProperties() {
        return this.properties;
    }

    public CreateMultiOrderRequest setResellerOwnerUid(Long resellerOwnerUid) {
        this.resellerOwnerUid = resellerOwnerUid;
        return this;
    }
    public Long getResellerOwnerUid() {
        return this.resellerOwnerUid;
    }

    public static class CreateMultiOrderRequestOrderItemsComponents extends TeaModel {
        /**
         * <p>The key of the module.</p>
         * 
         * <strong>example:</strong>
         * <p>RegionId</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the module.</p>
         * <p>The sample values and valid values for each key of the monthly duration package for Enterprise Edition are as follows:</p>
         * <ul>
         * <li>RegionId: cn-shanghai</li>
         * <li>InstanceType: eds.enterprise_office.4c8g</li>
         * <li>DurationType (hours): [Enum] <ul>
         * <li>120</li>
         * <li>250</li>
         * </ul>
         * </li>
         * <li>OsType: [Enum] <ul>
         * <li>Windows</li>
         * <li>Linux</li>
         * </ul>
         * </li>
         * <li>RootDiskSize (GiB): 80</li>
         * <li>RootDiskCategory: [Enum] <ul>
         * <li>cloud_efficiency (Ultra cloud disk)</li>
         * <li>cloud_auto (Auto cloud disk)</li>
         * <li>cloud_essd (Enhanced standard SSD, supported only by specific instance types)</li>
         * </ul>
         * </li>
         * <li>RootPerformanceLevel: [Enum] <ul>
         * <li>PL0</li>
         * <li>PL1</li>
         * <li>PL2</li>
         * <li>PL3</li>
         * </ul>
         * </li>
         * <li>DataDiskSize (GiB): Valid values are the same as those of RootDiskSize.</li>
         * <li>DataDiskCategory: Valid values are the same as those of RootDiskCategory.</li>
         * <li>DataPerformanceLevel: Valid values are the same as those of RootPerformanceLevel.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateMultiOrderRequestOrderItemsComponents build(java.util.Map<String, ?> map) throws Exception {
            CreateMultiOrderRequestOrderItemsComponents self = new CreateMultiOrderRequestOrderItemsComponents();
            return TeaModel.build(map, self);
        }

        public CreateMultiOrderRequestOrderItemsComponents setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateMultiOrderRequestOrderItemsComponents setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateMultiOrderRequestOrderItems extends TeaModel {
        /**
         * <p>The purchase quantity.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Amount")
        public Integer amount;

        /**
         * <p>Specifies whether to enable automatic payment.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("AutoPay")
        public Boolean autoPay;

        /**
         * <p>Specifies whether to enable auto-renewal.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AutoRenew")
        public Boolean autoRenew;

        /**
         * <p>Specifies whether to modify the configuration of the monthly duration package.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("BuyChange")
        public Boolean buyChange;

        /**
         * <p>The product modules.</p>
         */
        @NameInMap("Components")
        public java.util.List<CreateMultiOrderRequestOrderItemsComponents> components;

        /**
         * <p>The instance IDs.</p>
         */
        @NameInMap("InstanceIds")
        public java.util.List<String> instanceIds;

        /**
         * <p>The callback URL after the order is paid. Specify the URL to receive the payment result based on your business requirements.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/order/paid">https://example.com/order/paid</a></p>
         */
        @NameInMap("PaidCallBackUrl")
        public String paidCallBackUrl;

        /**
         * <p>The subscription period. Valid values:</p>
         * <ul>
         * <li><p>When PeriodUnit is set to Year, valid values are 1, 2, 3, and 5.</p>
         * </li>
         * <li><p>When PeriodUnit is set to Month, valid values are 1, 2, 3, and 6.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Period")
        public Integer period;

        /**
         * <p>The unit of the subscription period for subscription instances.</p>
         * <blockquote>
         * <p>This parameter is required only when the billing method of the instance is subscription. This parameter is case-sensitive. Make sure that the spelling is correct.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Year</p>
         */
        @NameInMap("PeriodUnit")
        public String periodUnit;

        /**
         * <p>The promotion ID.</p>
         * 
         * <strong>example:</strong>
         * <p>youhuiquan_promotion_option_id_for_blank</p>
         */
        @NameInMap("PromotionId")
        public String promotionId;

        /**
         * <p>The resource IDs.</p>
         * <blockquote>
         * <p>For the monthly duration package, this parameter corresponds to the cloud computer ID. This parameter is required when OrderType is not set to create.</p>
         * </blockquote>
         */
        @NameInMap("ResourceIds")
        public java.util.List<String> resourceIds;

        /**
         * <p>The resource type.</p>
         * <blockquote>
         * <p>This parameter is case-sensitive. Make sure that the spelling is correct.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DurationPackage</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        /**
         * <p>The unified expiration date, which can be a day from the 1st to the 28th of a month. If this parameter is not specified, the standard renewal process is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("UnifiedExpireDay")
        public Integer unifiedExpireDay;

        public static CreateMultiOrderRequestOrderItems build(java.util.Map<String, ?> map) throws Exception {
            CreateMultiOrderRequestOrderItems self = new CreateMultiOrderRequestOrderItems();
            return TeaModel.build(map, self);
        }

        public CreateMultiOrderRequestOrderItems setAmount(Integer amount) {
            this.amount = amount;
            return this;
        }
        public Integer getAmount() {
            return this.amount;
        }

        public CreateMultiOrderRequestOrderItems setAutoPay(Boolean autoPay) {
            this.autoPay = autoPay;
            return this;
        }
        public Boolean getAutoPay() {
            return this.autoPay;
        }

        public CreateMultiOrderRequestOrderItems setAutoRenew(Boolean autoRenew) {
            this.autoRenew = autoRenew;
            return this;
        }
        public Boolean getAutoRenew() {
            return this.autoRenew;
        }

        public CreateMultiOrderRequestOrderItems setBuyChange(Boolean buyChange) {
            this.buyChange = buyChange;
            return this;
        }
        public Boolean getBuyChange() {
            return this.buyChange;
        }

        public CreateMultiOrderRequestOrderItems setComponents(java.util.List<CreateMultiOrderRequestOrderItemsComponents> components) {
            this.components = components;
            return this;
        }
        public java.util.List<CreateMultiOrderRequestOrderItemsComponents> getComponents() {
            return this.components;
        }

        public CreateMultiOrderRequestOrderItems setInstanceIds(java.util.List<String> instanceIds) {
            this.instanceIds = instanceIds;
            return this;
        }
        public java.util.List<String> getInstanceIds() {
            return this.instanceIds;
        }

        public CreateMultiOrderRequestOrderItems setPaidCallBackUrl(String paidCallBackUrl) {
            this.paidCallBackUrl = paidCallBackUrl;
            return this;
        }
        public String getPaidCallBackUrl() {
            return this.paidCallBackUrl;
        }

        public CreateMultiOrderRequestOrderItems setPeriod(Integer period) {
            this.period = period;
            return this;
        }
        public Integer getPeriod() {
            return this.period;
        }

        public CreateMultiOrderRequestOrderItems setPeriodUnit(String periodUnit) {
            this.periodUnit = periodUnit;
            return this;
        }
        public String getPeriodUnit() {
            return this.periodUnit;
        }

        public CreateMultiOrderRequestOrderItems setPromotionId(String promotionId) {
            this.promotionId = promotionId;
            return this;
        }
        public String getPromotionId() {
            return this.promotionId;
        }

        public CreateMultiOrderRequestOrderItems setResourceIds(java.util.List<String> resourceIds) {
            this.resourceIds = resourceIds;
            return this;
        }
        public java.util.List<String> getResourceIds() {
            return this.resourceIds;
        }

        public CreateMultiOrderRequestOrderItems setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public CreateMultiOrderRequestOrderItems setUnifiedExpireDay(Integer unifiedExpireDay) {
            this.unifiedExpireDay = unifiedExpireDay;
            return this;
        }
        public Integer getUnifiedExpireDay() {
            return this.unifiedExpireDay;
        }

    }

}
