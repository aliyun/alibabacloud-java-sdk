// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListBucketStatusResponseBody extends TeaModel {
    /**
     * <p>The current page number returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The list of buckets that meet the filtering conditions for region, name, and authorization status.</p>
     */
    @NameInMap("Items")
    public java.util.List<SddpListBucketStatusResponseBodyItems> items;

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
     * <p>The total number of records that meet the current query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static SddpListBucketStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpListBucketStatusResponseBody self = new SddpListBucketStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpListBucketStatusResponseBody setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public SddpListBucketStatusResponseBody setItems(java.util.List<SddpListBucketStatusResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<SddpListBucketStatusResponseBodyItems> getItems() {
        return this.items;
    }

    public SddpListBucketStatusResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public SddpListBucketStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SddpListBucketStatusResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class SddpListBucketStatusResponseBodyItems extends TeaModel {
        /**
         * <p>The Data Security Center authorization status of the bucket. A value of <code>1</code> indicates that a recognition task is created, and the authorization is retained even if the task is paused. A value of <code>0</code> indicates that no recognition task is created.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AuthStatus")
        public Integer authStatus;

        /**
         * <p>The name of the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive</p>
         */
        @NameInMap("BucketName")
        public String bucketName;

        /**
         * <p>The ID of the OSS region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The capacity of the synchronized bucket, in bytes. This parameter is empty if the capacity has not been synchronized.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("StorageSize")
        public Long storageSize;

        public static SddpListBucketStatusResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            SddpListBucketStatusResponseBodyItems self = new SddpListBucketStatusResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public SddpListBucketStatusResponseBodyItems setAuthStatus(Integer authStatus) {
            this.authStatus = authStatus;
            return this;
        }
        public Integer getAuthStatus() {
            return this.authStatus;
        }

        public SddpListBucketStatusResponseBodyItems setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public SddpListBucketStatusResponseBodyItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public SddpListBucketStatusResponseBodyItems setStorageSize(Long storageSize) {
            this.storageSize = storageSize;
            return this;
        }
        public Long getStorageSize() {
            return this.storageSize;
        }

    }

}
