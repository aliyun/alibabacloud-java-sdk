// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class IntelligenceDetailResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial when the RAM user lacks the required permissions.</p>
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
    public IntelligenceDetailResponseBodyData data;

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

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9C14ADFE-DF0A-54D4-8BD5-45D0839246B4</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static IntelligenceDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        IntelligenceDetailResponseBody self = new IntelligenceDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public IntelligenceDetailResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public IntelligenceDetailResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public IntelligenceDetailResponseBody setData(IntelligenceDetailResponseBodyData data) {
        this.data = data;
        return this;
    }
    public IntelligenceDetailResponseBodyData getData() {
        return this.data;
    }

    public IntelligenceDetailResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public IntelligenceDetailResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public IntelligenceDetailResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public IntelligenceDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class IntelligenceDetailResponseBodyData extends TeaModel {
        /**
         * <p>The Alibaba Cloud logon name of the customer that corresponds to the UID.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("AccountName")
        public String accountName;

        /**
         * <p>The account association type. Valid values: 1: Cloud association. 2: MaaS association.</p>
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
         * <p>XXXX Co., Ltd</p>
         */
        @NameInMap("CustomerName")
        public String customerName;

        /**
         * <p>The names of the employees following up. Multiple names are separated by commas.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("EmployeeAccountName")
        public String employeeAccountName;

        /**
         * <p>The latest feedback information.</p>
         * 
         * <strong>example:</strong>
         * <p>Contacted the customer. The customer is interested. An order has been placed</p>
         */
        @NameInMap("FeedbackInfo")
        public String feedbackInfo;

        /**
         * <p>The operator who provided the most recent feedback.</p>
         * 
         * <strong>example:</strong>
         * <p>abc</p>
         */
        @NameInMap("FeedbackOperator")
        public String feedbackOperator;

        /**
         * <p>The feedback status.</p>
         */
        @NameInMap("FeedbackStatus")
        public String feedbackStatus;

        /**
         * <p>The time of the first feedback.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-07 10:27:46</p>
         */
        @NameInMap("FeedbackTime")
        public String feedbackTime;

        /**
         * <p>The follow-up duration in working days. This value is calculated only when GroupStatus is 2. Otherwise, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("FollowDays")
        public Integer followDays;

        /**
         * <p>The creation time of the group.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-07 10:27:46</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The ID of the group.</p>
         * 
         * <strong>example:</strong>
         * <p>12331</p>
         */
        @NameInMap("GroupId")
        public Long groupId;

        /**
         * <p>The group status. Valid values: 1: Unprocessed. 2: Following up. 3: Not interested. 4: Interested. 5: Invalidated.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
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
         * <p>The time of the latest intelligence. This field is used for sorting the list.</p>
         */
        @NameInMap("LatestIntelligenceTime")
        public String latestIntelligenceTime;

        /**
         * <p>The ID of the opportunity associated with the feedback.</p>
         * 
         * <strong>example:</strong>
         * <p>202610121123</p>
         */
        @NameInMap("OpportunityId")
        public String opportunityId;

        /**
         * <p>The name of the opportunity associated with the feedback.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud migration opportunity</p>
         */
        @NameInMap("OpportunityName")
        public String opportunityName;

        /**
         * <p>The partner PK.</p>
         * 
         * <strong>example:</strong>
         * <p>123453267812</p>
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

        public static IntelligenceDetailResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            IntelligenceDetailResponseBodyData self = new IntelligenceDetailResponseBodyData();
            return TeaModel.build(map, self);
        }

        public IntelligenceDetailResponseBodyData setAccountName(String accountName) {
            this.accountName = accountName;
            return this;
        }
        public String getAccountName() {
            return this.accountName;
        }

        public IntelligenceDetailResponseBodyData setBusinessRelationType(Integer businessRelationType) {
            this.businessRelationType = businessRelationType;
            return this;
        }
        public Integer getBusinessRelationType() {
            return this.businessRelationType;
        }

        public IntelligenceDetailResponseBodyData setCustomerName(String customerName) {
            this.customerName = customerName;
            return this;
        }
        public String getCustomerName() {
            return this.customerName;
        }

        public IntelligenceDetailResponseBodyData setEmployeeAccountName(String employeeAccountName) {
            this.employeeAccountName = employeeAccountName;
            return this;
        }
        public String getEmployeeAccountName() {
            return this.employeeAccountName;
        }

        public IntelligenceDetailResponseBodyData setFeedbackInfo(String feedbackInfo) {
            this.feedbackInfo = feedbackInfo;
            return this;
        }
        public String getFeedbackInfo() {
            return this.feedbackInfo;
        }

        public IntelligenceDetailResponseBodyData setFeedbackOperator(String feedbackOperator) {
            this.feedbackOperator = feedbackOperator;
            return this;
        }
        public String getFeedbackOperator() {
            return this.feedbackOperator;
        }

        public IntelligenceDetailResponseBodyData setFeedbackStatus(String feedbackStatus) {
            this.feedbackStatus = feedbackStatus;
            return this;
        }
        public String getFeedbackStatus() {
            return this.feedbackStatus;
        }

        public IntelligenceDetailResponseBodyData setFeedbackTime(String feedbackTime) {
            this.feedbackTime = feedbackTime;
            return this;
        }
        public String getFeedbackTime() {
            return this.feedbackTime;
        }

        public IntelligenceDetailResponseBodyData setFollowDays(Integer followDays) {
            this.followDays = followDays;
            return this;
        }
        public Integer getFollowDays() {
            return this.followDays;
        }

        public IntelligenceDetailResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public IntelligenceDetailResponseBodyData setGroupId(Long groupId) {
            this.groupId = groupId;
            return this;
        }
        public Long getGroupId() {
            return this.groupId;
        }

        public IntelligenceDetailResponseBodyData setGroupStatus(Integer groupStatus) {
            this.groupStatus = groupStatus;
            return this;
        }
        public Integer getGroupStatus() {
            return this.groupStatus;
        }

        public IntelligenceDetailResponseBodyData setIntelligenceCount(Integer intelligenceCount) {
            this.intelligenceCount = intelligenceCount;
            return this;
        }
        public Integer getIntelligenceCount() {
            return this.intelligenceCount;
        }

        public IntelligenceDetailResponseBodyData setLatestIntelligenceTime(String latestIntelligenceTime) {
            this.latestIntelligenceTime = latestIntelligenceTime;
            return this;
        }
        public String getLatestIntelligenceTime() {
            return this.latestIntelligenceTime;
        }

        public IntelligenceDetailResponseBodyData setOpportunityId(String opportunityId) {
            this.opportunityId = opportunityId;
            return this;
        }
        public String getOpportunityId() {
            return this.opportunityId;
        }

        public IntelligenceDetailResponseBodyData setOpportunityName(String opportunityName) {
            this.opportunityName = opportunityName;
            return this;
        }
        public String getOpportunityName() {
            return this.opportunityName;
        }

        public IntelligenceDetailResponseBodyData setPartnerPk(Long partnerPk) {
            this.partnerPk = partnerPk;
            return this;
        }
        public Long getPartnerPk() {
            return this.partnerPk;
        }

        public IntelligenceDetailResponseBodyData setUid(Long uid) {
            this.uid = uid;
            return this;
        }
        public Long getUid() {
            return this.uid;
        }

    }

}
