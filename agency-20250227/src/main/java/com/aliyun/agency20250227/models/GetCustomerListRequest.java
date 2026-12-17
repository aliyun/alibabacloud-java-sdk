// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerListRequest extends TeaModel {
    /**
     * <p>The account association type. Valid values:</p>
     * <ul>
     * <li>3: Cloud association only.</li>
     * <li>4: MaaS association only.</li>
     * <li>5: Dual association.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("BusinessRelationType")
    public Integer businessRelationType;

    /**
     * <p>The maximum cash balance of the account.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("CashBalanceMax")
    public Double cashBalanceMax;

    /**
     * <p>The minimum cash balance of the account.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("CashBalanceMin")
    public Double cashBalanceMin;

    /**
     * <p>The customer account.</p>
     * 
     * <strong>example:</strong>
     * <p>test_123</p>
     */
    @NameInMap("CustomerAccount")
    public String customerAccount;

    /**
     * <p>The customer classification. This is mainly used to determine partner performance and commission calculations. Valid values:</p>
     * <ul>
     * <li>1: Domestic channel.</li>
     * <li>2: Partner customer.</li>
     * <li>3: Customer associated after public pool open report.</li>
     * <li>4: International customer.</li>
     * <li>5: Domestic direct sales.</li>
     * <li>6: Telesales.</li>
     * <li>7: Other.</li>
     * <li>8: Public pool.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("CustomerClassification")
    public String customerClassification;

    /**
     * <p>The account ID of the customer.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("CustomerPk")
    public Long customerPk;

    /**
     * <p>The transaction mode. Valid values:</p>
     * <ul>
     * <li>1: Domestic agency.</li>
     * <li>2: Domestic payment on behalf.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CustomerRebateType")
    public Integer customerRebateType;

    /**
     * <p>The global consumption tags. Multiple values are supported. Pass the Chinese tags. Valid values: 头部客户, 重点客户, 腰部客户, and 其他客户.</p>
     */
    @NameInMap("GlobalConsumptionTag")
    public java.util.List<String> globalConsumptionTag;

    /**
     * <p>Specifies whether the customer is a new customer. Valid values:</p>
     * <ul>
     * <li>0: Not a new customer.</li>
     * <li>1: New customer.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("IsNewCustomer")
    public Integer isNewCustomer;

    /**
     * <p>The MaaS consumption tags. Multiple values are supported. Pass the Chinese tags. Valid values: MaaS重点 and MaaS其他.</p>
     */
    @NameInMap("MaasConsumptionTag")
    public java.util.List<String> maasConsumptionTag;

    /**
     * <p>The library to which you associate the MaaS customer. Valid values:</p>
     * <ul>
     * <li>1: Dynamic library. Occupies a capacity slot for job personnel. If the consumption reaches the standard within 30 days after you associate the customer, the customer is transferred to the locked library and the capacity slot is released.</li>
     * <li>2: Locked library. Has no capacity limit. If the consumption fails to reach the standard for 60 consecutive days, the customer is automatically dissociated.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaasLibraryType")
    public Integer maasLibraryType;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNum")
    public Integer pageNum;

    /**
     * <p>The number of entries per page. Default value: 10. Maximum value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The notification status for payment on behalf. Valid values:</p>
     * <ul>
     * <li>0: Not pushed.</li>
     * <li>1: Pending to take effect.</li>
     * <li>2: In effect.</li>
     * <li>3: Voided.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PaymentNotificationStatus")
    public Integer paymentNotificationStatus;

    /**
     * <p>The maximum pending invoice amount.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("PendingInvoiceAmountMax")
    public Double pendingInvoiceAmountMax;

    /**
     * <p>The minimum pending invoice amount.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("PendingInvoiceAmountMin")
    public Double pendingInvoiceAmountMin;

    /**
     * <p>The end time of the planned release. The value is a millisecond timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1741008566000</p>
     */
    @NameInMap("PlanReleaseDateEnd")
    public Long planReleaseDateEnd;

    /**
     * <p>The start time of the planned release. The value is a millisecond timestamp and cannot be later than the end time.</p>
     * 
     * <strong>example:</strong>
     * <p>1727789348000</p>
     */
    @NameInMap("PlanReleaseDateStart")
    public Long planReleaseDateStart;

    /**
     * <p>The planned release reason. Valid values:</p>
     * <ul>
     * <li>2: No consumption for 60 days.</li>
     * <li>3: No consumption in the last 12 months.</li>
     * <li>4: No consumption for 90 days.</li>
     * <li>5: Consumption did not reach 10,000 CNY within 12 months of association.</li>
     * <li>6: Distribution relationship unbound through a ticket.</li>
     * <li>7: Customer account closed.</li>
     * <li>10: MaaS association consumption did not reach the standard within 30 days.</li>
     * <li>11: MaaS association consumption did not reach the standard within 60 days.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PlanReleaseReason")
    public Integer planReleaseReason;

    /**
     * <p>The real-name authentication name.</p>
     * 
     * <strong>example:</strong>
     * <p>John Doe</p>
     */
    @NameInMap("RealName")
    public String realName;

    /**
     * <p>The report type. Valid values:</p>
     * <ul>
     * <li>1: Purely new.</li>
     * <li>2: Public pool without consumption.</li>
     * <li>3: Opportunity report.</li>
     * <li>4: Public pool with consumption.
     * For MaaS associations, the valid values are:</li>
     * <li>1: Purely new.</li>
     * <li>2: Existing account customer.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ReportType")
    public Integer reportType;

    public static GetCustomerListRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerListRequest self = new GetCustomerListRequest();
        return TeaModel.build(map, self);
    }

    public GetCustomerListRequest setBusinessRelationType(Integer businessRelationType) {
        this.businessRelationType = businessRelationType;
        return this;
    }
    public Integer getBusinessRelationType() {
        return this.businessRelationType;
    }

    public GetCustomerListRequest setCashBalanceMax(Double cashBalanceMax) {
        this.cashBalanceMax = cashBalanceMax;
        return this;
    }
    public Double getCashBalanceMax() {
        return this.cashBalanceMax;
    }

    public GetCustomerListRequest setCashBalanceMin(Double cashBalanceMin) {
        this.cashBalanceMin = cashBalanceMin;
        return this;
    }
    public Double getCashBalanceMin() {
        return this.cashBalanceMin;
    }

    public GetCustomerListRequest setCustomerAccount(String customerAccount) {
        this.customerAccount = customerAccount;
        return this;
    }
    public String getCustomerAccount() {
        return this.customerAccount;
    }

    public GetCustomerListRequest setCustomerClassification(String customerClassification) {
        this.customerClassification = customerClassification;
        return this;
    }
    public String getCustomerClassification() {
        return this.customerClassification;
    }

    public GetCustomerListRequest setCustomerPk(Long customerPk) {
        this.customerPk = customerPk;
        return this;
    }
    public Long getCustomerPk() {
        return this.customerPk;
    }

    public GetCustomerListRequest setCustomerRebateType(Integer customerRebateType) {
        this.customerRebateType = customerRebateType;
        return this;
    }
    public Integer getCustomerRebateType() {
        return this.customerRebateType;
    }

    public GetCustomerListRequest setGlobalConsumptionTag(java.util.List<String> globalConsumptionTag) {
        this.globalConsumptionTag = globalConsumptionTag;
        return this;
    }
    public java.util.List<String> getGlobalConsumptionTag() {
        return this.globalConsumptionTag;
    }

    public GetCustomerListRequest setIsNewCustomer(Integer isNewCustomer) {
        this.isNewCustomer = isNewCustomer;
        return this;
    }
    public Integer getIsNewCustomer() {
        return this.isNewCustomer;
    }

    public GetCustomerListRequest setMaasConsumptionTag(java.util.List<String> maasConsumptionTag) {
        this.maasConsumptionTag = maasConsumptionTag;
        return this;
    }
    public java.util.List<String> getMaasConsumptionTag() {
        return this.maasConsumptionTag;
    }

    public GetCustomerListRequest setMaasLibraryType(Integer maasLibraryType) {
        this.maasLibraryType = maasLibraryType;
        return this;
    }
    public Integer getMaasLibraryType() {
        return this.maasLibraryType;
    }

    public GetCustomerListRequest setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
        return this;
    }
    public Integer getPageNum() {
        return this.pageNum;
    }

    public GetCustomerListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public GetCustomerListRequest setPaymentNotificationStatus(Integer paymentNotificationStatus) {
        this.paymentNotificationStatus = paymentNotificationStatus;
        return this;
    }
    public Integer getPaymentNotificationStatus() {
        return this.paymentNotificationStatus;
    }

    public GetCustomerListRequest setPendingInvoiceAmountMax(Double pendingInvoiceAmountMax) {
        this.pendingInvoiceAmountMax = pendingInvoiceAmountMax;
        return this;
    }
    public Double getPendingInvoiceAmountMax() {
        return this.pendingInvoiceAmountMax;
    }

    public GetCustomerListRequest setPendingInvoiceAmountMin(Double pendingInvoiceAmountMin) {
        this.pendingInvoiceAmountMin = pendingInvoiceAmountMin;
        return this;
    }
    public Double getPendingInvoiceAmountMin() {
        return this.pendingInvoiceAmountMin;
    }

    public GetCustomerListRequest setPlanReleaseDateEnd(Long planReleaseDateEnd) {
        this.planReleaseDateEnd = planReleaseDateEnd;
        return this;
    }
    public Long getPlanReleaseDateEnd() {
        return this.planReleaseDateEnd;
    }

    public GetCustomerListRequest setPlanReleaseDateStart(Long planReleaseDateStart) {
        this.planReleaseDateStart = planReleaseDateStart;
        return this;
    }
    public Long getPlanReleaseDateStart() {
        return this.planReleaseDateStart;
    }

    public GetCustomerListRequest setPlanReleaseReason(Integer planReleaseReason) {
        this.planReleaseReason = planReleaseReason;
        return this;
    }
    public Integer getPlanReleaseReason() {
        return this.planReleaseReason;
    }

    public GetCustomerListRequest setRealName(String realName) {
        this.realName = realName;
        return this;
    }
    public String getRealName() {
        return this.realName;
    }

    public GetCustomerListRequest setReportType(Integer reportType) {
        this.reportType = reportType;
        return this;
    }
    public Integer getReportType() {
        return this.reportType;
    }

}
