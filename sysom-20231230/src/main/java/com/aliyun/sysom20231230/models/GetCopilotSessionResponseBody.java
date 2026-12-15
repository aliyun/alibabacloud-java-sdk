// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class GetCopilotSessionResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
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
    public GetCopilotSessionResponseBodyData data;

    /**
     * <p>The error message.</p>
     * <ul>
     * <li>If code is Success, this field is empty.</li>
     * <li>Otherwise, this field contains the request error message.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID. It can be used for end-to-end diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>5BC79EF5-798B-5499-9683-4E14EBBBF712</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetCopilotSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCopilotSessionResponseBody self = new GetCopilotSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCopilotSessionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetCopilotSessionResponseBody setData(GetCopilotSessionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetCopilotSessionResponseBodyData getData() {
        return this.data;
    }

    public GetCopilotSessionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetCopilotSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetCopilotSessionResponseBodyDataActiveTurn extends TeaModel {
        /**
         * <p>The creation time of the current execution turn, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:01:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The end time of the current execution turn, in ISO 8601 format. This field is empty if the turn has not finished.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:03:00Z</p>
         */
        @NameInMap("finishedAt")
        public String finishedAt;

        /**
         * <p>The cumulative number of input tokens for the current turn.</p>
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
         * <p>The ID of the form that is currently waiting for user input. It is used when submitting user input. This field is empty if there is no form to be filled.</p>
         * 
         * <strong>example:</strong>
         * <p>iso-boot-validation</p>
         */
        @NameInMap("pendingInputId")
        public String pendingInputId;

        /**
         * <p>The execution status.</p>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the current execution turn. It is used when submitting user input, reconnecting, or stopping execution.</p>
         * 
         * <strong>example:</strong>
         * <p>e499819f351242dba59ab8af31bc8b0f</p>
         */
        @NameInMap("turnId")
        public String turnId;

        /**
         * <p>The last update time of the current execution turn, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:02:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static GetCopilotSessionResponseBodyDataActiveTurn build(java.util.Map<String, ?> map) throws Exception {
            GetCopilotSessionResponseBodyDataActiveTurn self = new GetCopilotSessionResponseBodyDataActiveTurn();
            return TeaModel.build(map, self);
        }

        public GetCopilotSessionResponseBodyDataActiveTurn setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetCopilotSessionResponseBodyDataActiveTurn setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public GetCopilotSessionResponseBodyDataActiveTurn setInputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }
        public Long getInputTokens() {
            return this.inputTokens;
        }

        public GetCopilotSessionResponseBodyDataActiveTurn setOutputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }
        public Long getOutputTokens() {
            return this.outputTokens;
        }

        public GetCopilotSessionResponseBodyDataActiveTurn setPendingInputId(String pendingInputId) {
            this.pendingInputId = pendingInputId;
            return this;
        }
        public String getPendingInputId() {
            return this.pendingInputId;
        }

        public GetCopilotSessionResponseBodyDataActiveTurn setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetCopilotSessionResponseBodyDataActiveTurn setTurnId(String turnId) {
            this.turnId = turnId;
            return this;
        }
        public String getTurnId() {
            return this.turnId;
        }

        public GetCopilotSessionResponseBodyDataActiveTurn setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class GetCopilotSessionResponseBodyDataLastTurn extends TeaModel {
        /**
         * <p>The creation time of the current execution turn, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:01:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The end time of the current execution turn, in ISO 8601 format. This field is empty if the turn has not finished.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:03:00Z</p>
         */
        @NameInMap("finishedAt")
        public String finishedAt;

        /**
         * <p>The cumulative number of input tokens for the current turn.</p>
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
         * <p>The ID of the form that is currently waiting for user input. It is used when submitting user input. This field is empty if there is no form to be filled.</p>
         * 
         * <strong>example:</strong>
         * <p>iso-boot-validation</p>
         */
        @NameInMap("pendingInputId")
        public String pendingInputId;

        /**
         * <p>The execution status.</p>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the current execution turn. It is used when submitting user input, reconnecting, or stopping execution.</p>
         * 
         * <strong>example:</strong>
         * <p>e499819f351242dba59ab8af31bc8b0f</p>
         */
        @NameInMap("turnId")
        public String turnId;

        /**
         * <p>The last update time of the current execution turn, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:02:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static GetCopilotSessionResponseBodyDataLastTurn build(java.util.Map<String, ?> map) throws Exception {
            GetCopilotSessionResponseBodyDataLastTurn self = new GetCopilotSessionResponseBodyDataLastTurn();
            return TeaModel.build(map, self);
        }

        public GetCopilotSessionResponseBodyDataLastTurn setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetCopilotSessionResponseBodyDataLastTurn setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public GetCopilotSessionResponseBodyDataLastTurn setInputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }
        public Long getInputTokens() {
            return this.inputTokens;
        }

        public GetCopilotSessionResponseBodyDataLastTurn setOutputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }
        public Long getOutputTokens() {
            return this.outputTokens;
        }

        public GetCopilotSessionResponseBodyDataLastTurn setPendingInputId(String pendingInputId) {
            this.pendingInputId = pendingInputId;
            return this;
        }
        public String getPendingInputId() {
            return this.pendingInputId;
        }

        public GetCopilotSessionResponseBodyDataLastTurn setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetCopilotSessionResponseBodyDataLastTurn setTurnId(String turnId) {
            this.turnId = turnId;
            return this;
        }
        public String getTurnId() {
            return this.turnId;
        }

        public GetCopilotSessionResponseBodyDataLastTurn setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class GetCopilotSessionResponseBodyDataScheduledTask extends TeaModel {
        /**
         * <p>The ID of this scheduled execution, which is used to associate the scheduled execution record. Multiple triggers of the same scheduled task use different runIds.</p>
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
         * <p>The time when the processing of this schedule starts, in ISO 8601 format with a time zone.</p>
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
         * <p>The name of the scheduled task at the time of this trigger. Subsequent changes to the task name do not affect this snapshot.</p>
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

        public static GetCopilotSessionResponseBodyDataScheduledTask build(java.util.Map<String, ?> map) throws Exception {
            GetCopilotSessionResponseBodyDataScheduledTask self = new GetCopilotSessionResponseBodyDataScheduledTask();
            return TeaModel.build(map, self);
        }

        public GetCopilotSessionResponseBodyDataScheduledTask setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public GetCopilotSessionResponseBodyDataScheduledTask setScheduledAt(String scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }
        public String getScheduledAt() {
            return this.scheduledAt;
        }

        public GetCopilotSessionResponseBodyDataScheduledTask setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public GetCopilotSessionResponseBodyDataScheduledTask setTaskId(Long taskId) {
            this.taskId = taskId;
            return this;
        }
        public Long getTaskId() {
            return this.taskId;
        }

        public GetCopilotSessionResponseBodyDataScheduledTask setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

        public GetCopilotSessionResponseBodyDataScheduledTask setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

    }

    public static class GetCopilotSessionResponseBodyData extends TeaModel {
        /**
         * <p>The execution information of the turn that currently occupies the session.</p>
         */
        @NameInMap("activeTurn")
        public GetCopilotSessionResponseBodyDataActiveTurn activeTurn;

        /**
         * <p>The creation time of the session, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The cursor of the latest persisted event in the current session.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("cursor")
        public String cursor;

        /**
         * <p>The information of the most recent execution.</p>
         */
        @NameInMap("lastTurn")
        public GetCopilotSessionResponseBodyDataLastTurn lastTurn;

        /**
         * <p>The session title.</p>
         * 
         * <strong>example:</strong>
         * <p>Troubleshoot CPU load</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The snapshot information when the scheduled task is triggered.</p>
         */
        @NameInMap("scheduledTask")
        public GetCopilotSessionResponseBodyDataScheduledTask scheduledTask;

        /**
         * <p>The session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c356bc310e4345c3a602a2912322ad21</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>The session source. Valid values:</p>
         * <ul>
         * <li>openapi: proactive call</li>
         * <li>cron: scheduled task</li>
         * <li>im_dingtalk: DingTalk</li>
         * <li>im_feishu: Lark</li>
         * <li>alert: alert</li>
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
         * <li>archived: Archived.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The last update time of the session, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:02:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static GetCopilotSessionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetCopilotSessionResponseBodyData self = new GetCopilotSessionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetCopilotSessionResponseBodyData setActiveTurn(GetCopilotSessionResponseBodyDataActiveTurn activeTurn) {
            this.activeTurn = activeTurn;
            return this;
        }
        public GetCopilotSessionResponseBodyDataActiveTurn getActiveTurn() {
            return this.activeTurn;
        }

        public GetCopilotSessionResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetCopilotSessionResponseBodyData setCursor(String cursor) {
            this.cursor = cursor;
            return this;
        }
        public String getCursor() {
            return this.cursor;
        }

        public GetCopilotSessionResponseBodyData setLastTurn(GetCopilotSessionResponseBodyDataLastTurn lastTurn) {
            this.lastTurn = lastTurn;
            return this;
        }
        public GetCopilotSessionResponseBodyDataLastTurn getLastTurn() {
            return this.lastTurn;
        }

        public GetCopilotSessionResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetCopilotSessionResponseBodyData setScheduledTask(GetCopilotSessionResponseBodyDataScheduledTask scheduledTask) {
            this.scheduledTask = scheduledTask;
            return this;
        }
        public GetCopilotSessionResponseBodyDataScheduledTask getScheduledTask() {
            return this.scheduledTask;
        }

        public GetCopilotSessionResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public GetCopilotSessionResponseBodyData setSessionType(String sessionType) {
            this.sessionType = sessionType;
            return this;
        }
        public String getSessionType() {
            return this.sessionType;
        }

        public GetCopilotSessionResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetCopilotSessionResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
