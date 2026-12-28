// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetBucketStatisticsResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request, which can be used to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The top five recognition rules sorted in descending order of the total number of hits.</p>
     */
    @NameInMap("RuleList")
    public java.util.List<SddpGetBucketStatisticsResponseBodyRuleList> ruleList;

    /**
     * <p>The number of objects in the bucket, counted by model tags and sensitive data recognition results.</p>
     */
    @NameInMap("Stat")
    public SddpGetBucketStatisticsResponseBodyStat stat;

    /**
     * <p>The status of the asynchronous query. Processing indicates that the query is in progress, and Completed indicates that the results are ready.</p>
     * 
     * <strong>example:</strong>
     * <p>Completed</p>
     */
    @NameInMap("SyncStatus")
    public String syncStatus;

    /**
     * <p>The OSS recognition usage of the bucket, returned as a JSON object string. You can use it to compare the cumulative usage of the current month with that of the previous full calendar month.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Key</th>
     * <th>JSON type</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>available</code></td>
     * <td>boolean</td>
     * <td>Specifies whether the usage data is obtained. If the value is false, only this flag is returned. You can query the data later.</td>
     * </tr>
     * <tr>
     * <td><code>currentStartDate</code> and <code>currentEndDate</code></td>
     * <td>string</td>
     * <td>The first day of the current month and the day of the query.</td>
     * </tr>
     * <tr>
     * <td><code>previousStartDate</code> and <code>previousEndDate</code></td>
     * <td>string</td>
     * <td>The first and last days of the previous full calendar month.</td>
     * </tr>
     * <tr>
     * <td><code>current</code> and <code>previous</code></td>
     * <td>object</td>
     * <td>The cumulative usage of the current month and the usage of the previous full month.</td>
     * </tr>
     * <tr>
     * <td><code>current.textDetectSize</code> and <code>previous.textDetectSize</code></td>
     * <td>integer</td>
     * <td>The amount of data for text recognition, in bytes.</td>
     * </tr>
     * <tr>
     * <td><code>current.aiTextUsed</code> and <code>previous.aiTextUsed</code></td>
     * <td>integer</td>
     * <td>The AI text recognition usage, in the number of calls.</td>
     * </tr>
     * <tr>
     * <td><code>current.aiImageUsed</code> and <code>previous.aiImageUsed</code></td>
     * <td>integer</td>
     * <td>The AI image recognition usage, in the number of calls.</td>
     * </tr>
     * </tbody></table>
     * <p>The four date fields use the <code>YYYY-MM-DD</code> format in UTC+8. The following example shows the response when available is true.</p>
     * <pre><code class="language-json">{
     *   &quot;available&quot;: true,
     *   &quot;currentStartDate&quot;: &quot;2026-12-01&quot;,
     *   &quot;currentEndDate&quot;: &quot;2026-12-18&quot;,
     *   &quot;previousStartDate&quot;: &quot;2026-11-01&quot;,
     *   &quot;previousEndDate&quot;: &quot;2026-11-30&quot;,
     *   &quot;current&quot;: {
     *     &quot;textDetectSize&quot;: 1048576,
     *     &quot;aiTextUsed&quot;: 12,
     *     &quot;aiImageUsed&quot;: 3
     *   },
     *   &quot;previous&quot;: {
     *     &quot;textDetectSize&quot;: 2097152,
     *     &quot;aiTextUsed&quot;: 28,
     *     &quot;aiImageUsed&quot;: 7
     *   }
     * }
     * </code></pre>
     * 
     * <strong>example:</strong>
     * <p>{&quot;available&quot;:true,&quot;currentStartDate&quot;:&quot;2026-12-01&quot;,&quot;currentEndDate&quot;:&quot;2026-12-18&quot;,&quot;previousStartDate&quot;:&quot;2026-11-01&quot;,&quot;previousEndDate&quot;:&quot;2026-11-30&quot;,&quot;current&quot;:{&quot;textDetectSize&quot;:1048576,&quot;aiTextUsed&quot;:12,&quot;aiImageUsed&quot;:3},&quot;previous&quot;:{&quot;textDetectSize&quot;:2097152,&quot;aiTextUsed&quot;:28,&quot;aiImageUsed&quot;:7}}</p>
     */
    @NameInMap("UsageStatistics")
    public String usageStatistics;

    public static SddpGetBucketStatisticsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpGetBucketStatisticsResponseBody self = new SddpGetBucketStatisticsResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpGetBucketStatisticsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SddpGetBucketStatisticsResponseBody setRuleList(java.util.List<SddpGetBucketStatisticsResponseBodyRuleList> ruleList) {
        this.ruleList = ruleList;
        return this;
    }
    public java.util.List<SddpGetBucketStatisticsResponseBodyRuleList> getRuleList() {
        return this.ruleList;
    }

    public SddpGetBucketStatisticsResponseBody setStat(SddpGetBucketStatisticsResponseBodyStat stat) {
        this.stat = stat;
        return this;
    }
    public SddpGetBucketStatisticsResponseBodyStat getStat() {
        return this.stat;
    }

    public SddpGetBucketStatisticsResponseBody setSyncStatus(String syncStatus) {
        this.syncStatus = syncStatus;
        return this;
    }
    public String getSyncStatus() {
        return this.syncStatus;
    }

    public SddpGetBucketStatisticsResponseBody setUsageStatistics(String usageStatistics) {
        this.usageStatistics = usageStatistics;
        return this;
    }
    public String getUsageStatistics() {
        return this.usageStatistics;
    }

    public static class SddpGetBucketStatisticsResponseBodyRuleList extends TeaModel {
        /**
         * <p>The total number of hits of the rule across all recognized objects in the bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>42</p>
         */
        @NameInMap("Count")
        public Long count;

        /**
         * <p>The ID of the recognition rule.</p>
         * 
         * <strong>example:</strong>
         * <p>2601</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The name of the recognition rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Email address</p>
         */
        @NameInMap("Name")
        public String name;

        public static SddpGetBucketStatisticsResponseBodyRuleList build(java.util.Map<String, ?> map) throws Exception {
            SddpGetBucketStatisticsResponseBodyRuleList self = new SddpGetBucketStatisticsResponseBodyRuleList();
            return TeaModel.build(map, self);
        }

        public SddpGetBucketStatisticsResponseBodyRuleList setCount(Long count) {
            this.count = count;
            return this;
        }
        public Long getCount() {
            return this.count;
        }

        public SddpGetBucketStatisticsResponseBodyRuleList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public SddpGetBucketStatisticsResponseBodyRuleList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class SddpGetBucketStatisticsResponseBodyStatModelTagStat extends TeaModel {
        /**
         * <p>The number of distinct objects that hit the tag.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("Count")
        public Long count;

        /**
         * <p>The ID of the model tag.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The name of the model tag. Available only when the name is included in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>Sensitive data</p>
         */
        @NameInMap("Name")
        public String name;

        public static SddpGetBucketStatisticsResponseBodyStatModelTagStat build(java.util.Map<String, ?> map) throws Exception {
            SddpGetBucketStatisticsResponseBodyStatModelTagStat self = new SddpGetBucketStatisticsResponseBodyStatModelTagStat();
            return TeaModel.build(map, self);
        }

        public SddpGetBucketStatisticsResponseBodyStatModelTagStat setCount(Long count) {
            this.count = count;
            return this;
        }
        public Long getCount() {
            return this.count;
        }

        public SddpGetBucketStatisticsResponseBodyStatModelTagStat setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public SddpGetBucketStatisticsResponseBodyStatModelTagStat setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class SddpGetBucketStatisticsResponseBodyStatSensitiveIdentifyStat extends TeaModel {
        /**
         * <p>The number of recognized objects included in the statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("IdentifiedCount")
        public Long identifiedCount;

        /**
         * <p>The number of objects that hit at least one piece of sensitive data.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("SensitiveCount")
        public Long sensitiveCount;

        /**
         * <p>The total number of objects included in the recognition result statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("Total")
        public Long total;

        public static SddpGetBucketStatisticsResponseBodyStatSensitiveIdentifyStat build(java.util.Map<String, ?> map) throws Exception {
            SddpGetBucketStatisticsResponseBodyStatSensitiveIdentifyStat self = new SddpGetBucketStatisticsResponseBodyStatSensitiveIdentifyStat();
            return TeaModel.build(map, self);
        }

        public SddpGetBucketStatisticsResponseBodyStatSensitiveIdentifyStat setIdentifiedCount(Long identifiedCount) {
            this.identifiedCount = identifiedCount;
            return this;
        }
        public Long getIdentifiedCount() {
            return this.identifiedCount;
        }

        public SddpGetBucketStatisticsResponseBodyStatSensitiveIdentifyStat setSensitiveCount(Long sensitiveCount) {
            this.sensitiveCount = sensitiveCount;
            return this;
        }
        public Long getSensitiveCount() {
            return this.sensitiveCount;
        }

        public SddpGetBucketStatisticsResponseBodyStatSensitiveIdentifyStat setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

    public static class SddpGetBucketStatisticsResponseBodyStat extends TeaModel {
        /**
         * <p>The tag statistics of objects by model label. A single object can hit multiple labels.</p>
         */
        @NameInMap("ModelTagStat")
        public java.util.List<SddpGetBucketStatisticsResponseBodyStatModelTagStat> modelTagStat;

        /**
         * <p>The number of recognized objects and sensitive objects in the bucket.</p>
         */
        @NameInMap("SensitiveIdentifyStat")
        public SddpGetBucketStatisticsResponseBodyStatSensitiveIdentifyStat sensitiveIdentifyStat;

        public static SddpGetBucketStatisticsResponseBodyStat build(java.util.Map<String, ?> map) throws Exception {
            SddpGetBucketStatisticsResponseBodyStat self = new SddpGetBucketStatisticsResponseBodyStat();
            return TeaModel.build(map, self);
        }

        public SddpGetBucketStatisticsResponseBodyStat setModelTagStat(java.util.List<SddpGetBucketStatisticsResponseBodyStatModelTagStat> modelTagStat) {
            this.modelTagStat = modelTagStat;
            return this;
        }
        public java.util.List<SddpGetBucketStatisticsResponseBodyStatModelTagStat> getModelTagStat() {
            return this.modelTagStat;
        }

        public SddpGetBucketStatisticsResponseBodyStat setSensitiveIdentifyStat(SddpGetBucketStatisticsResponseBodyStatSensitiveIdentifyStat sensitiveIdentifyStat) {
            this.sensitiveIdentifyStat = sensitiveIdentifyStat;
            return this;
        }
        public SddpGetBucketStatisticsResponseBodyStatSensitiveIdentifyStat getSensitiveIdentifyStat() {
            return this.sensitiveIdentifyStat;
        }

    }

}
