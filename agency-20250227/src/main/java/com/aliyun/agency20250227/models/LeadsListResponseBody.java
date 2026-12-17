// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsListResponseBody extends TeaModel {
    /**
     * <p>The detailed information about access denial returned by the POP API when RAM permissions are insufficient.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Data")
    public LeadsListResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The message, same as Message.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A1239A-7A52-5746-B35C-5A1AD304F2D7</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static LeadsListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        LeadsListResponseBody self = new LeadsListResponseBody();
        return TeaModel.build(map, self);
    }

    public LeadsListResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public LeadsListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public LeadsListResponseBody setData(LeadsListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public LeadsListResponseBodyData getData() {
        return this.data;
    }

    public LeadsListResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public LeadsListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public LeadsListResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public LeadsListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class LeadsListResponseBodyDataData extends TeaModel {
        /**
         * <p>The ID of the assigned employee.</p>
         * 
         * <strong>example:</strong>
         * <p>123231</p>
         */
        @NameInMap("AssignedEmpId")
        public String assignedEmpId;

        /**
         * <p>The name of the assigned employee.</p>
         * 
         * <strong>example:</strong>
         * <p>张三</p>
         */
        @NameInMap("AssignedEmpName")
        public String assignedEmpName;

        /**
         * <p>The account association type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BusinessRelationType")
        public Integer businessRelationType;

        /**
         * <p>The name of the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>XXX科技有限公司</p>
         */
        @NameInMap("CustomerName")
        public String customerName;

        /**
         * <p>The creation time. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1556529050000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The last operation time. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1556529050000</p>
         */
        @NameInMap("GmtLastOperate")
        public Long gmtLastOperate;

        /**
         * <p>The protection period expiration time. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1556529050000</p>
         */
        @NameInMap("GmtProtectionEnd")
        public Long gmtProtectionEnd;

        /**
         * <p>The primary key ID of the lead.</p>
         * 
         * <strong>example:</strong>
         * <p>45</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The name of the lead.</p>
         * 
         * <strong>example:</strong>
         * <p>MaaS-近30天在百炼有较多调用次数-企业</p>
         */
        @NameInMap("LeadsName")
        public String leadsName;

        /**
         * <p>The lead status. Valid values: 1 = Pending, 2 = Following up, 3 = Not interested, 4 = Interested, 5 = Expired.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LeadsStatus")
        public Integer leadsStatus;

        /**
         * <p>The tag of the lead.</p>
         * 
         * <strong>example:</strong>
         * <p>maas</p>
         */
        @NameInMap("LeadsTag")
        public String leadsTag;

        /**
         * <p>The type of the lead.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LeadsType")
        public Integer leadsType;

        /**
         * <p>The name of the last operator.</p>
         * 
         * <strong>example:</strong>
         * <p>张三</p>
         */
        @NameInMap("OperatorName")
        public String operatorName;

        /**
         * <p>The reason for recommendation.</p>
         * 
         * <strong>example:</strong>
         * <p>客户为公海未关联企业，近30天有百炼平Qwen系列模型调用，请跟进客户MaaS相关需求</p>
         */
        @NameInMap("RecommendReason")
        public String recommendReason;

        /**
         * <p>The number of reports.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ReportCount")
        public Integer reportCount;

        /**
         * <p>The number of successful reports.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ReportSuccessCount")
        public Integer reportSuccessCount;

        public static LeadsListResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            LeadsListResponseBodyDataData self = new LeadsListResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public LeadsListResponseBodyDataData setAssignedEmpId(String assignedEmpId) {
            this.assignedEmpId = assignedEmpId;
            return this;
        }
        public String getAssignedEmpId() {
            return this.assignedEmpId;
        }

        public LeadsListResponseBodyDataData setAssignedEmpName(String assignedEmpName) {
            this.assignedEmpName = assignedEmpName;
            return this;
        }
        public String getAssignedEmpName() {
            return this.assignedEmpName;
        }

        public LeadsListResponseBodyDataData setBusinessRelationType(Integer businessRelationType) {
            this.businessRelationType = businessRelationType;
            return this;
        }
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        public LeadsListResponseBodyDataData setCustomerName(String customerName) {
            this.customerName = customerName;
            return this;
        }
        public String getCustomerName() {
            return this.customerName;
        }

        public LeadsListResponseBodyDataData setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public LeadsListResponseBodyDataData setGmtLastOperate(Long gmtLastOperate) {
            this.gmtLastOperate = gmtLastOperate;
            return this;
        }
        public Long getGmtLastOperate() {
            return this.gmtLastOperate;
        }

        public LeadsListResponseBodyDataData setGmtProtectionEnd(Long gmtProtectionEnd) {
            this.gmtProtectionEnd = gmtProtectionEnd;
            return this;
        }
        public Long getGmtProtectionEnd() {
            return this.gmtProtectionEnd;
        }

        public LeadsListResponseBodyDataData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public LeadsListResponseBodyDataData setLeadsName(String leadsName) {
            this.leadsName = leadsName;
            return this;
        }
        public String getLeadsName() {
            return this.leadsName;
        }

        public LeadsListResponseBodyDataData setLeadsStatus(Integer leadsStatus) {
            this.leadsStatus = leadsStatus;
            return this;
        }
        public Integer getLeadsStatus() {
            return this.leadsStatus;
        }

        public LeadsListResponseBodyDataData setLeadsTag(String leadsTag) {
            this.leadsTag = leadsTag;
            return this;
        }
        public String getLeadsTag() {
            return this.leadsTag;
        }

        public LeadsListResponseBodyDataData setLeadsType(Integer leadsType) {
            this.leadsType = leadsType;
            return this;
        }
        public Integer getLeadsType() {
            return this.leadsType;
        }

        public LeadsListResponseBodyDataData setOperatorName(String operatorName) {
            this.operatorName = operatorName;
            return this;
        }
        public String getOperatorName() {
            return this.operatorName;
        }

        public LeadsListResponseBodyDataData setRecommendReason(String recommendReason) {
            this.recommendReason = recommendReason;
            return this;
        }
        public String getRecommendReason() {
            return this.recommendReason;
        }

        public LeadsListResponseBodyDataData setReportCount(Integer reportCount) {
            this.reportCount = reportCount;
            return this;
        }
        public Integer getReportCount() {
            return this.reportCount;
        }

        public LeadsListResponseBodyDataData setReportSuccessCount(Integer reportSuccessCount) {
            this.reportSuccessCount = reportSuccessCount;
            return this;
        }
        public Integer getReportSuccessCount() {
            return this.reportSuccessCount;
        }

    }

    public static class LeadsListResponseBodyDataPageInfo extends TeaModel {
        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Page")
        public Integer page;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Total")
        public Integer total;

        public static LeadsListResponseBodyDataPageInfo build(java.util.Map<String, ?> map) throws Exception {
            LeadsListResponseBodyDataPageInfo self = new LeadsListResponseBodyDataPageInfo();
            return TeaModel.build(map, self);
        }

        public LeadsListResponseBodyDataPageInfo setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public LeadsListResponseBodyDataPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public LeadsListResponseBodyDataPageInfo setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

    public static class LeadsListResponseBodyData extends TeaModel {
        /**
         * <p>The detailed information about access denial returned by the POP API when RAM permissions are insufficient.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        @NameInMap("AccessDeniedDetail")
        public String accessDeniedDetail;

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("Data")
        public java.util.List<LeadsListResponseBodyDataData> data;

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("HttpStatusCode")
        public Integer httpStatusCode;

        /**
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The message, same as Message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Msg")
        public String msg;

        /**
         * <p>The next page cursor for cursor-based pagination. An empty value indicates that all data has been retrieved.</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        /**
         * <p>The pagination information.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("PageInfo")
        public LeadsListResponseBodyDataPageInfo pageInfo;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNo")
        public Integer pageNo;

        /**
         * <p>The number of entries per page.</p>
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
         * <p>9C14ADFE-DF0A-54D4-8BD5-45D0839246B4</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        @NameInMap("Total")
        public Integer total;

        public static LeadsListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            LeadsListResponseBodyData self = new LeadsListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public LeadsListResponseBodyData setAccessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }
        public String getAccessDeniedDetail() {
            return this.accessDeniedDetail;
        }

        public LeadsListResponseBodyData setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public LeadsListResponseBodyData setData(java.util.List<LeadsListResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<LeadsListResponseBodyDataData> getData() {
            return this.data;
        }

        public LeadsListResponseBodyData setHttpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }
        public Integer getHttpStatusCode() {
            return this.httpStatusCode;
        }

        public LeadsListResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public LeadsListResponseBodyData setMsg(String msg) {
            this.msg = msg;
            return this;
        }
        public String getMsg() {
            return this.msg;
        }

        public LeadsListResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public LeadsListResponseBodyData setPageInfo(LeadsListResponseBodyDataPageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }
        public LeadsListResponseBodyDataPageInfo getPageInfo() {
            return this.pageInfo;
        }

        public LeadsListResponseBodyData setPageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }
        public Integer getPageNo() {
            return this.pageNo;
        }

        public LeadsListResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public LeadsListResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public LeadsListResponseBodyData setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

}
