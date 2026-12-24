// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateAppChatRequest extends TeaModel {
    /**
     * <p>The bot ID.</p>
     * 
     * <strong>example:</strong>
     * <p>Zero2</p>
     */
    @NameInMap("BotId")
    public String botId;

    /**
     * <p>The chat ID passed in to resume a conversation after execution is interrupted.</p>
     * 
     * <strong>example:</strong>
     * <p>3b465fe1-6f06-4899-af9f-d43d9338df25</p>
     */
    @NameInMap("ChatId")
    public String chatId;

    /**
     * <p>The conversation ID. This parameter is required from the second round onward in multi-turn conversation scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>593fe1a2-d0b4-4fde-a2b0-78ad6a438d41</p>
     */
    @NameInMap("ConversationId")
    public String conversationId;

    /**
     * <p>The list of conversation messages in JSON array format.</p>
     * 
     * <strong>example:</strong>
     * <p>[\r\n  {\r\n    &quot;role&quot;: &quot;user&quot;,\r\n    &quot;content&quot;: &quot;Prove that there are only five platonic solids, namely the tetrahedron, octahedron, icosahedron, cube, and dodecahedron.&quot;\r\n  }\r\n]</p>
     */
    @NameInMap("Messages")
    public String messages;

    /**
     * <p>The JSON object string for the article writing source. Only Wxz3Article supports knowledgeBaseId, projectId, and siteId, which must be consistent with the source in the user message.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;knowledgeBaseId&quot;:&quot;bkb_0123456789abcdef0123456789abcdef&quot;}</p>
     */
    @NameInMap("MetaData")
    public String metaData;

    /**
     * <p>The site ID.</p>
     * 
     * <strong>example:</strong>
     * <p>857240041851344</p>
     */
    @NameInMap("SiteId")
    public String siteId;

    public static CreateAppChatRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAppChatRequest self = new CreateAppChatRequest();
        return TeaModel.build(map, self);
    }

    public CreateAppChatRequest setBotId(String botId) {
        this.botId = botId;
        return this;
    }
    public String getBotId() {
        return this.botId;
    }

    public CreateAppChatRequest setChatId(String chatId) {
        this.chatId = chatId;
        return this;
    }
    public String getChatId() {
        return this.chatId;
    }

    public CreateAppChatRequest setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public CreateAppChatRequest setMessages(String messages) {
        this.messages = messages;
        return this;
    }
    public String getMessages() {
        return this.messages;
    }

    public CreateAppChatRequest setMetaData(String metaData) {
        this.metaData = metaData;
        return this;
    }
    public String getMetaData() {
        return this.metaData;
    }

    public CreateAppChatRequest setSiteId(String siteId) {
        this.siteId = siteId;
        return this;
    }
    public String getSiteId() {
        return this.siteId;
    }

}
