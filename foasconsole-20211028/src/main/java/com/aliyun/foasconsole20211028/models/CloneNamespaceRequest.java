// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class CloneNamespaceRequest extends TeaModel {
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
    public java.util.List<String> deploymentIds;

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
    public java.util.List<String> selectedCloneTypes;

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

    public static CloneNamespaceRequest build(java.util.Map<String, ?> map) throws Exception {
        CloneNamespaceRequest self = new CloneNamespaceRequest();
        return TeaModel.build(map, self);
    }

    public CloneNamespaceRequest setCloneDeploymentWithState(Boolean cloneDeploymentWithState) {
        this.cloneDeploymentWithState = cloneDeploymentWithState;
        return this;
    }
    public Boolean getCloneDeploymentWithState() {
        return this.cloneDeploymentWithState;
    }

    public CloneNamespaceRequest setCloneType(String cloneType) {
        this.cloneType = cloneType;
        return this;
    }
    public String getCloneType() {
        return this.cloneType;
    }

    public CloneNamespaceRequest setCloneVersion(String cloneVersion) {
        this.cloneVersion = cloneVersion;
        return this;
    }
    public String getCloneVersion() {
        return this.cloneVersion;
    }

    public CloneNamespaceRequest setDeploymentCloneType(String deploymentCloneType) {
        this.deploymentCloneType = deploymentCloneType;
        return this;
    }
    public String getDeploymentCloneType() {
        return this.deploymentCloneType;
    }

    public CloneNamespaceRequest setDeploymentIds(java.util.List<String> deploymentIds) {
        this.deploymentIds = deploymentIds;
        return this;
    }
    public java.util.List<String> getDeploymentIds() {
        return this.deploymentIds;
    }

    public CloneNamespaceRequest setErrorHandlingMode(String errorHandlingMode) {
        this.errorHandlingMode = errorHandlingMode;
        return this;
    }
    public String getErrorHandlingMode() {
        return this.errorHandlingMode;
    }

    public CloneNamespaceRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public CloneNamespaceRequest setRunningStreamDeploymentCloneMode(String runningStreamDeploymentCloneMode) {
        this.runningStreamDeploymentCloneMode = runningStreamDeploymentCloneMode;
        return this;
    }
    public String getRunningStreamDeploymentCloneMode() {
        return this.runningStreamDeploymentCloneMode;
    }

    public CloneNamespaceRequest setSelectedCloneTypes(java.util.List<String> selectedCloneTypes) {
        this.selectedCloneTypes = selectedCloneTypes;
        return this;
    }
    public java.util.List<String> getSelectedCloneTypes() {
        return this.selectedCloneTypes;
    }

    public CloneNamespaceRequest setSourceInstanceId(String sourceInstanceId) {
        this.sourceInstanceId = sourceInstanceId;
        return this;
    }
    public String getSourceInstanceId() {
        return this.sourceInstanceId;
    }

    public CloneNamespaceRequest setSourceNamespace(String sourceNamespace) {
        this.sourceNamespace = sourceNamespace;
        return this;
    }
    public String getSourceNamespace() {
        return this.sourceNamespace;
    }

    public CloneNamespaceRequest setTargetInstanceId(String targetInstanceId) {
        this.targetInstanceId = targetInstanceId;
        return this;
    }
    public String getTargetInstanceId() {
        return this.targetInstanceId;
    }

    public CloneNamespaceRequest setTargetNamespace(String targetNamespace) {
        this.targetNamespace = targetNamespace;
        return this;
    }
    public String getTargetNamespace() {
        return this.targetNamespace;
    }

}
