// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListFeatureTestingReferencesResponseBody extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ListFeatureTestingReferencesResponseBodyData data;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListFeatureTestingReferencesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListFeatureTestingReferencesResponseBody self = new ListFeatureTestingReferencesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListFeatureTestingReferencesResponseBody setData(ListFeatureTestingReferencesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListFeatureTestingReferencesResponseBodyData getData() {
        return this.data;
    }

    public ListFeatureTestingReferencesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListFeatureTestingReferencesResponseBodyDataItems extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("ConversationId")
        public String conversationId;

        @NameInMap("ExecutionId")
        public String executionId;

        /**
         * <p>功能目录中的真实功能 UUID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("FeatureId")
        public String featureId;

        /**
         * <p>确认任务时保存的功能修订。</p>
         */
        @NameInMap("FeatureRevision")
        public Long featureRevision;

        /**
         * <p>task_scope 读取已确认任务，execution 读取已持久化执行范围中的引用。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ReferenceType")
        public String referenceType;

        @NameInMap("ReportId")
        public String reportId;

        /**
         * <p>执行报告当前的修订号。</p>
         */
        @NameInMap("ReportRevision")
        public Long reportRevision;

        /**
         * <p>已确认的会话任务 ID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        public static ListFeatureTestingReferencesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListFeatureTestingReferencesResponseBodyDataItems self = new ListFeatureTestingReferencesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListFeatureTestingReferencesResponseBodyDataItems setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public ListFeatureTestingReferencesResponseBodyDataItems setExecutionId(String executionId) {
            this.executionId = executionId;
            return this;
        }
        public String getExecutionId() {
            return this.executionId;
        }

        public ListFeatureTestingReferencesResponseBodyDataItems setFeatureId(String featureId) {
            this.featureId = featureId;
            return this;
        }
        public String getFeatureId() {
            return this.featureId;
        }

        public ListFeatureTestingReferencesResponseBodyDataItems setFeatureRevision(Long featureRevision) {
            this.featureRevision = featureRevision;
            return this;
        }
        public Long getFeatureRevision() {
            return this.featureRevision;
        }

        public ListFeatureTestingReferencesResponseBodyDataItems setReferenceType(String referenceType) {
            this.referenceType = referenceType;
            return this;
        }
        public String getReferenceType() {
            return this.referenceType;
        }

        public ListFeatureTestingReferencesResponseBodyDataItems setReportId(String reportId) {
            this.reportId = reportId;
            return this;
        }
        public String getReportId() {
            return this.reportId;
        }

        public ListFeatureTestingReferencesResponseBodyDataItems setReportRevision(Long reportRevision) {
            this.reportRevision = reportRevision;
            return this;
        }
        public Long getReportRevision() {
            return this.reportRevision;
        }

        public ListFeatureTestingReferencesResponseBodyDataItems setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

    public static class ListFeatureTestingReferencesResponseBodyData extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListFeatureTestingReferencesResponseBodyDataItems> items;

        /**
         * <p>本页最多返回的条数，默认 20。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>同一 Action 和筛选条件下上一页返回的游标。</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        public static ListFeatureTestingReferencesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListFeatureTestingReferencesResponseBodyData self = new ListFeatureTestingReferencesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListFeatureTestingReferencesResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListFeatureTestingReferencesResponseBodyData setItems(java.util.List<ListFeatureTestingReferencesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListFeatureTestingReferencesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListFeatureTestingReferencesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListFeatureTestingReferencesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
