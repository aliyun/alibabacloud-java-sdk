// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class CreateFpShotDBRequest extends TeaModel {
    /**
     * <p>The configuration of the fingerprint library. Default value: empty. You can customize the configuration. The value is a JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>null</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>The description of the DNA library.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a text DNA library</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The model ID of the DNA library.</p>
     * <ul>
     * <li><p>The model ID for text DNA is <strong>11</strong> (deprecated).</p>
     * </li>
     * <li><p>The model ID for video DNA is <strong>12</strong>.</p>
     * </li>
     * <li><p>The model ID for audio DNA is <strong>13</strong>.</p>
     * </li>
     * <li><p>The model ID for image DNA is <strong>14</strong> (deprecated).</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("ModelId")
    public Integer modelId;

    /**
     * <p>The name of the DNA library.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example name</p>
     */
    @NameInMap("Name")
    public String name;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static CreateFpShotDBRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateFpShotDBRequest self = new CreateFpShotDBRequest();
        return TeaModel.build(map, self);
    }

    public CreateFpShotDBRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public CreateFpShotDBRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateFpShotDBRequest setModelId(Integer modelId) {
        this.modelId = modelId;
        return this;
    }
    public Integer getModelId() {
        return this.modelId;
    }

    public CreateFpShotDBRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateFpShotDBRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public CreateFpShotDBRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateFpShotDBRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateFpShotDBRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
