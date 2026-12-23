// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateChatRequest extends TeaModel {
    /**
     * <p>The action type. Set to create to send a new message (default), reconnect to reconnect to a running conversation, stop to stop generation, or interact to submit interaction results and continue execution.</p>
     * 
     * <strong>example:</strong>
     * <p>create</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p><strong>[Deprecated]</strong> Use name.</p>
     * 
     * <strong>example:</strong>
     * <p>agentloop_bot</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <p>The messages to be sent in this request. When the action is create, you must pass at least one user text message. For other actions, you do not need to send messages repeatedly.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;role&quot;:&quot;user&quot;,&quot;contents&quot;:[{&quot;type&quot;:&quot;text&quot;,&quot;value&quot;:&quot;List the datasets in the current workspace&quot;}]}]</p>
     */
    @NameInMap("messages")
    public java.util.List<CreateChatRequestMessages> messages;

    /**
     * <p>The business name of the Loopie assistant. Currently, set this parameter to agentloop_bot, which must be the same as the name used when creating the conversation.</p>
     * 
     * <strong>example:</strong>
     * <p>agentloop_bot</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The conversation ID. Required when using a global assistant.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-abc123</p>
     */
    @NameInMap("threadId")
    public String threadId;

    /**
     * <p>The conversation variables. This parameter can be omitted for regular conversations. The server automatically uses the workspace and region bound to the conversation. If you specify agentspace or region, they must match the conversation. Otherwise, a 403 error is returned. When the action is interact, pass the interaction results serialized as a JSON string through userInteractive.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;agentspace&quot;:&quot;demo-space&quot;,&quot;region&quot;:&quot;cn-beijing&quot;}</p>
     */
    @NameInMap("variables")
    public java.util.Map<String, ?> variables;

    public static CreateChatRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateChatRequest self = new CreateChatRequest();
        return TeaModel.build(map, self);
    }

    public CreateChatRequest setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public CreateChatRequest setDigitalEmployeeName(String digitalEmployeeName) {
        this.digitalEmployeeName = digitalEmployeeName;
        return this;
    }
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
    }

    public CreateChatRequest setMessages(java.util.List<CreateChatRequestMessages> messages) {
        this.messages = messages;
        return this;
    }
    public java.util.List<CreateChatRequestMessages> getMessages() {
        return this.messages;
    }

    public CreateChatRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateChatRequest setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

    public CreateChatRequest setVariables(java.util.Map<String, ?> variables) {
        this.variables = variables;
        return this;
    }
    public java.util.Map<String, ?> getVariables() {
        return this.variables;
    }

    public static class CreateChatRequestMessagesContents extends TeaModel {
        /**
         * <p>The content type. Set this parameter to text when sending text.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The text entered by the user.</p>
         * 
         * <strong>example:</strong>
         * <p>List the datasets in the current workspace</p>
         */
        @NameInMap("value")
        public String value;

        public static CreateChatRequestMessagesContents build(java.util.Map<String, ?> map) throws Exception {
            CreateChatRequestMessagesContents self = new CreateChatRequestMessagesContents();
            return TeaModel.build(map, self);
        }

        public CreateChatRequestMessagesContents setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateChatRequestMessagesContents setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateChatRequestMessages extends TeaModel {
        /**
         * <p>The content fragments of the message.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;value&quot;:&quot;List the datasets in the current workspace&quot;}]</p>
         */
        @NameInMap("contents")
        public java.util.List<CreateChatRequestMessagesContents> contents;

        /**
         * <p>The message ID.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-abc123</p>
         */
        @NameInMap("messageId")
        public String messageId;

        /**
         * <p>The role of the sender. Set this parameter to user when sending a user message.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The tool information carried in the message. This parameter can be omitted for regular text conversations.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("tools")
        public java.util.List<java.util.Map<String, ?>> tools;

        public static CreateChatRequestMessages build(java.util.Map<String, ?> map) throws Exception {
            CreateChatRequestMessages self = new CreateChatRequestMessages();
            return TeaModel.build(map, self);
        }

        public CreateChatRequestMessages setContents(java.util.List<CreateChatRequestMessagesContents> contents) {
            this.contents = contents;
            return this;
        }
        public java.util.List<CreateChatRequestMessagesContents> getContents() {
            return this.contents;
        }

        public CreateChatRequestMessages setMessageId(String messageId) {
            this.messageId = messageId;
            return this;
        }
        public String getMessageId() {
            return this.messageId;
        }

        public CreateChatRequestMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public CreateChatRequestMessages setTools(java.util.List<java.util.Map<String, ?>> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getTools() {
            return this.tools;
        }

    }

}
