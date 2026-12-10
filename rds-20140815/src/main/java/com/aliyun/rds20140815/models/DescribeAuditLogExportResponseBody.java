// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditLogExportResponseBody extends TeaModel {
    /**
     * <p>The short-lived signed OSS download URL.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("DownloadUrl")
    public String downloadUrl;

    /**
     * <p>The error code returned when the task fails.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the task fails.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The expiration time of the exported file.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("ExpireTime")
    public String expireTime;

    /**
     * <p>The ID of the export task.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("ExportId")
    public String exportId;

    /**
     * <p>The number of exported records.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExportedRows")
    public Long exportedRows;

    /**
     * <p>The name of the exported file.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The size of the exported file. Unit: bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("FileSize")
    public Long fileSize;

    /**
     * <p>The progress of the task. Valid values: 0 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Progress")
    public Integer progress;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000000</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>READY</p>
     */
    @NameInMap("Status")
    public String status;

    public static DescribeAuditLogExportResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditLogExportResponseBody self = new DescribeAuditLogExportResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAuditLogExportResponseBody setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }
    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public DescribeAuditLogExportResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public DescribeAuditLogExportResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public DescribeAuditLogExportResponseBody setExpireTime(String expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public String getExpireTime() {
        return this.expireTime;
    }

    public DescribeAuditLogExportResponseBody setExportId(String exportId) {
        this.exportId = exportId;
        return this;
    }
    public String getExportId() {
        return this.exportId;
    }

    public DescribeAuditLogExportResponseBody setExportedRows(Long exportedRows) {
        this.exportedRows = exportedRows;
        return this;
    }
    public Long getExportedRows() {
        return this.exportedRows;
    }

    public DescribeAuditLogExportResponseBody setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public DescribeAuditLogExportResponseBody setFileSize(Long fileSize) {
        this.fileSize = fileSize;
        return this;
    }
    public Long getFileSize() {
        return this.fileSize;
    }

    public DescribeAuditLogExportResponseBody setProgress(Integer progress) {
        this.progress = progress;
        return this;
    }
    public Integer getProgress() {
        return this.progress;
    }

    public DescribeAuditLogExportResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeAuditLogExportResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
