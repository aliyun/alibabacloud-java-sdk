// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpUpdateTaskStatusRequest extends TeaModel {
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
     * <p>The ID of the region where the OSS bucket resides. Select this region when you call this operation.</p>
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
     * <p>The language of the localizable text in the response. Common values include zh_cn for Simplified Chinese and en_us for English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>Sets the scheduling status of the periodic task. A value of <code>1</code> indicates that the task is enabled or resumed, and subsequent tasks are scheduled based on the original cycle. A value of <code>2</code> indicates that the task is paused to temporarily stop scanning. Pausing prevents subsequent periodic runs and stops subtasks that are still being created or running.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Status")
    public Integer status;

    public static SddpUpdateTaskStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        SddpUpdateTaskStatusRequest self = new SddpUpdateTaskStatusRequest();
        return TeaModel.build(map, self);
    }

    public SddpUpdateTaskStatusRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public SddpUpdateTaskStatusRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public SddpUpdateTaskStatusRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public SddpUpdateTaskStatusRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SddpUpdateTaskStatusRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

}
