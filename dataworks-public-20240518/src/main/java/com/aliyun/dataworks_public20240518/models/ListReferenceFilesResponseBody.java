// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListReferenceFilesResponseBody extends TeaModel {
    /**
     * <p>The BFF response code. The string value <code>200</code> indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The pagination result of the reference files.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;TotalCount&quot;:1,&quot;ReferenceFiles&quot;:[{&quot;FileName&quot;:&quot;knowledge.md&quot;}]}</p>
     */
    @NameInMap("Data")
    public ListReferenceFilesResponseBodyData data;

    /**
     * <p>The BFF response message. This parameter may be empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>0000-ABCD-1234</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListReferenceFilesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListReferenceFilesResponseBody self = new ListReferenceFilesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListReferenceFilesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListReferenceFilesResponseBody setData(ListReferenceFilesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListReferenceFilesResponseBodyData getData() {
        return this.data;
    }

    public ListReferenceFilesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListReferenceFilesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListReferenceFilesResponseBodyDataReferenceFiles extends TeaModel {
        /**
         * <p>The temporary HTTPS download URL returned by the detail query. The URL is valid for 5 minutes. This parameter may be empty if the file is not uploaded successfully.</p>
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
         * <p>The name of the reference file in the object, excluding the directory.</p>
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
         * <p>The ID of the workspace.</p>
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
         * <p>The upload status. Valid values: Uploading (processing), Uploaded (succeeded), and Failed (failed).</p>
         * 
         * <strong>example:</strong>
         * <p>Uploaded</p>
         */
        @NameInMap("UploadingStatus")
        public String uploadingStatus;

        public static ListReferenceFilesResponseBodyDataReferenceFiles build(java.util.Map<String, ?> map) throws Exception {
            ListReferenceFilesResponseBodyDataReferenceFiles self = new ListReferenceFilesResponseBodyDataReferenceFiles();
            return TeaModel.build(map, self);
        }

        public ListReferenceFilesResponseBodyDataReferenceFiles setContentUrl(String contentUrl) {
            this.contentUrl = contentUrl;
            return this;
        }
        public String getContentUrl() {
            return this.contentUrl;
        }

        public ListReferenceFilesResponseBodyDataReferenceFiles setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListReferenceFilesResponseBodyDataReferenceFiles setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ListReferenceFilesResponseBodyDataReferenceFiles setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public ListReferenceFilesResponseBodyDataReferenceFiles setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public ListReferenceFilesResponseBodyDataReferenceFiles setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public ListReferenceFilesResponseBodyDataReferenceFiles setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public ListReferenceFilesResponseBodyDataReferenceFiles setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListReferenceFilesResponseBodyDataReferenceFiles setUploadingStatus(String uploadingStatus) {
            this.uploadingStatus = uploadingStatus;
            return this;
        }
        public String getUploadingStatus() {
            return this.uploadingStatus;
        }

    }

    public static class ListReferenceFilesResponseBodyData extends TeaModel {
        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Integer pageNumber;

        /**
         * <p>The current page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The list of reference files.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;FileName&quot;:&quot;knowledge.md&quot;,&quot;UploadingStatus&quot;:&quot;Uploaded&quot;}]</p>
         */
        @NameInMap("ReferenceFiles")
        public java.util.List<ListReferenceFilesResponseBodyDataReferenceFiles> referenceFiles;

        /**
         * <p>The total number of reference files.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        public static ListReferenceFilesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListReferenceFilesResponseBodyData self = new ListReferenceFilesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListReferenceFilesResponseBodyData setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListReferenceFilesResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListReferenceFilesResponseBodyData setReferenceFiles(java.util.List<ListReferenceFilesResponseBodyDataReferenceFiles> referenceFiles) {
            this.referenceFiles = referenceFiles;
            return this;
        }
        public java.util.List<ListReferenceFilesResponseBodyDataReferenceFiles> getReferenceFiles() {
            return this.referenceFiles;
        }

        public ListReferenceFilesResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
