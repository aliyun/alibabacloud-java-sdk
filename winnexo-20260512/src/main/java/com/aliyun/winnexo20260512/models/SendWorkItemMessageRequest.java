// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SendWorkItemMessageRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. If specified, the operation is executed as the user identified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The collaboration space ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cg_9401</p>
     */
    @NameInMap("collaborationGroupId")
    public String collaborationGroupId;

    /**
     * <p>The body of the user message. The value cannot be empty and can be up to 32,768 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Compile a list of next steps based on our recent discussion</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>The conversation ID returned by the create free exploration operation. You must specify at least one of workItemId and conversationId. If both are specified, they must be consistent.</p>
     * 
     * <strong>example:</strong>
     * <p>01234567-89ab-4def-8123-456789abcdef</p>
     */
    @NameInMap("conversationId")
    public String conversationId;

    /**
     * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). You must specify either opsUserId or opsUserCode. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). You must specify either opsUserId or opsUserCode. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The tenant ID. If not specified, the default tenant of the caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>The free exploration work item ID. This parameter is compatible with the legacy-topic:<conversationId> format. You must specify at least one of workItemId and conversationId. If both are specified, they must point to the same session.</p>
     * 
     * <strong>example:</strong>
     * <p>wi_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("workItemId")
    public String workItemId;

    public static SendWorkItemMessageRequest build(java.util.Map<String, ?> map) throws Exception {
        SendWorkItemMessageRequest self = new SendWorkItemMessageRequest();
        return TeaModel.build(map, self);
    }

    public SendWorkItemMessageRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public SendWorkItemMessageRequest setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public SendWorkItemMessageRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public SendWorkItemMessageRequest setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public SendWorkItemMessageRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public SendWorkItemMessageRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public SendWorkItemMessageRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public SendWorkItemMessageRequest setWorkItemId(String workItemId) {
        this.workItemId = workItemId;
        return this;
    }
    public String getWorkItemId() {
        return this.workItemId;
    }

}
