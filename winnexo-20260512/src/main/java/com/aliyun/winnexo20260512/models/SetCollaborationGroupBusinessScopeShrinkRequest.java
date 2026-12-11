// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SetCollaborationGroupBusinessScopeShrinkRequest extends TeaModel {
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
    public String coreAttributeNamesShrink;

    /**
     * <p>For the specified mode, pass 1 to 200 distinct core object IDs. For the ALL mode, pass an empty array or omit this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;opp_1001&quot;]</p>
     */
    @NameInMap("coreObjectIds")
    public String coreObjectIdsShrink;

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
    public String directAnalysisViewsShrink;

    /**
     * <p>The direct association configurations. If omitted, this is processed as an empty list.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;targetObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
     */
    @NameInMap("directRelations")
    public String directRelationsShrink;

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
    public String indirectRelationsShrink;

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

    public static SetCollaborationGroupBusinessScopeShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SetCollaborationGroupBusinessScopeShrinkRequest self = new SetCollaborationGroupBusinessScopeShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setCoreAttributeNamesShrink(String coreAttributeNamesShrink) {
        this.coreAttributeNamesShrink = coreAttributeNamesShrink;
        return this;
    }
    public String getCoreAttributeNamesShrink() {
        return this.coreAttributeNamesShrink;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setCoreObjectIdsShrink(String coreObjectIdsShrink) {
        this.coreObjectIdsShrink = coreObjectIdsShrink;
        return this;
    }
    public String getCoreObjectIdsShrink() {
        return this.coreObjectIdsShrink;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setCoreObjectType(String coreObjectType) {
        this.coreObjectType = coreObjectType;
        return this;
    }
    public String getCoreObjectType() {
        return this.coreObjectType;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setDirectAnalysisViewsShrink(String directAnalysisViewsShrink) {
        this.directAnalysisViewsShrink = directAnalysisViewsShrink;
        return this;
    }
    public String getDirectAnalysisViewsShrink() {
        return this.directAnalysisViewsShrink;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setDirectRelationsShrink(String directRelationsShrink) {
        this.directRelationsShrink = directRelationsShrink;
        return this;
    }
    public String getDirectRelationsShrink() {
        return this.directRelationsShrink;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setExpectedScopeVersion(Long expectedScopeVersion) {
        this.expectedScopeVersion = expectedScopeVersion;
        return this;
    }
    public Long getExpectedScopeVersion() {
        return this.expectedScopeVersion;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setIndirectRelationsShrink(String indirectRelationsShrink) {
        this.indirectRelationsShrink = indirectRelationsShrink;
        return this;
    }
    public String getIndirectRelationsShrink() {
        return this.indirectRelationsShrink;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setScopeMode(String scopeMode) {
        this.scopeMode = scopeMode;
        return this;
    }
    public String getScopeMode() {
        return this.scopeMode;
    }

    public SetCollaborationGroupBusinessScopeShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
