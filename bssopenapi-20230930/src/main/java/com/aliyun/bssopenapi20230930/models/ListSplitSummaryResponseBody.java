// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListSplitSummaryResponseBody extends TeaModel {
    /**
     * <p>The array of split bill summary records returned in this request. It may be empty if no matching records are found.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("Data")
    public java.util.List<ListSplitSummaryResponseBodyData> data;

    /**
     * <p>The maximum number of records per page used in this query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for querying the next page. If it is not empty, use it as the NextToken for the next request. If it is empty or not returned, the pagination ends. Even if the actual number of returned records is less than MaxResults or the current page is empty, you must continue querying as long as the token is not empty.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-token-example</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request, which is used to locate the request.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListSplitSummaryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSplitSummaryResponseBody self = new ListSplitSummaryResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSplitSummaryResponseBody setData(java.util.List<ListSplitSummaryResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListSplitSummaryResponseBodyData> getData() {
        return this.data;
    }

    public ListSplitSummaryResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSplitSummaryResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSplitSummaryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListSplitSummaryResponseBodyData extends TeaModel {
        /**
         * <p>The amount after coupon deduction, which equals AmountAfterPromotionDeduction minus CouponAmount.</p>
         * 
         * <strong>example:</strong>
         * <p>85</p>
         */
        @NameInMap("AmountAfterCouponDeduction")
        public String amountAfterCouponDeduction;

        /**
         * <p>The amount after discount deduction, which is the amount after official website discounts and contract discounts are applied, but before coupon deductions. When savings plan deduction data is complete, it equals ListPrice minus SavingPlanDeductListPrice minus PromotionAmount. When the savings plan deduction list price is unavailable, it is calculated as ListPrice minus PromotionAmount.</p>
         * 
         * <strong>example:</strong>
         * <p>70</p>
         */
        @NameInMap("AmountAfterPromotionDeduction")
        public String amountAfterPromotionDeduction;

        /**
         * <p>The amount after savings plan deduction, which equals ListPrice minus SavingPlanDeductListPrice. It may be empty when there is no savings plan deduction data.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("AmountAfterSavingPlanDeduction")
        public String amountAfterSavingPlanDeduction;

        /**
         * <p>The amount after subscription deduction, which is the list price minus the list price deducted by subscriptions, without deducting discounts or coupons.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("AmountAfterSubscriptionDeduction")
        public String amountAfterSubscriptionDeduction;

        /**
         * <p>The billing date, which is the date when the user consumed the cloud service. The format is yyyy-MM-dd. It has a value only when the data is aggregated by day.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-01</p>
         */
        @NameInMap("BillingDate")
        public String billingDate;

        /**
         * <p>The billing item code, which is the billing item to which the cloud resource expenses belong. Whether it has a value depends on the split bill records and summary data.</p>
         * 
         * <strong>example:</strong>
         * <p>example_billing_item</p>
         */
        @NameInMap("BillingItemCode")
        public String billingItemCode;

        /**
         * <p>The billing item name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample billing item</p>
         */
        @NameInMap("BillingItemName")
        public String billingItemName;

        /**
         * <p>The billing month, which is the month to which the expenses belong. The format is yyyy-MM.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09</p>
         */
        @NameInMap("BillingMonth")
        public String billingMonth;

        /**
         * <p>The usage, which is the total usage that is ultimately billed. It must be understood in combination with the product, billing item, and unit. Do not directly add usages if the units or billing rules are different.</p>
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
         * <p>The duration, which is the total duration of purchasing or using cloud products. It is used when the corresponding billing method includes duration.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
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
         * <p>The display name of the billing method, returned in the requested language, such as Subscription or Pay-As-You-Go. Use Subscription or PayAsYouGo for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go</p>
         */
        @NameInMap("ChargeType")
        public String chargeType;

        /**
         * <p>The commodity code, which is the unique identifier of a specific commodity under a cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>oss</p>
         */
        @NameInMap("CommodityCode")
        public String commodityCode;

        /**
         * <p>The commodity name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample commodity</p>
         */
        @NameInMap("CommodityName")
        public String commodityName;

        /**
         * <p>The display name of the transaction type, which identifies the transaction corresponding to the bill, such as new purchase, renewal, upgrade, downgrade, unsubscription, pay-as-you-go, and adjustment. Do not use the display name as the ConsumeType filter code.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go</p>
         */
        @NameInMap("ConsumeType")
        public String consumeType;

        /**
         * <p>The cost category, which indicates the cost category and category value that the record belongs to. It is returned as a string. The specific content is subject to the bill record and can be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;business&quot;:&quot;commerce&quot;}</p>
         */
        @NameInMap("CostCategories")
        public String costCategories;

        /**
         * <p>The coupon deduction amount. This amount cannot be used for invoicing.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("CouponAmount")
        public String couponAmount;

        /**
         * <p>The currency corresponding to the amounts and prices.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>The name of the financial unit. A financial unit is a unit used to group or classify expenses and must be maintained by the user.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("FinanceUnitName")
        public String financeUnitName;

        /**
         * <p>The identifier of the summary record, used as an opaque string. It can be empty. This identifier may change when summary dimensions such as resource groups and tags change.</p>
         * 
         * <strong>example:</strong>
         * <p>example-split-summary-key</p>
         */
        @NameInMap("HashKey")
        public String hashKey;

        /**
         * <p>The instance ID at the billing granularity, which is the dimension for cost statistics and aggregation when a cloud service generates bills. It may differ from the resource ID.</p>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-hangzhou-example</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The resource name, which is the custom name given to the cloud resource by the user. Whether it has a value depends on whether the product and resource information can be obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>example-resource</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The specifications, which describe the specifications of the resource or billing item associated with this record.</p>
         * 
         * <strong>example:</strong>
         * <p>example.spec</p>
         */
        @NameInMap("InstanceSpec")
        public String instanceSpec;

        /**
         * <p>The public IP address. It is returned only when the product supports it and the relevant resource information can be obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        @NameInMap("InternetIp")
        public String internetIp;

        /**
         * <p>The private IP address. It is returned only when the product supports it and the relevant resource information can be obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.10</p>
         */
        @NameInMap("IntranetIp")
        public String intranetIp;

        /**
         * <p>The display name of the line item type, which identifies the nature of the expenses generated by the bill, such as subscription prepaid fees, subscription unsubscription fees, pay-as-you-go fees for cloud resources, adjustment fees, and round-down fees. Do not use the display name as the LineItemType filter code.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go fees for cloud resources</p>
         */
        @NameInMap("LineItemType")
        public String lineItemType;

        /**
         * <p>The total list price, which is the total list price of the selected configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("ListPrice")
        public String listPrice;

        /**
         * <p>The price unit, used in conjunction with ListUnitPrice.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY/GB</p>
         */
        @NameInMap("ListPriceUnit")
        public String listPriceUnit;

        /**
         * <p>The list price on the official website, which is the list unit price of the commodity. Whether it has a value depends on the split bill and summary data. Do not multiply the total usage by a unit price to recalculate all bills.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ListUnitPrice")
        public String listUnitPrice;

        /**
         * <p>The product code, which is the unique identifier of a specific cloud service on Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>oss</p>
         */
        @NameInMap("ProductCode")
        public String productCode;

        /**
         * <p>The product name.</p>
         * 
         * <strong>example:</strong>
         * <p>Object Storage Service (OSS)</p>
         */
        @NameInMap("ProductName")
        public String productName;

        /**
         * <p>The discount amount, which is the total discount applied to the bill, including official website discounts and contract discounts.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PromotionAmount")
        public String promotionAmount;

        /**
         * <p>The billable item configuration, which describes the configurations related to this billable item.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample configuration</p>
         */
        @NameInMap("PurchaseConfiguration")
        public String purchaseConfiguration;

        /**
         * <p>The region code, which is the logical region code where the cloud resource is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionCode")
        public String regionCode;

        /**
         * <p>The region name, which indicates the region selected when the order was placed.</p>
         * 
         * <strong>example:</strong>
         * <p>China (Hangzhou)</p>
         */
        @NameInMap("RegionName")
        public String regionName;

        /**
         * <p>The payable amount (tax-inclusive), which is the actual amount the user needs to pay after various discounts, savings plan deductions, and coupons are applied. When all amounts are complete, it equals ListPrice minus SavingPlanDeductListPrice minus PromotionAmount minus CouponAmount. Use this field for expense verification. If other amount fields are missing, do not treat null values as zero to calculate the payable amount.</p>
         * 
         * <strong>example:</strong>
         * <p>75</p>
         */
        @NameInMap("RequireAmount")
        public String requireAmount;

        /**
         * <p>The resource group, which is the group where cloud resources are placed as configured by the user in the Resource Management console.</p>
         * 
         * <strong>example:</strong>
         * <p>production</p>
         */
        @NameInMap("ResourceGroup")
        public String resourceGroup;

        /**
         * <p>The resource ID, which is the identifier used to uniquely identify a resource in a cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The ID of the resource ownership account, which is the ID of the account that actually uses the resource. It may differ from the purchaser account.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("ResourceOwnerAccountId")
        public String resourceOwnerAccountId;

        /**
         * <p>The name of the resource ownership account.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:owner@example.com">owner@example.com</a></p>
         */
        @NameInMap("ResourceOwnerAccountName")
        public String resourceOwnerAccountName;

        /**
         * <p>The ID of the resource purchaser account, which is the ID of the account that purchased the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("ResourcePurchaseAccountId")
        public String resourcePurchaseAccountId;

        /**
         * <p>The name of the resource purchaser account.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:buyer@example.com">buyer@example.com</a></p>
         */
        @NameInMap("ResourcePurchaseAccountName")
        public String resourcePurchaseAccountName;

        /**
         * <p>The resource tag, which is a custom tag applied to Alibaba Cloud resources by the user. It is returned as a string and can be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>env prod</p>
         */
        @NameInMap("ResourceTag")
        public String resourceTag;

        /**
         * <p>The savings plan deduction amount, which is the committed spend consumed by the savings plan itself. It has a different meaning from SavingPlanDeductListPrice, cannot be used interchangeably, and should not be deducted from the payable amount again.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SavingPlanDeductAmount")
        public String savingPlanDeductAmount;

        /**
         * <p>The list price deducted by subscriptions, which is the total list price of pay-as-you-go cloud resources deducted when subscriptions (savings plans) are applied.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SavingPlanDeductListPrice")
        public String savingPlanDeductListPrice;

        /**
         * <p>The service entity, which is the name of the company that provides the product or service. Alibaba Cloud sells a wide range of products, and some products may be provided by different companies.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample service entity</p>
         */
        @NameInMap("ServiceEntity")
        public String serviceEntity;

        /**
         * <p>The split item ID, which is the code corresponding to the specific split granularity of the bill. For example, when OSS is split by bucket, this is the bucket code. It may be empty for records that are not split.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("SplitItemId")
        public String splitItemId;

        /**
         * <p>The split item name, which is the name corresponding to the specific split granularity of the bill.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("SplitItemName")
        public String splitItemName;

        /**
         * <p>The total list price deducted by subscriptions, which is the sum of the list prices deducted by SPNs and amount-based credits.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("SubscriptionDeductGrossAmount")
        public String subscriptionDeductGrossAmount;

        /**
         * <p>The zone. The display name may be returned.</p>
         * 
         * <strong>example:</strong>
         * <p>China (Hangzhou) Zone I</p>
         */
        @NameInMap("Zone")
        public String zone;

        public static ListSplitSummaryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListSplitSummaryResponseBodyData self = new ListSplitSummaryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListSplitSummaryResponseBodyData setAmountAfterCouponDeduction(String amountAfterCouponDeduction) {
            this.amountAfterCouponDeduction = amountAfterCouponDeduction;
            return this;
        }
        public String getAmountAfterCouponDeduction() {
            return this.amountAfterCouponDeduction;
        }

        public ListSplitSummaryResponseBodyData setAmountAfterPromotionDeduction(String amountAfterPromotionDeduction) {
            this.amountAfterPromotionDeduction = amountAfterPromotionDeduction;
            return this;
        }
        public String getAmountAfterPromotionDeduction() {
            return this.amountAfterPromotionDeduction;
        }

        public ListSplitSummaryResponseBodyData setAmountAfterSavingPlanDeduction(String amountAfterSavingPlanDeduction) {
            this.amountAfterSavingPlanDeduction = amountAfterSavingPlanDeduction;
            return this;
        }
        public String getAmountAfterSavingPlanDeduction() {
            return this.amountAfterSavingPlanDeduction;
        }

        public ListSplitSummaryResponseBodyData setAmountAfterSubscriptionDeduction(String amountAfterSubscriptionDeduction) {
            this.amountAfterSubscriptionDeduction = amountAfterSubscriptionDeduction;
            return this;
        }
        public String getAmountAfterSubscriptionDeduction() {
            return this.amountAfterSubscriptionDeduction;
        }

        public ListSplitSummaryResponseBodyData setBillingDate(String billingDate) {
            this.billingDate = billingDate;
            return this;
        }
        public String getBillingDate() {
            return this.billingDate;
        }

        public ListSplitSummaryResponseBodyData setBillingItemCode(String billingItemCode) {
            this.billingItemCode = billingItemCode;
            return this;
        }
        public String getBillingItemCode() {
            return this.billingItemCode;
        }

        public ListSplitSummaryResponseBodyData setBillingItemName(String billingItemName) {
            this.billingItemName = billingItemName;
            return this;
        }
        public String getBillingItemName() {
            return this.billingItemName;
        }

        public ListSplitSummaryResponseBodyData setBillingMonth(String billingMonth) {
            this.billingMonth = billingMonth;
            return this;
        }
        public String getBillingMonth() {
            return this.billingMonth;
        }

        public ListSplitSummaryResponseBodyData setBillingQuantity(String billingQuantity) {
            this.billingQuantity = billingQuantity;
            return this;
        }
        public String getBillingQuantity() {
            return this.billingQuantity;
        }

        public ListSplitSummaryResponseBodyData setBillingQuantityUnit(String billingQuantityUnit) {
            this.billingQuantityUnit = billingQuantityUnit;
            return this;
        }
        public String getBillingQuantityUnit() {
            return this.billingQuantityUnit;
        }

        public ListSplitSummaryResponseBodyData setChargeDuration(String chargeDuration) {
            this.chargeDuration = chargeDuration;
            return this;
        }
        public String getChargeDuration() {
            return this.chargeDuration;
        }

        public ListSplitSummaryResponseBodyData setChargeDurationUnit(String chargeDurationUnit) {
            this.chargeDurationUnit = chargeDurationUnit;
            return this;
        }
        public String getChargeDurationUnit() {
            return this.chargeDurationUnit;
        }

        public ListSplitSummaryResponseBodyData setChargeType(String chargeType) {
            this.chargeType = chargeType;
            return this;
        }
        public String getChargeType() {
            return this.chargeType;
        }

        public ListSplitSummaryResponseBodyData setCommodityCode(String commodityCode) {
            this.commodityCode = commodityCode;
            return this;
        }
        public String getCommodityCode() {
            return this.commodityCode;
        }

        public ListSplitSummaryResponseBodyData setCommodityName(String commodityName) {
            this.commodityName = commodityName;
            return this;
        }
        public String getCommodityName() {
            return this.commodityName;
        }

        public ListSplitSummaryResponseBodyData setConsumeType(String consumeType) {
            this.consumeType = consumeType;
            return this;
        }
        public String getConsumeType() {
            return this.consumeType;
        }

        public ListSplitSummaryResponseBodyData setCostCategories(String costCategories) {
            this.costCategories = costCategories;
            return this;
        }
        public String getCostCategories() {
            return this.costCategories;
        }

        public ListSplitSummaryResponseBodyData setCouponAmount(String couponAmount) {
            this.couponAmount = couponAmount;
            return this;
        }
        public String getCouponAmount() {
            return this.couponAmount;
        }

        public ListSplitSummaryResponseBodyData setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public ListSplitSummaryResponseBodyData setFinanceUnitName(String financeUnitName) {
            this.financeUnitName = financeUnitName;
            return this;
        }
        public String getFinanceUnitName() {
            return this.financeUnitName;
        }

        public ListSplitSummaryResponseBodyData setHashKey(String hashKey) {
            this.hashKey = hashKey;
            return this;
        }
        public String getHashKey() {
            return this.hashKey;
        }

        public ListSplitSummaryResponseBodyData setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListSplitSummaryResponseBodyData setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListSplitSummaryResponseBodyData setInstanceSpec(String instanceSpec) {
            this.instanceSpec = instanceSpec;
            return this;
        }
        public String getInstanceSpec() {
            return this.instanceSpec;
        }

        public ListSplitSummaryResponseBodyData setInternetIp(String internetIp) {
            this.internetIp = internetIp;
            return this;
        }
        public String getInternetIp() {
            return this.internetIp;
        }

        public ListSplitSummaryResponseBodyData setIntranetIp(String intranetIp) {
            this.intranetIp = intranetIp;
            return this;
        }
        public String getIntranetIp() {
            return this.intranetIp;
        }

        public ListSplitSummaryResponseBodyData setLineItemType(String lineItemType) {
            this.lineItemType = lineItemType;
            return this;
        }
        public String getLineItemType() {
            return this.lineItemType;
        }

        public ListSplitSummaryResponseBodyData setListPrice(String listPrice) {
            this.listPrice = listPrice;
            return this;
        }
        public String getListPrice() {
            return this.listPrice;
        }

        public ListSplitSummaryResponseBodyData setListPriceUnit(String listPriceUnit) {
            this.listPriceUnit = listPriceUnit;
            return this;
        }
        public String getListPriceUnit() {
            return this.listPriceUnit;
        }

        public ListSplitSummaryResponseBodyData setListUnitPrice(String listUnitPrice) {
            this.listUnitPrice = listUnitPrice;
            return this;
        }
        public String getListUnitPrice() {
            return this.listUnitPrice;
        }

        public ListSplitSummaryResponseBodyData setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListSplitSummaryResponseBodyData setProductName(String productName) {
            this.productName = productName;
            return this;
        }
        public String getProductName() {
            return this.productName;
        }

        public ListSplitSummaryResponseBodyData setPromotionAmount(String promotionAmount) {
            this.promotionAmount = promotionAmount;
            return this;
        }
        public String getPromotionAmount() {
            return this.promotionAmount;
        }

        public ListSplitSummaryResponseBodyData setPurchaseConfiguration(String purchaseConfiguration) {
            this.purchaseConfiguration = purchaseConfiguration;
            return this;
        }
        public String getPurchaseConfiguration() {
            return this.purchaseConfiguration;
        }

        public ListSplitSummaryResponseBodyData setRegionCode(String regionCode) {
            this.regionCode = regionCode;
            return this;
        }
        public String getRegionCode() {
            return this.regionCode;
        }

        public ListSplitSummaryResponseBodyData setRegionName(String regionName) {
            this.regionName = regionName;
            return this;
        }
        public String getRegionName() {
            return this.regionName;
        }

        public ListSplitSummaryResponseBodyData setRequireAmount(String requireAmount) {
            this.requireAmount = requireAmount;
            return this;
        }
        public String getRequireAmount() {
            return this.requireAmount;
        }

        public ListSplitSummaryResponseBodyData setResourceGroup(String resourceGroup) {
            this.resourceGroup = resourceGroup;
            return this;
        }
        public String getResourceGroup() {
            return this.resourceGroup;
        }

        public ListSplitSummaryResponseBodyData setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public ListSplitSummaryResponseBodyData setResourceOwnerAccountId(String resourceOwnerAccountId) {
            this.resourceOwnerAccountId = resourceOwnerAccountId;
            return this;
        }
        public String getResourceOwnerAccountId() {
            return this.resourceOwnerAccountId;
        }

        public ListSplitSummaryResponseBodyData setResourceOwnerAccountName(String resourceOwnerAccountName) {
            this.resourceOwnerAccountName = resourceOwnerAccountName;
            return this;
        }
        public String getResourceOwnerAccountName() {
            return this.resourceOwnerAccountName;
        }

        public ListSplitSummaryResponseBodyData setResourcePurchaseAccountId(String resourcePurchaseAccountId) {
            this.resourcePurchaseAccountId = resourcePurchaseAccountId;
            return this;
        }
        public String getResourcePurchaseAccountId() {
            return this.resourcePurchaseAccountId;
        }

        public ListSplitSummaryResponseBodyData setResourcePurchaseAccountName(String resourcePurchaseAccountName) {
            this.resourcePurchaseAccountName = resourcePurchaseAccountName;
            return this;
        }
        public String getResourcePurchaseAccountName() {
            return this.resourcePurchaseAccountName;
        }

        public ListSplitSummaryResponseBodyData setResourceTag(String resourceTag) {
            this.resourceTag = resourceTag;
            return this;
        }
        public String getResourceTag() {
            return this.resourceTag;
        }

        public ListSplitSummaryResponseBodyData setSavingPlanDeductAmount(String savingPlanDeductAmount) {
            this.savingPlanDeductAmount = savingPlanDeductAmount;
            return this;
        }
        public String getSavingPlanDeductAmount() {
            return this.savingPlanDeductAmount;
        }

        public ListSplitSummaryResponseBodyData setSavingPlanDeductListPrice(String savingPlanDeductListPrice) {
            this.savingPlanDeductListPrice = savingPlanDeductListPrice;
            return this;
        }
        public String getSavingPlanDeductListPrice() {
            return this.savingPlanDeductListPrice;
        }

        public ListSplitSummaryResponseBodyData setServiceEntity(String serviceEntity) {
            this.serviceEntity = serviceEntity;
            return this;
        }
        public String getServiceEntity() {
            return this.serviceEntity;
        }

        public ListSplitSummaryResponseBodyData setSplitItemId(String splitItemId) {
            this.splitItemId = splitItemId;
            return this;
        }
        public String getSplitItemId() {
            return this.splitItemId;
        }

        public ListSplitSummaryResponseBodyData setSplitItemName(String splitItemName) {
            this.splitItemName = splitItemName;
            return this;
        }
        public String getSplitItemName() {
            return this.splitItemName;
        }

        public ListSplitSummaryResponseBodyData setSubscriptionDeductGrossAmount(String subscriptionDeductGrossAmount) {
            this.subscriptionDeductGrossAmount = subscriptionDeductGrossAmount;
            return this;
        }
        public String getSubscriptionDeductGrossAmount() {
            return this.subscriptionDeductGrossAmount;
        }

        public ListSplitSummaryResponseBodyData setZone(String zone) {
            this.zone = zone;
            return this;
        }
        public String getZone() {
            return this.zone;
        }

    }

}
