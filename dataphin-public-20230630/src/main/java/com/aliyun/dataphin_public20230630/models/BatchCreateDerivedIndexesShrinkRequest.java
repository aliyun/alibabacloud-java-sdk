// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class BatchCreateDerivedIndexesShrinkRequest extends TeaModel {
    /**
     * <p>Required. The JSON object. The following example uses a common atomic metric and a business condition to calculate statistics across the entire table. Example: {&quot;Items&quot;:[{&quot;Name&quot;:&quot;paid_amount_1d&quot;,&quot;DisplayName&quot;:&quot;Payment amount in the last day&quot;,&quot;AtomicIndexId&quot;:501,&quot;StatPeriodId&quot;:601,&quot;Parents&quot;:[{&quot;AtomicIndexId&quot;:501,&quot;BizConditionId&quot;:701}]}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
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
     * <p>Required. The positive integer ID of the target project. In Basic mode, operations are performed in the production environment. In Standard mode, operations are performed in the development environment. You do not need to pass the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static BatchCreateDerivedIndexesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchCreateDerivedIndexesShrinkRequest self = new BatchCreateDerivedIndexesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchCreateDerivedIndexesShrinkRequest setCommandShrink(String commandShrink) {
        this.commandShrink = commandShrink;
        return this;
    }
    public String getCommandShrink() {
        return this.commandShrink;
    }

    public BatchCreateDerivedIndexesShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public BatchCreateDerivedIndexesShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public BatchCreateDerivedIndexesShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
