// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ListAgentUsageConversationsResponseBody extends TeaModel {
    /**
     * <p>The settled usage. Intelligent O&amp;M records are aggregated by TaskId, while records from other sources are aggregated by session. The usage type can be free, postpay, included, or mixed.</p>
     */
    @NameInMap("Data")
    public ListAgentUsageConversationsResponseBodyData data;

    /**
     * <p>The unique identifier of the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>20B57C06-AB61-4A87-9F43-D3AD4399319F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAgentUsageConversationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAgentUsageConversationsResponseBody self = new ListAgentUsageConversationsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAgentUsageConversationsResponseBody setData(ListAgentUsageConversationsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAgentUsageConversationsResponseBodyData getData() {
        return this.data;
    }

    public ListAgentUsageConversationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAgentUsageConversationsResponseBodyDataItems extends TeaModel {
        /**
         * <p>The time when the alert occurred, in UTC ISO 8601 format. You can use this time to set the filter range for alert records.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02T08:10:00Z</p>
         */
        @NameInMap("AlertTime")
        public String alertTime;

        /**
         * <p>The UUID of the associated IM channel. This field can be empty if there is no associated IM channel or if the channel is invisible to the caller.</p>
         * 
         * <strong>example:</strong>
         * <p>c72ca8e4-70f7-4a2a-9a09-c3c35c4738ec</p>
         */
        @NameInMap("ChannelId")
        public String channelId;

        /**
         * <p>The type of the visible IM channel. Valid values: dingtalk (DingTalk), feishu (Lark), and wechat (WeCom). This field is empty when the type is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>dingtalk</p>
         */
        @NameInMap("ChannelType")
        public String channelType;

        /**
         * <p>The UUID of the session. Inspection or alert analysis records are identified by TaskId.</p>
         * 
         * <strong>example:</strong>
         * <p>14bd2b24-0cb1-4b13-8c58-ec472830824f</p>
         */
        @NameInMap("ConversationId")
        public String conversationId;

        /**
         * <p>The ID of the associated connection flow. This field can be empty when there is no visible association.</p>
         * 
         * <strong>example:</strong>
         * <p>flow-0bf1640de8714271a2d5</p>
         */
        @NameInMap("FlowId")
        public String flowId;

        /**
         * <p>Indicates whether the associated scheduled task or IM channel is deleted. If deleted, you can still view the usage details, but the related redirect fields are empty. This field is not returned for other sources or when the association is missing.</p>
         */
        @NameInMap("IsDeleted")
        public Boolean isDeleted;

        /**
         * <p>The execution completion time corresponding to the most recent usage settlement for this record. The time is recorded in UTC, with the date and time separated by T. Fractional seconds are allowed, and the time zone suffix is omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02T08:15:42</p>
         */
        @NameInMap("LastUsedAt")
        public String lastUsedAt;

        /**
         * <p>The list of model IDs that generated the usage.</p>
         */
        @NameInMap("Models")
        public java.util.List<String> models;

        /**
         * <p>The session title or the display name of the inspection or alert analysis record.</p>
         * 
         * <strong>example:</strong>
         * <p>Query instances in the Beijing region</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The execution type of intelligent O&amp;M. Valid values: inspection and alert. This field is empty for session records.</p>
         * 
         * <strong>example:</strong>
         * <p>inspection</p>
         */
        @NameInMap("RecordType")
        public String recordType;

        /**
         * <p>The ID of the scheduled task associated with the current session. You can use this ID together with ConversationId to open the task run records.</p>
         * 
         * <strong>example:</strong>
         * <p>68c91a09-59e0-4050-b477-5188653c82d4</p>
         */
        @NameInMap("ScheduleId")
        public String scheduleId;

        /**
         * <p>The name of the scheduled task. This field is returned only for scheduled task sessions and when the task is associated with the same Alibaba Cloud account and application.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily instance check</p>
         */
        @NameInMap("ScheduleName")
        public String scheduleName;

        /**
         * <p>The ID of the scheduled inspection plan. You can use this ID to access the inspection report list of the plan. This field is empty for manual inspections.</p>
         * 
         * <strong>example:</strong>
         * <p>97317830-5092-48a1-a1e2-15a7dc9fd204</p>
         */
        @NameInMap("ScheduledId")
        public String scheduledId;

        /**
         * <p>The usage source. A value of chat indicates a normal conversation, im indicates an IM channel, scheduled_task indicates a scheduled task, and ai_post indicates inspection or alert analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>im</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The time when the inspection record was generated, in UTC ISO 8601 format. You can use this time to locate the inspection report.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02T08:00:00Z</p>
         */
        @NameInMap("StartedAt")
        public String startedAt;

        /**
         * <p>The ID of the task executed by intelligent O&amp;M.</p>
         * 
         * <strong>example:</strong>
         * <p>7aede8570a9945e08053a17a32fc3756</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The settled usage for this record, in credits, rounded to one decimal place.</p>
         * 
         * <strong>example:</strong>
         * <p>48.5</p>
         */
        @NameInMap("TotalCredits")
        public String totalCredits;

        /**
         * <p>The usage type. A value of free indicates free quota, postpay indicates pay-as-you-go, included indicates usage within a plan, and mixed indicates a combination of multiple usage types.</p>
         * 
         * <strong>example:</strong>
         * <p>free</p>
         */
        @NameInMap("UsageType")
        public String usageType;

        public static ListAgentUsageConversationsResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListAgentUsageConversationsResponseBodyDataItems self = new ListAgentUsageConversationsResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListAgentUsageConversationsResponseBodyDataItems setAlertTime(String alertTime) {
            this.alertTime = alertTime;
            return this;
        }
        public String getAlertTime() {
            return this.alertTime;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setChannelId(String channelId) {
            this.channelId = channelId;
            return this;
        }
        public String getChannelId() {
            return this.channelId;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setChannelType(String channelType) {
            this.channelType = channelType;
            return this;
        }
        public String getChannelType() {
            return this.channelType;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setFlowId(String flowId) {
            this.flowId = flowId;
            return this;
        }
        public String getFlowId() {
            return this.flowId;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setIsDeleted(Boolean isDeleted) {
            this.isDeleted = isDeleted;
            return this;
        }
        public Boolean getIsDeleted() {
            return this.isDeleted;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setLastUsedAt(String lastUsedAt) {
            this.lastUsedAt = lastUsedAt;
            return this;
        }
        public String getLastUsedAt() {
            return this.lastUsedAt;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setModels(java.util.List<String> models) {
            this.models = models;
            return this;
        }
        public java.util.List<String> getModels() {
            return this.models;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setRecordType(String recordType) {
            this.recordType = recordType;
            return this;
        }
        public String getRecordType() {
            return this.recordType;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setScheduleId(String scheduleId) {
            this.scheduleId = scheduleId;
            return this;
        }
        public String getScheduleId() {
            return this.scheduleId;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setScheduleName(String scheduleName) {
            this.scheduleName = scheduleName;
            return this;
        }
        public String getScheduleName() {
            return this.scheduleName;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setScheduledId(String scheduledId) {
            this.scheduledId = scheduledId;
            return this;
        }
        public String getScheduledId() {
            return this.scheduledId;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setTotalCredits(String totalCredits) {
            this.totalCredits = totalCredits;
            return this;
        }
        public String getTotalCredits() {
            return this.totalCredits;
        }

        public ListAgentUsageConversationsResponseBodyDataItems setUsageType(String usageType) {
            this.usageType = usageType;
            return this;
        }
        public String getUsageType() {
            return this.usageType;
        }

    }

    public static class ListAgentUsageConversationsResponseBodyData extends TeaModel {
        /**
         * <p>The session, inspection, or alert analysis usage records on the current page.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListAgentUsageConversationsResponseBodyDataItems> items;

        /**
         * <p>The cursor for the next page. This field is empty when the end of the list is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02T08:15:42|14bd2b24-0cb1-4b13-8c58-ec472830824f</p>
         */
        @NameInMap("NextCursor")
        public String nextCursor;

        /**
         * <p>The total number of sessions and tasks that meet the filter conditions. Intelligent O&amp;M records are aggregated by executed tasks, while records from other sources are aggregated by session. The total count is not affected by the page size or cursor.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        public static ListAgentUsageConversationsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAgentUsageConversationsResponseBodyData self = new ListAgentUsageConversationsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAgentUsageConversationsResponseBodyData setItems(java.util.List<ListAgentUsageConversationsResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListAgentUsageConversationsResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListAgentUsageConversationsResponseBodyData setNextCursor(String nextCursor) {
            this.nextCursor = nextCursor;
            return this;
        }
        public String getNextCursor() {
            return this.nextCursor;
        }

        public ListAgentUsageConversationsResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
