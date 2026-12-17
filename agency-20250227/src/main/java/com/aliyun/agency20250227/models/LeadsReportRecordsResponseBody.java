// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsReportRecordsResponseBody extends TeaModel {
    /**
     * <p>The details about the access denial when the RAM user does not have the required permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The status code of the returned result. A value of 200 indicates success.</p>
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
    public LeadsReportRecordsResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The prompt message.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The prompt message.</p>
     */
    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A17600-7205-5CCF-90FE-6C8CA3064A22</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static LeadsReportRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        LeadsReportRecordsResponseBody self = new LeadsReportRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public LeadsReportRecordsResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public LeadsReportRecordsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public LeadsReportRecordsResponseBody setData(LeadsReportRecordsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public LeadsReportRecordsResponseBodyData getData() {
        return this.data;
    }

    public LeadsReportRecordsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public LeadsReportRecordsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public LeadsReportRecordsResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public LeadsReportRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class LeadsReportRecordsResponseBodyDataData extends TeaModel {
        /**
         * <p>The name of the contact.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("ContactName")
        public String contactName;

        /**
         * <p>The UID of the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>123432765843</p>
         */
        @NameInMap("EndUserUid")
        public Long endUserUid;

        /**
         * <p>The time when the record was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1655951601000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The ID of the registration record.</p>
         * 
         * <strong>example:</strong>
         * <p>287434</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The mobile phone number. The number is masked, such as 138****5678.</p>
         * 
         * <strong>example:</strong>
         * <p>138****5678</p>
         */
        @NameInMap("Mobile")
        public String mobile;

        /**
         * <p>The name of the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>XXX Technology Co., Ltd</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The name of the most recent operator. If the operation is performed by the Alibaba Cloud account, the logon name of the Alibaba Cloud account is returned. If the operation is performed by a RAM user, the logon name of the RAM user is returned.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:finance@cathay-ins.com.cn">finance@cathay-ins.com.cn</a></p>
         */
        @NameInMap("OperatorName")
        public String operatorName;

        /**
         * <p>The remarks.</p>
         * 
         * <strong>example:</strong>
         * <p>Communicated</p>
         */
        @NameInMap("Remarks")
        public String remarks;

        /**
         * <p>The registration status. Valid values:</p>
         * <ul>
         * <li>1: Registration succeeded.</li>
         * <li>2: Registration expired.</li>
         * <li>3: Association succeeded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("ReportStatus")
        public Integer reportStatus;

        public static LeadsReportRecordsResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            LeadsReportRecordsResponseBodyDataData self = new LeadsReportRecordsResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public LeadsReportRecordsResponseBodyDataData setContactName(String contactName) {
            this.contactName = contactName;
            return this;
        }
        public String getContactName() {
            return this.contactName;
        }

        public LeadsReportRecordsResponseBodyDataData setEndUserUid(Long endUserUid) {
            this.endUserUid = endUserUid;
            return this;
        }
        public Long getEndUserUid() {
            return this.endUserUid;
        }

        public LeadsReportRecordsResponseBodyDataData setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public LeadsReportRecordsResponseBodyDataData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public LeadsReportRecordsResponseBodyDataData setMobile(String mobile) {
            this.mobile = mobile;
            return this;
        }
        public String getMobile() {
            return this.mobile;
        }

        public LeadsReportRecordsResponseBodyDataData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public LeadsReportRecordsResponseBodyDataData setOperatorName(String operatorName) {
            this.operatorName = operatorName;
            return this;
        }
        public String getOperatorName() {
            return this.operatorName;
        }

        public LeadsReportRecordsResponseBodyDataData setRemarks(String remarks) {
            this.remarks = remarks;
            return this;
        }
        public String getRemarks() {
            return this.remarks;
        }

        public LeadsReportRecordsResponseBodyDataData setReportStatus(Integer reportStatus) {
            this.reportStatus = reportStatus;
            return this;
        }
        public Integer getReportStatus() {
            return this.reportStatus;
        }

    }

    public static class LeadsReportRecordsResponseBodyDataPageInfo extends TeaModel {
        /**
         * <p>The current page number.</p>
         */
        @NameInMap("Page")
        public Integer page;

        /**
         * <p>The number of entries per page.</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         */
        @NameInMap("Total")
        public Integer total;

        public static LeadsReportRecordsResponseBodyDataPageInfo build(java.util.Map<String, ?> map) throws Exception {
            LeadsReportRecordsResponseBodyDataPageInfo self = new LeadsReportRecordsResponseBodyDataPageInfo();
            return TeaModel.build(map, self);
        }

        public LeadsReportRecordsResponseBodyDataPageInfo setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public LeadsReportRecordsResponseBodyDataPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public LeadsReportRecordsResponseBodyDataPageInfo setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

    public static class LeadsReportRecordsResponseBodyData extends TeaModel {
        /**
         * <p>The details about the access denial when the RAM user does not have the required permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        @NameInMap("AccessDeniedDetail")
        public String accessDeniedDetail;

        /**
         * <p>The status code of the returned result. A value of 200 indicates success.</p>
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
        public java.util.List<LeadsReportRecordsResponseBodyDataData> data;

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("HttpStatusCode")
        public Integer httpStatusCode;

        /**
         * <p>The prompt message.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("Message")
        public String message;

        @NameInMap("Msg")
        public String msg;

        /**
         * <p>The next token for cursor-based pagination. An empty value indicates that all data has been read.</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        /**
         * <p>The pagination information compatible with the legacy fenxiao-service API.</p>
         */
        @NameInMap("PageInfo")
        public LeadsReportRecordsResponseBodyDataPageInfo pageInfo;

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
         * <p>28</p>
         */
        @NameInMap("Total")
        public Integer total;

        public static LeadsReportRecordsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            LeadsReportRecordsResponseBodyData self = new LeadsReportRecordsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public LeadsReportRecordsResponseBodyData setAccessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }
        public String getAccessDeniedDetail() {
            return this.accessDeniedDetail;
        }

        public LeadsReportRecordsResponseBodyData setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public LeadsReportRecordsResponseBodyData setData(java.util.List<LeadsReportRecordsResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<LeadsReportRecordsResponseBodyDataData> getData() {
            return this.data;
        }

        public LeadsReportRecordsResponseBodyData setHttpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }
        public Integer getHttpStatusCode() {
            return this.httpStatusCode;
        }

        public LeadsReportRecordsResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public LeadsReportRecordsResponseBodyData setMsg(String msg) {
            this.msg = msg;
            return this;
        }
        public String getMsg() {
            return this.msg;
        }

        public LeadsReportRecordsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public LeadsReportRecordsResponseBodyData setPageInfo(LeadsReportRecordsResponseBodyDataPageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }
        public LeadsReportRecordsResponseBodyDataPageInfo getPageInfo() {
            return this.pageInfo;
        }

        public LeadsReportRecordsResponseBodyData setPageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }
        public Integer getPageNo() {
            return this.pageNo;
        }

        public LeadsReportRecordsResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public LeadsReportRecordsResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public LeadsReportRecordsResponseBodyData setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

}
