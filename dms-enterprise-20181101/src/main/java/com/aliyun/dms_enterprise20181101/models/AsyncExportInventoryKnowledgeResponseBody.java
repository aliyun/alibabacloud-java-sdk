// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class AsyncExportInventoryKnowledgeResponseBody extends TeaModel {
    /**
     * <p>The ID of the inventory task.</p>
     */
    @NameInMap("Data")
    public AsyncExportInventoryKnowledgeResponseBodyData data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.</li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static AsyncExportInventoryKnowledgeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AsyncExportInventoryKnowledgeResponseBody self = new AsyncExportInventoryKnowledgeResponseBody();
        return TeaModel.build(map, self);
    }

    public AsyncExportInventoryKnowledgeResponseBody setData(AsyncExportInventoryKnowledgeResponseBodyData data) {
        this.data = data;
        return this;
    }
    public AsyncExportInventoryKnowledgeResponseBodyData getData() {
        return this.data;
    }

    public AsyncExportInventoryKnowledgeResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public AsyncExportInventoryKnowledgeResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public AsyncExportInventoryKnowledgeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AsyncExportInventoryKnowledgeResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class AsyncExportInventoryKnowledgeResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the asynchronous export task, which is used to poll the task status by calling GetInventoryExportTaskStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>4b3a9729-bf4f-4a5f-ad34-579f06e45cc9</p>
         */
        @NameInMap("ExportTaskId")
        public Long exportTaskId;

        /**
         * <p>The recommended file name.</p>
         * 
         * <strong>example:</strong>
         * <p>insert.sql</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The status of the task. The value is RUNNING when the task is successfully submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("Status")
        public String status;

        public static AsyncExportInventoryKnowledgeResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            AsyncExportInventoryKnowledgeResponseBodyData self = new AsyncExportInventoryKnowledgeResponseBodyData();
            return TeaModel.build(map, self);
        }

        public AsyncExportInventoryKnowledgeResponseBodyData setExportTaskId(Long exportTaskId) {
            this.exportTaskId = exportTaskId;
            return this;
        }
        public Long getExportTaskId() {
            return this.exportTaskId;
        }

        public AsyncExportInventoryKnowledgeResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public AsyncExportInventoryKnowledgeResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
