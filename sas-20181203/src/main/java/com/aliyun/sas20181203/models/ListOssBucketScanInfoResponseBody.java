// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListOssBucketScanInfoResponseBody extends TeaModel {
    /**
     * <p>The data details.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListOssBucketScanInfoResponseBodyData> data;

    /**
     * <p>The paging information for a paging query.</p>
     */
    @NameInMap("PageInfo")
    public ListOssBucketScanInfoResponseBodyPageInfo pageInfo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>6C578F36-92D2-552C-8AA0-86EB1AC2****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListOssBucketScanInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListOssBucketScanInfoResponseBody self = new ListOssBucketScanInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public ListOssBucketScanInfoResponseBody setData(java.util.List<ListOssBucketScanInfoResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListOssBucketScanInfoResponseBodyData> getData() {
        return this.data;
    }

    public ListOssBucketScanInfoResponseBody setPageInfo(ListOssBucketScanInfoResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListOssBucketScanInfoResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListOssBucketScanInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListOssBucketScanInfoResponseBodyData extends TeaModel {
        /**
         * <p>The bucket name.</p>
         * 
         * <strong>example:</strong>
         * <p>hz-new02****</p>
         */
        @NameInMap("BucketName")
        public String bucketName;

        /**
         * <p>The enabling status of the bucket detection configuration. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Not configured.</li>
         * <li><strong>1</strong>: Configured and enabled.</li>
         * <li><strong>2</strong>: Configured but not enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ConfigStatus")
        public Integer configStatus;

        /**
         * <p>The enabling status of the bucket decompression configuration. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Decompression not configured.</li>
         * <li><strong>1</strong>: Decompression configured.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("DecompressStatus")
        public Integer decompressStatus;

        /**
         * <p>The file system name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo</p>
         */
        @NameInMap("FileSystemName")
        public String fileSystemName;

        /**
         * <p>The number of high-risk files.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("HighRisk")
        public Long highRisk;

        /**
         * <p>The end timestamp of the latest scan, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1698388233883</p>
         */
        @NameInMap("LastScanEndTime")
        public Long lastScanEndTime;

        /**
         * <p>The timestamp of the latest scan, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1698388233883</p>
         */
        @NameInMap("LastScanTime")
        public Long lastScanTime;

        /**
         * <p>The number of low-risk files.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("LowRisk")
        public Long lowRisk;

        /**
         * <p>The number of medium-risk files.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("MediumRisk")
        public Long mediumRisk;

        /**
         * <p>The reason why detection is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>Unsupported Region。</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The number of scanned files.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("ScanObject")
        public Long scanObject;

        /**
         * <p>Specifies whether the bucket has been scanned. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Scanned.</li>
         * <li><strong>false</strong>: Not scanned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Scanned")
        public Boolean scanned;

        /**
         * <p>The detection status. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Not scanned.</li>
         * <li><strong>2</strong>: Full scan in progress.</li>
         * <li><strong>3</strong>: Incremental scan in progress.</li>
         * <li><strong>4</strong>: Scanned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The storage class of the bucket. Valid values:</p>
         * <ul>
         * <li><strong>Standard</strong>: Standard</li>
         * <li><strong>IA</strong>: Infrequent Access</li>
         * <li><strong>Archive</strong>: Archive</li>
         * <li><strong>ColdArchive</strong>: Cold Archive</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Archive</p>
         */
        @NameInMap("StorageClass")
        public String storageClass;

        /**
         * <p>Specifies whether detection is supported. Valid values:</p>
         * <ul>
         * <li>true: Supported.</li>
         * <li>false: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Support")
        public Boolean support;

        /**
         * <p>The total number of files in the bucket.</p>
         * <blockquote>
         * <p>This parameter is obtained by calling the OSS GetBucketStat operation.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalObject")
        public Long totalObject;

        public static ListOssBucketScanInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListOssBucketScanInfoResponseBodyData self = new ListOssBucketScanInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListOssBucketScanInfoResponseBodyData setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public ListOssBucketScanInfoResponseBodyData setConfigStatus(Integer configStatus) {
            this.configStatus = configStatus;
            return this;
        }
        public Integer getConfigStatus() {
            return this.configStatus;
        }

        public ListOssBucketScanInfoResponseBodyData setDecompressStatus(Integer decompressStatus) {
            this.decompressStatus = decompressStatus;
            return this;
        }
        public Integer getDecompressStatus() {
            return this.decompressStatus;
        }

        public ListOssBucketScanInfoResponseBodyData setFileSystemName(String fileSystemName) {
            this.fileSystemName = fileSystemName;
            return this;
        }
        public String getFileSystemName() {
            return this.fileSystemName;
        }

        public ListOssBucketScanInfoResponseBodyData setHighRisk(Long highRisk) {
            this.highRisk = highRisk;
            return this;
        }
        public Long getHighRisk() {
            return this.highRisk;
        }

        public ListOssBucketScanInfoResponseBodyData setLastScanEndTime(Long lastScanEndTime) {
            this.lastScanEndTime = lastScanEndTime;
            return this;
        }
        public Long getLastScanEndTime() {
            return this.lastScanEndTime;
        }

        public ListOssBucketScanInfoResponseBodyData setLastScanTime(Long lastScanTime) {
            this.lastScanTime = lastScanTime;
            return this;
        }
        public Long getLastScanTime() {
            return this.lastScanTime;
        }

        public ListOssBucketScanInfoResponseBodyData setLowRisk(Long lowRisk) {
            this.lowRisk = lowRisk;
            return this;
        }
        public Long getLowRisk() {
            return this.lowRisk;
        }

        public ListOssBucketScanInfoResponseBodyData setMediumRisk(Long mediumRisk) {
            this.mediumRisk = mediumRisk;
            return this;
        }
        public Long getMediumRisk() {
            return this.mediumRisk;
        }

        public ListOssBucketScanInfoResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public ListOssBucketScanInfoResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListOssBucketScanInfoResponseBodyData setScanObject(Long scanObject) {
            this.scanObject = scanObject;
            return this;
        }
        public Long getScanObject() {
            return this.scanObject;
        }

        public ListOssBucketScanInfoResponseBodyData setScanned(Boolean scanned) {
            this.scanned = scanned;
            return this;
        }
        public Boolean getScanned() {
            return this.scanned;
        }

        public ListOssBucketScanInfoResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListOssBucketScanInfoResponseBodyData setStorageClass(String storageClass) {
            this.storageClass = storageClass;
            return this;
        }
        public String getStorageClass() {
            return this.storageClass;
        }

        public ListOssBucketScanInfoResponseBodyData setSupport(Boolean support) {
            this.support = support;
            return this;
        }
        public Boolean getSupport() {
            return this.support;
        }

        public ListOssBucketScanInfoResponseBodyData setTotalObject(Long totalObject) {
            this.totalObject = totalObject;
            return this;
        }
        public Long getTotalObject() {
            return this.totalObject;
        }

    }

    public static class ListOssBucketScanInfoResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The current page number displayed in a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The maximum number of entries displayed per page in a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>165</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListOssBucketScanInfoResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListOssBucketScanInfoResponseBodyPageInfo self = new ListOssBucketScanInfoResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListOssBucketScanInfoResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListOssBucketScanInfoResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListOssBucketScanInfoResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
