// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class ModifyStorageBundleRequest extends TeaModel {
    /**
     * <p>The description of the gateway cluster. The description cannot exceed 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>For testing</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the gateway cluster. The name must be 1 to 60 characters in length. It can contain letters, Chinese characters, digits, periods (.), underscores (_), and hyphens (-). The name must start with a letter or a Chinese character.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alex-123***</p>
     */
    @NameInMap("Name")
    public String name;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The ID of the gateway cluster.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sb-000ibk4xrlr03qrjr***</p>
     */
    @NameInMap("StorageBundleId")
    public String storageBundleId;

    public static ModifyStorageBundleRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyStorageBundleRequest self = new ModifyStorageBundleRequest();
        return TeaModel.build(map, self);
    }

    public ModifyStorageBundleRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ModifyStorageBundleRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifyStorageBundleRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public ModifyStorageBundleRequest setStorageBundleId(String storageBundleId) {
        this.storageBundleId = storageBundleId;
        return this;
    }
    public String getStorageBundleId() {
        return this.storageBundleId;
    }

}
