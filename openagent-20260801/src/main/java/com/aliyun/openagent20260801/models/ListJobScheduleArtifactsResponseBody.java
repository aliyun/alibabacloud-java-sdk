// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListJobScheduleArtifactsResponseBody extends TeaModel {
    /**
     * <p>The paging list and statistics of artifacts for the specified scheduled task.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public ListJobScheduleArtifactsResponseBodyData data;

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

    public static ListJobScheduleArtifactsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListJobScheduleArtifactsResponseBody self = new ListJobScheduleArtifactsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListJobScheduleArtifactsResponseBody setData(ListJobScheduleArtifactsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListJobScheduleArtifactsResponseBodyData getData() {
        return this.data;
    }

    public ListJobScheduleArtifactsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListJobScheduleArtifactsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListJobScheduleArtifactsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListJobScheduleArtifactsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListJobScheduleArtifactsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListJobScheduleArtifactsResponseBodyDataItems extends TeaModel {
        /**
         * <p>The file type of the artifact. Valid values: image (images), document (documents), spreadsheet (spreadsheets), ppt (presentations), html (web pages), code (code files), and other (others).</p>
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
         * <p>The ID of the scheduled task execution instance that generated the artifact.</p>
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
         * <p>The ID of the scheduled task to which the artifact belongs.</p>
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
         * <p>The last modification time of the artifact file, in ISO 8601 format with millisecond precision in UTC.</p>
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
         * <p>The current name of the scheduled task to which the artifact belongs. If the name is empty, null is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily cloud resource inspection</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("sourceName")
        public String sourceName;

        /**
         * <p>The source type of the artifact. Valid values: CONVERSATION (regular conversation) and SCHEDULED_TASK (scheduled task). This operation always returns SCHEDULED_TASK.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SCHEDULED_TASK</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        public static ListJobScheduleArtifactsResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListJobScheduleArtifactsResponseBodyDataItems self = new ListJobScheduleArtifactsResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListJobScheduleArtifactsResponseBodyDataItems setFileType(String fileType) {
            this.fileType = fileType;
            return this;
        }
        public String getFileType() {
            return this.fileType;
        }

        public ListJobScheduleArtifactsResponseBodyDataItems setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListJobScheduleArtifactsResponseBodyDataItems setJobExecutionId(String jobExecutionId) {
            this.jobExecutionId = jobExecutionId;
            return this;
        }
        public String getJobExecutionId() {
            return this.jobExecutionId;
        }

        public ListJobScheduleArtifactsResponseBodyDataItems setJobScheduleId(String jobScheduleId) {
            this.jobScheduleId = jobScheduleId;
            return this;
        }
        public String getJobScheduleId() {
            return this.jobScheduleId;
        }

        public ListJobScheduleArtifactsResponseBodyDataItems setModifiedAt(String modifiedAt) {
            this.modifiedAt = modifiedAt;
            return this;
        }
        public String getModifiedAt() {
            return this.modifiedAt;
        }

        public ListJobScheduleArtifactsResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListJobScheduleArtifactsResponseBodyDataItems setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListJobScheduleArtifactsResponseBodyDataItems setSourceName(String sourceName) {
            this.sourceName = sourceName;
            return this;
        }
        public String getSourceName() {
            return this.sourceName;
        }

        public ListJobScheduleArtifactsResponseBodyDataItems setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

    }

    public static class ListJobScheduleArtifactsResponseBodyData extends TeaModel {
        /**
         * <p>The list of artifact file records, sorted in descending order by file modification time and record ID.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("items")
        public java.util.List<ListJobScheduleArtifactsResponseBodyDataItems> items;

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
         * <p>The pagination cursor for the next page. If the last page is reached or the result is empty, null is returned.</p>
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
         * <p>The total number of artifacts that match the current filter conditions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>42</p>
         */
        @NameInMap("total")
        public Long total;

        public static ListJobScheduleArtifactsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListJobScheduleArtifactsResponseBodyData self = new ListJobScheduleArtifactsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListJobScheduleArtifactsResponseBodyData setItems(java.util.List<ListJobScheduleArtifactsResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListJobScheduleArtifactsResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListJobScheduleArtifactsResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListJobScheduleArtifactsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListJobScheduleArtifactsResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
