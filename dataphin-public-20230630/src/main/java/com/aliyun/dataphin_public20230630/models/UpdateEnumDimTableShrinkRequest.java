// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateEnumDimTableShrinkRequest extends TeaModel {
    /**
     * <p>Required. Pass this parameter as a JSON object. Specify at least one field to be modified. Fields that are not passed retain their original values. Example: {&quot;EnumValues&quot;:[{&quot;Value&quot;:&quot;1&quot;,&quot;Description&quot;:&quot;Valid&quot;},{&quot;Value&quot;:&quot;0&quot;,&quot;Description&quot;:&quot;Invalid&quot;}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public String commandShrink;

    /**
     * <p>Required. The ModelId of the enumeration dimension table. You can obtain this value from the DIM row in the response of CreateDimTable or ListLogicalTables. This parameter is only applicable to ENUM_DIM.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223501</p>
     */
    @NameInMap("ModelId")
    public Long modelId;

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
     * <p>The operator user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. In basic mode, operations are performed in the production environment. In standard mode, operations are performed in the development environment. You do not need to pass the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static UpdateEnumDimTableShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateEnumDimTableShrinkRequest self = new UpdateEnumDimTableShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateEnumDimTableShrinkRequest setCommandShrink(String commandShrink) {
        this.commandShrink = commandShrink;
        return this;
    }
    public String getCommandShrink() {
        return this.commandShrink;
    }

    public UpdateEnumDimTableShrinkRequest setModelId(Long modelId) {
        this.modelId = modelId;
        return this;
    }
    public Long getModelId() {
        return this.modelId;
    }

    public UpdateEnumDimTableShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateEnumDimTableShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateEnumDimTableShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
