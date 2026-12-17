// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetReleasedCustomerListResponseBody extends TeaModel {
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
    public GetReleasedCustomerListResponseBodyData data;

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

    public static GetReleasedCustomerListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetReleasedCustomerListResponseBody self = new GetReleasedCustomerListResponseBody();
        return TeaModel.build(map, self);
    }

    public GetReleasedCustomerListResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetReleasedCustomerListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetReleasedCustomerListResponseBody setData(GetReleasedCustomerListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetReleasedCustomerListResponseBodyData getData() {
        return this.data;
    }

    public GetReleasedCustomerListResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetReleasedCustomerListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetReleasedCustomerListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetReleasedCustomerListResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetReleasedCustomerListResponseBodyDataList extends TeaModel {
        /**
         * <p>The actual release time. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1741008566000</p>
         */
        @NameInMap("ActualReleaseDate")
        public Long actualReleaseDate;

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
         * <li>2: MaaS association.</li>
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
         * <p>The customer account.</p>
         * 
         * <strong>example:</strong>
         * <p>test_123</p>
         */
        @NameInMap("CustomerAccount")
        public String customerAccount;

        /**
         * <p>The customer classification at the time of release. Valid values:</p>
         * <ul>
         * <li>1: Domestic channel.</li>
         * <li>2: Partner customer.</li>
         * <li>3: Customer associated after public pool open registration.</li>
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
         * <p>The snapshot of the follow-up employee accounts. Multiple accounts are separated by commas.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678,87654321</p>
         */
        @NameInMap("FollowUpAccountNames")
        public String followUpAccountNames;

        /**
         * <p>The payment delegation notification status. This parameter is empty for MaaS associations. Valid values:</p>
         * <ul>
         * <li>0: Not pushed.</li>
         * <li>1: Pending effectiveness.</li>
         * <li>2: Effective.</li>
         * <li>3: Voided.</li>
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

        public static GetReleasedCustomerListResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            GetReleasedCustomerListResponseBodyDataList self = new GetReleasedCustomerListResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public GetReleasedCustomerListResponseBodyDataList setActualReleaseDate(Long actualReleaseDate) {
            this.actualReleaseDate = actualReleaseDate;
            return this;
        }
        public Long getActualReleaseDate() {
            return this.actualReleaseDate;
        }

        public GetReleasedCustomerListResponseBodyDataList setActualReleaseReason(Integer actualReleaseReason) {
            this.actualReleaseReason = actualReleaseReason;
            return this;
        }
        public Integer getActualReleaseReason() {
            return this.actualReleaseReason;
        }

        public GetReleasedCustomerListResponseBodyDataList setAssociationTime(Long associationTime) {
            this.associationTime = associationTime;
            return this;
        }
        public Long getAssociationTime() {
            return this.associationTime;
        }

        public GetReleasedCustomerListResponseBodyDataList setBusinessRelationType(Integer businessRelationType) {
            this.businessRelationType = businessRelationType;
            return this;
        }
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        public GetReleasedCustomerListResponseBodyDataList setCashBalance(String cashBalance) {
            this.cashBalance = cashBalance;
            return this;
        }
        public String getCashBalance() {
            return this.cashBalance;
        }

        public GetReleasedCustomerListResponseBodyDataList setCustomerAccount(String customerAccount) {
            this.customerAccount = customerAccount;
            return this;
        }
        public String getCustomerAccount() {
            return this.customerAccount;
        }

        public GetReleasedCustomerListResponseBodyDataList setCustomerClassification(String customerClassification) {
            this.customerClassification = customerClassification;
            return this;
        }
        public String getCustomerClassification() {
            return this.customerClassification;
        }

        public GetReleasedCustomerListResponseBodyDataList setCustomerPk(Long customerPk) {
            this.customerPk = customerPk;
            return this;
        }
        public Long getCustomerPk() {
            return this.customerPk;
        }

        public GetReleasedCustomerListResponseBodyDataList setCustomerRebateType(Integer customerRebateType) {
            this.customerRebateType = customerRebateType;
            return this;
        }
        public Integer getCustomerRebateType() {
            return this.customerRebateType;
        }

        public GetReleasedCustomerListResponseBodyDataList setFollowUpAccountNames(String followUpAccountNames) {
            this.followUpAccountNames = followUpAccountNames;
            return this;
        }
        public String getFollowUpAccountNames() {
            return this.followUpAccountNames;
        }

        public GetReleasedCustomerListResponseBodyDataList setPaymentNotificationStatus(Integer paymentNotificationStatus) {
            this.paymentNotificationStatus = paymentNotificationStatus;
            return this;
        }
        public Integer getPaymentNotificationStatus() {
            return this.paymentNotificationStatus;
        }

        public GetReleasedCustomerListResponseBodyDataList setPendingInvoiceAmount(String pendingInvoiceAmount) {
            this.pendingInvoiceAmount = pendingInvoiceAmount;
            return this;
        }
        public String getPendingInvoiceAmount() {
            return this.pendingInvoiceAmount;
        }

        public GetReleasedCustomerListResponseBodyDataList setRealName(String realName) {
            this.realName = realName;
            return this;
        }
        public String getRealName() {
            return this.realName;
        }

        public GetReleasedCustomerListResponseBodyDataList setReportType(Integer reportType) {
            this.reportType = reportType;
            return this;
        }
        public Integer getReportType() {
            return this.reportType;
        }

    }

    public static class GetReleasedCustomerListResponseBodyData extends TeaModel {
        /**
         * <p>The list of records.</p>
         */
        @NameInMap("List")
        public java.util.List<GetReleasedCustomerListResponseBodyDataList> list;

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
         * <p>50</p>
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
         * <p>2</p>
         */
        @NameInMap("TotalPages")
        public Integer totalPages;

        public static GetReleasedCustomerListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetReleasedCustomerListResponseBodyData self = new GetReleasedCustomerListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetReleasedCustomerListResponseBodyData setList(java.util.List<GetReleasedCustomerListResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<GetReleasedCustomerListResponseBodyDataList> getList() {
            return this.list;
        }

        public GetReleasedCustomerListResponseBodyData setPageNum(Integer pageNum) {
            this.pageNum = pageNum;
            return this;
        }
        public Integer getPageNum() {
            return this.pageNum;
        }

        public GetReleasedCustomerListResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public GetReleasedCustomerListResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

        public GetReleasedCustomerListResponseBodyData setTotalPages(Integer totalPages) {
            this.totalPages = totalPages;
            return this;
        }
        public Integer getTotalPages() {
            return this.totalPages;
        }

    }

}
