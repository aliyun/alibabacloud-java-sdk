// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class ListAgentEventsResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public ListAgentEventsResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAgentEventsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAgentEventsResponseBody self = new ListAgentEventsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAgentEventsResponseBody setData(ListAgentEventsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAgentEventsResponseBodyData getData() {
        return this.data;
    }

    public ListAgentEventsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAgentEventsResponseBodyDataContent extends TeaModel {
        /**
         * <p>The message content blocks.</p>
         */
        @NameInMap("Content")
        public java.util.List<AgentEventContent> content;

        /**
         * <p>The file content type. This parameter is returned only for file-related events.</p>
         * 
         * <strong>example:</strong>
         * <p>application/pdf</p>
         */
        @NameInMap("ContentType")
        public String contentType;

        /**
         * <p>The event ID.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_00***2gh8</p>
         */
        @NameInMap("EventId")
        public String eventId;

        /**
         * <p>The file ID. This parameter is returned only for file-related events.</p>
         * 
         * <strong>example:</strong>
         * <p>file_01***0565</p>
         */
        @NameInMap("FileId")
        public String fileId;

        /**
         * <p>The tool calling parameters in JSON string format. This parameter is returned only for tool calling events.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;command&quot;:&quot;aliyun hbr DescribeRegions&quot;}</p>
         */
        @NameInMap("Input")
        public String input;

        /**
         * <p>Indicates whether the tool execution failed. This parameter is returned only for tool result events.</p>
         */
        @NameInMap("IsError")
        public Boolean isError;

        /**
         * <p>The MCP tool calling ID. This parameter is returned only for MCP tool calling events.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_01***d914</p>
         */
        @NameInMap("McpToolUseId")
        public String mcpToolUseId;

        /**
         * <p>The ID of the associated model_request_start event. This parameter is returned only for span.model_request_end events.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_01***d914</p>
         */
        @NameInMap("ModelRequestStartId")
        public String modelRequestStartId;

        /**
         * <p>The tool name. This parameter is returned only for tool calling events.</p>
         * 
         * <strong>example:</strong>
         * <p>Bash</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The original file name. This parameter is returned only for file-related events.</p>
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
         * <p>The file size in bytes. This parameter is returned only for file-related events.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("Size")
        public Long size;

        /**
         * <p>The logical path of the skill. The format is skill name or skill name/document name, such as alibabacloud-hbr-assistant/ecs_file_backup_standard_edition. This parameter is returned only for events that read skill documents.</p>
         * 
         * <strong>example:</strong>
         * <p>alibabacloud-cloudbackup-skill/ecs_file_backup_standard_edition</p>
         */
        @NameInMap("SkillPath")
        public String skillPath;

        /**
         * <p>The stop reason object. Valid values of the type field: end_turn (normal end), requires_action (waiting for user input), max_tokens (maximum length reached), max_turns (maximum turns reached), cancelled (cancelled), error (execution error), retries_exhausted (retries exhausted), and budget_reached (budget limit reached).</p>
         */
        @NameInMap("StopReason")
        public AgentEventStopReason stopReason;

        /**
         * <p>The tool calling ID. This parameter is returned only for tool calling events.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_00***2gh8</p>
         */
        @NameInMap("ToolUseId")
        public String toolUseId;

        /**
         * <p>The event type. Valid values: user.message (user message), text (agent reply), tool_use (tool calling), tool_result (tool execution result), session.status_idle (session idle), and session.status_running (session running).</p>
         * 
         * <strong>example:</strong>
         * <p>user.message</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListAgentEventsResponseBodyDataContent build(java.util.Map<String, ?> map) throws Exception {
            ListAgentEventsResponseBodyDataContent self = new ListAgentEventsResponseBodyDataContent();
            return TeaModel.build(map, self);
        }

        public ListAgentEventsResponseBodyDataContent setContent(java.util.List<AgentEventContent> content) {
            this.content = content;
            return this;
        }
        public java.util.List<AgentEventContent> getContent() {
            return this.content;
        }

        public ListAgentEventsResponseBodyDataContent setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public ListAgentEventsResponseBodyDataContent setEventId(String eventId) {
            this.eventId = eventId;
            return this;
        }
        public String getEventId() {
            return this.eventId;
        }

        public ListAgentEventsResponseBodyDataContent setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public ListAgentEventsResponseBodyDataContent setInput(String input) {
            this.input = input;
            return this;
        }
        public String getInput() {
            return this.input;
        }

        public ListAgentEventsResponseBodyDataContent setIsError(Boolean isError) {
            this.isError = isError;
            return this;
        }
        public Boolean getIsError() {
            return this.isError;
        }

        public ListAgentEventsResponseBodyDataContent setMcpToolUseId(String mcpToolUseId) {
            this.mcpToolUseId = mcpToolUseId;
            return this;
        }
        public String getMcpToolUseId() {
            return this.mcpToolUseId;
        }

        public ListAgentEventsResponseBodyDataContent setModelRequestStartId(String modelRequestStartId) {
            this.modelRequestStartId = modelRequestStartId;
            return this;
        }
        public String getModelRequestStartId() {
            return this.modelRequestStartId;
        }

        public ListAgentEventsResponseBodyDataContent setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAgentEventsResponseBodyDataContent setOriginalFilename(String originalFilename) {
            this.originalFilename = originalFilename;
            return this;
        }
        public String getOriginalFilename() {
            return this.originalFilename;
        }

        public ListAgentEventsResponseBodyDataContent setProcessedTime(Long processedTime) {
            this.processedTime = processedTime;
            return this;
        }
        public Long getProcessedTime() {
            return this.processedTime;
        }

        public ListAgentEventsResponseBodyDataContent setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public ListAgentEventsResponseBodyDataContent setSkillPath(String skillPath) {
            this.skillPath = skillPath;
            return this;
        }
        public String getSkillPath() {
            return this.skillPath;
        }

        public ListAgentEventsResponseBodyDataContent setStopReason(AgentEventStopReason stopReason) {
            this.stopReason = stopReason;
            return this;
        }
        public AgentEventStopReason getStopReason() {
            return this.stopReason;
        }

        public ListAgentEventsResponseBodyDataContent setToolUseId(String toolUseId) {
            this.toolUseId = toolUseId;
            return this;
        }
        public String getToolUseId() {
            return this.toolUseId;
        }

        public ListAgentEventsResponseBodyDataContent setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListAgentEventsResponseBodyData extends TeaModel {
        /**
         * <p>The response content.</p>
         */
        @NameInMap("Content")
        public java.util.List<ListAgentEventsResponseBodyDataContent> content;

        /**
         * <p>The maximum number of results requested.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>ZXZ0OmV2***MmdoOA</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        public static ListAgentEventsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAgentEventsResponseBodyData self = new ListAgentEventsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAgentEventsResponseBodyData setContent(java.util.List<ListAgentEventsResponseBodyDataContent> content) {
            this.content = content;
            return this;
        }
        public java.util.List<ListAgentEventsResponseBodyDataContent> getContent() {
            return this.content;
        }

        public ListAgentEventsResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListAgentEventsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
