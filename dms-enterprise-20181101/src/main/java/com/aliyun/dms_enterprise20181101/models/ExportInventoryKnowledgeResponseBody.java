// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ExportInventoryKnowledgeResponseBody extends TeaModel {
    /**
     * <p>The data information returned in the response.</p>
     */
    @NameInMap("Data")
    public ExportInventoryKnowledgeResponseBodyData data;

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

    public static ExportInventoryKnowledgeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ExportInventoryKnowledgeResponseBody self = new ExportInventoryKnowledgeResponseBody();
        return TeaModel.build(map, self);
    }

    public ExportInventoryKnowledgeResponseBody setData(ExportInventoryKnowledgeResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ExportInventoryKnowledgeResponseBodyData getData() {
        return this.data;
    }

    public ExportInventoryKnowledgeResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ExportInventoryKnowledgeResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ExportInventoryKnowledgeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ExportInventoryKnowledgeResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ExportInventoryKnowledgeResponseBodyData extends TeaModel {
        /**
         * <p>The temporary download URL for the XLSX file, which is an OSS pre-signed URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cas-documents-service.oss-cn-shanghai.aliyuncs.com/Batch_Upload_Monitor_Domain.xlsx?Expires=1753150095&OSSAccessKeyId=LTAIuSosQIEgsbko&Signature=d3pTFzTD07pXU11x7%2FekBbWqQfk%3D">https://cas-documents-service.oss-cn-shanghai.aliyuncs.com/Batch_Upload_Monitor_Domain.xlsx?Expires=1753150095&amp;OSSAccessKeyId=LTAIuSosQIEgsbko&amp;Signature=d3pTFzTD07pXU11x7%2FekBbWqQfk%3D</a></p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        /**
         * <p>The expiration time of the download URL, represented as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1761448390</p>
         */
        @NameInMap("ExpireTime")
        public Long expireTime;

        /**
         * <p>The recommended file name for saving the file.</p>
         * 
         * <strong>example:</strong>
         * <p>/crm-order-biz%3Bsrc%3Bmain%3Bresources%3Bmybatis%3Bmappers%3Brrscrm%3BOrderOutCountMapper.xml</p>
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

        public static ExportInventoryKnowledgeResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ExportInventoryKnowledgeResponseBodyData self = new ExportInventoryKnowledgeResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ExportInventoryKnowledgeResponseBodyData setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public ExportInventoryKnowledgeResponseBodyData setExpireTime(Long expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public Long getExpireTime() {
            return this.expireTime;
        }

        public ExportInventoryKnowledgeResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ExportInventoryKnowledgeResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
