// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListLoopieThreadsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of records to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. If this value is not empty, use it as the nextToken parameter in the next request. If this value is not returned or is empty, stop pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>token-example-002</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>A reserved field. Ignore this field. To read the ID of each session in the list, use the threadId field in the threads array.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-abc123</p>
     */
    @NameInMap("threadId")
    public String threadId;

    /**
     * <p>The list of sessions on the current page. The list may be empty after filtering. Even so, check the nextToken value.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;threadId&quot;:&quot;thread-abc123&quot;,&quot;title&quot;:&quot;Query dataset&quot;,&quot;status&quot;:&quot;active&quot;,&quot;createTime&quot;:&quot;2026-12-01T08:00:00Z&quot;,&quot;updateTime&quot;:&quot;2026-12-01T08:05:00Z&quot;,&quot;version&quot;:1796112300000000000,&quot;variables&quot;:{&quot;project&quot;:&quot;demo-project&quot;,&quot;workspace&quot;:&quot;demo-workspace&quot;},&quot;attributes&quot;:{&quot;agentspace&quot;:&quot;demo-space&quot;,&quot;entry_type&quot;:&quot;global_assistant&quot;,&quot;business_region&quot;:&quot;cn-beijing&quot;}}]</p>
     */
    @NameInMap("threads")
    public java.util.List<ListLoopieThreadsResponseBodyThreads> threads;

    /**
     * <p>This field is not returned in the current version. Determine whether to continue pagination based on the nextToken value.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("total")
    public Integer total;

    public static ListLoopieThreadsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListLoopieThreadsResponseBody self = new ListLoopieThreadsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListLoopieThreadsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListLoopieThreadsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListLoopieThreadsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListLoopieThreadsResponseBody setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

    public ListLoopieThreadsResponseBody setThreads(java.util.List<ListLoopieThreadsResponseBodyThreads> threads) {
        this.threads = threads;
        return this;
    }
    public java.util.List<ListLoopieThreadsResponseBodyThreads> getThreads() {
        return this.threads;
    }

    public ListLoopieThreadsResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class ListLoopieThreadsResponseBodyThreadsVariables extends TeaModel {
        /**
         * <p>The project name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The workspace name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static ListLoopieThreadsResponseBodyThreadsVariables build(java.util.Map<String, ?> map) throws Exception {
            ListLoopieThreadsResponseBodyThreadsVariables self = new ListLoopieThreadsResponseBodyThreadsVariables();
            return TeaModel.build(map, self);
        }

        public ListLoopieThreadsResponseBodyThreadsVariables setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListLoopieThreadsResponseBodyThreadsVariables setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

    public static class ListLoopieThreadsResponseBodyThreads extends TeaModel {
        /**
         * <p>The session attributes. For global assistant sessions, the entry_type attribute is global_assistant. The agentspace and business_region attributes indicate the business workspace and region, respectively.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;agentspace&quot;:&quot;demo-space&quot;,&quot;entry_type&quot;:&quot;global_assistant&quot;,&quot;business_region&quot;:&quot;cn-beijing&quot;}</p>
         */
        @NameInMap("attributes")
        public java.util.Map<String, String> attributes;

        /**
         * <p>The time when the session was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The session status, such as active or archived. Sessions with completed conversations may have the archived status. This field may be empty if the status is not set.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-abc123</p>
         */
        @NameInMap("threadId")
        public String threadId;

        /**
         * <p>The session title.</p>
         * 
         * <strong>example:</strong>
         * <p>Query dataset</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>The time when the session was last updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:05:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        /**
         * <p>The information about the project and workspace associated with the session.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;project&quot;:&quot;demo-project&quot;,&quot;workspace&quot;:&quot;demo-workspace&quot;}</p>
         */
        @NameInMap("variables")
        public ListLoopieThreadsResponseBodyThreadsVariables variables;

        /**
         * <p>The session version number. The server generates this value when creating or updating a session. The value may be a 19-digit integer. Read this value as a 64-bit signed integer.</p>
         * 
         * <strong>example:</strong>
         * <p>1796112300000000000</p>
         */
        @NameInMap("version")
        public Long version;

        public static ListLoopieThreadsResponseBodyThreads build(java.util.Map<String, ?> map) throws Exception {
            ListLoopieThreadsResponseBodyThreads self = new ListLoopieThreadsResponseBodyThreads();
            return TeaModel.build(map, self);
        }

        public ListLoopieThreadsResponseBodyThreads setAttributes(java.util.Map<String, String> attributes) {
            this.attributes = attributes;
            return this;
        }
        public java.util.Map<String, String> getAttributes() {
            return this.attributes;
        }

        public ListLoopieThreadsResponseBodyThreads setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListLoopieThreadsResponseBodyThreads setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListLoopieThreadsResponseBodyThreads setThreadId(String threadId) {
            this.threadId = threadId;
            return this;
        }
        public String getThreadId() {
            return this.threadId;
        }

        public ListLoopieThreadsResponseBodyThreads setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public ListLoopieThreadsResponseBodyThreads setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public ListLoopieThreadsResponseBodyThreads setVariables(ListLoopieThreadsResponseBodyThreadsVariables variables) {
            this.variables = variables;
            return this;
        }
        public ListLoopieThreadsResponseBodyThreadsVariables getVariables() {
            return this.variables;
        }

        public ListLoopieThreadsResponseBodyThreads setVersion(Long version) {
            this.version = version;
            return this;
        }
        public Long getVersion() {
            return this.version;
        }

    }

}
