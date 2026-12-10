// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class ModifyAIDBClusterModelRequest extends TeaModel {
    /**
     * <p>The name of the OSS bucket for unregistered models. This parameter must be submitted together with the bucket path.</p>
     * 
     * <strong>example:</strong>
     * <p>model-bucket</p>
     */
    @NameInMap("CustomOssBucketName")
    public String customOssBucketName;

    /**
     * <p>The path in the OSS bucket for unregistered models. This parameter must be submitted together with the bucket name.</p>
     * 
     * <strong>example:</strong>
     * <p>models/qwen</p>
     */
    @NameInMap("CustomOssBucketPath")
    public String customOssBucketPath;

    /**
     * <p>The PolarDB AI 3.0 logical instance ID. Usage notes: This operation is supported only for clusters with RayCluster-pod-based workers. MaaS clusters in the Bailian resource pool do not support this operation. Call the DescribeAIDBClusterAttribute operation to verify cluster compatibility.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pm-2ze4x2mwo81knj08a</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The complete startup command, which replaces the current command.</p>
     * 
     * <strong>example:</strong>
     * <p>serve --model qwen</p>
     */
    @NameInMap("DirectCommand")
    public String directCommand;

    /**
     * <p>The new display name. If you do not specify this parameter, the existing display name is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>my-flagship-chat</p>
     */
    @NameInMap("DisplayModelName")
    public String displayModelName;

    /**
     * <p>Specifies whether to only preview the changes.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The environment variables to set incrementally. An empty string indicates that the value is set to null.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;MODE&quot;:&quot;fast&quot;}</p>
     */
    @NameInMap("EnvironmentVariables")
    public java.util.Map<String, String> environmentVariables;

    /**
     * <p>The registration version token required for model-level changes.</p>
     * 
     * <strong>example:</strong>
     * <p>OVERRIDE</p>
     */
    @NameInMap("ExpectedRegistrationVersion")
    public String expectedRegistrationVersion;

    /**
     * <p>The target model name. Select a value from the ModelName parameter returned by the DescribeAvailableModels operation.</p>
     * 
     * <strong>example:</strong>
     * <p>Qwen3-32B</p>
     */
    @NameInMap("ModelName")
    public String modelName;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The password or temporary token for the custom image registry. The value is not returned in the response.</p>
     * 
     * <strong>example:</strong>
     * <p>temporary-token</p>
     */
    @NameInMap("RegistryPassword")
    public String registryPassword;

    /**
     * <p>The username for the custom image registry. This parameter must be submitted together with the password.</p>
     * 
     * <strong>example:</strong>
     * <p>reader</p>
     */
    @NameInMap("RegistryUsername")
    public String registryUsername;

    /**
     * <p>The names of the environment variables to explicitly remove.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;OLD_MODE&quot;]</p>
     */
    @NameInMap("RemoveEnvironmentVariables")
    public java.util.List<String> removeEnvironmentVariables;

    /**
     * <p>Clears the instance overrides and reverts to the model configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ResetInstanceOverride")
    public Boolean resetInstanceOverride;

    /**
     * <p>The worker restart mode. Valid values: inPlace and recreate.</p>
     * 
     * <strong>example:</strong>
     * <p>inPlace</p>
     */
    @NameInMap("RestartMode")
    public String restartMode;

    /**
     * <p>The configuration scope. Valid values: model and instance. Default value: instance.</p>
     * 
     * <strong>example:</strong>
     * <p>instance</p>
     */
    @NameInMap("Scope")
    public String scope;

    /**
     * <p>The full reference of the custom source image. This parameter is available only for dedicated deployments.</p>
     * 
     * <strong>example:</strong>
     * <p>registry.example.com/team/model:v2</p>
     */
    @NameInMap("UserImage")
    public String userImage;

    /**
     * <p>The maximum number of workers restarted per batch in a single MSD. Valid values: 1 to 30. This parameter takes effect only when RestartMode is set to inPlace.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("WorkerBatchSize")
    public Long workerBatchSize;

    public static ModifyAIDBClusterModelRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyAIDBClusterModelRequest self = new ModifyAIDBClusterModelRequest();
        return TeaModel.build(map, self);
    }

    public ModifyAIDBClusterModelRequest setCustomOssBucketName(String customOssBucketName) {
        this.customOssBucketName = customOssBucketName;
        return this;
    }
    public String getCustomOssBucketName() {
        return this.customOssBucketName;
    }

    public ModifyAIDBClusterModelRequest setCustomOssBucketPath(String customOssBucketPath) {
        this.customOssBucketPath = customOssBucketPath;
        return this;
    }
    public String getCustomOssBucketPath() {
        return this.customOssBucketPath;
    }

    public ModifyAIDBClusterModelRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public ModifyAIDBClusterModelRequest setDirectCommand(String directCommand) {
        this.directCommand = directCommand;
        return this;
    }
    public String getDirectCommand() {
        return this.directCommand;
    }

    public ModifyAIDBClusterModelRequest setDisplayModelName(String displayModelName) {
        this.displayModelName = displayModelName;
        return this;
    }
    public String getDisplayModelName() {
        return this.displayModelName;
    }

    public ModifyAIDBClusterModelRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ModifyAIDBClusterModelRequest setEnvironmentVariables(java.util.Map<String, String> environmentVariables) {
        this.environmentVariables = environmentVariables;
        return this;
    }
    public java.util.Map<String, String> getEnvironmentVariables() {
        return this.environmentVariables;
    }

    public ModifyAIDBClusterModelRequest setExpectedRegistrationVersion(String expectedRegistrationVersion) {
        this.expectedRegistrationVersion = expectedRegistrationVersion;
        return this;
    }
    public String getExpectedRegistrationVersion() {
        return this.expectedRegistrationVersion;
    }

    public ModifyAIDBClusterModelRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public ModifyAIDBClusterModelRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyAIDBClusterModelRequest setRegistryPassword(String registryPassword) {
        this.registryPassword = registryPassword;
        return this;
    }
    public String getRegistryPassword() {
        return this.registryPassword;
    }

    public ModifyAIDBClusterModelRequest setRegistryUsername(String registryUsername) {
        this.registryUsername = registryUsername;
        return this;
    }
    public String getRegistryUsername() {
        return this.registryUsername;
    }

    public ModifyAIDBClusterModelRequest setRemoveEnvironmentVariables(java.util.List<String> removeEnvironmentVariables) {
        this.removeEnvironmentVariables = removeEnvironmentVariables;
        return this;
    }
    public java.util.List<String> getRemoveEnvironmentVariables() {
        return this.removeEnvironmentVariables;
    }

    public ModifyAIDBClusterModelRequest setResetInstanceOverride(Boolean resetInstanceOverride) {
        this.resetInstanceOverride = resetInstanceOverride;
        return this;
    }
    public Boolean getResetInstanceOverride() {
        return this.resetInstanceOverride;
    }

    public ModifyAIDBClusterModelRequest setRestartMode(String restartMode) {
        this.restartMode = restartMode;
        return this;
    }
    public String getRestartMode() {
        return this.restartMode;
    }

    public ModifyAIDBClusterModelRequest setScope(String scope) {
        this.scope = scope;
        return this;
    }
    public String getScope() {
        return this.scope;
    }

    public ModifyAIDBClusterModelRequest setUserImage(String userImage) {
        this.userImage = userImage;
        return this;
    }
    public String getUserImage() {
        return this.userImage;
    }

    public ModifyAIDBClusterModelRequest setWorkerBatchSize(Long workerBatchSize) {
        this.workerBatchSize = workerBatchSize;
        return this;
    }
    public Long getWorkerBatchSize() {
        return this.workerBatchSize;
    }

}
