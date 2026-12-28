// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class CloneNamespaceShrinkRequest extends TeaModel {
    /**
     * <p>Specifies whether to clone stream jobs with state.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("CloneDeploymentWithState")
    public Boolean cloneDeploymentWithState;

    /**
     * <p>The clone type.</p>
     * 
     * <strong>example:</strong>
     * <p>PART</p>
     */
    @NameInMap("CloneType")
    public String cloneType;

    /**
     * <p>The version identifier in the clone configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>V2</p>
     */
    @NameInMap("CloneVersion")
    public String cloneVersion;

    /**
     * <p>The deployment clone type. Valid values: ALL, PART.</p>
     * 
     * <strong>example:</strong>
     * <p>ALL</p>
     */
    @NameInMap("DeploymentCloneType")
    public String deploymentCloneType;

    /**
     * <p>The IDs of the deployed jobs to clone.</p>
     */
    @NameInMap("DeploymentIds")
    public String deploymentIdsShrink;

    /**
     * <p>The error handling policy for cloning failures.</p>
     * 
     * <strong>example:</strong>
     * <p>SKIP</p>
     */
    @NameInMap("ErrorHandlingMode")
    public String errorHandlingMode;

    /**
     * <p>The region ID of the source and destination workspaces.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The clone mode for running stream jobs. Valid values: SKIP, DO_NOT_SKIP.</p>
     * 
     * <strong>example:</strong>
     * <p>SKIP</p>
     */
    @NameInMap("RunningStreamDeploymentCloneMode")
    public String runningStreamDeploymentCloneMode;

    /**
     * <p>The list of resource types selected for cloning.</p>
     */
    @NameInMap("SelectedCloneTypes")
    public String selectedCloneTypesShrink;

    /**
     * <p>The ID of the source workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>f-cn-wwo36qj****</p>
     */
    @NameInMap("SourceInstanceId")
    public String sourceInstanceId;

    /**
     * <p>The name of the source project.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>di-59084344584****</p>
     */
    @NameInMap("SourceNamespace")
    public String sourceNamespace;

    /**
     * <p>The ID of the destination workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>f-cn-wwo36qk****</p>
     */
    @NameInMap("TargetInstanceId")
    public String targetInstanceId;

    /**
     * <p>The name of the destination project.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>di-59084344585****</p>
     */
    @NameInMap("TargetNamespace")
    public String targetNamespace;

    public static CloneNamespaceShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CloneNamespaceShrinkRequest self = new CloneNamespaceShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CloneNamespaceShrinkRequest setCloneDeploymentWithState(Boolean cloneDeploymentWithState) {
        this.cloneDeploymentWithState = cloneDeploymentWithState;
        return this;
    }
    public Boolean getCloneDeploymentWithState() {
        return this.cloneDeploymentWithState;
    }

    public CloneNamespaceShrinkRequest setCloneType(String cloneType) {
        this.cloneType = cloneType;
        return this;
    }
    public String getCloneType() {
        return this.cloneType;
    }

    public CloneNamespaceShrinkRequest setCloneVersion(String cloneVersion) {
        this.cloneVersion = cloneVersion;
        return this;
    }
    public String getCloneVersion() {
        return this.cloneVersion;
    }

    public CloneNamespaceShrinkRequest setDeploymentCloneType(String deploymentCloneType) {
        this.deploymentCloneType = deploymentCloneType;
        return this;
    }
    public String getDeploymentCloneType() {
        return this.deploymentCloneType;
    }

    public CloneNamespaceShrinkRequest setDeploymentIdsShrink(String deploymentIdsShrink) {
        this.deploymentIdsShrink = deploymentIdsShrink;
        return this;
    }
    public String getDeploymentIdsShrink() {
        return this.deploymentIdsShrink;
    }

    public CloneNamespaceShrinkRequest setErrorHandlingMode(String errorHandlingMode) {
        this.errorHandlingMode = errorHandlingMode;
        return this;
    }
    public String getErrorHandlingMode() {
        return this.errorHandlingMode;
    }

    public CloneNamespaceShrinkRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public CloneNamespaceShrinkRequest setRunningStreamDeploymentCloneMode(String runningStreamDeploymentCloneMode) {
        this.runningStreamDeploymentCloneMode = runningStreamDeploymentCloneMode;
        return this;
    }
    public String getRunningStreamDeploymentCloneMode() {
        return this.runningStreamDeploymentCloneMode;
    }

    public CloneNamespaceShrinkRequest setSelectedCloneTypesShrink(String selectedCloneTypesShrink) {
        this.selectedCloneTypesShrink = selectedCloneTypesShrink;
        return this;
    }
    public String getSelectedCloneTypesShrink() {
        return this.selectedCloneTypesShrink;
    }

    public CloneNamespaceShrinkRequest setSourceInstanceId(String sourceInstanceId) {
        this.sourceInstanceId = sourceInstanceId;
        return this;
    }
    public String getSourceInstanceId() {
        return this.sourceInstanceId;
    }

    public CloneNamespaceShrinkRequest setSourceNamespace(String sourceNamespace) {
        this.sourceNamespace = sourceNamespace;
        return this;
    }
    public String getSourceNamespace() {
        return this.sourceNamespace;
    }

    public CloneNamespaceShrinkRequest setTargetInstanceId(String targetInstanceId) {
        this.targetInstanceId = targetInstanceId;
        return this;
    }
    public String getTargetInstanceId() {
        return this.targetInstanceId;
    }

    public CloneNamespaceShrinkRequest setTargetNamespace(String targetNamespace) {
        this.targetNamespace = targetNamespace;
        return this;
    }
    public String getTargetNamespace() {
        return this.targetNamespace;
    }

}
