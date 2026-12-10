// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeSQLCatalogTemplateResponseBody extends TeaModel {
    /**
     * <p>The published catalog version read in this request, which is used to interpret the version and pagination consistency of template facts.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Generation")
    public Long generation;

    /**
     * <p>The source commit watermark for the template facts in ISO 8601 format. This is not an end-to-end zero-loss proof from the source to the data lake.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("LatestSourceCompleteThrough")
    public String latestSourceCompleteThrough;

    /**
     * <p>The source snapshot identifier corresponding to the currently published template facts. This cannot be parsed by the client.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("LatestSourceSnapshotId")
    public String latestSourceSnapshotId;

    /**
     * <p>The version of the SQL template normalization rules. The template identifier or body may change after an upgrade.</p>
     * 
     * <strong>example:</strong>
     * <p>normalizer-version-from-response</p>
     */
    @NameInMap("NormalizerVersion")
    public String normalizerVersion;

    /**
     * <p>The ID of the request, which is used for troubleshooting. This is not an asynchronous task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000000</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The details of a single SQL template for the current instance. The fields are subject to the current published version and available facts.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;TemplateId&quot;:&quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;TemplateSQL&quot;:&quot;SELECT id FROM example_table WHERE id = ?&quot;,&quot;TemplateSQLSHA256&quot;:&quot;example&quot;,&quot;TemplateSQLFullBytes&quot;:1,&quot;TemplateSQLStoredBytes&quot;:1,&quot;TemplateSQLTruncated&quot;:false,&quot;SQLType&quot;:&quot;SELECT&quot;,&quot;DatabaseName&quot;:&quot;example_db&quot;,&quot;TableNames&quot;:[&quot;example_table&quot;],&quot;ParameterVersion&quot;:&quot;example&quot;,&quot;ParameterHash&quot;:&quot;example&quot;,&quot;ExecutionCountTotal&quot;:1,&quot;ExecutionCount30Days&quot;:1,&quot;UsageWindowStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;UsageWindowEnd&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;ErrorCount30Days&quot;:1,&quot;ErrorRate30Days&quot;:&quot;example&quot;,&quot;AverageLatencyMicroseconds30Days&quot;:1,&quot;MaximumLatencyMicroseconds30Days&quot;:1,&quot;P95LatencyMicroseconds30Days&quot;:1,&quot;RowsExamined30Days&quot;:1,&quot;AffectedRows30Days&quot;:1,&quot;FirstSeenAt&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;LastSeenAt&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;AnomalyFlags&quot;:[&quot;example&quot;],&quot;AnomalyEvidence&quot;:{},&quot;SourceSnapshotId&quot;:&quot;example&quot;,&quot;SourceCompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;UpdatedGeneration&quot;:1,&quot;RepresentativeSQL&quot;:&quot;SELECT id FROM example_table WHERE id = 1&quot;,&quot;ExecutionCount7Days&quot;:1,&quot;ErrorCount7Days&quot;:1,&quot;ErrorRate7Days&quot;:&quot;0.0100000000&quot;,&quot;LatencySampleCount7Days&quot;:1,&quot;AverageLatencyMicroseconds7Days&quot;:1,&quot;MaximumLatencyMicroseconds7Days&quot;:1,&quot;P95LatencyMicroseconds7Days&quot;:1,&quot;P99LatencyMicroseconds7Days&quot;:1,&quot;RowsExamined7Days&quot;:1,&quot;AffectedRows7Days&quot;:1,&quot;FactsAsOf&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;CoverageStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;CoverageMode&quot;:&quot;coverage-mode-from-response&quot;,&quot;CurrentTop&quot;:true,&quot;ProfileStatus&quot;:&quot;READY&quot;,&quot;ProfileTaskId&quot;:&quot;00000000-0000-0000-0000-000000000001&quot;,&quot;Profile&quot;:{},&quot;ManualProfile&quot;:{},&quot;Tags&quot;:[&quot;example&quot;],&quot;ThrottleRuleReferences&quot;:[{}],&quot;AlertRuleReferences&quot;:[{}],&quot;ProfileVersion&quot;:1,&quot;SQLDigest&quot;:&quot;aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;CatalogAvailable&quot;:false,&quot;TableList&quot;:&quot;example_table&quot;}</p>
     */
    @NameInMap("Template")
    public DescribeSQLCatalogTemplateResponseBodyTemplate template;

    public static DescribeSQLCatalogTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSQLCatalogTemplateResponseBody self = new DescribeSQLCatalogTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSQLCatalogTemplateResponseBody setGeneration(Long generation) {
        this.generation = generation;
        return this;
    }
    public Long getGeneration() {
        return this.generation;
    }

    public DescribeSQLCatalogTemplateResponseBody setLatestSourceCompleteThrough(String latestSourceCompleteThrough) {
        this.latestSourceCompleteThrough = latestSourceCompleteThrough;
        return this;
    }
    public String getLatestSourceCompleteThrough() {
        return this.latestSourceCompleteThrough;
    }

    public DescribeSQLCatalogTemplateResponseBody setLatestSourceSnapshotId(String latestSourceSnapshotId) {
        this.latestSourceSnapshotId = latestSourceSnapshotId;
        return this;
    }
    public String getLatestSourceSnapshotId() {
        return this.latestSourceSnapshotId;
    }

    public DescribeSQLCatalogTemplateResponseBody setNormalizerVersion(String normalizerVersion) {
        this.normalizerVersion = normalizerVersion;
        return this;
    }
    public String getNormalizerVersion() {
        return this.normalizerVersion;
    }

    public DescribeSQLCatalogTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSQLCatalogTemplateResponseBody setTemplate(DescribeSQLCatalogTemplateResponseBodyTemplate template) {
        this.template = template;
        return this;
    }
    public DescribeSQLCatalogTemplateResponseBodyTemplate getTemplate() {
        return this.template;
    }

    public static class DescribeSQLCatalogTemplateResponseBodyTemplate extends TeaModel {
        /**
         * <p>The reserved 30-day total affected rows field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AffectedRows30Days")
        public Long affectedRows30Days;

        /**
         * <p>The total number of affected rows within the current 7-day window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AffectedRows7Days")
        public Long affectedRows7Days;

        /**
         * <p>The references to associated alert rules. A missing value or an empty list only indicates that no associated items are returned in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>[{}]</p>
         */
        @NameInMap("AlertRuleReferences")
        public java.util.List<java.util.Map<String, ?>> alertRuleReferences;

        /**
         * <p>The anomaly evidence object returned on demand, which may contain sensitive SQL statements. The absence of this object does not prove that no anomalies exist.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("AnomalyEvidence")
        public java.util.Map<String, ?> anomalyEvidence;

        /**
         * <p>The reserved list of template anomaly flags. The absence of this list does not prove that no anomalies exist.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        @NameInMap("AnomalyFlags")
        public java.util.List<String> anomalyFlags;

        /**
         * <p>The reserved field for the 30-day average time to execute the template, in microseconds. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AverageLatencyMicroseconds30Days")
        public Long averageLatencyMicroseconds30Days;

        /**
         * <p>The average time to execute the template within the current 7-day window, in microseconds. This can be empty when no duration samples are available.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AverageLatencyMicroseconds7Days")
        public Long averageLatencyMicroseconds7Days;

        /**
         * <p>Indicates whether catalog metadata is available for the window statistics item. A value of false does not negate the window execution metrics for this item.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("CatalogAvailable")
        public Boolean catalogAvailable;

        /**
         * <p>The fact coverage mode identifier, which is used to interpret the current data coverage. This does not equate to end-to-end integrity certification.</p>
         * 
         * <strong>example:</strong>
         * <p>coverage-mode-from-response</p>
         */
        @NameInMap("CoverageMode")
        public String coverageMode;

        /**
         * <p>The earliest time actually covered by the current facts. Do not pad previously uncovered time with zeros.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("CoverageStart")
        public String coverageStart;

        /**
         * <p>Indicates whether the template belongs to the top set maintained by the current service. This is not a ranking of all templates in the entire instance.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CurrentTop")
        public Boolean currentTop;

        /**
         * <p>The name of the primary database. The request uses equality filtering. If the returned value is empty, do not substitute it with another database.</p>
         * 
         * <strong>example:</strong>
         * <p>example_db</p>
         */
        @NameInMap("DatabaseName")
        public String databaseName;

        /**
         * <p>The reserved 30-day error count field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ErrorCount30Days")
        public Long errorCount30Days;

        /**
         * <p>The number of erroneous SQL executions within the current 7-day fact window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ErrorCount7Days")
        public Long errorCount7Days;

        /**
         * <p>The reserved 30-day error rate field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ErrorRate30Days")
        public String errorRate30Days;

        /**
         * <p>The ratio of the error count to the number of times the database will execute the template, represented as a decimal character string, not a percentage. Multiply by 100 to display as a percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0100000000</p>
         */
        @NameInMap("ErrorRate7Days")
        public String errorRate7Days;

        /**
         * <p>The reserved field for the 30-day count of times the database will execute the template. The current standard catalog relies on the 7-day field and does not treat a missing value as 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCount30Days")
        public Long executionCount30Days;

        /**
         * <p>The number of SQL executions within the current 7-day fact window. For actual coverage, refer to UsageWindowStart, UsageWindowEnd, CoverageStart, and FactsAsOf.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCount7Days")
        public Long executionCount7Days;

        /**
         * <p>The reserved field for the cumulative count of times the database will execute the template. The current standard catalog does not guarantee the return of cumulative values.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCountTotal")
        public Long executionCountTotal;

        /**
         * <p>The statistical cutoff time for the current template facts, in ISO 8601 format. A missing value indicates that the statistical watermark is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("FactsAsOf")
        public String factsAsOf;

        /**
         * <p>The time when the catalog first observed this template, in ISO 8601 format. This is not guaranteed to be the historical first execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("FirstSeenAt")
        public String firstSeenAt;

        /**
         * <p>The time when the catalog last observed this template, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("LastSeenAt")
        public String lastSeenAt;

        /**
         * <p>The number of samples involved in latency statistics within the current 7-day window. This does not necessarily equal the total number of executions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LatencySampleCount7Days")
        public Long latencySampleCount7Days;

        /**
         * <p>The user-confirmed or revised profile object. Pass an empty object to clear the manual profile. Dynamic members may be JSON strings, and consumers must process them according to their value types.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("ManualProfile")
        public java.util.Map<String, ?> manualProfile;

        /**
         * <p>The reserved field for the 30-day maximum time to execute the template, in microseconds. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaximumLatencyMicroseconds30Days")
        public Long maximumLatencyMicroseconds30Days;

        /**
         * <p>The maximum time to execute the template within the current 7-day window, in microseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaximumLatencyMicroseconds7Days")
        public Long maximumLatencyMicroseconds7Days;

        /**
         * <p>The reserved 30-day P95 latency field, in microseconds. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("P95LatencyMicroseconds30Days")
        public Long p95LatencyMicroseconds30Days;

        /**
         * <p>The reserved 7-day P95 latency field, in microseconds. This is empty when no valid percentiles are available, and is not replaced by the average or maximum value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("P95LatencyMicroseconds7Days")
        public Long p95LatencyMicroseconds7Days;

        /**
         * <p>The reserved 7-day P99 latency field, in microseconds. This is empty when no valid percentiles are available.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("P99LatencyMicroseconds7Days")
        public Long p99LatencyMicroseconds7Days;

        /**
         * <p>The reserved parameter profile digest field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ParameterHash")
        public String parameterHash;

        /**
         * <p>The reserved parameter profile version field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ParameterVersion")
        public String parameterVersion;

        /**
         * <p>The AI-generated profile object. This can be empty when no profile is available. The object members have a dynamic structure and cannot be treated as verified business or execution plan facts.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("Profile")
        public java.util.Map<String, ?> profile;

        /**
         * <p>The profile status, such as NONE, PENDING, PROCESSING, READY, or FAILED. NONE indicates that no profile is available. READY does not mean that the SQL statement has been optimized.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("ProfileStatus")
        public String profileStatus;

        /**
         * <p>The identifier of the currently visible profiling task. This may be empty and is not equivalent to the instance switch task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000001</p>
         */
        @NameInMap("ProfileTaskId")
        public String profileTaskId;

        /**
         * <p>The current version of the profile and user edits. During modifications, use the recently read version as ExpectedProfileVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProfileVersion")
        public Long profileVersion;

        /**
         * <p>The representative SQL sample, returned only on demand. A single sample cannot prove that all executions are identical.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT id FROM example_table WHERE id = 1</p>
         */
        @NameInMap("RepresentativeSQL")
        public String representativeSQL;

        /**
         * <p>The reserved 30-day total rows examined field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RowsExamined30Days")
        public Long rowsExamined30Days;

        /**
         * <p>The total number of rows examined within the current 7-day window, not the average number of rows examined.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RowsExamined7Days")
        public Long rowsExamined7Days;

        /**
         * <p>The available native SQL digest, which may be empty. Do not reverse-engineer this value from the TemplateId.</p>
         * 
         * <strong>example:</strong>
         * <p>aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("SQLDigest")
        public String SQLDigest;

        /**
         * <p>The SQL type, such as SELECT. In the standard catalog mode, this is used for equality filtering. The window mode does not accept this filter condition.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT</p>
         */
        @NameInMap("SQLType")
        public String SQLType;

        /**
         * <p>The source watermark for the current template facts, in ISO 8601 format. A missing value indicates that the watermark is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("SourceCompleteThrough")
        public String sourceCompleteThrough;

        /**
         * <p>The source snapshot identifier corresponding to the template facts.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("SourceSnapshotId")
        public String sourceSnapshotId;

        /**
         * <p>The native table name text. The original value on the data lake side is retained. Completeness is not guaranteed, and the value is not split by commas.</p>
         * 
         * <strong>example:</strong>
         * <p>example_table</p>
         */
        @NameInMap("TableList")
        public String tableList;

        /**
         * <p>The list of table names referenced by historical SQL statements. This does not prove that the tables currently exist, nor is it a complete list of tables in the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example_table&quot;]</p>
         */
        @NameInMap("TableNames")
        public java.util.List<String> tableNames;

        /**
         * <p>The list of user tags. This must be provided during modifications. A maximum of 20 tags are allowed. Each tag must be 1 to 64 UTF-8 bytes in length after leading and trailing whitespaces are removed. Pass an empty array to clear the tags.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        @NameInMap("Tags")
        public java.util.List<String> tags;

        /**
         * <p>The SQL template identifier, in the format of t2_ followed by 64 lowercase hexadecimal characters. Obtain this value from the template list of the current instance.</p>
         * 
         * <strong>example:</strong>
         * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("TemplateId")
        public String templateId;

        /**
         * <p>The parameterized SQL template body. This is returned only when IncludeSQL is explicitly enabled in the allowed request mode. It may contain business-sensitive information.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT id FROM example_table WHERE id = ?</p>
         */
        @NameInMap("TemplateSQL")
        public String templateSQL;

        /**
         * <p>The reserved field for the UTF-8 byte count of the full template body. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TemplateSQLFullBytes")
        public Long templateSQLFullBytes;

        /**
         * <p>The reserved template body digest field. The current implementation may not return this field. Do not fabricate this value on the client side.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("TemplateSQLSHA256")
        public String templateSQLSHA256;

        /**
         * <p>The reserved field for the UTF-8 byte count of the stored template body. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TemplateSQLStoredBytes")
        public Long templateSQLStoredBytes;

        /**
         * <p>The reserved truncation flag for the template body. The absence of this field does not equate to false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("TemplateSQLTruncated")
        public Boolean templateSQLTruncated;

        /**
         * <p>The references to associated SQL throttling rules. The dynamic object is not an authorization or parameter for creating throttling rules.</p>
         * 
         * <strong>example:</strong>
         * <p>[{}]</p>
         */
        @NameInMap("ThrottleRuleReferences")
        public java.util.List<java.util.Map<String, ?>> throttleRuleReferences;

        /**
         * <p>The reserved template update version field. The current implementation may not return this field. Do not infer that the template has not been updated based on its absence.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("UpdatedGeneration")
        public Long updatedGeneration;

        /**
         * <p>The end time of the template statistics fact window in ISO 8601 format. This end time is exclusive.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("UsageWindowEnd")
        public String usageWindowEnd;

        /**
         * <p>The start time of the template statistics fact window in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("UsageWindowStart")
        public String usageWindowStart;

        public static DescribeSQLCatalogTemplateResponseBodyTemplate build(java.util.Map<String, ?> map) throws Exception {
            DescribeSQLCatalogTemplateResponseBodyTemplate self = new DescribeSQLCatalogTemplateResponseBodyTemplate();
            return TeaModel.build(map, self);
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setAffectedRows30Days(Long affectedRows30Days) {
            this.affectedRows30Days = affectedRows30Days;
            return this;
        }
        public Long getAffectedRows30Days() {
            return this.affectedRows30Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setAffectedRows7Days(Long affectedRows7Days) {
            this.affectedRows7Days = affectedRows7Days;
            return this;
        }
        public Long getAffectedRows7Days() {
            return this.affectedRows7Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setAlertRuleReferences(java.util.List<java.util.Map<String, ?>> alertRuleReferences) {
            this.alertRuleReferences = alertRuleReferences;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getAlertRuleReferences() {
            return this.alertRuleReferences;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setAnomalyEvidence(java.util.Map<String, ?> anomalyEvidence) {
            this.anomalyEvidence = anomalyEvidence;
            return this;
        }
        public java.util.Map<String, ?> getAnomalyEvidence() {
            return this.anomalyEvidence;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setAnomalyFlags(java.util.List<String> anomalyFlags) {
            this.anomalyFlags = anomalyFlags;
            return this;
        }
        public java.util.List<String> getAnomalyFlags() {
            return this.anomalyFlags;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setAverageLatencyMicroseconds30Days(Long averageLatencyMicroseconds30Days) {
            this.averageLatencyMicroseconds30Days = averageLatencyMicroseconds30Days;
            return this;
        }
        public Long getAverageLatencyMicroseconds30Days() {
            return this.averageLatencyMicroseconds30Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setAverageLatencyMicroseconds7Days(Long averageLatencyMicroseconds7Days) {
            this.averageLatencyMicroseconds7Days = averageLatencyMicroseconds7Days;
            return this;
        }
        public Long getAverageLatencyMicroseconds7Days() {
            return this.averageLatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setCatalogAvailable(Boolean catalogAvailable) {
            this.catalogAvailable = catalogAvailable;
            return this;
        }
        public Boolean getCatalogAvailable() {
            return this.catalogAvailable;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setCoverageMode(String coverageMode) {
            this.coverageMode = coverageMode;
            return this;
        }
        public String getCoverageMode() {
            return this.coverageMode;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setCoverageStart(String coverageStart) {
            this.coverageStart = coverageStart;
            return this;
        }
        public String getCoverageStart() {
            return this.coverageStart;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setCurrentTop(Boolean currentTop) {
            this.currentTop = currentTop;
            return this;
        }
        public Boolean getCurrentTop() {
            return this.currentTop;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setErrorCount30Days(Long errorCount30Days) {
            this.errorCount30Days = errorCount30Days;
            return this;
        }
        public Long getErrorCount30Days() {
            return this.errorCount30Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setErrorCount7Days(Long errorCount7Days) {
            this.errorCount7Days = errorCount7Days;
            return this;
        }
        public Long getErrorCount7Days() {
            return this.errorCount7Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setErrorRate30Days(String errorRate30Days) {
            this.errorRate30Days = errorRate30Days;
            return this;
        }
        public String getErrorRate30Days() {
            return this.errorRate30Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setErrorRate7Days(String errorRate7Days) {
            this.errorRate7Days = errorRate7Days;
            return this;
        }
        public String getErrorRate7Days() {
            return this.errorRate7Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setExecutionCount30Days(Long executionCount30Days) {
            this.executionCount30Days = executionCount30Days;
            return this;
        }
        public Long getExecutionCount30Days() {
            return this.executionCount30Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setExecutionCount7Days(Long executionCount7Days) {
            this.executionCount7Days = executionCount7Days;
            return this;
        }
        public Long getExecutionCount7Days() {
            return this.executionCount7Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setExecutionCountTotal(Long executionCountTotal) {
            this.executionCountTotal = executionCountTotal;
            return this;
        }
        public Long getExecutionCountTotal() {
            return this.executionCountTotal;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setFactsAsOf(String factsAsOf) {
            this.factsAsOf = factsAsOf;
            return this;
        }
        public String getFactsAsOf() {
            return this.factsAsOf;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setFirstSeenAt(String firstSeenAt) {
            this.firstSeenAt = firstSeenAt;
            return this;
        }
        public String getFirstSeenAt() {
            return this.firstSeenAt;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setLastSeenAt(String lastSeenAt) {
            this.lastSeenAt = lastSeenAt;
            return this;
        }
        public String getLastSeenAt() {
            return this.lastSeenAt;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setLatencySampleCount7Days(Long latencySampleCount7Days) {
            this.latencySampleCount7Days = latencySampleCount7Days;
            return this;
        }
        public Long getLatencySampleCount7Days() {
            return this.latencySampleCount7Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setManualProfile(java.util.Map<String, ?> manualProfile) {
            this.manualProfile = manualProfile;
            return this;
        }
        public java.util.Map<String, ?> getManualProfile() {
            return this.manualProfile;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setMaximumLatencyMicroseconds30Days(Long maximumLatencyMicroseconds30Days) {
            this.maximumLatencyMicroseconds30Days = maximumLatencyMicroseconds30Days;
            return this;
        }
        public Long getMaximumLatencyMicroseconds30Days() {
            return this.maximumLatencyMicroseconds30Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setMaximumLatencyMicroseconds7Days(Long maximumLatencyMicroseconds7Days) {
            this.maximumLatencyMicroseconds7Days = maximumLatencyMicroseconds7Days;
            return this;
        }
        public Long getMaximumLatencyMicroseconds7Days() {
            return this.maximumLatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setP95LatencyMicroseconds30Days(Long p95LatencyMicroseconds30Days) {
            this.p95LatencyMicroseconds30Days = p95LatencyMicroseconds30Days;
            return this;
        }
        public Long getP95LatencyMicroseconds30Days() {
            return this.p95LatencyMicroseconds30Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setP95LatencyMicroseconds7Days(Long p95LatencyMicroseconds7Days) {
            this.p95LatencyMicroseconds7Days = p95LatencyMicroseconds7Days;
            return this;
        }
        public Long getP95LatencyMicroseconds7Days() {
            return this.p95LatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setP99LatencyMicroseconds7Days(Long p99LatencyMicroseconds7Days) {
            this.p99LatencyMicroseconds7Days = p99LatencyMicroseconds7Days;
            return this;
        }
        public Long getP99LatencyMicroseconds7Days() {
            return this.p99LatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setParameterHash(String parameterHash) {
            this.parameterHash = parameterHash;
            return this;
        }
        public String getParameterHash() {
            return this.parameterHash;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setParameterVersion(String parameterVersion) {
            this.parameterVersion = parameterVersion;
            return this;
        }
        public String getParameterVersion() {
            return this.parameterVersion;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setProfile(java.util.Map<String, ?> profile) {
            this.profile = profile;
            return this;
        }
        public java.util.Map<String, ?> getProfile() {
            return this.profile;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setProfileStatus(String profileStatus) {
            this.profileStatus = profileStatus;
            return this;
        }
        public String getProfileStatus() {
            return this.profileStatus;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setProfileTaskId(String profileTaskId) {
            this.profileTaskId = profileTaskId;
            return this;
        }
        public String getProfileTaskId() {
            return this.profileTaskId;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setProfileVersion(Long profileVersion) {
            this.profileVersion = profileVersion;
            return this;
        }
        public Long getProfileVersion() {
            return this.profileVersion;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setRepresentativeSQL(String representativeSQL) {
            this.representativeSQL = representativeSQL;
            return this;
        }
        public String getRepresentativeSQL() {
            return this.representativeSQL;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setRowsExamined30Days(Long rowsExamined30Days) {
            this.rowsExamined30Days = rowsExamined30Days;
            return this;
        }
        public Long getRowsExamined30Days() {
            return this.rowsExamined30Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setRowsExamined7Days(Long rowsExamined7Days) {
            this.rowsExamined7Days = rowsExamined7Days;
            return this;
        }
        public Long getRowsExamined7Days() {
            return this.rowsExamined7Days;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setSQLDigest(String SQLDigest) {
            this.SQLDigest = SQLDigest;
            return this;
        }
        public String getSQLDigest() {
            return this.SQLDigest;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setSQLType(String SQLType) {
            this.SQLType = SQLType;
            return this;
        }
        public String getSQLType() {
            return this.SQLType;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setSourceCompleteThrough(String sourceCompleteThrough) {
            this.sourceCompleteThrough = sourceCompleteThrough;
            return this;
        }
        public String getSourceCompleteThrough() {
            return this.sourceCompleteThrough;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setSourceSnapshotId(String sourceSnapshotId) {
            this.sourceSnapshotId = sourceSnapshotId;
            return this;
        }
        public String getSourceSnapshotId() {
            return this.sourceSnapshotId;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setTableList(String tableList) {
            this.tableList = tableList;
            return this;
        }
        public String getTableList() {
            return this.tableList;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setTableNames(java.util.List<String> tableNames) {
            this.tableNames = tableNames;
            return this;
        }
        public java.util.List<String> getTableNames() {
            return this.tableNames;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setTemplateId(String templateId) {
            this.templateId = templateId;
            return this;
        }
        public String getTemplateId() {
            return this.templateId;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setTemplateSQL(String templateSQL) {
            this.templateSQL = templateSQL;
            return this;
        }
        public String getTemplateSQL() {
            return this.templateSQL;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setTemplateSQLFullBytes(Long templateSQLFullBytes) {
            this.templateSQLFullBytes = templateSQLFullBytes;
            return this;
        }
        public Long getTemplateSQLFullBytes() {
            return this.templateSQLFullBytes;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setTemplateSQLSHA256(String templateSQLSHA256) {
            this.templateSQLSHA256 = templateSQLSHA256;
            return this;
        }
        public String getTemplateSQLSHA256() {
            return this.templateSQLSHA256;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setTemplateSQLStoredBytes(Long templateSQLStoredBytes) {
            this.templateSQLStoredBytes = templateSQLStoredBytes;
            return this;
        }
        public Long getTemplateSQLStoredBytes() {
            return this.templateSQLStoredBytes;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setTemplateSQLTruncated(Boolean templateSQLTruncated) {
            this.templateSQLTruncated = templateSQLTruncated;
            return this;
        }
        public Boolean getTemplateSQLTruncated() {
            return this.templateSQLTruncated;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setThrottleRuleReferences(java.util.List<java.util.Map<String, ?>> throttleRuleReferences) {
            this.throttleRuleReferences = throttleRuleReferences;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getThrottleRuleReferences() {
            return this.throttleRuleReferences;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setUpdatedGeneration(Long updatedGeneration) {
            this.updatedGeneration = updatedGeneration;
            return this;
        }
        public Long getUpdatedGeneration() {
            return this.updatedGeneration;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setUsageWindowEnd(String usageWindowEnd) {
            this.usageWindowEnd = usageWindowEnd;
            return this;
        }
        public String getUsageWindowEnd() {
            return this.usageWindowEnd;
        }

        public DescribeSQLCatalogTemplateResponseBodyTemplate setUsageWindowStart(String usageWindowStart) {
            this.usageWindowStart = usageWindowStart;
            return this;
        }
        public String getUsageWindowStart() {
            return this.usageWindowStart;
        }

    }

}
