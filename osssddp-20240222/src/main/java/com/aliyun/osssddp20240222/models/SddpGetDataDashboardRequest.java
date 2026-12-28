// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetDataDashboardRequest extends TeaModel {
    /**
     * <p>Specifies whether to query asynchronously. The default value is synchronous query. If you set this parameter to true and the SyncStatus is Processing, poll the API with the same parameters.</p>
     */
    @NameInMap("AsyncQuery")
    public Boolean asyncQuery;

    /**
     * <p>A compatibility parameter. The region-level dashboard queries the entire region by default. Passing this value does not filter results by bucket.</p>
     * 
     * <strong>example:</strong>
     * <p>example-archive</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The ID of the OSS region to which the bucket belongs. Select this region when you call the operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The language of the localizable text in the response. Common values are zh_cn for Simplified Chinese and en_us for English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static SddpGetDataDashboardRequest build(java.util.Map<String, ?> map) throws Exception {
        SddpGetDataDashboardRequest self = new SddpGetDataDashboardRequest();
        return TeaModel.build(map, self);
    }

    public SddpGetDataDashboardRequest setAsyncQuery(Boolean asyncQuery) {
        this.asyncQuery = asyncQuery;
        return this;
    }
    public Boolean getAsyncQuery() {
        return this.asyncQuery;
    }

    public SddpGetDataDashboardRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public SddpGetDataDashboardRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public SddpGetDataDashboardRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
