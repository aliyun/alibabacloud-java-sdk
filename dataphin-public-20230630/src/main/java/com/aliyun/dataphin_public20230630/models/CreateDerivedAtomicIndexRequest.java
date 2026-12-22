// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateDerivedAtomicIndexRequest extends TeaModel {
    /**
     * <p>Required. Pass a JSON object. Example: {&quot;Name&quot;:&quot;avg_payment&quot;,&quot;DisplayName&quot;:&quot;Average payment amount&quot;,&quot;DataType&quot;:&quot;DOUBLE&quot;,&quot;DataDomainId&quot;:401,&quot;Expression&quot;:&quot;pay_amount / pay_order_count&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public CreateDerivedAtomicIndexRequestCommand command;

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
     * <p>Required. The positive integer ID of the target project. In Basic mode, operations are performed in the production environment. In Standard mode, operations are performed in the development environment. You do not need to pass the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static CreateDerivedAtomicIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDerivedAtomicIndexRequest self = new CreateDerivedAtomicIndexRequest();
        return TeaModel.build(map, self);
    }

    public CreateDerivedAtomicIndexRequest setCommand(CreateDerivedAtomicIndexRequestCommand command) {
        this.command = command;
        return this;
    }
    public CreateDerivedAtomicIndexRequestCommand getCommand() {
        return this.command;
    }

    public CreateDerivedAtomicIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public CreateDerivedAtomicIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public CreateDerivedAtomicIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class CreateDerivedAtomicIndexRequestCommand extends TeaModel {
        /**
         * <p>Required. The ID of the data domain in the business unit to which the target project belongs. Do not pass the project ID or business unit ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>Required. The data type of the metric result, such as BIGINT or DOUBLE. It must match the computing result and the project engine.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DOUBLE</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>Optional. The business meaning of the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ab</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Required. The non-empty Chinese name. It is used for display in the product console and for name-based search.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Integration testing c21c3ac0ab</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Required. The formula written by using the English names of submitted atomic metrics in the same business unit, such as pay_amount / pay_order_count. Reference at least one metric. Do not pass @ID, the metric itself, or unsubmitted metrics.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa / 100</p>
         */
        @NameInMap("Expression")
        public String expression;

        /**
         * <p>Optional. The business definition of the metric, such as &quot;Calculated based on the actual paid amount of orders, excluding refunds&quot;. It is not used for computation.</p>
         * 
         * <strong>example:</strong>
         * <p>Divide the value of atomic metric c21c3ac0aa by 100</p>
         */
        @NameInMap("MetricDefinition")
        public String metricDefinition;

        /**
         * <p>Required. The complete English name. Use a unique English name that complies with the naming conventions. The English name is used for subsequent expression references.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ab</p>
         */
        @NameInMap("Name")
        public String name;

        public static CreateDerivedAtomicIndexRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            CreateDerivedAtomicIndexRequestCommand self = new CreateDerivedAtomicIndexRequestCommand();
            return TeaModel.build(map, self);
        }

        public CreateDerivedAtomicIndexRequestCommand setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public CreateDerivedAtomicIndexRequestCommand setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public CreateDerivedAtomicIndexRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateDerivedAtomicIndexRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public CreateDerivedAtomicIndexRequestCommand setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

        public CreateDerivedAtomicIndexRequestCommand setMetricDefinition(String metricDefinition) {
            this.metricDefinition = metricDefinition;
            return this;
        }
        public String getMetricDefinition() {
            return this.metricDefinition;
        }

        public CreateDerivedAtomicIndexRequestCommand setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
