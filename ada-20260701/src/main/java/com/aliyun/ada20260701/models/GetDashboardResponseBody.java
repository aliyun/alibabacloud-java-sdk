// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetDashboardResponseBody extends TeaModel {
    /**
     * <p>The change source.</p>
     * 
     * <strong>example:</strong>
     * <p>MANUAL</p>
     */
    @NameInMap("ChangeOrigin")
    public String changeOrigin;

    /**
     * <p>The commit message for the version.</p>
     * 
     * <strong>example:</strong>
     * <p>Initialize revenue dashboard</p>
     */
    @NameInMap("CommitMessage")
    public String commitMessage;

    /**
     * <p>The secure runtime payload compiled by the server, which is returned when IncludeContent=true. It includes the htmlSource object, validated insight snippets, and contentHash. For the specific structure, refer to the supplementary description of response parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;protocolVersion&quot;:1,&quot;contentHash&quot;:&quot;0123456789abcdef&quot;,&quot;htmlSource&quot;:{&quot;html&quot;:&quot;<!doctype html><html><head><title>Dashboard</title>&lt;script src=&quot;<a href="https://cdn.tailwindcss.com%5C%22%3E">https://cdn.tailwindcss.com\\&quot;&gt;</a></script></head><body>&lt;main data-ada-node-id=&quot;root&quot;&gt;<h1>Revenue Overview Dashboard</h1></main></body></html>&quot;,&quot;queries&quot;:{&quot;q_revenue_daily&quot;:{&quot;queryId&quot;:&quot;q_revenue_daily&quot;,&quot;allowedFields&quot;:[&quot;dt&quot;,&quot;revenue&quot;]}}}}</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The dashboard metadata object, including the current permission and the concurrency control revision Revision.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;DashboardId&quot;:&quot;dash_0123456789abcdef0123456789abcdef&quot;,&quot;Name&quot;:&quot;revenue-dashboard&quot;,&quot;Title&quot;:&quot;Revenue Overview Dashboard&quot;,&quot;Description&quot;:&quot;Displays daily revenue and order trends for core channels.&quot;,&quot;LatestVersion&quot;:&quot;2&quot;,&quot;PublishedVersion&quot;:&quot;1&quot;,&quot;Permission&quot;:&quot;OWNER&quot;,&quot;Revision&quot;:&quot;dash_0123456789abcdef0123456789abcdef.2&quot;,&quot;GmtCreate&quot;:1795140000000,&quot;GmtModified&quot;:1795140300000}</p>
     */
    @NameInMap("Dashboard")
    public GetDashboardResponseBodyDashboard dashboard;

    /**
     * <p>The data update time.</p>
     * 
     * <strong>example:</strong>
     * <p>1795140360000</p>
     */
    @NameInMap("DataUpdateTime")
    public Long dataUpdateTime;

    /**
     * <p>The JSON string for the confirmed filter values.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("FilterValues")
    public String filterValues;

    /**
     * <p>The JSON string for the global filter definition.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Filters")
    public String filters;

    /**
     * <p>The time when the version was created.</p>
     * 
     * <strong>example:</strong>
     * <p>1795140000000</p>
     */
    @NameInMap("GmtCreate")
    public Long gmtCreate;

    /**
     * <p>Indicates whether unpublished changes exist.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("HasUnpublishedChanges")
    public Boolean hasUnpublishedChanges;

    /**
     * <p>The JSON string for the insight slot configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("InsightSlots")
    public String insightSlots;

    /**
     * <p>The current permission.</p>
     * 
     * <strong>example:</strong>
     * <p>OWNER</p>
     */
    @NameInMap("Permission")
    public String permission;

    /**
     * <p>The current published version number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PublishedVersion")
    public String publishedVersion;

    /**
     * <p>The list of query configurations and pinned references.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;QueryId&quot;:&quot;q_revenue_daily&quot;,&quot;FilterBindings&quot;:[{&quot;filterId&quot;:&quot;region&quot;,&quot;paramName&quot;:&quot;region&quot;}],&quot;OutputContract&quot;:{&quot;mode&quot;:&quot;STRICT&quot;,&quot;columns&quot;:[{&quot;name&quot;:&quot;revenue&quot;,&quot;physicalType&quot;:&quot;DECIMAL&quot;,&quot;nullable&quot;:false,&quot;role&quot;:&quot;MEASURE&quot;}]},&quot;PinnedExecutionId&quot;:&quot;dqe_exampleOpaqueExecutionToken01&quot;,&quot;PinnedFinishedAt&quot;:1795140270000,&quot;DataUpdateTime&quot;:1795140360000}]</p>
     */
    @NameInMap("Queries")
    public java.util.List<GetDashboardResponseBodyQueries> queries;

    /**
     * <p>The refresh interval in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("RefreshIntervalSeconds")
    public Integer refreshIntervalSeconds;

    /**
     * <p>The refresh policy.</p>
     * 
     * <strong>example:</strong>
     * <p>INTERVAL</p>
     */
    @NameInMap("RefreshPolicy")
    public String refreshPolicy;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The source version number for the restoration.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RestoredFromVersion")
    public String restoredFromVersion;

    /**
     * <p>The JSON string for the author source code.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;schemaVersion&quot;:2,&quot;changeOrigin&quot;:&quot;MANUAL&quot;,&quot;html&quot;:&quot;<!doctype html><html><head><title>Dashboard</title>&lt;script src=&quot;<a href="https://cdn.tailwindcss.com%5C%22%3E">https://cdn.tailwindcss.com\\&quot;&gt;</a></script></head><body>&lt;main data-ada-node-id=&quot;root&quot;&gt;<h1>Revenue Overview Dashboard</h1></main></body></html>&quot;,&quot;descriptor&quot;:{&quot;metadata&quot;:{&quot;timeZone&quot;:&quot;Asia/Shanghai&quot;,&quot;viewMode&quot;:&quot;snapshot&quot;},&quot;theme&quot;:{&quot;themeId&quot;:&quot;operating-ledger&quot;,&quot;themeVersion&quot;:1,&quot;colorMode&quot;:&quot;LIGHT&quot;},&quot;filters&quot;:[],&quot;queries&quot;:[],&quot;analysis&quot;:{&quot;modules&quot;:[]},&quot;insightSlots&quot;:[]}}</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The time zone.</p>
     * 
     * <strong>example:</strong>
     * <p>Asia/Shanghai</p>
     */
    @NameInMap("TimeZone")
    public String timeZone;

    /**
     * <p>The actual returned version number.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Version")
    public String version;

    /**
     * <p>The view mode.</p>
     * 
     * <strong>example:</strong>
     * <p>SNAPSHOT</p>
     */
    @NameInMap("ViewMode")
    public String viewMode;

    public static GetDashboardResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDashboardResponseBody self = new GetDashboardResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDashboardResponseBody setChangeOrigin(String changeOrigin) {
        this.changeOrigin = changeOrigin;
        return this;
    }
    public String getChangeOrigin() {
        return this.changeOrigin;
    }

    public GetDashboardResponseBody setCommitMessage(String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }
    public String getCommitMessage() {
        return this.commitMessage;
    }

    public GetDashboardResponseBody setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public GetDashboardResponseBody setDashboard(GetDashboardResponseBodyDashboard dashboard) {
        this.dashboard = dashboard;
        return this;
    }
    public GetDashboardResponseBodyDashboard getDashboard() {
        return this.dashboard;
    }

    public GetDashboardResponseBody setDataUpdateTime(Long dataUpdateTime) {
        this.dataUpdateTime = dataUpdateTime;
        return this;
    }
    public Long getDataUpdateTime() {
        return this.dataUpdateTime;
    }

    public GetDashboardResponseBody setFilterValues(String filterValues) {
        this.filterValues = filterValues;
        return this;
    }
    public String getFilterValues() {
        return this.filterValues;
    }

    public GetDashboardResponseBody setFilters(String filters) {
        this.filters = filters;
        return this;
    }
    public String getFilters() {
        return this.filters;
    }

    public GetDashboardResponseBody setGmtCreate(Long gmtCreate) {
        this.gmtCreate = gmtCreate;
        return this;
    }
    public Long getGmtCreate() {
        return this.gmtCreate;
    }

    public GetDashboardResponseBody setHasUnpublishedChanges(Boolean hasUnpublishedChanges) {
        this.hasUnpublishedChanges = hasUnpublishedChanges;
        return this;
    }
    public Boolean getHasUnpublishedChanges() {
        return this.hasUnpublishedChanges;
    }

    public GetDashboardResponseBody setInsightSlots(String insightSlots) {
        this.insightSlots = insightSlots;
        return this;
    }
    public String getInsightSlots() {
        return this.insightSlots;
    }

    public GetDashboardResponseBody setPermission(String permission) {
        this.permission = permission;
        return this;
    }
    public String getPermission() {
        return this.permission;
    }

    public GetDashboardResponseBody setPublishedVersion(String publishedVersion) {
        this.publishedVersion = publishedVersion;
        return this;
    }
    public String getPublishedVersion() {
        return this.publishedVersion;
    }

    public GetDashboardResponseBody setQueries(java.util.List<GetDashboardResponseBodyQueries> queries) {
        this.queries = queries;
        return this;
    }
    public java.util.List<GetDashboardResponseBodyQueries> getQueries() {
        return this.queries;
    }

    public GetDashboardResponseBody setRefreshIntervalSeconds(Integer refreshIntervalSeconds) {
        this.refreshIntervalSeconds = refreshIntervalSeconds;
        return this;
    }
    public Integer getRefreshIntervalSeconds() {
        return this.refreshIntervalSeconds;
    }

    public GetDashboardResponseBody setRefreshPolicy(String refreshPolicy) {
        this.refreshPolicy = refreshPolicy;
        return this;
    }
    public String getRefreshPolicy() {
        return this.refreshPolicy;
    }

    public GetDashboardResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDashboardResponseBody setRestoredFromVersion(String restoredFromVersion) {
        this.restoredFromVersion = restoredFromVersion;
        return this;
    }
    public String getRestoredFromVersion() {
        return this.restoredFromVersion;
    }

    public GetDashboardResponseBody setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public GetDashboardResponseBody setTimeZone(String timeZone) {
        this.timeZone = timeZone;
        return this;
    }
    public String getTimeZone() {
        return this.timeZone;
    }

    public GetDashboardResponseBody setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

    public GetDashboardResponseBody setViewMode(String viewMode) {
        this.viewMode = viewMode;
        return this;
    }
    public String getViewMode() {
        return this.viewMode;
    }

    public static class GetDashboardResponseBodyDashboard extends TeaModel {
        /**
         * <p>The unique identifier of the dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("DashboardId")
        public String dashboardId;

        /**
         * <p>The description of the dashboard. It can be up to 2,000 characters in length. If not set, an empty string is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Displays daily revenue and order trends for core channels</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The time when the dashboard was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140000000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The time when the dashboard was last modified. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140300000</p>
         */
        @NameInMap("GmtModified")
        public Long gmtModified;

        /**
         * <p>The latest saved version number of the dashboard, which monotonically increases starting from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("LatestVersion")
        public String latestVersion;

        /**
         * <p>The URL name of the dashboard. It must be unique within the same tenant, contain only lowercase letters, digits, underscores, and hyphens, and be 1 to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>revenue-dashboard</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The permission level of the current caller for the dashboard. Valid values: OWNER (owner, including the override permission of the primary account administrator), EDIT (editable), and READ (read-only).</p>
         * 
         * <strong>example:</strong>
         * <p>OWNER</p>
         */
        @NameInMap("Permission")
        public String permission;

        /**
         * <p>The currently published version number. This field is not returned if the dashboard has not been published.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PublishedVersion")
        public String publishedVersion;

        /**
         * <p>The concurrency control revision of the dashboard, which is an opaque string. You must pass this value as is to ExpectedRevision when performing subsequent write operations.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef.2</p>
         */
        @NameInMap("Revision")
        public String revision;

        /**
         * <p>The temporary signed access URL for the dashboard thumbnail (WebP image, recommended size 1200×630, no pixel size limit on the server). This field is not returned if the thumbnail has not been generated. In standard metadata and list queries, the <code>READ</code> role only reads the published version, while the <code>OWNER</code> or <code>EDIT</code> role prioritizes the latest version and falls back to the published version if the image is missing. When <code>DashboardVersion</code> is specified in <code>GetDashboard(IncludeContent=true)</code>, only the target snapshot is signed (no fallback if the image is missing, and the <code>READ</code> role can only read the published version). When a thumbnail is bound in the <code>UpdateDashboard</code> response, the bound thumbnail is directly signed.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp</a></p>
         */
        @NameInMap("ThumbnailUrl")
        public String thumbnailUrl;

        /**
         * <p>The display title of the dashboard, which is 1 to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Revenue Overview Dashboard</p>
         */
        @NameInMap("Title")
        public String title;

        public static GetDashboardResponseBodyDashboard build(java.util.Map<String, ?> map) throws Exception {
            GetDashboardResponseBodyDashboard self = new GetDashboardResponseBodyDashboard();
            return TeaModel.build(map, self);
        }

        public GetDashboardResponseBodyDashboard setDashboardId(String dashboardId) {
            this.dashboardId = dashboardId;
            return this;
        }
        public String getDashboardId() {
            return this.dashboardId;
        }

        public GetDashboardResponseBodyDashboard setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetDashboardResponseBodyDashboard setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDashboardResponseBodyDashboard setGmtModified(Long gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public Long getGmtModified() {
            return this.gmtModified;
        }

        public GetDashboardResponseBodyDashboard setLatestVersion(String latestVersion) {
            this.latestVersion = latestVersion;
            return this;
        }
        public String getLatestVersion() {
            return this.latestVersion;
        }

        public GetDashboardResponseBodyDashboard setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDashboardResponseBodyDashboard setPermission(String permission) {
            this.permission = permission;
            return this;
        }
        public String getPermission() {
            return this.permission;
        }

        public GetDashboardResponseBodyDashboard setPublishedVersion(String publishedVersion) {
            this.publishedVersion = publishedVersion;
            return this;
        }
        public String getPublishedVersion() {
            return this.publishedVersion;
        }

        public GetDashboardResponseBodyDashboard setRevision(String revision) {
            this.revision = revision;
            return this;
        }
        public String getRevision() {
            return this.revision;
        }

        public GetDashboardResponseBodyDashboard setThumbnailUrl(String thumbnailUrl) {
            this.thumbnailUrl = thumbnailUrl;
            return this;
        }
        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        public GetDashboardResponseBodyDashboard setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class GetDashboardResponseBodyQueries extends TeaModel {
        /**
         * <p>The data source connector ID.</p>
         * 
         * <strong>example:</strong>
         * <p>conn_0123456789abcdef</p>
         */
        @NameInMap("ConnectorId")
        public String connectorId;

        /**
         * <p>The data update time.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140360000</p>
         */
        @NameInMap("DataUpdateTime")
        public Long dataUpdateTime;

        /**
         * <p>The SQL dialect.</p>
         * 
         * <strong>example:</strong>
         * <p>MYSQL</p>
         */
        @NameInMap("Dialect")
        public String dialect;

        /**
         * <p>The JSON string for the execution configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;params&quot;:[],&quot;variables&quot;:[{&quot;name&quot;:&quot;region&quot;,&quot;type&quot;:&quot;STRING&quot;}],&quot;filterBindings&quot;:[{&quot;filterId&quot;:&quot;region&quot;,&quot;paramName&quot;:&quot;region&quot;}],&quot;outputContract&quot;:{&quot;mode&quot;:&quot;STRICT&quot;,&quot;columns&quot;:[{&quot;name&quot;:&quot;revenue&quot;,&quot;physicalType&quot;:&quot;DECIMAL&quot;,&quot;nullable&quot;:false,&quot;role&quot;:&quot;MEASURE&quot;}]}}</p>
         */
        @NameInMap("ExecutionConfig")
        public String executionConfig;

        /**
         * <p>The list of filter bindings.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;filterId&quot;:&quot;region&quot;,&quot;paramName&quot;:&quot;region&quot;}]</p>
         */
        @NameInMap("FilterBindings")
        public Object filterBindings;

        /**
         * <p>The output contract.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;mode&quot;:&quot;STRICT&quot;,&quot;columns&quot;:[{&quot;name&quot;:&quot;revenue&quot;,&quot;physicalType&quot;:&quot;DECIMAL&quot;,&quot;nullable&quot;:false,&quot;role&quot;:&quot;MEASURE&quot;}]}</p>
         */
        @NameInMap("OutputContract")
        public Object outputContract;

        /**
         * <p>The pinned execution ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dqe_exampleOpaqueExecutionToken01</p>
         */
        @NameInMap("PinnedExecutionId")
        public String pinnedExecutionId;

        /**
         * <p>The completion time of the pinned execution.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140270000</p>
         */
        @NameInMap("PinnedFinishedAt")
        public Long pinnedFinishedAt;

        /**
         * <p>The query ID.</p>
         * 
         * <strong>example:</strong>
         * <p>q_revenue_daily</p>
         */
        @NameInMap("QueryId")
        public String queryId;

        /**
         * <p>The SQL template for the query.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT dt, revenue FROM daily_revenue ORDER BY dt DESC LIMIT 30</p>
         */
        @NameInMap("Sql")
        public String sql;

        public static GetDashboardResponseBodyQueries build(java.util.Map<String, ?> map) throws Exception {
            GetDashboardResponseBodyQueries self = new GetDashboardResponseBodyQueries();
            return TeaModel.build(map, self);
        }

        public GetDashboardResponseBodyQueries setConnectorId(String connectorId) {
            this.connectorId = connectorId;
            return this;
        }
        public String getConnectorId() {
            return this.connectorId;
        }

        public GetDashboardResponseBodyQueries setDataUpdateTime(Long dataUpdateTime) {
            this.dataUpdateTime = dataUpdateTime;
            return this;
        }
        public Long getDataUpdateTime() {
            return this.dataUpdateTime;
        }

        public GetDashboardResponseBodyQueries setDialect(String dialect) {
            this.dialect = dialect;
            return this;
        }
        public String getDialect() {
            return this.dialect;
        }

        public GetDashboardResponseBodyQueries setExecutionConfig(String executionConfig) {
            this.executionConfig = executionConfig;
            return this;
        }
        public String getExecutionConfig() {
            return this.executionConfig;
        }

        public GetDashboardResponseBodyQueries setFilterBindings(Object filterBindings) {
            this.filterBindings = filterBindings;
            return this;
        }
        public Object getFilterBindings() {
            return this.filterBindings;
        }

        public GetDashboardResponseBodyQueries setOutputContract(Object outputContract) {
            this.outputContract = outputContract;
            return this;
        }
        public Object getOutputContract() {
            return this.outputContract;
        }

        public GetDashboardResponseBodyQueries setPinnedExecutionId(String pinnedExecutionId) {
            this.pinnedExecutionId = pinnedExecutionId;
            return this;
        }
        public String getPinnedExecutionId() {
            return this.pinnedExecutionId;
        }

        public GetDashboardResponseBodyQueries setPinnedFinishedAt(Long pinnedFinishedAt) {
            this.pinnedFinishedAt = pinnedFinishedAt;
            return this;
        }
        public Long getPinnedFinishedAt() {
            return this.pinnedFinishedAt;
        }

        public GetDashboardResponseBodyQueries setQueryId(String queryId) {
            this.queryId = queryId;
            return this;
        }
        public String getQueryId() {
            return this.queryId;
        }

        public GetDashboardResponseBodyQueries setSql(String sql) {
            this.sql = sql;
            return this;
        }
        public String getSql() {
            return this.sql;
        }

    }

}
