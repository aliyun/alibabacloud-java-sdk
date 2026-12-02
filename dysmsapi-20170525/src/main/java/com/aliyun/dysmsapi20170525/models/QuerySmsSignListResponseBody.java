// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QuerySmsSignListResponseBody extends TeaModel {
    /**
     * <p>The request status code. Valid values:</p>
     * <ul>
     * <li><p>OK: The request was successful.</p>
     * </li>
     * <li><p>For other error codes, see <a href="https://help.aliyun.com/document_detail/101346.html">Error codes</a>.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The current page number. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The number of signatures displayed per page. Default value: <strong>10</strong>. Valid values: <strong>1 to 50</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F655A8D5-B967-440B-8683-DAD6FF8DE990</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The result list.</p>
     */
    @NameInMap("SmsSignList")
    public java.util.List<QuerySmsSignListResponseBodySmsSignList> smsSignList;

    /**
     * <p>The total number of signatures.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static QuerySmsSignListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QuerySmsSignListResponseBody self = new QuerySmsSignListResponseBody();
        return TeaModel.build(map, self);
    }

    public QuerySmsSignListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QuerySmsSignListResponseBody setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public QuerySmsSignListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QuerySmsSignListResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public QuerySmsSignListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QuerySmsSignListResponseBody setSmsSignList(java.util.List<QuerySmsSignListResponseBodySmsSignList> smsSignList) {
        this.smsSignList = smsSignList;
        return this;
    }
    public java.util.List<QuerySmsSignListResponseBodySmsSignList> getSmsSignList() {
        return this.smsSignList;
    }

    public QuerySmsSignListResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class QuerySmsSignListResponseBodySmsSignListReason extends TeaModel {
        /**
         * <p>The time when the signature was rejected, in the format of yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-06-04 13:35:10</p>
         */
        @NameInMap("RejectDate")
        public String rejectDate;

        /**
         * <p>The reason for the rejection.</p>
         * 
         * <strong>example:</strong>
         * <p>The file cannot prove the authenticity of the information. Upload a new file.</p>
         */
        @NameInMap("RejectInfo")
        public String rejectInfo;

        /**
         * <p>The remarks for the rejection.</p>
         * 
         * <strong>example:</strong>
         * <p>The file cannot prove the authenticity of the information. Upload a new file.</p>
         */
        @NameInMap("RejectSubInfo")
        public String rejectSubInfo;

        public static QuerySmsSignListResponseBodySmsSignListReason build(java.util.Map<String, ?> map) throws Exception {
            QuerySmsSignListResponseBodySmsSignListReason self = new QuerySmsSignListResponseBodySmsSignListReason();
            return TeaModel.build(map, self);
        }

        public QuerySmsSignListResponseBodySmsSignListReason setRejectDate(String rejectDate) {
            this.rejectDate = rejectDate;
            return this;
        }
        public String getRejectDate() {
            return this.rejectDate;
        }

        public QuerySmsSignListResponseBodySmsSignListReason setRejectInfo(String rejectInfo) {
            this.rejectInfo = rejectInfo;
            return this;
        }
        public String getRejectInfo() {
            return this.rejectInfo;
        }

        public QuerySmsSignListResponseBodySmsSignListReason setRejectSubInfo(String rejectSubInfo) {
            this.rejectSubInfo = rejectSubInfo;
            return this;
        }
        public String getRejectSubInfo() {
            return this.rejectSubInfo;
        }

    }

    public static class QuerySmsSignListResponseBodySmsSignList extends TeaModel {
        /**
         * <p>The ID of the APP-ICP filing entity.</p>
         * 
         * <strong>example:</strong>
         * <p>1000001***123</p>
         */
        @NameInMap("AppIcpRecordId")
        public Long appIcpRecordId;

        /**
         * <p>The signature approval status. Valid values:</p>
         * <ul>
         * <li><p><strong>AUDIT_STATE_INIT</strong>: Under review.</p>
         * </li>
         * <li><p><strong>AUDIT_STATE_PASS</strong>: Approved.</p>
         * </li>
         * <li><p><strong>AUDIT_STATE_NOT_PASS</strong>: Rejected. Check the Reason response parameter for the rejection reason.</p>
         * </li>
         * <li><p><strong>AUDIT_STATE_CANCEL</strong>: Review canceled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AUDIT_STATE_NOT_PASS</p>
         */
        @NameInMap("AuditStatus")
        public String auditStatus;

        /**
         * <p>The ID of the authorization letter.</p>
         * 
         * <strong>example:</strong>
         * <p>1000********1234</p>
         */
        @NameInMap("AuthorizationLetterId")
        public Long authorizationLetterId;

        /**
         * <p>The signature scenario type. Valid values:</p>
         * <ul>
         * <li><p>Verification code type.</p>
         * </li>
         * <li><p>General type.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Verification code type.</p>
         */
        @NameInMap("BusinessType")
        public String businessType;

        /**
         * <p>The date and time when the SMS signature was created, in the format of yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-06-04 11:42:17</p>
         */
        @NameInMap("CreateDate")
        public String createDate;

        /**
         * <p>The ticket number.</p>
         * <p>Reviewers use this parameter when querying reviews. Provide this ticket number if you need to expedite the review.</p>
         * 
         * <strong>example:</strong>
         * <p>2005098****</p>
         */
        @NameInMap("OrderId")
        public String orderId;

        /**
         * <p>The review remarks.</p>
         * <ul>
         * <li><p>If the review status is <strong>Approved</strong> or <strong>Under review</strong>, the Reason parameter displays &quot;No review remarks&quot;.</p>
         * </li>
         * <li><p>If the review status is <strong>Rejected</strong>, the Reason parameter displays the specific reason for rejection.</p>
         * </li>
         * </ul>
         */
        @NameInMap("Reason")
        public QuerySmsSignListResponseBodySmsSignListReason reason;

        /**
         * <p>The signature name.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud.</p>
         */
        @NameInMap("SignName")
        public String signName;

        /**
         * <p>The ID of the trademark entity.</p>
         * 
         * <strong>example:</strong>
         * <p>1000009081***</p>
         */
        @NameInMap("TrademarkId")
        public Long trademarkId;

        /**
         * <p>The review status of the authorization letter. Valid values:</p>
         * <ul>
         * <li>true: Approved.</li>
         * <li>false: Not approved (includes all statuses other than approved).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("authorizationLetterAuditPass")
        public Boolean authorizationLetterAuditPass;

        public static QuerySmsSignListResponseBodySmsSignList build(java.util.Map<String, ?> map) throws Exception {
            QuerySmsSignListResponseBodySmsSignList self = new QuerySmsSignListResponseBodySmsSignList();
            return TeaModel.build(map, self);
        }

        public QuerySmsSignListResponseBodySmsSignList setAppIcpRecordId(Long appIcpRecordId) {
            this.appIcpRecordId = appIcpRecordId;
            return this;
        }
        public Long getAppIcpRecordId() {
            return this.appIcpRecordId;
        }

        public QuerySmsSignListResponseBodySmsSignList setAuditStatus(String auditStatus) {
            this.auditStatus = auditStatus;
            return this;
        }
        public String getAuditStatus() {
            return this.auditStatus;
        }

        public QuerySmsSignListResponseBodySmsSignList setAuthorizationLetterId(Long authorizationLetterId) {
            this.authorizationLetterId = authorizationLetterId;
            return this;
        }
        public Long getAuthorizationLetterId() {
            return this.authorizationLetterId;
        }

        public QuerySmsSignListResponseBodySmsSignList setBusinessType(String businessType) {
            this.businessType = businessType;
            return this;
        }
        public String getBusinessType() {
            return this.businessType;
        }

        public QuerySmsSignListResponseBodySmsSignList setCreateDate(String createDate) {
            this.createDate = createDate;
            return this;
        }
        public String getCreateDate() {
            return this.createDate;
        }

        public QuerySmsSignListResponseBodySmsSignList setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }
        public String getOrderId() {
            return this.orderId;
        }

        public QuerySmsSignListResponseBodySmsSignList setReason(QuerySmsSignListResponseBodySmsSignListReason reason) {
            this.reason = reason;
            return this;
        }
        public QuerySmsSignListResponseBodySmsSignListReason getReason() {
            return this.reason;
        }

        public QuerySmsSignListResponseBodySmsSignList setSignName(String signName) {
            this.signName = signName;
            return this;
        }
        public String getSignName() {
            return this.signName;
        }

        public QuerySmsSignListResponseBodySmsSignList setTrademarkId(Long trademarkId) {
            this.trademarkId = trademarkId;
            return this;
        }
        public Long getTrademarkId() {
            return this.trademarkId;
        }

        public QuerySmsSignListResponseBodySmsSignList setAuthorizationLetterAuditPass(Boolean authorizationLetterAuditPass) {
            this.authorizationLetterAuditPass = authorizationLetterAuditPass;
            return this;
        }
        public Boolean getAuthorizationLetterAuditPass() {
            return this.authorizationLetterAuditPass;
        }

    }

}
