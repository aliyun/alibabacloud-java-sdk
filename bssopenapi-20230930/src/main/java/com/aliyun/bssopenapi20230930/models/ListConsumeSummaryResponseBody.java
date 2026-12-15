// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListConsumeSummaryResponseBody extends TeaModel {
    /**
     * <p>The consumption summary records returned in this request. An empty array is returned if no matching records are found.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("Data")
    public java.util.List<ListConsumeSummaryResponseBodyData> data;

    /**
     * <p>The maximum number of records per page used in this query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The query token for the next page. If a non-empty value is returned, pass it as is to the next request and keep other query conditions unchanged. If it is not returned or is empty, pagination ends.</p>
     * 
     * <strong>example:</strong>
     * <p>example-next-token</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier for this request, used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListConsumeSummaryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListConsumeSummaryResponseBody self = new ListConsumeSummaryResponseBody();
        return TeaModel.build(map, self);
    }

    public ListConsumeSummaryResponseBody setData(java.util.List<ListConsumeSummaryResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListConsumeSummaryResponseBodyData> getData() {
        return this.data;
    }

    public ListConsumeSummaryResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListConsumeSummaryResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListConsumeSummaryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListConsumeSummaryResponseBodyData extends TeaModel {
        /**
         * <p>The amount after coupon deduction, which is the result of deducting coupons from the amount after discount. When all related fields are available, it equals AmountAfterPromotionDeduction - CouponAmount.</p>
         * 
         * <strong>example:</strong>
         * <p>65</p>
         */
        @NameInMap("AmountAfterCouponDeduction")
        public String amountAfterCouponDeduction;

        /**
         * <p>The amount after discount, which represents the amount after applying discounts such as official website discounts and contract discounts. Coupons are not deducted at this point. When all related fields are available, it equals AmountAfterSavingPlanDeduction - PromotionAmount.</p>
         * 
         * <strong>example:</strong>
         * <p>70</p>
         */
        @NameInMap("AmountAfterPromotionDeduction")
        public String amountAfterPromotionDeduction;

        /**
         * <p>The amount after savings plan deduction, which is the remaining amount after deducting the list price of the savings plan deduction from the total list price. When all related fields are available, it equals ListPrice - SavingPlanDeductListPrice.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("AmountAfterSavingPlanDeduction")
        public String amountAfterSavingPlanDeduction;

        /**
         * <p>The amount after subscription deduction, which is the total list price minus the total list price deducted by subscriptions. Discounts and coupons are not deducted.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("AmountAfterSubscriptionDeduction")
        public String amountAfterSubscriptionDeduction;

        /**
         * <p>The billing date, which is the consumption date of the cloud service, in the format of yyyy-MM-dd. It has a value only when summarized by day.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-01</p>
         */
        @NameInMap("BillingDate")
        public String billingDate;

        /**
         * <p>The billing formula, which describes how the total list price is calculated. It should be understood in conjunction with the list price on the official website, usage, duration, and other billing factors.</p>
         * 
         * <strong>example:</strong>
         * <p>List price × Usage × Duration</p>
         */
        @NameInMap("BillingFormula")
        public String billingFormula;

        /**
         * <p>The billing item code, which identifies the billing item to which the fee belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example_billing_item</p>
         */
        @NameInMap("BillingItemCode")
        public String billingItemCode;

        /**
         * <p>The billing item name, which is the display name of the billing item to which the fee belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample billing item</p>
         */
        @NameInMap("BillingItemName")
        public String billingItemName;

        /**
         * <p>The billing month, which represents the billing month to which the fee belongs, in the format of yyyy-MM.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10</p>
         */
        @NameInMap("BillingMonth")
        public String billingMonth;

        /**
         * <p>The usage that is ultimately used for fee calculation. When usage deduction applies, this is the usage before deduction minus the usage deducted by resource plans, free quotas, and other deductions.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("BillingQuantity")
        public String billingQuantity;

        /**
         * <p>The usage unit, used in conjunction with BillingQuantity.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("BillingQuantityUnit")
        public String billingQuantityUnit;

        /**
         * <p>The duration, which represents the purchase or usage duration involved in billing. It has a value only when the billing formula involves time. When duration deduction applies, this is the duration before deduction minus the deducted duration.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ChargeDuration")
        public String chargeDuration;

        /**
         * <p>The duration unit, used in conjunction with ChargeDuration.</p>
         * 
         * <strong>example:</strong>
         * <p>Hour</p>
         */
        @NameInMap("ChargeDurationUnit")
        public String chargeDurationUnit;

        /**
         * <p>The billing method. Returns the display name, such as subscription or pay-as-you-go.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go</p>
         */
        @NameInMap("ChargeType")
        public String chargeType;

        /**
         * <p>The commodity code, used to uniquely identify a specific commodity under a cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("CommodityCode")
        public String commodityCode;

        /**
         * <p>The commodity name, which is the display name of a specific commodity under a cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample commodity</p>
         */
        @NameInMap("CommodityName")
        public String commodityName;

        /**
         * <p>The transaction type, which describes the transaction behavior that generated the bill, such as new purchase, renewal, upgrade, downgrade, unsubscription, pay-as-you-go, or adjustment. Returns the display name.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go</p>
         */
        @NameInMap("ConsumeType")
        public String consumeType;

        /**
         * <p>The coupon deduction amount, which is the fee covered by coupons. This amount cannot be used for invoicing.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("CouponAmount")
        public String couponAmount;

        /**
         * <p>The currency, which represents the currency used for the list price and amounts in this record. For example, CNY indicates Chinese Yuan.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>The summary record identifier, used as an opaque string. It can be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>example-summary-key</p>
         */
        @NameInMap("HashKey")
        public String hashKey;

        /**
         * <p>The instance ID at the billing granularity, which represents the instance identity used to aggregate fees when a cloud service generates a bill. The billing granularity may differ from the resource management granularity, so it may differ from ResourceId.</p>
         * 
         * <strong>example:</strong>
         * <p>i-example001</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The resource name, which is the name set by the user for the cloud resource. Whether it is returned depends on whether the product supports querying and whether the resource information is available.</p>
         * 
         * <strong>example:</strong>
         * <p>example-resource</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The specifications, used to describe the specification information corresponding to the billing item.</p>
         * 
         * <strong>example:</strong>
         * <p>example.spec</p>
         */
        @NameInMap("InstanceSpec")
        public String instanceSpec;

        /**
         * <p>The line item type, which describes the nature of the fee, such as subscription prepaid fee, subscription postpaid fee, subscription unsubscription fee, pay-as-you-go fee for cloud resources, adjustment fee, or rounding fee. Returns the display name.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go fee for cloud resources</p>
         */
        @NameInMap("LineItemType")
        public String lineItemType;

        /**
         * <p>The total list price, which represents the total amount calculated based on the list price for the purchased cloud resource configuration. Savings plan deductions, discounts, and coupons are not deducted yet. Note that ListPrice in this API is the total amount. For the unit list price, see ListUnitPrice.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("ListPrice")
        public String listPrice;

        /**
         * <p>The price unit, which is the unit corresponding to the list price ListUnitPrice on the official website, such as CNY/GB.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY/GB/hour</p>
         */
        @NameInMap("ListPriceUnit")
        public String listPriceUnit;

        /**
         * <p>The list price on the official website, which is the unit list price of the commodity. It differs in meaning from the total list price ListPrice. In scenarios such as tiered pricing, you cannot recalculate the fee by simply multiplying a single unit price by the total usage.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ListUnitPrice")
        public String listUnitPrice;

        /**
         * <p>The product code, used to uniquely identify a specific cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("ProductCode")
        public String productCode;

        /**
         * <p>The product name, which is the display name of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>Elastic Compute Service</p>
         */
        @NameInMap("ProductName")
        public String productName;

        /**
         * <p>The discount amount, which represents the total discounts such as official website discounts and contract discounts. Coupon deductions are separately recorded in CouponAmount.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PromotionAmount")
        public String promotionAmount;

        /**
         * <p>The configuration, used to describe the configuration options corresponding to the billing item.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample configuration</p>
         */
        @NameInMap("PurchaseConfiguration")
        public String purchaseConfiguration;

        /**
         * <p>The region code, which represents the code of the logical region where the cloud resource is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionCode")
        public String regionCode;

        /**
         * <p>The region, which represents the display name of the region where the cloud resource is located. For products sold by region, this usually corresponds to the region selected when placing the order.</p>
         * 
         * <strong>example:</strong>
         * <p>China (Hangzhou)</p>
         */
        @NameInMap("RegionName")
        public String regionName;

        /**
         * <p>The payable amount, which is the fee to be paid after savings plan deductions, discounts, and coupon deductions. In the new version of bills, this corresponds to the payable amount (tax-inclusive) caliber. For fee verification, refer to the actual return value of this field.</p>
         * 
         * <strong>example:</strong>
         * <p>65</p>
         */
        @NameInMap("RequireAmount")
        public String requireAmount;

        /**
         * <p>The resource ID, used to uniquely identify a cloud resource in the corresponding cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>i-example001</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The ID of the resource ownership account, which is the ID of the account that actually uses the cloud resource instance. It may differ from the purchasing account.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("ResourceOwnerAccountId")
        public String resourceOwnerAccountId;

        /**
         * <p>The resource ownership account, which is the name of the account that actually uses the cloud resource instance. It may differ from the purchasing account.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:owner@example.com">owner@example.com</a></p>
         */
        @NameInMap("ResourceOwnerAccountName")
        public String resourceOwnerAccountName;

        /**
         * <p>The ID of the resource purchasing account, which is the ID of the account that placed the order to purchase the cloud resource instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("ResourcePurchaseAccountId")
        public String resourcePurchaseAccountId;

        /**
         * <p>The resource purchasing account, which is the name of the account that placed the order to purchase the cloud resource instance.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:buyer@example.com">buyer@example.com</a></p>
         */
        @NameInMap("ResourcePurchaseAccountName")
        public String resourcePurchaseAccountName;

        /**
         * <p>The savings plan deduction amount, which is the committed spend of the savings plan consumed to complete this deduction. It is not the list price amount of the deducted resource and cannot replace SavingPlanDeductListPrice when deducting from the total list price.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("SavingPlanDeductAmount")
        public String savingPlanDeductAmount;

        /**
         * <p>The total list price deducted by savings plans, which is the amount calculated based on the list price for the pay-as-you-go resource fees deducted by the savings plan.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("SavingPlanDeductListPrice")
        public String savingPlanDeductListPrice;

        /**
         * <p>The service entity, which is the name of the company that actually provides the product or service. Different products may correspond to different companies.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample service entity</p>
         */
        @NameInMap("ServiceEntity")
        public String serviceEntity;

        /**
         * <p>The total list price deducted by subscriptions, which is the sum of the total list price deducted by SPN and credit-based deductions.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("SubscriptionDeductGrossAmount")
        public String subscriptionDeductGrossAmount;

        public static ListConsumeSummaryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListConsumeSummaryResponseBodyData self = new ListConsumeSummaryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListConsumeSummaryResponseBodyData setAmountAfterCouponDeduction(String amountAfterCouponDeduction) {
            this.amountAfterCouponDeduction = amountAfterCouponDeduction;
            return this;
        }
        public String getAmountAfterCouponDeduction() {
            return this.amountAfterCouponDeduction;
        }

        public ListConsumeSummaryResponseBodyData setAmountAfterPromotionDeduction(String amountAfterPromotionDeduction) {
            this.amountAfterPromotionDeduction = amountAfterPromotionDeduction;
            return this;
        }
        public String getAmountAfterPromotionDeduction() {
            return this.amountAfterPromotionDeduction;
        }

        public ListConsumeSummaryResponseBodyData setAmountAfterSavingPlanDeduction(String amountAfterSavingPlanDeduction) {
            this.amountAfterSavingPlanDeduction = amountAfterSavingPlanDeduction;
            return this;
        }
        public String getAmountAfterSavingPlanDeduction() {
            return this.amountAfterSavingPlanDeduction;
        }

        public ListConsumeSummaryResponseBodyData setAmountAfterSubscriptionDeduction(String amountAfterSubscriptionDeduction) {
            this.amountAfterSubscriptionDeduction = amountAfterSubscriptionDeduction;
            return this;
        }
        public String getAmountAfterSubscriptionDeduction() {
            return this.amountAfterSubscriptionDeduction;
        }

        public ListConsumeSummaryResponseBodyData setBillingDate(String billingDate) {
            this.billingDate = billingDate;
            return this;
        }
        public String getBillingDate() {
            return this.billingDate;
        }

        public ListConsumeSummaryResponseBodyData setBillingFormula(String billingFormula) {
            this.billingFormula = billingFormula;
            return this;
        }
        public String getBillingFormula() {
            return this.billingFormula;
        }

        public ListConsumeSummaryResponseBodyData setBillingItemCode(String billingItemCode) {
            this.billingItemCode = billingItemCode;
            return this;
        }
        public String getBillingItemCode() {
            return this.billingItemCode;
        }

        public ListConsumeSummaryResponseBodyData setBillingItemName(String billingItemName) {
            this.billingItemName = billingItemName;
            return this;
        }
        public String getBillingItemName() {
            return this.billingItemName;
        }

        public ListConsumeSummaryResponseBodyData setBillingMonth(String billingMonth) {
            this.billingMonth = billingMonth;
            return this;
        }
        public String getBillingMonth() {
            return this.billingMonth;
        }

        public ListConsumeSummaryResponseBodyData setBillingQuantity(String billingQuantity) {
            this.billingQuantity = billingQuantity;
            return this;
        }
        public String getBillingQuantity() {
            return this.billingQuantity;
        }

        public ListConsumeSummaryResponseBodyData setBillingQuantityUnit(String billingQuantityUnit) {
            this.billingQuantityUnit = billingQuantityUnit;
            return this;
        }
        public String getBillingQuantityUnit() {
            return this.billingQuantityUnit;
        }

        public ListConsumeSummaryResponseBodyData setChargeDuration(String chargeDuration) {
            this.chargeDuration = chargeDuration;
            return this;
        }
        public String getChargeDuration() {
            return this.chargeDuration;
        }

        public ListConsumeSummaryResponseBodyData setChargeDurationUnit(String chargeDurationUnit) {
            this.chargeDurationUnit = chargeDurationUnit;
            return this;
        }
        public String getChargeDurationUnit() {
            return this.chargeDurationUnit;
        }

        public ListConsumeSummaryResponseBodyData setChargeType(String chargeType) {
            this.chargeType = chargeType;
            return this;
        }
        public String getChargeType() {
            return this.chargeType;
        }

        public ListConsumeSummaryResponseBodyData setCommodityCode(String commodityCode) {
            this.commodityCode = commodityCode;
            return this;
        }
        public String getCommodityCode() {
            return this.commodityCode;
        }

        public ListConsumeSummaryResponseBodyData setCommodityName(String commodityName) {
            this.commodityName = commodityName;
            return this;
        }
        public String getCommodityName() {
            return this.commodityName;
        }

        public ListConsumeSummaryResponseBodyData setConsumeType(String consumeType) {
            this.consumeType = consumeType;
            return this;
        }
        public String getConsumeType() {
            return this.consumeType;
        }

        public ListConsumeSummaryResponseBodyData setCouponAmount(String couponAmount) {
            this.couponAmount = couponAmount;
            return this;
        }
        public String getCouponAmount() {
            return this.couponAmount;
        }

        public ListConsumeSummaryResponseBodyData setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public ListConsumeSummaryResponseBodyData setHashKey(String hashKey) {
            this.hashKey = hashKey;
            return this;
        }
        public String getHashKey() {
            return this.hashKey;
        }

        public ListConsumeSummaryResponseBodyData setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListConsumeSummaryResponseBodyData setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListConsumeSummaryResponseBodyData setInstanceSpec(String instanceSpec) {
            this.instanceSpec = instanceSpec;
            return this;
        }
        public String getInstanceSpec() {
            return this.instanceSpec;
        }

        public ListConsumeSummaryResponseBodyData setLineItemType(String lineItemType) {
            this.lineItemType = lineItemType;
            return this;
        }
        public String getLineItemType() {
            return this.lineItemType;
        }

        public ListConsumeSummaryResponseBodyData setListPrice(String listPrice) {
            this.listPrice = listPrice;
            return this;
        }
        public String getListPrice() {
            return this.listPrice;
        }

        public ListConsumeSummaryResponseBodyData setListPriceUnit(String listPriceUnit) {
            this.listPriceUnit = listPriceUnit;
            return this;
        }
        public String getListPriceUnit() {
            return this.listPriceUnit;
        }

        public ListConsumeSummaryResponseBodyData setListUnitPrice(String listUnitPrice) {
            this.listUnitPrice = listUnitPrice;
            return this;
        }
        public String getListUnitPrice() {
            return this.listUnitPrice;
        }

        public ListConsumeSummaryResponseBodyData setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListConsumeSummaryResponseBodyData setProductName(String productName) {
            this.productName = productName;
            return this;
        }
        public String getProductName() {
            return this.productName;
        }

        public ListConsumeSummaryResponseBodyData setPromotionAmount(String promotionAmount) {
            this.promotionAmount = promotionAmount;
            return this;
        }
        public String getPromotionAmount() {
            return this.promotionAmount;
        }

        public ListConsumeSummaryResponseBodyData setPurchaseConfiguration(String purchaseConfiguration) {
            this.purchaseConfiguration = purchaseConfiguration;
            return this;
        }
        public String getPurchaseConfiguration() {
            return this.purchaseConfiguration;
        }

        public ListConsumeSummaryResponseBodyData setRegionCode(String regionCode) {
            this.regionCode = regionCode;
            return this;
        }
        public String getRegionCode() {
            return this.regionCode;
        }

        public ListConsumeSummaryResponseBodyData setRegionName(String regionName) {
            this.regionName = regionName;
            return this;
        }
        public String getRegionName() {
            return this.regionName;
        }

        public ListConsumeSummaryResponseBodyData setRequireAmount(String requireAmount) {
            this.requireAmount = requireAmount;
            return this;
        }
        public String getRequireAmount() {
            return this.requireAmount;
        }

        public ListConsumeSummaryResponseBodyData setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public ListConsumeSummaryResponseBodyData setResourceOwnerAccountId(String resourceOwnerAccountId) {
            this.resourceOwnerAccountId = resourceOwnerAccountId;
            return this;
        }
        public String getResourceOwnerAccountId() {
            return this.resourceOwnerAccountId;
        }

        public ListConsumeSummaryResponseBodyData setResourceOwnerAccountName(String resourceOwnerAccountName) {
            this.resourceOwnerAccountName = resourceOwnerAccountName;
            return this;
        }
        public String getResourceOwnerAccountName() {
            return this.resourceOwnerAccountName;
        }

        public ListConsumeSummaryResponseBodyData setResourcePurchaseAccountId(String resourcePurchaseAccountId) {
            this.resourcePurchaseAccountId = resourcePurchaseAccountId;
            return this;
        }
        public String getResourcePurchaseAccountId() {
            return this.resourcePurchaseAccountId;
        }

        public ListConsumeSummaryResponseBodyData setResourcePurchaseAccountName(String resourcePurchaseAccountName) {
            this.resourcePurchaseAccountName = resourcePurchaseAccountName;
            return this;
        }
        public String getResourcePurchaseAccountName() {
            return this.resourcePurchaseAccountName;
        }

        public ListConsumeSummaryResponseBodyData setSavingPlanDeductAmount(String savingPlanDeductAmount) {
            this.savingPlanDeductAmount = savingPlanDeductAmount;
            return this;
        }
        public String getSavingPlanDeductAmount() {
            return this.savingPlanDeductAmount;
        }

        public ListConsumeSummaryResponseBodyData setSavingPlanDeductListPrice(String savingPlanDeductListPrice) {
            this.savingPlanDeductListPrice = savingPlanDeductListPrice;
            return this;
        }
        public String getSavingPlanDeductListPrice() {
            return this.savingPlanDeductListPrice;
        }

        public ListConsumeSummaryResponseBodyData setServiceEntity(String serviceEntity) {
            this.serviceEntity = serviceEntity;
            return this;
        }
        public String getServiceEntity() {
            return this.serviceEntity;
        }

        public ListConsumeSummaryResponseBodyData setSubscriptionDeductGrossAmount(String subscriptionDeductGrossAmount) {
            this.subscriptionDeductGrossAmount = subscriptionDeductGrossAmount;
            return this;
        }
        public String getSubscriptionDeductGrossAmount() {
            return this.subscriptionDeductGrossAmount;
        }

    }

}
