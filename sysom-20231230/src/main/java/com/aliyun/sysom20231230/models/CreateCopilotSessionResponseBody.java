// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class CreateCopilotSessionResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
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
    public CreateCopilotSessionResponseBodyData data;

    /**
     * <p>The error message.</p>
     * <ul>
     * <li>If <code>code == Success</code>, this field is empty.</li>
     * <li>Otherwise, this field contains the request error message.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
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

    public static CreateCopilotSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateCopilotSessionResponseBody self = new CreateCopilotSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateCopilotSessionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateCopilotSessionResponseBody setData(CreateCopilotSessionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateCopilotSessionResponseBodyData getData() {
        return this.data;
    }

    public CreateCopilotSessionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateCopilotSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateCopilotSessionResponseBodyDataActiveTurn extends TeaModel {
        /**
         * <p>The time when the execution was created. The time is in ISO 8601 format and includes the time zone offset.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T10:01:00+08:00</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The time when the execution finished. The time is in ISO 8601 format and includes the time zone offset. If the execution has not finished, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T10:02:00+08:00</p>
         */
        @NameInMap("finishedAt")
        public String finishedAt;

        /**
         * <p>The cumulative number of input tokens consumed during this execution.</p>
         * 
         * <strong>example:</strong>
         * <p>1200</p>
         */
        @NameInMap("inputTokens")
        public Long inputTokens;

        /**
         * <p>The cumulative number of output tokens generated during this execution.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("outputTokens")
        public Long outputTokens;

        /**
         * <p>The ID of the form that is waiting for user input. Use this value when submitting user input. If no form is pending submission, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>form-001</p>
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
         * <p>The execution ID. Use this value to submit user input, reconnect to the event stream, or stop the execution.</p>
         * 
         * <strong>example:</strong>
         * <p>d71fc5ceac2949f39a264c8a585f3148</p>
         */
        @NameInMap("turnId")
        public String turnId;

        /**
         * <p>The time when the execution was updated. The time is in ISO 8601 format and includes the time zone offset.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T10:01:30+08:00</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static CreateCopilotSessionResponseBodyDataActiveTurn build(java.util.Map<String, ?> map) throws Exception {
            CreateCopilotSessionResponseBodyDataActiveTurn self = new CreateCopilotSessionResponseBodyDataActiveTurn();
            return TeaModel.build(map, self);
        }

        public CreateCopilotSessionResponseBodyDataActiveTurn setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public CreateCopilotSessionResponseBodyDataActiveTurn setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public CreateCopilotSessionResponseBodyDataActiveTurn setInputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }
        public Long getInputTokens() {
            return this.inputTokens;
        }

        public CreateCopilotSessionResponseBodyDataActiveTurn setOutputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }
        public Long getOutputTokens() {
            return this.outputTokens;
        }

        public CreateCopilotSessionResponseBodyDataActiveTurn setPendingInputId(String pendingInputId) {
            this.pendingInputId = pendingInputId;
            return this;
        }
        public String getPendingInputId() {
            return this.pendingInputId;
        }

        public CreateCopilotSessionResponseBodyDataActiveTurn setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateCopilotSessionResponseBodyDataActiveTurn setTurnId(String turnId) {
            this.turnId = turnId;
            return this;
        }
        public String getTurnId() {
            return this.turnId;
        }

        public CreateCopilotSessionResponseBodyDataActiveTurn setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class CreateCopilotSessionResponseBodyDataLastTurn extends TeaModel {
        /**
         * <p>The time when the execution was created. The time is in ISO 8601 format and includes the time zone offset.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T10:01:00+08:00</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The time when the execution finished. The time is in ISO 8601 format and includes the time zone offset. If the execution has not finished, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T10:01:00+08:00</p>
         */
        @NameInMap("finishedAt")
        public String finishedAt;

        /**
         * <p>The cumulative number of input tokens consumed during this execution.</p>
         * 
         * <strong>example:</strong>
         * <p>1200</p>
         */
        @NameInMap("inputTokens")
        public Long inputTokens;

        /**
         * <p>The cumulative number of output tokens generated during this execution.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("outputTokens")
        public Long outputTokens;

        /**
         * <p>The ID of the form that is waiting for user input.</p>
         * 
         * <strong>example:</strong>
         * <p>form-001</p>
         */
        @NameInMap("pendingInputId")
        public String pendingInputId;

        /**
         * <p>The execution status.</p>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The execution ID.</p>
         * 
         * <strong>example:</strong>
         * <p>d71fc5ceac2949f39a264c8a585f3148</p>
         */
        @NameInMap("turnId")
        public String turnId;

        /**
         * <p>The time when the execution was updated. The time is in ISO 8601 format and includes the time zone offset.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T10:01:00+08:00</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static CreateCopilotSessionResponseBodyDataLastTurn build(java.util.Map<String, ?> map) throws Exception {
            CreateCopilotSessionResponseBodyDataLastTurn self = new CreateCopilotSessionResponseBodyDataLastTurn();
            return TeaModel.build(map, self);
        }

        public CreateCopilotSessionResponseBodyDataLastTurn setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public CreateCopilotSessionResponseBodyDataLastTurn setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public CreateCopilotSessionResponseBodyDataLastTurn setInputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }
        public Long getInputTokens() {
            return this.inputTokens;
        }

        public CreateCopilotSessionResponseBodyDataLastTurn setOutputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }
        public Long getOutputTokens() {
            return this.outputTokens;
        }

        public CreateCopilotSessionResponseBodyDataLastTurn setPendingInputId(String pendingInputId) {
            this.pendingInputId = pendingInputId;
            return this;
        }
        public String getPendingInputId() {
            return this.pendingInputId;
        }

        public CreateCopilotSessionResponseBodyDataLastTurn setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateCopilotSessionResponseBodyDataLastTurn setTurnId(String turnId) {
            this.turnId = turnId;
            return this;
        }
        public String getTurnId() {
            return this.turnId;
        }

        public CreateCopilotSessionResponseBodyDataLastTurn setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class CreateCopilotSessionResponseBodyDataScheduledTask extends TeaModel {
        /**
         * <p>The ID of this scheduled execution, which is used to distinguish different trigger records of the same scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>run-example-001</p>
         */
        @NameInMap("runId")
        public String runId;

        /**
         * <p>The scheduled trigger time. The time is in ISO 8601 format and includes the time zone offset.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T09:00:00+08:00</p>
         */
        @NameInMap("scheduledAt")
        public String scheduledAt;

        /**
         * <p>The time when Copilot started processing this schedule. The time is in ISO 8601 format and includes the time zone offset.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T09:00:00+08:00</p>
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
         * <p>The task name when the scheduled task was triggered. Subsequent changes to the task name do not affect this value.</p>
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

        public static CreateCopilotSessionResponseBodyDataScheduledTask build(java.util.Map<String, ?> map) throws Exception {
            CreateCopilotSessionResponseBodyDataScheduledTask self = new CreateCopilotSessionResponseBodyDataScheduledTask();
            return TeaModel.build(map, self);
        }

        public CreateCopilotSessionResponseBodyDataScheduledTask setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public CreateCopilotSessionResponseBodyDataScheduledTask setScheduledAt(String scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }
        public String getScheduledAt() {
            return this.scheduledAt;
        }

        public CreateCopilotSessionResponseBodyDataScheduledTask setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public CreateCopilotSessionResponseBodyDataScheduledTask setTaskId(Long taskId) {
            this.taskId = taskId;
            return this;
        }
        public Long getTaskId() {
            return this.taskId;
        }

        public CreateCopilotSessionResponseBodyDataScheduledTask setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

        public CreateCopilotSessionResponseBodyDataScheduledTask setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

    }

    public static class CreateCopilotSessionResponseBodyData extends TeaModel {
        /**
         * <p>The information about the current active execution.</p>
         */
        @NameInMap("activeTurn")
        public CreateCopilotSessionResponseBodyDataActiveTurn activeTurn;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T10:00:00+08:00</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The cursor of the latest persisted event in the session. For a newly created session that has no events, the value is &quot;0&quot;. This field is a decimal string.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("cursor")
        public String cursor;

        /**
         * <p>The information about the latest execution.</p>
         */
        @NameInMap("lastTurn")
        public CreateCopilotSessionResponseBodyDataLastTurn lastTurn;

        /**
         * <p>The session name. If not specified, the value is New Session.</p>
         * 
         * <strong>example:</strong>
         * <p>Troubleshoot CPU load</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The information about the associated scheduled task.</p>
         */
        @NameInMap("scheduledTask")
        public CreateCopilotSessionResponseBodyDataScheduledTask scheduledTask;

        /**
         * <p>The session ID. Use this value to send messages, query, update, or delete the session later.</p>
         * 
         * <strong>example:</strong>
         * <p>c356bc310e4345c3a602a2912322ad21</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>The session source. Valid values: openapi for active calls, cron for scheduled tasks, im_dingtalk for DingTalk, im_feishu for Lark, and alert for alerts. The session created by this operation is openapi.</p>
         * 
         * <strong>example:</strong>
         * <p>openapi</p>
         */
        @NameInMap("sessionType")
        public String sessionType;

        /**
         * <p>The session status. The session created by this operation is active, which indicates that the session is available. It does not indicate that the agent is executing a task.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-29T10:00:00+08:00</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static CreateCopilotSessionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateCopilotSessionResponseBodyData self = new CreateCopilotSessionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateCopilotSessionResponseBodyData setActiveTurn(CreateCopilotSessionResponseBodyDataActiveTurn activeTurn) {
            this.activeTurn = activeTurn;
            return this;
        }
        public CreateCopilotSessionResponseBodyDataActiveTurn getActiveTurn() {
            return this.activeTurn;
        }

        public CreateCopilotSessionResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public CreateCopilotSessionResponseBodyData setCursor(String cursor) {
            this.cursor = cursor;
            return this;
        }
        public String getCursor() {
            return this.cursor;
        }

        public CreateCopilotSessionResponseBodyData setLastTurn(CreateCopilotSessionResponseBodyDataLastTurn lastTurn) {
            this.lastTurn = lastTurn;
            return this;
        }
        public CreateCopilotSessionResponseBodyDataLastTurn getLastTurn() {
            return this.lastTurn;
        }

        public CreateCopilotSessionResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateCopilotSessionResponseBodyData setScheduledTask(CreateCopilotSessionResponseBodyDataScheduledTask scheduledTask) {
            this.scheduledTask = scheduledTask;
            return this;
        }
        public CreateCopilotSessionResponseBodyDataScheduledTask getScheduledTask() {
            return this.scheduledTask;
        }

        public CreateCopilotSessionResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public CreateCopilotSessionResponseBodyData setSessionType(String sessionType) {
            this.sessionType = sessionType;
            return this;
        }
        public String getSessionType() {
            return this.sessionType;
        }

        public CreateCopilotSessionResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateCopilotSessionResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
