// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListImGroupConversationMessagesResponseBody extends TeaModel {
    /**
     * <p>The business error code returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>ERR.Robject.Chat.ConversationNotFound</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The ID of the Winnexo conversation queried in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("conversationId")
    public String conversationId;

    /**
     * <p>Returned during pagination. A value of true indicates that an older page exists. You can continue to paginate even if the message array on the current page is empty.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("hasMore")
    public Boolean hasMore;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Conversation not found</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The visible message history. If no pagination parameters are passed, the complete visible history is returned. If pagination is used, the current page is returned, with entries sorted in chronological order. Even if the visible messages on the current page are empty, older data may still exist. Refer to the hasMore field to determine whether more data exists.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("messages")
    public java.util.List<ListImGroupConversationMessagesResponseBodyMessages> messages;

    /**
     * <p>Returned during pagination. Pass this value as the cursor in the next query to read the older page of the same conversation. This field is empty on the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ2IjoxLCJzZXEiOjEwMH0</p>
     */
    @NameInMap("nextCursor")
    public String nextCursor;

    /**
     * <p>The ID of the API request. Used to troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>59D96E2A-9E21-4DF2-839D-20E57B1B4F77</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListImGroupConversationMessagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListImGroupConversationMessagesResponseBody self = new ListImGroupConversationMessagesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListImGroupConversationMessagesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListImGroupConversationMessagesResponseBody setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public ListImGroupConversationMessagesResponseBody setHasMore(Boolean hasMore) {
        this.hasMore = hasMore;
        return this;
    }
    public Boolean getHasMore() {
        return this.hasMore;
    }

    public ListImGroupConversationMessagesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListImGroupConversationMessagesResponseBody setMessages(java.util.List<ListImGroupConversationMessagesResponseBodyMessages> messages) {
        this.messages = messages;
        return this;
    }
    public java.util.List<ListImGroupConversationMessagesResponseBodyMessages> getMessages() {
        return this.messages;
    }

    public ListImGroupConversationMessagesResponseBody setNextCursor(String nextCursor) {
        this.nextCursor = nextCursor;
        return this;
    }
    public String getNextCursor() {
        return this.nextCursor;
    }

    public ListImGroupConversationMessagesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListImGroupConversationMessagesResponseBodyMessagesForkSource extends TeaModel {
        /**
         * <p>Specifies whether the source object still exists and is accessible to the current caller.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("available")
        public Boolean available;

        /**
         * <p>The ID of the inheritance source object.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000002</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The title of the inheritance source object. Empty if not recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily Sales Analysis</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>The type of the inheritance source, which can be a conversation, task execution, or skill output.</p>
         * 
         * <strong>example:</strong>
         * <p>conversation</p>
         */
        @NameInMap("type")
        public String type;

        public static ListImGroupConversationMessagesResponseBodyMessagesForkSource build(java.util.Map<String, ?> map) throws Exception {
            ListImGroupConversationMessagesResponseBodyMessagesForkSource self = new ListImGroupConversationMessagesResponseBodyMessagesForkSource();
            return TeaModel.build(map, self);
        }

        public ListImGroupConversationMessagesResponseBodyMessagesForkSource setAvailable(Boolean available) {
            this.available = available;
            return this;
        }
        public Boolean getAvailable() {
            return this.available;
        }

        public ListImGroupConversationMessagesResponseBodyMessagesForkSource setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListImGroupConversationMessagesResponseBodyMessagesForkSource setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public ListImGroupConversationMessagesResponseBodyMessagesForkSource setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListImGroupConversationMessagesResponseBodyMessagesRoundUsage extends TeaModel {
        /**
         * <p>The usage statistics status. A value of pending indicates that statistics are being calculated, ready indicates that statistics are ready, and unavailable indicates that statistics are unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>ready</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The number of credits consumed in this turn, returned as a decimal string.</p>
         * 
         * <strong>example:</strong>
         * <p>1.20</p>
         */
        @NameInMap("totalCreditCost")
        public String totalCreditCost;

        /**
         * <p>The list of model identifiers used in this turn.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;standard&quot;]</p>
         */
        @NameInMap("usedModels")
        public java.util.List<String> usedModels;

        public static ListImGroupConversationMessagesResponseBodyMessagesRoundUsage build(java.util.Map<String, ?> map) throws Exception {
            ListImGroupConversationMessagesResponseBodyMessagesRoundUsage self = new ListImGroupConversationMessagesResponseBodyMessagesRoundUsage();
            return TeaModel.build(map, self);
        }

        public ListImGroupConversationMessagesResponseBodyMessagesRoundUsage setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListImGroupConversationMessagesResponseBodyMessagesRoundUsage setTotalCreditCost(String totalCreditCost) {
            this.totalCreditCost = totalCreditCost;
            return this;
        }
        public String getTotalCreditCost() {
            return this.totalCreditCost;
        }

        public ListImGroupConversationMessagesResponseBodyMessagesRoundUsage setUsedModels(java.util.List<String> usedModels) {
            this.usedModels = usedModels;
            return this;
        }
        public java.util.List<String> getUsedModels() {
            return this.usedModels;
        }

    }

    public static class ListImGroupConversationMessagesResponseBodyMessages extends TeaModel {
        /**
         * <p>The original in-site message body. For assistant messages, this may be a JSON string containing the data querying procedure, tool invocation, and final answer.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales query completed</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>Specifies whether the model conversation context was cleared after this message.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("contextCleared")
        public Boolean contextCleared;

        /**
         * <p>The segment marker for intelligent troubleshooting conversations. A value of carried_context indicates the historical context carried over from the original conversation, and diagnosis indicates the messages generated during this troubleshooting session.</p>
         * 
         * <strong>example:</strong>
         * <p>diagnosis</p>
         */
        @NameInMap("diagnosisSegment")
        public String diagnosisSegment;

        /**
         * <p>The direct source of the inherited history for the current conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;conversation&quot;,&quot;id&quot;:&quot;00000000-0000-4000-8000-000000000002&quot;,&quot;title&quot;:&quot;Daily Sales Analysis&quot;,&quot;available&quot;:true}</p>
         */
        @NameInMap("forkSource")
        public ListImGroupConversationMessagesResponseBodyMessagesForkSource forkSource;

        /**
         * <p>Specifies whether the message is a historical message copied when continuing a shared conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("fromShare")
        public Boolean fromShare;

        /**
         * <p>The message ID.</p>
         * 
         * <strong>example:</strong>
         * <p>msg_sales_reply_01</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>Specifies whether this message is the last message in the inherited history.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("isForkBoundary")
        public Boolean isForkBoundary;

        /**
         * <p>The extended information of the message. The segments and context_items fields of user messages can carry references and annotations for history display.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;segments&quot;:[],&quot;context_items&quot;:[]}</p>
         */
        @NameInMap("metadata")
        public java.util.Map<String, ?> metadata;

        /**
         * <p>The message object type.</p>
         * 
         * <strong>example:</strong>
         * <p>chat.completion</p>
         */
        @NameInMap("object")
        public String object;

        /**
         * <p>The role of the message in the conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The usage summary for the corresponding assistant turn.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;status&quot;:&quot;ready&quot;,&quot;totalCreditCost&quot;:&quot;1.20&quot;,&quot;usedModels&quot;:[&quot;standard&quot;]}</p>
         */
        @NameInMap("roundUsage")
        public ListImGroupConversationMessagesResponseBodyMessagesRoundUsage roundUsage;

        /**
         * <p>The avatar URL of the message sender. Empty if no avatar is available.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/avatars/sales-assistant.png">https://example.com/avatars/sales-assistant.png</a></p>
         */
        @NameInMap("senderAvatar")
        public String senderAvatar;

        /**
         * <p>The identifier of the message sender.</p>
         * 
         * <strong>example:</strong>
         * <p>sales-assistant</p>
         */
        @NameInMap("senderId")
        public String senderId;

        /**
         * <p>The display name of the message sender.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales Assistant</p>
         */
        @NameInMap("senderName")
        public String senderName;

        /**
         * <p>The sender type. A value of user indicates a user, assistant indicates an assistant, system indicates the system, and unknown indicates an unknown sender.</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("senderType")
        public String senderType;

        /**
         * <p>The display name of the user who shared the conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales Analyst</p>
         */
        @NameInMap("shareUserName")
        public String shareUserName;

        /**
         * <p>The processing status of the message. A value of completed indicates that the message has been processed.</p>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The trace ID of the message processing pipeline. Empty if not recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>exampleTraceId</p>
         */
        @NameInMap("traceId")
        public String traceId;

        /**
         * <p>The update time of the message. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795670400</p>
         */
        @NameInMap("updateAt")
        public Long updateAt;

        /**
         * <p>The feedback type of the current user on the message. A value of LIKE indicates a thumbs-up, DISLIKE indicates a thumbs-down, and CANCEL indicates canceled feedback.</p>
         * 
         * <strong>example:</strong>
         * <p>LIKE</p>
         */
        @NameInMap("userFeedback")
        public String userFeedback;

        public static ListImGroupConversationMessagesResponseBodyMessages build(java.util.Map<String, ?> map) throws Exception {
            ListImGroupConversationMessagesResponseBodyMessages self = new ListImGroupConversationMessagesResponseBodyMessages();
            return TeaModel.build(map, self);
        }

        public ListImGroupConversationMessagesResponseBodyMessages setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setContextCleared(Boolean contextCleared) {
            this.contextCleared = contextCleared;
            return this;
        }
        public Boolean getContextCleared() {
            return this.contextCleared;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setDiagnosisSegment(String diagnosisSegment) {
            this.diagnosisSegment = diagnosisSegment;
            return this;
        }
        public String getDiagnosisSegment() {
            return this.diagnosisSegment;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setForkSource(ListImGroupConversationMessagesResponseBodyMessagesForkSource forkSource) {
            this.forkSource = forkSource;
            return this;
        }
        public ListImGroupConversationMessagesResponseBodyMessagesForkSource getForkSource() {
            return this.forkSource;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setFromShare(Boolean fromShare) {
            this.fromShare = fromShare;
            return this;
        }
        public Boolean getFromShare() {
            return this.fromShare;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setIsForkBoundary(Boolean isForkBoundary) {
            this.isForkBoundary = isForkBoundary;
            return this;
        }
        public Boolean getIsForkBoundary() {
            return this.isForkBoundary;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setMetadata(java.util.Map<String, ?> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.Map<String, ?> getMetadata() {
            return this.metadata;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setObject(String object) {
            this.object = object;
            return this;
        }
        public String getObject() {
            return this.object;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setRoundUsage(ListImGroupConversationMessagesResponseBodyMessagesRoundUsage roundUsage) {
            this.roundUsage = roundUsage;
            return this;
        }
        public ListImGroupConversationMessagesResponseBodyMessagesRoundUsage getRoundUsage() {
            return this.roundUsage;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setSenderAvatar(String senderAvatar) {
            this.senderAvatar = senderAvatar;
            return this;
        }
        public String getSenderAvatar() {
            return this.senderAvatar;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setSenderId(String senderId) {
            this.senderId = senderId;
            return this;
        }
        public String getSenderId() {
            return this.senderId;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setSenderName(String senderName) {
            this.senderName = senderName;
            return this;
        }
        public String getSenderName() {
            return this.senderName;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setSenderType(String senderType) {
            this.senderType = senderType;
            return this;
        }
        public String getSenderType() {
            return this.senderType;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setShareUserName(String shareUserName) {
            this.shareUserName = shareUserName;
            return this;
        }
        public String getShareUserName() {
            return this.shareUserName;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setTraceId(String traceId) {
            this.traceId = traceId;
            return this;
        }
        public String getTraceId() {
            return this.traceId;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setUpdateAt(Long updateAt) {
            this.updateAt = updateAt;
            return this;
        }
        public Long getUpdateAt() {
            return this.updateAt;
        }

        public ListImGroupConversationMessagesResponseBodyMessages setUserFeedback(String userFeedback) {
            this.userFeedback = userFeedback;
            return this;
        }
        public String getUserFeedback() {
            return this.userFeedback;
        }

    }

}
