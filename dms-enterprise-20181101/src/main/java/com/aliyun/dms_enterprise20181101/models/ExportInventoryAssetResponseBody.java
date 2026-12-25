// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ExportInventoryAssetResponseBody extends TeaModel {
    /**
     * <p>The paginated result of the inventory task list.</p>
     */
    @NameInMap("Data")
    public ExportInventoryAssetResponseBodyData data;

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

    public static ExportInventoryAssetResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ExportInventoryAssetResponseBody self = new ExportInventoryAssetResponseBody();
        return TeaModel.build(map, self);
    }

    public ExportInventoryAssetResponseBody setData(ExportInventoryAssetResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ExportInventoryAssetResponseBodyData getData() {
        return this.data;
    }

    public ExportInventoryAssetResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ExportInventoryAssetResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ExportInventoryAssetResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ExportInventoryAssetResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ExportInventoryAssetResponseBodyData extends TeaModel {
        /**
         * <p>The temporary download URL for the XLSX file, which is a pre-signed OSS URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cas-documents-service.oss-cn-shanghai.aliyuncs.com/Batch_Upload_Monitor_Domain.xlsx?Expires=1756865597&OSSAccessKeyId=LTAIuSosQIEgsbko&Signature=PbiIBNqP9jIBScrwQQFbgFPwNF4%3D">https://cas-documents-service.oss-cn-shanghai.aliyuncs.com/Batch_Upload_Monitor_Domain.xlsx?Expires=1756865597&amp;OSSAccessKeyId=LTAIuSosQIEgsbko&amp;Signature=PbiIBNqP9jIBScrwQQFbgFPwNF4%3D</a></p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        /**
         * <p>The expiration time of the download URL, represented as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1766718830</p>
         */
        @NameInMap("ExpireTime")
        public Long expireTime;

        /**
         * <p>The recommended file name for saving the exported file.</p>
         * 
         * <strong>example:</strong>
         * <p>insert.sql</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The total number of exported records.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ExportInventoryAssetResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ExportInventoryAssetResponseBodyData self = new ExportInventoryAssetResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ExportInventoryAssetResponseBodyData setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public ExportInventoryAssetResponseBodyData setExpireTime(Long expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public Long getExpireTime() {
            return this.expireTime;
        }

        public ExportInventoryAssetResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ExportInventoryAssetResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
