// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeSQLCatalogTemplatesResponseBody extends TeaModel {
    /**
     * <p>The data watermark and completeness status for this read operation. This only describes the visible commit range and does not prove zero data loss at the source.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Status&quot;:&quot;READY&quot;,&quot;CompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;}</p>
     */
    @NameInMap("DataCompleteness")
    public DescribeSQLCatalogTemplatesResponseBodyDataCompleteness dataCompleteness;

    /**
     * <p>The catalog release version for this read operation, which is used to interpret the version and pagination consistency of template facts.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Generation")
    public Long generation;

    /**
     * <p>The source commit watermark for the template facts in ISO 8601 format. This is not a proof of end-to-end zero data loss from the source to the data lake.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("LatestSourceCompleteThrough")
    public String latestSourceCompleteThrough;

    /**
     * <p>The source snapshot identifier corresponding to the currently published template facts. This identifier cannot be parsed by the client.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("LatestSourceSnapshotId")
    public String latestSourceSnapshotId;

    /**
     * <p>The opaque cursor for the next page. To retrieve the next page, keep all other parameters identical and replace only this value. An empty value indicates that the read view is fully consumed. If the cursor expires, restart the query from the first page.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-token-from-previous-response</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The SQL template normalization rule version. Template identifiers or text may change after an upgrade.</p>
     * 
     * <strong>example:</strong>
     * <p>normalizer-version-from-response</p>
     */
    @NameInMap("NormalizerVersion")
    public String normalizerVersion;

    /**
     * <p>The request ID used for troubleshooting. This is not an asynchronous task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000000</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The statistics mode. ROLLING_7_DAYS represents the catalog fact window, and QUERY_RANGE represents the user-specified time window. Do not mix metrics between modes.</p>
     * 
     * <strong>example:</strong>
     * <p>ROLLING_7_DAYS</p>
     */
    @NameInMap("StatisticsWindow")
    public String statisticsWindow;

    /**
     * <p>The list of SQL template profiles. The list does not return the template text or anomaly evidence.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;TemplateId&quot;:&quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;TemplateSQLSHA256&quot;:&quot;example&quot;,&quot;TemplateSQLFullBytes&quot;:1,&quot;TemplateSQLStoredBytes&quot;:1,&quot;TemplateSQLTruncated&quot;:false,&quot;SQLType&quot;:&quot;SELECT&quot;,&quot;DatabaseName&quot;:&quot;example_db&quot;,&quot;TableNames&quot;:[&quot;example_table&quot;],&quot;ParameterVersion&quot;:&quot;example&quot;,&quot;ParameterHash&quot;:&quot;example&quot;,&quot;ExecutionCountTotal&quot;:1,&quot;ExecutionCount30Days&quot;:1,&quot;UsageWindowStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;UsageWindowEnd&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;ErrorCount30Days&quot;:1,&quot;ErrorRate30Days&quot;:&quot;example&quot;,&quot;AverageLatencyMicroseconds30Days&quot;:1,&quot;MaximumLatencyMicroseconds30Days&quot;:1,&quot;P95LatencyMicroseconds30Days&quot;:1,&quot;RowsExamined30Days&quot;:1,&quot;AffectedRows30Days&quot;:1,&quot;FirstSeenAt&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;LastSeenAt&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;AnomalyFlags&quot;:[&quot;example&quot;],&quot;SourceSnapshotId&quot;:&quot;example&quot;,&quot;SourceCompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;UpdatedGeneration&quot;:1,&quot;ExecutionCount7Days&quot;:1,&quot;ErrorCount7Days&quot;:1,&quot;ErrorRate7Days&quot;:&quot;0.0100000000&quot;,&quot;LatencySampleCount7Days&quot;:1,&quot;AverageLatencyMicroseconds7Days&quot;:1,&quot;MaximumLatencyMicroseconds7Days&quot;:1,&quot;P95LatencyMicroseconds7Days&quot;:1,&quot;P99LatencyMicroseconds7Days&quot;:1,&quot;RowsExamined7Days&quot;:1,&quot;AffectedRows7Days&quot;:1,&quot;FactsAsOf&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;CoverageStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;CoverageMode&quot;:&quot;coverage-mode-from-response&quot;,&quot;CurrentTop&quot;:true,&quot;ProfileStatus&quot;:&quot;READY&quot;,&quot;ProfileTaskId&quot;:&quot;00000000-0000-0000-0000-000000000001&quot;,&quot;Profile&quot;:{},&quot;ManualProfile&quot;:{},&quot;Tags&quot;:[&quot;example&quot;],&quot;ThrottleRuleReferences&quot;:[{}],&quot;AlertRuleReferences&quot;:[{}],&quot;ProfileVersion&quot;:1,&quot;SQLDigest&quot;:&quot;aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;TemplateSQL&quot;:&quot;SELECT id FROM example_table WHERE id = ?&quot;,&quot;CatalogAvailable&quot;:false,&quot;WindowMetrics&quot;:{&quot;ExecutionCount&quot;:1,&quot;ErrorCount&quot;:1,&quot;AverageLatencyMicroseconds&quot;:1,&quot;MaximumLatencyMicroseconds&quot;:1,&quot;RowsExamined&quot;:1},&quot;TableList&quot;:&quot;example_table&quot;}]</p>
     */
    @NameInMap("Templates")
    public java.util.List<DescribeSQLCatalogTemplatesResponseBodyTemplates> templates;

    /**
     * <p>The window trend granularity. Valid values: 1m, 5m, 15m, 1h, 6h, and 1d. If this parameter is omitted, the service selects a granularity that meets the data point budget.</p>
     * 
     * <strong>example:</strong>
     * <p>1h</p>
     */
    @NameInMap("TimeBucketInterval")
    public String timeBucketInterval;

    /**
     * <p>The trend time buckets for the template. The standard mode uses existing calendar-day facts, and the window mode uses the specified time window. Missing coverage cannot be filled with zeros.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;TemplateId&quot;:&quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;BucketStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;ExecutionCount&quot;:1}]</p>
     */
    @NameInMap("TrendPoints")
    public java.util.List<DescribeSQLCatalogTemplatesResponseBodyTrendPoints> trendPoints;

    /**
     * <p>The fixed top 5 members selected by total execution count across the full window, independent of ranking metrics.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;TemplateId&quot;:&quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;TemplateSQLSHA256&quot;:&quot;example&quot;,&quot;TemplateSQLFullBytes&quot;:1,&quot;TemplateSQLStoredBytes&quot;:1,&quot;TemplateSQLTruncated&quot;:false,&quot;SQLType&quot;:&quot;SELECT&quot;,&quot;DatabaseName&quot;:&quot;example_db&quot;,&quot;TableNames&quot;:[&quot;example_table&quot;],&quot;ParameterVersion&quot;:&quot;example&quot;,&quot;ParameterHash&quot;:&quot;example&quot;,&quot;ExecutionCountTotal&quot;:1,&quot;ExecutionCount30Days&quot;:1,&quot;UsageWindowStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;UsageWindowEnd&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;ErrorCount30Days&quot;:1,&quot;ErrorRate30Days&quot;:&quot;example&quot;,&quot;AverageLatencyMicroseconds30Days&quot;:1,&quot;MaximumLatencyMicroseconds30Days&quot;:1,&quot;P95LatencyMicroseconds30Days&quot;:1,&quot;RowsExamined30Days&quot;:1,&quot;AffectedRows30Days&quot;:1,&quot;FirstSeenAt&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;LastSeenAt&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;AnomalyFlags&quot;:[&quot;example&quot;],&quot;SourceSnapshotId&quot;:&quot;example&quot;,&quot;SourceCompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;UpdatedGeneration&quot;:1,&quot;ExecutionCount7Days&quot;:1,&quot;ErrorCount7Days&quot;:1,&quot;ErrorRate7Days&quot;:&quot;0.0100000000&quot;,&quot;LatencySampleCount7Days&quot;:1,&quot;AverageLatencyMicroseconds7Days&quot;:1,&quot;MaximumLatencyMicroseconds7Days&quot;:1,&quot;P95LatencyMicroseconds7Days&quot;:1,&quot;P99LatencyMicroseconds7Days&quot;:1,&quot;RowsExamined7Days&quot;:1,&quot;AffectedRows7Days&quot;:1,&quot;FactsAsOf&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;CoverageStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;CoverageMode&quot;:&quot;coverage-mode-from-response&quot;,&quot;CurrentTop&quot;:true,&quot;ProfileStatus&quot;:&quot;READY&quot;,&quot;ProfileTaskId&quot;:&quot;00000000-0000-0000-0000-000000000001&quot;,&quot;Profile&quot;:{},&quot;ManualProfile&quot;:{},&quot;Tags&quot;:[&quot;example&quot;],&quot;ThrottleRuleReferences&quot;:[{}],&quot;AlertRuleReferences&quot;:[{}],&quot;ProfileVersion&quot;:1,&quot;SQLDigest&quot;:&quot;aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;CatalogAvailable&quot;:false,&quot;TemplateSQL&quot;:&quot;SELECT id FROM example_table WHERE id = ?&quot;,&quot;WindowMetrics&quot;:{&quot;ExecutionCount&quot;:1,&quot;ErrorCount&quot;:1,&quot;AverageLatencyMicroseconds&quot;:1,&quot;MaximumLatencyMicroseconds&quot;:1,&quot;RowsExamined&quot;:1}}]</p>
     */
    @NameInMap("TrendTemplates")
    public java.util.List<DescribeSQLCatalogTemplatesResponseBodyTrendTemplates> trendTemplates;

    /**
     * <p>The end time of the current analysis window in ISO 8601 format. This end time is exclusive.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("WindowEndTime")
    public String windowEndTime;

    /**
     * <p>The start time of the current analysis window in ISO 8601 format. This field can be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("WindowStartTime")
    public String windowStartTime;

    public static DescribeSQLCatalogTemplatesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSQLCatalogTemplatesResponseBody self = new DescribeSQLCatalogTemplatesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSQLCatalogTemplatesResponseBody setDataCompleteness(DescribeSQLCatalogTemplatesResponseBodyDataCompleteness dataCompleteness) {
        this.dataCompleteness = dataCompleteness;
        return this;
    }
    public DescribeSQLCatalogTemplatesResponseBodyDataCompleteness getDataCompleteness() {
        return this.dataCompleteness;
    }

    public DescribeSQLCatalogTemplatesResponseBody setGeneration(Long generation) {
        this.generation = generation;
        return this;
    }
    public Long getGeneration() {
        return this.generation;
    }

    public DescribeSQLCatalogTemplatesResponseBody setLatestSourceCompleteThrough(String latestSourceCompleteThrough) {
        this.latestSourceCompleteThrough = latestSourceCompleteThrough;
        return this;
    }
    public String getLatestSourceCompleteThrough() {
        return this.latestSourceCompleteThrough;
    }

    public DescribeSQLCatalogTemplatesResponseBody setLatestSourceSnapshotId(String latestSourceSnapshotId) {
        this.latestSourceSnapshotId = latestSourceSnapshotId;
        return this;
    }
    public String getLatestSourceSnapshotId() {
        return this.latestSourceSnapshotId;
    }

    public DescribeSQLCatalogTemplatesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeSQLCatalogTemplatesResponseBody setNormalizerVersion(String normalizerVersion) {
        this.normalizerVersion = normalizerVersion;
        return this;
    }
    public String getNormalizerVersion() {
        return this.normalizerVersion;
    }

    public DescribeSQLCatalogTemplatesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSQLCatalogTemplatesResponseBody setStatisticsWindow(String statisticsWindow) {
        this.statisticsWindow = statisticsWindow;
        return this;
    }
    public String getStatisticsWindow() {
        return this.statisticsWindow;
    }

    public DescribeSQLCatalogTemplatesResponseBody setTemplates(java.util.List<DescribeSQLCatalogTemplatesResponseBodyTemplates> templates) {
        this.templates = templates;
        return this;
    }
    public java.util.List<DescribeSQLCatalogTemplatesResponseBodyTemplates> getTemplates() {
        return this.templates;
    }

    public DescribeSQLCatalogTemplatesResponseBody setTimeBucketInterval(String timeBucketInterval) {
        this.timeBucketInterval = timeBucketInterval;
        return this;
    }
    public String getTimeBucketInterval() {
        return this.timeBucketInterval;
    }

    public DescribeSQLCatalogTemplatesResponseBody setTrendPoints(java.util.List<DescribeSQLCatalogTemplatesResponseBodyTrendPoints> trendPoints) {
        this.trendPoints = trendPoints;
        return this;
    }
    public java.util.List<DescribeSQLCatalogTemplatesResponseBodyTrendPoints> getTrendPoints() {
        return this.trendPoints;
    }

    public DescribeSQLCatalogTemplatesResponseBody setTrendTemplates(java.util.List<DescribeSQLCatalogTemplatesResponseBodyTrendTemplates> trendTemplates) {
        this.trendTemplates = trendTemplates;
        return this;
    }
    public java.util.List<DescribeSQLCatalogTemplatesResponseBodyTrendTemplates> getTrendTemplates() {
        return this.trendTemplates;
    }

    public DescribeSQLCatalogTemplatesResponseBody setWindowEndTime(String windowEndTime) {
        this.windowEndTime = windowEndTime;
        return this;
    }
    public String getWindowEndTime() {
        return this.windowEndTime;
    }

    public DescribeSQLCatalogTemplatesResponseBody setWindowStartTime(String windowStartTime) {
        this.windowStartTime = windowStartTime;
        return this;
    }
    public String getWindowStartTime() {
        return this.windowStartTime;
    }

    public static class DescribeSQLCatalogTemplatesResponseBodyDataCompleteness extends TeaModel {
        /**
         * <p>The data watermark in ISO 8601 format. The entire window cannot be considered complete if this timestamp is earlier than the request end time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("CompleteThrough")
        public String completeThrough;

        /**
         * <p>The current data completeness status. Combine this with CompleteThrough to determine the window coverage. The status itself does not prove end-to-end zero data loss.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeSQLCatalogTemplatesResponseBodyDataCompleteness build(java.util.Map<String, ?> map) throws Exception {
            DescribeSQLCatalogTemplatesResponseBodyDataCompleteness self = new DescribeSQLCatalogTemplatesResponseBodyDataCompleteness();
            return TeaModel.build(map, self);
        }

        public DescribeSQLCatalogTemplatesResponseBodyDataCompleteness setCompleteThrough(String completeThrough) {
            this.completeThrough = completeThrough;
            return this;
        }
        public String getCompleteThrough() {
            return this.completeThrough;
        }

        public DescribeSQLCatalogTemplatesResponseBodyDataCompleteness setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics extends TeaModel {
        /**
         * <p>The average execution duration in the specified window in microseconds. This value can be a decimal.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AverageLatencyMicroseconds")
        public Double averageLatencyMicroseconds;

        /**
         * <p>The number of failed executions in the specified window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ErrorCount")
        public Long errorCount;

        /**
         * <p>The number of executions in the current time bucket or specified window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCount")
        public Long executionCount;

        /**
         * <p>The maximum execution duration in the specified window in microseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaximumLatencyMicroseconds")
        public Long maximumLatencyMicroseconds;

        /**
         * <p>The total number of rows examined in the specified window. This is not an average value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RowsExamined")
        public Long rowsExamined;

        public static DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics build(java.util.Map<String, ?> map) throws Exception {
            DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics self = new DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics();
            return TeaModel.build(map, self);
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics setAverageLatencyMicroseconds(Double averageLatencyMicroseconds) {
            this.averageLatencyMicroseconds = averageLatencyMicroseconds;
            return this;
        }
        public Double getAverageLatencyMicroseconds() {
            return this.averageLatencyMicroseconds;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics setErrorCount(Long errorCount) {
            this.errorCount = errorCount;
            return this;
        }
        public Long getErrorCount() {
            return this.errorCount;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics setExecutionCount(Long executionCount) {
            this.executionCount = executionCount;
            return this;
        }
        public Long getExecutionCount() {
            return this.executionCount;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics setMaximumLatencyMicroseconds(Long maximumLatencyMicroseconds) {
            this.maximumLatencyMicroseconds = maximumLatencyMicroseconds;
            return this;
        }
        public Long getMaximumLatencyMicroseconds() {
            return this.maximumLatencyMicroseconds;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics setRowsExamined(Long rowsExamined) {
            this.rowsExamined = rowsExamined;
            return this;
        }
        public Long getRowsExamined() {
            return this.rowsExamined;
        }

    }

    public static class DescribeSQLCatalogTemplatesResponseBodyTemplates extends TeaModel {
        /**
         * <p>The reserved 30-day total affected rows field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AffectedRows30Days")
        public Long affectedRows30Days;

        /**
         * <p>The total number of affected rows in the current 7-day window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AffectedRows7Days")
        public Long affectedRows7Days;

        /**
         * <p>The references to associated alert rules. The absence of this field or an empty list only indicates that no associated items are returned in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>[{}]</p>
         */
        @NameInMap("AlertRuleReferences")
        public java.util.List<java.util.Map<String, ?>> alertRuleReferences;

        /**
         * <p>The reserved list of template anomaly flags. The absence of this list does not prove that there are no anomalies.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        @NameInMap("AnomalyFlags")
        public java.util.List<String> anomalyFlags;

        /**
         * <p>The reserved 30-day average execution duration field in microseconds. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AverageLatencyMicroseconds30Days")
        public Long averageLatencyMicroseconds30Days;

        /**
         * <p>The average execution duration in the current 7-day window in microseconds. This field can be empty when there are no duration samples.</p>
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
         * <p>The earliest time actually covered by the current facts. You cannot fill the previously uncovered time with zeros.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("CoverageStart")
        public String coverageStart;

        /**
         * <p>Indicates whether the template belongs to the top set maintained by the current service. This is not a ranking of all templates in the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CurrentTop")
        public Boolean currentTop;

        /**
         * <p>The primary database name. The request uses equality filtering. If the returned value is empty, you cannot substitute it with another database.</p>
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
         * <p>The number of failed SQL executions within the current 7-day fact window.</p>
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
         * <p>The decimal string ratio of the error count to the execution count. This is not a percentage. Multiply by 100 to display it as a percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0100000000</p>
         */
        @NameInMap("ErrorRate7Days")
        public String errorRate7Days;

        /**
         * <p>The reserved 30-day execution count field. The current standard catalog relies on the 7-day field and does not treat the absence of this field as 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCount30Days")
        public Long executionCount30Days;

        /**
         * <p>The number of SQL executions within the current 7-day fact window. For actual coverage, see UsageWindowStart, UsageWindowEnd, CoverageStart, and FactsAsOf.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCount7Days")
        public Long executionCount7Days;

        /**
         * <p>The reserved cumulative execution count field. The current standard catalog does not guarantee the return of cumulative values.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCountTotal")
        public Long executionCountTotal;

        /**
         * <p>The statistical cutoff time for the current template facts in ISO 8601 format. The absence of this field indicates that the statistical watermark is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("FactsAsOf")
        public String factsAsOf;

        /**
         * <p>The time when the catalog first observed this template in ISO 8601 format. This is not guaranteed to be the historical first execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("FirstSeenAt")
        public String firstSeenAt;

        /**
         * <p>The time when the catalog last observed this template in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("LastSeenAt")
        public String lastSeenAt;

        /**
         * <p>The number of samples used for latency statistics in the current 7-day window. This does not necessarily equal the total number of executions.</p>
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
         * <p>The reserved 30-day maximum execution duration field in microseconds. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaximumLatencyMicroseconds30Days")
        public Long maximumLatencyMicroseconds30Days;

        /**
         * <p>The maximum execution duration in the current 7-day window in microseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaximumLatencyMicroseconds7Days")
        public Long maximumLatencyMicroseconds7Days;

        /**
         * <p>The reserved 30-day P95 latency field in microseconds. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("P95LatencyMicroseconds30Days")
        public Long p95LatencyMicroseconds30Days;

        /**
         * <p>The reserved 7-day P95 latency field in microseconds. This field is empty when there is no valid percentile and is not replaced by the average or maximum value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("P95LatencyMicroseconds7Days")
        public Long p95LatencyMicroseconds7Days;

        /**
         * <p>The reserved 7-day P99 latency field in microseconds. This field is empty when there is no valid percentile.</p>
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
         * <p>The AI-generated profile object. This field can be empty when no profile is available. The object members have a dynamic structure and must not be treated as verified business or execution plan facts.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("Profile")
        public java.util.Map<String, ?> profile;

        /**
         * <p>The profile status, such as NONE, PENDING, PROCESSING, READY, or FAILED. NONE indicates that no profile is available. READY does not mean that the SQL statement is optimized.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("ProfileStatus")
        public String profileStatus;

        /**
         * <p>The identifier of the currently visible profile task. This field may be empty and does not equate to the instance switch task ID.</p>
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
         * <p>The reserved 30-day total rows examined field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RowsExamined30Days")
        public Long rowsExamined30Days;

        /**
         * <p>The total number of rows examined in the current 7-day window. This is not the average number of rows examined.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RowsExamined7Days")
        public Long rowsExamined7Days;

        /**
         * <p>The available native SQL digest. This field may be empty. You must not reverse-engineer this value from the TemplateId.</p>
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
         * <p>The source watermark for the current template facts in ISO 8601 format. The absence of this field indicates that the watermark is unknown.</p>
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
         * <p>The native table name text. The original value from the data lake is retained. Completeness is not guaranteed, and the value is not split by commas.</p>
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
         * <p>The list of user tags. This field must be provided during modifications. A maximum of 20 tags are allowed. Each tag must be 1 to 64 UTF-8 bytes after leading and trailing whitespaces are removed. Pass an empty array to clear the tags.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        @NameInMap("Tags")
        public java.util.List<String> tags;

        /**
         * <p>The SQL template identifier, in the format of t2_ followed by 64 lowercase hexadecimal characters. It is obtained from the template list of the current instance.</p>
         * 
         * <strong>example:</strong>
         * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("TemplateId")
        public String templateId;

        /**
         * <p>The parameterized SQL template text. This is returned only when IncludeSQL is explicitly enabled in an allowed request mode. This field may contain business-sensitive information.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT id FROM example_table WHERE id = ?</p>
         */
        @NameInMap("TemplateSQL")
        public String templateSQL;

        /**
         * <p>The reserved full template text UTF-8 byte array field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TemplateSQLFullBytes")
        public Long templateSQLFullBytes;

        /**
         * <p>The reserved template text digest field. The current implementation may not return this field. The client must not fabricate this value.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("TemplateSQLSHA256")
        public String templateSQLSHA256;

        /**
         * <p>The reserved stored template text UTF-8 byte array field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TemplateSQLStoredBytes")
        public Long templateSQLStoredBytes;

        /**
         * <p>The reserved template text truncation flag. The absence of this field does not equate to false.</p>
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
         * <p>The reserved template update version field. The current implementation may not return this field. You cannot infer that the template is not updated based on the absence of this field.</p>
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

        /**
         * <p>The metrics for the user-specified query time window. Interpret these metrics separately from the 7-day catalog fact fields.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ExecutionCount&quot;:1,&quot;ErrorCount&quot;:1,&quot;AverageLatencyMicroseconds&quot;:1,&quot;MaximumLatencyMicroseconds&quot;:1,&quot;RowsExamined&quot;:1}</p>
         */
        @NameInMap("WindowMetrics")
        public DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics windowMetrics;

        public static DescribeSQLCatalogTemplatesResponseBodyTemplates build(java.util.Map<String, ?> map) throws Exception {
            DescribeSQLCatalogTemplatesResponseBodyTemplates self = new DescribeSQLCatalogTemplatesResponseBodyTemplates();
            return TeaModel.build(map, self);
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setAffectedRows30Days(Long affectedRows30Days) {
            this.affectedRows30Days = affectedRows30Days;
            return this;
        }
        public Long getAffectedRows30Days() {
            return this.affectedRows30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setAffectedRows7Days(Long affectedRows7Days) {
            this.affectedRows7Days = affectedRows7Days;
            return this;
        }
        public Long getAffectedRows7Days() {
            return this.affectedRows7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setAlertRuleReferences(java.util.List<java.util.Map<String, ?>> alertRuleReferences) {
            this.alertRuleReferences = alertRuleReferences;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getAlertRuleReferences() {
            return this.alertRuleReferences;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setAnomalyFlags(java.util.List<String> anomalyFlags) {
            this.anomalyFlags = anomalyFlags;
            return this;
        }
        public java.util.List<String> getAnomalyFlags() {
            return this.anomalyFlags;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setAverageLatencyMicroseconds30Days(Long averageLatencyMicroseconds30Days) {
            this.averageLatencyMicroseconds30Days = averageLatencyMicroseconds30Days;
            return this;
        }
        public Long getAverageLatencyMicroseconds30Days() {
            return this.averageLatencyMicroseconds30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setAverageLatencyMicroseconds7Days(Long averageLatencyMicroseconds7Days) {
            this.averageLatencyMicroseconds7Days = averageLatencyMicroseconds7Days;
            return this;
        }
        public Long getAverageLatencyMicroseconds7Days() {
            return this.averageLatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setCatalogAvailable(Boolean catalogAvailable) {
            this.catalogAvailable = catalogAvailable;
            return this;
        }
        public Boolean getCatalogAvailable() {
            return this.catalogAvailable;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setCoverageMode(String coverageMode) {
            this.coverageMode = coverageMode;
            return this;
        }
        public String getCoverageMode() {
            return this.coverageMode;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setCoverageStart(String coverageStart) {
            this.coverageStart = coverageStart;
            return this;
        }
        public String getCoverageStart() {
            return this.coverageStart;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setCurrentTop(Boolean currentTop) {
            this.currentTop = currentTop;
            return this;
        }
        public Boolean getCurrentTop() {
            return this.currentTop;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setErrorCount30Days(Long errorCount30Days) {
            this.errorCount30Days = errorCount30Days;
            return this;
        }
        public Long getErrorCount30Days() {
            return this.errorCount30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setErrorCount7Days(Long errorCount7Days) {
            this.errorCount7Days = errorCount7Days;
            return this;
        }
        public Long getErrorCount7Days() {
            return this.errorCount7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setErrorRate30Days(String errorRate30Days) {
            this.errorRate30Days = errorRate30Days;
            return this;
        }
        public String getErrorRate30Days() {
            return this.errorRate30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setErrorRate7Days(String errorRate7Days) {
            this.errorRate7Days = errorRate7Days;
            return this;
        }
        public String getErrorRate7Days() {
            return this.errorRate7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setExecutionCount30Days(Long executionCount30Days) {
            this.executionCount30Days = executionCount30Days;
            return this;
        }
        public Long getExecutionCount30Days() {
            return this.executionCount30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setExecutionCount7Days(Long executionCount7Days) {
            this.executionCount7Days = executionCount7Days;
            return this;
        }
        public Long getExecutionCount7Days() {
            return this.executionCount7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setExecutionCountTotal(Long executionCountTotal) {
            this.executionCountTotal = executionCountTotal;
            return this;
        }
        public Long getExecutionCountTotal() {
            return this.executionCountTotal;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setFactsAsOf(String factsAsOf) {
            this.factsAsOf = factsAsOf;
            return this;
        }
        public String getFactsAsOf() {
            return this.factsAsOf;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setFirstSeenAt(String firstSeenAt) {
            this.firstSeenAt = firstSeenAt;
            return this;
        }
        public String getFirstSeenAt() {
            return this.firstSeenAt;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setLastSeenAt(String lastSeenAt) {
            this.lastSeenAt = lastSeenAt;
            return this;
        }
        public String getLastSeenAt() {
            return this.lastSeenAt;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setLatencySampleCount7Days(Long latencySampleCount7Days) {
            this.latencySampleCount7Days = latencySampleCount7Days;
            return this;
        }
        public Long getLatencySampleCount7Days() {
            return this.latencySampleCount7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setManualProfile(java.util.Map<String, ?> manualProfile) {
            this.manualProfile = manualProfile;
            return this;
        }
        public java.util.Map<String, ?> getManualProfile() {
            return this.manualProfile;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setMaximumLatencyMicroseconds30Days(Long maximumLatencyMicroseconds30Days) {
            this.maximumLatencyMicroseconds30Days = maximumLatencyMicroseconds30Days;
            return this;
        }
        public Long getMaximumLatencyMicroseconds30Days() {
            return this.maximumLatencyMicroseconds30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setMaximumLatencyMicroseconds7Days(Long maximumLatencyMicroseconds7Days) {
            this.maximumLatencyMicroseconds7Days = maximumLatencyMicroseconds7Days;
            return this;
        }
        public Long getMaximumLatencyMicroseconds7Days() {
            return this.maximumLatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setP95LatencyMicroseconds30Days(Long p95LatencyMicroseconds30Days) {
            this.p95LatencyMicroseconds30Days = p95LatencyMicroseconds30Days;
            return this;
        }
        public Long getP95LatencyMicroseconds30Days() {
            return this.p95LatencyMicroseconds30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setP95LatencyMicroseconds7Days(Long p95LatencyMicroseconds7Days) {
            this.p95LatencyMicroseconds7Days = p95LatencyMicroseconds7Days;
            return this;
        }
        public Long getP95LatencyMicroseconds7Days() {
            return this.p95LatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setP99LatencyMicroseconds7Days(Long p99LatencyMicroseconds7Days) {
            this.p99LatencyMicroseconds7Days = p99LatencyMicroseconds7Days;
            return this;
        }
        public Long getP99LatencyMicroseconds7Days() {
            return this.p99LatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setParameterHash(String parameterHash) {
            this.parameterHash = parameterHash;
            return this;
        }
        public String getParameterHash() {
            return this.parameterHash;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setParameterVersion(String parameterVersion) {
            this.parameterVersion = parameterVersion;
            return this;
        }
        public String getParameterVersion() {
            return this.parameterVersion;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setProfile(java.util.Map<String, ?> profile) {
            this.profile = profile;
            return this;
        }
        public java.util.Map<String, ?> getProfile() {
            return this.profile;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setProfileStatus(String profileStatus) {
            this.profileStatus = profileStatus;
            return this;
        }
        public String getProfileStatus() {
            return this.profileStatus;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setProfileTaskId(String profileTaskId) {
            this.profileTaskId = profileTaskId;
            return this;
        }
        public String getProfileTaskId() {
            return this.profileTaskId;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setProfileVersion(Long profileVersion) {
            this.profileVersion = profileVersion;
            return this;
        }
        public Long getProfileVersion() {
            return this.profileVersion;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setRowsExamined30Days(Long rowsExamined30Days) {
            this.rowsExamined30Days = rowsExamined30Days;
            return this;
        }
        public Long getRowsExamined30Days() {
            return this.rowsExamined30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setRowsExamined7Days(Long rowsExamined7Days) {
            this.rowsExamined7Days = rowsExamined7Days;
            return this;
        }
        public Long getRowsExamined7Days() {
            return this.rowsExamined7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setSQLDigest(String SQLDigest) {
            this.SQLDigest = SQLDigest;
            return this;
        }
        public String getSQLDigest() {
            return this.SQLDigest;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setSQLType(String SQLType) {
            this.SQLType = SQLType;
            return this;
        }
        public String getSQLType() {
            return this.SQLType;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setSourceCompleteThrough(String sourceCompleteThrough) {
            this.sourceCompleteThrough = sourceCompleteThrough;
            return this;
        }
        public String getSourceCompleteThrough() {
            return this.sourceCompleteThrough;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setSourceSnapshotId(String sourceSnapshotId) {
            this.sourceSnapshotId = sourceSnapshotId;
            return this;
        }
        public String getSourceSnapshotId() {
            return this.sourceSnapshotId;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setTableList(String tableList) {
            this.tableList = tableList;
            return this;
        }
        public String getTableList() {
            return this.tableList;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setTableNames(java.util.List<String> tableNames) {
            this.tableNames = tableNames;
            return this;
        }
        public java.util.List<String> getTableNames() {
            return this.tableNames;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setTemplateId(String templateId) {
            this.templateId = templateId;
            return this;
        }
        public String getTemplateId() {
            return this.templateId;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setTemplateSQL(String templateSQL) {
            this.templateSQL = templateSQL;
            return this;
        }
        public String getTemplateSQL() {
            return this.templateSQL;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setTemplateSQLFullBytes(Long templateSQLFullBytes) {
            this.templateSQLFullBytes = templateSQLFullBytes;
            return this;
        }
        public Long getTemplateSQLFullBytes() {
            return this.templateSQLFullBytes;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setTemplateSQLSHA256(String templateSQLSHA256) {
            this.templateSQLSHA256 = templateSQLSHA256;
            return this;
        }
        public String getTemplateSQLSHA256() {
            return this.templateSQLSHA256;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setTemplateSQLStoredBytes(Long templateSQLStoredBytes) {
            this.templateSQLStoredBytes = templateSQLStoredBytes;
            return this;
        }
        public Long getTemplateSQLStoredBytes() {
            return this.templateSQLStoredBytes;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setTemplateSQLTruncated(Boolean templateSQLTruncated) {
            this.templateSQLTruncated = templateSQLTruncated;
            return this;
        }
        public Boolean getTemplateSQLTruncated() {
            return this.templateSQLTruncated;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setThrottleRuleReferences(java.util.List<java.util.Map<String, ?>> throttleRuleReferences) {
            this.throttleRuleReferences = throttleRuleReferences;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getThrottleRuleReferences() {
            return this.throttleRuleReferences;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setUpdatedGeneration(Long updatedGeneration) {
            this.updatedGeneration = updatedGeneration;
            return this;
        }
        public Long getUpdatedGeneration() {
            return this.updatedGeneration;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setUsageWindowEnd(String usageWindowEnd) {
            this.usageWindowEnd = usageWindowEnd;
            return this;
        }
        public String getUsageWindowEnd() {
            return this.usageWindowEnd;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setUsageWindowStart(String usageWindowStart) {
            this.usageWindowStart = usageWindowStart;
            return this;
        }
        public String getUsageWindowStart() {
            return this.usageWindowStart;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTemplates setWindowMetrics(DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics windowMetrics) {
            this.windowMetrics = windowMetrics;
            return this;
        }
        public DescribeSQLCatalogTemplatesResponseBodyTemplatesWindowMetrics getWindowMetrics() {
            return this.windowMetrics;
        }

    }

    public static class DescribeSQLCatalogTemplatesResponseBodyTrendPoints extends TeaModel {
        /**
         * <p>The start time of the current time bucket in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("BucketStart")
        public String bucketStart;

        /**
         * <p>The number of executions in the current time bucket or specified window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCount")
        public Long executionCount;

        /**
         * <p>The SQL template identifier, in the format of t2_ followed by 64 lowercase hexadecimal characters. It is obtained from the template list of the current instance.</p>
         * 
         * <strong>example:</strong>
         * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("TemplateId")
        public String templateId;

        public static DescribeSQLCatalogTemplatesResponseBodyTrendPoints build(java.util.Map<String, ?> map) throws Exception {
            DescribeSQLCatalogTemplatesResponseBodyTrendPoints self = new DescribeSQLCatalogTemplatesResponseBodyTrendPoints();
            return TeaModel.build(map, self);
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendPoints setBucketStart(String bucketStart) {
            this.bucketStart = bucketStart;
            return this;
        }
        public String getBucketStart() {
            return this.bucketStart;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendPoints setExecutionCount(Long executionCount) {
            this.executionCount = executionCount;
            return this;
        }
        public Long getExecutionCount() {
            return this.executionCount;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendPoints setTemplateId(String templateId) {
            this.templateId = templateId;
            return this;
        }
        public String getTemplateId() {
            return this.templateId;
        }

    }

    public static class DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics extends TeaModel {
        /**
         * <p>The average latency of executed SQL statements in microseconds for the specified window. The value can be a decimal.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AverageLatencyMicroseconds")
        public Double averageLatencyMicroseconds;

        /**
         * <p>The number of failed executions in the specified window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ErrorCount")
        public Long errorCount;

        /**
         * <p>The number of executions in the current time bucket or specified window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCount")
        public Long executionCount;

        /**
         * <p>The maximum latency of executed SQL statements in microseconds for the specified window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaximumLatencyMicroseconds")
        public Long maximumLatencyMicroseconds;

        /**
         * <p>The total number of rows examined in the specified window. This is not an average value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RowsExamined")
        public Long rowsExamined;

        public static DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics build(java.util.Map<String, ?> map) throws Exception {
            DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics self = new DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics();
            return TeaModel.build(map, self);
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics setAverageLatencyMicroseconds(Double averageLatencyMicroseconds) {
            this.averageLatencyMicroseconds = averageLatencyMicroseconds;
            return this;
        }
        public Double getAverageLatencyMicroseconds() {
            return this.averageLatencyMicroseconds;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics setErrorCount(Long errorCount) {
            this.errorCount = errorCount;
            return this;
        }
        public Long getErrorCount() {
            return this.errorCount;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics setExecutionCount(Long executionCount) {
            this.executionCount = executionCount;
            return this;
        }
        public Long getExecutionCount() {
            return this.executionCount;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics setMaximumLatencyMicroseconds(Long maximumLatencyMicroseconds) {
            this.maximumLatencyMicroseconds = maximumLatencyMicroseconds;
            return this;
        }
        public Long getMaximumLatencyMicroseconds() {
            return this.maximumLatencyMicroseconds;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics setRowsExamined(Long rowsExamined) {
            this.rowsExamined = rowsExamined;
            return this;
        }
        public Long getRowsExamined() {
            return this.rowsExamined;
        }

    }

    public static class DescribeSQLCatalogTemplatesResponseBodyTrendTemplates extends TeaModel {
        /**
         * <p>The reserved 30-day total affected rows field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AffectedRows30Days")
        public Long affectedRows30Days;

        /**
         * <p>The total number of affected rows in the current 7-day window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AffectedRows7Days")
        public Long affectedRows7Days;

        /**
         * <p>The references to associated alert rules. The absence of this field or an empty list only indicates that no associated items are returned in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>[{}]</p>
         */
        @NameInMap("AlertRuleReferences")
        public java.util.List<java.util.Map<String, ?>> alertRuleReferences;

        /**
         * <p>The reserved list of template anomaly flags. The absence of this list does not prove that there are no anomalies.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        @NameInMap("AnomalyFlags")
        public java.util.List<String> anomalyFlags;

        /**
         * <p>The reserved 30-day average latency of executed SQL statements in microseconds. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AverageLatencyMicroseconds30Days")
        public Long averageLatencyMicroseconds30Days;

        /**
         * <p>The average latency of executed SQL statements in microseconds for the current 7-calendar-day window. This field can be null if no latency samples are available.</p>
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
         * <p>The earliest time actually covered by the current facts. You cannot fill the previously uncovered time with zeros.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("CoverageStart")
        public String coverageStart;

        /**
         * <p>Indicates whether the template belongs to the top set maintained by the current service. This is not a ranking of all templates in the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CurrentTop")
        public Boolean currentTop;

        /**
         * <p>The primary database name. The request uses equality filtering. If the returned value is empty, you cannot substitute it with another database.</p>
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
         * <p>The number of failed SQL executions within the current 7-day fact window.</p>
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
         * <p>The decimal string ratio of the error count to the count of executed SQL statements, not a percentage. Multiply by 100 to display as a percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0100000000</p>
         */
        @NameInMap("ErrorRate7Days")
        public String errorRate7Days;

        /**
         * <p>The reserved 30-day count of executed SQL statements. The current standard catalog relies on the 7-day field and does not treat missing values as zero.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCount30Days")
        public Long executionCount30Days;

        /**
         * <p>The number of SQL executions within the current 7-day fact window. For actual coverage, see UsageWindowStart, UsageWindowEnd, CoverageStart, and FactsAsOf.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCount7Days")
        public Long executionCount7Days;

        /**
         * <p>The reserved cumulative count of executed SQL statements. The current standard catalog does not guarantee the return of cumulative values.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionCountTotal")
        public Long executionCountTotal;

        /**
         * <p>The statistical cutoff time for the current template facts in ISO 8601 format. The absence of this field indicates that the statistical watermark is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("FactsAsOf")
        public String factsAsOf;

        /**
         * <p>The time when the catalog first observed this template in ISO 8601 format. This is not guaranteed to be the historical first execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("FirstSeenAt")
        public String firstSeenAt;

        /**
         * <p>The time when the catalog last observed this template in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("LastSeenAt")
        public String lastSeenAt;

        /**
         * <p>The number of samples used for latency statistics in the current 7-day window. This does not necessarily equal the total number of executions.</p>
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
         * <p>The reserved 30-day maximum latency of executed SQL statements in microseconds. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaximumLatencyMicroseconds30Days")
        public Long maximumLatencyMicroseconds30Days;

        /**
         * <p>The maximum latency of executed SQL statements in microseconds for the current 7-calendar-day window.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaximumLatencyMicroseconds7Days")
        public Long maximumLatencyMicroseconds7Days;

        /**
         * <p>The reserved 30-day P95 latency field in microseconds. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("P95LatencyMicroseconds30Days")
        public Long p95LatencyMicroseconds30Days;

        /**
         * <p>The reserved 7-day P95 latency field in microseconds. This field is empty when there is no valid percentile and is not replaced by the average or maximum value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("P95LatencyMicroseconds7Days")
        public Long p95LatencyMicroseconds7Days;

        /**
         * <p>The reserved 7-day P99 latency field in microseconds. This field is empty when there is no valid percentile.</p>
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
         * <p>The AI-generated profile object. This field can be empty when no profile is available. The object members have a dynamic structure and must not be treated as verified business or execution plan facts.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("Profile")
        public java.util.Map<String, ?> profile;

        /**
         * <p>The profile status, such as NONE, PENDING, PROCESSING, READY, or FAILED. NONE indicates that no profile is available. READY does not mean that the SQL statement is optimized.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("ProfileStatus")
        public String profileStatus;

        /**
         * <p>The identifier of the currently visible profile task. This field may be empty and does not equate to the instance switch task ID.</p>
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
         * <p>The reserved 30-day total rows examined field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RowsExamined30Days")
        public Long rowsExamined30Days;

        /**
         * <p>The total number of rows examined in the current 7-day window. This is not the average number of rows examined.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RowsExamined7Days")
        public Long rowsExamined7Days;

        /**
         * <p>The available native SQL digest. This field may be empty. You must not reverse-engineer this value from the TemplateId.</p>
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
         * <p>The source watermark for the current template facts in ISO 8601 format. The absence of this field indicates that the watermark is unknown.</p>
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
         * <p>The list of table names referenced by historical SQL statements. This does not prove that the tables currently exist, nor is it a complete list of tables in the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example_table&quot;]</p>
         */
        @NameInMap("TableNames")
        public java.util.List<String> tableNames;

        /**
         * <p>The list of user tags. This field must be provided during modifications. A maximum of 20 tags are allowed. Each tag must be 1 to 64 UTF-8 bytes after leading and trailing whitespaces are removed. Pass an empty array to clear the tags.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        @NameInMap("Tags")
        public java.util.List<String> tags;

        /**
         * <p>The SQL template identifier, in the format of t2_ followed by 64 lowercase hexadecimal characters. It is obtained from the template list of the current instance.</p>
         * 
         * <strong>example:</strong>
         * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("TemplateId")
        public String templateId;

        /**
         * <p>The parameterized SQL template text. This is returned only when IncludeSQL is explicitly enabled in an allowed request mode. This field may contain business-sensitive information.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT id FROM example_table WHERE id = ?</p>
         */
        @NameInMap("TemplateSQL")
        public String templateSQL;

        /**
         * <p>The reserved full template text UTF-8 byte array field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TemplateSQLFullBytes")
        public Long templateSQLFullBytes;

        /**
         * <p>The reserved template text digest field. The current implementation may not return this field. The client must not fabricate this value.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("TemplateSQLSHA256")
        public String templateSQLSHA256;

        /**
         * <p>The reserved stored template text UTF-8 byte array field. The current implementation may not return this field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TemplateSQLStoredBytes")
        public Long templateSQLStoredBytes;

        /**
         * <p>The reserved template text truncation flag. The absence of this field does not equate to false.</p>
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
         * <p>The reserved template update version field. The current implementation may not return this field. You cannot infer that the template is not updated based on the absence of this field.</p>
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

        /**
         * <p>The metrics for the user-specified query time window. Interpret these metrics separately from the 7-day catalog fact fields.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ExecutionCount&quot;:1,&quot;ErrorCount&quot;:1,&quot;AverageLatencyMicroseconds&quot;:1,&quot;MaximumLatencyMicroseconds&quot;:1,&quot;RowsExamined&quot;:1}</p>
         */
        @NameInMap("WindowMetrics")
        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics windowMetrics;

        public static DescribeSQLCatalogTemplatesResponseBodyTrendTemplates build(java.util.Map<String, ?> map) throws Exception {
            DescribeSQLCatalogTemplatesResponseBodyTrendTemplates self = new DescribeSQLCatalogTemplatesResponseBodyTrendTemplates();
            return TeaModel.build(map, self);
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setAffectedRows30Days(Long affectedRows30Days) {
            this.affectedRows30Days = affectedRows30Days;
            return this;
        }
        public Long getAffectedRows30Days() {
            return this.affectedRows30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setAffectedRows7Days(Long affectedRows7Days) {
            this.affectedRows7Days = affectedRows7Days;
            return this;
        }
        public Long getAffectedRows7Days() {
            return this.affectedRows7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setAlertRuleReferences(java.util.List<java.util.Map<String, ?>> alertRuleReferences) {
            this.alertRuleReferences = alertRuleReferences;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getAlertRuleReferences() {
            return this.alertRuleReferences;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setAnomalyFlags(java.util.List<String> anomalyFlags) {
            this.anomalyFlags = anomalyFlags;
            return this;
        }
        public java.util.List<String> getAnomalyFlags() {
            return this.anomalyFlags;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setAverageLatencyMicroseconds30Days(Long averageLatencyMicroseconds30Days) {
            this.averageLatencyMicroseconds30Days = averageLatencyMicroseconds30Days;
            return this;
        }
        public Long getAverageLatencyMicroseconds30Days() {
            return this.averageLatencyMicroseconds30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setAverageLatencyMicroseconds7Days(Long averageLatencyMicroseconds7Days) {
            this.averageLatencyMicroseconds7Days = averageLatencyMicroseconds7Days;
            return this;
        }
        public Long getAverageLatencyMicroseconds7Days() {
            return this.averageLatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setCatalogAvailable(Boolean catalogAvailable) {
            this.catalogAvailable = catalogAvailable;
            return this;
        }
        public Boolean getCatalogAvailable() {
            return this.catalogAvailable;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setCoverageMode(String coverageMode) {
            this.coverageMode = coverageMode;
            return this;
        }
        public String getCoverageMode() {
            return this.coverageMode;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setCoverageStart(String coverageStart) {
            this.coverageStart = coverageStart;
            return this;
        }
        public String getCoverageStart() {
            return this.coverageStart;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setCurrentTop(Boolean currentTop) {
            this.currentTop = currentTop;
            return this;
        }
        public Boolean getCurrentTop() {
            return this.currentTop;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setErrorCount30Days(Long errorCount30Days) {
            this.errorCount30Days = errorCount30Days;
            return this;
        }
        public Long getErrorCount30Days() {
            return this.errorCount30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setErrorCount7Days(Long errorCount7Days) {
            this.errorCount7Days = errorCount7Days;
            return this;
        }
        public Long getErrorCount7Days() {
            return this.errorCount7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setErrorRate30Days(String errorRate30Days) {
            this.errorRate30Days = errorRate30Days;
            return this;
        }
        public String getErrorRate30Days() {
            return this.errorRate30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setErrorRate7Days(String errorRate7Days) {
            this.errorRate7Days = errorRate7Days;
            return this;
        }
        public String getErrorRate7Days() {
            return this.errorRate7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setExecutionCount30Days(Long executionCount30Days) {
            this.executionCount30Days = executionCount30Days;
            return this;
        }
        public Long getExecutionCount30Days() {
            return this.executionCount30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setExecutionCount7Days(Long executionCount7Days) {
            this.executionCount7Days = executionCount7Days;
            return this;
        }
        public Long getExecutionCount7Days() {
            return this.executionCount7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setExecutionCountTotal(Long executionCountTotal) {
            this.executionCountTotal = executionCountTotal;
            return this;
        }
        public Long getExecutionCountTotal() {
            return this.executionCountTotal;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setFactsAsOf(String factsAsOf) {
            this.factsAsOf = factsAsOf;
            return this;
        }
        public String getFactsAsOf() {
            return this.factsAsOf;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setFirstSeenAt(String firstSeenAt) {
            this.firstSeenAt = firstSeenAt;
            return this;
        }
        public String getFirstSeenAt() {
            return this.firstSeenAt;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setLastSeenAt(String lastSeenAt) {
            this.lastSeenAt = lastSeenAt;
            return this;
        }
        public String getLastSeenAt() {
            return this.lastSeenAt;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setLatencySampleCount7Days(Long latencySampleCount7Days) {
            this.latencySampleCount7Days = latencySampleCount7Days;
            return this;
        }
        public Long getLatencySampleCount7Days() {
            return this.latencySampleCount7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setManualProfile(java.util.Map<String, ?> manualProfile) {
            this.manualProfile = manualProfile;
            return this;
        }
        public java.util.Map<String, ?> getManualProfile() {
            return this.manualProfile;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setMaximumLatencyMicroseconds30Days(Long maximumLatencyMicroseconds30Days) {
            this.maximumLatencyMicroseconds30Days = maximumLatencyMicroseconds30Days;
            return this;
        }
        public Long getMaximumLatencyMicroseconds30Days() {
            return this.maximumLatencyMicroseconds30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setMaximumLatencyMicroseconds7Days(Long maximumLatencyMicroseconds7Days) {
            this.maximumLatencyMicroseconds7Days = maximumLatencyMicroseconds7Days;
            return this;
        }
        public Long getMaximumLatencyMicroseconds7Days() {
            return this.maximumLatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setP95LatencyMicroseconds30Days(Long p95LatencyMicroseconds30Days) {
            this.p95LatencyMicroseconds30Days = p95LatencyMicroseconds30Days;
            return this;
        }
        public Long getP95LatencyMicroseconds30Days() {
            return this.p95LatencyMicroseconds30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setP95LatencyMicroseconds7Days(Long p95LatencyMicroseconds7Days) {
            this.p95LatencyMicroseconds7Days = p95LatencyMicroseconds7Days;
            return this;
        }
        public Long getP95LatencyMicroseconds7Days() {
            return this.p95LatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setP99LatencyMicroseconds7Days(Long p99LatencyMicroseconds7Days) {
            this.p99LatencyMicroseconds7Days = p99LatencyMicroseconds7Days;
            return this;
        }
        public Long getP99LatencyMicroseconds7Days() {
            return this.p99LatencyMicroseconds7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setParameterHash(String parameterHash) {
            this.parameterHash = parameterHash;
            return this;
        }
        public String getParameterHash() {
            return this.parameterHash;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setParameterVersion(String parameterVersion) {
            this.parameterVersion = parameterVersion;
            return this;
        }
        public String getParameterVersion() {
            return this.parameterVersion;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setProfile(java.util.Map<String, ?> profile) {
            this.profile = profile;
            return this;
        }
        public java.util.Map<String, ?> getProfile() {
            return this.profile;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setProfileStatus(String profileStatus) {
            this.profileStatus = profileStatus;
            return this;
        }
        public String getProfileStatus() {
            return this.profileStatus;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setProfileTaskId(String profileTaskId) {
            this.profileTaskId = profileTaskId;
            return this;
        }
        public String getProfileTaskId() {
            return this.profileTaskId;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setProfileVersion(Long profileVersion) {
            this.profileVersion = profileVersion;
            return this;
        }
        public Long getProfileVersion() {
            return this.profileVersion;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setRowsExamined30Days(Long rowsExamined30Days) {
            this.rowsExamined30Days = rowsExamined30Days;
            return this;
        }
        public Long getRowsExamined30Days() {
            return this.rowsExamined30Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setRowsExamined7Days(Long rowsExamined7Days) {
            this.rowsExamined7Days = rowsExamined7Days;
            return this;
        }
        public Long getRowsExamined7Days() {
            return this.rowsExamined7Days;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setSQLDigest(String SQLDigest) {
            this.SQLDigest = SQLDigest;
            return this;
        }
        public String getSQLDigest() {
            return this.SQLDigest;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setSQLType(String SQLType) {
            this.SQLType = SQLType;
            return this;
        }
        public String getSQLType() {
            return this.SQLType;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setSourceCompleteThrough(String sourceCompleteThrough) {
            this.sourceCompleteThrough = sourceCompleteThrough;
            return this;
        }
        public String getSourceCompleteThrough() {
            return this.sourceCompleteThrough;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setSourceSnapshotId(String sourceSnapshotId) {
            this.sourceSnapshotId = sourceSnapshotId;
            return this;
        }
        public String getSourceSnapshotId() {
            return this.sourceSnapshotId;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setTableNames(java.util.List<String> tableNames) {
            this.tableNames = tableNames;
            return this;
        }
        public java.util.List<String> getTableNames() {
            return this.tableNames;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setTemplateId(String templateId) {
            this.templateId = templateId;
            return this;
        }
        public String getTemplateId() {
            return this.templateId;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setTemplateSQL(String templateSQL) {
            this.templateSQL = templateSQL;
            return this;
        }
        public String getTemplateSQL() {
            return this.templateSQL;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setTemplateSQLFullBytes(Long templateSQLFullBytes) {
            this.templateSQLFullBytes = templateSQLFullBytes;
            return this;
        }
        public Long getTemplateSQLFullBytes() {
            return this.templateSQLFullBytes;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setTemplateSQLSHA256(String templateSQLSHA256) {
            this.templateSQLSHA256 = templateSQLSHA256;
            return this;
        }
        public String getTemplateSQLSHA256() {
            return this.templateSQLSHA256;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setTemplateSQLStoredBytes(Long templateSQLStoredBytes) {
            this.templateSQLStoredBytes = templateSQLStoredBytes;
            return this;
        }
        public Long getTemplateSQLStoredBytes() {
            return this.templateSQLStoredBytes;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setTemplateSQLTruncated(Boolean templateSQLTruncated) {
            this.templateSQLTruncated = templateSQLTruncated;
            return this;
        }
        public Boolean getTemplateSQLTruncated() {
            return this.templateSQLTruncated;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setThrottleRuleReferences(java.util.List<java.util.Map<String, ?>> throttleRuleReferences) {
            this.throttleRuleReferences = throttleRuleReferences;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getThrottleRuleReferences() {
            return this.throttleRuleReferences;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setUpdatedGeneration(Long updatedGeneration) {
            this.updatedGeneration = updatedGeneration;
            return this;
        }
        public Long getUpdatedGeneration() {
            return this.updatedGeneration;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setUsageWindowEnd(String usageWindowEnd) {
            this.usageWindowEnd = usageWindowEnd;
            return this;
        }
        public String getUsageWindowEnd() {
            return this.usageWindowEnd;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setUsageWindowStart(String usageWindowStart) {
            this.usageWindowStart = usageWindowStart;
            return this;
        }
        public String getUsageWindowStart() {
            return this.usageWindowStart;
        }

        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplates setWindowMetrics(DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics windowMetrics) {
            this.windowMetrics = windowMetrics;
            return this;
        }
        public DescribeSQLCatalogTemplatesResponseBodyTrendTemplatesWindowMetrics getWindowMetrics() {
            return this.windowMetrics;
        }

    }

}
