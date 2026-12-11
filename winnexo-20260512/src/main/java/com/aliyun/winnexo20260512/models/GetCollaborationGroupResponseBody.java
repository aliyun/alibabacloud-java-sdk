// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetCollaborationGroupResponseBody extends TeaModel {
    /**
     * <p>The complete list of technical names of digital workers in the current workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;sales_assistant&quot;]</p>
     */
    @NameInMap("agentNames")
    public java.util.List<String> agentNames;

    /**
     * <p>The visible business scope configuration. This value is null if the scope is not configured.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;graphName&quot;:&quot;sales_graph&quot;,&quot;coreObjectType&quot;:&quot;opportunity&quot;,&quot;scopeMode&quot;:&quot;SPECIFIED&quot;,&quot;coreObjectIds&quot;:[&quot;opp_1001&quot;],&quot;coreAttributeNames&quot;:[&quot;name&quot;,&quot;stage&quot;],&quot;directRelations&quot;:[{&quot;targetObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}],&quot;indirectRelations&quot;:[{&quot;targetObjectType&quot;:&quot;customer&quot;,&quot;viaObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;,&quot;managed_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}],&quot;directAnalysisViews&quot;:[{&quot;analysisName&quot;:&quot;opportunity_summary&quot;,&quot;relationPath&quot;:[&quot;summarized_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}],&quot;mappingStatus&quot;:&quot;MAPPED&quot;,&quot;isComplete&quot;:true}</p>
     */
    @NameInMap("businessScope")
    public GetCollaborationGroupResponseBodyBusinessScope businessScope;

    /**
     * <p>The business status code. A string value of 200 is returned upon success. For failures, use the error code to identify the cause.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The ID of the collaboration workspace, such as cg_123456.</p>
     * 
     * <strong>example:</strong>
     * <p>cg_123456</p>
     */
    @NameInMap("collaborationGroupId")
    public String collaborationGroupId;

    /**
     * <p>The goal of the current workspace. This value is empty if the goal is not set.</p>
     * 
     * <strong>example:</strong>
     * <p>Follow up on key opportunities weekly</p>
     */
    @NameInMap("goal")
    public String goal;

    /**
     * <p>The description of the business execution result. In case of failure, it includes a description to help the caller locate the cause.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The name of the current workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales collaboration workspace</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The tracking ID of the request, which is used to troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>01900000-0000-7000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The current version of the scope configuration. The value is 0 if the scope is not configured.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("scopeVersion")
    public Long scopeVersion;

    /**
     * <p>The optimistic lock version of the workspace main table.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("version")
    public Long version;

    public static GetCollaborationGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCollaborationGroupResponseBody self = new GetCollaborationGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCollaborationGroupResponseBody setAgentNames(java.util.List<String> agentNames) {
        this.agentNames = agentNames;
        return this;
    }
    public java.util.List<String> getAgentNames() {
        return this.agentNames;
    }

    public GetCollaborationGroupResponseBody setBusinessScope(GetCollaborationGroupResponseBodyBusinessScope businessScope) {
        this.businessScope = businessScope;
        return this;
    }
    public GetCollaborationGroupResponseBodyBusinessScope getBusinessScope() {
        return this.businessScope;
    }

    public GetCollaborationGroupResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetCollaborationGroupResponseBody setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public GetCollaborationGroupResponseBody setGoal(String goal) {
        this.goal = goal;
        return this;
    }
    public String getGoal() {
        return this.goal;
    }

    public GetCollaborationGroupResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetCollaborationGroupResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetCollaborationGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCollaborationGroupResponseBody setScopeVersion(Long scopeVersion) {
        this.scopeVersion = scopeVersion;
        return this;
    }
    public Long getScopeVersion() {
        return this.scopeVersion;
    }

    public GetCollaborationGroupResponseBody setVersion(Long version) {
        this.version = version;
        return this;
    }
    public Long getVersion() {
        return this.version;
    }

    public static class GetCollaborationGroupResponseBodyBusinessScopeDirectAnalysisViews extends TeaModel {
        /**
         * <p>The technical name of the directly associated analysis view.</p>
         * 
         * <strong>example:</strong>
         * <p>opportunity_summary</p>
         */
        @NameInMap("analysisName")
        public String analysisName;

        /**
         * <p>The technical names of the attributes that are allowed to be accessed in this analysis view.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;name&quot;]</p>
         */
        @NameInMap("attributeNames")
        public java.util.List<String> attributeNames;

        /**
         * <p>The technical name of the one-hop relationship from the core object to the analysis view.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;summarized_by&quot;]</p>
         */
        @NameInMap("relationPath")
        public java.util.List<String> relationPath;

        public static GetCollaborationGroupResponseBodyBusinessScopeDirectAnalysisViews build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupResponseBodyBusinessScopeDirectAnalysisViews self = new GetCollaborationGroupResponseBodyBusinessScopeDirectAnalysisViews();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupResponseBodyBusinessScopeDirectAnalysisViews setAnalysisName(String analysisName) {
            this.analysisName = analysisName;
            return this;
        }
        public String getAnalysisName() {
            return this.analysisName;
        }

        public GetCollaborationGroupResponseBodyBusinessScopeDirectAnalysisViews setAttributeNames(java.util.List<String> attributeNames) {
            this.attributeNames = attributeNames;
            return this;
        }
        public java.util.List<String> getAttributeNames() {
            return this.attributeNames;
        }

        public GetCollaborationGroupResponseBodyBusinessScopeDirectAnalysisViews setRelationPath(java.util.List<String> relationPath) {
            this.relationPath = relationPath;
            return this;
        }
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

    }

    public static class GetCollaborationGroupResponseBodyBusinessScopeDirectRelations extends TeaModel {
        /**
         * <p>The technical names of the attributes that are allowed to be accessed for this target.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;name&quot;]</p>
         */
        @NameInMap("attributeNames")
        public java.util.List<String> attributeNames;

        /**
         * <p>The technical name of the one-hop relationship starting from the core object.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;belongs_to&quot;]</p>
         */
        @NameInMap("relationPath")
        public java.util.List<String> relationPath;

        /**
         * <p>The technical name of the directly associated object type.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("targetObjectType")
        public String targetObjectType;

        public static GetCollaborationGroupResponseBodyBusinessScopeDirectRelations build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupResponseBodyBusinessScopeDirectRelations self = new GetCollaborationGroupResponseBodyBusinessScopeDirectRelations();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupResponseBodyBusinessScopeDirectRelations setAttributeNames(java.util.List<String> attributeNames) {
            this.attributeNames = attributeNames;
            return this;
        }
        public java.util.List<String> getAttributeNames() {
            return this.attributeNames;
        }

        public GetCollaborationGroupResponseBodyBusinessScopeDirectRelations setRelationPath(java.util.List<String> relationPath) {
            this.relationPath = relationPath;
            return this;
        }
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        public GetCollaborationGroupResponseBodyBusinessScopeDirectRelations setTargetObjectType(String targetObjectType) {
            this.targetObjectType = targetObjectType;
            return this;
        }
        public String getTargetObjectType() {
            return this.targetObjectType;
        }

    }

    public static class GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations extends TeaModel {
        /**
         * <p>The technical names of the attributes that are allowed to be accessed for this target.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;name&quot;]</p>
         */
        @NameInMap("attributeNames")
        public java.util.List<String> attributeNames;

        /**
         * <p>The technical name of the two-hop relationship starting from the core object and passing through an intermediate object.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;belongs_to&quot;,&quot;managed_by&quot;]</p>
         */
        @NameInMap("relationPath")
        public java.util.List<String> relationPath;

        /**
         * <p>The technical name of the indirectly associated object type.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("targetObjectType")
        public String targetObjectType;

        /**
         * <p>The technical name of the intermediate object type that has been selected for direct association.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("viaObjectType")
        public String viaObjectType;

        public static GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations self = new GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations setAttributeNames(java.util.List<String> attributeNames) {
            this.attributeNames = attributeNames;
            return this;
        }
        public java.util.List<String> getAttributeNames() {
            return this.attributeNames;
        }

        public GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations setRelationPath(java.util.List<String> relationPath) {
            this.relationPath = relationPath;
            return this;
        }
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        public GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations setTargetObjectType(String targetObjectType) {
            this.targetObjectType = targetObjectType;
            return this;
        }
        public String getTargetObjectType() {
            return this.targetObjectType;
        }

        public GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations setViaObjectType(String viaObjectType) {
            this.viaObjectType = viaObjectType;
            return this;
        }
        public String getViaObjectType() {
            return this.viaObjectType;
        }

    }

    public static class GetCollaborationGroupResponseBodyBusinessScope extends TeaModel {
        /**
         * <p>The whitelist of technical names for the attributes of the core object.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;name&quot;,&quot;stage&quot;]</p>
         */
        @NameInMap("coreAttributeNames")
        public java.util.List<String> coreAttributeNames;

        /**
         * <p>In SPECIFIED mode, pass 1 to 200 distinct core object IDs. In ALL mode, pass an empty array or omit this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;opp_1001&quot;]</p>
         */
        @NameInMap("coreObjectIds")
        public java.util.List<String> coreObjectIds;

        /**
         * <p>The technical name of the core object type for the business scope.</p>
         * 
         * <strong>example:</strong>
         * <p>opportunity</p>
         */
        @NameInMap("coreObjectType")
        public String coreObjectType;

        /**
         * <p>The directly associated analysis views. If omitted, it is treated as an empty list.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;analysisName&quot;:&quot;opportunity_summary&quot;,&quot;relationPath&quot;:[&quot;summarized_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
         */
        @NameInMap("directAnalysisViews")
        public java.util.List<GetCollaborationGroupResponseBodyBusinessScopeDirectAnalysisViews> directAnalysisViews;

        /**
         * <p>The direct association configuration. If omitted, it is treated as an empty list.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;targetObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
         */
        @NameInMap("directRelations")
        public java.util.List<GetCollaborationGroupResponseBodyBusinessScopeDirectRelations> directRelations;

        /**
         * <p>The technical name of the published semantic graph.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_graph</p>
         */
        @NameInMap("graphName")
        public String graphName;

        /**
         * <p>The indirect association configuration. If omitted, it is treated as an empty list.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;targetObjectType&quot;:&quot;customer&quot;,&quot;viaObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;,&quot;managed_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
         */
        @NameInMap("indirectRelations")
        public java.util.List<GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations> indirectRelations;

        /**
         * <p>Indicates whether the scope can be fully read back. This can be used to construct a full save request.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isComplete")
        public Boolean isComplete;

        /**
         * <p>The permission mapping status of the current configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>MAPPED</p>
         */
        @NameInMap("mappingStatus")
        public String mappingStatus;

        /**
         * <p>The scope mode. SPECIFIED indicates specified objects, and ALL indicates dynamically selecting all objects.</p>
         * 
         * <strong>example:</strong>
         * <p>SPECIFIED</p>
         */
        @NameInMap("scopeMode")
        public String scopeMode;

        public static GetCollaborationGroupResponseBodyBusinessScope build(java.util.Map<String, ?> map) throws Exception {
            GetCollaborationGroupResponseBodyBusinessScope self = new GetCollaborationGroupResponseBodyBusinessScope();
            return TeaModel.build(map, self);
        }

        public GetCollaborationGroupResponseBodyBusinessScope setCoreAttributeNames(java.util.List<String> coreAttributeNames) {
            this.coreAttributeNames = coreAttributeNames;
            return this;
        }
        public java.util.List<String> getCoreAttributeNames() {
            return this.coreAttributeNames;
        }

        public GetCollaborationGroupResponseBodyBusinessScope setCoreObjectIds(java.util.List<String> coreObjectIds) {
            this.coreObjectIds = coreObjectIds;
            return this;
        }
        public java.util.List<String> getCoreObjectIds() {
            return this.coreObjectIds;
        }

        public GetCollaborationGroupResponseBodyBusinessScope setCoreObjectType(String coreObjectType) {
            this.coreObjectType = coreObjectType;
            return this;
        }
        public String getCoreObjectType() {
            return this.coreObjectType;
        }

        public GetCollaborationGroupResponseBodyBusinessScope setDirectAnalysisViews(java.util.List<GetCollaborationGroupResponseBodyBusinessScopeDirectAnalysisViews> directAnalysisViews) {
            this.directAnalysisViews = directAnalysisViews;
            return this;
        }
        public java.util.List<GetCollaborationGroupResponseBodyBusinessScopeDirectAnalysisViews> getDirectAnalysisViews() {
            return this.directAnalysisViews;
        }

        public GetCollaborationGroupResponseBodyBusinessScope setDirectRelations(java.util.List<GetCollaborationGroupResponseBodyBusinessScopeDirectRelations> directRelations) {
            this.directRelations = directRelations;
            return this;
        }
        public java.util.List<GetCollaborationGroupResponseBodyBusinessScopeDirectRelations> getDirectRelations() {
            return this.directRelations;
        }

        public GetCollaborationGroupResponseBodyBusinessScope setGraphName(String graphName) {
            this.graphName = graphName;
            return this;
        }
        public String getGraphName() {
            return this.graphName;
        }

        public GetCollaborationGroupResponseBodyBusinessScope setIndirectRelations(java.util.List<GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations> indirectRelations) {
            this.indirectRelations = indirectRelations;
            return this;
        }
        public java.util.List<GetCollaborationGroupResponseBodyBusinessScopeIndirectRelations> getIndirectRelations() {
            return this.indirectRelations;
        }

        public GetCollaborationGroupResponseBodyBusinessScope setIsComplete(Boolean isComplete) {
            this.isComplete = isComplete;
            return this;
        }
        public Boolean getIsComplete() {
            return this.isComplete;
        }

        public GetCollaborationGroupResponseBodyBusinessScope setMappingStatus(String mappingStatus) {
            this.mappingStatus = mappingStatus;
            return this;
        }
        public String getMappingStatus() {
            return this.mappingStatus;
        }

        public GetCollaborationGroupResponseBodyBusinessScope setScopeMode(String scopeMode) {
            this.scopeMode = scopeMode;
            return this;
        }
        public String getScopeMode() {
            return this.scopeMode;
        }

    }

}
