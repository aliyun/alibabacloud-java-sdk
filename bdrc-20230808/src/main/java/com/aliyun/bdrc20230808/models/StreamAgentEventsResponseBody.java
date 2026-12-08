// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class StreamAgentEventsResponseBody extends TeaModel {
    /**
     * <p>The list of message content blocks.</p>
     */
    @NameInMap("Content")
    public java.util.List<AgentEventContent> content;

    /**
     * <p>The content type of the file. This field is returned only for file-related events.</p>
     * 
     * <strong>example:</strong>
     * <p>application/pdf</p>
     */
    @NameInMap("ContentType")
    public String contentType;

    /**
     * <p>The incremental output content.</p>
     */
    @NameInMap("Delta")
    public StreamAgentEventsResponseBodyDelta delta;

    /**
     * <p>The event ID.</p>
     * 
     * <strong>example:</strong>
     * <p>evt_00***2gh8</p>
     */
    @NameInMap("EventId")
    public String eventId;

    /**
     * <p>The file ID. This field is returned only for file-related events.</p>
     * 
     * <strong>example:</strong>
     * <p>file_01***0565</p>
     */
    @NameInMap("FileId")
    public String fileId;

    /**
     * <p>The parameters for the tool invocation in JSON string format. This field is returned only for tool invocation events.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;command&quot;:&quot;aliyun hbr DescribeRegions&quot;}</p>
     */
    @NameInMap("Input")
    public String input;

    /**
     * <p>Specifies whether an error occurred during tool execution. This field is returned only for tool result events.</p>
     */
    @NameInMap("IsError")
    public Boolean isError;

    /**
     * <p>The ID of the MCP tool invocation. This field is returned only for MCP tool invocation events.</p>
     * 
     * <strong>example:</strong>
     * <p>evt_01***d914</p>
     */
    @NameInMap("McpToolUseId")
    public String mcpToolUseId;

    /**
     * <p>The ID of the associated model_request_start event. This field is returned only for span.model_request_end events.</p>
     * 
     * <strong>example:</strong>
     * <p>evt_01***d914</p>
     */
    @NameInMap("ModelRequestStartId")
    public String modelRequestStartId;

    /**
     * <p>The name of the tool. This field is returned only for tool invocation events.</p>
     * 
     * <strong>example:</strong>
     * <p>Bash</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The original file name. This field is returned only for file-related events.</p>
     * 
     * <strong>example:</strong>
     * <p>report.pdf</p>
     */
    @NameInMap("OriginalFilename")
    public String originalFilename;

    /**
     * <p>The time when the event was processed. The value is a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1764835200</p>
     */
    @NameInMap("ProcessedTime")
    public Long processedTime;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The size of the file in bytes. This field is returned only for file-related events.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("Size")
    public Long size;

    /**
     * <p>The logical path of the skill. The format is skill name or skill name/document name, such as alibabacloud-hbr-assistant/ecs_file_backup_standard_edition. This field is returned only for events that read skill documents.</p>
     * 
     * <strong>example:</strong>
     * <p>alibabacloud-cloudbackup-skill/ecs_file_backup_standard_edition</p>
     */
    @NameInMap("SkillPath")
    public String skillPath;

    /**
     * <p>The stop reason object. Valid values for the type field: end_turn (normal end), requires_action (waiting for user response), max_tokens (maximum length reached), max_turns (maximum turns reached), cancelled (cancelled), error (execution error), retries_exhausted (retries exhausted), and budget_reached (budget limit reached).</p>
     */
    @NameInMap("StopReason")
    public AgentEventStopReason stopReason;

    /**
     * <p>The ID of the tool invocation. This field is returned only for tool invocation events.</p>
     * 
     * <strong>example:</strong>
     * <p>evt_00***2gh8</p>
     */
    @NameInMap("ToolUseId")
    public String toolUseId;

    /**
     * <p>The event type. Valid values: user.message (user message), text (agent reply), tool_use (tool invocation), tool_result (tool execution result), session.status_idle (session idle), and session.status_running (session running).</p>
     * 
     * <strong>example:</strong>
     * <p>user.message</p>
     */
    @NameInMap("Type")
    public String type;

    public static StreamAgentEventsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        StreamAgentEventsResponseBody self = new StreamAgentEventsResponseBody();
        return TeaModel.build(map, self);
    }

    public StreamAgentEventsResponseBody setContent(java.util.List<AgentEventContent> content) {
        this.content = content;
        return this;
    }
    public java.util.List<AgentEventContent> getContent() {
        return this.content;
    }

    public StreamAgentEventsResponseBody setContentType(String contentType) {
        this.contentType = contentType;
        return this;
    }
    public String getContentType() {
        return this.contentType;
    }

    public StreamAgentEventsResponseBody setDelta(StreamAgentEventsResponseBodyDelta delta) {
        this.delta = delta;
        return this;
    }
    public StreamAgentEventsResponseBodyDelta getDelta() {
        return this.delta;
    }

    public StreamAgentEventsResponseBody setEventId(String eventId) {
        this.eventId = eventId;
        return this;
    }
    public String getEventId() {
        return this.eventId;
    }

    public StreamAgentEventsResponseBody setFileId(String fileId) {
        this.fileId = fileId;
        return this;
    }
    public String getFileId() {
        return this.fileId;
    }

    public StreamAgentEventsResponseBody setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public StreamAgentEventsResponseBody setIsError(Boolean isError) {
        this.isError = isError;
        return this;
    }
    public Boolean getIsError() {
        return this.isError;
    }

    public StreamAgentEventsResponseBody setMcpToolUseId(String mcpToolUseId) {
        this.mcpToolUseId = mcpToolUseId;
        return this;
    }
    public String getMcpToolUseId() {
        return this.mcpToolUseId;
    }

    public StreamAgentEventsResponseBody setModelRequestStartId(String modelRequestStartId) {
        this.modelRequestStartId = modelRequestStartId;
        return this;
    }
    public String getModelRequestStartId() {
        return this.modelRequestStartId;
    }

    public StreamAgentEventsResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public StreamAgentEventsResponseBody setOriginalFilename(String originalFilename) {
        this.originalFilename = originalFilename;
        return this;
    }
    public String getOriginalFilename() {
        return this.originalFilename;
    }

    public StreamAgentEventsResponseBody setProcessedTime(Long processedTime) {
        this.processedTime = processedTime;
        return this;
    }
    public Long getProcessedTime() {
        return this.processedTime;
    }

    public StreamAgentEventsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public StreamAgentEventsResponseBody setSize(Long size) {
        this.size = size;
        return this;
    }
    public Long getSize() {
        return this.size;
    }

    public StreamAgentEventsResponseBody setSkillPath(String skillPath) {
        this.skillPath = skillPath;
        return this;
    }
    public String getSkillPath() {
        return this.skillPath;
    }

    public StreamAgentEventsResponseBody setStopReason(AgentEventStopReason stopReason) {
        this.stopReason = stopReason;
        return this;
    }
    public AgentEventStopReason getStopReason() {
        return this.stopReason;
    }

    public StreamAgentEventsResponseBody setToolUseId(String toolUseId) {
        this.toolUseId = toolUseId;
        return this;
    }
    public String getToolUseId() {
        return this.toolUseId;
    }

    public StreamAgentEventsResponseBody setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public static class StreamAgentEventsResponseBodyDelta extends TeaModel {
        /**
         * <p>The message content block. The type field indicates the content block type, such as text for a text block, and the text field contains the text content.</p>
         */
        @NameInMap("Content")
        public AgentEventContent content;

        public static StreamAgentEventsResponseBodyDelta build(java.util.Map<String, ?> map) throws Exception {
            StreamAgentEventsResponseBodyDelta self = new StreamAgentEventsResponseBodyDelta();
            return TeaModel.build(map, self);
        }

        public StreamAgentEventsResponseBodyDelta setContent(AgentEventContent content) {
            this.content = content;
            return this;
        }
        public AgentEventContent getContent() {
            return this.content;
        }

    }

}
