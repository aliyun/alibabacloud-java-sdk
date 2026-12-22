// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateCompositeBizConditionRequest extends TeaModel {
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
    public UpdateCompositeBizConditionRequestCommand command;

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

    public static UpdateCompositeBizConditionRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCompositeBizConditionRequest self = new UpdateCompositeBizConditionRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCompositeBizConditionRequest setBizConditionId(Long bizConditionId) {
        this.bizConditionId = bizConditionId;
        return this;
    }
    public Long getBizConditionId() {
        return this.bizConditionId;
    }

    public UpdateCompositeBizConditionRequest setCommand(UpdateCompositeBizConditionRequestCommand command) {
        this.command = command;
        return this;
    }
    public UpdateCompositeBizConditionRequestCommand getCommand() {
        return this.command;
    }

    public UpdateCompositeBizConditionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateCompositeBizConditionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateCompositeBizConditionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class UpdateCompositeBizConditionRequestCommand extends TeaModel {
        /**
         * <p>Required. The ID of the online business object or business activity in the current business unit. You must pass the original ID even if you only modify the description. You can switch entities only when the status is DRAFT. When switching, you must also pass a new Expression.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizEntityId")
        public Long bizEntityId;

        /**
         * <p>Optional. The business meaning. If omitted, the current description is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0az</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still retain other required parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>Edit c21c3ac0az</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Optional when modifying only basic information. Required when switching business entities. Specify at least two submitted, unique English names of conditions that belong to the same entity, separated by spaces. Use only AND or only OR, such as is_paid AND is_online. Each name must be 1 to 64 characters in length and can contain only letters, digits, and underscores. It is case-insensitive. Do not mix operators, use parentheses, use NOT, or reference the condition itself. All conditions must have exactly one set of common source tables and validity periods.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ax OR c21c3ac0ay</p>
         */
        @NameInMap("Expression")
        public String expression;

        public static UpdateCompositeBizConditionRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdateCompositeBizConditionRequestCommand self = new UpdateCompositeBizConditionRequestCommand();
            return TeaModel.build(map, self);
        }

        public UpdateCompositeBizConditionRequestCommand setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public UpdateCompositeBizConditionRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateCompositeBizConditionRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateCompositeBizConditionRequestCommand setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

    }

}
