// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateProjectRequest extends TeaModel {
    /**
     * <p>The description of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>Financial analysis group project data development</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Specifies whether to enable an independent development environment. Set this parameter to true to upgrade a workspace in basic mode to standard mode and enable an independent development environment. The development environment of a workspace in standard mode cannot be disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DevEnvironmentEnabled")
    public Boolean devEnvironmentEnabled;

    /**
     * <p>Specifies whether to disable the development role. Set this parameter to false to enable the development role, which allows users to edit workflows and code. After the development role is enabled, it cannot be disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DevRoleDisabled")
    public Boolean devRoleDisabled;

    /**
     * <p>The display name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>Sora financial analysis Space</p>
     */
    @NameInMap("DisplayName")
    public String displayName;

    /**
     * <p>The ID of the DataWorks workspace to update. You can obtain the ID from the PagingInfo.Projects[].Id field in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListProjects">ListProjects</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>Specifies whether to enable Platform for AI (PAI) task scheduling. A value of true indicates that PAI task scheduling is enabled. A value of false indicates that PAI task scheduling is disabled. Before you enable this feature for the first time, PAI must be activated for the current DataWorks tenant.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("PaiTaskEnabled")
    public Boolean paiTaskEnabled;

    /**
     * <p>Disables or enables the workspace. Valid values:</p>
     * <ul>
     * <li><p>Available: enables the workspace.</p>
     * </li>
     * <li><p>Forbidden: disables the workspace.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Forbidden</p>
     */
    @NameInMap("Status")
    public String status;

    public static UpdateProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateProjectRequest self = new UpdateProjectRequest();
        return TeaModel.build(map, self);
    }

    public UpdateProjectRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateProjectRequest setDevEnvironmentEnabled(Boolean devEnvironmentEnabled) {
        this.devEnvironmentEnabled = devEnvironmentEnabled;
        return this;
    }
    public Boolean getDevEnvironmentEnabled() {
        return this.devEnvironmentEnabled;
    }

    public UpdateProjectRequest setDevRoleDisabled(Boolean devRoleDisabled) {
        this.devRoleDisabled = devRoleDisabled;
        return this;
    }
    public Boolean getDevRoleDisabled() {
        return this.devRoleDisabled;
    }

    public UpdateProjectRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateProjectRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateProjectRequest setPaiTaskEnabled(Boolean paiTaskEnabled) {
        this.paiTaskEnabled = paiTaskEnabled;
        return this;
    }
    public Boolean getPaiTaskEnabled() {
        return this.paiTaskEnabled;
    }

    public UpdateProjectRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
