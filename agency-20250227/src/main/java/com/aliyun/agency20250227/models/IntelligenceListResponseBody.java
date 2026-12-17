// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class IntelligenceListResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial when the RAM user does not have the required permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The error code. Valid values:</p>
     * <ul>
     * <li>200: OK.</li>
     * <li>1109: System error.</li>
     * </ul>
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
    public java.util.List<IntelligenceListResponseBodyData> data;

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
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The cursor for the next page. An empty value indicates that all data has been read.</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The pagination information of the legacy API.</p>
     */
    @NameInMap("PageInfo")
    public IntelligenceListResponseBodyPageInfo pageInfo;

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
     * <p>01A1570A-43FA-5120-844F-C1327E1392D8</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Total")
    public Integer total;

    public static IntelligenceListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        IntelligenceListResponseBody self = new IntelligenceListResponseBody();
        return TeaModel.build(map, self);
    }

    public IntelligenceListResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public IntelligenceListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public IntelligenceListResponseBody setData(java.util.List<IntelligenceListResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<IntelligenceListResponseBodyData> getData() {
        return this.data;
    }

    public IntelligenceListResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public IntelligenceListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public IntelligenceListResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public IntelligenceListResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public IntelligenceListResponseBody setPageInfo(IntelligenceListResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public IntelligenceListResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public IntelligenceListResponseBody setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Integer getPageNo() {
        return this.pageNo;
    }

    public IntelligenceListResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public IntelligenceListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public IntelligenceListResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class IntelligenceListResponseBodyDataIntelligenceList extends TeaModel {
        /**
         * <p>The account relation type. Valid values:</p>
         * <ul>
         * <li>1: Cloud relation.</li>
         * <li>2: MaaS relation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BusinessRelationType")
        public Integer businessRelationType;

        /**
         * <p>The customer name.</p>
         * 
         * <strong>example:</strong>
         * <p>XXX Co., Ltd</p>
         */
        @NameInMap("CustomerName")
        public String customerName;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-09 10:12:53</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The intelligence ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1819180</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The original intelligence ID in the intelligence system.</p>
         */
        @NameInMap("IntelligenceId")
        public String intelligenceId;

        /**
         * <p>The intelligence name.</p>
         * 
         * <strong>example:</strong>
         * <p>Customers with insufficient MaaS-Qoder seats - Enterprise</p>
         */
        @NameInMap("IntelligenceName")
        public String intelligenceName;

        /**
         * <p>The intelligence status. Valid values:</p>
         * <ul>
         * <li>1: Unprocessed.</li>
         * <li>2: Following up.</li>
         * <li>3: Not interested.</li>
         * <li>4: Interested.</li>
         * <li>5: Invalid.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("IntelligenceStatus")
        public Integer intelligenceStatus;

        /**
         * <p>The intelligence type. Valid values:</p>
         * <ul>
         * <li>1: Customer.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IntelligenceType")
        public Integer intelligenceType;

        /**
         * <p>The recommendation reason.</p>
         * 
         * <strong>example:</strong>
         * <p>The customer has invoked the qwen3.8-max model in the last 7 days. Follow up on the MaaS opportunity for the customer</p>
         */
        @NameInMap("RecommendReason")
        public String recommendReason;

        /**
         * <p>The customer UID.</p>
         * 
         * <strong>example:</strong>
         * <p>1816896780933758</p>
         */
        @NameInMap("Uid")
        public Long uid;

        public static IntelligenceListResponseBodyDataIntelligenceList build(java.util.Map<String, ?> map) throws Exception {
            IntelligenceListResponseBodyDataIntelligenceList self = new IntelligenceListResponseBodyDataIntelligenceList();
            return TeaModel.build(map, self);
        }

        public IntelligenceListResponseBodyDataIntelligenceList setBusinessRelationType(Integer businessRelationType) {
            this.businessRelationType = businessRelationType;
            return this;
        }
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        public IntelligenceListResponseBodyDataIntelligenceList setCustomerName(String customerName) {
            this.customerName = customerName;
            return this;
        }
        public String getCustomerName() {
            return this.customerName;
        }

        public IntelligenceListResponseBodyDataIntelligenceList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public IntelligenceListResponseBodyDataIntelligenceList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public IntelligenceListResponseBodyDataIntelligenceList setIntelligenceId(String intelligenceId) {
            this.intelligenceId = intelligenceId;
            return this;
        }
        public String getIntelligenceId() {
            return this.intelligenceId;
        }

        public IntelligenceListResponseBodyDataIntelligenceList setIntelligenceName(String intelligenceName) {
            this.intelligenceName = intelligenceName;
            return this;
        }
        public String getIntelligenceName() {
            return this.intelligenceName;
        }

        public IntelligenceListResponseBodyDataIntelligenceList setIntelligenceStatus(Integer intelligenceStatus) {
            this.intelligenceStatus = intelligenceStatus;
            return this;
        }
        public Integer getIntelligenceStatus() {
            return this.intelligenceStatus;
        }

        public IntelligenceListResponseBodyDataIntelligenceList setIntelligenceType(Integer intelligenceType) {
            this.intelligenceType = intelligenceType;
            return this;
        }
        public Integer getIntelligenceType() {
            return this.intelligenceType;
        }

        public IntelligenceListResponseBodyDataIntelligenceList setRecommendReason(String recommendReason) {
            this.recommendReason = recommendReason;
            return this;
        }
        public String getRecommendReason() {
            return this.recommendReason;
        }

        public IntelligenceListResponseBodyDataIntelligenceList setUid(Long uid) {
            this.uid = uid;
            return this;
        }
        public Long getUid() {
            return this.uid;
        }

    }

    public static class IntelligenceListResponseBodyData extends TeaModel {
        /**
         * <p>The Alibaba Cloud logon name of the customer that corresponds to the UID.</p>
         * 
         * <strong>example:</strong>
         * <p>testdb_user</p>
         */
        @NameInMap("AccountName")
        public String accountName;

        /**
         * <p>The account relation type. Valid values:</p>
         * <ul>
         * <li>1: Cloud relation.</li>
         * <li>2: MaaS relation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BusinessRelationType")
        public Integer businessRelationType;

        /**
         * <p>The customer name.</p>
         * 
         * <strong>example:</strong>
         * <p>XXXX Co., Ltd</p>
         */
        @NameInMap("CustomerName")
        public String customerName;

        /**
         * <p>The names of the employees following up. Multiple names are separated by commas.</p>
         * 
         * <strong>example:</strong>
         * <p>abc</p>
         */
        @NameInMap("EmployeeAccountName")
        public String employeeAccountName;

        /**
         * <p>The follow-up duration in business days. This value is calculated only when GroupStatus is 2. Otherwise, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("FollowDays")
        public Integer followDays;

        /**
         * <p>The time when the group was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-07 10:27:46</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>102927</p>
         */
        @NameInMap("GroupId")
        public Long groupId;

        /**
         * <p>The group status. Valid values:</p>
         * <ul>
         * <li>1: Unprocessed.</li>
         * <li>2: Following up.</li>
         * <li>3: Not interested.</li>
         * <li>4: Interested.</li>
         * <li>5: Invalid.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("GroupStatus")
        public Integer groupStatus;

        /**
         * <p>The number of intelligence items in the group.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("IntelligenceCount")
        public Integer intelligenceCount;

        /**
         * <p>The intelligence details in the group.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("IntelligenceList")
        public java.util.List<IntelligenceListResponseBodyDataIntelligenceList> intelligenceList;

        /**
         * <p>The time of the latest intelligence item. This field is used for sorting the list.</p>
         */
        @NameInMap("LatestIntelligenceTime")
        public String latestIntelligenceTime;

        /**
         * <p>The partner PK.</p>
         * 
         * <strong>example:</strong>
         * <p>1235461276521</p>
         */
        @NameInMap("PartnerPk")
        public Long partnerPk;

        /**
         * <p>The customer UID.</p>
         * 
         * <strong>example:</strong>
         * <p>1647668856741998</p>
         */
        @NameInMap("Uid")
        public Long uid;

        public static IntelligenceListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            IntelligenceListResponseBodyData self = new IntelligenceListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public IntelligenceListResponseBodyData setAccountName(String accountName) {
            this.accountName = accountName;
            return this;
        }
        public String getAccountName() {
            return this.accountName;
        }

        public IntelligenceListResponseBodyData setBusinessRelationType(Integer businessRelationType) {
            this.businessRelationType = businessRelationType;
            return this;
        }
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        public IntelligenceListResponseBodyData setCustomerName(String customerName) {
            this.customerName = customerName;
            return this;
        }
        public String getCustomerName() {
            return this.customerName;
        }

        public IntelligenceListResponseBodyData setEmployeeAccountName(String employeeAccountName) {
            this.employeeAccountName = employeeAccountName;
            return this;
        }
        public String getEmployeeAccountName() {
            return this.employeeAccountName;
        }

        public IntelligenceListResponseBodyData setFollowDays(Integer followDays) {
            this.followDays = followDays;
            return this;
        }
        public Integer getFollowDays() {
            return this.followDays;
        }

        public IntelligenceListResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public IntelligenceListResponseBodyData setGroupId(Long groupId) {
            this.groupId = groupId;
            return this;
        }
        public Long getGroupId() {
            return this.groupId;
        }

        public IntelligenceListResponseBodyData setGroupStatus(Integer groupStatus) {
            this.groupStatus = groupStatus;
            return this;
        }
        public Integer getGroupStatus() {
            return this.groupStatus;
        }

        public IntelligenceListResponseBodyData setIntelligenceCount(Integer intelligenceCount) {
            this.intelligenceCount = intelligenceCount;
            return this;
        }
        public Integer getIntelligenceCount() {
            return this.intelligenceCount;
        }

        public IntelligenceListResponseBodyData setIntelligenceList(java.util.List<IntelligenceListResponseBodyDataIntelligenceList> intelligenceList) {
            this.intelligenceList = intelligenceList;
            return this;
        }
        public java.util.List<IntelligenceListResponseBodyDataIntelligenceList> getIntelligenceList() {
            return this.intelligenceList;
        }

        public IntelligenceListResponseBodyData setLatestIntelligenceTime(String latestIntelligenceTime) {
            this.latestIntelligenceTime = latestIntelligenceTime;
            return this;
        }
        public String getLatestIntelligenceTime() {
            return this.latestIntelligenceTime;
        }

        public IntelligenceListResponseBodyData setPartnerPk(Long partnerPk) {
            this.partnerPk = partnerPk;
            return this;
        }
        public Long getPartnerPk() {
            return this.partnerPk;
        }

        public IntelligenceListResponseBodyData setUid(Long uid) {
            this.uid = uid;
            return this;
        }
        public Long getUid() {
            return this.uid;
        }

    }

    public static class IntelligenceListResponseBodyPageInfo extends TeaModel {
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

        public static IntelligenceListResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            IntelligenceListResponseBodyPageInfo self = new IntelligenceListResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public IntelligenceListResponseBodyPageInfo setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public IntelligenceListResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public IntelligenceListResponseBodyPageInfo setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

}
