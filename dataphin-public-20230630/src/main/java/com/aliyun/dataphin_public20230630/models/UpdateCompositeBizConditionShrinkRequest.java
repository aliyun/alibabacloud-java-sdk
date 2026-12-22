// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateCompositeBizConditionShrinkRequest extends TeaModel {
    /**
     * <p>Required. The ID of the composite business condition. You can obtain this ID from CreateCompositeBizCondition.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223544</p>
     */
    @NameInMap("BizConditionId")
    public Long bizConditionId;

    /**
     * <p>Required. Pass this parameter as a JSON object. You must provide at least one change in addition to BizEntityId. Example: {&quot;BizEntityId&quot;:202,&quot;Expression&quot;:&quot;is_paid AND is_online&quot;}. Replace the ID, name, and expression in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public String commandShrink;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. In Basic mode, operations are performed in the production environment. In Standard mode, operations are performed in the development environment. You do not need to pass Env separately.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static UpdateCompositeBizConditionShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCompositeBizConditionShrinkRequest self = new UpdateCompositeBizConditionShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCompositeBizConditionShrinkRequest setBizConditionId(Long bizConditionId) {
        this.bizConditionId = bizConditionId;
        return this;
    }
    public Long getBizConditionId() {
        return this.bizConditionId;
    }

    public UpdateCompositeBizConditionShrinkRequest setCommandShrink(String commandShrink) {
        this.commandShrink = commandShrink;
        return this;
    }
    public String getCommandShrink() {
        return this.commandShrink;
    }

    public UpdateCompositeBizConditionShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateCompositeBizConditionShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateCompositeBizConditionShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
