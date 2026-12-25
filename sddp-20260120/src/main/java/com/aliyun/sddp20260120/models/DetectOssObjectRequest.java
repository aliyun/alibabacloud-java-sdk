// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class DetectOssObjectRequest extends TeaModel {
    /**
     * <p>The name of the OSS bucket where the target object is located. Specify only the bucket name. Keep it consistent with the value used during submission when querying.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-bucket</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The ID of the region where the bucket is located. It must be the same as the region where the API is called. Use the region used during task submission when querying.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-zhangjiakou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The language of the request. Valid values: zh_cn for Simplified Chinese and en_us for American English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The full name of the object in the bucket, including the directory prefix. The name is case-sensitive. Do not add oss:// or the bucket name. Keep it consistent with the value used during submission when querying.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>examples/devices.csv</p>
     */
    @NameInMap("ObjectKey")
    public String objectKey;

    /**
     * <p>The ID of the detection result. Omit this parameter when submitting a new task. When querying, specify the ResultId returned by the first call. Do not specify RequestId.</p>
     * 
     * <strong>example:</strong>
     * <p>832bce4f-2bb5-40cb-9777-b4502ac955af</p>
     */
    @NameInMap("ResultId")
    public String resultId;

    /**
     * <p>The ID of the detection template. This parameter is required during submission and must be a positive integer. You can call ListTemplates, select a template available to the current account from the returned Items, and specify its Id. You can omit this parameter when querying. If specified, it must be the same as the value used during submission.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TemplateId")
    public Long templateId;

    public static DetectOssObjectRequest build(java.util.Map<String, ?> map) throws Exception {
        DetectOssObjectRequest self = new DetectOssObjectRequest();
        return TeaModel.build(map, self);
    }

    public DetectOssObjectRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public DetectOssObjectRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public DetectOssObjectRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DetectOssObjectRequest setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public DetectOssObjectRequest setResultId(String resultId) {
        this.resultId = resultId;
        return this;
    }
    public String getResultId() {
        return this.resultId;
    }

    public DetectOssObjectRequest setTemplateId(Long templateId) {
        this.templateId = templateId;
        return this;
    }
    public Long getTemplateId() {
        return this.templateId;
    }

}
