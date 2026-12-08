// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetMessagesResponseBody extends TeaModel {
    /**
     * <p>The query results.</p>
     */
    @NameInMap("Data")
    public java.util.List<GetMessagesResponseBodyData> data;

    /**
     * <p>Indicates whether there is a next page.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("HasMore")
    public Boolean hasMore;

    /**
     * <p>The maximum number of query results.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Limit")
    public Long limit;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>FE9C65D7-930F-57A5-A207-8C396329****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetMessagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMessagesResponseBody self = new GetMessagesResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMessagesResponseBody setData(java.util.List<GetMessagesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<GetMessagesResponseBodyData> getData() {
        return this.data;
    }

    public GetMessagesResponseBody setHasMore(Boolean hasMore) {
        this.hasMore = hasMore;
        return this;
    }
    public Boolean getHasMore() {
        return this.hasMore;
    }

    public GetMessagesResponseBody setLimit(Long limit) {
        this.limit = limit;
        return this;
    }
    public Long getLimit() {
        return this.limit;
    }

    public GetMessagesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMessagesResponseBodyDataEvents extends TeaModel {
        /**
         * <p>The tool invocation approval status.</p>
         * 
         * <strong>example:</strong>
         * <p>pending</p>
         */
        @NameInMap("ApprovalStatus")
        public String approvalStatus;

        /**
         * <p>The tool invocation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>call-example</p>
         */
        @NameInMap("CallId")
        public String callId;

        /**
         * <p>The conversation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>conversation-example</p>
         */
        @NameInMap("ConversationId")
        public String conversationId;

        /**
         * <p>The tool invocation description.</p>
         * 
         * <strong>example:</strong>
         * <p>Search ContextDB records</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The message ID.</p>
         * 
         * <strong>example:</strong>
         * <p>message-example</p>
         */
        @NameInMap("MessageId")
        public String messageId;

        /**
         * <p>The tool approval round ID.</p>
         * 
         * <strong>example:</strong>
         * <p>round-example</p>
         */
        @NameInMap("RoundId")
        public String roundId;

        /**
         * <p>The tool invocation parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;query&quot;: &quot;实例磁盘使用率&quot;}</p>
         */
        @NameInMap("ToolArguments")
        public java.util.Map<String, ?> toolArguments;

        /**
         * <p>The tool name.</p>
         * 
         * <strong>example:</strong>
         * <p>contextdb.search</p>
         */
        @NameInMap("ToolName")
        public String toolName;

        /**
         * <p>The content carried by the event. The content varies based on the event type.</p>
         * 
         * <strong>example:</strong>
         * <p>The user asks about the storage expansion method for instance pgm-example12345678 (PostgreSQL, cn-hangzhou). First retrieve relevant documents, then query the instance configuration.</p>
         * <p>The current session is in read-only mode, providing only operation instructions without executing changes</p>
         */
        @NameInMap("answer")
        public String answer;

        /**
         * <p>The event type. For example, thinking indicates a thinking event.</p>
         * 
         * <strong>example:</strong>
         * <p>thinking</p>
         */
        @NameInMap("event")
        public String event;

        public static GetMessagesResponseBodyDataEvents build(java.util.Map<String, ?> map) throws Exception {
            GetMessagesResponseBodyDataEvents self = new GetMessagesResponseBodyDataEvents();
            return TeaModel.build(map, self);
        }

        public GetMessagesResponseBodyDataEvents setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetMessagesResponseBodyDataEvents setCallId(String callId) {
            this.callId = callId;
            return this;
        }
        public String getCallId() {
            return this.callId;
        }

        public GetMessagesResponseBodyDataEvents setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public GetMessagesResponseBodyDataEvents setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetMessagesResponseBodyDataEvents setMessageId(String messageId) {
            this.messageId = messageId;
            return this;
        }
        public String getMessageId() {
            return this.messageId;
        }

        public GetMessagesResponseBodyDataEvents setRoundId(String roundId) {
            this.roundId = roundId;
            return this;
        }
        public String getRoundId() {
            return this.roundId;
        }

        public GetMessagesResponseBodyDataEvents setToolArguments(java.util.Map<String, ?> toolArguments) {
            this.toolArguments = toolArguments;
            return this;
        }
        public java.util.Map<String, ?> getToolArguments() {
            return this.toolArguments;
        }

        public GetMessagesResponseBodyDataEvents setToolName(String toolName) {
            this.toolName = toolName;
            return this;
        }
        public String getToolName() {
            return this.toolName;
        }

        public GetMessagesResponseBodyDataEvents setAnswer(String answer) {
            this.answer = answer;
            return this;
        }
        public String getAnswer() {
            return this.answer;
        }

        public GetMessagesResponseBodyDataEvents setEvent(String event) {
            this.event = event;
            return this;
        }
        public String getEvent() {
            return this.event;
        }

    }

    public static class GetMessagesResponseBodyDataMessageFiles extends TeaModel {
        /**
         * <p>The ID of the message attachment record.</p>
         * 
         * <strong>example:</strong>
         * <p>ac6bff58-75b7-43b2-8149-7dcc1c57cf11</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The link used to preview the attachment.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/3493759g.png?x-oss-date=20260102T030405Z&x-oss-expires=723&x-oss-signature-version=OSS4********A256&x-oss-credential=PC******zb&x-oss-signature=">https://example.com/3493759g.png?x-oss-date=20260102T030405Z&amp;x-oss-expires=723&amp;x-oss-signature-version=OSS4********A256&amp;x-oss-credential=PC******zb&amp;x-oss-signature=</a></p>
         */
        @NameInMap("PreviewUrl")
        public String previewUrl;

        /**
         * <p>The attachment type. For example, image indicates an image.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The uploaded file ID.</p>
         * 
         * <strong>example:</strong>
         * <p>file-example</p>
         */
        @NameInMap("UploadFileId")
        public String uploadFileId;

        public static GetMessagesResponseBodyDataMessageFiles build(java.util.Map<String, ?> map) throws Exception {
            GetMessagesResponseBodyDataMessageFiles self = new GetMessagesResponseBodyDataMessageFiles();
            return TeaModel.build(map, self);
        }

        public GetMessagesResponseBodyDataMessageFiles setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetMessagesResponseBodyDataMessageFiles setPreviewUrl(String previewUrl) {
            this.previewUrl = previewUrl;
            return this;
        }
        public String getPreviewUrl() {
            return this.previewUrl;
        }

        public GetMessagesResponseBodyDataMessageFiles setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetMessagesResponseBodyDataMessageFiles setUploadFileId(String uploadFileId) {
            this.uploadFileId = uploadFileId;
            return this;
        }
        public String getUploadFileId() {
            return this.uploadFileId;
        }

    }

    public static class GetMessagesResponseBodyData extends TeaModel {
        /**
         * <p>The reply.</p>
         * 
         * <strong>example:</strong>
         * <p>The disk usage of instance rm-bp14as9914vd3**** is 23%, so no expansion is required at this time. If you need to view the detailed configuration or performance monitoring of a specific instance, or perform other operations, let me know</p>
         */
        @NameInMap("Answer")
        public String answer;

        /**
         * <p>The conversation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9cbbe885-b240-4803-9d15-6781a3fd****</p>
         */
        @NameInMap("ConversationId")
        public String conversationId;

        /**
         * <p>The time when the message was created. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1763986004</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>The list of events.</p>
         */
        @NameInMap("Events")
        public java.util.List<GetMessagesResponseBodyDataEvents> events;

        /**
         * <p>The feedback.</p>
         * 
         * <strong>example:</strong>
         * <p>like</p>
         */
        @NameInMap("Feedback")
        public String feedback;

        /**
         * <p>The time when the message generation was completed. The value is a UNIX timestamp in seconds. This field is empty if the generation is not complete.</p>
         * 
         * <strong>example:</strong>
         * <p>1767323076</p>
         */
        @NameInMap("GenerationFinishedAt")
        public String generationFinishedAt;

        /**
         * <p>The time when the message started to be generated. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1767323045</p>
         */
        @NameInMap("GenerationStartedAt")
        public String generationStartedAt;

        /**
         * <p>The message generation status. For example, completed indicates that the generation is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
         */
        @NameInMap("GenerationStatus")
        public String generationStatus;

        /**
         * <p>The message ID.</p>
         * 
         * <strong>example:</strong>
         * <p>84dc9f9b-424a-404d-9c36-35e9d000****</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The ID of the last sent streaming event. You can use this ID to identify the output progress.</p>
         * 
         * <strong>example:</strong>
         * <p>5561345587003-4</p>
         */
        @NameInMap("LastSentEntryId")
        public String lastSentEntryId;

        /**
         * <p>The list of attachments associated with this message.</p>
         */
        @NameInMap("MessageFiles")
        public java.util.List<GetMessagesResponseBodyDataMessageFiles> messageFiles;

        /**
         * <p>The query statement.</p>
         * 
         * <strong>example:</strong>
         * <p>What is the disk usage of instance rm-bp14as9914vd3****, and does it need to be expanded?</p>
         */
        @NameInMap("Query")
        public String query;

        /**
         * <p>The retrieved resources.</p>
         */
        @NameInMap("RetrieverResources")
        public java.util.List<?> retrieverResources;

        /**
         * <p>The streaming output ID used during message generation. This field can be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>xa:stream:msg:7f4a9b2c-63de-4e81-9a27-5cb8d103e6f2</p>
         */
        @NameInMap("StreamKey")
        public String streamKey;

        public static GetMessagesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMessagesResponseBodyData self = new GetMessagesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMessagesResponseBodyData setAnswer(String answer) {
            this.answer = answer;
            return this;
        }
        public String getAnswer() {
            return this.answer;
        }

        public GetMessagesResponseBodyData setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public GetMessagesResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetMessagesResponseBodyData setEvents(java.util.List<GetMessagesResponseBodyDataEvents> events) {
            this.events = events;
            return this;
        }
        public java.util.List<GetMessagesResponseBodyDataEvents> getEvents() {
            return this.events;
        }

        public GetMessagesResponseBodyData setFeedback(String feedback) {
            this.feedback = feedback;
            return this;
        }
        public String getFeedback() {
            return this.feedback;
        }

        public GetMessagesResponseBodyData setGenerationFinishedAt(String generationFinishedAt) {
            this.generationFinishedAt = generationFinishedAt;
            return this;
        }
        public String getGenerationFinishedAt() {
            return this.generationFinishedAt;
        }

        public GetMessagesResponseBodyData setGenerationStartedAt(String generationStartedAt) {
            this.generationStartedAt = generationStartedAt;
            return this;
        }
        public String getGenerationStartedAt() {
            return this.generationStartedAt;
        }

        public GetMessagesResponseBodyData setGenerationStatus(String generationStatus) {
            this.generationStatus = generationStatus;
            return this;
        }
        public String getGenerationStatus() {
            return this.generationStatus;
        }

        public GetMessagesResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetMessagesResponseBodyData setLastSentEntryId(String lastSentEntryId) {
            this.lastSentEntryId = lastSentEntryId;
            return this;
        }
        public String getLastSentEntryId() {
            return this.lastSentEntryId;
        }

        public GetMessagesResponseBodyData setMessageFiles(java.util.List<GetMessagesResponseBodyDataMessageFiles> messageFiles) {
            this.messageFiles = messageFiles;
            return this;
        }
        public java.util.List<GetMessagesResponseBodyDataMessageFiles> getMessageFiles() {
            return this.messageFiles;
        }

        public GetMessagesResponseBodyData setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        public GetMessagesResponseBodyData setRetrieverResources(java.util.List<?> retrieverResources) {
            this.retrieverResources = retrieverResources;
            return this;
        }
        public java.util.List<?> getRetrieverResources() {
            return this.retrieverResources;
        }

        public GetMessagesResponseBodyData setStreamKey(String streamKey) {
            this.streamKey = streamKey;
            return this;
        }
        public String getStreamKey() {
            return this.streamKey;
        }

    }

}
