// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditLogSchemaResponseBody extends TeaModel {
    /**
     * <p>The summary of the service field policy and the current data lake capability version. Re-obtain this value after it changes.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("CapabilityVersion")
    public String capabilityVersion;

    /**
     * <p>The list of audit fields.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Name&quot;:&quot;account&quot;,&quot;Type&quot;:&quot;string&quot;}]</p>
     */
    @NameInMap("Columns")
    public java.util.List<DescribeAuditLogSchemaResponseBodyColumns> columns;

    /**
     * <p>The logical table name for SQL analysis details.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("LogicalTable")
    public String logicalTable;

    /**
     * <p>The maximum number of aggregate measures.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxAggregateMeasures")
    public Integer maxAggregateMeasures;

    /**
     * <p>The maximum number of aggregate result rows.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxAggregateRows")
    public Integer maxAggregateRows;

    /**
     * <p>The maximum depth of the filter tree.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxFilterDepth")
    public Integer maxFilterDepth;

    /**
     * <p>The maximum number of nodes in the filter tree.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxFilterNodes")
    public Integer maxFilterNodes;

    /**
     * <p>The maximum total number of filter values in the IN list for the entire request.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxInValues")
    public Integer maxInValues;

    /**
     * <p>The maximum page size.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxPageSize")
    public Integer maxPageSize;

    /**
     * <p>The maximum query time span in days.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxQueryRangeDays")
    public Integer maxQueryRangeDays;

    /**
     * <p>The maximum query time span in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxQueryRangeSeconds")
    public Long maxQueryRangeSeconds;

    /**
     * <p>The node attribution time and historical unknown semantics.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("NodeQuerySemantics")
    public String nodeQuerySemantics;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000000</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The schema version.</p>
     * 
     * <strong>example:</strong>
     * <p>schema-version-from-response</p>
     */
    @NameInMap("SchemaVersion")
    public String schemaVersion;

    /**
     * <p>The list of supported aggregate functions.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;example&quot;]</p>
     */
    @NameInMap("SupportedAggregateFunctions")
    public java.util.List<String> supportedAggregateFunctions;

    /**
     * <p>The aggregate functions that allow an attached filter.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;example&quot;]</p>
     */
    @NameInMap("SupportedFilteredAggregateFunctions")
    public java.util.List<String> supportedFilteredAggregateFunctions;

    /**
     * <p>The list of supported time bucket granularities.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;example&quot;]</p>
     */
    @NameInMap("SupportedTimeBuckets")
    public java.util.List<String> supportedTimeBuckets;

    /**
     * <p>Indicates whether dry-run query estimation is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SupportsDryRun")
    public Boolean supportsDryRun;

    /**
     * <p>Indicates whether the source fields required for MySQL cluster NodeId queries are available. This applies only to QueryAuditLogs and AggregateAuditLogs.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SupportsNodeId")
    public Boolean supportsNodeId;

    public static DescribeAuditLogSchemaResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditLogSchemaResponseBody self = new DescribeAuditLogSchemaResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAuditLogSchemaResponseBody setCapabilityVersion(String capabilityVersion) {
        this.capabilityVersion = capabilityVersion;
        return this;
    }
    public String getCapabilityVersion() {
        return this.capabilityVersion;
    }

    public DescribeAuditLogSchemaResponseBody setColumns(java.util.List<DescribeAuditLogSchemaResponseBodyColumns> columns) {
        this.columns = columns;
        return this;
    }
    public java.util.List<DescribeAuditLogSchemaResponseBodyColumns> getColumns() {
        return this.columns;
    }

    public DescribeAuditLogSchemaResponseBody setLogicalTable(String logicalTable) {
        this.logicalTable = logicalTable;
        return this;
    }
    public String getLogicalTable() {
        return this.logicalTable;
    }

    public DescribeAuditLogSchemaResponseBody setMaxAggregateMeasures(Integer maxAggregateMeasures) {
        this.maxAggregateMeasures = maxAggregateMeasures;
        return this;
    }
    public Integer getMaxAggregateMeasures() {
        return this.maxAggregateMeasures;
    }

    public DescribeAuditLogSchemaResponseBody setMaxAggregateRows(Integer maxAggregateRows) {
        this.maxAggregateRows = maxAggregateRows;
        return this;
    }
    public Integer getMaxAggregateRows() {
        return this.maxAggregateRows;
    }

    public DescribeAuditLogSchemaResponseBody setMaxFilterDepth(Integer maxFilterDepth) {
        this.maxFilterDepth = maxFilterDepth;
        return this;
    }
    public Integer getMaxFilterDepth() {
        return this.maxFilterDepth;
    }

    public DescribeAuditLogSchemaResponseBody setMaxFilterNodes(Integer maxFilterNodes) {
        this.maxFilterNodes = maxFilterNodes;
        return this;
    }
    public Integer getMaxFilterNodes() {
        return this.maxFilterNodes;
    }

    public DescribeAuditLogSchemaResponseBody setMaxInValues(Integer maxInValues) {
        this.maxInValues = maxInValues;
        return this;
    }
    public Integer getMaxInValues() {
        return this.maxInValues;
    }

    public DescribeAuditLogSchemaResponseBody setMaxPageSize(Integer maxPageSize) {
        this.maxPageSize = maxPageSize;
        return this;
    }
    public Integer getMaxPageSize() {
        return this.maxPageSize;
    }

    public DescribeAuditLogSchemaResponseBody setMaxQueryRangeDays(Integer maxQueryRangeDays) {
        this.maxQueryRangeDays = maxQueryRangeDays;
        return this;
    }
    public Integer getMaxQueryRangeDays() {
        return this.maxQueryRangeDays;
    }

    public DescribeAuditLogSchemaResponseBody setMaxQueryRangeSeconds(Long maxQueryRangeSeconds) {
        this.maxQueryRangeSeconds = maxQueryRangeSeconds;
        return this;
    }
    public Long getMaxQueryRangeSeconds() {
        return this.maxQueryRangeSeconds;
    }

    public DescribeAuditLogSchemaResponseBody setNodeQuerySemantics(String nodeQuerySemantics) {
        this.nodeQuerySemantics = nodeQuerySemantics;
        return this;
    }
    public String getNodeQuerySemantics() {
        return this.nodeQuerySemantics;
    }

    public DescribeAuditLogSchemaResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeAuditLogSchemaResponseBody setSchemaVersion(String schemaVersion) {
        this.schemaVersion = schemaVersion;
        return this;
    }
    public String getSchemaVersion() {
        return this.schemaVersion;
    }

    public DescribeAuditLogSchemaResponseBody setSupportedAggregateFunctions(java.util.List<String> supportedAggregateFunctions) {
        this.supportedAggregateFunctions = supportedAggregateFunctions;
        return this;
    }
    public java.util.List<String> getSupportedAggregateFunctions() {
        return this.supportedAggregateFunctions;
    }

    public DescribeAuditLogSchemaResponseBody setSupportedFilteredAggregateFunctions(java.util.List<String> supportedFilteredAggregateFunctions) {
        this.supportedFilteredAggregateFunctions = supportedFilteredAggregateFunctions;
        return this;
    }
    public java.util.List<String> getSupportedFilteredAggregateFunctions() {
        return this.supportedFilteredAggregateFunctions;
    }

    public DescribeAuditLogSchemaResponseBody setSupportedTimeBuckets(java.util.List<String> supportedTimeBuckets) {
        this.supportedTimeBuckets = supportedTimeBuckets;
        return this;
    }
    public java.util.List<String> getSupportedTimeBuckets() {
        return this.supportedTimeBuckets;
    }

    public DescribeAuditLogSchemaResponseBody setSupportsDryRun(Boolean supportsDryRun) {
        this.supportsDryRun = supportsDryRun;
        return this;
    }
    public Boolean getSupportsDryRun() {
        return this.supportsDryRun;
    }

    public DescribeAuditLogSchemaResponseBody setSupportsNodeId(Boolean supportsNodeId) {
        this.supportsNodeId = supportsNodeId;
        return this;
    }
    public Boolean getSupportsNodeId() {
        return this.supportsNodeId;
    }

    public static class DescribeAuditLogSchemaResponseBodyColumns extends TeaModel {
        /**
         * <p>The historical aggregation capability marker. For grouping, refer to Groupable. For aggregate functions, refer to the SupportedAggregateFunctions of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Aggregatable")
        public Boolean aggregatable;

        /**
         * <p>The description of the field meaning.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Indicates whether the column can be used as a filter field. This is also subject to the limits of SupportedOperators.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Filterable")
        public Boolean filterable;

        /**
         * <p>Indicates whether the column can be used as a grouping dimension. You cannot infer this from Aggregatable.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Groupable")
        public Boolean groupable;

        /**
         * <p>The maximum number of UTF-8 bytes for a single text keyword.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaxKeywordBytes")
        public Integer maxKeywordBytes;

        /**
         * <p>The field name. Use the original name returned by the current schema when querying.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Indicates whether the column allows null values. Missing values cannot be forcibly converted to zero or empty strings.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Nullable")
        public Boolean nullable;

        /**
         * <p>Indicates whether detail selection and export are allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Selectable")
        public Boolean selectable;

        /**
         * <p>Indicates whether the field contains sensitive content.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Sensitive")
        public Boolean sensitive;

        /**
         * <p>Indicates whether the column can be used as an OrderBy field.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Sortable")
        public Boolean sortable;

        /**
         * <p>The aggregate functions allowed for the field. You cannot infer this from the global function list.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        @NameInMap("SupportedAggregateFunctions")
        public java.util.List<String> supportedAggregateFunctions;

        /**
         * <p>The filter operators supported by the field. You cannot use arbitrary operators just because the field is readable.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;EQ&quot;]</p>
         */
        @NameInMap("SupportedOperators")
        public java.util.List<String> supportedOperators;

        /**
         * <p>The text match semantics.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("TextMatchMode")
        public String textMatchMode;

        /**
         * <p>The logical type of the field. Process numeric, Boolean, time, and null values based on the type.</p>
         * 
         * <strong>example:</strong>
         * <p>string</p>
         */
        @NameInMap("Type")
        public String type;

        public static DescribeAuditLogSchemaResponseBodyColumns build(java.util.Map<String, ?> map) throws Exception {
            DescribeAuditLogSchemaResponseBodyColumns self = new DescribeAuditLogSchemaResponseBodyColumns();
            return TeaModel.build(map, self);
        }

        public DescribeAuditLogSchemaResponseBodyColumns setAggregatable(Boolean aggregatable) {
            this.aggregatable = aggregatable;
            return this;
        }
        public Boolean getAggregatable() {
            return this.aggregatable;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setFilterable(Boolean filterable) {
            this.filterable = filterable;
            return this;
        }
        public Boolean getFilterable() {
            return this.filterable;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setGroupable(Boolean groupable) {
            this.groupable = groupable;
            return this;
        }
        public Boolean getGroupable() {
            return this.groupable;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setMaxKeywordBytes(Integer maxKeywordBytes) {
            this.maxKeywordBytes = maxKeywordBytes;
            return this;
        }
        public Integer getMaxKeywordBytes() {
            return this.maxKeywordBytes;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setNullable(Boolean nullable) {
            this.nullable = nullable;
            return this;
        }
        public Boolean getNullable() {
            return this.nullable;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setSelectable(Boolean selectable) {
            this.selectable = selectable;
            return this;
        }
        public Boolean getSelectable() {
            return this.selectable;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setSensitive(Boolean sensitive) {
            this.sensitive = sensitive;
            return this;
        }
        public Boolean getSensitive() {
            return this.sensitive;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setSortable(Boolean sortable) {
            this.sortable = sortable;
            return this;
        }
        public Boolean getSortable() {
            return this.sortable;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setSupportedAggregateFunctions(java.util.List<String> supportedAggregateFunctions) {
            this.supportedAggregateFunctions = supportedAggregateFunctions;
            return this;
        }
        public java.util.List<String> getSupportedAggregateFunctions() {
            return this.supportedAggregateFunctions;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setSupportedOperators(java.util.List<String> supportedOperators) {
            this.supportedOperators = supportedOperators;
            return this;
        }
        public java.util.List<String> getSupportedOperators() {
            return this.supportedOperators;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setTextMatchMode(String textMatchMode) {
            this.textMatchMode = textMatchMode;
            return this;
        }
        public String getTextMatchMode() {
            return this.textMatchMode;
        }

        public DescribeAuditLogSchemaResponseBodyColumns setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
