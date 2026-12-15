// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class UpdateCopilotSessionResponseBody extends TeaModel {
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
    public UpdateCopilotSessionResponseBodyData data;

    /**
     * <p>The error message. If the code is Success, this field is empty. Otherwise, this field contains the error message of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>Service temporarily unavailable</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID. You can use this ID for end-to-end diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>5BC79EF5-798B-5499-9683-4E14EBBBF712</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateCopilotSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateCopilotSessionResponseBody self = new UpdateCopilotSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateCopilotSessionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateCopilotSessionResponseBody setData(UpdateCopilotSessionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateCopilotSessionResponseBodyData getData() {
        return this.data;
    }

    public UpdateCopilotSessionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateCopilotSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdateCopilotSessionResponseBodyDataActiveTurn extends TeaModel {
        /**
         * <p>The time when the current execution turn was created. The time is in the ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:00:00+08:00</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The time when the execution ended. The time is in the ISO 8601 format. This field is empty if the execution has not ended.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:03:00+08:00</p>
         */
        @NameInMap("finishedAt")
        public String finishedAt;

        /**
         * <p>The cumulative number of input tokens for the current turn. This is not the incremental usage for the current event.</p>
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
         * <p>The ID of the form that is currently waiting for user input. This ID is used when submitting user input. This field is empty when no form is pending.</p>
         * 
         * <strong>example:</strong>
         * <p>iso-boot-validation</p>
         */
        @NameInMap("pendingInputId")
        public String pendingInputId;

        /**
         * <p>The execution status. Valid values: running: The execution is in progress; waiting_input: waiting for user input; cancelling: The execution is being canceled; completed: The execution is completed; failed: The execution failed; cancelled: The execution is canceled; outcome_unknown: The outcome is unknown, and the execution may still occupy the session and should not be automatically rerun.</p>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the current execution turn. You can use this ID to submit user input, reconnect, or stop the execution.</p>
         * 
         * <strong>example:</strong>
         * <p>t001</p>
         */
        @NameInMap("turnId")
        public String turnId;

        /**
         * <p>The time when the current execution turn was last updated. The time is in the ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:02:00+08:00</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static UpdateCopilotSessionResponseBodyDataActiveTurn build(java.util.Map<String, ?> map) throws Exception {
            UpdateCopilotSessionResponseBodyDataActiveTurn self = new UpdateCopilotSessionResponseBodyDataActiveTurn();
            return TeaModel.build(map, self);
        }

        public UpdateCopilotSessionResponseBodyDataActiveTurn setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public UpdateCopilotSessionResponseBodyDataActiveTurn setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public UpdateCopilotSessionResponseBodyDataActiveTurn setInputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }
        public Long getInputTokens() {
            return this.inputTokens;
        }

        public UpdateCopilotSessionResponseBodyDataActiveTurn setOutputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }
        public Long getOutputTokens() {
            return this.outputTokens;
        }

        public UpdateCopilotSessionResponseBodyDataActiveTurn setPendingInputId(String pendingInputId) {
            this.pendingInputId = pendingInputId;
            return this;
        }
        public String getPendingInputId() {
            return this.pendingInputId;
        }

        public UpdateCopilotSessionResponseBodyDataActiveTurn setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateCopilotSessionResponseBodyDataActiveTurn setTurnId(String turnId) {
            this.turnId = turnId;
            return this;
        }
        public String getTurnId() {
            return this.turnId;
        }

        public UpdateCopilotSessionResponseBodyDataActiveTurn setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class UpdateCopilotSessionResponseBodyDataLastTurn extends TeaModel {
        /**
         * <p>The time when the current execution turn was created. The time is in the ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:00:00+08:00</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The time when the execution ended. The time is in the ISO 8601 format. This field is empty if the execution has not ended.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:03:00+08:00</p>
         */
        @NameInMap("finishedAt")
        public String finishedAt;

        /**
         * <p>The cumulative number of input tokens for the current turn. This is not the incremental usage for the current event.</p>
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
         * <p>The ID of the form that is currently waiting for user input. This ID is used when submitting user input. This field is empty when no form is pending.</p>
         * 
         * <strong>example:</strong>
         * <p>iso-boot-validation</p>
         */
        @NameInMap("pendingInputId")
        public String pendingInputId;

        /**
         * <p>The execution status. Valid values: running: The execution is in progress; waiting_input: waiting for user input; cancelling: The execution is being canceled; completed: The execution is completed; failed: The execution failed; cancelled: The execution is canceled; outcome_unknown: The outcome is unknown, and the execution may still occupy the session and should not be automatically rerun.</p>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the current execution turn. You can use this ID to submit user input, reconnect, or stop the execution.</p>
         * 
         * <strong>example:</strong>
         * <p>t001</p>
         */
        @NameInMap("turnId")
        public String turnId;

        /**
         * <p>The time when the current execution turn was last updated. The time is in the ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:02:00+08:00</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static UpdateCopilotSessionResponseBodyDataLastTurn build(java.util.Map<String, ?> map) throws Exception {
            UpdateCopilotSessionResponseBodyDataLastTurn self = new UpdateCopilotSessionResponseBodyDataLastTurn();
            return TeaModel.build(map, self);
        }

        public UpdateCopilotSessionResponseBodyDataLastTurn setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public UpdateCopilotSessionResponseBodyDataLastTurn setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public UpdateCopilotSessionResponseBodyDataLastTurn setInputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }
        public Long getInputTokens() {
            return this.inputTokens;
        }

        public UpdateCopilotSessionResponseBodyDataLastTurn setOutputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }
        public Long getOutputTokens() {
            return this.outputTokens;
        }

        public UpdateCopilotSessionResponseBodyDataLastTurn setPendingInputId(String pendingInputId) {
            this.pendingInputId = pendingInputId;
            return this;
        }
        public String getPendingInputId() {
            return this.pendingInputId;
        }

        public UpdateCopilotSessionResponseBodyDataLastTurn setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateCopilotSessionResponseBodyDataLastTurn setTurnId(String turnId) {
            this.turnId = turnId;
            return this;
        }
        public String getTurnId() {
            return this.turnId;
        }

        public UpdateCopilotSessionResponseBodyDataLastTurn setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class UpdateCopilotSessionResponseBodyDataScheduledTask extends TeaModel {
        /**
         * <p>The ID of this scheduled execution. Multiple triggers of the same scheduled task use different runIds.</p>
         * 
         * <strong>example:</strong>
         * <p>run-example-001</p>
         */
        @NameInMap("runId")
        public String runId;

        /**
         * <p>The scheduled trigger time. The time is in the ISO 8601 format with a time zone. This field is empty when no record exists.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T01:00:00+00:00</p>
         */
        @NameInMap("scheduledAt")
        public String scheduledAt;

        /**
         * <p>The time when Copilot started processing this schedule. The time is in the ISO 8601 format with a time zone. This is not the time when the model outputs the first token.</p>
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

        public static UpdateCopilotSessionResponseBodyDataScheduledTask build(java.util.Map<String, ?> map) throws Exception {
            UpdateCopilotSessionResponseBodyDataScheduledTask self = new UpdateCopilotSessionResponseBodyDataScheduledTask();
            return TeaModel.build(map, self);
        }

        public UpdateCopilotSessionResponseBodyDataScheduledTask setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public UpdateCopilotSessionResponseBodyDataScheduledTask setScheduledAt(String scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }
        public String getScheduledAt() {
            return this.scheduledAt;
        }

        public UpdateCopilotSessionResponseBodyDataScheduledTask setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public UpdateCopilotSessionResponseBodyDataScheduledTask setTaskId(Long taskId) {
            this.taskId = taskId;
            return this;
        }
        public Long getTaskId() {
            return this.taskId;
        }

        public UpdateCopilotSessionResponseBodyDataScheduledTask setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

        public UpdateCopilotSessionResponseBodyDataScheduledTask setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

    }

    public static class UpdateCopilotSessionResponseBodyData extends TeaModel {
        /**
         * <p>The summary of the execution that currently occupies the session. This field is empty when no active execution is in progress. An execution with an unknown outcome may still occupy the session.</p>
         */
        @NameInMap("activeTurn")
        public UpdateCopilotSessionResponseBodyDataActiveTurn activeTurn;

        /**
         * <p>The time when the session was created. The time is in the ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:00:00+08:00</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The latest persisted event cursor for the current session, returned as a decimal string. The value is 0 when no events exist. This value does not represent the position consumed by the client.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("cursor")
        public String cursor;

        /**
         * <p>The summary of the most recent execution. This field is empty if no execution has ever occurred. If the most recent execution has not ended, this field may point to the same execution as activeTurn.</p>
         */
        @NameInMap("lastTurn")
        public UpdateCopilotSessionResponseBodyDataLastTurn lastTurn;

        /**
         * <p>The session title.</p>
         * 
         * <strong>example:</strong>
         * <p>CPU load troubleshooting</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The snapshot information when the scheduled task is triggered. This field is returned only for scheduled task sessions and is empty for sessions from other sources. Subsequent renaming or deletion of the task does not change the historical snapshot.</p>
         */
        @NameInMap("scheduledTask")
        public UpdateCopilotSessionResponseBodyDataScheduledTask scheduledTask;

        /**
         * <p>The session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>s001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>The source from which the session was created. Valid values: openapi: active call; cron: scheduled task; im_dingtalk: DingTalk; im_feishu: Lark; alert: alert. This value is determined by the server and is not changed by subsequent follow-up questions.</p>
         * 
         * <strong>example:</strong>
         * <p>openapi</p>
         */
        @NameInMap("sessionType")
        public String sessionType;

        /**
         * <p>The session status. Valid values: active: not archived; archived: archived. This field does not indicate whether the execution has ended.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The time when the session was last updated. The time is in the ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T09:02:00+08:00</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static UpdateCopilotSessionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateCopilotSessionResponseBodyData self = new UpdateCopilotSessionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateCopilotSessionResponseBodyData setActiveTurn(UpdateCopilotSessionResponseBodyDataActiveTurn activeTurn) {
            this.activeTurn = activeTurn;
            return this;
        }
        public UpdateCopilotSessionResponseBodyDataActiveTurn getActiveTurn() {
            return this.activeTurn;
        }

        public UpdateCopilotSessionResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public UpdateCopilotSessionResponseBodyData setCursor(String cursor) {
            this.cursor = cursor;
            return this;
        }
        public String getCursor() {
            return this.cursor;
        }

        public UpdateCopilotSessionResponseBodyData setLastTurn(UpdateCopilotSessionResponseBodyDataLastTurn lastTurn) {
            this.lastTurn = lastTurn;
            return this;
        }
        public UpdateCopilotSessionResponseBodyDataLastTurn getLastTurn() {
            return this.lastTurn;
        }

        public UpdateCopilotSessionResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateCopilotSessionResponseBodyData setScheduledTask(UpdateCopilotSessionResponseBodyDataScheduledTask scheduledTask) {
            this.scheduledTask = scheduledTask;
            return this;
        }
        public UpdateCopilotSessionResponseBodyDataScheduledTask getScheduledTask() {
            return this.scheduledTask;
        }

        public UpdateCopilotSessionResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public UpdateCopilotSessionResponseBodyData setSessionType(String sessionType) {
            this.sessionType = sessionType;
            return this;
        }
        public String getSessionType() {
            return this.sessionType;
        }

        public UpdateCopilotSessionResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateCopilotSessionResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
