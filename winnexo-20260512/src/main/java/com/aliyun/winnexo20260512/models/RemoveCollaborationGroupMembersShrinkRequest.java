// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class RemoveCollaborationGroupMembersShrinkRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. When using an application proxy identity, specify the proxied user by using opsUserId or opsUserCode based on the application configuration.</p>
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
     * <p>The platform user IDs of the human members. You can specify 1 to 1,000 IDs per request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;10101&quot;,&quot;10102&quot;]</p>
     */
    @NameInMap("memberUserIds")
    public String memberUserIdsShrink;

    /**
     * <p>The user code of the proxied user within the tenant. This parameter is used only when the application is configured to use the external user code proxy.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The WinNexo platform user ID of the proxied user. This parameter is used only when the application is configured to use the platform user ID proxy.</p>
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

    public static RemoveCollaborationGroupMembersShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveCollaborationGroupMembersShrinkRequest self = new RemoveCollaborationGroupMembersShrinkRequest();
        return TeaModel.build(map, self);
    }

    public RemoveCollaborationGroupMembersShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public RemoveCollaborationGroupMembersShrinkRequest setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public RemoveCollaborationGroupMembersShrinkRequest setMemberUserIdsShrink(String memberUserIdsShrink) {
        this.memberUserIdsShrink = memberUserIdsShrink;
        return this;
    }
    public String getMemberUserIdsShrink() {
        return this.memberUserIdsShrink;
    }

    public RemoveCollaborationGroupMembersShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public RemoveCollaborationGroupMembersShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public RemoveCollaborationGroupMembersShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
