// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateAtomicIndexRequest extends TeaModel {
    /**
     * <p>Required. Pass as a JSON object. The following example uses an event fact table. Example: {&quot;Name&quot;:&quot;pay_amount&quot;,&quot;DisplayName&quot;:&quot;Payment amount&quot;,&quot;BizEntityId&quot;:202,&quot;DataType&quot;:&quot;DOUBLE&quot;,&quot;Logics&quot;:[{&quot;ModelId&quot;:301,&quot;Expression&quot;:&quot;SUM(amount)&quot;,&quot;IsAccSum&quot;:true}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public CreateAtomicIndexRequestCommand command;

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
     * <p>Required. The positive integer ID of the destination project. Basic mode operates on the production environment, and standard mode operates on the development environment. You do not need to specify Env.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static CreateAtomicIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAtomicIndexRequest self = new CreateAtomicIndexRequest();
        return TeaModel.build(map, self);
    }

    public CreateAtomicIndexRequest setCommand(CreateAtomicIndexRequestCommand command) {
        this.command = command;
        return this;
    }
    public CreateAtomicIndexRequestCommand getCommand() {
        return this.command;
    }

    public CreateAtomicIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public CreateAtomicIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public CreateAtomicIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class CreateAtomicIndexRequestCommandLogics extends TeaModel {
        /**
         * <p>Required. The computing expression based on the source field of this item, such as SUM(amount). Do not pass a complete SELECT statement.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SUM(rpc_amount)</p>
         */
        @NameInMap("Expression")
        public String expression;

        /**
         * <p>Required for each computing logic. Pass a Boolean value of true or false to indicate whether the result can be accumulated. Do not omit this parameter instead of passing false.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsAccSum")
        public Boolean isAccSum;

        /**
         * <p>Required. Select the associated dimension table for a business object, and the associated fact table for a business activity. Pass the ID of a submitted logical table that you have view permissions for. Configure one logic for each time granularity. Streaming tables are not supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>Optional for event fact tables. Required for process fact tables. Pass the ID of the submitted event time field of the table. Required for dimension tables and snapshot fact tables. Pass the ID of the statistical period identifier field and specify TimeFormat.</p>
         * 
         * <strong>example:</strong>
         * <p>223393</p>
         */
        @NameInMap("TimeColumnId")
        public Long timeColumnId;

        /**
         * <p>Required for dimension tables and snapshot fact tables. Specify a time format that matches the data in TimeColumnId, such as yyyyMMdd. Optional for event and process fact tables.</p>
         * 
         * <strong>example:</strong>
         * <p>yyyy-MM-dd HH:mm:ss</p>
         */
        @NameInMap("TimeFormat")
        public String timeFormat;

        public static CreateAtomicIndexRequestCommandLogics build(java.util.Map<String, ?> map) throws Exception {
            CreateAtomicIndexRequestCommandLogics self = new CreateAtomicIndexRequestCommandLogics();
            return TeaModel.build(map, self);
        }

        public CreateAtomicIndexRequestCommandLogics setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

        public CreateAtomicIndexRequestCommandLogics setIsAccSum(Boolean isAccSum) {
            this.isAccSum = isAccSum;
            return this;
        }
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        public CreateAtomicIndexRequestCommandLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public CreateAtomicIndexRequestCommandLogics setTimeColumnId(Long timeColumnId) {
            this.timeColumnId = timeColumnId;
            return this;
        }
        public Long getTimeColumnId() {
            return this.timeColumnId;
        }

        public CreateAtomicIndexRequestCommandLogics setTimeFormat(String timeFormat) {
            this.timeFormat = timeFormat;
            return this;
        }
        public String getTimeFormat() {
            return this.timeFormat;
        }

    }

    public static class CreateAtomicIndexRequestCommand extends TeaModel {
        /**
         * <p>Required. The ID of the online business object or business activity in the current business unit. Dimension tables are used when a business object is selected, and fact tables are used when a business activity is selected.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizEntityId")
        public Long bizEntityId;

        /**
         * <p>Required. The data type of the metric result, such as BIGINT or DOUBLE. It must match the computing result and the project engine.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>Optional. The business meaning of the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Required. A non-empty Chinese name used for display in the product console and search by name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Integration test c21c3ac0aa</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Required. A non-empty array. Configure each time granularity only once. You must specify IsAccSum for each item, including false.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Logics")
        public java.util.List<CreateAtomicIndexRequestCommandLogics> logics;

        /**
         * <p>Optional. The business definition of the metric, such as &quot;Calculated based on the actual paid amount of orders, excluding refunds&quot;. It is not used for execution.</p>
         * 
         * <strong>example:</strong>
         * <p>Total integration test amount</p>
         */
        @NameInMap("MetricDefinition")
        public String metricDefinition;

        /**
         * <p>Required. The full English name. Use a unique English name that complies with naming conventions. Use the English name for subsequent expression references.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa</p>
         */
        @NameInMap("Name")
        public String name;

        public static CreateAtomicIndexRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            CreateAtomicIndexRequestCommand self = new CreateAtomicIndexRequestCommand();
            return TeaModel.build(map, self);
        }

        public CreateAtomicIndexRequestCommand setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public CreateAtomicIndexRequestCommand setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public CreateAtomicIndexRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateAtomicIndexRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public CreateAtomicIndexRequestCommand setLogics(java.util.List<CreateAtomicIndexRequestCommandLogics> logics) {
            this.logics = logics;
            return this;
        }
        public java.util.List<CreateAtomicIndexRequestCommandLogics> getLogics() {
            return this.logics;
        }

        public CreateAtomicIndexRequestCommand setMetricDefinition(String metricDefinition) {
            this.metricDefinition = metricDefinition;
            return this;
        }
        public String getMetricDefinition() {
            return this.metricDefinition;
        }

        public CreateAtomicIndexRequestCommand setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
