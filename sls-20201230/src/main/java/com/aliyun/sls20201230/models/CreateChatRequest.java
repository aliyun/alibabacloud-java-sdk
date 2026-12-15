// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateChatRequest extends TeaModel {
    /**
     * <p>The action type of the current request. Valid values:</p>
     * <ul>
     * <li>create (default): Initiates a new round of conversation.</li>
     * <li>reconnect: Reconnects to an unfinished conversation in the current thread to continue receiving the output.</li>
     * <li>stop: Terminates the ongoing reply generation.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>create</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The list of messages carried in the current request. When initiating a new conversation, a message with the role set to user is typically passed. This parameter is optional when the action is reconnect or stop.</p>
     */
    @NameInMap("messages")
    public java.util.List<CreateChatRequestMessages> messages;

    /**
     * <p>The name of the DataAgent, which specifies the agent for the current session. The agent must be created under the current account and you must have the permissions to access it.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my-agent</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The session thread ID, which identifies a continuous conversation context. Multiple rounds of Q&amp;A within the same thread share the context. You must first call CreateThread to obtain this ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-tiirv9-irwdoal8t4rm</p>
     */
    @NameInMap("threadId")
    public String threadId;

    /**
     * <p>The session variables in key-value pairs, which are used to pass context parameters for the current session to the agent, such as workspace, region, project, language, timeZone, startTime, and endTime. Unnecessary keys can be omitted.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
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
         * <p>The content type. Set this parameter to text for text content.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The content value. When the type is text, this parameter specifies the question text sent to the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Count the top 10 URLs with the highest request volume in the nginx-access-log over the last hour</p>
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
         * <p>The list of message contents. A single message can carry multiple content segments.</p>
         */
        @NameInMap("contents")
        public java.util.List<CreateChatRequestMessagesContents> contents;

        /**
         * <p>The message ID, which is generated by the caller to identify the message in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-0001</p>
         */
        @NameInMap("messageId")
        public String messageId;

        /**
         * <p>The sender of the message. Set this parameter to user for user questions.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The list of tool interaction results. When the agent requires you to confirm or supplement input on the client side through an interactive event, backfill the corresponding interaction results in the next request.</p>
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
