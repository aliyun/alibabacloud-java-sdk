// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class DescribeSessionMessagesResponseBody extends TeaModel {
    /**
     * <p>The list of messages. An empty array is returned if no visible messages exist.</p>
     */
    @NameInMap("messages")
    public java.util.List<DescribeSessionMessagesResponseBodyMessages> messages;

    /**
     * <p>The pagination token used to query earlier messages. If this field is empty or not returned, no earlier messages exist.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpZCI6MTAwfQ==</p>
     */
    @NameInMap("next_token")
    public String nextToken;

    /**
     * <p>The session ID, which is the same as the SessionID in the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3ab93bc4c0f842f18f12db2ea11cbfa7</p>
     */
    @NameInMap("session_id")
    public String sessionId;

    public static DescribeSessionMessagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSessionMessagesResponseBody self = new DescribeSessionMessagesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSessionMessagesResponseBody setMessages(java.util.List<DescribeSessionMessagesResponseBodyMessages> messages) {
        this.messages = messages;
        return this;
    }
    public java.util.List<DescribeSessionMessagesResponseBodyMessages> getMessages() {
        return this.messages;
    }

    public DescribeSessionMessagesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeSessionMessagesResponseBody setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public static class DescribeSessionMessagesResponseBodyMessages extends TeaModel {
        /**
         * <p>The tool calling parameters, returned as a string. This field may be empty if no tool is invoked or the parameters are invisible.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;example&quot;}</p>
         */
        @NameInMap("arguments")
        public String arguments;

        /**
         * <p>The message body. The content of a tool message may be truncated or hidden.</p>
         * 
         * <strong>example:</strong>
         * <p>The cluster status is normal</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The message ID.</p>
         * 
         * <strong>example:</strong>
         * <p>a3686822-1141-46aa-a6ef-3890894b3ae3</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The reasoning content in the assistant message. This field is empty if no reasoning content is provided.</p>
         * 
         * <strong>example:</strong>
         * <p>The cluster status must be confirmed first</p>
         */
        @NameInMap("reasoning_content")
        public String reasoningContent;

        /**
         * <p>The tool name. This field may be empty for non-tool messages.</p>
         * 
         * <strong>example:</strong>
         * <p>skill</p>
         */
        @NameInMap("tool_name")
        public String toolName;

        /**
         * <p>The type of the historical message. A value of human indicates a user message, ai indicates an assistant message, and tool indicates a tool message. The values of this field differ from those of the role field in the messages parameter of the InvokeAgent request.</p>
         * 
         * <strong>example:</strong>
         * <p>ai</p>
         */
        @NameInMap("type")
        public String type;

        public static DescribeSessionMessagesResponseBodyMessages build(java.util.Map<String, ?> map) throws Exception {
            DescribeSessionMessagesResponseBodyMessages self = new DescribeSessionMessagesResponseBodyMessages();
            return TeaModel.build(map, self);
        }

        public DescribeSessionMessagesResponseBodyMessages setArguments(String arguments) {
            this.arguments = arguments;
            return this;
        }
        public String getArguments() {
            return this.arguments;
        }

        public DescribeSessionMessagesResponseBodyMessages setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public DescribeSessionMessagesResponseBodyMessages setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public DescribeSessionMessagesResponseBodyMessages setReasoningContent(String reasoningContent) {
            this.reasoningContent = reasoningContent;
            return this;
        }
        public String getReasoningContent() {
            return this.reasoningContent;
        }

        public DescribeSessionMessagesResponseBodyMessages setToolName(String toolName) {
            this.toolName = toolName;
            return this;
        }
        public String getToolName() {
            return this.toolName;
        }

        public DescribeSessionMessagesResponseBodyMessages setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
