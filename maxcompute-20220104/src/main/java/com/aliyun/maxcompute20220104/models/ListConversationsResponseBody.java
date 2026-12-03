// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListConversationsResponseBody extends TeaModel {
    /**
     * <p>The session list and pagination information.</p>
     */
    @NameInMap("data")
    public ListConversationsResponseBodyData data;

    /**
     * <p>The error code. This field is not returned if the call is successful. If the call fails, a specific error code is returned to help identify the cause of the error.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameter</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This field is not returned if the call is successful. If the call fails, a human-readable error description is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The business status code. This field is not returned if the call is successful. If the call fails, the corresponding HTTP error code is returned, such as 400, 403, 404, or 500.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID, which uniquely identifies the request. You can use this ID for troubleshooting and log correlation.</p>
     * 
     * <strong>example:</strong>
     * <p>A3F5B7C9-1D2E-4F6A-8B9C-0D1E2F3A4B5C</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListConversationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListConversationsResponseBody self = new ListConversationsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListConversationsResponseBody setData(ListConversationsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListConversationsResponseBodyData getData() {
        return this.data;
    }

    public ListConversationsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListConversationsResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListConversationsResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListConversationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListConversationsResponseBodyDataConversationsMetadata extends TeaModel {
        /**
         * <p>The name of the MaxCompute project associated with the session.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        public static ListConversationsResponseBodyDataConversationsMetadata build(java.util.Map<String, ?> map) throws Exception {
            ListConversationsResponseBodyDataConversationsMetadata self = new ListConversationsResponseBodyDataConversationsMetadata();
            return TeaModel.build(map, self);
        }

        public ListConversationsResponseBodyDataConversationsMetadata setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

    }

    public static class ListConversationsResponseBodyDataConversations extends TeaModel {
        /**
         * <p>The agent type to which the session belongs. Valid values: MaxAgent (MaxCompute intelligent assistant) and DataAgent (data analytics agent).</p>
         * 
         * <strong>example:</strong>
         * <p>DataAgent</p>
         */
        @NameInMap("agentType")
        public String agentType;

        /**
         * <p>The session ID. You can use this ID to query message history and artifacts, or to initiate a conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
         */
        @NameInMap("conversationId")
        public String conversationId;

        /**
         * <p>The time when the session was created. The time is displayed in UTC and follows the RFC 3339 format, such as 2026-08-27T08:53:38.000Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-27T08:53:38.000Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The preview text of the most recent message.</p>
         * 
         * <strong>example:</strong>
         * <p>The sales trend analysis for the last 30 days is complete</p>
         */
        @NameInMap("lastMessagePreview")
        public String lastMessagePreview;

        /**
         * <p>The total number of messages in the session.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("messageCount")
        public Integer messageCount;

        /**
         * <p>The session metadata.</p>
         */
        @NameInMap("metadata")
        public ListConversationsResponseBodyDataConversationsMetadata metadata;

        /**
         * <p>The session status. Valid values: active (active) and archived (archived).</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The session title.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales trend analysis for the last 30 days</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>The time when the session was last updated. The time is displayed in UTC and follows the RFC 3339 format, such as 2026-08-27T08:53:38.000Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-27T08:53:38.000Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static ListConversationsResponseBodyDataConversations build(java.util.Map<String, ?> map) throws Exception {
            ListConversationsResponseBodyDataConversations self = new ListConversationsResponseBodyDataConversations();
            return TeaModel.build(map, self);
        }

        public ListConversationsResponseBodyDataConversations setAgentType(String agentType) {
            this.agentType = agentType;
            return this;
        }
        public String getAgentType() {
            return this.agentType;
        }

        public ListConversationsResponseBodyDataConversations setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public ListConversationsResponseBodyDataConversations setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListConversationsResponseBodyDataConversations setLastMessagePreview(String lastMessagePreview) {
            this.lastMessagePreview = lastMessagePreview;
            return this;
        }
        public String getLastMessagePreview() {
            return this.lastMessagePreview;
        }

        public ListConversationsResponseBodyDataConversations setMessageCount(Integer messageCount) {
            this.messageCount = messageCount;
            return this;
        }
        public Integer getMessageCount() {
            return this.messageCount;
        }

        public ListConversationsResponseBodyDataConversations setMetadata(ListConversationsResponseBodyDataConversationsMetadata metadata) {
            this.metadata = metadata;
            return this;
        }
        public ListConversationsResponseBodyDataConversationsMetadata getMetadata() {
            return this.metadata;
        }

        public ListConversationsResponseBodyDataConversations setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListConversationsResponseBodyDataConversations setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public ListConversationsResponseBodyDataConversations setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class ListConversationsResponseBodyData extends TeaModel {
        /**
         * <p>The list of sessions.</p>
         */
        @NameInMap("conversations")
        public java.util.List<ListConversationsResponseBodyDataConversations> conversations;

        /**
         * <p>The maximum number of entries returned in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("maxResults")
        public Integer maxResults;

        /**
         * <p>The pagination token for the next page. An empty string indicates that no more data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjIwfQ==</p>
         */
        @NameInMap("nextToken")
        public String nextToken;

        public static ListConversationsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListConversationsResponseBodyData self = new ListConversationsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListConversationsResponseBodyData setConversations(java.util.List<ListConversationsResponseBodyDataConversations> conversations) {
            this.conversations = conversations;
            return this;
        }
        public java.util.List<ListConversationsResponseBodyDataConversations> getConversations() {
            return this.conversations;
        }

        public ListConversationsResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListConversationsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
