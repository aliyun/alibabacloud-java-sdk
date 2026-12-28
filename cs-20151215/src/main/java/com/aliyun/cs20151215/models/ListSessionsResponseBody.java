// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class ListSessionsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of sessions to return per page for this query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("max_results")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. An empty value indicates that no more pages are available.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpZCI6MTAwfQ==</p>
     */
    @NameInMap("next_token")
    public String nextToken;

    /**
     * <p>The list of sessions on the current page. An empty array is returned if no matching sessions are found.</p>
     */
    @NameInMap("sessions")
    public java.util.List<ListSessionsResponseBodySessions> sessions;

    /**
     * <p>The total number of sessions that match the filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>32</p>
     */
    @NameInMap("total_count")
    public Integer totalCount;

    public static ListSessionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSessionsResponseBody self = new ListSessionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSessionsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSessionsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSessionsResponseBody setSessions(java.util.List<ListSessionsResponseBodySessions> sessions) {
        this.sessions = sessions;
        return this;
    }
    public java.util.List<ListSessionsResponseBodySessions> getSessions() {
        return this.sessions;
    }

    public ListSessionsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListSessionsResponseBodySessions extends TeaModel {
        /**
         * <p>The session summary. The content varies based on the session source and may be empty if no summary is generated.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;title&quot;:&quot;Query cluster status&quot;}</p>
         */
        @NameInMap("abstract")
        public java.util.Map<String, ?> _abstract;

        /**
         * <p>The ID of the cluster associated with the session. This field may not be returned if the session is not associated with a cluster or if the cluster information cannot be obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>c0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("cluster_id")
        public String clusterId;

        /**
         * <p>The session context. The specific content varies based on the session scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cluster_id&quot;:&quot;c0123456789abcdef0123456789abcdef&quot;}</p>
         */
        @NameInMap("context")
        public java.util.Map<String, ?> context;

        /**
         * <p>The time when the session was created. The time follows the RFC 3339 standard and is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-22T08:00:00Z</p>
         */
        @NameInMap("create_time")
        public String createTime;

        /**
         * <p>The session mode. agent indicates the agent mode, and chat indicates the conversation mode.</p>
         * 
         * <strong>example:</strong>
         * <p>agent</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The session ID, which is used to identify a session.</p>
         * 
         * <strong>example:</strong>
         * <p>3ab93bc4c0f842f18f12db2ea11cbfa7</p>
         */
        @NameInMap("session_id")
        public String sessionId;

        /**
         * <p>The source of the session. For example, user indicates that the session is initiated by a user, and aiops-guard indicates that the session is initiated by AIOps Guard.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("source")
        public String source;

        /**
         * <p>The session title.</p>
         * 
         * <strong>example:</strong>
         * <p>Query cluster status</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>The time when the session was last updated. The time follows the RFC 3339 standard and is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-22T08:01:00Z</p>
         */
        @NameInMap("update_time")
        public String updateTime;

        public static ListSessionsResponseBodySessions build(java.util.Map<String, ?> map) throws Exception {
            ListSessionsResponseBodySessions self = new ListSessionsResponseBodySessions();
            return TeaModel.build(map, self);
        }

        public ListSessionsResponseBodySessions set_abstract(java.util.Map<String, ?> _abstract) {
            this._abstract = _abstract;
            return this;
        }
        public java.util.Map<String, ?> get_abstract() {
            return this._abstract;
        }

        public ListSessionsResponseBodySessions setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public ListSessionsResponseBodySessions setContext(java.util.Map<String, ?> context) {
            this.context = context;
            return this;
        }
        public java.util.Map<String, ?> getContext() {
            return this.context;
        }

        public ListSessionsResponseBodySessions setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListSessionsResponseBodySessions setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public ListSessionsResponseBodySessions setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public ListSessionsResponseBodySessions setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public ListSessionsResponseBodySessions setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public ListSessionsResponseBodySessions setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
