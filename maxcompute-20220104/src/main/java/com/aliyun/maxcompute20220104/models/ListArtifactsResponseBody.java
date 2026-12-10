// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListArtifactsResponseBody extends TeaModel {
    /**
     * <p>The artifact list and pagination information.</p>
     */
    @NameInMap("data")
    public ListArtifactsResponseBodyData data;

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

    public static ListArtifactsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListArtifactsResponseBody self = new ListArtifactsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListArtifactsResponseBody setData(ListArtifactsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListArtifactsResponseBodyData getData() {
        return this.data;
    }

    public ListArtifactsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListArtifactsResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListArtifactsResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListArtifactsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListArtifactsResponseBodyDataArtifacts extends TeaModel {
        /**
         * <p>The artifact ID, which uniquely identifies an analysis artifact.</p>
         * 
         * <strong>example:</strong>
         * <p>01J5ZKQ8M7N2P4R6T8V0W2X4Y6</p>
         */
        @NameInMap("artifactId")
        public String artifactId;

        /**
         * <p>The MIME type of the artifact content, such as text/markdown, text/csv, or application/json.</p>
         * 
         * <strong>example:</strong>
         * <p>text/markdown</p>
         */
        @NameInMap("contentType")
        public String contentType;

        /**
         * <p>The ID of the conversation in which the artifact was generated.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
         */
        @NameInMap("conversationId")
        public String conversationId;

        /**
         * <p>The title of the conversation in which the artifact was generated.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales Trend Analysis for the Last 30 Days</p>
         */
        @NameInMap("conversationTitle")
        public String conversationTitle;

        /**
         * <p>The time when the artifact was created. The time is displayed in UTC and follows the RFC 3339 format, such as 2026-08-27T08:53:38.000Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-27T08:53:38.000Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The metadata of the artifact. The content varies based on the artifact type.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;bytes&quot;:20480,&quot;sha256&quot;:&quot;a1b2c3d4e5f60718293a4b5c6d7e8f90123456789abcdef0123456789abcdef0&quot;,&quot;verified&quot;:true,&quot;runId&quot;:&quot;9f8e7d6c5b4a39281706f5e4d3c2b1a0&quot;,&quot;projectName&quot;:&quot;odps_project&quot;}</p>
         */
        @NameInMap("metadata")
        public java.util.Map<String, ?> metadata;

        /**
         * <p>The relative storage path of the artifact file, which is used to retrieve the artifact content.</p>
         * 
         * <strong>example:</strong>
         * <p>reports/sales-trend-analysis.md</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The title of the artifact.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales Trend Analysis Report for the Last 30 Days</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>The artifact type. Valid values: dataset, table, chart, dashboard, report, sql, python, maxframe, and udf.</p>
         * 
         * <strong>example:</strong>
         * <p>report</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The time when the artifact was last updated. The time is displayed in UTC and follows the RFC 3339 format, such as 2026-08-27T08:53:38.000Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-27T08:53:38.000Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static ListArtifactsResponseBodyDataArtifacts build(java.util.Map<String, ?> map) throws Exception {
            ListArtifactsResponseBodyDataArtifacts self = new ListArtifactsResponseBodyDataArtifacts();
            return TeaModel.build(map, self);
        }

        public ListArtifactsResponseBodyDataArtifacts setArtifactId(String artifactId) {
            this.artifactId = artifactId;
            return this;
        }
        public String getArtifactId() {
            return this.artifactId;
        }

        public ListArtifactsResponseBodyDataArtifacts setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public ListArtifactsResponseBodyDataArtifacts setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public ListArtifactsResponseBodyDataArtifacts setConversationTitle(String conversationTitle) {
            this.conversationTitle = conversationTitle;
            return this;
        }
        public String getConversationTitle() {
            return this.conversationTitle;
        }

        public ListArtifactsResponseBodyDataArtifacts setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListArtifactsResponseBodyDataArtifacts setMetadata(java.util.Map<String, ?> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.Map<String, ?> getMetadata() {
            return this.metadata;
        }

        public ListArtifactsResponseBodyDataArtifacts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListArtifactsResponseBodyDataArtifacts setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public ListArtifactsResponseBodyDataArtifacts setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListArtifactsResponseBodyDataArtifacts setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class ListArtifactsResponseBodyData extends TeaModel {
        /**
         * <p>The list of artifacts.</p>
         */
        @NameInMap("artifacts")
        public java.util.List<ListArtifactsResponseBodyDataArtifacts> artifacts;

        /**
         * <p>The maximum number of entries to return for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("maxResults")
        public Integer maxResults;

        /**
         * <p>The pagination token for the next page. An empty string indicates that no more data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjUwfQ==</p>
         */
        @NameInMap("nextToken")
        public String nextToken;

        /**
         * <p>The UTF-8 body of the corresponding HTML or Markdown file returned when reportPath is specified. The maximum size of a single file is 1 MiB.</p>
         * 
         * <strong>example:</strong>
         * <h1>SQL AI Tuning Optimization Daily Report\n\nCheck SQL jobs that consume a large amount of resources</h1>
         */
        @NameInMap("reportContent")
        public String reportContent;

        /**
         * <p>Indicates whether the shared read permissions of the main account system task are used.</p>
         */
        @NameInMap("sharedSystemTask")
        public Boolean sharedSystemTask;

        public static ListArtifactsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListArtifactsResponseBodyData self = new ListArtifactsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListArtifactsResponseBodyData setArtifacts(java.util.List<ListArtifactsResponseBodyDataArtifacts> artifacts) {
            this.artifacts = artifacts;
            return this;
        }
        public java.util.List<ListArtifactsResponseBodyDataArtifacts> getArtifacts() {
            return this.artifacts;
        }

        public ListArtifactsResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListArtifactsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListArtifactsResponseBodyData setReportContent(String reportContent) {
            this.reportContent = reportContent;
            return this;
        }
        public String getReportContent() {
            return this.reportContent;
        }

        public ListArtifactsResponseBodyData setSharedSystemTask(Boolean sharedSystemTask) {
            this.sharedSystemTask = sharedSystemTask;
            return this;
        }
        public Boolean getSharedSystemTask() {
            return this.sharedSystemTask;
        }

    }

}
