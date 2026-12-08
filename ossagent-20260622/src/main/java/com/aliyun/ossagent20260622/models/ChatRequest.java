// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ossagent20260622.models;

import com.aliyun.tea.*;

public class ChatRequest extends TeaModel {
    /**
     * <p>The messages.</p>
     */
    @NameInMap("messages")
    public java.util.List<ChatRequestMessages> messages;

    /**
     * <p>The ID of the Q&amp;A session.</p>
     * 
     * <strong>example:</strong>
     * <p>UUID</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    /**
     * <p>The name of the dedicated environment for the agent.</p>
     * 
     * <strong>example:</strong>
     * <p>poc</p>
     */
    @NameInMap("env")
    public String env;

    public static ChatRequest build(java.util.Map<String, ?> map) throws Exception {
        ChatRequest self = new ChatRequest();
        return TeaModel.build(map, self);
    }

    public ChatRequest setMessages(java.util.List<ChatRequestMessages> messages) {
        this.messages = messages;
        return this;
    }
    public java.util.List<ChatRequestMessages> getMessages() {
        return this.messages;
    }

    public ChatRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public ChatRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public static class ChatRequestMessages extends TeaModel {
        /**
         * <p>The text content of the conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>Hello</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The role of the message.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("role")
        public String role;

        public static ChatRequestMessages build(java.util.Map<String, ?> map) throws Exception {
            ChatRequestMessages self = new ChatRequestMessages();
            return TeaModel.build(map, self);
        }

        public ChatRequestMessages setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public ChatRequestMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

    }

}
