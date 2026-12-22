// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateAtomicIndexRequest extends TeaModel {
    /**
     * <p>Required. The ID of the native atomic metric returned by CreateAtomicIndex.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223528</p>
     */
    @NameInMap("AtomicIndexId")
    public Long atomicIndexId;

    /**
     * <p>Required. Pass the value as a JSON object. Specify at least one item to be modified. Unpassed fields retain their original values. The following example uses an event fact table. Example: {&quot;Logics&quot;:[{&quot;ModelId&quot;:301,&quot;Expression&quot;:&quot;SUM(net_amount)&quot;,&quot;IsAccSum&quot;:true}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public UpdateAtomicIndexRequestCommand command;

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

    public static UpdateAtomicIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAtomicIndexRequest self = new UpdateAtomicIndexRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAtomicIndexRequest setAtomicIndexId(Long atomicIndexId) {
        this.atomicIndexId = atomicIndexId;
        return this;
    }
    public Long getAtomicIndexId() {
        return this.atomicIndexId;
    }

    public UpdateAtomicIndexRequest setCommand(UpdateAtomicIndexRequestCommand command) {
        this.command = command;
        return this;
    }
    public UpdateAtomicIndexRequestCommand getCommand() {
        return this.command;
    }

    public UpdateAtomicIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateAtomicIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateAtomicIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class UpdateAtomicIndexRequestCommandLogics extends TeaModel {
        /**
         * <p>Required. The calculation expression based on the source field of this item, such as SUM(amount). Do not pass a complete SELECT statement.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>COUNT(rpc_amount)</p>
         */
        @NameInMap("Expression")
        public String expression;

        /**
         * <p>Required for each calculation logic. Pass the Boolean value true or false to specify whether the result can be accumulated. Do not omit this parameter instead of passing false.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsAccSum")
        public Boolean isAccSum;

        /**
         * <p>Required. For a business object, select its associated dimension table. For a business activity, select its associated fact table. Pass the ID of a submitted logical table that you have view permissions for. Configure one logic for each time granularity. Streaming tables are not supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>Optional for event fact tables. Required for process fact tables. Pass the ID of the submitted event time field of the table. Required for dimension tables and snapshot fact tables. Pass the ID of the statistical period identifier field, and specify TimeFormat.</p>
         * 
         * <strong>example:</strong>
         * <p>223393</p>
         */
        @NameInMap("TimeColumnId")
        public Long timeColumnId;

        /**
         * <p>Required for dimension tables and snapshot fact tables. Specify the time format consistent with the data in TimeColumnId, such as yyyyMMdd. Optional for event and process fact tables.</p>
         * 
         * <strong>example:</strong>
         * <p>yyyy-MM-dd HH:mm:ss</p>
         */
        @NameInMap("TimeFormat")
        public String timeFormat;

        public static UpdateAtomicIndexRequestCommandLogics build(java.util.Map<String, ?> map) throws Exception {
            UpdateAtomicIndexRequestCommandLogics self = new UpdateAtomicIndexRequestCommandLogics();
            return TeaModel.build(map, self);
        }

        public UpdateAtomicIndexRequestCommandLogics setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

        public UpdateAtomicIndexRequestCommandLogics setIsAccSum(Boolean isAccSum) {
            this.isAccSum = isAccSum;
            return this;
        }
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        public UpdateAtomicIndexRequestCommandLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public UpdateAtomicIndexRequestCommandLogics setTimeColumnId(Long timeColumnId) {
            this.timeColumnId = timeColumnId;
            return this;
        }
        public Long getTimeColumnId() {
            return this.timeColumnId;
        }

        public UpdateAtomicIndexRequestCommandLogics setTimeFormat(String timeFormat) {
            this.timeFormat = timeFormat;
            return this;
        }
        public String getTimeFormat() {
            return this.timeFormat;
        }

    }

    public static class UpdateAtomicIndexRequestCommand extends TeaModel {
        /**
         * <p>Optional. Cannot be blank if specified. The data type of the metric result, such as BIGINT or DOUBLE. It must match the calculation result and the project engine.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>Optional. The business meaning. If omitted, the current description is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still retain other required parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>Edit c21c3ac0aa</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Optional. If omitted, the original value is retained. If provided, it must be non-empty and completely replace the logic for each time granularity. Configure each time granularity only once. You must specify IsAccSum for each item, including false.</p>
         */
        @NameInMap("Logics")
        public java.util.List<UpdateAtomicIndexRequestCommandLogics> logics;

        /**
         * <p>Optional. The business caliber description of the metric, such as &quot;Statistics based on the actual paid amount of orders, excluding refunds&quot;. It is not used for calculation.</p>
         * 
         * <strong>example:</strong>
         * <p>Count the number of records with non-null joint debugging amounts</p>
         */
        @NameInMap("MetricDefinition")
        public String metricDefinition;

        public static UpdateAtomicIndexRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdateAtomicIndexRequestCommand self = new UpdateAtomicIndexRequestCommand();
            return TeaModel.build(map, self);
        }

        public UpdateAtomicIndexRequestCommand setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public UpdateAtomicIndexRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateAtomicIndexRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateAtomicIndexRequestCommand setLogics(java.util.List<UpdateAtomicIndexRequestCommandLogics> logics) {
            this.logics = logics;
            return this;
        }
        public java.util.List<UpdateAtomicIndexRequestCommandLogics> getLogics() {
            return this.logics;
        }

        public UpdateAtomicIndexRequestCommand setMetricDefinition(String metricDefinition) {
            this.metricDefinition = metricDefinition;
            return this;
        }
        public String getMetricDefinition() {
            return this.metricDefinition;
        }

    }

}
