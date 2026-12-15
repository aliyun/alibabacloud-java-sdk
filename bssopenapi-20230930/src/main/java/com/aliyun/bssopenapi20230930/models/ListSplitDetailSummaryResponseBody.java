// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListSplitDetailSummaryResponseBody extends TeaModel {
    /**
     * <p>The split bill summary records on the current page. Each record corresponds to a split bill summary result at the selected daily or monthly granularity.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListSplitDetailSummaryResponseBodyData> data;

    /**
     * <p>The maximum number of records returned per page for this query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor for the next page. An empty value indicates that the last page has been reached.</p>
     * 
     * <strong>example:</strong>
     * <p>example-next-token</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier for this API request. You can provide this value when troubleshooting issues.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListSplitDetailSummaryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSplitDetailSummaryResponseBody self = new ListSplitDetailSummaryResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSplitDetailSummaryResponseBody setData(java.util.List<ListSplitDetailSummaryResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListSplitDetailSummaryResponseBodyData> getData() {
        return this.data;
    }

    public ListSplitDetailSummaryResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSplitDetailSummaryResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSplitDetailSummaryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListSplitDetailSummaryResponseBodyData extends TeaModel {
        /**
         * <p>The amount after discount. The amount after deducting the subscription-covered portion and bill discounts, which still includes the portion that can be offset by coupons.
         * Amount after discount (AmountAfterDiscount) = Gross amount (GrossAmount) - Subscription deducted gross amount (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount).</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AmountAfterDiscount")
        public String amountAfterDiscount;

        /**
         * <p>The amount after subscription deduction. The remaining pay-as-you-go costs after deducting the gross amount of the subscription-covered portion from the total gross amount.
         * Amount after subscription deduction (AmountAfterSubscriptionDeduction) = Gross amount (GrossAmount) - Subscription deducted gross amount (SubscriptionDeductGrossAmount).
         * In the example, the 5 CNY pay-as-you-go costs are fully covered by the savings plan, leaving 0 CNY.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AmountAfterSubscriptionDeduction")
        public String amountAfterSubscriptionDeduction;

        /**
         * <p>The billing date. The date when the customer incurred consumption by using cloud products. For daily summaries, this value is returned in the yyyy-MM-dd format. For example, August 6, 2025 is returned as 2025-08-06.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-08-06</p>
         */
        @NameInMap("BillingDate")
        public String billingDate;

        /**
         * <p>The billing item code. Identifies the specific item within a commodity that incurred the cost. In the new version of bills, the billing item code for the instance type of the ecs commodity is instance_type.</p>
         * 
         * <strong>example:</strong>
         * <p>instance_type</p>
         */
        @NameInMap("BillingItemCode")
        public String billingItemCode;

        /**
         * <p>The billing item name. Indicates the specific charge item to which this cloud resource cost belongs, such as the instance type of ECS.</p>
         * 
         * <strong>example:</strong>
         * <p>Instance type</p>
         */
        @NameInMap("BillingItemName")
        public String billingItemName;

        /**
         * <p>The billing month. The month to which the bill belongs as listed in the contract. The API returns this value in the yyyy-MM format. For example, August 2025 is returned as 2025-08.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-08</p>
         */
        @NameInMap("BillingMonth")
        public String billingMonth;

        /**
         * <p>The charge duration. The duration used for billing when purchasing or using a cloud product. If benefits such as reserved instances are used to offset the duration, the billed duration is equal to the original duration minus the offset duration.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ChargeDuration")
        public String chargeDuration;

        /**
         * <p>The charge duration unit. Used to interpret the value of ChargeDuration. For example, 1 hour corresponds to the value 1 and the unit Hour.</p>
         * 
         * <strong>example:</strong>
         * <p>Hour</p>
         */
        @NameInMap("ChargeDurationUnit")
        public String chargeDurationUnit;

        /**
         * <p>The commodity code. Identifies a specific commodity sold under a cloud product. For example, the Elastic Compute Service product also includes the snapshot commodity with the code snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("CommodityCode")
        public String commodityCode;

        /**
         * <p>The commodity name. The name of the commodity sold, corresponding to CommodityCode. For example, when the commodity code is snapshot, the commodity name is snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>Elastic Computing Service server - Pay-as-you-go</p>
         */
        @NameInMap("CommodityName")
        public String commodityName;

        /**
         * <p>The transaction type. Subscription orders can correspond to new purchases, renewals, downgrades, upgrades, unsubscriptions, or exchanges. Pay-as-you-go corresponds to postpayment. Increases or decreases to historical bills correspond to adjustments. Installment services can correspond to fixed-fee installments.</p>
         * 
         * <strong>example:</strong>
         * <p>Postpayment</p>
         */
        @NameInMap("ConsumeType")
        public String consumeType;

        /**
         * <p>The cost category. Records the name and value of the cost category that this cost hits, returned as a string. The example indicates that this cost is classified under the &quot;Business line&quot; category as &quot;Retail&quot;.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Business line&quot;:&quot;Retail&quot;}</p>
         */
        @NameInMap("CostCategories")
        public String costCategories;

        /**
         * <p>The financial unit. A cost classification unit maintained by the customer that can be used to aggregate split bill costs by department or project.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D Department</p>
         */
        @NameInMap("CostCenter")
        public String costCenter;

        /**
         * <p>The coupon deduction amount. The amount offset by coupons for this bill. This amount cannot be used for invoicing.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("CouponDeductionAmount")
        public String couponDeductionAmount;

        /**
         * <p>The currency. The currency used for the list price. CNY indicates Chinese Yuan.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>The discount amount. The total amount of discounts enjoyed by this bill, including website discounts and contract discounts. The coupon deduction amount is separately listed in CouponDeductionAmount.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("DiscountAmount")
        public String discountAmount;

        /**
         * <p>The gross amount. The total cost calculated based on the list price of the resource configuration selected by the customer. In the savings plan example in the documentation, 5 instances run for 1 hour each, and the list price is 1 CNY per instance per hour, resulting in a total gross amount of 5 CNY.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("GrossAmount")
        public String grossAmount;

        /**
         * <p>The instance ID (billing granularity). The cloud product aggregates costs based on this object. The billing granularity varies across products. If the billing object is inconsistent with the resource granularity managed by the enterprise, costs can be further aggregated by attached resource.</p>
         * 
         * <strong>example:</strong>
         * <p>i-example001</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The instance specification. Indicates the cloud resource specification corresponding to this billing item. For example, ecs.g6.xlarge is an instance type of ECS.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.g6.xlarge</p>
         */
        @NameInMap("InstanceSpec")
        public String instanceSpec;

        /**
         * <p>The public IP address. The public IP address of the cloud resource corresponding to the bill.</p>
         * 
         * <strong>example:</strong>
         * <p>203.0.113.10</p>
         */
        @NameInMap("InternetIp")
        public String internetIp;

        /**
         * <p>The private IP address. The private IP address of the cloud resource corresponding to the bill.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.10</p>
         */
        @NameInMap("IntranetIp")
        public String intranetIp;

        /**
         * <p>The split bill summary record ID. Used to identify a record in the current daily or monthly summary results.</p>
         * 
         * <strong>example:</strong>
         * <p>example-line-001</p>
         */
        @NameInMap("LineItemId")
        public String lineItemId;

        /**
         * <p>The line item type. Indicates the cause of the cost. Subscription prepaid costs are incurred when paying for subscription, resource plan, or savings plan orders. Subscription postpaid costs correspond to the postpaid portion of a subscription. Subscription unsubscription costs correspond to refunds for unsubscriptions. Pay-as-you-go costs for cloud resources are incurred based on the actual usage within a billing cycle. Other types include adjustment costs, rounding costs, guaranteed minimum and capped maximum costs, and commission costs.</p>
         * 
         * <strong>example:</strong>
         * <p>Pay-as-you-go costs for cloud resources</p>
         */
        @NameInMap("LineItemType")
        public String lineItemType;

        /**
         * <p>The list price. The list unit price applicable to the commodity billing item. For example, when ECS is priced by instance and by hour, this field indicates the list unit price per instance per hour.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ListPrice")
        public String listPrice;

        /**
         * <p>The price unit. The pricing unit of the list price, corresponding to the usage and duration units of the billing item.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY/Instance/Hour</p>
         */
        @NameInMap("ListPriceUnit")
        public String listPriceUnit;

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The payable amount (tax-inclusive): The actual amount payable by the user after enjoying subscription deductions, discounts, and coupon deductions.
         * Payable amount = Gross amount (GrossAmount) - Subscription deducted gross amount (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount) - Coupon deduction amount (CouponDeductionAmount).
         * &lt;props=&quot;intl&quot;&gt;The payable amount: The actual amount payable by the user after enjoying subscription deductions, discounts, and coupon deductions. Taxes are listed separately as an independent line item type, so the payable amount in a single bill line is tax-exclusive.
         * Payable amount = Gross amount (GrossAmount) - Subscription deducted gross amount (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount) - Coupon deduction amount (CouponDeductionAmount).</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("PayableAmount")
        public String payableAmount;

        /**
         * <p>The product code. Identifies the Alibaba Cloud product that incurred the cost. Under a product, costs can also be verified by specific commodity and billing item.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("ProductCode")
        public String productCode;

        /**
         * <p>The product name. The name of the cloud product corresponding to ProductCode.</p>
         * 
         * <strong>example:</strong>
         * <p>Elastic Compute Service</p>
         */
        @NameInMap("ProductName")
        public String productName;

        /**
         * <p>The purchase configuration. Describes the configuration adopted for the current billing item, such as the vCPU and memory combination corresponding to the instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>4 vCPU 16 GiB</p>
         */
        @NameInMap("PurchaseConfiguration")
        public String purchaseConfiguration;

        /**
         * <p>The region. The region selected when placing an order for a product deployed across regions, corresponding to RegionCode.</p>
         * 
         * <strong>example:</strong>
         * <p>China (Shanghai)</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The region code. The standard code of the logical region to which the cloud resource belongs. For example, cn-beijing indicates China (Beijing), and cn-shanghai indicates China (Shanghai).</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionCode")
        public String regionCode;

        /**
         * <p>The resource group. The group specified by the customer for the cloud resource in the Resource Management console.</p>
         * 
         * <strong>example:</strong>
         * <p>Production environment</p>
         */
        @NameInMap("ResourceGroup")
        public String resourceGroup;

        /**
         * <p>The resource ID. The identifier used to uniquely identify the resource in the cloud product, allowing customers to verify costs by actual cloud resource.</p>
         * 
         * <strong>example:</strong>
         * <p>i-example001</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The resource name. The name set by the customer for the cloud resource, which can be used to identify the resource in the bill.</p>
         * 
         * <strong>example:</strong>
         * <p>web-prod-01</p>
         */
        @NameInMap("ResourceName")
        public String resourceName;

        /**
         * <p>The resource ownership account. The name of the account that actually uses the cloud resource instance, corresponding to ResourceOwnerAccountId.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:owner@example.com">owner@example.com</a></p>
         */
        @NameInMap("ResourceOwnerAccount")
        public String resourceOwnerAccount;

        /**
         * <p>The ID of the resource ownership account. The identity of the account that actually uses the cloud resource instance, which can be different from the ID of the account that purchased the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000002</p>
         */
        @NameInMap("ResourceOwnerAccountId")
        public String resourceOwnerAccountId;

        /**
         * <p>The account that purchased the resource. The name of the Alibaba Cloud account that purchased the cloud resource instance, corresponding to ResourcePurchaseAccountId.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:purchase@example.com">purchase@example.com</a></p>
         */
        @NameInMap("ResourcePurchaseAccount")
        public String resourcePurchaseAccount;

        /**
         * <p>The ID of the account that purchased the resource. Identifies the Alibaba Cloud account that purchased the cloud resource instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000001</p>
         */
        @NameInMap("ResourcePurchaseAccountId")
        public String resourcePurchaseAccountId;

        /**
         * <p>The resource tag. The key-value pair added by the customer to the cloud resource. In the example, the tag key is department and the tag value is R&amp;D.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;department&quot;:&quot;R&amp;D&quot;}</p>
         */
        @NameInMap("ResourceTag")
        public String resourceTag;

        /**
         * <p>The service entity. The company that provides the product or service listed in the bill. The service entity may vary for different products.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Computing Ltd</p>
         */
        @NameInMap("ServiceEntity")
        public String serviceEntity;

        /**
         * <p>The ID of the attached resource. The identity of the specific object to which the cost is split. When bills are split by OSS bucket, this field returns the identity of the corresponding bucket. When bills are split by elastic IP address (EIP) under an Internet Shared Bandwidth, this field returns the identity of the corresponding EIP.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("SplitItemId")
        public String splitItemId;

        /**
         * <p>The name of the attached resource. The name of the specific object to which this cost is split. For example, when Object Storage Service (OSS) splits bills by bucket, this field returns the name of the corresponding bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("SplitItemName")
        public String splitItemName;

        /**
         * <p>The subscription deducted amount. The committed spend actually consumed by the savings plan to cover pay-as-you-go costs. In the example, the 5 CNY list price is offset at a 40% rate, consuming 2 CNY of the committed spend.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("SubscriptionDeductAmount")
        public String subscriptionDeductAmount;

        /**
         * <p>The subscription deducted gross amount. The pay-as-you-go resource costs covered by the savings plan are valued at the list price. In the documentation example, 5 instances run for 1 hour each, and the list price is 1 CNY per instance per hour, resulting in a total deducted gross amount of 5 CNY.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("SubscriptionDeductGrossAmount")
        public String subscriptionDeductGrossAmount;

        /**
         * <p>The usage. The actual quantity entered into the billing formula after purchasing or using a cloud product. When resource plans or free quotas are used to offset the usage, the billed usage is equal to the original usage minus the offset usage.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Usage")
        public String usage;

        /**
         * <p>The usage unit. Used to interpret the value of Usage. The specific unit varies depending on the billing item.</p>
         * 
         * <strong>example:</strong>
         * <p>Instance</p>
         */
        @NameInMap("UsageUnit")
        public String usageUnit;

        /**
         * <p>The zone. The specific zone within the region where the cloud resource is deployed.</p>
         * 
         * <strong>example:</strong>
         * <p>Shanghai Zone B</p>
         */
        @NameInMap("Zone")
        public String zone;

        public static ListSplitDetailSummaryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListSplitDetailSummaryResponseBodyData self = new ListSplitDetailSummaryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListSplitDetailSummaryResponseBodyData setAmountAfterDiscount(String amountAfterDiscount) {
            this.amountAfterDiscount = amountAfterDiscount;
            return this;
        }
        public String getAmountAfterDiscount() {
            return this.amountAfterDiscount;
        }

        public ListSplitDetailSummaryResponseBodyData setAmountAfterSubscriptionDeduction(String amountAfterSubscriptionDeduction) {
            this.amountAfterSubscriptionDeduction = amountAfterSubscriptionDeduction;
            return this;
        }
        public String getAmountAfterSubscriptionDeduction() {
            return this.amountAfterSubscriptionDeduction;
        }

        public ListSplitDetailSummaryResponseBodyData setBillingDate(String billingDate) {
            this.billingDate = billingDate;
            return this;
        }
        public String getBillingDate() {
            return this.billingDate;
        }

        public ListSplitDetailSummaryResponseBodyData setBillingItemCode(String billingItemCode) {
            this.billingItemCode = billingItemCode;
            return this;
        }
        public String getBillingItemCode() {
            return this.billingItemCode;
        }

        public ListSplitDetailSummaryResponseBodyData setBillingItemName(String billingItemName) {
            this.billingItemName = billingItemName;
            return this;
        }
        public String getBillingItemName() {
            return this.billingItemName;
        }

        public ListSplitDetailSummaryResponseBodyData setBillingMonth(String billingMonth) {
            this.billingMonth = billingMonth;
            return this;
        }
        public String getBillingMonth() {
            return this.billingMonth;
        }

        public ListSplitDetailSummaryResponseBodyData setChargeDuration(String chargeDuration) {
            this.chargeDuration = chargeDuration;
            return this;
        }
        public String getChargeDuration() {
            return this.chargeDuration;
        }

        public ListSplitDetailSummaryResponseBodyData setChargeDurationUnit(String chargeDurationUnit) {
            this.chargeDurationUnit = chargeDurationUnit;
            return this;
        }
        public String getChargeDurationUnit() {
            return this.chargeDurationUnit;
        }

        public ListSplitDetailSummaryResponseBodyData setCommodityCode(String commodityCode) {
            this.commodityCode = commodityCode;
            return this;
        }
        public String getCommodityCode() {
            return this.commodityCode;
        }

        public ListSplitDetailSummaryResponseBodyData setCommodityName(String commodityName) {
            this.commodityName = commodityName;
            return this;
        }
        public String getCommodityName() {
            return this.commodityName;
        }

        public ListSplitDetailSummaryResponseBodyData setConsumeType(String consumeType) {
            this.consumeType = consumeType;
            return this;
        }
        public String getConsumeType() {
            return this.consumeType;
        }

        public ListSplitDetailSummaryResponseBodyData setCostCategories(String costCategories) {
            this.costCategories = costCategories;
            return this;
        }
        public String getCostCategories() {
            return this.costCategories;
        }

        public ListSplitDetailSummaryResponseBodyData setCostCenter(String costCenter) {
            this.costCenter = costCenter;
            return this;
        }
        public String getCostCenter() {
            return this.costCenter;
        }

        public ListSplitDetailSummaryResponseBodyData setCouponDeductionAmount(String couponDeductionAmount) {
            this.couponDeductionAmount = couponDeductionAmount;
            return this;
        }
        public String getCouponDeductionAmount() {
            return this.couponDeductionAmount;
        }

        public ListSplitDetailSummaryResponseBodyData setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public ListSplitDetailSummaryResponseBodyData setDiscountAmount(String discountAmount) {
            this.discountAmount = discountAmount;
            return this;
        }
        public String getDiscountAmount() {
            return this.discountAmount;
        }

        public ListSplitDetailSummaryResponseBodyData setGrossAmount(String grossAmount) {
            this.grossAmount = grossAmount;
            return this;
        }
        public String getGrossAmount() {
            return this.grossAmount;
        }

        public ListSplitDetailSummaryResponseBodyData setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListSplitDetailSummaryResponseBodyData setInstanceSpec(String instanceSpec) {
            this.instanceSpec = instanceSpec;
            return this;
        }
        public String getInstanceSpec() {
            return this.instanceSpec;
        }

        public ListSplitDetailSummaryResponseBodyData setInternetIp(String internetIp) {
            this.internetIp = internetIp;
            return this;
        }
        public String getInternetIp() {
            return this.internetIp;
        }

        public ListSplitDetailSummaryResponseBodyData setIntranetIp(String intranetIp) {
            this.intranetIp = intranetIp;
            return this;
        }
        public String getIntranetIp() {
            return this.intranetIp;
        }

        public ListSplitDetailSummaryResponseBodyData setLineItemId(String lineItemId) {
            this.lineItemId = lineItemId;
            return this;
        }
        public String getLineItemId() {
            return this.lineItemId;
        }

        public ListSplitDetailSummaryResponseBodyData setLineItemType(String lineItemType) {
            this.lineItemType = lineItemType;
            return this;
        }
        public String getLineItemType() {
            return this.lineItemType;
        }

        public ListSplitDetailSummaryResponseBodyData setListPrice(String listPrice) {
            this.listPrice = listPrice;
            return this;
        }
        public String getListPrice() {
            return this.listPrice;
        }

        public ListSplitDetailSummaryResponseBodyData setListPriceUnit(String listPriceUnit) {
            this.listPriceUnit = listPriceUnit;
            return this;
        }
        public String getListPriceUnit() {
            return this.listPriceUnit;
        }

        public ListSplitDetailSummaryResponseBodyData setPayableAmount(String payableAmount) {
            this.payableAmount = payableAmount;
            return this;
        }
        public String getPayableAmount() {
            return this.payableAmount;
        }

        public ListSplitDetailSummaryResponseBodyData setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListSplitDetailSummaryResponseBodyData setProductName(String productName) {
            this.productName = productName;
            return this;
        }
        public String getProductName() {
            return this.productName;
        }

        public ListSplitDetailSummaryResponseBodyData setPurchaseConfiguration(String purchaseConfiguration) {
            this.purchaseConfiguration = purchaseConfiguration;
            return this;
        }
        public String getPurchaseConfiguration() {
            return this.purchaseConfiguration;
        }

        public ListSplitDetailSummaryResponseBodyData setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListSplitDetailSummaryResponseBodyData setRegionCode(String regionCode) {
            this.regionCode = regionCode;
            return this;
        }
        public String getRegionCode() {
            return this.regionCode;
        }

        public ListSplitDetailSummaryResponseBodyData setResourceGroup(String resourceGroup) {
            this.resourceGroup = resourceGroup;
            return this;
        }
        public String getResourceGroup() {
            return this.resourceGroup;
        }

        public ListSplitDetailSummaryResponseBodyData setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public ListSplitDetailSummaryResponseBodyData setResourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }
        public String getResourceName() {
            return this.resourceName;
        }

        public ListSplitDetailSummaryResponseBodyData setResourceOwnerAccount(String resourceOwnerAccount) {
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }
        public String getResourceOwnerAccount() {
            return this.resourceOwnerAccount;
        }

        public ListSplitDetailSummaryResponseBodyData setResourceOwnerAccountId(String resourceOwnerAccountId) {
            this.resourceOwnerAccountId = resourceOwnerAccountId;
            return this;
        }
        public String getResourceOwnerAccountId() {
            return this.resourceOwnerAccountId;
        }

        public ListSplitDetailSummaryResponseBodyData setResourcePurchaseAccount(String resourcePurchaseAccount) {
            this.resourcePurchaseAccount = resourcePurchaseAccount;
            return this;
        }
        public String getResourcePurchaseAccount() {
            return this.resourcePurchaseAccount;
        }

        public ListSplitDetailSummaryResponseBodyData setResourcePurchaseAccountId(String resourcePurchaseAccountId) {
            this.resourcePurchaseAccountId = resourcePurchaseAccountId;
            return this;
        }
        public String getResourcePurchaseAccountId() {
            return this.resourcePurchaseAccountId;
        }

        public ListSplitDetailSummaryResponseBodyData setResourceTag(String resourceTag) {
            this.resourceTag = resourceTag;
            return this;
        }
        public String getResourceTag() {
            return this.resourceTag;
        }

        public ListSplitDetailSummaryResponseBodyData setServiceEntity(String serviceEntity) {
            this.serviceEntity = serviceEntity;
            return this;
        }
        public String getServiceEntity() {
            return this.serviceEntity;
        }

        public ListSplitDetailSummaryResponseBodyData setSplitItemId(String splitItemId) {
            this.splitItemId = splitItemId;
            return this;
        }
        public String getSplitItemId() {
            return this.splitItemId;
        }

        public ListSplitDetailSummaryResponseBodyData setSplitItemName(String splitItemName) {
            this.splitItemName = splitItemName;
            return this;
        }
        public String getSplitItemName() {
            return this.splitItemName;
        }

        public ListSplitDetailSummaryResponseBodyData setSubscriptionDeductAmount(String subscriptionDeductAmount) {
            this.subscriptionDeductAmount = subscriptionDeductAmount;
            return this;
        }
        public String getSubscriptionDeductAmount() {
            return this.subscriptionDeductAmount;
        }

        public ListSplitDetailSummaryResponseBodyData setSubscriptionDeductGrossAmount(String subscriptionDeductGrossAmount) {
            this.subscriptionDeductGrossAmount = subscriptionDeductGrossAmount;
            return this;
        }
        public String getSubscriptionDeductGrossAmount() {
            return this.subscriptionDeductGrossAmount;
        }

        public ListSplitDetailSummaryResponseBodyData setUsage(String usage) {
            this.usage = usage;
            return this;
        }
        public String getUsage() {
            return this.usage;
        }

        public ListSplitDetailSummaryResponseBodyData setUsageUnit(String usageUnit) {
            this.usageUnit = usageUnit;
            return this;
        }
        public String getUsageUnit() {
            return this.usageUnit;
        }

        public ListSplitDetailSummaryResponseBodyData setZone(String zone) {
            this.zone = zone;
            return this;
        }
        public String getZone() {
            return this.zone;
        }

    }

}
