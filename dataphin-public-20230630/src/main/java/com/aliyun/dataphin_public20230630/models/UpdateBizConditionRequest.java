// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateBizConditionRequest extends TeaModel {
    /**
     * <p>Required. The ID of the basic business condition. You can obtain this ID from the CreateBizCondition operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223532</p>
     */
    @NameInMap("BizConditionId")
    public Long bizConditionId;

    /**
     * <p>Required. The command passed as a JSON object. You must provide at least one change in addition to BizEntityId. Example: {&quot;BizEntityId&quot;:202,&quot;Logics&quot;:[{&quot;ModelId&quot;:301,&quot;Expression&quot;:&quot;pay_status = 1&quot;}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public UpdateBizConditionRequestCommand command;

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
     * <p>The ID of the user who performs the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. In Basic mode, this operation applies to the production environment. In Standard mode, it applies to the development environment. You do not need to pass the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static UpdateBizConditionRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateBizConditionRequest self = new UpdateBizConditionRequest();
        return TeaModel.build(map, self);
    }

    public UpdateBizConditionRequest setBizConditionId(Long bizConditionId) {
        this.bizConditionId = bizConditionId;
        return this;
    }
    public Long getBizConditionId() {
        return this.bizConditionId;
    }

    public UpdateBizConditionRequest setCommand(UpdateBizConditionRequestCommand command) {
        this.command = command;
        return this;
    }
    public UpdateBizConditionRequestCommand getCommand() {
        return this.command;
    }

    public UpdateBizConditionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateBizConditionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateBizConditionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class UpdateBizConditionRequestCommandLogics extends TeaModel {
        /**
         * <p>Required. The filter expression based on the source field of this item, such as pay_status = 1. Do not include WHERE or a complete SELECT statement.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_amount &gt; 10</p>
         */
        @NameInMap("Expression")
        public String expression;

        /**
         * <p>Required. For a business object, select its associated dimension table. For a business activity, select its associated fact table. Pass the ID of a submitted logical table that you have permissions to view. Configure one logic for each time period. Streaming tables are not supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        public static UpdateBizConditionRequestCommandLogics build(java.util.Map<String, ?> map) throws Exception {
            UpdateBizConditionRequestCommandLogics self = new UpdateBizConditionRequestCommandLogics();
            return TeaModel.build(map, self);
        }

        public UpdateBizConditionRequestCommandLogics setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

        public UpdateBizConditionRequestCommandLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

    }

    public static class UpdateBizConditionRequestCommand extends TeaModel {
        /**
         * <p>Required. The ID of the published business object or business activity in the current business unit. You must pass the original ID even if you only modify the description. You can switch entities only in the DRAFT state. When switching, you must pass the complete Logics.</p>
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
         * <p>c21c3ac0ax</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Optional. The new Chinese name. You must retain other required parameters even if you only modify the Chinese name.</p>
         * 
         * <strong>example:</strong>
         * <p>编辑c21c3ac0ax</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Optional. If omitted, the current logic is retained. If provided, it must be non-empty and fully replace the logic for each time period. Configure each time period only once. Only full-time filter logic is supported. Segmented logic is not supported.</p>
         */
        @NameInMap("Logics")
        public java.util.List<UpdateBizConditionRequestCommandLogics> logics;

        public static UpdateBizConditionRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdateBizConditionRequestCommand self = new UpdateBizConditionRequestCommand();
            return TeaModel.build(map, self);
        }

        public UpdateBizConditionRequestCommand setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public UpdateBizConditionRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateBizConditionRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateBizConditionRequestCommand setLogics(java.util.List<UpdateBizConditionRequestCommandLogics> logics) {
            this.logics = logics;
            return this;
        }
        public java.util.List<UpdateBizConditionRequestCommandLogics> getLogics() {
            return this.logics;
        }

    }

}
