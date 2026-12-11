// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateAgentRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. When using the application proxy identity, specify the proxied user through opsUserId or opsUserCode based on the application configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The custom avatar URL of the digital employee. If omitted, the default avatar is used.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/agent-avatar.png">https://example.com/agent-avatar.png</a></p>
     */
    @NameInMap("avatarUrl")
    public String avatarUrl;

    /**
     * <p>The list of business analysis references, such as business.analysis.customer_sales.</p>
     */
    @NameInMap("businessAnalysis")
    public java.util.List<String> businessAnalysis;

    /**
     * <p>The list of business logic references, such as business.logic.customer_status.</p>
     */
    @NameInMap("businessLogics")
    public java.util.List<String> businessLogics;

    /**
     * <p>The list of application connection codes to be bound. The connections must be within the configurable scope of the current tenant.</p>
     */
    @NameInMap("connectionCodes")
    public java.util.List<String> connectionCodes;

    /**
     * <p>The ID of a valid department in the current tenant, represented as a decimal string.</p>
     * 
     * <strong>example:</strong>
     * <p>101</p>
     */
    @NameInMap("departmentId")
    public String departmentId;

    /**
     * <p>The business description of the digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>Compile weekly sales reports</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The unique display name of the digital employee in the tenant, with a maximum of 100 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales Assistant</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The technical name of the published graph. It can be omitted if no graph is bound, but must be provided when primaryObjectType is specified.</p>
     * 
     * <strong>example:</strong>
     * <p>sales_graph</p>
     */
    @NameInMap("graphName")
    public String graphName;

    /**
     * <p>The responsibilities or job description of the digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>Follow up on sales opportunities</p>
     */
    @NameInMap("jobDescription")
    public String jobDescription;

    /**
     * <p>The list of root directory IDs of the enterprise knowledge base to be bound. The directories must be within the configurable scope of the current tenant.</p>
     */
    @NameInMap("linkedDirectories")
    public java.util.List<String> linkedDirectories;

    /**
     * <p>The unique technical name of the digital employee in the tenant. It must start with a lowercase letter and can be followed by lowercase letters, digits, underscores, or hyphens, with a maximum of 100 characters. graph_schema_ is a reserved prefix for graphs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sales_assistant</p>
     */
    @NameInMap("operatingObjectName")
    public String operatingObjectName;

    /**
     * <p>The user code of the proxied user in the tenant. Used only when the proxy identity type of the application is source_uid.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The WinNexo user ID of the proxied user. Used only when the proxy identity type of the application is winnexo_uid.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The technical name of the primary object type in the graph. It must be provided when associated object types, business logics, or business analyses are specified.</p>
     * 
     * <strong>example:</strong>
     * <p>customer</p>
     */
    @NameInMap("primaryObjectType")
    public String primaryObjectType;

    /**
     * <p>The list of skill codes recommended for display, with a maximum of 6 items. The skills must be enabled and should be enterprise-public skills or skills already bound to the employee.</p>
     */
    @NameInMap("recommendedSkills")
    public java.util.List<String> recommendedSkills;

    /**
     * <p>The list of technical names for associated object types. An empty list follows the graph inference rules.</p>
     */
    @NameInMap("relationObjectTypes")
    public java.util.List<String> relationObjectTypes;

    /**
     * <p>The list of skill codes to be bound. The skills must be within the configurable scope of the current tenant.</p>
     */
    @NameInMap("skills")
    public java.util.List<String> skills;

    /**
     * <p>The ID of the target tenant. If omitted, the default tenant of the caller is used, and the caller must have access permissions for the tenant.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static CreateAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAgentRequest self = new CreateAgentRequest();
        return TeaModel.build(map, self);
    }

    public CreateAgentRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public CreateAgentRequest setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public CreateAgentRequest setBusinessAnalysis(java.util.List<String> businessAnalysis) {
        this.businessAnalysis = businessAnalysis;
        return this;
    }
    public java.util.List<String> getBusinessAnalysis() {
        return this.businessAnalysis;
    }

    public CreateAgentRequest setBusinessLogics(java.util.List<String> businessLogics) {
        this.businessLogics = businessLogics;
        return this;
    }
    public java.util.List<String> getBusinessLogics() {
        return this.businessLogics;
    }

    public CreateAgentRequest setConnectionCodes(java.util.List<String> connectionCodes) {
        this.connectionCodes = connectionCodes;
        return this;
    }
    public java.util.List<String> getConnectionCodes() {
        return this.connectionCodes;
    }

    public CreateAgentRequest setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
        return this;
    }
    public String getDepartmentId() {
        return this.departmentId;
    }

    public CreateAgentRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateAgentRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateAgentRequest setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public CreateAgentRequest setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
        return this;
    }
    public String getJobDescription() {
        return this.jobDescription;
    }

    public CreateAgentRequest setLinkedDirectories(java.util.List<String> linkedDirectories) {
        this.linkedDirectories = linkedDirectories;
        return this;
    }
    public java.util.List<String> getLinkedDirectories() {
        return this.linkedDirectories;
    }

    public CreateAgentRequest setOperatingObjectName(String operatingObjectName) {
        this.operatingObjectName = operatingObjectName;
        return this;
    }
    public String getOperatingObjectName() {
        return this.operatingObjectName;
    }

    public CreateAgentRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public CreateAgentRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public CreateAgentRequest setPrimaryObjectType(String primaryObjectType) {
        this.primaryObjectType = primaryObjectType;
        return this;
    }
    public String getPrimaryObjectType() {
        return this.primaryObjectType;
    }

    public CreateAgentRequest setRecommendedSkills(java.util.List<String> recommendedSkills) {
        this.recommendedSkills = recommendedSkills;
        return this;
    }
    public java.util.List<String> getRecommendedSkills() {
        return this.recommendedSkills;
    }

    public CreateAgentRequest setRelationObjectTypes(java.util.List<String> relationObjectTypes) {
        this.relationObjectTypes = relationObjectTypes;
        return this;
    }
    public java.util.List<String> getRelationObjectTypes() {
        return this.relationObjectTypes;
    }

    public CreateAgentRequest setSkills(java.util.List<String> skills) {
        this.skills = skills;
        return this;
    }
    public java.util.List<String> getSkills() {
        return this.skills;
    }

    public CreateAgentRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
