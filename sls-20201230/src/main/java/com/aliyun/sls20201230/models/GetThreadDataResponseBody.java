// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetThreadDataResponseBody extends TeaModel {
    /**
     * <p>The thread data returned in the current response. The data is paginated and sorted in chronological order of the conversation turns.</p>
     */
    @NameInMap("data")
    public java.util.List<GetThreadDataResponseBodyData> data;

    /**
     * <p>The actual number of items per page that takes effect for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The cursor for the next page. If this field is not returned, it indicates that the last page is reached. Pass this value as nextToken in the request to retrieve the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>e81493d42a7d212810e0ac****</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The ID of the current request. This ID is used to locate the call during troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>5B0A6B60BB6EE39764D458B5</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The session ID of the current query. The value is the same as the threadId passed in the request path.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-tiirv9-irwdoal8t4rm</p>
     */
    @NameInMap("threadId")
    public String threadId;

    public static GetThreadDataResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetThreadDataResponseBody self = new GetThreadDataResponseBody();
        return TeaModel.build(map, self);
    }

    public GetThreadDataResponseBody setData(java.util.List<GetThreadDataResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<GetThreadDataResponseBodyData> getData() {
        return this.data;
    }

    public GetThreadDataResponseBody setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public GetThreadDataResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public GetThreadDataResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetThreadDataResponseBody setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

    public static class GetThreadDataResponseBodyDataMessages extends TeaModel {
        /**
         * <p>The list of sub-agent calls initiated in the current message. This field may appear only when role is assistant.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *     {
         *       &quot;name&quot;: &quot;search_data&quot;,
         *       &quot;arguments&quot;: { &quot;query&quot;: &quot;The URL with the highest number of requests in the last hour&quot; },
         *       &quot;status&quot;: &quot;success&quot;
         *     }
         *   ]</p>
         */
        @NameInMap("agents")
        public java.util.List<java.util.Map<String, ?>> agents;

        /**
         * <p>The list of artifacts (files) produced by the current message. This field may appear only when role is assistant.</p>
         * 
         * <strong>example:</strong>
         * <p>[{
         *     &quot;name&quot;: &quot;report.md&quot;,
         *     &quot;path&quot;: &quot;/artifacts/thread-tiirv9-irwdoal8t4rm/report.md&quot;
         * }]</p>
         */
        @NameInMap("artifacts")
        public java.util.List<java.util.Map<String, ?>> artifacts;

        /**
         * <p>The call ID of the current execution. Messages that use this value as parentCallId are its child messages. This field can be used to reconstruct the execution hierarchy of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>call_0fdabe9ba7c645a7a6cbf34f</p>
         */
        @NameInMap("callId")
        public String callId;

        /**
         * <p>The list of contents in the current message.</p>
         * 
         * <strong>example:</strong>
         * <p>[{
         *     &quot;type&quot;: &quot;text&quot;,
         *     &quot;value&quot;: &quot;The URL with the highest number of requests in the last 1 hour is /api/v1/users, with a total of 12,580 requests.&quot;,
         *     &quot;append&quot;: true,
         *     &quot;lastChunk&quot;: true
         *   }]</p>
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
         * <p>The list of events carried in the current message, which indicates changes in the session status. Common type values: thinking (the agent is thinking), interactive (additional input or confirmation is required from you), task_finished (the current node is completed, and the payload contains success status and statistics information), stream_done (the current streaming output is completed), error (an execute error occurred), and thread_title_updated (the session title is updated).</p>
         * 
         * <strong>example:</strong>
         * <p>[{
         *     &quot;type&quot;: &quot;thinking&quot;,
         *     &quot;payload&quot;: {
         *         &quot;message&quot;: &quot;Analyzing the user&quot;s query intent...&quot;
         *     }
         * }]</p>
         */
        @NameInMap("events")
        public java.util.List<java.util.Map<String, ?>> events;

        /**
         * <p>The ID of the parent call, which is used to reconstruct the execution hierarchy. An empty string indicates the root node of the current thread.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-tiirv9-irwdoal8t4rm</p>
         */
        @NameInMap("parentCallId")
        public String parentCallId;

        /**
         * <p>The sender of the message. Valid values: assistant (a reply or action from the agent), tool (the result of a tool execution), user (user input), and system (a system message).</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The sequence number of the message. This number increments within the same thread and can be used to sort messages at the same level. We recommend that you also refer to timestamp and do not rely solely on this value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("seq")
        public Long seq;

        /**
         * <p>The time when the message was generated. The value is a UNIX timestamp in string format.</p>
         * 
         * <strong>example:</strong>
         * <p>1765289000</p>
         */
        @NameInMap("timestamp")
        public String timestamp;

        /**
         * <p>The list of tool invocations initiated by the agent in the current message. This field may appear only when role is assistant.</p>
         * 
         * <strong>example:</strong>
         * <p>[{
         *     &quot;name&quot;: &quot;get_current_time&quot;,
         *     &quot;arguments&quot;: {},
         *     &quot;status&quot;: &quot;success&quot;,
         *     &quot;state&quot;: &quot;success&quot;,
         *     &quot;contents&quot;: [{
         *         &quot;type&quot;: &quot;text&quot;,
         *         &quot;value&quot;: &quot;2026-11-13 17:38:01 (Asia/Shanghai)&quot;
         *     }]
         * }]</p>
         */
        @NameInMap("tools")
        public java.util.List<java.util.Map<String, ?>> tools;

        /**
         * <p>The message type. Regular reply messages may not have this field. This field appears when the entire message is used to express a status. For example, done indicates that the thread is ended, and error indicates an error message.</p>
         * 
         * <strong>example:</strong>
         * <p>done</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The version number of the message structure. Current value: v0.1.0.</p>
         * 
         * <strong>example:</strong>
         * <p>v0.1.0</p>
         */
        @NameInMap("version")
        public String version;

        public static GetThreadDataResponseBodyDataMessages build(java.util.Map<String, ?> map) throws Exception {
            GetThreadDataResponseBodyDataMessages self = new GetThreadDataResponseBodyDataMessages();
            return TeaModel.build(map, self);
        }

        public GetThreadDataResponseBodyDataMessages setAgents(java.util.List<java.util.Map<String, ?>> agents) {
            this.agents = agents;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getAgents() {
            return this.agents;
        }

        public GetThreadDataResponseBodyDataMessages setArtifacts(java.util.List<java.util.Map<String, ?>> artifacts) {
            this.artifacts = artifacts;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getArtifacts() {
            return this.artifacts;
        }

        public GetThreadDataResponseBodyDataMessages setCallId(String callId) {
            this.callId = callId;
            return this;
        }
        public String getCallId() {
            return this.callId;
        }

        public GetThreadDataResponseBodyDataMessages setContents(java.util.List<java.util.Map<String, ?>> contents) {
            this.contents = contents;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getContents() {
            return this.contents;
        }

        public GetThreadDataResponseBodyDataMessages setDetail(String detail) {
            this.detail = detail;
            return this;
        }
        public String getDetail() {
            return this.detail;
        }

        public GetThreadDataResponseBodyDataMessages setEvents(java.util.List<java.util.Map<String, ?>> events) {
            this.events = events;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getEvents() {
            return this.events;
        }

        public GetThreadDataResponseBodyDataMessages setParentCallId(String parentCallId) {
            this.parentCallId = parentCallId;
            return this;
        }
        public String getParentCallId() {
            return this.parentCallId;
        }

        public GetThreadDataResponseBodyDataMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public GetThreadDataResponseBodyDataMessages setSeq(Long seq) {
            this.seq = seq;
            return this;
        }
        public Long getSeq() {
            return this.seq;
        }

        public GetThreadDataResponseBodyDataMessages setTimestamp(String timestamp) {
            this.timestamp = timestamp;
            return this;
        }
        public String getTimestamp() {
            return this.timestamp;
        }

        public GetThreadDataResponseBodyDataMessages setTools(java.util.List<java.util.Map<String, ?>> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getTools() {
            return this.tools;
        }

        public GetThreadDataResponseBodyDataMessages setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetThreadDataResponseBodyDataMessages setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetThreadDataResponseBodyData extends TeaModel {
        /**
         * <p>The list of messages generated in the current turn, including user inputs, agent replies, tool invocations, and status events.</p>
         */
        @NameInMap("messages")
        public java.util.List<GetThreadDataResponseBodyDataMessages> messages;

        /**
         * <p>The request ID that generated the current conversation turn. This ID can be used to associate the turn with the CreateChat call that initiated it.</p>
         * 
         * <strong>example:</strong>
         * <p>5B0A6B60BB6EE39764D458B5</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>The Tracing Analysis ID of the current conversation turn. This ID is used to locate the invoke during troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>88b50db22437400fa9c16c5399722310</p>
         */
        @NameInMap("traceId")
        public String traceId;

        public static GetThreadDataResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetThreadDataResponseBodyData self = new GetThreadDataResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetThreadDataResponseBodyData setMessages(java.util.List<GetThreadDataResponseBodyDataMessages> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<GetThreadDataResponseBodyDataMessages> getMessages() {
            return this.messages;
        }

        public GetThreadDataResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public GetThreadDataResponseBodyData setTraceId(String traceId) {
            this.traceId = traceId;
            return this;
        }
        public String getTraceId() {
            return this.traceId;
        }

    }

}
