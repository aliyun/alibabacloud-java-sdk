// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateCollaborationGroupShrinkRequest extends TeaModel {
    /**
     * <p>The technical names of the digital employees to bind. Submit 1 to 10 items.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;sales_assistant&quot;]</p>
     */
    @NameInMap("agentNames")
    public String agentNamesShrink;

    /**
     * <p>The platform application token issued by the console. When using the application proxy identity, specify the proxied user through opsUserId or opsUserCode based on the application configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The workspace goal. If omitted, no goal is set.</p>
     * 
     * <strong>example:</strong>
     * <p>Follow up on key opportunities weekly</p>
     */
    @NameInMap("goal")
    public String goal;

    /**
     * <p>The platform user IDs of additional human members.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;10101&quot;,&quot;10102&quot;]</p>
     */
    @NameInMap("memberUserIds")
    public String memberUserIdsShrink;

    /**
     * <p>The workspace name. The length must be 1 to 128 characters after leading and trailing whitespaces are removed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales collaboration workspace</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The user code of the proxied user within the tenant. Use this parameter only when the application is configured to proxy by external user code.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The WinNexo platform user ID of the proxied user. Use this parameter only when the application is configured to proxy by platform user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The ID of the target tenant. The caller must have access permissions for the target tenant. If omitted, a valid tenant is resolved based on existing identity rules.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static CreateCollaborationGroupShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCollaborationGroupShrinkRequest self = new CreateCollaborationGroupShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateCollaborationGroupShrinkRequest setAgentNamesShrink(String agentNamesShrink) {
        this.agentNamesShrink = agentNamesShrink;
        return this;
    }
    public String getAgentNamesShrink() {
        return this.agentNamesShrink;
    }

    public CreateCollaborationGroupShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public CreateCollaborationGroupShrinkRequest setGoal(String goal) {
        this.goal = goal;
        return this;
    }
    public String getGoal() {
        return this.goal;
    }

    public CreateCollaborationGroupShrinkRequest setMemberUserIdsShrink(String memberUserIdsShrink) {
        this.memberUserIdsShrink = memberUserIdsShrink;
        return this;
    }
    public String getMemberUserIdsShrink() {
        return this.memberUserIdsShrink;
    }

    public CreateCollaborationGroupShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateCollaborationGroupShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public CreateCollaborationGroupShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public CreateCollaborationGroupShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
