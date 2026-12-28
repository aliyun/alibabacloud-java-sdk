// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIntegrationPolicyCollectorJobTargetsResponseBody extends TeaModel {
    /**
     * <p>The list of collection tasks. This parameter is returned when jobName is not specified.</p>
     */
    @NameInMap("jobs")
    public java.util.List<ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs> jobs;

    /**
     * <p>The maximum number of entries returned on the current page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination token for the next page. To continue the query, pass this value as is to the nextToken request parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>pagecursor0000000000000000000000000000000000000000000000000000000000000000000002</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>7F4AA9E1-62D0-4C21-8B0C-3A71D0028FC5</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of collection targets under the specified collection task. This parameter is returned when jobName is specified.</p>
     */
    @NameInMap("targets")
    public java.util.List<ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets> targets;

    /**
     * <p>The total number of entries returned for the query.</p>
     * 
     * <strong>example:</strong>
     * <p>24</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListIntegrationPolicyCollectorJobTargetsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIntegrationPolicyCollectorJobTargetsResponseBody self = new ListIntegrationPolicyCollectorJobTargetsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIntegrationPolicyCollectorJobTargetsResponseBody setJobs(java.util.List<ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs> jobs) {
        this.jobs = jobs;
        return this;
    }
    public java.util.List<ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs> getJobs() {
        return this.jobs;
    }

    public ListIntegrationPolicyCollectorJobTargetsResponseBody setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public ListIntegrationPolicyCollectorJobTargetsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIntegrationPolicyCollectorJobTargetsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIntegrationPolicyCollectorJobTargetsResponseBody setTargets(java.util.List<ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets> targets) {
        this.targets = targets;
        return this;
    }
    public java.util.List<ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets> getTargets() {
        return this.targets;
    }

    public ListIntegrationPolicyCollectorJobTargetsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs extends TeaModel {
        /**
         * <p>The number of active targets.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("activeTargetCount")
        public Long activeTargetCount;

        /**
         * <p>The number of down targets.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("downTargetCount")
        public Long downTargetCount;

        /**
         * <p>The number of dropped targets.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("droppedTargetCount")
        public Long droppedTargetCount;

        /**
         * <p>The job name.</p>
         * 
         * <strong>example:</strong>
         * <p>prometheus</p>
         */
        @NameInMap("jobName")
        public String jobName;

        /**
         * <p>The duration of the last scrape.</p>
         * 
         * <strong>example:</strong>
         * <p>0.12345678</p>
         */
        @NameInMap("lastScrapeDuration")
        public Double lastScrapeDuration;

        /**
         * <p>The number of time series collected in the last scrape.</p>
         * 
         * <strong>example:</strong>
         * <p>960</p>
         */
        @NameInMap("lastScrapeSeries")
        public Long lastScrapeSeries;

        /**
         * <p>The time of the last scrape for the collection task.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-14T08:30:00.123456789Z</p>
         */
        @NameInMap("lastScrapeTime")
        public String lastScrapeTime;

        /**
         * <p>The number of targets whose collection state is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("unknownTargetCount")
        public Long unknownTargetCount;

        /**
         * <p>The number of targets whose collection state is up.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("upTargetCount")
        public Long upTargetCount;

        public static ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs build(java.util.Map<String, ?> map) throws Exception {
            ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs self = new ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs();
            return TeaModel.build(map, self);
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs setActiveTargetCount(Long activeTargetCount) {
            this.activeTargetCount = activeTargetCount;
            return this;
        }
        public Long getActiveTargetCount() {
            return this.activeTargetCount;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs setDownTargetCount(Long downTargetCount) {
            this.downTargetCount = downTargetCount;
            return this;
        }
        public Long getDownTargetCount() {
            return this.downTargetCount;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs setDroppedTargetCount(Long droppedTargetCount) {
            this.droppedTargetCount = droppedTargetCount;
            return this;
        }
        public Long getDroppedTargetCount() {
            return this.droppedTargetCount;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs setJobName(String jobName) {
            this.jobName = jobName;
            return this;
        }
        public String getJobName() {
            return this.jobName;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs setLastScrapeDuration(Double lastScrapeDuration) {
            this.lastScrapeDuration = lastScrapeDuration;
            return this;
        }
        public Double getLastScrapeDuration() {
            return this.lastScrapeDuration;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs setLastScrapeSeries(Long lastScrapeSeries) {
            this.lastScrapeSeries = lastScrapeSeries;
            return this;
        }
        public Long getLastScrapeSeries() {
            return this.lastScrapeSeries;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs setLastScrapeTime(String lastScrapeTime) {
            this.lastScrapeTime = lastScrapeTime;
            return this;
        }
        public String getLastScrapeTime() {
            return this.lastScrapeTime;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs setUnknownTargetCount(Long unknownTargetCount) {
            this.unknownTargetCount = unknownTargetCount;
            return this;
        }
        public Long getUnknownTargetCount() {
            return this.unknownTargetCount;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyJobs setUpTargetCount(Long upTargetCount) {
            this.upTargetCount = upTargetCount;
            return this;
        }
        public Long getUpTargetCount() {
            return this.upTargetCount;
        }

    }

    public static class ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets extends TeaModel {
        /**
         * <p>The service discovery labels.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;<strong>address</strong>&quot;:&quot;127.0.0.1:9090&quot;,&quot;job&quot;:&quot;prometheus&quot;}</p>
         */
        @NameInMap("discoveredLabels")
        public java.util.Map<String, String> discoveredLabels;

        /**
         * <p>The global metrics URL used to access the collection target.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://prometheus.example.com:9090/metrics">http://prometheus.example.com:9090/metrics</a></p>
         */
        @NameInMap("globalUrl")
        public String globalUrl;

        /**
         * <p>The health status of the collection target.</p>
         * 
         * <strong>example:</strong>
         * <p>down</p>
         */
        @NameInMap("health")
        public String health;

        /**
         * <p>The labels of the collection target after relabeling. The key is the label name and the value is the label content.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;instance&quot;:&quot;127.0.0.1:9090&quot;,&quot;job&quot;:&quot;prometheus&quot;}</p>
         */
        @NameInMap("labels")
        public java.util.Map<String, String> labels;

        /**
         * <p>The error message of the last scrape for the target.</p>
         * 
         * <strong>example:</strong>
         * <p>server returned HTTP status 503 Service Unavailable</p>
         */
        @NameInMap("lastError")
        public String lastError;

        /**
         * <p>The time of the last scrape for the target.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-14T08:30:00.123456789Z</p>
         */
        @NameInMap("lastScrape")
        public String lastScrape;

        /**
         * <p>The duration of the last metrics scrape for the target.</p>
         * 
         * <strong>example:</strong>
         * <p>0.234567891</p>
         */
        @NameInMap("lastScrapeDuration")
        public Double lastScrapeDuration;

        /**
         * <p>The number of time series obtained in the last scrape for the target.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("lastScrapeSeries")
        public Long lastScrapeSeries;

        /**
         * <p>The name of the scrape pool to which the collection target belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>prometheus</p>
         */
        @NameInMap("scrapePool")
        public String scrapePool;

        /**
         * <p>The URL used by the collector to read metrics from the target.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://127.0.0.1:9090/metrics">http://127.0.0.1:9090/metrics</a></p>
         */
        @NameInMap("scrapeUrl")
        public String scrapeUrl;

        /**
         * <p>The category of the collection target. A value of active indicates an active target, and a value of dropped indicates a dropped target.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("state")
        public String state;

        public static ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets build(java.util.Map<String, ?> map) throws Exception {
            ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets self = new ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets();
            return TeaModel.build(map, self);
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setDiscoveredLabels(java.util.Map<String, String> discoveredLabels) {
            this.discoveredLabels = discoveredLabels;
            return this;
        }
        public java.util.Map<String, String> getDiscoveredLabels() {
            return this.discoveredLabels;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setGlobalUrl(String globalUrl) {
            this.globalUrl = globalUrl;
            return this;
        }
        public String getGlobalUrl() {
            return this.globalUrl;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setHealth(String health) {
            this.health = health;
            return this;
        }
        public String getHealth() {
            return this.health;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setLastError(String lastError) {
            this.lastError = lastError;
            return this;
        }
        public String getLastError() {
            return this.lastError;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setLastScrape(String lastScrape) {
            this.lastScrape = lastScrape;
            return this;
        }
        public String getLastScrape() {
            return this.lastScrape;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setLastScrapeDuration(Double lastScrapeDuration) {
            this.lastScrapeDuration = lastScrapeDuration;
            return this;
        }
        public Double getLastScrapeDuration() {
            return this.lastScrapeDuration;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setLastScrapeSeries(Long lastScrapeSeries) {
            this.lastScrapeSeries = lastScrapeSeries;
            return this;
        }
        public Long getLastScrapeSeries() {
            return this.lastScrapeSeries;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setScrapePool(String scrapePool) {
            this.scrapePool = scrapePool;
            return this;
        }
        public String getScrapePool() {
            return this.scrapePool;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setScrapeUrl(String scrapeUrl) {
            this.scrapeUrl = scrapeUrl;
            return this;
        }
        public String getScrapeUrl() {
            return this.scrapeUrl;
        }

        public ListIntegrationPolicyCollectorJobTargetsResponseBodyTargets setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

}
