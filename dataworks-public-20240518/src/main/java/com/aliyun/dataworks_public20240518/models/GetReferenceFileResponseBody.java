// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetReferenceFileResponseBody extends TeaModel {
    /**
     * <p>The BFF response code. The string <code>200</code> indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The metadata of the reference file.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;FileName&quot;:&quot;knowledge.md&quot;,&quot;UploadingStatus&quot;:&quot;Uploaded&quot;}</p>
     */
    @NameInMap("Data")
    public GetReferenceFileResponseBodyData data;

    /**
     * <p>The BFF request result description. This parameter may be empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0000-ABCD-1234</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetReferenceFileResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetReferenceFileResponseBody self = new GetReferenceFileResponseBody();
        return TeaModel.build(map, self);
    }

    public GetReferenceFileResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetReferenceFileResponseBody setData(GetReferenceFileResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetReferenceFileResponseBodyData getData() {
        return this.data;
    }

    public GetReferenceFileResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetReferenceFileResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetReferenceFileResponseBodyData extends TeaModel {
        /**
         * <p>The temporary HTTPS download URL returned in the details query. The URL is valid for 5 minutes. This parameter may be empty if the file is not uploaded successfully.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/knowledge.md">https://example.com/knowledge.md</a></p>
         */
        @NameInMap("ContentUrl")
        public String contentUrl;

        /**
         * <p>The creation time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1794787200000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The name of the reference file within the object, excluding the directory path.</p>
         * 
         * <strong>example:</strong>
         * <p>knowledge.md</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The actual size of the file in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("FileSize")
        public Long fileSize;

        /**
         * <p>The modification time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1794787200000</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The ID of the node or workflow.</p>
         * 
         * <strong>example:</strong>
         * <p>node-id</p>
         */
        @NameInMap("ObjectId")
        public String objectId;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>23620</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The upload status. Valid values: Uploading (in progress), Uploaded (succeeded), and Failed (failed).</p>
         * 
         * <strong>example:</strong>
         * <p>Uploaded</p>
         */
        @NameInMap("UploadingStatus")
        public String uploadingStatus;

        public static GetReferenceFileResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetReferenceFileResponseBodyData self = new GetReferenceFileResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetReferenceFileResponseBodyData setContentUrl(String contentUrl) {
            this.contentUrl = contentUrl;
            return this;
        }
        public String getContentUrl() {
            return this.contentUrl;
        }

        public GetReferenceFileResponseBodyData setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetReferenceFileResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetReferenceFileResponseBodyData setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public GetReferenceFileResponseBodyData setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public GetReferenceFileResponseBodyData setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public GetReferenceFileResponseBodyData setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetReferenceFileResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetReferenceFileResponseBodyData setUploadingStatus(String uploadingStatus) {
            this.uploadingStatus = uploadingStatus;
            return this;
        }
        public String getUploadingStatus() {
            return this.uploadingStatus;
        }

    }

}
