// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class QueryAuditLogsResponseBody extends TeaModel {
    /**
     * <p>The returned column definitions.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Name&quot;:&quot;account&quot;,&quot;Type&quot;:&quot;string&quot;}]</p>
     */
    @NameInMap("Columns")
    public java.util.List<QueryAuditLogsResponseBodyColumns> columns;

    /**
     * <p>The data integrity information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Status&quot;:&quot;READY&quot;,&quot;CompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;LatestEventTime&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;IngestionLagSeconds&quot;:1}</p>
     */
    @NameInMap("DataCompleteness")
    public QueryAuditLogsResponseBodyDataCompleteness dataCompleteness;

    /**
     * <p>Indicates whether the result is from a dry run.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The estimated number of bytes to be scanned. This is returned during a dry run.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("EstimatedScannedBytes")
    public Long estimatedScannedBytes;

    /**
     * <p>The maximum number of records to return for this query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The cursor for the next page. An empty value indicates that no more data is available.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-token-from-previous-response</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The query ID.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("QueryId")
    public String queryId;

    /**
     * <p>The list of SQL asset detail records. Each record is a dynamic key-value structure, and the field types are defined by the columns with the same names in Columns.</p>
     * 
     * <strong>example:</strong>
     * <p>[{}]</p>
     */
    @NameInMap("Records")
    public java.util.List<java.util.Map<String, ?>> records;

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
     * <p>The snapshot ID used for the detail pagination chain in this request. Subsequent pages maintain the same snapshot ID.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("SnapshotId")
    public String snapshotId;

    /**
     * <p>The query statistics information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ScannedBytes&quot;:1,&quot;ScannedRows&quot;:1,&quot;ReturnedRows&quot;:1,&quot;ElapsedMillis&quot;:1}</p>
     */
    @NameInMap("Statistics")
    public QueryAuditLogsResponseBodyStatistics statistics;

    /**
     * <p>Indicates whether the result is truncated.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Truncated")
    public Boolean truncated;

    /**
     * <p>The list of warning messages.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;example&quot;]</p>
     */
    @NameInMap("Warnings")
    public java.util.List<String> warnings;

    public static QueryAuditLogsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryAuditLogsResponseBody self = new QueryAuditLogsResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryAuditLogsResponseBody setColumns(java.util.List<QueryAuditLogsResponseBodyColumns> columns) {
        this.columns = columns;
        return this;
    }
    public java.util.List<QueryAuditLogsResponseBodyColumns> getColumns() {
        return this.columns;
    }

    public QueryAuditLogsResponseBody setDataCompleteness(QueryAuditLogsResponseBodyDataCompleteness dataCompleteness) {
        this.dataCompleteness = dataCompleteness;
        return this;
    }
    public QueryAuditLogsResponseBodyDataCompleteness getDataCompleteness() {
        return this.dataCompleteness;
    }

    public QueryAuditLogsResponseBody setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public QueryAuditLogsResponseBody setEstimatedScannedBytes(Long estimatedScannedBytes) {
        this.estimatedScannedBytes = estimatedScannedBytes;
        return this;
    }
    public Long getEstimatedScannedBytes() {
        return this.estimatedScannedBytes;
    }

    public QueryAuditLogsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public QueryAuditLogsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public QueryAuditLogsResponseBody setQueryId(String queryId) {
        this.queryId = queryId;
        return this;
    }
    public String getQueryId() {
        return this.queryId;
    }

    public QueryAuditLogsResponseBody setRecords(java.util.List<java.util.Map<String, ?>> records) {
        this.records = records;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getRecords() {
        return this.records;
    }

    public QueryAuditLogsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryAuditLogsResponseBody setSchemaVersion(String schemaVersion) {
        this.schemaVersion = schemaVersion;
        return this;
    }
    public String getSchemaVersion() {
        return this.schemaVersion;
    }

    public QueryAuditLogsResponseBody setSnapshotId(String snapshotId) {
        this.snapshotId = snapshotId;
        return this;
    }
    public String getSnapshotId() {
        return this.snapshotId;
    }

    public QueryAuditLogsResponseBody setStatistics(QueryAuditLogsResponseBodyStatistics statistics) {
        this.statistics = statistics;
        return this;
    }
    public QueryAuditLogsResponseBodyStatistics getStatistics() {
        return this.statistics;
    }

    public QueryAuditLogsResponseBody setTruncated(Boolean truncated) {
        this.truncated = truncated;
        return this;
    }
    public Boolean getTruncated() {
        return this.truncated;
    }

    public QueryAuditLogsResponseBody setWarnings(java.util.List<String> warnings) {
        this.warnings = warnings;
        return this;
    }
    public java.util.List<String> getWarnings() {
        return this.warnings;
    }

    public static class QueryAuditLogsResponseBodyColumns extends TeaModel {
        /**
         * <p>The historical aggregation capability flag. Grouping is subject to Groupable, and aggregate functions are subject to the SupportedAggregateFunctions of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Aggregatable")
        public Boolean aggregatable;

        /**
         * <p>The description of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Indicates whether the column can be used as a filter field. This is also subject to the limitations of SupportedOperators.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Filterable")
        public Boolean filterable;

        /**
         * <p>The name of the field. The original name returned by the current schema is used during the query.</p>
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
         * <p>Indicates whether the column can be used as an OrderBy field.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Sortable")
        public Boolean sortable;

        /**
         * <p>The filter operators supported by the field. Arbitrary operators cannot be used simply because the field is readable.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;EQ&quot;]</p>
         */
        @NameInMap("SupportedOperators")
        public java.util.List<String> supportedOperators;

        /**
         * <p>The logical type of the field. Values such as numbers, booleans, timestamps, and nulls are processed based on this type.</p>
         * 
         * <strong>example:</strong>
         * <p>string</p>
         */
        @NameInMap("Type")
        public String type;

        public static QueryAuditLogsResponseBodyColumns build(java.util.Map<String, ?> map) throws Exception {
            QueryAuditLogsResponseBodyColumns self = new QueryAuditLogsResponseBodyColumns();
            return TeaModel.build(map, self);
        }

        public QueryAuditLogsResponseBodyColumns setAggregatable(Boolean aggregatable) {
            this.aggregatable = aggregatable;
            return this;
        }
        public Boolean getAggregatable() {
            return this.aggregatable;
        }

        public QueryAuditLogsResponseBodyColumns setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public QueryAuditLogsResponseBodyColumns setFilterable(Boolean filterable) {
            this.filterable = filterable;
            return this;
        }
        public Boolean getFilterable() {
            return this.filterable;
        }

        public QueryAuditLogsResponseBodyColumns setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public QueryAuditLogsResponseBodyColumns setNullable(Boolean nullable) {
            this.nullable = nullable;
            return this;
        }
        public Boolean getNullable() {
            return this.nullable;
        }

        public QueryAuditLogsResponseBodyColumns setSortable(Boolean sortable) {
            this.sortable = sortable;
            return this;
        }
        public Boolean getSortable() {
            return this.sortable;
        }

        public QueryAuditLogsResponseBodyColumns setSupportedOperators(java.util.List<String> supportedOperators) {
            this.supportedOperators = supportedOperators;
            return this;
        }
        public java.util.List<String> getSupportedOperators() {
            return this.supportedOperators;
        }

        public QueryAuditLogsResponseBodyColumns setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class QueryAuditLogsResponseBodyDataCompleteness extends TeaModel {
        /**
         * <p>The committed data watermark in ISO 8601 format. If this is earlier than the request end time, the entire window cannot be claimed as complete.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("CompleteThrough")
        public String completeThrough;

        /**
         * <p>The estimated data ingestion lag in seconds. A missing value indicates that the lag is unknown and is not defaulted to 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IngestionLagSeconds")
        public Long ingestionLagSeconds;

        /**
         * <p>The time of the most recent event in the currently visible data, in ISO 8601 format. This value may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("LatestEventTime")
        public String latestEventTime;

        /**
         * <p>The current data completeness status. Combine this with CompleteThrough to determine window coverage. The status itself does not prove end-to-end zero loss.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("Status")
        public String status;

        public static QueryAuditLogsResponseBodyDataCompleteness build(java.util.Map<String, ?> map) throws Exception {
            QueryAuditLogsResponseBodyDataCompleteness self = new QueryAuditLogsResponseBodyDataCompleteness();
            return TeaModel.build(map, self);
        }

        public QueryAuditLogsResponseBodyDataCompleteness setCompleteThrough(String completeThrough) {
            this.completeThrough = completeThrough;
            return this;
        }
        public String getCompleteThrough() {
            return this.completeThrough;
        }

        public QueryAuditLogsResponseBodyDataCompleteness setIngestionLagSeconds(Long ingestionLagSeconds) {
            this.ingestionLagSeconds = ingestionLagSeconds;
            return this;
        }
        public Long getIngestionLagSeconds() {
            return this.ingestionLagSeconds;
        }

        public QueryAuditLogsResponseBodyDataCompleteness setLatestEventTime(String latestEventTime) {
            this.latestEventTime = latestEventTime;
            return this;
        }
        public String getLatestEventTime() {
            return this.latestEventTime;
        }

        public QueryAuditLogsResponseBodyDataCompleteness setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class QueryAuditLogsResponseBodyStatistics extends TeaModel {
        /**
         * <p>The query duration reported by the service for this request, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ElapsedMillis")
        public Long elapsedMillis;

        /**
         * <p>The number of rows returned in this response. This is not the total number of rows for the entire query or instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ReturnedRows")
        public Long returnedRows;

        /**
         * <p>The number of bytes scanned by this query. This is not equal to the number of bytes returned or downloaded.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ScannedBytes")
        public Long scannedBytes;

        /**
         * <p>The number of rows scanned by this query. This is not equal to the number of rows returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ScannedRows")
        public Long scannedRows;

        public static QueryAuditLogsResponseBodyStatistics build(java.util.Map<String, ?> map) throws Exception {
            QueryAuditLogsResponseBodyStatistics self = new QueryAuditLogsResponseBodyStatistics();
            return TeaModel.build(map, self);
        }

        public QueryAuditLogsResponseBodyStatistics setElapsedMillis(Long elapsedMillis) {
            this.elapsedMillis = elapsedMillis;
            return this;
        }
        public Long getElapsedMillis() {
            return this.elapsedMillis;
        }

        public QueryAuditLogsResponseBodyStatistics setReturnedRows(Long returnedRows) {
            this.returnedRows = returnedRows;
            return this;
        }
        public Long getReturnedRows() {
            return this.returnedRows;
        }

        public QueryAuditLogsResponseBodyStatistics setScannedBytes(Long scannedBytes) {
            this.scannedBytes = scannedBytes;
            return this;
        }
        public Long getScannedBytes() {
            return this.scannedBytes;
        }

        public QueryAuditLogsResponseBodyStatistics setScannedRows(Long scannedRows) {
            this.scannedRows = scannedRows;
            return this;
        }
        public Long getScannedRows() {
            return this.scannedRows;
        }

    }

}
