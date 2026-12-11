// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetAgentResponseBody extends TeaModel {
    /**
     * <p>The ID of the digital worker, represented as a decimal string.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("agentId")
    public String agentId;

    /**
     * <p>The authorization mode for using the worker. SPECIFIED_USERS indicates specified users, and ALL_USERS indicates all users.</p>
     * 
     * <strong>example:</strong>
     * <p>SPECIFIED_USERS</p>
     */
    @NameInMap("authMode")
    public String authMode;

    /**
     * <p>The avatar URL of the digital worker. This field is an empty string if no custom avatar is set.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/agent-avatar.png">https://example.com/agent-avatar.png</a></p>
     */
    @NameInMap("avatarUrl")
    public String avatarUrl;

    /**
     * <p>The list of configured business analysis references.</p>
     */
    @NameInMap("businessAnalysis")
    public java.util.List<String> businessAnalysis;

    /**
     * <p>The list of configured business logic references.</p>
     */
    @NameInMap("businessLogics")
    public java.util.List<String> businessLogics;

    /**
     * <p>The business execution status code. The value is 200 if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The list of codes of associated application connections. If the name bindings of historical workers with the same name cannot be distinguished, this list does not return valid binding values.</p>
     */
    @NameInMap("connectionCodes")
    public java.util.List<String> connectionCodes;

    /**
     * <p>The ID of the valid position department to which the worker belongs, represented as a decimal string. This field is empty if the worker does not belong to a valid department.</p>
     * 
     * <strong>example:</strong>
     * <p>101</p>
     */
    @NameInMap("departmentId")
    public String departmentId;

    /**
     * <p>The business description of the digital worker.</p>
     * 
     * <strong>example:</strong>
     * <p>Compile weekly sales reports</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name of the digital worker.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales Assistant</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The creation time of the digital worker, in RFC 3339 format in the UTC time zone, ending with Z.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-24T04:30:00Z</p>
     */
    @NameInMap("gmtCreate")
    public String gmtCreate;

    /**
     * <p>The time when the digital worker was last modified, in RFC 3339 format in the UTC time zone, ending with Z.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-24T04:40:00Z</p>
     */
    @NameInMap("gmtModified")
    public String gmtModified;

    /**
     * <p>The technical name of the graph bound to the worker. This field is empty if no graph is bound.</p>
     * 
     * <strong>example:</strong>
     * <p>sales_graph</p>
     */
    @NameInMap("graphName")
    public String graphName;

    /**
     * <p>Indicates whether the digital worker is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("isActive")
    public Boolean isActive;

    /**
     * <p>The responsibility or job description of the digital worker.</p>
     * 
     * <strong>example:</strong>
     * <p>Follow up on sales opportunities</p>
     */
    @NameInMap("jobDescription")
    public String jobDescription;

    /**
     * <p>The list of root directory IDs of the enterprise knowledge base explicitly bound to the worker.</p>
     */
    @NameInMap("linkedDirectories")
    public java.util.List<String> linkedDirectories;

    /**
     * <p>The business result description.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The technical name of the digital worker.</p>
     * 
     * <strong>example:</strong>
     * <p>sales_assistant</p>
     */
    @NameInMap("operatingObjectName")
    public String operatingObjectName;

    /**
     * <p>The technical name of the configured primary object type.</p>
     * 
     * <strong>example:</strong>
     * <p>customer</p>
     */
    @NameInMap("primaryObjectType")
    public String primaryObjectType;

    /**
     * <p>The list of codes of skills recommended for display. If the name bindings of historical workers with the same name cannot be distinguished, this list does not return valid binding values.</p>
     */
    @NameInMap("recommendedSkills")
    public java.util.List<String> recommendedSkills;

    /**
     * <p>The list of technical names of associated object types.</p>
     */
    @NameInMap("relationObjectTypes")
    public java.util.List<String> relationObjectTypes;

    /**
     * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01900000-0000-7000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of codes of associated skills. If the name bindings of historical workers with the same name cannot be distinguished, this list does not return valid binding values.</p>
     */
    @NameInMap("skills")
    public java.util.List<String> skills;

    public static GetAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAgentResponseBody self = new GetAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAgentResponseBody setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }
    public String getAgentId() {
        return this.agentId;
    }

    public GetAgentResponseBody setAuthMode(String authMode) {
        this.authMode = authMode;
        return this;
    }
    public String getAuthMode() {
        return this.authMode;
    }

    public GetAgentResponseBody setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public GetAgentResponseBody setBusinessAnalysis(java.util.List<String> businessAnalysis) {
        this.businessAnalysis = businessAnalysis;
        return this;
    }
    public java.util.List<String> getBusinessAnalysis() {
        return this.businessAnalysis;
    }

    public GetAgentResponseBody setBusinessLogics(java.util.List<String> businessLogics) {
        this.businessLogics = businessLogics;
        return this;
    }
    public java.util.List<String> getBusinessLogics() {
        return this.businessLogics;
    }

    public GetAgentResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetAgentResponseBody setConnectionCodes(java.util.List<String> connectionCodes) {
        this.connectionCodes = connectionCodes;
        return this;
    }
    public java.util.List<String> getConnectionCodes() {
        return this.connectionCodes;
    }

    public GetAgentResponseBody setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
        return this;
    }
    public String getDepartmentId() {
        return this.departmentId;
    }

    public GetAgentResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetAgentResponseBody setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public GetAgentResponseBody setGmtCreate(String gmtCreate) {
        this.gmtCreate = gmtCreate;
        return this;
    }
    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public GetAgentResponseBody setGmtModified(String gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public String getGmtModified() {
        return this.gmtModified;
    }

    public GetAgentResponseBody setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public GetAgentResponseBody setIsActive(Boolean isActive) {
        this.isActive = isActive;
        return this;
    }
    public Boolean getIsActive() {
        return this.isActive;
    }

    public GetAgentResponseBody setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
        return this;
    }
    public String getJobDescription() {
        return this.jobDescription;
    }

    public GetAgentResponseBody setLinkedDirectories(java.util.List<String> linkedDirectories) {
        this.linkedDirectories = linkedDirectories;
        return this;
    }
    public java.util.List<String> getLinkedDirectories() {
        return this.linkedDirectories;
    }

    public GetAgentResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetAgentResponseBody setOperatingObjectName(String operatingObjectName) {
        this.operatingObjectName = operatingObjectName;
        return this;
    }
    public String getOperatingObjectName() {
        return this.operatingObjectName;
    }

    public GetAgentResponseBody setPrimaryObjectType(String primaryObjectType) {
        this.primaryObjectType = primaryObjectType;
        return this;
    }
    public String getPrimaryObjectType() {
        return this.primaryObjectType;
    }

    public GetAgentResponseBody setRecommendedSkills(java.util.List<String> recommendedSkills) {
        this.recommendedSkills = recommendedSkills;
        return this;
    }
    public java.util.List<String> getRecommendedSkills() {
        return this.recommendedSkills;
    }

    public GetAgentResponseBody setRelationObjectTypes(java.util.List<String> relationObjectTypes) {
        this.relationObjectTypes = relationObjectTypes;
        return this;
    }
    public java.util.List<String> getRelationObjectTypes() {
        return this.relationObjectTypes;
    }

    public GetAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAgentResponseBody setSkills(java.util.List<String> skills) {
        this.skills = skills;
        return this;
    }
    public java.util.List<String> getSkills() {
        return this.skills;
    }

}
