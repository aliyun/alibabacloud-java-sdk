// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class BatchCreateDerivedIndexesRequest extends TeaModel {
    /**
     * <p>Required. The JSON object. The following example uses a common atomic metric and a business condition to calculate statistics across the entire table. Example: {&quot;Items&quot;:[{&quot;Name&quot;:&quot;paid_amount_1d&quot;,&quot;DisplayName&quot;:&quot;Payment amount in the last day&quot;,&quot;AtomicIndexId&quot;:501,&quot;StatPeriodId&quot;:601,&quot;Parents&quot;:[{&quot;AtomicIndexId&quot;:501,&quot;BizConditionId&quot;:701}]}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public BatchCreateDerivedIndexesRequestCommand command;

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

    public static BatchCreateDerivedIndexesRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchCreateDerivedIndexesRequest self = new BatchCreateDerivedIndexesRequest();
        return TeaModel.build(map, self);
    }

    public BatchCreateDerivedIndexesRequest setCommand(BatchCreateDerivedIndexesRequestCommand command) {
        this.command = command;
        return this;
    }
    public BatchCreateDerivedIndexesRequestCommand getCommand() {
        return this.command;
    }

    public BatchCreateDerivedIndexesRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public BatchCreateDerivedIndexesRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public BatchCreateDerivedIndexesRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class BatchCreateDerivedIndexesRequestCommandItemsParentsDimensions extends TeaModel {
        /**
         * <p>Required for each dimension. The dimension table ID, which is obtained from Dimensions[].ModelId of the current source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>Optional. The path. Copy Paths[].Path from the source as is. This parameter is required only when the path cannot be uniquely determined by ModelId and Role. Do not concatenate the path manually.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>Optional. The role. Use the original value of the corresponding Paths[].Role. Pass this parameter to eliminate ambiguity when a dimension has multiple roles. You cannot use the Chinese name of the role.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("Role")
        public String role;

        public static BatchCreateDerivedIndexesRequestCommandItemsParentsDimensions build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateDerivedIndexesRequestCommandItemsParentsDimensions self = new BatchCreateDerivedIndexesRequestCommandItemsParentsDimensions();
            return TeaModel.build(map, self);
        }

        public BatchCreateDerivedIndexesRequestCommandItemsParentsDimensions setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public BatchCreateDerivedIndexesRequestCommandItemsParentsDimensions setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public BatchCreateDerivedIndexesRequestCommandItemsParentsDimensions setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

    }

    public static class BatchCreateDerivedIndexesRequestCommandItemsParents extends TeaModel {
        /**
         * <p>Required for each source. The corresponding Parents[].AtomicIndexId returned by GetDerivedIndexOptions. The same source can only appear once. For derived atomic metrics, you must specify the actual source IDs separately.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        /**
         * <p>Optional. The business condition ID. You can select at most one business condition for each source. You can only use the BizConditionId from the BizConditions list of the same source. If omitted, no condition is applied to the source.</p>
         * 
         * <strong>example:</strong>
         * <p>223532</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        /**
         * <p>Optional. The dimensions. If omitted or set to [], it indicates that this source is not divided by dimension. For multiple sources, you must select the same combination of dimensions and roles. The same dimension and role cannot be repeated.</p>
         */
        @NameInMap("Dimensions")
        public java.util.List<BatchCreateDerivedIndexesRequestCommandItemsParentsDimensions> dimensions;

        public static BatchCreateDerivedIndexesRequestCommandItemsParents build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateDerivedIndexesRequestCommandItemsParents self = new BatchCreateDerivedIndexesRequestCommandItemsParents();
            return TeaModel.build(map, self);
        }

        public BatchCreateDerivedIndexesRequestCommandItemsParents setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public BatchCreateDerivedIndexesRequestCommandItemsParents setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public BatchCreateDerivedIndexesRequestCommandItemsParents setDimensions(java.util.List<BatchCreateDerivedIndexesRequestCommandItemsParentsDimensions> dimensions) {
            this.dimensions = dimensions;
            return this;
        }
        public java.util.List<BatchCreateDerivedIndexesRequestCommandItemsParentsDimensions> getDimensions() {
            return this.dimensions;
        }

    }

    public static class BatchCreateDerivedIndexesRequestCommandItems extends TeaModel {
        /**
         * <p>Required. The ID of the submitted atomic metric to be calculated for this item. It must be consistent with the input parameter of GetDerivedIndexOptions. You can select a native or derived atomic metric.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        /**
         * <p>Optional. The business meaning of the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ad</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Required. The non-empty Chinese display name. It is used for display in the product console and for name-based search.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>联调c21c3ac0ad</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Optional. The business definition description of the metric, such as &quot;Calculated based on the actual payment amount of orders, excluding refunds&quot;. It is not used to execute calculations.</p>
         * 
         * <strong>example:</strong>
         * <p>Calculate the metric value for the last day by common dimension</p>
         */
        @NameInMap("MetricDefinition")
        public String metricDefinition;

        /**
         * <p>Required. The full English name. Each derived metric must be named individually. Use different names within the same batch.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ad</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Optional. The parent items. If omitted or set to [], it indicates full-table statistics without conditions. Fill in the items separately according to the sources returned by GetDerivedIndexOptions. When selecting dimensions, the dimension IDs and role sets of all sources must be consistent, but the statistical paths can be different.</p>
         */
        @NameInMap("Parents")
        public java.util.List<BatchCreateDerivedIndexesRequestCommandItemsParents> parents;

        /**
         * <p>Required. The statistical period ID obtained from ListStatPeriods. It must be consistent with the period used to query candidate configurations for this item. Do not pass enumeration names such as DAY.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>120024</p>
         */
        @NameInMap("StatPeriodId")
        public Long statPeriodId;

        public static BatchCreateDerivedIndexesRequestCommandItems build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateDerivedIndexesRequestCommandItems self = new BatchCreateDerivedIndexesRequestCommandItems();
            return TeaModel.build(map, self);
        }

        public BatchCreateDerivedIndexesRequestCommandItems setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public BatchCreateDerivedIndexesRequestCommandItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public BatchCreateDerivedIndexesRequestCommandItems setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public BatchCreateDerivedIndexesRequestCommandItems setMetricDefinition(String metricDefinition) {
            this.metricDefinition = metricDefinition;
            return this;
        }
        public String getMetricDefinition() {
            return this.metricDefinition;
        }

        public BatchCreateDerivedIndexesRequestCommandItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public BatchCreateDerivedIndexesRequestCommandItems setParents(java.util.List<BatchCreateDerivedIndexesRequestCommandItemsParents> parents) {
            this.parents = parents;
            return this;
        }
        public java.util.List<BatchCreateDerivedIndexesRequestCommandItemsParents> getParents() {
            return this.parents;
        }

        public BatchCreateDerivedIndexesRequestCommandItems setStatPeriodId(Long statPeriodId) {
            this.statPeriodId = statPeriodId;
            return this;
        }
        public Long getStatPeriodId() {
            return this.statPeriodId;
        }

    }

    public static class BatchCreateDerivedIndexesRequestCommand extends TeaModel {
        /**
         * <p>Required. The non-empty array of derived metric definitions. The array cannot contain null values. All items are written to the same project. Each item independently selects an atomic metric and a statistical period. The data type inherits the data type of the selected atomic metric. The results correspond to the input by array index.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Items")
        public java.util.List<BatchCreateDerivedIndexesRequestCommandItems> items;

        public static BatchCreateDerivedIndexesRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateDerivedIndexesRequestCommand self = new BatchCreateDerivedIndexesRequestCommand();
            return TeaModel.build(map, self);
        }

        public BatchCreateDerivedIndexesRequestCommand setItems(java.util.List<BatchCreateDerivedIndexesRequestCommandItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<BatchCreateDerivedIndexesRequestCommandItems> getItems() {
            return this.items;
        }

    }

}
