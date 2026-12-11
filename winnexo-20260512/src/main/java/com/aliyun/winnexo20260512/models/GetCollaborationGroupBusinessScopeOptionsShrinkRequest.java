// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetCollaborationGroupBusinessScopeOptionsShrinkRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. If specified, the operation is executed as the user identified by opsUserId or opsUserCode.</p>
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
     * <p>The technical name of the core object type for the business scope. If omitted, only core object type candidates are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>opportunity</p>
     */
    @NameInMap("coreObjectType")
    public String coreObjectType;

    /**
     * <p>The selected direct relations. After submission, the two-hop candidates that can be further expanded and the corresponding attribute whitelist are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;targetObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;]}]</p>
     */
    @NameInMap("directRelations")
    public String directRelationsShrink;

    /**
     * <p>The technical name of the published semantic graph. If omitted, only configurable graphs are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>sales_graph</p>
     */
    @NameInMap("graphName")
    public String graphName;

    /**
     * <p>Specifies whether to return the attribute candidates for the core object, selected relations, and analysis views at the same time. Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("includeAttributeOptions")
    public Boolean includeAttributeOptions;

    /**
     * <p>The identifier value of the proxy user, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). Pass either this parameter or opsUserId. If both are passed, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The identifier value of the proxy user, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). Pass either this parameter or opsUserCode. If both are passed, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static GetCollaborationGroupBusinessScopeOptionsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCollaborationGroupBusinessScopeOptionsShrinkRequest self = new GetCollaborationGroupBusinessScopeOptionsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetCollaborationGroupBusinessScopeOptionsShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public GetCollaborationGroupBusinessScopeOptionsShrinkRequest setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public GetCollaborationGroupBusinessScopeOptionsShrinkRequest setCoreObjectType(String coreObjectType) {
        this.coreObjectType = coreObjectType;
        return this;
    }
    public String getCoreObjectType() {
        return this.coreObjectType;
    }

    public GetCollaborationGroupBusinessScopeOptionsShrinkRequest setDirectRelationsShrink(String directRelationsShrink) {
        this.directRelationsShrink = directRelationsShrink;
        return this;
    }
    public String getDirectRelationsShrink() {
        return this.directRelationsShrink;
    }

    public GetCollaborationGroupBusinessScopeOptionsShrinkRequest setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public GetCollaborationGroupBusinessScopeOptionsShrinkRequest setIncludeAttributeOptions(Boolean includeAttributeOptions) {
        this.includeAttributeOptions = includeAttributeOptions;
        return this;
    }
    public Boolean getIncludeAttributeOptions() {
        return this.includeAttributeOptions;
    }

    public GetCollaborationGroupBusinessScopeOptionsShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public GetCollaborationGroupBusinessScopeOptionsShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public GetCollaborationGroupBusinessScopeOptionsShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
