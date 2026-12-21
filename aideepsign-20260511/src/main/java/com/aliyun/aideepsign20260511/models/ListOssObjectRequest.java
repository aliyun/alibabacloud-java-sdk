// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class ListOssObjectRequest extends TeaModel {
    /**
     * <p>The name of the user&quot;s OSS bucket. You must authorize the service-linked role AliyunServiceRoleForAIDeepSign to access the bucket in advance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-bucket</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The region of the user&quot;s OSS bucket. It must match the actual region of the bucket.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The prefix of the input directory. Valid values are ai-deepsign/ or its subdirectories. If the trailing slash is omitted, the service appends it before querying. The maximum length after appending is 1,023 UTF-8 bytes.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ai-deepsign/images/</p>
     */
    @NameInMap("SourcePrefix")
    public String sourcePrefix;

    public static ListOssObjectRequest build(java.util.Map<String, ?> map) throws Exception {
        ListOssObjectRequest self = new ListOssObjectRequest();
        return TeaModel.build(map, self);
    }

    public ListOssObjectRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public ListOssObjectRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public ListOssObjectRequest setSourcePrefix(String sourcePrefix) {
        this.sourcePrefix = sourcePrefix;
        return this;
    }
    public String getSourcePrefix() {
        return this.sourcePrefix;
    }

}
