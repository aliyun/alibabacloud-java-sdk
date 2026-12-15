// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListThreadsResponseBody extends TeaModel {
    /**
     * <p>The actual number of threads returned per page in the current query. This value is the same as the maxResults value in the request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination cursor for the next page. This field is not returned if no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>e81493d42a7d212810e0ac****</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The ID of the request. You can use this ID to locate the call during troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>5B0A6B60BB6EE39764D458B5</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>A reserved field for compatibility. This field is usually not returned. To obtain the thread list, read the threads field.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-tiirv9-irwdoal8t4rm</p>
     */
    @NameInMap("threadId")
    public String threadId;

    /**
     * <p>The list of threads returned in the current response. The list contains up to maxResults threads. If no threads meet the conditions, an empty array is returned.</p>
     */
    @NameInMap("threads")
    public java.util.List<ListThreadsResponseBodyThreads> threads;

    /**
     * <p>The total number of threads that meet the filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListThreadsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListThreadsResponseBody self = new ListThreadsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListThreadsResponseBody setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public ListThreadsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListThreadsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListThreadsResponseBody setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

    public ListThreadsResponseBody setThreads(java.util.List<ListThreadsResponseBodyThreads> threads) {
        this.threads = threads;
        return this;
    }
    public java.util.List<ListThreadsResponseBodyThreads> getThreads() {
        return this.threads;
    }

    public ListThreadsResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListThreadsResponseBodyThreadsVariables extends TeaModel {
        /**
         * <p>The name of the Simple Log Service project associated with the thread.</p>
         * 
         * <strong>example:</strong>
         * <p>etl-dev</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The name of the workspace associated with the thread.</p>
         * 
         * <strong>example:</strong>
         * <p>order-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static ListThreadsResponseBodyThreadsVariables build(java.util.Map<String, ?> map) throws Exception {
            ListThreadsResponseBodyThreadsVariables self = new ListThreadsResponseBodyThreadsVariables();
            return TeaModel.build(map, self);
        }

        public ListThreadsResponseBodyThreadsVariables setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListThreadsResponseBodyThreadsVariables setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

    public static class ListThreadsResponseBodyThreads extends TeaModel {
        /**
         * <p>The custom attributes of the thread. Both keys and values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;date&quot;:&quot;2026-08&quot;}</p>
         */
        @NameInMap("attributes")
        public java.util.Map<String, String> attributes;

        /**
         * <p>The time when the thread was created. The time is in the ISO 8601 format with a time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-14T10:00:03+08:00</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The status of the thread. Valid values: active (the conversation can be continued), archived (the thread is archived), suspended (the thread is paused and waiting for additional input), failed (the execution failed), and cancelled (the thread is cancelled).</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the thread. You can use this ID to initiate a conversation, or query, modify, or delete the thread.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-tiirv9-irwdoal8t4rm</p>
         */
        @NameInMap("threadId")
        public String threadId;

        /**
         * <p>The title of the thread. The title is generated by the service based on the conversation content. You can modify the title by calling UpdateThread.</p>
         * 
         * <strong>example:</strong>
         * <p>Troubleshooting abnormal order volume</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>The time when the thread was last updated. The format is the same as createTime.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-14T11:20:35+08:00</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        /**
         * <p>The context variables of the thread.</p>
         */
        @NameInMap("variables")
        public ListThreadsResponseBodyThreadsVariables variables;

        /**
         * <p>The version number of the thread. This number indicates the sequence in which the thread was modified.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("version")
        public Long version;

        public static ListThreadsResponseBodyThreads build(java.util.Map<String, ?> map) throws Exception {
            ListThreadsResponseBodyThreads self = new ListThreadsResponseBodyThreads();
            return TeaModel.build(map, self);
        }

        public ListThreadsResponseBodyThreads setAttributes(java.util.Map<String, String> attributes) {
            this.attributes = attributes;
            return this;
        }
        public java.util.Map<String, String> getAttributes() {
            return this.attributes;
        }

        public ListThreadsResponseBodyThreads setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListThreadsResponseBodyThreads setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListThreadsResponseBodyThreads setThreadId(String threadId) {
            this.threadId = threadId;
            return this;
        }
        public String getThreadId() {
            return this.threadId;
        }

        public ListThreadsResponseBodyThreads setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public ListThreadsResponseBodyThreads setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public ListThreadsResponseBodyThreads setVariables(ListThreadsResponseBodyThreadsVariables variables) {
            this.variables = variables;
            return this;
        }
        public ListThreadsResponseBodyThreadsVariables getVariables() {
            return this.variables;
        }

        public ListThreadsResponseBodyThreads setVersion(Long version) {
            this.version = version;
            return this;
        }
        public Long getVersion() {
            return this.version;
        }

    }

}
