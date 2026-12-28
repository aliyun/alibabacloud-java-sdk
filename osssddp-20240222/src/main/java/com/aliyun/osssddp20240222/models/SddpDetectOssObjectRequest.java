// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpDetectOssObjectRequest extends TeaModel {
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
     * <p>The ID of the OSS region to which the bucket belongs. Select this region when you call the operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The language of the localizable text in the response. Common values are zh_cn (Simplified Chinese) and en_us (English).</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The full name of the object, including the directory prefix. The object key is case-sensitive.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>reports/2026/summary.pdf</p>
     */
    @NameInMap("ObjectKey")
    public String objectKey;

    /**
     * <p>Omit this parameter when you submit a task for the first time. When you query the results, specify the ResultId returned by the submit operation.</p>
     * 
     * <strong>example:</strong>
     * <p>6ba7b811-9dad-41d1-80b4-00c04fd430c8</p>
     */
    @NameInMap("ResultId")
    public String resultId;

    public static SddpDetectOssObjectRequest build(java.util.Map<String, ?> map) throws Exception {
        SddpDetectOssObjectRequest self = new SddpDetectOssObjectRequest();
        return TeaModel.build(map, self);
    }

    public SddpDetectOssObjectRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public SddpDetectOssObjectRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public SddpDetectOssObjectRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SddpDetectOssObjectRequest setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public SddpDetectOssObjectRequest setResultId(String resultId) {
        this.resultId = resultId;
        return this;
    }
    public String getResultId() {
        return this.resultId;
    }

}
