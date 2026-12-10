// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeSQLCatalogTemplatesRequest extends TeaModel {
    /**
     * <p>The ID of the ApsaraDB RDS instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-example</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The name of the primary database. This parameter supports single-value exact match filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>example_db</p>
     */
    @NameInMap("DatabaseName")
    public String databaseName;

    /**
     * <p>The end time of the window. The time must be in RFC 3339 format and include the time zone. The window is left-closed and right-open, with a maximum duration of 7 days.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>Specifies whether to return the parameterized SQL text in window mode. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeSQL")
    public Boolean includeSQL;

    /**
     * <p>Specifies whether to return the bucketed trend for the fixed top 5 members by total execution count in window mode.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeTrend")
    public Boolean includeTrend;

    /**
     * <p>The maximum number of entries to return per page. Default value: 100. Maximum value: 500.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The opaque cursor for the next page. If the cursor becomes invalid due to catalog changes, retry the query from the first page.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-token-from-previous-response</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the region where the instance resides. The request uses the ApsaraDB RDS endpoint of this region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The SQL type. This parameter supports single-value exact match filtering, such as SELECT.</p>
     * 
     * <strong>example:</strong>
     * <p>SELECT</p>
     */
    @NameInMap("SQLType")
    public String SQLType;

    /**
     * <p>The field by which to sort the normal list. Valid values: EXECUTION_COUNT_7D, ERROR_RATE_7D, AVG_LATENCY_US_7D, MAX_LATENCY_US_7D, ROWS_EXAMINED_7D, FIRST_SEEN_AT, and LAST_SEEN_AT. For window analysis, the original interval enumerations are used.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("SortBy")
    public String sortBy;

    /**
     * <p>The sort order for the normal template list. Valid values: ASC and DESC. Default value: DESC. This parameter is not supported for window analysis.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("SortOrder")
    public String sortOrder;

    /**
     * <p>The start time of the window. The time must be in RFC 3339 format and include the time zone. This parameter is required when WindowAnalysis is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The text keyword of the tables involved in the normal template list. The match is case-sensitive and literal. This parameter does not indicate table member matching and is not supported for window analysis.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("TableKeyword")
    public String tableKeyword;

    /**
     * <p>The bucket width for the window trend. Valid values: 1m, 5m, 15m, 1h, 6h, and 1d. By default, the bucket width is adaptive, and the total number of data points is up to 1,000.</p>
     * 
     * <strong>example:</strong>
     * <p>1h</p>
     */
    @NameInMap("TimeBucketInterval")
    public String timeBucketInterval;

    /**
     * <p>Specifies whether to explicitly enable the selected window analysis. By default, the 7-day profile list is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("WindowAnalysis")
    public Boolean windowAnalysis;

    public static DescribeSQLCatalogTemplatesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSQLCatalogTemplatesRequest self = new DescribeSQLCatalogTemplatesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSQLCatalogTemplatesRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public DescribeSQLCatalogTemplatesRequest setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public DescribeSQLCatalogTemplatesRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public DescribeSQLCatalogTemplatesRequest setIncludeSQL(Boolean includeSQL) {
        this.includeSQL = includeSQL;
        return this;
    }
    public Boolean getIncludeSQL() {
        return this.includeSQL;
    }

    public DescribeSQLCatalogTemplatesRequest setIncludeTrend(Boolean includeTrend) {
        this.includeTrend = includeTrend;
        return this;
    }
    public Boolean getIncludeTrend() {
        return this.includeTrend;
    }

    public DescribeSQLCatalogTemplatesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeSQLCatalogTemplatesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeSQLCatalogTemplatesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeSQLCatalogTemplatesRequest setSQLType(String SQLType) {
        this.SQLType = SQLType;
        return this;
    }
    public String getSQLType() {
        return this.SQLType;
    }

    public DescribeSQLCatalogTemplatesRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public DescribeSQLCatalogTemplatesRequest setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    public String getSortOrder() {
        return this.sortOrder;
    }

    public DescribeSQLCatalogTemplatesRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public DescribeSQLCatalogTemplatesRequest setTableKeyword(String tableKeyword) {
        this.tableKeyword = tableKeyword;
        return this;
    }
    public String getTableKeyword() {
        return this.tableKeyword;
    }

    public DescribeSQLCatalogTemplatesRequest setTimeBucketInterval(String timeBucketInterval) {
        this.timeBucketInterval = timeBucketInterval;
        return this;
    }
    public String getTimeBucketInterval() {
        return this.timeBucketInterval;
    }

    public DescribeSQLCatalogTemplatesRequest setWindowAnalysis(Boolean windowAnalysis) {
        this.windowAnalysis = windowAnalysis;
        return this;
    }
    public Boolean getWindowAnalysis() {
        return this.windowAnalysis;
    }

}
