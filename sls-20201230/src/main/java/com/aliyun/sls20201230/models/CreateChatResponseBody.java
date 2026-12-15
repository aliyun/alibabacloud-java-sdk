// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateChatResponseBody extends TeaModel {
    /**
     * <p>The list of messages pushed in the current event. Typically, it contains only one newly added message.</p>
     */
    @NameInMap("messages")
    public java.util.List<CreateChatResponseBodyMessages> messages;

    /**
     * <p>The Tracing Analysis ID of the current session, which is used to locate the current invoke during troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>88b50db22437400fa9c16c5399722310</p>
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

    public CreateChatResponseBody setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }
    public String getTraceId() {
        return this.traceId;
    }

    public static class CreateChatResponseBodyMessages extends TeaModel {
        /**
         * <p>The list of sub-agent calls initiated in the current message. This field may appear only when the role is assistant.</p>
         */
        @NameInMap("agents")
        public java.util.List<java.util.Map<String, ?>> agents;

        /**
         * <p>The list of artifacts (files) produced by the current message. This field may appear only when the role is assistant.</p>
         */
        @NameInMap("artifacts")
        public java.util.List<java.util.Map<String, ?>> artifacts;

        /**
         * <p>The call ID of the current execution. A message with this value as the parentCallId is its subordinate message, which can be used to restore the execution hierarchy of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>call_0fdabe9ba7c645a7a6cbf34f</p>
         */
        @NameInMap("callId")
        public String callId;

        /**
         * <p>The list of contents of the current message.</p>
         */
        @NameInMap("contents")
        public java.util.List<java.util.Map<String, ?>> contents;

        /**
         * <p>The supplementary description of the current message, such as the description of the action currently being executed.</p>
         * 
         * <strong>example:</strong>
         * <p>Analyzing query conditions</p>
         */
        @NameInMap("detail")
        public String detail;

        /**
         * <p>The list of events carried in the current message, which are used to express changes in the session state. Common types include: thinking (thinking in progress), interactive (requires you to supplement input or confirm), task_finished (the current node is completed, and the payload contains success and statistics information), stream_done (the current streaming output is completed), error (an execute fault occurs), and thread_title_updated (the session title is updated).</p>
         */
        @NameInMap("events")
        public java.util.List<java.util.Map<String, ?>> events;

        /**
         * <p>The ID of the parent call, which is used to restore the execution hierarchy. An empty string indicates the root node of the current session.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-t709p8-s24hgl7ug8jw</p>
         */
        @NameInMap("parentCallId")
        public String parentCallId;

        /**
         * <p>The producer of the message. Valid values: assistant (the reply or action of the agent), tool (the tool execution result), user (the user input), and system (the system message).</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The message sequence number, which increments within the same session and can be used to sort messages at the same level. We recommend that you also refer to the timestamp instead of strictly relying on this value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("seq")
        public Long seq;

        /**
         * <p>The message generation time, which is a UNIX timestamp in string format.</p>
         * 
         * <strong>example:</strong>
         * <p>1765289000</p>
         */
        @NameInMap("timestamp")
        public String timestamp;

        /**
         * <p>The list of tool calling invokes initiated by the agent in the current message. This field may appear only when the role is assistant.</p>
         */
        @NameInMap("tools")
        public java.util.List<java.util.Map<String, ?>> tools;

        /**
         * <p>The message type. This field may be absent for regular reply messages. It appears when the entire message is used to express a state, such as done indicating the end of the session and error indicating an error message.</p>
         * 
         * <strong>example:</strong>
         * <p>done</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The message structure version number. The current version is v0.1.0.</p>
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

        public CreateChatResponseBodyMessages setSeq(Long seq) {
            this.seq = seq;
            return this;
        }
        public Long getSeq() {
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
