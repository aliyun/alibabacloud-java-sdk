// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateChatResponseBody extends TeaModel {
    /**
     * <p>The messages contained in the current event. It may contain only partial text, so you must continue to read subsequent events.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;role&quot;:&quot;assistant&quot;,&quot;version&quot;:&quot;v0.1.0&quot;,&quot;contents&quot;:[{&quot;type&quot;:&quot;text&quot;,&quot;value&quot;:&quot;There is one dataset in the current workspace.&quot;}]}]</p>
     */
    @NameInMap("messages")
    public java.util.List<CreateChatResponseBodyMessages> messages;

    /**
     * <p>The ID of the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The trace ID of the conversation.</p>
     * 
     * <strong>example:</strong>
     * <p>d743f48b9a9e4e339a3782d02194b4ac</p>
     */
    @NameInMap("traceId")
    public String traceId;

    public static CreateChatResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateChatResponseBody self = new CreateChatResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateChatResponseBody setMessages(java.util.List<CreateChatResponseBodyMessages> messages) {
        this.messages = messages;
        return this;
    }
    public java.util.List<CreateChatResponseBodyMessages> getMessages() {
        return this.messages;
    }

    public CreateChatResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateChatResponseBody setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }
    public String getTraceId() {
        return this.traceId;
    }

    public static class CreateChatResponseBodyMessages extends TeaModel {
        /**
         * <p>The list of agents involved in the processing.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("agents")
        public java.util.List<java.util.Map<String, ?>> agents;

        /**
         * <p>The list of generated artifacts.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("artifacts")
        public java.util.List<java.util.Map<String, ?>> artifacts;

        /**
         * <p>The ID of the current call.</p>
         * 
         * <strong>example:</strong>
         * <p>call-abc123</p>
         */
        @NameInMap("callId")
        public String callId;

        /**
         * <p>The list of message contents. Read the value field in the fragment where type is text to obtain the text.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;value&quot;:&quot;There is one dataset in the current workspace.&quot;}]</p>
         */
        @NameInMap("contents")
        public java.util.List<java.util.Map<String, ?>> contents;

        /**
         * <p>The supplementary description of the message, which may not be returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Query completed</p>
         */
        @NameInMap("detail")
        public String detail;

        /**
         * <p>The list of events carried in the message.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;task_finished&quot;,&quot;payload&quot;:{&quot;success&quot;:true}}]</p>
         */
        @NameInMap("events")
        public java.util.List<java.util.Map<String, ?>> events;

        /**
         * <p>The ID of the parent call.</p>
         * 
         * <strong>example:</strong>
         * <p>call-parent-01</p>
         */
        @NameInMap("parentCallId")
        public String parentCallId;

        /**
         * <p>The role of the message sender.</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The legacy message sequence number, which may not be returned. Process messages in the order they arrive.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("seq")
        public Integer seq;

        /**
         * <p>The message timestamp, represented as a string in nanoseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796112000000000000</p>
         */
        @NameInMap("timestamp")
        public String timestamp;

        /**
         * <p>The list of tools involved in the current message.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("tools")
        public java.util.List<java.util.Map<String, ?>> tools;

        /**
         * <p>The message type, which may not be returned. Determine the content type based on the type field in contents.</p>
         * 
         * <strong>example:</strong>
         * <p>message</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The protocol version of the message.</p>
         * 
         * <strong>example:</strong>
         * <p>v0.1.0</p>
         */
        @NameInMap("version")
        public String version;

        public static CreateChatResponseBodyMessages build(java.util.Map<String, ?> map) throws Exception {
            CreateChatResponseBodyMessages self = new CreateChatResponseBodyMessages();
            return TeaModel.build(map, self);
        }

        public CreateChatResponseBodyMessages setAgents(java.util.List<java.util.Map<String, ?>> agents) {
            this.agents = agents;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getAgents() {
            return this.agents;
        }

        public CreateChatResponseBodyMessages setArtifacts(java.util.List<java.util.Map<String, ?>> artifacts) {
            this.artifacts = artifacts;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getArtifacts() {
            return this.artifacts;
        }

        public CreateChatResponseBodyMessages setCallId(String callId) {
            this.callId = callId;
            return this;
        }
        public String getCallId() {
            return this.callId;
        }

        public CreateChatResponseBodyMessages setContents(java.util.List<java.util.Map<String, ?>> contents) {
            this.contents = contents;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getContents() {
            return this.contents;
        }

        public CreateChatResponseBodyMessages setDetail(String detail) {
            this.detail = detail;
            return this;
        }
        public String getDetail() {
            return this.detail;
        }

        public CreateChatResponseBodyMessages setEvents(java.util.List<java.util.Map<String, ?>> events) {
            this.events = events;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getEvents() {
            return this.events;
        }

        public CreateChatResponseBodyMessages setParentCallId(String parentCallId) {
            this.parentCallId = parentCallId;
            return this;
        }
        public String getParentCallId() {
            return this.parentCallId;
        }

        public CreateChatResponseBodyMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public CreateChatResponseBodyMessages setSeq(Integer seq) {
            this.seq = seq;
            return this;
        }
        public Integer getSeq() {
            return this.seq;
        }

        public CreateChatResponseBodyMessages setTimestamp(String timestamp) {
            this.timestamp = timestamp;
            return this;
        }
        public String getTimestamp() {
            return this.timestamp;
        }

        public CreateChatResponseBodyMessages setTools(java.util.List<java.util.Map<String, ?>> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getTools() {
            return this.tools;
        }

        public CreateChatResponseBodyMessages setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateChatResponseBodyMessages setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

}
