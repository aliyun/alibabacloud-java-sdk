// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListObjectsResponseBody extends TeaModel {
    /**
     * <p>The page number of the returned page.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The OSS object recognition results on the current page.</p>
     */
    @NameInMap("Items")
    public java.util.List<SddpListObjectsResponseBodyItems> items;

    /**
     * <p>The number of records per page used for the current pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The unique identifier of the request, which can be used to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether there is a next page under the current filter conditions. A value of true indicates that more data is available, and a value of false indicates that the last page is returned.</p>
     */
    @NameInMap("Truncated")
    public Boolean truncated;

    public static SddpListObjectsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpListObjectsResponseBody self = new SddpListObjectsResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpListObjectsResponseBody setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public SddpListObjectsResponseBody setItems(java.util.List<SddpListObjectsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<SddpListObjectsResponseBodyItems> getItems() {
        return this.items;
    }

    public SddpListObjectsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public SddpListObjectsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SddpListObjectsResponseBody setTruncated(Boolean truncated) {
        this.truncated = truncated;
        return this;
    }
    public Boolean getTruncated() {
        return this.truncated;
    }

    public static class SddpListObjectsResponseBodyItems extends TeaModel {
        /**
         * <p>The name of the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive</p>
         */
        @NameInMap("BucketName")
        public String bucketName;

        /**
         * <p>The file category code. You can call the SddpListFileCategories operation to obtain it.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("FileCategoryCode")
        public Long fileCategoryCode;

        /**
         * <p>The name of the file category.</p>
         * 
         * <strong>example:</strong>
         * <p>Document</p>
         */
        @NameInMap("FileCategoryName")
        public String fileCategoryName;

        /**
         * <p>The object identifier, which is the same as Name.</p>
         * 
         * <strong>example:</strong>
         * <p>reports/2026/summary.pdf</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The latest scan time of the object, which is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797552000000</p>
         */
        @NameInMap("LastScanTime")
        public Long lastScanTime;

        /**
         * <p>The full name of the object, which is the object key. It includes the directory prefix and is case-sensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>reports/2026/summary.pdf</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the OSS region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The risk level of the object recognition result. ID <code>1</code> corresponds to <code>S0</code>, and IDs <code>2</code> to <code>11</code> correspond to <code>S1</code> to <code>S10</code> in sequence. A larger number indicates a higher risk level.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RiskLevelId")
        public Long riskLevelId;

        /**
         * <p>The number of recognition rules hit by the object.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RuleCount")
        public Long ruleCount;

        /**
         * <p>The number of sensitive data entries hit in the object.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("SensitiveCount")
        public Long sensitiveCount;

        /**
         * <p>The size of the object, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("Size")
        public Long size;

        public static SddpListObjectsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            SddpListObjectsResponseBodyItems self = new SddpListObjectsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public SddpListObjectsResponseBodyItems setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public SddpListObjectsResponseBodyItems setFileCategoryCode(Long fileCategoryCode) {
            this.fileCategoryCode = fileCategoryCode;
            return this;
        }
        public Long getFileCategoryCode() {
            return this.fileCategoryCode;
        }

        public SddpListObjectsResponseBodyItems setFileCategoryName(String fileCategoryName) {
            this.fileCategoryName = fileCategoryName;
            return this;
        }
        public String getFileCategoryName() {
            return this.fileCategoryName;
        }

        public SddpListObjectsResponseBodyItems setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public SddpListObjectsResponseBodyItems setLastScanTime(Long lastScanTime) {
            this.lastScanTime = lastScanTime;
            return this;
        }
        public Long getLastScanTime() {
            return this.lastScanTime;
        }

        public SddpListObjectsResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SddpListObjectsResponseBodyItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public SddpListObjectsResponseBodyItems setRiskLevelId(Long riskLevelId) {
            this.riskLevelId = riskLevelId;
            return this;
        }
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        public SddpListObjectsResponseBodyItems setRuleCount(Long ruleCount) {
            this.ruleCount = ruleCount;
            return this;
        }
        public Long getRuleCount() {
            return this.ruleCount;
        }

        public SddpListObjectsResponseBodyItems setSensitiveCount(Long sensitiveCount) {
            this.sensitiveCount = sensitiveCount;
            return this;
        }
        public Long getSensitiveCount() {
            return this.sensitiveCount;
        }

        public SddpListObjectsResponseBodyItems setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

    }

}
