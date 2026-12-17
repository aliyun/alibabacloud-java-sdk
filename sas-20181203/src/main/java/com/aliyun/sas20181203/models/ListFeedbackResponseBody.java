// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListFeedbackResponseBody extends TeaModel {
    /**
     * <p>The list of feedback tickets.</p>
     */
    @NameInMap("Feedbacks")
    public java.util.List<ListFeedbackResponseBodyFeedbacks> feedbacks;

    /**
     * <p>The pagination information of the query results.</p>
     */
    @NameInMap("PageInfo")
    public ListFeedbackResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A0A81C3B-96DB-51D3-A8EE-31AF3209DD58</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListFeedbackResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListFeedbackResponseBody self = new ListFeedbackResponseBody();
        return TeaModel.build(map, self);
    }

    public ListFeedbackResponseBody setFeedbacks(java.util.List<ListFeedbackResponseBodyFeedbacks> feedbacks) {
        this.feedbacks = feedbacks;
        return this;
    }
    public java.util.List<ListFeedbackResponseBodyFeedbacks> getFeedbacks() {
        return this.feedbacks;
    }

    public ListFeedbackResponseBody setPageInfo(ListFeedbackResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListFeedbackResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListFeedbackResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListFeedbackResponseBodyFeedbacks extends TeaModel {
        /**
         * <p>The time when the feedback ticket was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1773215949000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The ID of the feedback ticket.</p>
         * 
         * <strong>example:</strong>
         * <p>818a1fa5-42d8-48d8-8a24-8d67ed9e****</p>
         */
        @NameInMap("FeedbackId")
        public String feedbackId;

        /**
         * <p>Specifies whether the ticket is read. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Unread.</li>
         * <li><strong>2</strong>: Read.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ReadStatus")
        public Integer readStatus;

        /**
         * <p>The reply message for the feedback ticket.</p>
         * 
         * <strong>example:</strong>
         * <p>Thank you for your suggestion! The requested field has been published.</p>
         */
        @NameInMap("ResultUserMessage")
        public String resultUserMessage;

        /**
         * <p>The status of the feedback ticket. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Processing.</li>
         * <li><strong>2</strong>: Accepted.</li>
         * <li><strong>3</strong>: Rejected.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The feedback content.</p>
         * 
         * <strong>example:</strong>
         * <p>The &quot;field&quot; field needs to be made accessible.</p>
         */
        @NameInMap("UserContent")
        public String userContent;

        public static ListFeedbackResponseBodyFeedbacks build(java.util.Map<String, ?> map) throws Exception {
            ListFeedbackResponseBodyFeedbacks self = new ListFeedbackResponseBodyFeedbacks();
            return TeaModel.build(map, self);
        }

        public ListFeedbackResponseBodyFeedbacks setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListFeedbackResponseBodyFeedbacks setFeedbackId(String feedbackId) {
            this.feedbackId = feedbackId;
            return this;
        }
        public String getFeedbackId() {
            return this.feedbackId;
        }

        public ListFeedbackResponseBodyFeedbacks setReadStatus(Integer readStatus) {
            this.readStatus = readStatus;
            return this;
        }
        public Integer getReadStatus() {
            return this.readStatus;
        }

        public ListFeedbackResponseBodyFeedbacks setResultUserMessage(String resultUserMessage) {
            this.resultUserMessage = resultUserMessage;
            return this;
        }
        public String getResultUserMessage() {
            return this.resultUserMessage;
        }

        public ListFeedbackResponseBodyFeedbacks setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListFeedbackResponseBodyFeedbacks setUserContent(String userContent) {
            this.userContent = userContent;
            return this;
        }
        public String getUserContent() {
            return this.userContent;
        }

    }

    public static class ListFeedbackResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The page number of the current page displayed in a paged query when using paging.</p>
         * <blockquote>
         * <p>This parameter is not returned if <strong>UseNextToken</strong> is set to <strong>true</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>The NextToken value returned when the NextToken method is used.</p>
         * <blockquote>
         * <p>This parameter is returned only when the NextToken method is used. If this parameter is empty, no more data is available.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>AAAAAWWsWaKf+JGhJQiSgFAWTx8=</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        /**
         * <p>The total number of entries returned.</p>
         * 
         * <strong>example:</strong>
         * <p>27</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListFeedbackResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListFeedbackResponseBodyPageInfo self = new ListFeedbackResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListFeedbackResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListFeedbackResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListFeedbackResponseBodyPageInfo setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListFeedbackResponseBodyPageInfo setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListFeedbackResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
