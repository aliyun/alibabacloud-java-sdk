// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerListResponseBody extends TeaModel {
    /**
     * <p>The details of the RAM permission denial.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The result code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The paginated data.</p>
     */
    @NameInMap("Data")
    public GetCustomerListResponseBodyData data;

    /**
     * <p>The HTTP status code. This parameter is returned when permission verification fails.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>2103a30617045934095083027d88c5</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetCustomerListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerListResponseBody self = new GetCustomerListResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCustomerListResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetCustomerListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetCustomerListResponseBody setData(GetCustomerListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetCustomerListResponseBodyData getData() {
        return this.data;
    }

    public GetCustomerListResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetCustomerListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetCustomerListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCustomerListResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetCustomerListResponseBodyDataList extends TeaModel {
        /**
         * <p>The association time. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1727789348000</p>
         */
        @NameInMap("AssociationTime")
        public Long associationTime;

        /**
         * <p>The account association type. Valid values:</p>
         * <ul>
         * <li>1: Cloud association.</li>
         * <li>2: MaaS association.
         * For customers with both associations, two rows with the same UID may be returned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BusinessRelationType")
        public Integer businessRelationType;

        /**
         * <p>The cash balance of the account. The value is a string with two decimal places.</p>
         * 
         * <strong>example:</strong>
         * <p>1000.00</p>
         */
        @NameInMap("CashBalance")
        public String cashBalance;

        /**
         * <p>The consumption amount in the current month. The value is a string with two decimal places. This parameter is empty for non-cloud associations.</p>
         * 
         * <strong>example:</strong>
         * <p>1000.00</p>
         */
        @NameInMap("CurrentMonthConsumptionAmount")
        public String currentMonthConsumptionAmount;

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
         * <li>3: Customer associated after public pool open reporting.</li>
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
         * <p>The account ID.</p>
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
         * <p>The accounts of the staff members who follow up with the customer. Multiple accounts are separated by commas.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678,87654321</p>
         */
        @NameInMap("FollowUpAccountNames")
        public String followUpAccountNames;

        /**
         * <p>The global consumption tag. Valid values: top customer, key customer, mid-tier customer, and other customer. This parameter is empty for non-cloud associations.</p>
         * 
         * <strong>example:</strong>
         * <p>头部客户</p>
         */
        @NameInMap("GlobalConsumptionTag")
        public String globalConsumptionTag;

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
         * <p>The MaaS consumption tag. Valid values: MaaS key customer and MaaS other customer. This parameter has a value only for MaaS associations.</p>
         * 
         * <strong>example:</strong>
         * <p>MaaS重点客户</p>
         */
        @NameInMap("MaasConsumptionTag")
        public String maasConsumptionTag;

        /**
         * <p>The pool type. Valid values:</p>
         * <ul>
         * <li>1: Dynamic pool. Occupies a quota slot for the job. If the consumption target is met within 30 days after the partner and the customer associate, the customer is transferred to the locked pool and the quota slot is released.</li>
         * <li>2: Locked pool. Has no quota limit. If the consumption target is not met for 60 consecutive days, the system will dissociate the customer through Automatic deactivation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaasLibraryType")
        public Integer maasLibraryType;

        /**
         * <p>The payment-on-behalf notification status. Valid values:</p>
         * <ul>
         * <li>0: Not pushed.</li>
         * <li>1: Pending to take effect.</li>
         * <li>2: In effect.</li>
         * <li>3: Voided.
         * This parameter is empty for MaaS associations.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("PaymentNotificationStatus")
        public Integer paymentNotificationStatus;

        /**
         * <p>The pending invoice amount. The value is a string with two decimal places.</p>
         * 
         * <strong>example:</strong>
         * <p>1000.00</p>
         */
        @NameInMap("PendingInvoiceAmount")
        public String pendingInvoiceAmount;

        /**
         * <p>The planned release time. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1741008566000</p>
         */
        @NameInMap("PlanReleaseDate")
        public Long planReleaseDate;

        /**
         * <p>The reason for the planned release. Valid values:</p>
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
         * <p>The consumption amount in the previous month. The value is a string with two decimal places. This parameter is empty for non-cloud associations.</p>
         * 
         * <strong>example:</strong>
         * <p>1000.00</p>
         */
        @NameInMap("PreviousMonthConsumptionAmount")
        public String previousMonthConsumptionAmount;

        /**
         * <p>The real name used for identity verification.</p>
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
         * For MaaS associations, valid values are:</li>
         * <li>1: Purely new.</li>
         * <li>2: Existing account customer.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ReportType")
        public Integer reportType;

        public static GetCustomerListResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            GetCustomerListResponseBodyDataList self = new GetCustomerListResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public GetCustomerListResponseBodyDataList setAssociationTime(Long associationTime) {
            this.associationTime = associationTime;
            return this;
        }
        public Long getAssociationTime() {
            return this.associationTime;
        }

        public GetCustomerListResponseBodyDataList setBusinessRelationType(Integer businessRelationType) {
            this.businessRelationType = businessRelationType;
            return this;
        }
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        public GetCustomerListResponseBodyDataList setCashBalance(String cashBalance) {
            this.cashBalance = cashBalance;
            return this;
        }
        public String getCashBalance() {
            return this.cashBalance;
        }

        public GetCustomerListResponseBodyDataList setCurrentMonthConsumptionAmount(String currentMonthConsumptionAmount) {
            this.currentMonthConsumptionAmount = currentMonthConsumptionAmount;
            return this;
        }
        public String getCurrentMonthConsumptionAmount() {
            return this.currentMonthConsumptionAmount;
        }

        public GetCustomerListResponseBodyDataList setCustomerAccount(String customerAccount) {
            this.customerAccount = customerAccount;
            return this;
        }
        public String getCustomerAccount() {
            return this.customerAccount;
        }

        public GetCustomerListResponseBodyDataList setCustomerClassification(String customerClassification) {
            this.customerClassification = customerClassification;
            return this;
        }
        public String getCustomerClassification() {
            return this.customerClassification;
        }

        public GetCustomerListResponseBodyDataList setCustomerPk(Long customerPk) {
            this.customerPk = customerPk;
            return this;
        }
        public Long getCustomerPk() {
            return this.customerPk;
        }

        public GetCustomerListResponseBodyDataList setCustomerRebateType(Integer customerRebateType) {
            this.customerRebateType = customerRebateType;
            return this;
        }
        public Integer getCustomerRebateType() {
            return this.customerRebateType;
        }

        public GetCustomerListResponseBodyDataList setFollowUpAccountNames(String followUpAccountNames) {
            this.followUpAccountNames = followUpAccountNames;
            return this;
        }
        public String getFollowUpAccountNames() {
            return this.followUpAccountNames;
        }

        public GetCustomerListResponseBodyDataList setGlobalConsumptionTag(String globalConsumptionTag) {
            this.globalConsumptionTag = globalConsumptionTag;
            return this;
        }
        public String getGlobalConsumptionTag() {
            return this.globalConsumptionTag;
        }

        public GetCustomerListResponseBodyDataList setIsNewCustomer(Integer isNewCustomer) {
            this.isNewCustomer = isNewCustomer;
            return this;
        }
        public Integer getIsNewCustomer() {
            return this.isNewCustomer;
        }

        public GetCustomerListResponseBodyDataList setMaasConsumptionTag(String maasConsumptionTag) {
            this.maasConsumptionTag = maasConsumptionTag;
            return this;
        }
        public String getMaasConsumptionTag() {
            return this.maasConsumptionTag;
        }

        public GetCustomerListResponseBodyDataList setMaasLibraryType(Integer maasLibraryType) {
            this.maasLibraryType = maasLibraryType;
            return this;
        }
        public Integer getMaasLibraryType() {
            return this.maasLibraryType;
        }

        public GetCustomerListResponseBodyDataList setPaymentNotificationStatus(Integer paymentNotificationStatus) {
            this.paymentNotificationStatus = paymentNotificationStatus;
            return this;
        }
        public Integer getPaymentNotificationStatus() {
            return this.paymentNotificationStatus;
        }

        public GetCustomerListResponseBodyDataList setPendingInvoiceAmount(String pendingInvoiceAmount) {
            this.pendingInvoiceAmount = pendingInvoiceAmount;
            return this;
        }
        public String getPendingInvoiceAmount() {
            return this.pendingInvoiceAmount;
        }

        public GetCustomerListResponseBodyDataList setPlanReleaseDate(Long planReleaseDate) {
            this.planReleaseDate = planReleaseDate;
            return this;
        }
        public Long getPlanReleaseDate() {
            return this.planReleaseDate;
        }

        public GetCustomerListResponseBodyDataList setPlanReleaseReason(Integer planReleaseReason) {
            this.planReleaseReason = planReleaseReason;
            return this;
        }
        public Integer getPlanReleaseReason() {
            return this.planReleaseReason;
        }

        public GetCustomerListResponseBodyDataList setPreviousMonthConsumptionAmount(String previousMonthConsumptionAmount) {
            this.previousMonthConsumptionAmount = previousMonthConsumptionAmount;
            return this;
        }
        public String getPreviousMonthConsumptionAmount() {
            return this.previousMonthConsumptionAmount;
        }

        public GetCustomerListResponseBodyDataList setRealName(String realName) {
            this.realName = realName;
            return this;
        }
        public String getRealName() {
            return this.realName;
        }

        public GetCustomerListResponseBodyDataList setReportType(Integer reportType) {
            this.reportType = reportType;
            return this;
        }
        public Integer getReportType() {
            return this.reportType;
        }

    }

    public static class GetCustomerListResponseBodyData extends TeaModel {
        /**
         * <p>The list of records.</p>
         */
        @NameInMap("List")
        public java.util.List<GetCustomerListResponseBodyDataList> list;

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNum")
        public Integer pageNum;

        /**
         * <p>The number of records per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Total")
        public Long total;

        /**
         * <p>The total number of pages.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalPages")
        public Integer totalPages;

        public static GetCustomerListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetCustomerListResponseBodyData self = new GetCustomerListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetCustomerListResponseBodyData setList(java.util.List<GetCustomerListResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<GetCustomerListResponseBodyDataList> getList() {
            return this.list;
        }

        public GetCustomerListResponseBodyData setPageNum(Integer pageNum) {
            this.pageNum = pageNum;
            return this;
        }
        public Integer getPageNum() {
            return this.pageNum;
        }

        public GetCustomerListResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public GetCustomerListResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

        public GetCustomerListResponseBodyData setTotalPages(Integer totalPages) {
            this.totalPages = totalPages;
            return this;
        }
        public Integer getTotalPages() {
            return this.totalPages;
        }

    }

}
