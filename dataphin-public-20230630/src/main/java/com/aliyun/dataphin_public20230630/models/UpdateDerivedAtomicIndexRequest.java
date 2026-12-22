// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateDerivedAtomicIndexRequest extends TeaModel {
    /**
     * <p>Required. The ID of the derived atomic metric returned by CreateDerivedAtomicIndex.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223538</p>
     */
    @NameInMap("AtomicIndexId")
    public Long atomicIndexId;

    /**
     * <p>Required. Pass a JSON object. Specify at least one field to modify. Unspecified fields retain their original values. Example: {&quot;Expression&quot;:&quot;pay_amount / pay_order_count&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public UpdateDerivedAtomicIndexRequestCommand command;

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

    public static UpdateDerivedAtomicIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDerivedAtomicIndexRequest self = new UpdateDerivedAtomicIndexRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDerivedAtomicIndexRequest setAtomicIndexId(Long atomicIndexId) {
        this.atomicIndexId = atomicIndexId;
        return this;
    }
    public Long getAtomicIndexId() {
        return this.atomicIndexId;
    }

    public UpdateDerivedAtomicIndexRequest setCommand(UpdateDerivedAtomicIndexRequestCommand command) {
        this.command = command;
        return this;
    }
    public UpdateDerivedAtomicIndexRequestCommand getCommand() {
        return this.command;
    }

    public UpdateDerivedAtomicIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateDerivedAtomicIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateDerivedAtomicIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class UpdateDerivedAtomicIndexRequestCommand extends TeaModel {
        /**
         * <p>Optional. If omitted, the original data domain is retained. Pass the ID of the data domain in the business unit to which the target project belongs. Do not pass the project or business unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>Optional. Cannot be empty if specified. The data type of the metric result, such as BIGINT or DOUBLE. Must match the calculation result and the project engine.</p>
         * 
         * <strong>example:</strong>
         * <p>DOUBLE</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>Optional. The business meaning. If omitted, the current description is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ab</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still provide other required parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>Edit c21c3ac0ab</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Optional. If omitted, the original formula is retained. Write the formula using the English names of submitted atomic metrics in the same business unit, such as pay_amount / pay_order_count. Reference at least one metric. Do not pass @ID, the metric itself, or unsubmitted metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa / 10</p>
         */
        @NameInMap("Expression")
        public String expression;

        /**
         * <p>Optional. The business definition of the metric, such as &quot;Calculated based on the actual paid amount of orders, excluding refunds&quot;. Not used for calculation.</p>
         * 
         * <strong>example:</strong>
         * <p>Divide the value of atomic metric c21c3ac0aa by 10</p>
         */
        @NameInMap("MetricDefinition")
        public String metricDefinition;

        public static UpdateDerivedAtomicIndexRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdateDerivedAtomicIndexRequestCommand self = new UpdateDerivedAtomicIndexRequestCommand();
            return TeaModel.build(map, self);
        }

        public UpdateDerivedAtomicIndexRequestCommand setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public UpdateDerivedAtomicIndexRequestCommand setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public UpdateDerivedAtomicIndexRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateDerivedAtomicIndexRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateDerivedAtomicIndexRequestCommand setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

        public UpdateDerivedAtomicIndexRequestCommand setMetricDefinition(String metricDefinition) {
            this.metricDefinition = metricDefinition;
            return this;
        }
        public String getMetricDefinition() {
            return this.metricDefinition;
        }

    }

}
