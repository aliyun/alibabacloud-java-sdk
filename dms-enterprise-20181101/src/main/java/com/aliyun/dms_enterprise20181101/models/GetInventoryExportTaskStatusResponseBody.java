// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetInventoryExportTaskStatusResponseBody extends TeaModel {
    /**
     * <p>The paginated results of table assets.</p>
     */
    @NameInMap("Data")
    public GetInventoryExportTaskStatusResponseBodyData data;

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

    public static GetInventoryExportTaskStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetInventoryExportTaskStatusResponseBody self = new GetInventoryExportTaskStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public GetInventoryExportTaskStatusResponseBody setData(GetInventoryExportTaskStatusResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetInventoryExportTaskStatusResponseBodyData getData() {
        return this.data;
    }

    public GetInventoryExportTaskStatusResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetInventoryExportTaskStatusResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetInventoryExportTaskStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetInventoryExportTaskStatusResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetInventoryExportTaskStatusResponseBodyData extends TeaModel {
        /**
         * <p>The temporary download URL for the XLSX file. This parameter is returned when the status is SUCCESS and is an OSS pre-signed URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cas-documents-service.oss-cn-shanghai.aliyuncs.com/Batch_Upload_Monitor_Domain.xlsx?Expires=1753150095&OSSAccessKeyId=LTAIuSosQIEgsbko&Signature=d3pTFzTD07pXU11x7%2FekBbWqQfk%3D">https://cas-documents-service.oss-cn-shanghai.aliyuncs.com/Batch_Upload_Monitor_Domain.xlsx?Expires=1753150095&amp;OSSAccessKeyId=LTAIuSosQIEgsbko&amp;Signature=d3pTFzTD07pXU11x7%2FekBbWqQfk%3D</a></p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        /**
         * <p>The reason for the failure. This parameter is returned when the status is FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>NoPermission</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The expiration time of the download URL. The value is a UNIX timestamp in milliseconds. This parameter is returned when the status is SUCCESS.</p>
         * 
         * <strong>example:</strong>
         * <p>1761448390</p>
         */
        @NameInMap("ExpireTime")
        public Long expireTime;

        /**
         * <p>The ID of the asynchronous export task.</p>
         * 
         * <strong>example:</strong>
         * <p>edd26f83-a5b0-4b7a-950b-ec4cd1b75397</p>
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
         * <p>The status of the task. Valid values: INIT, RUNNING, SUCCESS, and FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The total number of exported records. This parameter is returned when the status is SUCCESS.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static GetInventoryExportTaskStatusResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetInventoryExportTaskStatusResponseBodyData self = new GetInventoryExportTaskStatusResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetInventoryExportTaskStatusResponseBodyData setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public GetInventoryExportTaskStatusResponseBodyData setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetInventoryExportTaskStatusResponseBodyData setExpireTime(Long expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public Long getExpireTime() {
            return this.expireTime;
        }

        public GetInventoryExportTaskStatusResponseBodyData setExportTaskId(Long exportTaskId) {
            this.exportTaskId = exportTaskId;
            return this;
        }
        public Long getExportTaskId() {
            return this.exportTaskId;
        }

        public GetInventoryExportTaskStatusResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetInventoryExportTaskStatusResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetInventoryExportTaskStatusResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
