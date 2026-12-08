// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class SubmitAgentToolResultResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public SubmitAgentToolResultResponseBodyData data;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SubmitAgentToolResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitAgentToolResultResponseBody self = new SubmitAgentToolResultResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitAgentToolResultResponseBody setData(SubmitAgentToolResultResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SubmitAgentToolResultResponseBodyData getData() {
        return this.data;
    }

    public SubmitAgentToolResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SubmitAgentToolResultResponseBodyDataContent extends TeaModel {
        /**
         * <p>The text content.</p>
         * 
         * <strong>example:</strong>
         * <p>Select Option 1: Use the basic edition of Cloud Backup for ECS file backup</p>
         */
        @NameInMap("Text")
        public String text;

        /**
         * <p>The content block type.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("Type")
        public String type;

        public static SubmitAgentToolResultResponseBodyDataContent build(java.util.Map<String, ?> map) throws Exception {
            SubmitAgentToolResultResponseBodyDataContent self = new SubmitAgentToolResultResponseBodyDataContent();
            return TeaModel.build(map, self);
        }

        public SubmitAgentToolResultResponseBodyDataContent setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

        public SubmitAgentToolResultResponseBodyDataContent setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class SubmitAgentToolResultResponseBodyData extends TeaModel {
        /**
         * <p>The list of message content blocks.</p>
         */
        @NameInMap("Content")
        public java.util.List<SubmitAgentToolResultResponseBodyDataContent> content;

        /**
         * <p>The event ID of the associated custom tool calling invoke.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_00***2gh8</p>
         */
        @NameInMap("CustomToolUseId")
        public String customToolUseId;

        /**
         * <p>The event ID.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_00***2gh8</p>
         */
        @NameInMap("EventId")
        public String eventId;

        /**
         * <p>Indicates whether an execution error occurred.</p>
         */
        @NameInMap("IsError")
        public Boolean isError;

        /**
         * <p>The event ID of the associated model_request_start event.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_01***d914</p>
         */
        @NameInMap("ModelRequestStartId")
        public String modelRequestStartId;

        /**
         * <p>The time when the event processing was completed, in epoch seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1764835200</p>
         */
        @NameInMap("ProcessedTime")
        public Long processedTime;

        /**
         * <p>The session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sess_00***i62s</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>The event type.</p>
         * 
         * <strong>example:</strong>
         * <p>user.custom_tool_result</p>
         */
        @NameInMap("Type")
        public String type;

        public static SubmitAgentToolResultResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SubmitAgentToolResultResponseBodyData self = new SubmitAgentToolResultResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SubmitAgentToolResultResponseBodyData setContent(java.util.List<SubmitAgentToolResultResponseBodyDataContent> content) {
            this.content = content;
            return this;
        }
        public java.util.List<SubmitAgentToolResultResponseBodyDataContent> getContent() {
            return this.content;
        }

        public SubmitAgentToolResultResponseBodyData setCustomToolUseId(String customToolUseId) {
            this.customToolUseId = customToolUseId;
            return this;
        }
        public String getCustomToolUseId() {
            return this.customToolUseId;
        }

        public SubmitAgentToolResultResponseBodyData setEventId(String eventId) {
            this.eventId = eventId;
            return this;
        }
        public String getEventId() {
            return this.eventId;
        }

        public SubmitAgentToolResultResponseBodyData setIsError(Boolean isError) {
            this.isError = isError;
            return this;
        }
        public Boolean getIsError() {
            return this.isError;
        }

        public SubmitAgentToolResultResponseBodyData setModelRequestStartId(String modelRequestStartId) {
            this.modelRequestStartId = modelRequestStartId;
            return this;
        }
        public String getModelRequestStartId() {
            return this.modelRequestStartId;
        }

        public SubmitAgentToolResultResponseBodyData setProcessedTime(Long processedTime) {
            this.processedTime = processedTime;
            return this;
        }
        public Long getProcessedTime() {
            return this.processedTime;
        }

        public SubmitAgentToolResultResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public SubmitAgentToolResultResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
