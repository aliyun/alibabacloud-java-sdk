// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerBasicDetailResponseBody extends TeaModel {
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
     * <p>The basic details of the customer.</p>
     */
    @NameInMap("Data")
    public GetCustomerBasicDetailResponseBodyData data;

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

    public static GetCustomerBasicDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerBasicDetailResponseBody self = new GetCustomerBasicDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCustomerBasicDetailResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetCustomerBasicDetailResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetCustomerBasicDetailResponseBody setData(GetCustomerBasicDetailResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetCustomerBasicDetailResponseBodyData getData() {
        return this.data;
    }

    public GetCustomerBasicDetailResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetCustomerBasicDetailResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetCustomerBasicDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCustomerBasicDetailResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetCustomerBasicDetailResponseBodyData extends TeaModel {
        /**
         * <p>The association date. The value is a millisecond timestamp and is returned only for strong associations.</p>
         * 
         * <strong>example:</strong>
         * <p>1727789348000</p>
         */
        @NameInMap("AssociationTime")
        public Long associationTime;

        /**
         * <p>The account association type. Valid values: 1: Cloud association. 2: MaaS association.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BusinessRelationType")
        public Integer businessRelationType;

        /**
         * <p>The logon name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_123</p>
         */
        @NameInMap("CustomerAccount")
        public String customerAccount;

        /**
         * <p>The customer classification. Valid values: 1: Domestic channel. 2: Partner customer. 3: Customer associated after public pool open reporting. 4: International customer. 5: Domestic direct sales. 6: Telesales. 7: Other. 8: Public pool.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("CustomerClassification")
        public String customerClassification;

        /**
         * <p>The account ID (customer UID).</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("CustomerPk")
        public Long customerPk;

        /**
         * <p>The transaction mode. Valid values: 1: Domestic agency. 2: Domestic payment delegation. This parameter is returned only for strong associations.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CustomerRebateType")
        public Integer customerRebateType;

        /**
         * <p>The email address. This parameter is returned only when the association is strong and the account has a value.</p>
         * 
         * <strong>example:</strong>
         * <p>test****@example.com</p>
         */
        @NameInMap("Email")
        public String email;

        /**
         * <p>The global consumption tag. Valid values: Top customer, Key customer, Mid-tier customer, and Other customer. This parameter is returned only for cloud associations.</p>
         * 
         * <strong>example:</strong>
         * <p>Top customer</p>
         */
        @NameInMap("GlobalConsumptionTag")
        public String globalConsumptionTag;

        /**
         * <p>The MaaS consumption tag. Valid values: MaaS key customer and MaaS other customer. This parameter is returned only for MaaS associations.</p>
         * 
         * <strong>example:</strong>
         * <p>MaaS key customer</p>
         */
        @NameInMap("MaasConsumptionTag")
        public String maasConsumptionTag;

        /**
         * <p>The payment delegation notification status. Valid values: 0: Not pushed. 1: Pending effectiveness. 2: Effective. 3: Voided. This parameter is returned only for cloud associations.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("PaymentNotificationStatus")
        public Integer paymentNotificationStatus;

        /**
         * <p>The secure phone number. This parameter is returned only when the association is strong and the account has a value.</p>
         * 
         * <strong>example:</strong>
         * <p>138****0000</p>
         */
        @NameInMap("Phone")
        public String phone;

        /**
         * <p>The real-name verification name.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("RealName")
        public String realName;

        /**
         * <p>The remark. This field is not exposed externally.</p>
         * 
         * <strong>example:</strong>
         * <p>Key follow-up customer</p>
         */
        @NameInMap("Remark")
        public String remark;

        /**
         * <p>The report type. Valid values for cloud association: 1: Purely new. 2: Public pool without consumption. 3: Opportunity report. 4: Public pool with consumption. Valid values for MaaS association: 1: Purely new. 2: Existing account customer.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ReportType")
        public Integer reportType;

        public static GetCustomerBasicDetailResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetCustomerBasicDetailResponseBodyData self = new GetCustomerBasicDetailResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetCustomerBasicDetailResponseBodyData setAssociationTime(Long associationTime) {
            this.associationTime = associationTime;
            return this;
        }
        public Long getAssociationTime() {
            return this.associationTime;
        }

        public GetCustomerBasicDetailResponseBodyData setBusinessRelationType(Integer businessRelationType) {
            this.businessRelationType = businessRelationType;
            return this;
        }
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        public GetCustomerBasicDetailResponseBodyData setCustomerAccount(String customerAccount) {
            this.customerAccount = customerAccount;
            return this;
        }
        public String getCustomerAccount() {
            return this.customerAccount;
        }

        public GetCustomerBasicDetailResponseBodyData setCustomerClassification(String customerClassification) {
            this.customerClassification = customerClassification;
            return this;
        }
        public String getCustomerClassification() {
            return this.customerClassification;
        }

        public GetCustomerBasicDetailResponseBodyData setCustomerPk(Long customerPk) {
            this.customerPk = customerPk;
            return this;
        }
        public Long getCustomerPk() {
            return this.customerPk;
        }

        public GetCustomerBasicDetailResponseBodyData setCustomerRebateType(Integer customerRebateType) {
            this.customerRebateType = customerRebateType;
            return this;
        }
        public Integer getCustomerRebateType() {
            return this.customerRebateType;
        }

        public GetCustomerBasicDetailResponseBodyData setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public GetCustomerBasicDetailResponseBodyData setGlobalConsumptionTag(String globalConsumptionTag) {
            this.globalConsumptionTag = globalConsumptionTag;
            return this;
        }
        public String getGlobalConsumptionTag() {
            return this.globalConsumptionTag;
        }

        public GetCustomerBasicDetailResponseBodyData setMaasConsumptionTag(String maasConsumptionTag) {
            this.maasConsumptionTag = maasConsumptionTag;
            return this;
        }
        public String getMaasConsumptionTag() {
            return this.maasConsumptionTag;
        }

        public GetCustomerBasicDetailResponseBodyData setPaymentNotificationStatus(Integer paymentNotificationStatus) {
            this.paymentNotificationStatus = paymentNotificationStatus;
            return this;
        }
        public Integer getPaymentNotificationStatus() {
            return this.paymentNotificationStatus;
        }

        public GetCustomerBasicDetailResponseBodyData setPhone(String phone) {
            this.phone = phone;
            return this;
        }
        public String getPhone() {
            return this.phone;
        }

        public GetCustomerBasicDetailResponseBodyData setRealName(String realName) {
            this.realName = realName;
            return this;
        }
        public String getRealName() {
            return this.realName;
        }

        public GetCustomerBasicDetailResponseBodyData setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public GetCustomerBasicDetailResponseBodyData setReportType(Integer reportType) {
            this.reportType = reportType;
            return this;
        }
        public Integer getReportType() {
            return this.reportType;
        }

    }

}
