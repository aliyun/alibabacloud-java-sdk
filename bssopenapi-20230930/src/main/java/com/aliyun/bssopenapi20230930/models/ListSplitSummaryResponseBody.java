// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListSplitSummaryResponseBody extends TeaModel {
    /**
     * <p>The array of split bill summary records returned in the current request. This array may be empty if no matching records are found.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("Data")
    public java.util.List<ListSplitSummaryResponseBodyData> data;

    /**
     * <p>The maximum number of records per page for the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token used to query the next page. If the token is not empty, pass it as the NextToken parameter in the next request. If the token is empty or not returned, no more pages are available. Continue querying as long as the token is not empty, even if the number of returned records is less than MaxResults or the current page is empty.</p>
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
         * <p>The amount after coupon deduction. This value equals AmountAfterPromotionDeduction minus CouponAmount.</p>
         * 
         * <strong>example:</strong>
         * <p>85</p>
         */
        @NameInMap("AmountAfterCouponDeduction")
        public String amountAfterCouponDeduction;

        /**
         * <p>The amount after discount. This is the amount after official website discounts and contract discounts are applied, but before coupons are deducted. If the savings plan deduction data is complete, this value equals ListPrice minus SavingPlanDeductListPrice minus PromotionAmount. If the savings plan deduction list price is unavailable, this value equals ListPrice minus PromotionAmount.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("AmountAfterPromotionDeduction")
        public String amountAfterPromotionDeduction;

        /**
         * <p>The amount after savings plan deduction. This value equals ListPrice minus SavingPlanDeductListPrice. This field may be empty if no savings plan deduction data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("AmountAfterSavingPlanDeduction")
        public String amountAfterSavingPlanDeduction;

        /**
         * <p>The billing date. This is the date when the cloud service was consumed, in the yyyy-MM-dd format. This field has a value only when the data is aggregated by day.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-01</p>
         */
        @NameInMap("BillingDate")
        public String billingDate;

        /**
         * <p>The billing item code. This is the billing item to which the cloud resource expense belongs. Whether this field has a value depends on the split bill record and summary data.</p>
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
         * <p>The billing month. This is the month to which the expense belongs, in the yyyy-MM format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09</p>
         */
        @NameInMap("BillingMonth")
        public String billingMonth;

        /**
         * <p>The usage. This is the total usage that is billed. You must interpret this value in the context of the product, billing item, and unit. Do not directly add usage values if the units or billing rules differ.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("BillingQuantity")
        public String billingQuantity;

        /**
         * <p>The usage unit. This is used in conjunction with BillingQuantity.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("BillingQuantityUnit")
        public String billingQuantityUnit;

        /**
         * <p>The usage duration. This is the total duration of purchasing or using the cloud service. This field is used when the corresponding Billable methods include a duration component.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("ChargeDuration")
        public String chargeDuration;

        /**
         * <p>The duration unit. This is used in conjunction with ChargeDuration.</p>
         * 
         * <strong>example:</strong>
         * <p>Hours</p>
         */
        @NameInMap("ChargeDurationUnit")
        public String chargeDurationUnit;

        /**
         * <p>The display name of the billing method. The value is returned based on the language of the request, such as Subscription or Pay-as-you-go. To filter records, use Subscription or PayAsYouGo.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go</p>
         */
        @NameInMap("ChargeType")
        public String chargeType;

        /**
         * <p>The commodity code. This is the unique identifier of a specific commodity under a cloud service.</p>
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
         * <p>The display name of the transaction type. This identifies the transaction associated with the bill, such as new purchase, renewal, upgrade, downgrade, unsubscription, pay-as-you-go, or adjustment. Do not use the display name as the filter code for ConsumeType.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go</p>
         */
        @NameInMap("ConsumeType")
        public String consumeType;

        /**
         * <p>The cost category. This indicates the cost category and category value to which the record belongs. The value is returned as a string and can be empty. The specific content is subject to the bill record.</p>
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
         * <p>The currency of the amounts and prices.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>The financial unit name. A financial unit is used to group or classify expenses and must be maintained by the user.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("FinanceUnitName")
        public String financeUnitName;

        /**
         * <p>The identifier of the summary record. This is used as an opaque string and can be empty. This identifier may change when summary dimensions such as resource groups and tags change.</p>
         * 
         * <strong>example:</strong>
         * <p>example-split-summary-key</p>
         */
        @NameInMap("HashKey")
        public String hashKey;

        /**
         * <p>The instance ID at the billing granularity. This is the dimension used for cost statistics and aggregation when the cloud service generates bills. This ID may differ from the resource ID.</p>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-hangzhou-example</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The resource name. This is the custom name assigned to the cloud resource by the user. Whether this field has a value depends on whether the product and resource information can be obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>example-resource</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The instance specifications. This describes the specifications of the resource or billing item associated with the current record.</p>
         * 
         * <strong>example:</strong>
         * <p>example.spec</p>
         */
        @NameInMap("InstanceSpec")
        public String instanceSpec;

        /**
         * <p>The public IP address. This field is returned only if the product supports it and the relevant resource information can be obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        @NameInMap("InternetIp")
        public String internetIp;

        /**
         * <p>The private IP address. This field is returned only if the product supports it and the relevant resource information can be obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.10</p>
         */
        @NameInMap("IntranetIp")
        public String intranetIp;

        /**
         * <p>The display name of the line item type. This identifies the nature of the expense on the bill, such as subscription upfront fee, subscription unsubscription fee, pay-as-you-go fee, adjustment fee, or rounding fee. Do not use the display name as the filter code for LineItemType.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go fee</p>
         */
        @NameInMap("LineItemType")
        public String lineItemType;

        /**
         * <p>The total list price. This is the total list price of the selected configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("ListPrice")
        public String listPrice;

        /**
         * <p>The price unit. This is used in conjunction with ListUnitPrice.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY/GB</p>
         */
        @NameInMap("ListPriceUnit")
        public String listPriceUnit;

        /**
         * <p>The list unit price on the official website. Whether this field has a value depends on the split bill and summary data. Do not multiply the total usage by a single unit price to recalculate all bills.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ListUnitPrice")
        public String listUnitPrice;

        /**
         * <p>The product code. This is the unique identifier of a specific cloud service on Alibaba Cloud.</p>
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
         * <p>Object Storage Service</p>
         */
        @NameInMap("ProductName")
        public String productName;

        /**
         * <p>The discount amount. This is the total discount applied to the bill, including official website discounts and contract discounts.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PromotionAmount")
        public String promotionAmount;

        /**
         * <p>The purchase configuration for billable items, which describes the configurations related to the billable item.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample configuration</p>
         */
        @NameInMap("PurchaseConfiguration")
        public String purchaseConfiguration;

        /**
         * <p>The region code. This is the code of the logical region where the cloud resource is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionCode")
        public String regionCode;

        /**
         * <p>The region name. This indicates the region selected when the order was placed.</p>
         * 
         * <strong>example:</strong>
         * <p>China (Hangzhou)</p>
         */
        @NameInMap("RegionName")
        public String regionName;

        /**
         * <p>The payable amount, including tax. This is the actual amount the user must pay after all discounts, savings plan deductions, and coupons are applied. If all amount fields are populated, this value equals ListPrice minus SavingPlanDeductListPrice minus PromotionAmount minus CouponAmount. Use this field to verify expenses. If other amount fields are missing, do not treat null values as zeros to calculate the payable amount.</p>
         * 
         * <strong>example:</strong>
         * <p>85</p>
         */
        @NameInMap("RequireAmount")
        public String requireAmount;

        /**
         * <p>The resource group. This is the group to which the cloud resource belongs, as configured in the Resource Management console.</p>
         * 
         * <strong>example:</strong>
         * <p>production</p>
         */
        @NameInMap("ResourceGroup")
        public String resourceGroup;

        /**
         * <p>The resource ID. This is the identifier used to uniquely identify a resource in a cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The ID of the resource ownership account. This is the ID of the account that actually uses the resource, which may differ from the purchasing account.</p>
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
         * <p>The ID of the purchasing account. This is the ID of the account that purchased the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("ResourcePurchaseAccountId")
        public String resourcePurchaseAccountId;

        /**
         * <p>The name of the purchasing account.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:buyer@example.com">buyer@example.com</a></p>
         */
        @NameInMap("ResourcePurchaseAccountName")
        public String resourcePurchaseAccountName;

        /**
         * <p>The resource tag. This is the custom tag added to the Alibaba Cloud resource. The value is returned as a string and can be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>env prod</p>
         */
        @NameInMap("ResourceTag")
        public String resourceTag;

        /**
         * <p>The savings plan deduction amount. This is the committed spend consumed by the savings plan itself. This field has a different meaning from SavingPlanDeductListPrice. The two fields are not interchangeable, and this amount must not be deducted from the payable amount again.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SavingPlanDeductAmount")
        public String savingPlanDeductAmount;

        /**
         * <p>The total list price deducted by the savings plan. This is the total list price of the pay-as-you-go cloud resources that are offset by the savings plan.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SavingPlanDeductListPrice")
        public String savingPlanDeductListPrice;

        /**
         * <p>The service entity. This is the name of the company that provides the product or service. Alibaba Cloud offers a wide range of products, and some products may be provided by different companies.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample service entity</p>
         */
        @NameInMap("ServiceEntity")
        public String serviceEntity;

        /**
         * <p>The split item ID. This is the code that corresponds to the specific split granularity of the bill. For example, if OSS is split by bucket, this is the bucket code. This field may be empty for records that are not split.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("SplitItemId")
        public String splitItemId;

        /**
         * <p>The split item name. This is the name that corresponds to the specific split granularity of the bill.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("SplitItemName")
        public String splitItemName;

        /**
         * <p>The zone. A display name may be returned.</p>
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

        public ListSplitSummaryResponseBodyData setZone(String zone) {
            this.zone = zone;
            return this;
        }
        public String getZone() {
            return this.zone;
        }

    }

}
