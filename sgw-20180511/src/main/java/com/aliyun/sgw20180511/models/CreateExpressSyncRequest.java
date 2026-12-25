// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class CreateExpressSyncRequest extends TeaModel {
    /**
     * <p>The name of the bucket. Take note of the following items:</p>
     * <ul>
     * <li><p>A synchronization group can be associated with only one OSS bucket. All changes made to the data in the bucket are synchronized to the local client.</p>
     * </li>
     * <li><p>If you have not created any shares connected to the OSS bucket, create a share between the file gateway and the OSS bucket first.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sgw-test***</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The subdirectory of the bucket. If you want to synchronize data changes in a specific subdirectory of the bucket, specify the subdirectory.</p>
     * 
     * <strong>example:</strong>
     * <p>test***</p>
     */
    @NameInMap("BucketPrefix")
    public String bucketPrefix;

    /**
     * <p>The region where the OSS bucket resides.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegion")
    public String bucketRegion;

    /**
     * <p>The description of the express synchronization group. The description can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Synchronization group test</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the express synchronization group. The name must be 1 to 128 characters in length, and can contain letters, Chinese characters, digits, periods (.), underscores (_), and hyphens (-). It must start with a letter or a Chinese character.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alex-tb***</p>
     */
    @NameInMap("Name")
    public String name;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static CreateExpressSyncRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateExpressSyncRequest self = new CreateExpressSyncRequest();
        return TeaModel.build(map, self);
    }

    public CreateExpressSyncRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public CreateExpressSyncRequest setBucketPrefix(String bucketPrefix) {
        this.bucketPrefix = bucketPrefix;
        return this;
    }
    public String getBucketPrefix() {
        return this.bucketPrefix;
    }

    public CreateExpressSyncRequest setBucketRegion(String bucketRegion) {
        this.bucketRegion = bucketRegion;
        return this;
    }
    public String getBucketRegion() {
        return this.bucketRegion;
    }

    public CreateExpressSyncRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateExpressSyncRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateExpressSyncRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
