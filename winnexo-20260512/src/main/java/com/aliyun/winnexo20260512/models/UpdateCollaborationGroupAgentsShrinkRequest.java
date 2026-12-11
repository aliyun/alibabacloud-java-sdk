// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class UpdateCollaborationGroupAgentsShrinkRequest extends TeaModel {
    /**
     * <p>The technical names of the digital employees. Submit 1 to 10 items.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;sales_assistant&quot;]</p>
     */
    @NameInMap("agentNames")
    public String agentNamesShrink;

    /**
     * <p>The platform application token issued by the console. When using the application proxy identity, specify the proxied user by using opsUserId or opsUserCode based on the application configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The ID of the collaboration workspace, such as cg_123456.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cg_123456</p>
     */
    @NameInMap("collaborationGroupId")
    public String collaborationGroupId;

    /**
     * <p>The workspace version in the management summary.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("expectedVersion")
    public Long expectedVersion;

    /**
     * <p>The user code of the proxied user within the tenant. This parameter is used only when the application is configured to proxy by external user code.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The WinNexo platform user ID of the proxied user. This parameter is used only when the application is configured to proxy by platform user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The ID of the target tenant. The caller must have access permissions for the target tenant. If this parameter is omitted, a valid tenant is resolved based on existing identity rules.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static UpdateCollaborationGroupAgentsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCollaborationGroupAgentsShrinkRequest self = new UpdateCollaborationGroupAgentsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCollaborationGroupAgentsShrinkRequest setAgentNamesShrink(String agentNamesShrink) {
        this.agentNamesShrink = agentNamesShrink;
        return this;
    }
    public String getAgentNamesShrink() {
        return this.agentNamesShrink;
    }

    public UpdateCollaborationGroupAgentsShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public UpdateCollaborationGroupAgentsShrinkRequest setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public UpdateCollaborationGroupAgentsShrinkRequest setExpectedVersion(Long expectedVersion) {
        this.expectedVersion = expectedVersion;
        return this;
    }
    public Long getExpectedVersion() {
        return this.expectedVersion;
    }

    public UpdateCollaborationGroupAgentsShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public UpdateCollaborationGroupAgentsShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public UpdateCollaborationGroupAgentsShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
