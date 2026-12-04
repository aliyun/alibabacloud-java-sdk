// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListImGroupConversationMessagesResponseBody extends TeaModel {
    /**
     * <p>调用失败时返回的业务错误码。</p>
     * 
     * <strong>example:</strong>
     * <p>ERR.Robject.Chat.ConversationNotFound</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>本次查询的 Winnexo 会话 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("conversationId")
    public String conversationId;

    /**
     * <p>分页时返回。true 表示还有更早一页，即使当前页消息数组为空也可继续翻页。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("hasMore")
    public Boolean hasMore;

    /**
     * <p>调用失败时返回的错误说明。</p>
     * 
     * <strong>example:</strong>
     * <p>对话未找到</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>不传分页参数时返回完整可见历史。分页时返回当前页，页内按时间线正序排列。当页可见消息为空时仍可能有更早的数据，请以 hasMore 为准。</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("messages")
    public java.util.List<ListImGroupConversationMessagesResponseBodyMessages> messages;

    /**
     * <p>分页时返回。将该值作为下一次查询的 cursor，以读取同一会话更早一页。最后一页为空。</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ2IjoxLCJzZXEiOjEwMH0</p>
     */
    @NameInMap("nextCursor")
    public String nextCursor;

    /**
     * <p>本次 API 请求的标识，用于排查调用问题。</p>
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
         * <p>来源对象是否仍存在且可被当前调用方访问。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("available")
        public Boolean available;

        /**
         * <p>继承来源对象的 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000002</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>继承来源对象的标题。未记录时为空。</p>
         * 
         * <strong>example:</strong>
         * <p>每日销售分析</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>继承来源类型，可为会话、任务执行或技能输出。</p>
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
         * <p>用量统计状态。pending 表示统计中，ready 表示已就绪，unavailable 表示不可用。</p>
         * 
         * <strong>example:</strong>
         * <p>ready</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>本轮消耗的 Credit 数量，以十进制字符串返回。</p>
         * 
         * <strong>example:</strong>
         * <p>1.20</p>
         */
        @NameInMap("totalCreditCost")
        public String totalCreditCost;

        /**
         * <p>本轮使用的模型标识列表。</p>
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
         * <p>站内原始消息正文。助手消息可能是包含问数过程、工具调用和最终回答的 JSON 字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>已完成销售额查询。</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>是否在此消息之后清空过模型会话上下文。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("contextCleared")
        public Boolean contextCleared;

        /**
         * <p>智能排查会话的分段标记。carried_context 表示从原会话带入的历史上下文，diagnosis 表示本次排查产生的消息。</p>
         * 
         * <strong>example:</strong>
         * <p>diagnosis</p>
         */
        @NameInMap("diagnosisSegment")
        public String diagnosisSegment;

        /**
         * <p>当前会话继承历史的直接来源。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;conversation&quot;,&quot;id&quot;:&quot;00000000-0000-4000-8000-000000000002&quot;,&quot;title&quot;:&quot;每日销售分析&quot;,&quot;available&quot;:true}</p>
         */
        @NameInMap("forkSource")
        public ListImGroupConversationMessagesResponseBodyMessagesForkSource forkSource;

        /**
         * <p>是否为分享续聊时复制的历史消息。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("fromShare")
        public Boolean fromShare;

        /**
         * <p>消息 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>msg_sales_reply_01</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>此消息是否为继承历史中的最后一条消息。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("isForkBoundary")
        public Boolean isForkBoundary;

        /**
         * <p>消息扩展信息。用户消息的 segments 和 context_items 可携带用于历史回显的引用与批注。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;segments&quot;:[],&quot;context_items&quot;:[]}</p>
         */
        @NameInMap("metadata")
        public java.util.Map<String, ?> metadata;

        /**
         * <p>消息对象类型。</p>
         * 
         * <strong>example:</strong>
         * <p>chat.completion</p>
         */
        @NameInMap("object")
        public String object;

        /**
         * <p>消息在会话中的角色。</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>对应助手轮次的用量摘要。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;status&quot;:&quot;ready&quot;,&quot;totalCreditCost&quot;:&quot;1.20&quot;,&quot;usedModels&quot;:[&quot;standard&quot;]}</p>
         */
        @NameInMap("roundUsage")
        public ListImGroupConversationMessagesResponseBodyMessagesRoundUsage roundUsage;

        /**
         * <p>消息发送者的头像地址。没有头像时为空。</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/avatars/sales-assistant.png">https://example.com/avatars/sales-assistant.png</a></p>
         */
        @NameInMap("senderAvatar")
        public String senderAvatar;

        /**
         * <p>消息发送者的标识。</p>
         * 
         * <strong>example:</strong>
         * <p>sales-assistant</p>
         */
        @NameInMap("senderId")
        public String senderId;

        /**
         * <p>消息发送者的展示名。</p>
         * 
         * <strong>example:</strong>
         * <p>销售助手</p>
         */
        @NameInMap("senderName")
        public String senderName;

        /**
         * <p>发送者类别。user 表示用户，assistant 表示助手，system 表示系统，unknown 表示未知。</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("senderType")
        public String senderType;

        /**
         * <p>分享来源用户的展示名。</p>
         * 
         * <strong>example:</strong>
         * <p>销售分析员</p>
         */
        @NameInMap("shareUserName")
        public String shareUserName;

        /**
         * <p>消息处理状态。completed 表示消息已处理完成。</p>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>消息处理链路的追踪 ID。未记录时为空。</p>
         * 
         * <strong>example:</strong>
         * <p>exampleTraceId</p>
         */
        @NameInMap("traceId")
        public String traceId;

        /**
         * <p>消息更新时间，使用 Unix 时间戳，单位为秒。</p>
         * 
         * <strong>example:</strong>
         * <p>1795670400</p>
         */
        @NameInMap("updateAt")
        public Long updateAt;

        /**
         * <p>当前用户对消息的反馈类型。LIKE 表示点赞，DISLIKE 表示点踩，CANCEL 表示取消反馈。</p>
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
