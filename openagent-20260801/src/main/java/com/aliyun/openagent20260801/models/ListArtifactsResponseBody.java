// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListArtifactsResponseBody extends TeaModel {
    /**
     * <p>The paging list and statistics information of regular session artifacts.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public ListArtifactsResponseBodyData data;

    /**
     * <p>The business error code. This field is not returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameter</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The HTTP status code. This field is not returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message. This field is not returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>The request parameters are invalid</p>
     */
    @NameInMap("message")
    public String message;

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

    public ListArtifactsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListArtifactsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListArtifactsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListArtifactsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListArtifactsResponseBodyDataItems extends TeaModel {
        /**
         * <p>The type of the artifact file. Valid values: image (images), document (documents), spreadsheet (spreadsheets), ppt (presentations), html (web pages), code (code), and other (others).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>document</p>
         */
        @NameInMap("fileType")
        public String fileType;

        /**
         * <p>The unique identifier of the artifact record, which is a decimal numeric string.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The ID of the associated scheduled task execution instance. This value is always null for regular session artifacts.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ste_0123456789abcdef0123456789abcdef</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("jobExecutionId")
        public String jobExecutionId;

        /**
         * <p>The ID of the associated scheduled task. This value is always null for regular session artifacts.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>st_0123456789abcdef0123456789abcdef</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("jobScheduleId")
        public String jobScheduleId;

        /**
         * <p>The last modification time of the artifact file, in ISO 8601 format with millisecond precision (UTC).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T02:10:00.000Z</p>
         */
        @NameInMap("modifiedAt")
        public String modifiedAt;

        /**
         * <p>The actual file name of the artifact.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>report.pdf</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The relative path of the artifact file in the workspace. The original case is preserved.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>outputs/report.pdf</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The ID of the session to which the artifact belongs. You can use this ID together with path to call GetWorkspaceFileUrl and obtain a temporary download URL.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>session_example_001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>The current title of the session to which the artifact belongs. Returns null if the session is unnamed or if the title retrieval times out or is unreachable.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Monthly resource inspection analysis</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("sourceName")
        public String sourceName;

        /**
         * <p>The source type of the artifact. Valid values: CONVERSATION (regular session) and SCHEDULED_TASK (scheduled task). This operation always returns CONVERSATION.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CONVERSATION</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        public static ListArtifactsResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListArtifactsResponseBodyDataItems self = new ListArtifactsResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListArtifactsResponseBodyDataItems setFileType(String fileType) {
            this.fileType = fileType;
            return this;
        }
        public String getFileType() {
            return this.fileType;
        }

        public ListArtifactsResponseBodyDataItems setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListArtifactsResponseBodyDataItems setJobExecutionId(String jobExecutionId) {
            this.jobExecutionId = jobExecutionId;
            return this;
        }
        public String getJobExecutionId() {
            return this.jobExecutionId;
        }

        public ListArtifactsResponseBodyDataItems setJobScheduleId(String jobScheduleId) {
            this.jobScheduleId = jobScheduleId;
            return this;
        }
        public String getJobScheduleId() {
            return this.jobScheduleId;
        }

        public ListArtifactsResponseBodyDataItems setModifiedAt(String modifiedAt) {
            this.modifiedAt = modifiedAt;
            return this;
        }
        public String getModifiedAt() {
            return this.modifiedAt;
        }

        public ListArtifactsResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListArtifactsResponseBodyDataItems setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListArtifactsResponseBodyDataItems setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public ListArtifactsResponseBodyDataItems setSourceName(String sourceName) {
            this.sourceName = sourceName;
            return this;
        }
        public String getSourceName() {
            return this.sourceName;
        }

        public ListArtifactsResponseBodyDataItems setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

    }

    public static class ListArtifactsResponseBodyData extends TeaModel {
        /**
         * <p>The list of artifact file records, sorted in descending order by file modification time and record ID.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("items")
        public java.util.List<ListArtifactsResponseBodyDataItems> items;

        /**
         * <p>The maximum number of records per page that takes effect for this query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("maxResults")
        public Integer maxResults;

        /**
         * <p>The pagination cursor for the next page. Returns null if the last page is reached or the result is empty.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJ2IjoyLCJpZCI6MTIzNDV9</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("nextToken")
        public String nextToken;

        /**
         * <p>The total number of artifacts that meet the current filter conditions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>42</p>
         */
        @NameInMap("total")
        public Long total;

        public static ListArtifactsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListArtifactsResponseBodyData self = new ListArtifactsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListArtifactsResponseBodyData setItems(java.util.List<ListArtifactsResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListArtifactsResponseBodyDataItems> getItems() {
            return this.items;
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

        public ListArtifactsResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
