// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SetCollaborationGroupBusinessScopeRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. When using the application proxy identity, specify the proxied user through opsUserId or opsUserCode based on the application configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The ID of the collaboration space, such as cg_123456.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cg_123456</p>
     */
    @NameInMap("collaborationGroupId")
    public String collaborationGroupId;

    /**
     * <p>The whitelist of technical names for the attributes of the core object.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;name&quot;,&quot;stage&quot;]</p>
     */
    @NameInMap("coreAttributeNames")
    public java.util.List<String> coreAttributeNames;

    /**
     * <p>For the specified mode, pass 1 to 200 distinct core object IDs. For the ALL mode, pass an empty array or omit this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;opp_1001&quot;]</p>
     */
    @NameInMap("coreObjectIds")
    public java.util.List<String> coreObjectIds;

    /**
     * <p>The technical name of the core object type for the business scope.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>opportunity</p>
     */
    @NameInMap("coreObjectType")
    public String coreObjectType;

    /**
     * <p>The directly associated analysis views. If omitted, this is processed as an empty list.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;analysisName&quot;:&quot;opportunity_summary&quot;,&quot;relationPath&quot;:[&quot;summarized_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
     */
    @NameInMap("directAnalysisViews")
    public java.util.List<SetCollaborationGroupBusinessScopeRequestDirectAnalysisViews> directAnalysisViews;

    /**
     * <p>The direct association configurations. If omitted, this is processed as an empty list.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;targetObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
     */
    @NameInMap("directRelations")
    public java.util.List<SetCollaborationGroupBusinessScopeRequestDirectRelations> directRelations;

    /**
     * <p>The current scope version. Pass 0 for the initial setup.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("expectedScopeVersion")
    public Long expectedScopeVersion;

    /**
     * <p>The technical name of the published semantic graph.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sales_graph</p>
     */
    @NameInMap("graphName")
    public String graphName;

    /**
     * <p>The indirect association configurations. If omitted, this is processed as an empty list.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;targetObjectType&quot;:&quot;customer&quot;,&quot;viaObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;,&quot;managed_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
     */
    @NameInMap("indirectRelations")
    public java.util.List<SetCollaborationGroupBusinessScopeRequestIndirectRelations> indirectRelations;

    /**
     * <p>The user code of the proxied user within the tenant. Used only when the application is configured to proxy by external user code.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The WinNexo platform user ID of the proxied user. Used only when the application is configured to proxy by platform user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The scope mode. Valid values:</p>
     * <ul>
     * <li>SPECIFIED: specified objects.</li>
     * <li>ALL: all objects dynamically selected.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SPECIFIED</p>
     */
    @NameInMap("scopeMode")
    public String scopeMode;

    /**
     * <p>The ID of the target tenant. The caller must have access permissions for the target tenant. If omitted, the valid tenant is resolved based on existing identity rules.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static SetCollaborationGroupBusinessScopeRequest build(java.util.Map<String, ?> map) throws Exception {
        SetCollaborationGroupBusinessScopeRequest self = new SetCollaborationGroupBusinessScopeRequest();
        return TeaModel.build(map, self);
    }

    public SetCollaborationGroupBusinessScopeRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public SetCollaborationGroupBusinessScopeRequest setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public SetCollaborationGroupBusinessScopeRequest setCoreAttributeNames(java.util.List<String> coreAttributeNames) {
        this.coreAttributeNames = coreAttributeNames;
        return this;
    }
    public java.util.List<String> getCoreAttributeNames() {
        return this.coreAttributeNames;
    }

    public SetCollaborationGroupBusinessScopeRequest setCoreObjectIds(java.util.List<String> coreObjectIds) {
        this.coreObjectIds = coreObjectIds;
        return this;
    }
    public java.util.List<String> getCoreObjectIds() {
        return this.coreObjectIds;
    }

    public SetCollaborationGroupBusinessScopeRequest setCoreObjectType(String coreObjectType) {
        this.coreObjectType = coreObjectType;
        return this;
    }
    public String getCoreObjectType() {
        return this.coreObjectType;
    }

    public SetCollaborationGroupBusinessScopeRequest setDirectAnalysisViews(java.util.List<SetCollaborationGroupBusinessScopeRequestDirectAnalysisViews> directAnalysisViews) {
        this.directAnalysisViews = directAnalysisViews;
        return this;
    }
    public java.util.List<SetCollaborationGroupBusinessScopeRequestDirectAnalysisViews> getDirectAnalysisViews() {
        return this.directAnalysisViews;
    }

    public SetCollaborationGroupBusinessScopeRequest setDirectRelations(java.util.List<SetCollaborationGroupBusinessScopeRequestDirectRelations> directRelations) {
        this.directRelations = directRelations;
        return this;
    }
    public java.util.List<SetCollaborationGroupBusinessScopeRequestDirectRelations> getDirectRelations() {
        return this.directRelations;
    }

    public SetCollaborationGroupBusinessScopeRequest setExpectedScopeVersion(Long expectedScopeVersion) {
        this.expectedScopeVersion = expectedScopeVersion;
        return this;
    }
    public Long getExpectedScopeVersion() {
        return this.expectedScopeVersion;
    }

    public SetCollaborationGroupBusinessScopeRequest setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public SetCollaborationGroupBusinessScopeRequest setIndirectRelations(java.util.List<SetCollaborationGroupBusinessScopeRequestIndirectRelations> indirectRelations) {
        this.indirectRelations = indirectRelations;
        return this;
    }
    public java.util.List<SetCollaborationGroupBusinessScopeRequestIndirectRelations> getIndirectRelations() {
        return this.indirectRelations;
    }

    public SetCollaborationGroupBusinessScopeRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public SetCollaborationGroupBusinessScopeRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public SetCollaborationGroupBusinessScopeRequest setScopeMode(String scopeMode) {
        this.scopeMode = scopeMode;
        return this;
    }
    public String getScopeMode() {
        return this.scopeMode;
    }

    public SetCollaborationGroupBusinessScopeRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public static class SetCollaborationGroupBusinessScopeRequestDirectAnalysisViews extends TeaModel {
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
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;name&quot;]</p>
         */
        @NameInMap("attributeNames")
        public java.util.List<String> attributeNames;

        /**
         * <p>The technical name of the one-hop relation path from the core object to the analysis view.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;summarized_by&quot;]</p>
         */
        @NameInMap("relationPath")
        public java.util.List<String> relationPath;

        public static SetCollaborationGroupBusinessScopeRequestDirectAnalysisViews build(java.util.Map<String, ?> map) throws Exception {
            SetCollaborationGroupBusinessScopeRequestDirectAnalysisViews self = new SetCollaborationGroupBusinessScopeRequestDirectAnalysisViews();
            return TeaModel.build(map, self);
        }

        public SetCollaborationGroupBusinessScopeRequestDirectAnalysisViews setAnalysisName(String analysisName) {
            this.analysisName = analysisName;
            return this;
        }
        public String getAnalysisName() {
            return this.analysisName;
        }

        public SetCollaborationGroupBusinessScopeRequestDirectAnalysisViews setAttributeNames(java.util.List<String> attributeNames) {
            this.attributeNames = attributeNames;
            return this;
        }
        public java.util.List<String> getAttributeNames() {
            return this.attributeNames;
        }

        public SetCollaborationGroupBusinessScopeRequestDirectAnalysisViews setRelationPath(java.util.List<String> relationPath) {
            this.relationPath = relationPath;
            return this;
        }
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

    }

    public static class SetCollaborationGroupBusinessScopeRequestDirectRelations extends TeaModel {
        /**
         * <p>The technical names of the attributes that are allowed to be accessed for this target.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;name&quot;]</p>
         */
        @NameInMap("attributeNames")
        public java.util.List<String> attributeNames;

        /**
         * <p>The technical name of the one-hop relation starting from the core object.</p>
         * <p>This parameter is required.</p>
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

        public static SetCollaborationGroupBusinessScopeRequestDirectRelations build(java.util.Map<String, ?> map) throws Exception {
            SetCollaborationGroupBusinessScopeRequestDirectRelations self = new SetCollaborationGroupBusinessScopeRequestDirectRelations();
            return TeaModel.build(map, self);
        }

        public SetCollaborationGroupBusinessScopeRequestDirectRelations setAttributeNames(java.util.List<String> attributeNames) {
            this.attributeNames = attributeNames;
            return this;
        }
        public java.util.List<String> getAttributeNames() {
            return this.attributeNames;
        }

        public SetCollaborationGroupBusinessScopeRequestDirectRelations setRelationPath(java.util.List<String> relationPath) {
            this.relationPath = relationPath;
            return this;
        }
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        public SetCollaborationGroupBusinessScopeRequestDirectRelations setTargetObjectType(String targetObjectType) {
            this.targetObjectType = targetObjectType;
            return this;
        }
        public String getTargetObjectType() {
            return this.targetObjectType;
        }

    }

    public static class SetCollaborationGroupBusinessScopeRequestIndirectRelations extends TeaModel {
        /**
         * <p>The technical names of the attributes that are allowed to be accessed for this target.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;name&quot;]</p>
         */
        @NameInMap("attributeNames")
        public java.util.List<String> attributeNames;

        /**
         * <p>The technical name of the two-hop relation starting from the core object and passing through an intermediate object.</p>
         * <p>This parameter is required.</p>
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
         * <p>The technical name of the intermediate object type that is selected for direct association.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("viaObjectType")
        public String viaObjectType;

        public static SetCollaborationGroupBusinessScopeRequestIndirectRelations build(java.util.Map<String, ?> map) throws Exception {
            SetCollaborationGroupBusinessScopeRequestIndirectRelations self = new SetCollaborationGroupBusinessScopeRequestIndirectRelations();
            return TeaModel.build(map, self);
        }

        public SetCollaborationGroupBusinessScopeRequestIndirectRelations setAttributeNames(java.util.List<String> attributeNames) {
            this.attributeNames = attributeNames;
            return this;
        }
        public java.util.List<String> getAttributeNames() {
            return this.attributeNames;
        }

        public SetCollaborationGroupBusinessScopeRequestIndirectRelations setRelationPath(java.util.List<String> relationPath) {
            this.relationPath = relationPath;
            return this;
        }
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        public SetCollaborationGroupBusinessScopeRequestIndirectRelations setTargetObjectType(String targetObjectType) {
            this.targetObjectType = targetObjectType;
            return this;
        }
        public String getTargetObjectType() {
            return this.targetObjectType;
        }

        public SetCollaborationGroupBusinessScopeRequestIndirectRelations setViaObjectType(String viaObjectType) {
            this.viaObjectType = viaObjectType;
            return this;
        }
        public String getViaObjectType() {
            return this.viaObjectType;
        }

    }

}
