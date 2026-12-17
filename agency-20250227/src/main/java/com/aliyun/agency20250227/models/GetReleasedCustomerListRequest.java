// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetReleasedCustomerListRequest extends TeaModel {
    /**
     * <p>The end time of the actual release. The value is a millisecond timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1741008566000</p>
     */
    @NameInMap("ActualReleaseDateEnd")
    public Long actualReleaseDateEnd;

    /**
     * <p>The start time of the actual release. The value is a millisecond timestamp and cannot be later than the end time.</p>
     * 
     * <strong>example:</strong>
     * <p>1727789348000</p>
     */
    @NameInMap("ActualReleaseDateStart")
    public Long actualReleaseDateStart;

    /**
     * <p>The actual release reason. Valid values:</p>
     * <ul>
     * <li>2: No consumption in 60 days.</li>
     * <li>3: No consumption in the last 12 months.</li>
     * <li>4: No consumption in 90 days.</li>
     * <li>5: Consumption did not reach 10,000 CNY within 12 months after association.</li>
     * <li>6: Distribution relationship unbound through a ticket.</li>
     * <li>7: Customer account closed.</li>
     * <li>10: MaaS association consumption did not meet the standard within 30 days.</li>
     * <li>11: MaaS association consumption did not meet the standard within 60 days.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("ActualReleaseReason")
    public Integer actualReleaseReason;

    /**
     * <p>The account association type. Valid values:</p>
     * <ul>
     * <li>1: Cloud association.</li>
     * <li>2: MaaS association.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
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
     * <p>The customer classification. Valid values:</p>
     * <ul>
     * <li>1: Domestic channel.</li>
     * <li>2: Partner customer.</li>
     * <li>3: Associated customer after public pool open report.</li>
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
     * <p>The account ID, which is the customer UID.</p>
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
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNum")
    public Integer pageNum;

    /**
     * <p>The number of entries per page. Default value: 50. Maximum value: 100.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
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
     * <p>The real-name verification name.</p>
     * 
     * <strong>example:</strong>
     * <p>Zhang San</p>
     */
    @NameInMap("RealName")
    public String realName;

    /**
     * <p>The report type. Valid values:</p>
     * <ul>
     * <li>1: Purely new customer.</li>
     * <li>2: Public pool without consumption.</li>
     * <li>3: Opportunity report.</li>
     * <li>4: Public pool with consumption.
     * For MaaS associations, valid values are 1 (Purely new customer) and 2 (Existing account customer).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ReportType")
    public Integer reportType;

    public static GetReleasedCustomerListRequest build(java.util.Map<String, ?> map) throws Exception {
        GetReleasedCustomerListRequest self = new GetReleasedCustomerListRequest();
        return TeaModel.build(map, self);
    }

    public GetReleasedCustomerListRequest setActualReleaseDateEnd(Long actualReleaseDateEnd) {
        this.actualReleaseDateEnd = actualReleaseDateEnd;
        return this;
    }
    public Long getActualReleaseDateEnd() {
        return this.actualReleaseDateEnd;
    }

    public GetReleasedCustomerListRequest setActualReleaseDateStart(Long actualReleaseDateStart) {
        this.actualReleaseDateStart = actualReleaseDateStart;
        return this;
    }
    public Long getActualReleaseDateStart() {
        return this.actualReleaseDateStart;
    }

    public GetReleasedCustomerListRequest setActualReleaseReason(Integer actualReleaseReason) {
        this.actualReleaseReason = actualReleaseReason;
        return this;
    }
    public Integer getActualReleaseReason() {
        return this.actualReleaseReason;
    }

    public GetReleasedCustomerListRequest setBusinessRelationType(Integer businessRelationType) {
        this.businessRelationType = businessRelationType;
        return this;
    }
    public Integer getBusinessRelationType() {
        return this.businessRelationType;
    }

    public GetReleasedCustomerListRequest setCashBalanceMax(Double cashBalanceMax) {
        this.cashBalanceMax = cashBalanceMax;
        return this;
    }
    public Double getCashBalanceMax() {
        return this.cashBalanceMax;
    }

    public GetReleasedCustomerListRequest setCashBalanceMin(Double cashBalanceMin) {
        this.cashBalanceMin = cashBalanceMin;
        return this;
    }
    public Double getCashBalanceMin() {
        return this.cashBalanceMin;
    }

    public GetReleasedCustomerListRequest setCustomerAccount(String customerAccount) {
        this.customerAccount = customerAccount;
        return this;
    }
    public String getCustomerAccount() {
        return this.customerAccount;
    }

    public GetReleasedCustomerListRequest setCustomerClassification(String customerClassification) {
        this.customerClassification = customerClassification;
        return this;
    }
    public String getCustomerClassification() {
        return this.customerClassification;
    }

    public GetReleasedCustomerListRequest setCustomerPk(Long customerPk) {
        this.customerPk = customerPk;
        return this;
    }
    public Long getCustomerPk() {
        return this.customerPk;
    }

    public GetReleasedCustomerListRequest setCustomerRebateType(Integer customerRebateType) {
        this.customerRebateType = customerRebateType;
        return this;
    }
    public Integer getCustomerRebateType() {
        return this.customerRebateType;
    }

    public GetReleasedCustomerListRequest setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
        return this;
    }
    public Integer getPageNum() {
        return this.pageNum;
    }

    public GetReleasedCustomerListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public GetReleasedCustomerListRequest setPaymentNotificationStatus(Integer paymentNotificationStatus) {
        this.paymentNotificationStatus = paymentNotificationStatus;
        return this;
    }
    public Integer getPaymentNotificationStatus() {
        return this.paymentNotificationStatus;
    }

    public GetReleasedCustomerListRequest setPendingInvoiceAmountMax(Double pendingInvoiceAmountMax) {
        this.pendingInvoiceAmountMax = pendingInvoiceAmountMax;
        return this;
    }
    public Double getPendingInvoiceAmountMax() {
        return this.pendingInvoiceAmountMax;
    }

    public GetReleasedCustomerListRequest setPendingInvoiceAmountMin(Double pendingInvoiceAmountMin) {
        this.pendingInvoiceAmountMin = pendingInvoiceAmountMin;
        return this;
    }
    public Double getPendingInvoiceAmountMin() {
        return this.pendingInvoiceAmountMin;
    }

    public GetReleasedCustomerListRequest setRealName(String realName) {
        this.realName = realName;
        return this;
    }
    public String getRealName() {
        return this.realName;
    }

    public GetReleasedCustomerListRequest setReportType(Integer reportType) {
        this.reportType = reportType;
        return this;
    }
    public Integer getReportType() {
        return this.reportType;
    }

}
