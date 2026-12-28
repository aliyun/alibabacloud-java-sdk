// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpDeleteTaskRequest extends TeaModel {
    /**
     * <p>The name of the OSS bucket.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-archive</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The ID of the region where the OSS bucket resides. Specify this region when you call the API operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The ID of the recognition task. The value must match the task in the specified region and bucket.</p>
     * 
     * <strong>example:</strong>
     * <p>452801</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The language of the localizable text in the response. Common values are zh_cn (Simplified Chinese) and en_us (English).</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static SddpDeleteTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        SddpDeleteTaskRequest self = new SddpDeleteTaskRequest();
        return TeaModel.build(map, self);
    }

    public SddpDeleteTaskRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public SddpDeleteTaskRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public SddpDeleteTaskRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public SddpDeleteTaskRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
