// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class CreateStorageBundleRequest extends TeaModel {
    /**
     * <p>The region where the gateway cluster resides. You can call the DescribeRegions operation to obtain valid region IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("BackendBucketRegionId")
    public String backendBucketRegionId;

    /**
     * <p>The description of the gateway cluster. The description can be up to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>For testing</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the gateway cluster. The name must be 1 to 60 characters in length, and can contain letters, Chinese characters, digits, periods (.), underscores (_), and hyphens (-). It must start with a letter or a Chinese character.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alex-123***</p>
     */
    @NameInMap("Name")
    public String name;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static CreateStorageBundleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateStorageBundleRequest self = new CreateStorageBundleRequest();
        return TeaModel.build(map, self);
    }

    public CreateStorageBundleRequest setBackendBucketRegionId(String backendBucketRegionId) {
        this.backendBucketRegionId = backendBucketRegionId;
        return this;
    }
    public String getBackendBucketRegionId() {
        return this.backendBucketRegionId;
    }

    public CreateStorageBundleRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateStorageBundleRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateStorageBundleRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
