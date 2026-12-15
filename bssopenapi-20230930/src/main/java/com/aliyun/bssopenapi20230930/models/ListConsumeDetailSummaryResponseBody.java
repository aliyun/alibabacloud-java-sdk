// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListConsumeDetailSummaryResponseBody extends TeaModel {
    /**
     * <p>The list of consumption bill summary records on the current page. An empty list is returned if no matching records are found within the query scope.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListConsumeDetailSummaryResponseBodyData> data;

    /**
     * <p>The maximum number of records per page for this query. The actual number of returned records is determined by the number of elements in Data.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The starting token for the next page. If a non-empty value is returned, pass it to the next request. An empty value indicates that the last page has been reached.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJwYWdlIjoyfQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID for this API call. You can provide this ID when troubleshooting issues.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-4ABC-8DEF-1234567890AB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListConsumeDetailSummaryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListConsumeDetailSummaryResponseBody self = new ListConsumeDetailSummaryResponseBody();
        return TeaModel.build(map, self);
    }

    public ListConsumeDetailSummaryResponseBody setData(java.util.List<ListConsumeDetailSummaryResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListConsumeDetailSummaryResponseBodyData> getData() {
        return this.data;
    }

    public ListConsumeDetailSummaryResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListConsumeDetailSummaryResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListConsumeDetailSummaryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListConsumeDetailSummaryResponseBodyData extends TeaModel {
        /**
         * <p>The amount after discount. The amount after deducting the portion covered by the savings plan and the bill discounts. This amount still includes the portion that can be deducted by coupons.</p>
         * <p>Amount after discount (AmountAfterDiscount) = Gross amount (GrossAmount) - Gross amount deducted by the savings plan (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount).</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AmountAfterDiscount")
        public String amountAfterDiscount;

        /**
         * <p>The amount after savings plan deduction. The remaining pay-as-you-go fees after deducting the list price of the portion covered by the savings plan from the gross amount.</p>
         * <p>Amount after savings plan deduction (AmountAfterSubscriptionDeduction) = Gross amount (GrossAmount) - Gross amount deducted by the savings plan (SubscriptionDeductGrossAmount).</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AmountAfterSubscriptionDeduction")
        public String amountAfterSubscriptionDeduction;

        /**
         * <p>The billing date. The date when the user incurred consumption by using the cloud product. The API uses the YYYY-MM-DD format. This field may be empty when summarized by month.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-08-06</p>
         */
        @NameInMap("BillingDate")
        public String billingDate;

        /**
         * <p>The billing formula. Describes how the list price of this record is calculated. The specific formula depends on the billing item.</p>
         * 
         * <strong>example:</strong>
         * <p>List price × Usage × Duration</p>
         */
        @NameInMap("BillingFormula")
        public String billingFormula;

        /**
         * <p>The billing item code, which identifies the billing item to which this cloud resource fee belongs. An example is the billing item code for the ECS instance type in the new bill.</p>
         * 
         * <strong>example:</strong>
         * <p>instance_type</p>
         */
        @NameInMap("BillingItemCode")
        public String billingItemCode;

        /**
         * <p>The billing item name, which is the name of the billing item to which this cloud resource fee belongs in the bill.</p>
         * 
         * <strong>example:</strong>
         * <p>Instance type</p>
         */
        @NameInMap("BillingItemName")
        public String billingItemName;

        /**
         * <p>The billing month. Corresponds to the billing month listed in the contract. The API uses the YYYY-MM format.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-08</p>
         */
        @NameInMap("BillingMonth")
        public String billingMonth;

        /**
         * <p>The duration. The duration involved in billing when purchasing or using the cloud product. If duration deduction occurs, the value is the duration before deduction minus the deducted duration. This field has a value only when the billing formula includes duration.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ChargeDuration")
        public String chargeDuration;

        /**
         * <p>The duration unit, which indicates the time unit used to measure ChargeDuration, such as hours or days.</p>
         * 
         * <strong>example:</strong>
         * <p>Hour</p>
         */
        @NameInMap("ChargeDurationUnit")
        public String chargeDurationUnit;

        /**
         * <p>The commodity code, used to uniquely identify the specific commodity sold under the cloud product.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("CommodityCode")
        public String commodityCode;

        /**
         * <p>The commodity name, which is the specific commodity name corresponding to CommodityCode under the cloud product.</p>
         * 
         * <strong>example:</strong>
         * <p>Elastic Compute Service (Pay-as-you-go)</p>
         */
        @NameInMap("CommodityName")
        public String commodityName;

        /**
         * <p>The transaction type. Indicates the transaction that generated the bill, including new purchase, renewal, downgrade, upgrade, unsubscription, exchange, fixed-fee installment, pay-as-you-go, and adjustment. For example, the transaction type for pay-as-you-go products is pay-as-you-go, and a subscription order that is refunded after payment corresponds to unsubscription.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go</p>
         */
        @NameInMap("ConsumeType")
        public String consumeType;

        /**
         * <p>The coupon deduction amount. The amount deducted by using coupons in the bill. This portion of the amount cannot be invoiced.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("CouponDeductionAmount")
        public String couponDeductionAmount;

        /**
         * <p>The pricing currency. The currency used for the list price. For example, CNY indicates Chinese Yuan.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>The discount amount. The total amount of discounts enjoyed by this bill, including official website discounts and contract discounts.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("DiscountAmount")
        public String discountAmount;

        /**
         * <p>The gross amount. The total amount calculated based on the list price, according to the resource configuration selected by the user and the corresponding billing formula.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("GrossAmount")
        public String grossAmount;

        /**
         * <p>The instance ID (billing granularity). Identifies the instance used by the cloud product to collect and aggregate fees. The billing granularity varies by product. If it is inconsistent with the resource management granularity, fees must be split to reconcile based on actual resources.</p>
         * 
         * <strong>example:</strong>
         * <p>i-example001</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The resource name. The custom name set by the user for the cloud resource, which is displayed as Resource Name in the bill details.</p>
         * 
         * <strong>example:</strong>
         * <p>example-resource</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The specification. Describes the specification corresponding to the billing item in the bill, such as the instance type of ECS.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.g6.xlarge</p>
         */
        @NameInMap("InstanceSpec")
        public String instanceSpec;

        /**
         * <p>The bill line item ID, used to identify the record in this summary. For examples, refer to the truncated format of the bill detail ID in the Help Center. The actual value is subject to the API response.</p>
         * 
         * <strong>example:</strong>
         * <p>202508_0103v1_001_0c89...</p>
         */
        @NameInMap("LineItemId")
        public String lineItemId;

        /**
         * <p>The fee type. Indicates the cause of the fee. For example, subscription prepaid fees correspond to the subscription payment made when placing an order, subscription postpaid fees correspond to the postpaid portion of a subscription, and subscription unsubscription fees correspond to refunds. Pay-as-you-go fees for cloud resources are generated based on actual usage within the billing cycle. Adjustment fees, rounding fees, minimum commitment and capping fees, and commission fees correspond to bill adjustments, settlement differences, contract agreements, and platform commissions, respectively.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go fee for cloud resources</p>
         */
        @NameInMap("LineItemType")
        public String lineItemType;

        /**
         * <p>The list price. The list unit price of the commodity, priced according to the price unit specified by ListPriceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ListPrice")
        public String listPrice;

        /**
         * <p>The price unit. Describes the unit used to price the list price. For example, CNY/instance/hour indicates the list price for running one instance for one hour.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY/instance/hour</p>
         */
        @NameInMap("ListPriceUnit")
        public String listPriceUnit;

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The payable amount (tax-inclusive): the actual amount payable by the user after enjoying savings plan deductions, discounts, and coupon deductions.</p>
         * <p>Payable amount = Gross amount (GrossAmount) - Gross amount deducted by the savings plan (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount) - Coupon deduction amount (CouponDeductionAmount).
         * &lt;props=&quot;intl&quot;&gt;The payable amount: the actual amount payable by the user after enjoying savings plan deductions, discounts, and coupon deductions. Taxes are listed separately as an independent fee type, so the payable amount in a single bill line is tax-exclusive.</p>
         * <p>Payable amount = Gross amount (GrossAmount) - Gross amount deducted by the savings plan (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount) - Coupon deduction amount (CouponDeductionAmount).</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("PayableAmount")
        public String payableAmount;

        /**
         * <p>The product code, used to uniquely identify the Alibaba Cloud product to which the fee belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("ProductCode")
        public String productCode;

        /**
         * <p>The product name, which is the name of the cloud product corresponding to ProductCode in the bill.</p>
         * 
         * <strong>example:</strong>
         * <p>Elastic Compute Service</p>
         */
        @NameInMap("ProductName")
        public String productName;

        /**
         * <p>The purchase configuration. Describes the configuration adopted when this billing item is billed, such as the selected instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>Instance type: ecs.g6.xlarge</p>
         */
        @NameInMap("PurchaseConfiguration")
        public String purchaseConfiguration;

        /**
         * <p>The region. For products deployed by region, this indicates the region selected when placing the order.</p>
         * 
         * <strong>example:</strong>
         * <p>China (Shanghai)</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The region code. The code of the logical region where the cloud resource is located. For example, the code for Beijing is cn-beijing, and the code for Shanghai is cn-shanghai.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionCode")
        public String regionCode;

        /**
         * <p>The resource ID. The unique identity that the cloud product or service will allocate during resource allocation for a specific resource, used to locate the actually used resource.</p>
         * 
         * <strong>example:</strong>
         * <p>i-example001</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The resource ownership account. The name of the account that actually uses the resource instance, which may be different from the account that purchased the resource.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:owner@example.com">owner@example.com</a></p>
         */
        @NameInMap("ResourceOwnerAccount")
        public String resourceOwnerAccount;

        /**
         * <p>The resource ownership account ID. The identity of the account that actually uses the resource instance. The purchaser and the user can be different accounts.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123457</p>
         */
        @NameInMap("ResourceOwnerAccountId")
        public String resourceOwnerAccountId;

        /**
         * <p>The account that purchased the resource. The name of the Alibaba Cloud account used to purchase the resource instance.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:buyer@example.com">buyer@example.com</a></p>
         */
        @NameInMap("ResourcePurchaseAccount")
        public String resourcePurchaseAccount;

        /**
         * <p>The ID of the account that purchased the resource. Identifies the Alibaba Cloud account that purchased the resource instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("ResourcePurchaseAccountId")
        public String resourcePurchaseAccountId;

        /**
         * <p>The service entity. The name of the company that provides the cloud product or service. Different products may be provided by different companies.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Computing Ltd</p>
         */
        @NameInMap("ServiceEntity")
        public String serviceEntity;

        /**
         * <p>The savings plan deduction amount. The committed amount actually consumed by the savings plan to cover this pay-as-you-go fee, calculated based on the savings plan discount.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("SubscriptionDeductAmount")
        public String subscriptionDeductAmount;

        /**
         * <p>The gross amount deducted by the savings plan. The amount of pay-as-you-go resource fees covered by the savings plan, converted based on the original list price of the resources.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("SubscriptionDeductGrossAmount")
        public String subscriptionDeductGrossAmount;

        /**
         * <p>The usage. The actual quantity involved in billing after purchasing or using the cloud product. If usage is deducted by using a resource plan or free quota, the value is the usage before deduction minus the deducted usage.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Usage")
        public String usage;

        /**
         * <p>The usage unit, which indicates the unit of measurement used for Usage. For example, when measured by the number of instances, the unit is instance.</p>
         * 
         * <strong>example:</strong>
         * <p>Instance</p>
         */
        @NameInMap("UsageUnit")
        public String usageUnit;

        public static ListConsumeDetailSummaryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListConsumeDetailSummaryResponseBodyData self = new ListConsumeDetailSummaryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListConsumeDetailSummaryResponseBodyData setAmountAfterDiscount(String amountAfterDiscount) {
            this.amountAfterDiscount = amountAfterDiscount;
            return this;
        }
        public String getAmountAfterDiscount() {
            return this.amountAfterDiscount;
        }

        public ListConsumeDetailSummaryResponseBodyData setAmountAfterSubscriptionDeduction(String amountAfterSubscriptionDeduction) {
            this.amountAfterSubscriptionDeduction = amountAfterSubscriptionDeduction;
            return this;
        }
        public String getAmountAfterSubscriptionDeduction() {
            return this.amountAfterSubscriptionDeduction;
        }

        public ListConsumeDetailSummaryResponseBodyData setBillingDate(String billingDate) {
            this.billingDate = billingDate;
            return this;
        }
        public String getBillingDate() {
            return this.billingDate;
        }

        public ListConsumeDetailSummaryResponseBodyData setBillingFormula(String billingFormula) {
            this.billingFormula = billingFormula;
            return this;
        }
        public String getBillingFormula() {
            return this.billingFormula;
        }

        public ListConsumeDetailSummaryResponseBodyData setBillingItemCode(String billingItemCode) {
            this.billingItemCode = billingItemCode;
            return this;
        }
        public String getBillingItemCode() {
            return this.billingItemCode;
        }

        public ListConsumeDetailSummaryResponseBodyData setBillingItemName(String billingItemName) {
            this.billingItemName = billingItemName;
            return this;
        }
        public String getBillingItemName() {
            return this.billingItemName;
        }

        public ListConsumeDetailSummaryResponseBodyData setBillingMonth(String billingMonth) {
            this.billingMonth = billingMonth;
            return this;
        }
        public String getBillingMonth() {
            return this.billingMonth;
        }

        public ListConsumeDetailSummaryResponseBodyData setChargeDuration(String chargeDuration) {
            this.chargeDuration = chargeDuration;
            return this;
        }
        public String getChargeDuration() {
            return this.chargeDuration;
        }

        public ListConsumeDetailSummaryResponseBodyData setChargeDurationUnit(String chargeDurationUnit) {
            this.chargeDurationUnit = chargeDurationUnit;
            return this;
        }
        public String getChargeDurationUnit() {
            return this.chargeDurationUnit;
        }

        public ListConsumeDetailSummaryResponseBodyData setCommodityCode(String commodityCode) {
            this.commodityCode = commodityCode;
            return this;
        }
        public String getCommodityCode() {
            return this.commodityCode;
        }

        public ListConsumeDetailSummaryResponseBodyData setCommodityName(String commodityName) {
            this.commodityName = commodityName;
            return this;
        }
        public String getCommodityName() {
            return this.commodityName;
        }

        public ListConsumeDetailSummaryResponseBodyData setConsumeType(String consumeType) {
            this.consumeType = consumeType;
            return this;
        }
        public String getConsumeType() {
            return this.consumeType;
        }

        public ListConsumeDetailSummaryResponseBodyData setCouponDeductionAmount(String couponDeductionAmount) {
            this.couponDeductionAmount = couponDeductionAmount;
            return this;
        }
        public String getCouponDeductionAmount() {
            return this.couponDeductionAmount;
        }

        public ListConsumeDetailSummaryResponseBodyData setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public ListConsumeDetailSummaryResponseBodyData setDiscountAmount(String discountAmount) {
            this.discountAmount = discountAmount;
            return this;
        }
        public String getDiscountAmount() {
            return this.discountAmount;
        }

        public ListConsumeDetailSummaryResponseBodyData setGrossAmount(String grossAmount) {
            this.grossAmount = grossAmount;
            return this;
        }
        public String getGrossAmount() {
            return this.grossAmount;
        }

        public ListConsumeDetailSummaryResponseBodyData setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListConsumeDetailSummaryResponseBodyData setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListConsumeDetailSummaryResponseBodyData setInstanceSpec(String instanceSpec) {
            this.instanceSpec = instanceSpec;
            return this;
        }
        public String getInstanceSpec() {
            return this.instanceSpec;
        }

        public ListConsumeDetailSummaryResponseBodyData setLineItemId(String lineItemId) {
            this.lineItemId = lineItemId;
            return this;
        }
        public String getLineItemId() {
            return this.lineItemId;
        }

        public ListConsumeDetailSummaryResponseBodyData setLineItemType(String lineItemType) {
            this.lineItemType = lineItemType;
            return this;
        }
        public String getLineItemType() {
            return this.lineItemType;
        }

        public ListConsumeDetailSummaryResponseBodyData setListPrice(String listPrice) {
            this.listPrice = listPrice;
            return this;
        }
        public String getListPrice() {
            return this.listPrice;
        }

        public ListConsumeDetailSummaryResponseBodyData setListPriceUnit(String listPriceUnit) {
            this.listPriceUnit = listPriceUnit;
            return this;
        }
        public String getListPriceUnit() {
            return this.listPriceUnit;
        }

        public ListConsumeDetailSummaryResponseBodyData setPayableAmount(String payableAmount) {
            this.payableAmount = payableAmount;
            return this;
        }
        public String getPayableAmount() {
            return this.payableAmount;
        }

        public ListConsumeDetailSummaryResponseBodyData setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListConsumeDetailSummaryResponseBodyData setProductName(String productName) {
            this.productName = productName;
            return this;
        }
        public String getProductName() {
            return this.productName;
        }

        public ListConsumeDetailSummaryResponseBodyData setPurchaseConfiguration(String purchaseConfiguration) {
            this.purchaseConfiguration = purchaseConfiguration;
            return this;
        }
        public String getPurchaseConfiguration() {
            return this.purchaseConfiguration;
        }

        public ListConsumeDetailSummaryResponseBodyData setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListConsumeDetailSummaryResponseBodyData setRegionCode(String regionCode) {
            this.regionCode = regionCode;
            return this;
        }
        public String getRegionCode() {
            return this.regionCode;
        }

        public ListConsumeDetailSummaryResponseBodyData setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public ListConsumeDetailSummaryResponseBodyData setResourceOwnerAccount(String resourceOwnerAccount) {
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }
        public String getResourceOwnerAccount() {
            return this.resourceOwnerAccount;
        }

        public ListConsumeDetailSummaryResponseBodyData setResourceOwnerAccountId(String resourceOwnerAccountId) {
            this.resourceOwnerAccountId = resourceOwnerAccountId;
            return this;
        }
        public String getResourceOwnerAccountId() {
            return this.resourceOwnerAccountId;
        }

        public ListConsumeDetailSummaryResponseBodyData setResourcePurchaseAccount(String resourcePurchaseAccount) {
            this.resourcePurchaseAccount = resourcePurchaseAccount;
            return this;
        }
        public String getResourcePurchaseAccount() {
            return this.resourcePurchaseAccount;
        }

        public ListConsumeDetailSummaryResponseBodyData setResourcePurchaseAccountId(String resourcePurchaseAccountId) {
            this.resourcePurchaseAccountId = resourcePurchaseAccountId;
            return this;
        }
        public String getResourcePurchaseAccountId() {
            return this.resourcePurchaseAccountId;
        }

        public ListConsumeDetailSummaryResponseBodyData setServiceEntity(String serviceEntity) {
            this.serviceEntity = serviceEntity;
            return this;
        }
        public String getServiceEntity() {
            return this.serviceEntity;
        }

        public ListConsumeDetailSummaryResponseBodyData setSubscriptionDeductAmount(String subscriptionDeductAmount) {
            this.subscriptionDeductAmount = subscriptionDeductAmount;
            return this;
        }
        public String getSubscriptionDeductAmount() {
            return this.subscriptionDeductAmount;
        }

        public ListConsumeDetailSummaryResponseBodyData setSubscriptionDeductGrossAmount(String subscriptionDeductGrossAmount) {
            this.subscriptionDeductGrossAmount = subscriptionDeductGrossAmount;
            return this;
        }
        public String getSubscriptionDeductGrossAmount() {
            return this.subscriptionDeductGrossAmount;
        }

        public ListConsumeDetailSummaryResponseBodyData setUsage(String usage) {
            this.usage = usage;
            return this;
        }
        public String getUsage() {
            return this.usage;
        }

        public ListConsumeDetailSummaryResponseBodyData setUsageUnit(String usageUnit) {
            this.usageUnit = usageUnit;
            return this;
        }
        public String getUsageUnit() {
            return this.usageUnit;
        }

    }

}
