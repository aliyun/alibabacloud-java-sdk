// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListBucketStatusRequest extends TeaModel {
    /**
     * <p>Filters buckets by Data Security Center authorization status. Valid values:</p>
     * <ul>
     * <li>1: Queries buckets for which an identification task is created. This is suitable for verifying covered assets.</li>
     * <li>0: Queries buckets for which no identification task is created. This is suitable for identifying coverage gaps.
     * If this parameter is not specified, all statuses are queried.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AuthStatus")
    public Integer authStatus;

    /**
     * <p>Filters buckets by name using partial match. If this parameter is left empty, all status records in the region are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The OSS region ID of the bucket. Select this region when you call the operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The language of the localized text in the response. Common values are zh_cn (Simplified Chinese) and en_us (English).</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The maximum number of entries to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static SddpListBucketStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        SddpListBucketStatusRequest self = new SddpListBucketStatusRequest();
        return TeaModel.build(map, self);
    }

    public SddpListBucketStatusRequest setAuthStatus(Integer authStatus) {
        this.authStatus = authStatus;
        return this;
    }
    public Integer getAuthStatus() {
        return this.authStatus;
    }

    public SddpListBucketStatusRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public SddpListBucketStatusRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public SddpListBucketStatusRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public SddpListBucketStatusRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SddpListBucketStatusRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
