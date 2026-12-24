// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListRegionResponseBody extends TeaModel {
    /**
     * <p>The list of regions that contain synchronized OSS buckets.</p>
     */
    @NameInMap("RegionList")
    public java.util.List<SddpListRegionResponseBodyRegionList> regionList;

    /**
     * <p>The unique identifier of the request, which can be used to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SddpListRegionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpListRegionResponseBody self = new SddpListRegionResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpListRegionResponseBody setRegionList(java.util.List<SddpListRegionResponseBodyRegionList> regionList) {
        this.regionList = regionList;
        return this;
    }
    public java.util.List<SddpListRegionResponseBodyRegionList> getRegionList() {
        return this.regionList;
    }

    public SddpListRegionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SddpListRegionResponseBodyRegionList extends TeaModel {
        /**
         * <p>The number of synchronized buckets in the region.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("BucketCount")
        public Long bucketCount;

        /**
         * <p>The OSS region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The OSS region name.</p>
         * 
         * <strong>example:</strong>
         * <p>China (Hangzhou)</p>
         */
        @NameInMap("RegionName")
        public String regionName;

        public static SddpListRegionResponseBodyRegionList build(java.util.Map<String, ?> map) throws Exception {
            SddpListRegionResponseBodyRegionList self = new SddpListRegionResponseBodyRegionList();
            return TeaModel.build(map, self);
        }

        public SddpListRegionResponseBodyRegionList setBucketCount(Long bucketCount) {
            this.bucketCount = bucketCount;
            return this;
        }
        public Long getBucketCount() {
            return this.bucketCount;
        }

        public SddpListRegionResponseBodyRegionList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public SddpListRegionResponseBodyRegionList setRegionName(String regionName) {
            this.regionName = regionName;
            return this;
        }
        public String getRegionName() {
            return this.regionName;
        }

    }

}
