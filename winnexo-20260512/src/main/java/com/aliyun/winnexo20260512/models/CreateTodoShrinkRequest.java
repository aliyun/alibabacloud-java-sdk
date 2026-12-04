// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateTodoShrinkRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. If specified, the operation is performed as the user specified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The list of platform user IDs of the assignees. You can specify 1 to 100 IDs. Duplicate IDs are removed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;10086&quot;,&quot;10087&quot;]</p>
     */
    @NameInMap("assigneeUserIds")
    public String assigneeUserIdsShrink;

    /**
     * <p>The ID of the collaboration workspace. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>cg_123</p>
     */
    @NameInMap("collaborationGroupId")
    public String collaborationGroupId;

    /**
     * <p>The proxy user code, which is unique within the tenant. This parameter is used only when the application credential is configured as source_uid.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The proxy user ID, which is the WINNEXO platform user ID. This parameter is used only when the application credential is configured as winnexo_uid.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The priority.</p>
     * 
     * <strong>example:</strong>
     * <p>MEDIUM</p>
     */
    @NameInMap("priority")
    public String priority;

    /**
     * <p>The list of questions. You can specify 1 to N questions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;question&quot;:&quot;Whether to approve&quot;,&quot;mode&quot;:&quot;SINGLE_CHOICE&quot;,&quot;required&quot;:&quot;true&quot;,&quot;options&quot;:[{&quot;label&quot;:&quot;Approve&quot;,&quot;description&quot;:&quot;Additional description for the option&quot;,&quot;recommended&quot;:&quot;false&quot;}],&quot;allowCustom&quot;:&quot;false&quot;,&quot;customLabel&quot;:&quot;Other&quot;,&quot;customPlaceholder&quot;:&quot;Please specify&quot;,&quot;customMaxLength&quot;:&quot;200&quot;,&quot;placeholder&quot;:&quot;Please enter&quot;,&quot;maxLength&quot;:&quot;500&quot;}]</p>
     */
    @NameInMap("questions")
    public String questionsShrink;

    /**
     * <p>The source context. The value is passed through and stored in the database as-is without verification.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;source&quot;:&quot;openapi&quot;}</p>
     */
    @NameInMap("sourceContext")
    public String sourceContextShrink;

    /**
     * <p>The source of the to-do item. Only OPEN_API is supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>OPEN_API</p>
     */
    @NameInMap("sourceType")
    public String sourceType;

    /**
     * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>The title of the to-do item. The title can be up to 200 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Governance approval</p>
     */
    @NameInMap("title")
    public String title;

    public static CreateTodoShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateTodoShrinkRequest self = new CreateTodoShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateTodoShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public CreateTodoShrinkRequest setAssigneeUserIdsShrink(String assigneeUserIdsShrink) {
        this.assigneeUserIdsShrink = assigneeUserIdsShrink;
        return this;
    }
    public String getAssigneeUserIdsShrink() {
        return this.assigneeUserIdsShrink;
    }

    public CreateTodoShrinkRequest setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public CreateTodoShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public CreateTodoShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public CreateTodoShrinkRequest setPriority(String priority) {
        this.priority = priority;
        return this;
    }
    public String getPriority() {
        return this.priority;
    }

    public CreateTodoShrinkRequest setQuestionsShrink(String questionsShrink) {
        this.questionsShrink = questionsShrink;
        return this;
    }
    public String getQuestionsShrink() {
        return this.questionsShrink;
    }

    public CreateTodoShrinkRequest setSourceContextShrink(String sourceContextShrink) {
        this.sourceContextShrink = sourceContextShrink;
        return this;
    }
    public String getSourceContextShrink() {
        return this.sourceContextShrink;
    }

    public CreateTodoShrinkRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public CreateTodoShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public CreateTodoShrinkRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
