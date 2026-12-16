// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateCrossCloudExportPipelineRunShrinkRequest extends TeaModel {
    /**
     * <p>The cross-cloud deployment environment ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>101</p>
     */
    @NameInMap("DeploymentEnvironmentId")
    public Long deploymentEnvironmentId;

    /**
     * <p>The release notes.</p>
     * 
     * <strong>example:</strong>
     * <p>Export premium statistics</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the deployment package.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SIT to UAT</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The IDs of the top-level objects in the source workspace to be published. You can specify 1 to 100 IDs at a time. Each ID must contain non-whitespace characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;8600000000000000001&quot;]</p>
     */
    @NameInMap("ObjectIds")
    public String objectIdsShrink;

    /**
     * <p>The source workspace ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static CreateCrossCloudExportPipelineRunShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCrossCloudExportPipelineRunShrinkRequest self = new CreateCrossCloudExportPipelineRunShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateCrossCloudExportPipelineRunShrinkRequest setDeploymentEnvironmentId(Long deploymentEnvironmentId) {
        this.deploymentEnvironmentId = deploymentEnvironmentId;
        return this;
    }
    public Long getDeploymentEnvironmentId() {
        return this.deploymentEnvironmentId;
    }

    public CreateCrossCloudExportPipelineRunShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateCrossCloudExportPipelineRunShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateCrossCloudExportPipelineRunShrinkRequest setObjectIdsShrink(String objectIdsShrink) {
        this.objectIdsShrink = objectIdsShrink;
        return this;
    }
    public String getObjectIdsShrink() {
        return this.objectIdsShrink;
    }

    public CreateCrossCloudExportPipelineRunShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
