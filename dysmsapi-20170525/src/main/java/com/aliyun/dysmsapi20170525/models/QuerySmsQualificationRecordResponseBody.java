// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QuerySmsQualificationRecordResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The request status code.</p>
     * <ul>
     * <li>A return value of OK indicates that the request is successful.</li>
     * <li>For other error codes, see the error code list in this topic or the <a href="https://help.aliyun.com/document_detail/101346.html">API error codes</a> of the service.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The qualification verification list.</p>
     */
    @NameInMap("Data")
    public QuerySmsQualificationRecordResponseBodyData data;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>25D5AFDE-8EBC-132E-8909-1FDC071DA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the operation was successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The operation was successful.</li>
     * <li><strong>false</strong>: The operation failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QuerySmsQualificationRecordResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QuerySmsQualificationRecordResponseBody self = new QuerySmsQualificationRecordResponseBody();
        return TeaModel.build(map, self);
    }

    public QuerySmsQualificationRecordResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QuerySmsQualificationRecordResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QuerySmsQualificationRecordResponseBody setData(QuerySmsQualificationRecordResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QuerySmsQualificationRecordResponseBodyData getData() {
        return this.data;
    }

    public QuerySmsQualificationRecordResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QuerySmsQualificationRecordResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QuerySmsQualificationRecordResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QuerySmsQualificationRecordResponseBodyDataList extends TeaModel {
        /**
         * <p>The review remark.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        @NameInMap("AuditRemark")
        public String auditRemark;

        /**
         * <p>The review time. The format is YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-12-26 17:29:04</p>
         */
        @NameInMap("AuditTime")
        public String auditTime;

        /**
         * <p>The enterprise name.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Communication Co., Ltd</p>
         */
        @NameInMap("CompanyName")
        public String companyName;

        /**
         * <p>The time when the qualification was created. The format is YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-02-20 11:59:30</p>
         */
        @NameInMap("CreateDate")
        public String createDate;

        /**
         * <p>The qualification ID.</p>
         * 
         * <strong>example:</strong>
         * <p>10000****</p>
         */
        @NameInMap("GroupId")
        public Long groupId;

        /**
         * <p>The name of the legal representative.</p>
         * 
         * <strong>example:</strong>
         * <p>Li Hua</p>
         */
        @NameInMap("LegalPersonName")
        public String legalPersonName;

        /**
         * <p>The qualification name.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Communication Co., Ltd. Li Hua</p>
         */
        @NameInMap("QualificationGroupName")
        public String qualificationGroupName;

        /**
         * <p>The review status. Valid values:</p>
         * <ul>
         * <li>INIT: Under review.</li>
         * <li>NOT_PASS: Review failed. </li>
         * <li>PASS: Review passed.</li>
         * <li>NOT_FINISH: Information to be supplemented.</li>
         * <li>CANCEL: Withdrawn.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>INIT</p>
         */
        @NameInMap("StateName")
        public String stateName;

        /**
         * <p>The purpose of the qualification application. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Self-use.</li>
         * <li><strong>false</strong>: Use by others.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("UseBySelf")
        public String useBySelf;

        /**
         * <p>The review ticket ID.</p>
         * 
         * <strong>example:</strong>
         * <p>2001****</p>
         */
        @NameInMap("WorkOrderId")
        public Long workOrderId;

        public static QuerySmsQualificationRecordResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            QuerySmsQualificationRecordResponseBodyDataList self = new QuerySmsQualificationRecordResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public QuerySmsQualificationRecordResponseBodyDataList setAuditRemark(String auditRemark) {
            this.auditRemark = auditRemark;
            return this;
        }
        public String getAuditRemark() {
            return this.auditRemark;
        }

        public QuerySmsQualificationRecordResponseBodyDataList setAuditTime(String auditTime) {
            this.auditTime = auditTime;
            return this;
        }
        public String getAuditTime() {
            return this.auditTime;
        }

        public QuerySmsQualificationRecordResponseBodyDataList setCompanyName(String companyName) {
            this.companyName = companyName;
            return this;
        }
        public String getCompanyName() {
            return this.companyName;
        }

        public QuerySmsQualificationRecordResponseBodyDataList setCreateDate(String createDate) {
            this.createDate = createDate;
            return this;
        }
        public String getCreateDate() {
            return this.createDate;
        }

        public QuerySmsQualificationRecordResponseBodyDataList setGroupId(Long groupId) {
            this.groupId = groupId;
            return this;
        }
        public Long getGroupId() {
            return this.groupId;
        }

        public QuerySmsQualificationRecordResponseBodyDataList setLegalPersonName(String legalPersonName) {
            this.legalPersonName = legalPersonName;
            return this;
        }
        public String getLegalPersonName() {
            return this.legalPersonName;
        }

        public QuerySmsQualificationRecordResponseBodyDataList setQualificationGroupName(String qualificationGroupName) {
            this.qualificationGroupName = qualificationGroupName;
            return this;
        }
        public String getQualificationGroupName() {
            return this.qualificationGroupName;
        }

        public QuerySmsQualificationRecordResponseBodyDataList setStateName(String stateName) {
            this.stateName = stateName;
            return this;
        }
        public String getStateName() {
            return this.stateName;
        }

        public QuerySmsQualificationRecordResponseBodyDataList setUseBySelf(String useBySelf) {
            this.useBySelf = useBySelf;
            return this;
        }
        public String getUseBySelf() {
            return this.useBySelf;
        }

        public QuerySmsQualificationRecordResponseBodyDataList setWorkOrderId(Long workOrderId) {
            this.workOrderId = workOrderId;
            return this;
        }
        public Long getWorkOrderId() {
            return this.workOrderId;
        }

    }

    public static class QuerySmsQualificationRecordResponseBodyData extends TeaModel {
        /**
         * <p>The list of data that meets the filter conditions.</p>
         */
        @NameInMap("List")
        public java.util.List<QuerySmsQualificationRecordResponseBodyDataList> list;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNo")
        public Long pageNo;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Long pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        @NameInMap("Total")
        public Long total;

        public static QuerySmsQualificationRecordResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QuerySmsQualificationRecordResponseBodyData self = new QuerySmsQualificationRecordResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QuerySmsQualificationRecordResponseBodyData setList(java.util.List<QuerySmsQualificationRecordResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<QuerySmsQualificationRecordResponseBodyDataList> getList() {
            return this.list;
        }

        public QuerySmsQualificationRecordResponseBodyData setPageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }
        public Long getPageNo() {
            return this.pageNo;
        }

        public QuerySmsQualificationRecordResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public QuerySmsQualificationRecordResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
