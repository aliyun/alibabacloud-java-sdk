// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetConversationsResponseBody extends TeaModel {
    /**
     * <p>The request result.</p>
     */
    @NameInMap("Data")
    public java.util.List<GetConversationsResponseBodyData> data;

    /**
     * <p>Indicates whether more pages exist.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("HasMore")
    public String hasMore;

    /**
     * <p>The Settings for the number of entries per page during paging in a paged query. Valid values: 1 to 100. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Limit")
    public Long limit;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>FE9C65D7-930F-57A5-A207-8C396329****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetConversationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetConversationsResponseBody self = new GetConversationsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetConversationsResponseBody setData(java.util.List<GetConversationsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<GetConversationsResponseBodyData> getData() {
        return this.data;
    }

    public GetConversationsResponseBody setHasMore(String hasMore) {
        this.hasMore = hasMore;
        return this;
    }
    public String getHasMore() {
        return this.hasMore;
    }

    public GetConversationsResponseBody setLimit(Long limit) {
        this.limit = limit;
        return this;
    }
    public Long getLimit() {
        return this.limit;
    }

    public GetConversationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetConversationsResponseBodyData extends TeaModel {
        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1764055092</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>The ID of the historical conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>60b335ca-124d-4ee1-864b-de554987****</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The conversation introduction.</p>
         * 
         * <strong>example:</strong>
         * <p>Test searching for RDS resources</p>
         */
        @NameInMap("Introduction")
        public String introduction;

        /**
         * <p>The running status of the session.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsRunning")
        public Boolean isRunning;

        /**
         * <p>The name of the historical conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>Search for RDS resources</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the message that first triggered the scheduled task. This parameter is returned only when a scheduled task is specified.</p>
         * 
         * <strong>example:</strong>
         * <p>7f4a9b2c-63de-4e81-9a27-5cb8d103e6f2</p>
         */
        @NameInMap("ScheduledMessageId")
        public String scheduledMessageId;

        /**
         * <p>The trigger type of the first run of the scheduled task. This parameter is returned only when the task run record provides a trigger type.</p>
         * 
         * <strong>example:</strong>
         * <p>scheduled</p>
         */
        @NameInMap("ScheduledTriggerType")
        public String scheduledTriggerType;

        /**
         * <p>The session status.</p>
         * 
         * <strong>example:</strong>
         * <p>idle</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>1785919275</p>
         */
        @NameInMap("UpdatedAt")
        public String updatedAt;

        public static GetConversationsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetConversationsResponseBodyData self = new GetConversationsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetConversationsResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetConversationsResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetConversationsResponseBodyData setIntroduction(String introduction) {
            this.introduction = introduction;
            return this;
        }
        public String getIntroduction() {
            return this.introduction;
        }

        public GetConversationsResponseBodyData setIsRunning(Boolean isRunning) {
            this.isRunning = isRunning;
            return this;
        }
        public Boolean getIsRunning() {
            return this.isRunning;
        }

        public GetConversationsResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetConversationsResponseBodyData setScheduledMessageId(String scheduledMessageId) {
            this.scheduledMessageId = scheduledMessageId;
            return this;
        }
        public String getScheduledMessageId() {
            return this.scheduledMessageId;
        }

        public GetConversationsResponseBodyData setScheduledTriggerType(String scheduledTriggerType) {
            this.scheduledTriggerType = scheduledTriggerType;
            return this;
        }
        public String getScheduledTriggerType() {
            return this.scheduledTriggerType;
        }

        public GetConversationsResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetConversationsResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
