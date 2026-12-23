// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateBizConditionRequest extends TeaModel {
    /**
     * <p>Required. Pass the parameters as a JSON object. Example: {&quot;Name&quot;:&quot;is_paid&quot;,&quot;DisplayName&quot;:&quot;Paid&quot;,&quot;BizEntityId&quot;:202,&quot;Logics&quot;:[{&quot;ModelId&quot;:301,&quot;Expression&quot;:&quot;pay_status = 1&quot;}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public CreateBizConditionRequestCommand command;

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
     * <p>Required. The positive integer ID of the target project. In Basic mode, operations are performed in the production environment. In Standard mode, operations are performed in the development environment. You do not need to specify the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static CreateBizConditionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateBizConditionRequest self = new CreateBizConditionRequest();
        return TeaModel.build(map, self);
    }

    public CreateBizConditionRequest setCommand(CreateBizConditionRequestCommand command) {
        this.command = command;
        return this;
    }
    public CreateBizConditionRequestCommand getCommand() {
        return this.command;
    }

    public CreateBizConditionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public CreateBizConditionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public CreateBizConditionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class CreateBizConditionRequestCommandLogics extends TeaModel {
        /**
         * <p>Required. The filter expression based on the source fields of this item, such as pay_status = 1. Do not include WHERE or a complete SELECT statement.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_amount &gt; 0</p>
         */
        @NameInMap("Expression")
        public String expression;

        /**
         * <p>Required. For a business object, select its associated dimension table. For a business activity, select its associated fact table. Pass the ID of a submitted logical table that you have permissions to view. Configure one logic for each timeliness. Streaming tables are not supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        public static CreateBizConditionRequestCommandLogics build(java.util.Map<String, ?> map) throws Exception {
            CreateBizConditionRequestCommandLogics self = new CreateBizConditionRequestCommandLogics();
            return TeaModel.build(map, self);
        }

        public CreateBizConditionRequestCommandLogics setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

        public CreateBizConditionRequestCommandLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

    }

    public static class CreateBizConditionRequestCommand extends TeaModel {
        /**
         * <p>Required. The ID of the online business object or business activity in the current business unit. When a business object is selected, a dimension table is used. When a business activity is selected, a fact table is used.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizEntityId")
        public Long bizEntityId;

        /**
         * <p>Optional. The business description.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ax</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Required. The non-empty Chinese name. It is displayed in the product console and used for name-based searches.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Integration testing c21c3ac0ax</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Required. A non-empty array. Configure each timeliness only once. Only full-time filtering logic is supported. Segmented logic is not supported.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Logics")
        public java.util.List<CreateBizConditionRequestCommandLogics> logics;

        /**
         * <p>Required. The complete English name. Use a unique English name that complies with naming conventions. The English name is used for reference in subsequent expressions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ax</p>
         */
        @NameInMap("Name")
        public String name;

        public static CreateBizConditionRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            CreateBizConditionRequestCommand self = new CreateBizConditionRequestCommand();
            return TeaModel.build(map, self);
        }

        public CreateBizConditionRequestCommand setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public CreateBizConditionRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateBizConditionRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public CreateBizConditionRequestCommand setLogics(java.util.List<CreateBizConditionRequestCommandLogics> logics) {
            this.logics = logics;
            return this;
        }
        public java.util.List<CreateBizConditionRequestCommandLogics> getLogics() {
            return this.logics;
        }

        public CreateBizConditionRequestCommand setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
