// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class ListCopilotSessionMessagesResponseBody extends TeaModel {
    /**
     * <p>The returned status code. A value of Success indicates that the request was successful. Other values indicate that the request failed.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("data")
    public ListCopilotSessionMessagesResponseBodyData data;

    /**
     * <p>A backward-compatible field that may be omitted. Use data.maxResults instead.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The error message. If the code is Success, this field is empty. Otherwise, this field contains the request error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Service temporarily unavailable</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID, which can be used for end-to-end diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>5BC79EF5-798B-5499-9683-4E14EBBBF712</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListCopilotSessionMessagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCopilotSessionMessagesResponseBody self = new ListCopilotSessionMessagesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCopilotSessionMessagesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListCopilotSessionMessagesResponseBody setData(ListCopilotSessionMessagesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListCopilotSessionMessagesResponseBodyData getData() {
        return this.data;
    }

    public ListCopilotSessionMessagesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListCopilotSessionMessagesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListCopilotSessionMessagesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListCopilotSessionMessagesResponseBodyDataMessagesContent extends TeaModel {
        /**
         * <p>The readable text content in the event. This field is empty if no readable string is available.</p>
         * 
         * <strong>example:</strong>
         * <p>Checking</p>
         */
        @NameInMap("text")
        public String text;

        /**
         * <p>The event type, such as USER_MESSAGE, TEXT_MESSAGE_CONTENT, or TOOL_CALL_ARGS. This is not fixed to text.</p>
         * 
         * <strong>example:</strong>
         * <p>TEXT_MESSAGE_CONTENT</p>
         */
        @NameInMap("type")
        public String type;

        public static ListCopilotSessionMessagesResponseBodyDataMessagesContent build(java.util.Map<String, ?> map) throws Exception {
            ListCopilotSessionMessagesResponseBodyDataMessagesContent self = new ListCopilotSessionMessagesResponseBodyDataMessagesContent();
            return TeaModel.build(map, self);
        }

        public ListCopilotSessionMessagesResponseBodyDataMessagesContent setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

        public ListCopilotSessionMessagesResponseBodyDataMessagesContent setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListCopilotSessionMessagesResponseBodyDataMessages extends TeaModel {
        /**
         * <p>The human-readable content summary of the event. To restore the complete interactive interface, use the original event in the metadata.</p>
         */
        @NameInMap("content")
        public java.util.List<ListCopilotSessionMessagesResponseBodyDataMessagesContent> content;

        /**
         * <p>The time when the historical event record was created, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:00:00+08:00</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The position of the event within the session, used for sorting and deduplication.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("eventId")
        public String eventId;

        /**
         * <p>Currently returns an empty string. Do not use this field to determine whether the execution has finished.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        @NameInMap("finishedAt")
        public String finishedAt;

        /**
         * <p>The ID of the historical event record.</p>
         * 
         * <strong>example:</strong>
         * <p>record-001</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The complete original event object. The internal fields retain their original protocol names, without recursive naming conversion or the need for additional JSON string parsing.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;TEXT_MESSAGE_CONTENT&quot;,&quot;messageId&quot;:&quot;m001&quot;,&quot;delta&quot;:&quot;Checking.&quot;}</p>
         */
        @NameInMap("metadata")
        public Object metadata;

        /**
         * <p>Currently returns an empty string. Do not use this field to identify the event type.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The role in the original event. Returns an empty string if the event does not contain a role.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The ID of the associated turn. This field is empty if there is no associated turn.</p>
         * 
         * <strong>example:</strong>
         * <p>t001</p>
         */
        @NameInMap("turnId")
        public String turnId;

        /**
         * <p>The token usage per event. This data is not currently returned. To query the cumulative usage of an execution, call GetCopilotSession.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("usage")
        public Object usage;

        public static ListCopilotSessionMessagesResponseBodyDataMessages build(java.util.Map<String, ?> map) throws Exception {
            ListCopilotSessionMessagesResponseBodyDataMessages self = new ListCopilotSessionMessagesResponseBodyDataMessages();
            return TeaModel.build(map, self);
        }

        public ListCopilotSessionMessagesResponseBodyDataMessages setContent(java.util.List<ListCopilotSessionMessagesResponseBodyDataMessagesContent> content) {
            this.content = content;
            return this;
        }
        public java.util.List<ListCopilotSessionMessagesResponseBodyDataMessagesContent> getContent() {
            return this.content;
        }

        public ListCopilotSessionMessagesResponseBodyDataMessages setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListCopilotSessionMessagesResponseBodyDataMessages setEventId(String eventId) {
            this.eventId = eventId;
            return this;
        }
        public String getEventId() {
            return this.eventId;
        }

        public ListCopilotSessionMessagesResponseBodyDataMessages setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public ListCopilotSessionMessagesResponseBodyDataMessages setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListCopilotSessionMessagesResponseBodyDataMessages setMetadata(Object metadata) {
            this.metadata = metadata;
            return this;
        }
        public Object getMetadata() {
            return this.metadata;
        }

        public ListCopilotSessionMessagesResponseBodyDataMessages setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListCopilotSessionMessagesResponseBodyDataMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public ListCopilotSessionMessagesResponseBodyDataMessages setTurnId(String turnId) {
            this.turnId = turnId;
            return this;
        }
        public String getTurnId() {
            return this.turnId;
        }

        public ListCopilotSessionMessagesResponseBodyDataMessages setUsage(Object usage) {
            this.usage = usage;
            return this;
        }
        public Object getUsage() {
            return this.usage;
        }

    }

    public static class ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask extends TeaModel {
        /**
         * <p>The ID of this scheduled execution. Multiple triggers of the same scheduled task use different runIds.</p>
         * 
         * <strong>example:</strong>
         * <p>run-example-001</p>
         */
        @NameInMap("runId")
        public String runId;

        /**
         * <p>The scheduled trigger time, in ISO 8601 format with a time zone. This field is empty if there is no record.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:00:00+00:00</p>
         */
        @NameInMap("scheduledAt")
        public String scheduledAt;

        /**
         * <p>The time when Copilot started processing this scheduled task, in ISO 8601 format with a time zone. This is not the time when the model generates the first token.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:00:03+00:00</p>
         */
        @NameInMap("startedAt")
        public String startedAt;

        /**
         * <p>The ID of the associated scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>42</p>
         */
        @NameInMap("taskId")
        public Long taskId;

        /**
         * <p>The name of the scheduled task at the time of this trigger.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily inspection</p>
         */
        @NameInMap("taskName")
        public String taskName;

        /**
         * <p>The scheduling time zone of the scheduled task, such as Asia/Shanghai.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timezone")
        public String timezone;

        public static ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask build(java.util.Map<String, ?> map) throws Exception {
            ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask self = new ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask();
            return TeaModel.build(map, self);
        }

        public ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask setScheduledAt(String scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }
        public String getScheduledAt() {
            return this.scheduledAt;
        }

        public ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask setTaskId(Long taskId) {
            this.taskId = taskId;
            return this;
        }
        public Long getTaskId() {
            return this.taskId;
        }

        public ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

        public ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

    }

    public static class ListCopilotSessionMessagesResponseBodyDataSession extends TeaModel {
        /**
         * <p>The agent identifier in the session summary. This does not represent the current executor. The current executor is determined by activeTurn.agentId.</p>
         * 
         * <strong>example:</strong>
         * <p>sysagent</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The time when the session was created, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:00:00+08:00</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The session ID, which is the same as sessionId. Use sessionId to initiate subsequent requests.</p>
         * 
         * <strong>example:</strong>
         * <p>s001</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The session title.</p>
         * 
         * <strong>example:</strong>
         * <p>Troubleshoot CPU load</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The snapshot information when the scheduled task is triggered. This is returned only for scheduled task sessions and is empty for sessions from other sources. Subsequent renaming or deletion of the task does not change the historical snapshot.</p>
         */
        @NameInMap("scheduledTask")
        public ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask scheduledTask;

        /**
         * <p>The session ID. Use this value when sending subsequent questions, querying history, and deleting the session.</p>
         * 
         * <strong>example:</strong>
         * <p>s001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>The source from which the session was created. Valid values:</p>
         * <ul>
         * <li>openapi: Active call.</li>
         * <li>cron: Scheduled task.</li>
         * <li>im_dingtalk: DingTalk.</li>
         * <li>im_feishu: Lark.</li>
         * <li>alert: Alert.
         * This value is determined by the server and remains unchanged for subsequent follow-up questions.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>openapi</p>
         */
        @NameInMap("sessionType")
        public String sessionType;

        /**
         * <p>The time when the session was last updated, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:02:00+08:00</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The ID of the user to whom the session belongs. This value is determined by the server based on the calling identity and is not used as a parameter for the client to specify the identity.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("userId")
        public String userId;

        public static ListCopilotSessionMessagesResponseBodyDataSession build(java.util.Map<String, ?> map) throws Exception {
            ListCopilotSessionMessagesResponseBodyDataSession self = new ListCopilotSessionMessagesResponseBodyDataSession();
            return TeaModel.build(map, self);
        }

        public ListCopilotSessionMessagesResponseBodyDataSession setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public ListCopilotSessionMessagesResponseBodyDataSession setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListCopilotSessionMessagesResponseBodyDataSession setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListCopilotSessionMessagesResponseBodyDataSession setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListCopilotSessionMessagesResponseBodyDataSession setScheduledTask(ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask scheduledTask) {
            this.scheduledTask = scheduledTask;
            return this;
        }
        public ListCopilotSessionMessagesResponseBodyDataSessionScheduledTask getScheduledTask() {
            return this.scheduledTask;
        }

        public ListCopilotSessionMessagesResponseBodyDataSession setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public ListCopilotSessionMessagesResponseBodyDataSession setSessionType(String sessionType) {
            this.sessionType = sessionType;
            return this;
        }
        public String getSessionType() {
            return this.sessionType;
        }

        public ListCopilotSessionMessagesResponseBodyDataSession setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public ListCopilotSessionMessagesResponseBodyDataSession setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class ListCopilotSessionMessagesResponseBodyData extends TeaModel {
        /**
         * <p>The cursor of the last event on the current page, returned as a decimal string. The value is 0 for an empty page. This is not the pagination nextToken and does not indicate that a turn of execution has finished.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("cursor")
        public String cursor;

        /**
         * <p>Indicates whether there are more historical events. Valid values:</p>
         * <ul>
         * <li>true: Yes.</li>
         * <li>false: No.</li>
         * </ul>
         */
        @NameInMap("hasMore")
        public Boolean hasMore;

        /**
         * <p>The page size used for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("maxResults")
        public Long maxResults;

        /**
         * <p>The historical event records on the current page, sorted in ascending order by eventId. A record does not necessarily represent a complete chat message and may be a text chunk or a fragment used to invoke a tool.</p>
         */
        @NameInMap("messages")
        public java.util.List<ListCopilotSessionMessagesResponseBodyDataMessages> messages;

        /**
         * <p>The token for the next page. Pass this value back as-is in the next request. An empty value indicates that there are no more pages.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("nextToken")
        public String nextToken;

        /**
         * <p>The session summary of the current user. This object does not contain the active turn summary. To query the execution status, call GetCopilotSession.</p>
         */
        @NameInMap("session")
        public ListCopilotSessionMessagesResponseBodyDataSession session;

        public static ListCopilotSessionMessagesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListCopilotSessionMessagesResponseBodyData self = new ListCopilotSessionMessagesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListCopilotSessionMessagesResponseBodyData setCursor(String cursor) {
            this.cursor = cursor;
            return this;
        }
        public String getCursor() {
            return this.cursor;
        }

        public ListCopilotSessionMessagesResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListCopilotSessionMessagesResponseBodyData setMaxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Long getMaxResults() {
            return this.maxResults;
        }

        public ListCopilotSessionMessagesResponseBodyData setMessages(java.util.List<ListCopilotSessionMessagesResponseBodyDataMessages> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<ListCopilotSessionMessagesResponseBodyDataMessages> getMessages() {
            return this.messages;
        }

        public ListCopilotSessionMessagesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListCopilotSessionMessagesResponseBodyData setSession(ListCopilotSessionMessagesResponseBodyDataSession session) {
            this.session = session;
            return this;
        }
        public ListCopilotSessionMessagesResponseBodyDataSession getSession() {
            return this.session;
        }

    }

}
