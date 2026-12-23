// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateCompositeBizConditionRequest extends TeaModel {
    /**
     * <p>Required. Pass this parameter as a JSON object. Example: {&quot;Name&quot;:&quot;paid_online&quot;,&quot;DisplayName&quot;:&quot;Paid online&quot;,&quot;BizEntityId&quot;:202,&quot;Expression&quot;:&quot;is_paid AND is_online&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public CreateCompositeBizConditionRequestCommand command;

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

    public static CreateCompositeBizConditionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCompositeBizConditionRequest self = new CreateCompositeBizConditionRequest();
        return TeaModel.build(map, self);
    }

    public CreateCompositeBizConditionRequest setCommand(CreateCompositeBizConditionRequestCommand command) {
        this.command = command;
        return this;
    }
    public CreateCompositeBizConditionRequestCommand getCommand() {
        return this.command;
    }

    public CreateCompositeBizConditionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public CreateCompositeBizConditionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public CreateCompositeBizConditionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class CreateCompositeBizConditionRequestCommand extends TeaModel {
        /**
         * <p>Required. The ID of the online business object or business activity in the current business unit. All conditions referenced in the expression must belong to this entity.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizEntityId")
        public Long bizEntityId;

        /**
         * <p>Optional. The business meaning of the condition.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0az</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Required. A non-empty Chinese name used for display in the product console and for name-based searches.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Integration test c21c3ac0az</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Required. At least two unique, submitted condition English names that belong to the same entity, separated by spaces. Use only AND or only OR, such as is_paid AND is_online. Names are limited to 1 to 64 letters, digits, and underscores, and are case-insensitive. Do not mix operators, use parentheses, use NOT, or reference the condition itself. All conditions must share exactly one set of common source tables and timeliness.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ax AND c21c3ac0ay</p>
         */
        @NameInMap("Expression")
        public String expression;

        /**
         * <p>Required. The complete English name. Use a unique English name that complies with naming conventions. The English name is used for subsequent expression references.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0az</p>
         */
        @NameInMap("Name")
        public String name;

        public static CreateCompositeBizConditionRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            CreateCompositeBizConditionRequestCommand self = new CreateCompositeBizConditionRequestCommand();
            return TeaModel.build(map, self);
        }

        public CreateCompositeBizConditionRequestCommand setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public CreateCompositeBizConditionRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateCompositeBizConditionRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public CreateCompositeBizConditionRequestCommand setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

        public CreateCompositeBizConditionRequestCommand setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
