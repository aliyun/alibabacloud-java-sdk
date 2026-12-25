// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class AsyncExportInventoryAssetResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the call is successful.</p>
     */
    @NameInMap("Data")
    public AsyncExportInventoryAssetResponseBodyData data;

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

    public static AsyncExportInventoryAssetResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AsyncExportInventoryAssetResponseBody self = new AsyncExportInventoryAssetResponseBody();
        return TeaModel.build(map, self);
    }

    public AsyncExportInventoryAssetResponseBody setData(AsyncExportInventoryAssetResponseBodyData data) {
        this.data = data;
        return this;
    }
    public AsyncExportInventoryAssetResponseBodyData getData() {
        return this.data;
    }

    public AsyncExportInventoryAssetResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public AsyncExportInventoryAssetResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public AsyncExportInventoryAssetResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AsyncExportInventoryAssetResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class AsyncExportInventoryAssetResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the asynchronous export task, which is used to poll the task status by calling GetInventoryExportTaskStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>3b5ab724e92f4a0ba890c95fc459636f</p>
         */
        @NameInMap("ExportTaskId")
        public Long exportTaskId;

        /**
         * <p>The recommended file name.</p>
         * 
         * <strong>example:</strong>
         * <p>/crm-order-biz%3Bsrc%3Bmain%3Bresources%3Bmybatis%3Bmappers%3Brrscrm%3BOrderOutCountMapper.xml</p>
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

        public static AsyncExportInventoryAssetResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            AsyncExportInventoryAssetResponseBodyData self = new AsyncExportInventoryAssetResponseBodyData();
            return TeaModel.build(map, self);
        }

        public AsyncExportInventoryAssetResponseBodyData setExportTaskId(Long exportTaskId) {
            this.exportTaskId = exportTaskId;
            return this;
        }
        public Long getExportTaskId() {
            return this.exportTaskId;
        }

        public AsyncExportInventoryAssetResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public AsyncExportInventoryAssetResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
