// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class UpdateAgentShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the digital employee. Use a decimal string.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("agentId")
    public String agentId;

    /**
     * <p>The platform application token issued by the console. When using the application proxy identity, specify the proxied user through opsUserId or opsUserCode based on the application configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The avatar URL of the digital employee. You can pass an empty string to restore the default avatar during editing.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/agent-avatar.png">https://example.com/agent-avatar.png</a></p>
     */
    @NameInMap("avatarUrl")
    public String avatarUrl;

    /**
     * <p>The list of business analysis references. When modifying the graph object configuration, this list must be submitted together with the primary object type, related objects, and business logic.</p>
     */
    @NameInMap("businessAnalysis")
    public String businessAnalysisShrink;

    /**
     * <p>The list of business logic references. When modifying the graph object configuration, this list must be submitted together with the primary object type, related objects, and business analysis.</p>
     */
    @NameInMap("businessLogics")
    public String businessLogicsShrink;

    /**
     * <p>Pass true to remove the department affiliation. You must not pass departmentId at the same time.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("clearDepartment")
    public Boolean clearDepartment;

    /**
     * <p>The list of associated application connection codes. Pass an empty array to clear explicit bindings.</p>
     */
    @NameInMap("connectionCodes")
    public String connectionCodesShrink;

    /**
     * <p>The ID of a valid position department in the current tenant. Use a decimal string. This parameter is mutually exclusive with setting clearDepartment to true.</p>
     * 
     * <strong>example:</strong>
     * <p>101</p>
     */
    @NameInMap("departmentId")
    public String departmentId;

    /**
     * <p>The business description of the digital employee. You can pass an empty string to clear it during editing.</p>
     * 
     * <strong>example:</strong>
     * <p>Compile sales weekly reports</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The unique display name of the digital employee within the tenant. Maximum length: 100 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales Assistant</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The technical name of the published graph. You can establish a binding for an employee who is not yet bound to a graph. If already bound, you can only pass the original technical name of the graph.</p>
     * 
     * <strong>example:</strong>
     * <p>sales_graph</p>
     */
    @NameInMap("graphName")
    public String graphName;

    /**
     * <p>The responsibilities or job description of the digital employee. You can pass an empty string to clear it during editing.</p>
     * 
     * <strong>example:</strong>
     * <p>Follow up on sales opportunities</p>
     */
    @NameInMap("jobDescription")
    public String jobDescription;

    /**
     * <p>The list of explicitly bound enterprise knowledge base root directory IDs. Pass an empty array to clear the bindings.</p>
     */
    @NameInMap("linkedDirectories")
    public String linkedDirectoriesShrink;

    /**
     * <p>The user code of the proxied user within the tenant. This parameter is used only when the proxy identity type of the application is source_uid.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The WinNexo user ID of the proxied user. This parameter is used only when the proxy identity type of the application is winnexo_uid.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The technical name of the primary object type in the graph. When modifying the primary object, related objects, business logic, or business analysis, you must provide primaryObjectType, relationObjectTypes, businessLogics, and businessAnalysis simultaneously.</p>
     * 
     * <strong>example:</strong>
     * <p>customer</p>
     */
    @NameInMap("primaryObjectType")
    public String primaryObjectType;

    /**
     * <p>The list of skill codes recommended for display, up to 6 items. The skills must be enabled and should be enterprise-public skills or skills already bound to the employee. You can pass an empty array to clear explicit recommendation configurations.</p>
     */
    @NameInMap("recommendedSkills")
    public String recommendedSkillsShrink;

    /**
     * <p>The list of technical names for related object types. When modifying the graph object configuration, this list must be submitted together with the primary object type, business logic, and business analysis. An empty list follows the graph derivation rules.</p>
     */
    @NameInMap("relationObjectTypes")
    public String relationObjectTypesShrink;

    /**
     * <p>The list of associated skill codes. You can pass an empty array to remove explicit skill bindings. When changing associated skills, the system removes invalid recommended skill configurations.</p>
     */
    @NameInMap("skills")
    public String skillsShrink;

    /**
     * <p>The ID of the target tenant. If omitted, the default tenant of the caller is used. The caller must have access permissions for the tenant.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static UpdateAgentShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAgentShrinkRequest self = new UpdateAgentShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAgentShrinkRequest setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }
    public String getAgentId() {
        return this.agentId;
    }

    public UpdateAgentShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public UpdateAgentShrinkRequest setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public UpdateAgentShrinkRequest setBusinessAnalysisShrink(String businessAnalysisShrink) {
        this.businessAnalysisShrink = businessAnalysisShrink;
        return this;
    }
    public String getBusinessAnalysisShrink() {
        return this.businessAnalysisShrink;
    }

    public UpdateAgentShrinkRequest setBusinessLogicsShrink(String businessLogicsShrink) {
        this.businessLogicsShrink = businessLogicsShrink;
        return this;
    }
    public String getBusinessLogicsShrink() {
        return this.businessLogicsShrink;
    }

    public UpdateAgentShrinkRequest setClearDepartment(Boolean clearDepartment) {
        this.clearDepartment = clearDepartment;
        return this;
    }
    public Boolean getClearDepartment() {
        return this.clearDepartment;
    }

    public UpdateAgentShrinkRequest setConnectionCodesShrink(String connectionCodesShrink) {
        this.connectionCodesShrink = connectionCodesShrink;
        return this;
    }
    public String getConnectionCodesShrink() {
        return this.connectionCodesShrink;
    }

    public UpdateAgentShrinkRequest setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
        return this;
    }
    public String getDepartmentId() {
        return this.departmentId;
    }

    public UpdateAgentShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateAgentShrinkRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateAgentShrinkRequest setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public UpdateAgentShrinkRequest setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
        return this;
    }
    public String getJobDescription() {
        return this.jobDescription;
    }

    public UpdateAgentShrinkRequest setLinkedDirectoriesShrink(String linkedDirectoriesShrink) {
        this.linkedDirectoriesShrink = linkedDirectoriesShrink;
        return this;
    }
    public String getLinkedDirectoriesShrink() {
        return this.linkedDirectoriesShrink;
    }

    public UpdateAgentShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public UpdateAgentShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public UpdateAgentShrinkRequest setPrimaryObjectType(String primaryObjectType) {
        this.primaryObjectType = primaryObjectType;
        return this;
    }
    public String getPrimaryObjectType() {
        return this.primaryObjectType;
    }

    public UpdateAgentShrinkRequest setRecommendedSkillsShrink(String recommendedSkillsShrink) {
        this.recommendedSkillsShrink = recommendedSkillsShrink;
        return this;
    }
    public String getRecommendedSkillsShrink() {
        return this.recommendedSkillsShrink;
    }

    public UpdateAgentShrinkRequest setRelationObjectTypesShrink(String relationObjectTypesShrink) {
        this.relationObjectTypesShrink = relationObjectTypesShrink;
        return this;
    }
    public String getRelationObjectTypesShrink() {
        return this.relationObjectTypesShrink;
    }

    public UpdateAgentShrinkRequest setSkillsShrink(String skillsShrink) {
        this.skillsShrink = skillsShrink;
        return this;
    }
    public String getSkillsShrink() {
        return this.skillsShrink;
    }

    public UpdateAgentShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
