// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateCompositeBizConditionShrinkRequest extends TeaModel {
    /**
     * <p>Required. Pass this parameter as a JSON object. Example: {&quot;Name&quot;:&quot;paid_online&quot;,&quot;DisplayName&quot;:&quot;Paid online&quot;,&quot;BizEntityId&quot;:202,&quot;Expression&quot;:&quot;is_paid AND is_online&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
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
     * <p>Required. The positive integer ID of the target project. In Basic mode, this operates on the production environment. In Standard mode, this operates on the development environment. You do not need to pass the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static CreateCompositeBizConditionShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCompositeBizConditionShrinkRequest self = new CreateCompositeBizConditionShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateCompositeBizConditionShrinkRequest setCommandShrink(String commandShrink) {
        this.commandShrink = commandShrink;
        return this;
    }
    public String getCommandShrink() {
        return this.commandShrink;
    }

    public CreateCompositeBizConditionShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public CreateCompositeBizConditionShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public CreateCompositeBizConditionShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
