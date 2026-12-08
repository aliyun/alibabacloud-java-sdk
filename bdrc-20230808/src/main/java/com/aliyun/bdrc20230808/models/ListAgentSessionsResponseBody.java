// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class ListAgentSessionsResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public ListAgentSessionsResponseBodyData data;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAgentSessionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAgentSessionsResponseBody self = new ListAgentSessionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAgentSessionsResponseBody setData(ListAgentSessionsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAgentSessionsResponseBodyData getData() {
        return this.data;
    }

    public ListAgentSessionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAgentSessionsResponseBodyDataContent extends TeaModel {
        /**
         * <p>The time when the session was archived, in epoch seconds. A value of 0 indicates that the session is not archived.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ArchivedTime")
        public Long archivedTime;

        /**
         * <p>The time when the session was created.</p>
         * 
         * <strong>example:</strong>
         * <p>1764835200</p>
         */
        @NameInMap("CreatedTime")
        public Long createdTime;

        /**
         * <p>The time when the last user message was sent, in epoch seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1764835200</p>
         */
        @NameInMap("LastMessageTime")
        public Long lastMessageTime;

        /**
         * <p>The session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sess_00***i62s</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>The session title.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS file *** inquiry</p>
         */
        @NameInMap("Title")
        public String title;

        public static ListAgentSessionsResponseBodyDataContent build(java.util.Map<String, ?> map) throws Exception {
            ListAgentSessionsResponseBodyDataContent self = new ListAgentSessionsResponseBodyDataContent();
            return TeaModel.build(map, self);
        }

        public ListAgentSessionsResponseBodyDataContent setArchivedTime(Long archivedTime) {
            this.archivedTime = archivedTime;
            return this;
        }
        public Long getArchivedTime() {
            return this.archivedTime;
        }

        public ListAgentSessionsResponseBodyDataContent setCreatedTime(Long createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public Long getCreatedTime() {
            return this.createdTime;
        }

        public ListAgentSessionsResponseBodyDataContent setLastMessageTime(Long lastMessageTime) {
            this.lastMessageTime = lastMessageTime;
            return this;
        }
        public Long getLastMessageTime() {
            return this.lastMessageTime;
        }

        public ListAgentSessionsResponseBodyDataContent setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public ListAgentSessionsResponseBodyDataContent setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class ListAgentSessionsResponseBodyData extends TeaModel {
        /**
         * <p>The response content.</p>
         */
        @NameInMap("Content")
        public java.util.List<ListAgentSessionsResponseBodyDataContent> content;

        /**
         * <p>The maximum number of results requested.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>aWQjREVTQyMxMCMx</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        /**
         * <p>The total number of sessions.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListAgentSessionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAgentSessionsResponseBodyData self = new ListAgentSessionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAgentSessionsResponseBodyData setContent(java.util.List<ListAgentSessionsResponseBodyDataContent> content) {
            this.content = content;
            return this;
        }
        public java.util.List<ListAgentSessionsResponseBodyDataContent> getContent() {
            return this.content;
        }

        public ListAgentSessionsResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListAgentSessionsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListAgentSessionsResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
