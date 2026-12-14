// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListWorkspaceFilesResponseBody extends TeaModel {
    /**
     * <p>The list of session workspace files and pagination information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public ListWorkspaceFilesResponseBodyData data;

    /**
     * <p>The request ID, which is used to locate and troubleshoot issues.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. A value of true indicates success.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static ListWorkspaceFilesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceFilesResponseBody self = new ListWorkspaceFilesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceFilesResponseBody setData(ListWorkspaceFilesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListWorkspaceFilesResponseBodyData getData() {
        return this.data;
    }

    public ListWorkspaceFilesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListWorkspaceFilesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListWorkspaceFilesResponseBodyDataFiles extends TeaModel {
        /**
         * <p>The relative path of the file in the workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>output/report.md</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The size of the file, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>2048</p>
         */
        @NameInMap("sizeBytes")
        public Long sizeBytes;

        /**
         * <p>The last update time of the file, in ISO 8601 format (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static ListWorkspaceFilesResponseBodyDataFiles build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceFilesResponseBodyDataFiles self = new ListWorkspaceFilesResponseBodyDataFiles();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceFilesResponseBodyDataFiles setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListWorkspaceFilesResponseBodyDataFiles setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public ListWorkspaceFilesResponseBodyDataFiles setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class ListWorkspaceFilesResponseBodyData extends TeaModel {
        /**
         * <p>The list of workspace file entries.</p>
         */
        @NameInMap("files")
        public java.util.List<ListWorkspaceFilesResponseBodyDataFiles> files;

        /**
         * <p>The maximum number of entries returned on a single page for the current query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("maxResults")
        public Integer maxResults;

        /**
         * <p>The pagination cursor for the next page. If this parameter is empty or not returned, the last page has been reached.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJjdXJzb3IiOiJleGFtcGxlIn0=</p>
         */
        @NameInMap("nextToken")
        public String nextToken;

        /**
         * <p>The session ID. You can obtain the session ID by calling CreateSession or ListSessions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>session_example_001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        public static ListWorkspaceFilesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceFilesResponseBodyData self = new ListWorkspaceFilesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceFilesResponseBodyData setFiles(java.util.List<ListWorkspaceFilesResponseBodyDataFiles> files) {
            this.files = files;
            return this;
        }
        public java.util.List<ListWorkspaceFilesResponseBodyDataFiles> getFiles() {
            return this.files;
        }

        public ListWorkspaceFilesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListWorkspaceFilesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListWorkspaceFilesResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

    }

}
