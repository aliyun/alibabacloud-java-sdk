// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpBatchCreateTasksRequest extends TeaModel {
    /**
     * <p>The list of bucket names, separated by commas. The names must be unique, and all buckets must reside in the region specified by BucketRegionId.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-archive,example-logs</p>
     */
    @NameInMap("BucketList")
    public String bucketList;

    /**
     * <p>The ID of the OSS region where the buckets reside. Specify this region when you call the operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The number of concurrent scanning tasks. The value must be a positive integer. Default value: 4.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("Concurrency")
    public Integer concurrency;

    /**
     * <p>Specifies whether to scan based on the incremental window. Set this parameter to true if the periodic task only needs to check new or modified objects within the window. Set this parameter to false or omit it if you want to scan the configured scope in each round. The sampling and directory depth configurations in UnStructIdentifyRange still apply.</p>
     */
    @NameInMap("IncrementScan")
    public Boolean incrementScan;

    /**
     * <p>Specifies whether to start the first scan as soon as possible. Set this parameter to true if you enable the identification feature for the first time and want to obtain results as soon as possible. Set this parameter to false or omit it if you want the scan to start at the beginning of the scheduled period.</p>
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
     * <p>The periodic scheduling configuration. Pass a serialized JSON object string when you call the operation.</p>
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
     * <td>intervalType</td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The scheduling interval. Valid values: EveryDay, EveryWeek, and EveryMonth.</td>
     * </tr>
     * <tr>
     * <td>runHour</td>
     * <td>integer</td>
     * <td>Yes</td>
     * <td>The hour at which the task is scheduled to run. Valid values: 0 to 23.</td>
     * </tr>
     * <tr>
     * <td>runMinute</td>
     * <td>integer</td>
     * <td>Yes</td>
     * <td>The minute at which the task is scheduled to run. Valid values: 0 to 59.</td>
     * </tr>
     * <tr>
     * <td>intervalDate</td>
     * <td>string</td>
     * <td>Required for weekly or monthly schedules</td>
     * <td>The day within the period. Specify a numeric string, such as &quot;1&quot;. This parameter can be omitted for daily schedules.</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li>EveryDay: The task is scheduled at the specified time every day. This is suitable for buckets that are updated frequently. You can omit intervalDate.</li>
     * <li>EveryWeek: The task is scheduled on the selected days of the week. This is suitable for weekly summary objects. Valid values for intervalDate: 1 to 7, which correspond to Monday to Sunday.</li>
     * <li>EveryMonth: The task is scheduled on the selected days of the month. This is suitable for monthly archiving. Valid values for intervalDate: 1 to 28.</li>
     * </ul>
     * <p>For example, schedule the task to run at 02:00 every Monday.</p>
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
     * <p>The scanning scope. Pass a serialized JSON object string when you call the operation. The bucket names and their order in bucketList must exactly match those in BucketList. All buckets share the same scope and sampling configurations.</p>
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
     * <td>type</td>
     * <td>integer</td>
     * <td>Yes</td>
     * <td>The scope type. 0: the entire bucket. This is suitable for unified identification by bucket. 1: specific objects selected by using include and exclude. This is suitable for limiting business directories or excluding archive directories.</td>
     * </tr>
     * <tr>
     * <td>bucketList</td>
     * <td>string[]</td>
     * <td>Yes</td>
     * <td>The list of bucket names to scan.</td>
     * </tr>
     * <tr>
     * <td>include</td>
     * <td>object</td>
     * <td>No</td>
     * <td>Optional when type is set to 1. Retains only objects that meet the configured inclusion conditions. If omitted, no inclusion scope is specified.</td>
     * </tr>
     * <tr>
     * <td>exclude</td>
     * <td>object</td>
     * <td>No</td>
     * <td>Optional when type is set to 1. Excludes objects that match any of the configured exclusion conditions. If omitted, no objects are excluded.</td>
     * </tr>
     * <tr>
     * <td>sampleRate</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The denominator of the sampling ratio. Valid values: 10, 100, 1000, and 10000, which correspond to sampling ratios of 1/10, 1/100, 1/1000, and 1/10000. If omitted, a full scan is performed.</td>
     * </tr>
     * <tr>
     * <td>depth</td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The maximum scanning depth. Valid values: 1 to 10. The depth of root-level objects is 1, and the depth of reports/a.pdf is 2. If omitted, all levels are scanned.</td>
     * </tr>
     * </tbody></table>
     * <p>include and exclude use the same filtering structure. The following three keys are optional strings. Separate multiple values with commas, such as &quot;.pdf,.csv&quot;.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Key</th>
     * <th>Matching method</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>path</td>
     * <td>Matches any directory level where the object resides. Use directory names or relative paths without leading or trailing slashes.</td>
     * <td>&quot;reports,finance/daily&quot;</td>
     * </tr>
     * <tr>
     * <td>prefix</td>
     * <td>Matches the file name prefix after the directory is removed.</td>
     * <td>&quot;invoice-,report-&quot;</td>
     * </tr>
     * <tr>
     * <td>fileType</td>
     * <td>Matches the file name suffix. Use suffixes with a period to limit the file extensions.</td>
     * <td>&quot;.pdf,.csv&quot;</td>
     * </tr>
     * </tbody></table>
     * <p>For example, scan PDF and CSV files in the reports directory, exclude the reports/archive directory and its subdirectories, sample 1/100 of the files, and read up to the third level.</p>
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
