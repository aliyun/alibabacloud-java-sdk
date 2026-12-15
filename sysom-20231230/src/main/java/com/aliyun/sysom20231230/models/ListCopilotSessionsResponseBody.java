// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class ListCopilotSessionsResponseBody extends TeaModel {
    /**
     * <p>The returned status code. A value of Success indicates that the request is successful. Other values indicate that the request failed.</p>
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
    public ListCopilotSessionsResponseBodyData data;

    /**
     * <p>The number of entries returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The error message. If code is Success, this field is empty. Otherwise, this field contains the request error message.</p>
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

    public static ListCopilotSessionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCopilotSessionsResponseBody self = new ListCopilotSessionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCopilotSessionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListCopilotSessionsResponseBody setData(ListCopilotSessionsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListCopilotSessionsResponseBodyData getData() {
        return this.data;
    }

    public ListCopilotSessionsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListCopilotSessionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListCopilotSessionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListCopilotSessionsResponseBodyDataSessionsActiveTurn extends TeaModel {
        /**
         * <p>The agent ID bound to the current execution turn.</p>
         * 
         * <strong>example:</strong>
         * <p>sysagent</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The time when the current execution turn was created, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:00:00+08:00</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The time when the execution ended, in ISO 8601 format. This field is empty if the execution has not ended.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:03:00+08:00</p>
         */
        @NameInMap("finishedAt")
        public String finishedAt;

        /**
         * <p>The cumulative number of input tokens for the current turn. This is not the incremental usage of the current event.</p>
         * 
         * <strong>example:</strong>
         * <p>1200</p>
         */
        @NameInMap("inputTokens")
        public Long inputTokens;

        /**
         * <p>The cumulative number of output tokens for the current turn.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("outputTokens")
        public Long outputTokens;

        /**
         * <p>The ID of the form that is waiting for user input. Use this ID when submitting user input. This field is empty if no form is pending.</p>
         * 
         * <strong>example:</strong>
         * <p>iso-boot-validation</p>
         */
        @NameInMap("pendingInputId")
        public String pendingInputId;

        /**
         * <p>The execution status. Valid values:</p>
         * <ul>
         * <li>running: The execution is in progress.</li>
         * <li>waiting_input: Waiting for user input.</li>
         * <li>cancelling: The execution is being canceled.</li>
         * <li>completed: The execution is completed.</li>
         * <li>failed: The execution failed.</li>
         * <li>cancelled: The execution is canceled.</li>
         * <li>outcome_unknown: The outcome is unknown. The execution may still occupy the session and should not be automatically rerun.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the current execution turn. Use this ID to submit user input, reconnect, or stop the execution.</p>
         * 
         * <strong>example:</strong>
         * <p>t001</p>
         */
        @NameInMap("turnId")
        public String turnId;

        /**
         * <p>The time when the current execution turn was last updated, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:02:00+08:00</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static ListCopilotSessionsResponseBodyDataSessionsActiveTurn build(java.util.Map<String, ?> map) throws Exception {
            ListCopilotSessionsResponseBodyDataSessionsActiveTurn self = new ListCopilotSessionsResponseBodyDataSessionsActiveTurn();
            return TeaModel.build(map, self);
        }

        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn setInputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }
        public Long getInputTokens() {
            return this.inputTokens;
        }

        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn setOutputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }
        public Long getOutputTokens() {
            return this.outputTokens;
        }

        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn setPendingInputId(String pendingInputId) {
            this.pendingInputId = pendingInputId;
            return this;
        }
        public String getPendingInputId() {
            return this.pendingInputId;
        }

        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn setTurnId(String turnId) {
            this.turnId = turnId;
            return this;
        }
        public String getTurnId() {
            return this.turnId;
        }

        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class ListCopilotSessionsResponseBodyDataSessionsScheduledTask extends TeaModel {
        /**
         * <p>The ID of this scheduled execution. Different triggers of the same scheduled task use different runIds.</p>
         * 
         * <strong>example:</strong>
         * <p>run-example-001</p>
         */
        @NameInMap("runId")
        public String runId;

        /**
         * <p>The scheduled trigger time, in ISO 8601 format with a time zone. This field is empty if no record exists.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:00:00+00:00</p>
         */
        @NameInMap("scheduledAt")
        public String scheduledAt;

        /**
         * <p>The time when Copilot started processing this scheduled execution, in ISO 8601 format with a time zone. This is not the time when the model generates the first token.</p>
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
         * <p>The name of the scheduled task when this trigger occurred.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily inspection</p>
         */
        @NameInMap("taskName")
        public String taskName;

        /**
         * <p>The scheduling time zone of the scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timezone")
        public String timezone;

        public static ListCopilotSessionsResponseBodyDataSessionsScheduledTask build(java.util.Map<String, ?> map) throws Exception {
            ListCopilotSessionsResponseBodyDataSessionsScheduledTask self = new ListCopilotSessionsResponseBodyDataSessionsScheduledTask();
            return TeaModel.build(map, self);
        }

        public ListCopilotSessionsResponseBodyDataSessionsScheduledTask setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public ListCopilotSessionsResponseBodyDataSessionsScheduledTask setScheduledAt(String scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }
        public String getScheduledAt() {
            return this.scheduledAt;
        }

        public ListCopilotSessionsResponseBodyDataSessionsScheduledTask setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public ListCopilotSessionsResponseBodyDataSessionsScheduledTask setTaskId(Long taskId) {
            this.taskId = taskId;
            return this;
        }
        public Long getTaskId() {
            return this.taskId;
        }

        public ListCopilotSessionsResponseBodyDataSessionsScheduledTask setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

        public ListCopilotSessionsResponseBodyDataSessionsScheduledTask setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

    }

    public static class ListCopilotSessionsResponseBodyDataSessions extends TeaModel {
        /**
         * <p>The information about the execution that currently occupies the session.</p>
         */
        @NameInMap("activeTurn")
        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn activeTurn;

        /**
         * <p>The ID of the execution that currently occupies the session. This field is empty if no active execution exists.</p>
         * 
         * <strong>example:</strong>
         * <p>t001</p>
         */
        @NameInMap("activeTurnId")
        public String activeTurnId;

        /**
         * <p>The agent ID of the session. For the current executor, refer to activeTurn.agentId.</p>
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
         * <p>The session ID.</p>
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
         * <p>The snapshot information when the scheduled task is triggered. This field is returned only for sessions created by scheduled tasks and is empty for sessions from other sources.</p>
         */
        @NameInMap("scheduledTask")
        public ListCopilotSessionsResponseBodyDataSessionsScheduledTask scheduledTask;

        /**
         * <p>The session ID. Use this value to send questions, query history, and delete the session in subsequent operations.</p>
         * 
         * <strong>example:</strong>
         * <p>s001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>The source of the session. Valid values:</p>
         * <ul>
         * <li>openapi: API call.</li>
         * <li>cron: Scheduled task.</li>
         * <li>im_dingtalk: DingTalk.</li>
         * <li>im_feishu: Lark.</li>
         * <li>alert: Alert.
         * The server determines this value, and subsequent follow-up questions do not change the source.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>openapi</p>
         */
        @NameInMap("sessionType")
        public String sessionType;

        /**
         * <p>The session status. Valid values:</p>
         * <ul>
         * <li>active: Not archived.</li>
         * <li>archived: Archived.
         * This field does not indicate whether the execution has ended.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The time when the session was last updated, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:02:00+08:00</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The ID of the user who owns the session. The server determines this value based on the caller identity. Do not use this parameter to specify the identity on the client side.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("userId")
        public String userId;

        public static ListCopilotSessionsResponseBodyDataSessions build(java.util.Map<String, ?> map) throws Exception {
            ListCopilotSessionsResponseBodyDataSessions self = new ListCopilotSessionsResponseBodyDataSessions();
            return TeaModel.build(map, self);
        }

        public ListCopilotSessionsResponseBodyDataSessions setActiveTurn(ListCopilotSessionsResponseBodyDataSessionsActiveTurn activeTurn) {
            this.activeTurn = activeTurn;
            return this;
        }
        public ListCopilotSessionsResponseBodyDataSessionsActiveTurn getActiveTurn() {
            return this.activeTurn;
        }

        public ListCopilotSessionsResponseBodyDataSessions setActiveTurnId(String activeTurnId) {
            this.activeTurnId = activeTurnId;
            return this;
        }
        public String getActiveTurnId() {
            return this.activeTurnId;
        }

        public ListCopilotSessionsResponseBodyDataSessions setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public ListCopilotSessionsResponseBodyDataSessions setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListCopilotSessionsResponseBodyDataSessions setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListCopilotSessionsResponseBodyDataSessions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListCopilotSessionsResponseBodyDataSessions setScheduledTask(ListCopilotSessionsResponseBodyDataSessionsScheduledTask scheduledTask) {
            this.scheduledTask = scheduledTask;
            return this;
        }
        public ListCopilotSessionsResponseBodyDataSessionsScheduledTask getScheduledTask() {
            return this.scheduledTask;
        }

        public ListCopilotSessionsResponseBodyDataSessions setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public ListCopilotSessionsResponseBodyDataSessions setSessionType(String sessionType) {
            this.sessionType = sessionType;
            return this;
        }
        public String getSessionType() {
            return this.sessionType;
        }

        public ListCopilotSessionsResponseBodyDataSessions setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListCopilotSessionsResponseBodyDataSessions setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public ListCopilotSessionsResponseBodyDataSessions setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class ListCopilotSessionsResponseBodyData extends TeaModel {
        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("maxResults")
        public Long maxResults;

        /**
         * <p>The pagination token for the next page. Pass this token as is in the next request. If this field is empty, no more pages exist.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("nextToken")
        public String nextToken;

        /**
         * <p>The sessions.</p>
         */
        @NameInMap("sessions")
        public java.util.List<ListCopilotSessionsResponseBodyDataSessions> sessions;

        public static ListCopilotSessionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListCopilotSessionsResponseBodyData self = new ListCopilotSessionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListCopilotSessionsResponseBodyData setMaxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Long getMaxResults() {
            return this.maxResults;
        }

        public ListCopilotSessionsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListCopilotSessionsResponseBodyData setSessions(java.util.List<ListCopilotSessionsResponseBodyDataSessions> sessions) {
            this.sessions = sessions;
            return this;
        }
        public java.util.List<ListCopilotSessionsResponseBodyDataSessions> getSessions() {
            return this.sessions;
        }

    }

}
