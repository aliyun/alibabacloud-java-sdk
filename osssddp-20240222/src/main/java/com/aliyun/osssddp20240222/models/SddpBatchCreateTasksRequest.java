// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpBatchCreateTasksRequest extends TeaModel {
    /**
     * <p>The list of bucket names, separated by commas. The names must be unique, and all buckets must be located in the region specified by BucketRegionId.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-archive,example-logs</p>
     */
    @NameInMap("BucketList")
    public String bucketList;

    /**
     * <p>The region ID of the OSS region to which the buckets belong. Specify this region when you call the operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The number of concurrent scans. The value must be a positive integer. Default value: 4.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("Concurrency")
    public Integer concurrency;

    /**
     * <p>Specifies whether to scan based on the incremental window. Set to true if the periodic task only needs to check newly added or modified objects within the window. Set to false or omit this parameter if you want to scan the configured scope in each round. The sampling and directory depth configurations in UnStructIdentifyRange still apply.</p>
     */
    @NameInMap("IncrementScan")
    public Boolean incrementScan;

    /**
     * <p>Specifies whether to start the first scan as soon as possible. Set to true if you are enabling recognition for the first time and want to obtain results as soon as possible. Set to false or omit this parameter if you want to start at the scheduled time.</p>
     */
    @NameInMap("InstantlyScan")
    public Boolean instantlyScan;

    /**
     * <p>The language of the localizable text in the response. Common values are zh_cn (Simplified Chinese) and en_us (English).</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The periodic scheduling configuration. Specify a serialized JSON object string when you call the operation.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Key</th>
     * <th>JSON type</th>
     * <th>Required</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>intervalType</code></td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The scheduling interval. Valid values: <code>EveryDay</code>, <code>EveryWeek</code>, and <code>EveryMonth</code>.</td>
     * </tr>
     * <tr>
     * <td><code>runHour</code></td>
     * <td>integer</td>
     * <td>Yes</td>
     * <td>The hour of the scheduled execution, ranging from 0 to 23.</td>
     * </tr>
     * <tr>
     * <td><code>runMinute</code></td>
     * <td>integer</td>
     * <td>Yes</td>
     * <td>The minute of the scheduled execution, ranging from 0 to 59.</td>
     * </tr>
     * <tr>
     * <td><code>intervalDate</code></td>
     * <td>string</td>
     * <td>Required for weekly or monthly scheduling</td>
     * <td>The day within the interval. Specify a numeric string, such as <code>&quot;1&quot;</code>. This parameter can be omitted for daily scheduling.</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><code>EveryDay</code>: Schedules the task at the specified time every day. This is suitable for buckets with high-frequency updates. You can omit intervalDate.</li>
     * <li><code>EveryWeek</code>: Schedules the task on the selected days of the week. This is suitable for weekly aggregated objects. The value of intervalDate ranges from 1 to 7, which correspond to Monday to Sunday.</li>
     * <li><code>EveryMonth</code>: Schedules the task on the selected days of the month. This is suitable for monthly archiving. The value of intervalDate ranges from 1 to 28.</li>
     * </ul>
     * <p>For example, to schedule the task at 02:00 every Monday:</p>
     * <pre><code class="language-json">{
     *   &quot;intervalType&quot;: &quot;EveryWeek&quot;,
     *   &quot;intervalDate&quot;: &quot;1&quot;,
     *   &quot;runHour&quot;: 2,
     *   &quot;runMinute&quot;: 0
     * }
     * </code></pre>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;intervalType&quot;:&quot;EveryDay&quot;,&quot;runHour&quot;:2,&quot;runMinute&quot;:0}</p>
     */
    @NameInMap("ScanPeriodConfig")
    public String scanPeriodConfig;

    /**
     * <p>The scan scope. Specify a serialized JSON object string when you call the operation. The bucket names and their order in bucketList must exactly match those in BucketList. All buckets share the same scope and sampling configuration.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Key</th>
     * <th>JSON type</th>
     * <th>Required</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>type</code></td>
     * <td>integer</td>
     * <td>Yes</td>
     * <td>The scope type. A value of <code>0</code> specifies the entire bucket, which is suitable for unified recognition by bucket. A value of <code>1</code> specifies objects based on include and exclude, which is suitable for limiting business directories or excluding archive directories.</td>
     * </tr>
     * <tr>
     * <td><code>bucketList</code></td>
     * <td>string[]</td>
     * <td>Yes</td>
     * <td>The list of bucket names to scan.</td>
     * </tr>
     * <tr>
     * <td><code>include</code></td>
     * <td>object</td>
     * <td>No</td>
     * <td>Optional when <code>type=1</code>. Retains only objects that meet the configured inclusion conditions. If omitted, the inclusion scope is not limited.</td>
     * </tr>
     * <tr>
     * <td><code>exclude</code></td>
     * <td>object</td>
     * <td>No</td>
     * <td>Optional when <code>type=1</code>. Excludes objects that match any configured exclusion conditions. If omitted, no objects are excluded.</td>
     * </tr>
     * <tr>
     * <td><code>sampleRate</code></td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The denominator of the sampling ratio. Valid values: <code>10</code>, <code>100</code>, <code>1000</code>, and <code>10000</code>, which correspond to sampling ratios of 1/10, 1/100, 1/1000, and 1/10000. If omitted, a full scan is performed.</td>
     * </tr>
     * <tr>
     * <td><code>depth</code></td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The maximum scan depth, ranging from 1 to 10. The depth of root-level objects is 1, and the depth of <code>reports/a.pdf</code> is 2. If omitted, all levels are scanned.</td>
     * </tr>
     * </tbody></table>
     * <p>include and exclude use the same filtering structure. The following three keys are optional strings. Separate multiple values with commas, such as <code>&quot;.pdf,.csv&quot;</code>.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Key</th>
     * <th>Matching method</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>path</code></td>
     * <td>Matches any directory level where the object is located. Use directory names or relative paths without leading or trailing slashes.</td>
     * <td><code>&quot;reports,finance/daily&quot;</code></td>
     * </tr>
     * <tr>
     * <td><code>prefix</code></td>
     * <td>Matches the file name prefix after the directory is removed.</td>
     * <td><code>&quot;invoice-,report-&quot;</code></td>
     * </tr>
     * <tr>
     * <td><code>fileType</code></td>
     * <td>Matches the file name extension. Use extensions with a period to restrict the file type.</td>
     * <td><code>&quot;.pdf,.csv&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <p>For example, to scan PDF and CSV files in the reports directory, exclude the reports/archive directory and its subdirectories, sample 1/100 of the files, and read up to the third level:</p>
     * <pre><code class="language-json">{
     *   &quot;type&quot;: 1,
     *   &quot;bucketList&quot;: [
     *     &quot;example-archive&quot;,
     *     &quot;example-logs&quot;
     *   ],
     *   &quot;include&quot;: {
     *     &quot;path&quot;: &quot;reports&quot;,
     *     &quot;fileType&quot;: &quot;.pdf,.csv&quot;
     *   },
     *   &quot;exclude&quot;: {
     *     &quot;path&quot;: &quot;reports/archive&quot;
     *   },
     *   &quot;sampleRate&quot;: 100,
     *   &quot;depth&quot;: 3
     * }
     * </code></pre>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;:0,&quot;bucketList&quot;:[&quot;example-archive&quot;,&quot;example-logs&quot;]}</p>
     */
    @NameInMap("UnStructIdentifyRange")
    public String unStructIdentifyRange;

    public static SddpBatchCreateTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        SddpBatchCreateTasksRequest self = new SddpBatchCreateTasksRequest();
        return TeaModel.build(map, self);
    }

    public SddpBatchCreateTasksRequest setBucketList(String bucketList) {
        this.bucketList = bucketList;
        return this;
    }
    public String getBucketList() {
        return this.bucketList;
    }

    public SddpBatchCreateTasksRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public SddpBatchCreateTasksRequest setConcurrency(Integer concurrency) {
        this.concurrency = concurrency;
        return this;
    }
    public Integer getConcurrency() {
        return this.concurrency;
    }

    public SddpBatchCreateTasksRequest setIncrementScan(Boolean incrementScan) {
        this.incrementScan = incrementScan;
        return this;
    }
    public Boolean getIncrementScan() {
        return this.incrementScan;
    }

    public SddpBatchCreateTasksRequest setInstantlyScan(Boolean instantlyScan) {
        this.instantlyScan = instantlyScan;
        return this;
    }
    public Boolean getInstantlyScan() {
        return this.instantlyScan;
    }

    public SddpBatchCreateTasksRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SddpBatchCreateTasksRequest setScanPeriodConfig(String scanPeriodConfig) {
        this.scanPeriodConfig = scanPeriodConfig;
        return this;
    }
    public String getScanPeriodConfig() {
        return this.scanPeriodConfig;
    }

    public SddpBatchCreateTasksRequest setUnStructIdentifyRange(String unStructIdentifyRange) {
        this.unStructIdentifyRange = unStructIdentifyRange;
        return this;
    }
    public String getUnStructIdentifyRange() {
        return this.unStructIdentifyRange;
    }

}
