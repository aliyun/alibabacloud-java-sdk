// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerReportListResponseBody extends TeaModel {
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
    public GetCustomerReportListResponseBodyData data;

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

    public static GetCustomerReportListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerReportListResponseBody self = new GetCustomerReportListResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCustomerReportListResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetCustomerReportListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetCustomerReportListResponseBody setData(GetCustomerReportListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetCustomerReportListResponseBodyData getData() {
        return this.data;
    }

    public GetCustomerReportListResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetCustomerReportListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetCustomerReportListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCustomerReportListResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetCustomerReportListResponseBodyDataList extends TeaModel {
        /**
         * <p>The application type. Valid values:</p>
         * <ul>
         * <li>1: Customer registration.</li>
         * <li>2: Multi-account association.</li>
         * <li>3: QR code registration.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ApplyType")
        public Integer applyType;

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
         * <li>3: Cloud and MaaS association.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BusinessRelationType")
        public Integer businessRelationType;

        /**
         * <p>The customer account.</p>
         * 
         * <strong>example:</strong>
         * <p>test_123</p>
         */
        @NameInMap("CustomerAccount")
        public String customerAccount;

        /**
         * <p>The account ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("CustomerPk")
        public Long customerPk;

        /**
         * <p>The phone number used for filing.</p>
         * 
         * <strong>example:</strong>
         * <p>138****0000</p>
         */
        @NameInMap("Phone")
        public String phone;

        /**
         * <p>The name used for real-name verification.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("RealName")
        public String realName;

        /**
         * <p>The ID of the filing record.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("RecordId")
        public Long recordId;

        /**
         * <p>The registration time. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1727789348000</p>
         */
        @NameInMap("RegistrationTime")
        public Long registrationTime;

        /**
         * <p>The expiration time of the filing. The value is a millisecond timestamp. This parameter is empty for associated records.</p>
         * 
         * <strong>example:</strong>
         * <p>1741008566000</p>
         */
        @NameInMap("ReportInvalidTime")
        public Long reportInvalidTime;

        /**
         * <p>The name of the registration.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San customer registration</p>
         */
        @NameInMap("ReportName")
        public String reportName;

        /**
         * <p>The registration status. Valid values:</p>
         * <ul>
         * <li>1: Applied.</li>
         * <li>2: Invalidated.</li>
         * <li>3: Associated.</li>
         * <li>4: Registered.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ReportStatus")
        public Integer reportStatus;

        /**
         * <p>The filing time. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1727789348000</p>
         */
        @NameInMap("ReportTime")
        public Long reportTime;

        /**
         * <p>The registration type. Valid values:</p>
         * <ul>
         * <li>1: Purely new (for cloud association or MaaS association).</li>
         * <li>2: Public pool without consumption (for cloud association) or customer with an existing account (for MaaS association).</li>
         * <li>3: Public pool with consumption (for cloud association).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SceneType")
        public Integer sceneType;

        /**
         * <p>The account of the submitter. This is the logon name of the Alibaba Cloud account or the RAM user account.</p>
         * 
         * <strong>example:</strong>
         * <p>test_123</p>
         */
        @NameInMap("SubmittedByAccount")
        public String submittedByAccount;

        /**
         * <p>The name of the submitter. This is the name of the RAM user. This parameter is empty if the submission is made by using the partner&quot;s Alibaba Cloud account.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("SubmittedByName")
        public String submittedByName;

        public static GetCustomerReportListResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            GetCustomerReportListResponseBodyDataList self = new GetCustomerReportListResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public GetCustomerReportListResponseBodyDataList setApplyType(Integer applyType) {
            this.applyType = applyType;
            return this;
        }
        public Integer getApplyType() {
            return this.applyType;
        }

        public GetCustomerReportListResponseBodyDataList setAssociationTime(Long associationTime) {
            this.associationTime = associationTime;
            return this;
        }
        public Long getAssociationTime() {
            return this.associationTime;
        }

        public GetCustomerReportListResponseBodyDataList setBusinessRelationType(Integer businessRelationType) {
            this.businessRelationType = businessRelationType;
            return this;
        }
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        public GetCustomerReportListResponseBodyDataList setCustomerAccount(String customerAccount) {
            this.customerAccount = customerAccount;
            return this;
        }
        public String getCustomerAccount() {
            return this.customerAccount;
        }

        public GetCustomerReportListResponseBodyDataList setCustomerPk(Long customerPk) {
            this.customerPk = customerPk;
            return this;
        }
        public Long getCustomerPk() {
            return this.customerPk;
        }

        public GetCustomerReportListResponseBodyDataList setPhone(String phone) {
            this.phone = phone;
            return this;
        }
        public String getPhone() {
            return this.phone;
        }

        public GetCustomerReportListResponseBodyDataList setRealName(String realName) {
            this.realName = realName;
            return this;
        }
        public String getRealName() {
            return this.realName;
        }

        public GetCustomerReportListResponseBodyDataList setRecordId(Long recordId) {
            this.recordId = recordId;
            return this;
        }
        public Long getRecordId() {
            return this.recordId;
        }

        public GetCustomerReportListResponseBodyDataList setRegistrationTime(Long registrationTime) {
            this.registrationTime = registrationTime;
            return this;
        }
        public Long getRegistrationTime() {
            return this.registrationTime;
        }

        public GetCustomerReportListResponseBodyDataList setReportInvalidTime(Long reportInvalidTime) {
            this.reportInvalidTime = reportInvalidTime;
            return this;
        }
        public Long getReportInvalidTime() {
            return this.reportInvalidTime;
        }

        public GetCustomerReportListResponseBodyDataList setReportName(String reportName) {
            this.reportName = reportName;
            return this;
        }
        public String getReportName() {
            return this.reportName;
        }

        public GetCustomerReportListResponseBodyDataList setReportStatus(Integer reportStatus) {
            this.reportStatus = reportStatus;
            return this;
        }
        public Integer getReportStatus() {
            return this.reportStatus;
        }

        public GetCustomerReportListResponseBodyDataList setReportTime(Long reportTime) {
            this.reportTime = reportTime;
            return this;
        }
        public Long getReportTime() {
            return this.reportTime;
        }

        public GetCustomerReportListResponseBodyDataList setSceneType(Integer sceneType) {
            this.sceneType = sceneType;
            return this;
        }
        public Integer getSceneType() {
            return this.sceneType;
        }

        public GetCustomerReportListResponseBodyDataList setSubmittedByAccount(String submittedByAccount) {
            this.submittedByAccount = submittedByAccount;
            return this;
        }
        public String getSubmittedByAccount() {
            return this.submittedByAccount;
        }

        public GetCustomerReportListResponseBodyDataList setSubmittedByName(String submittedByName) {
            this.submittedByName = submittedByName;
            return this;
        }
        public String getSubmittedByName() {
            return this.submittedByName;
        }

    }

    public static class GetCustomerReportListResponseBodyData extends TeaModel {
        /**
         * <p>The list of records.</p>
         */
        @NameInMap("List")
        public java.util.List<GetCustomerReportListResponseBodyDataList> list;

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

        public static GetCustomerReportListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetCustomerReportListResponseBodyData self = new GetCustomerReportListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetCustomerReportListResponseBodyData setList(java.util.List<GetCustomerReportListResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<GetCustomerReportListResponseBodyDataList> getList() {
            return this.list;
        }

        public GetCustomerReportListResponseBodyData setPageNum(Integer pageNum) {
            this.pageNum = pageNum;
            return this;
        }
        public Integer getPageNum() {
            return this.pageNum;
        }

        public GetCustomerReportListResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public GetCustomerReportListResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

        public GetCustomerReportListResponseBodyData setTotalPages(Integer totalPages) {
            this.totalPages = totalPages;
            return this;
        }
        public Integer getTotalPages() {
            return this.totalPages;
        }

    }

}
