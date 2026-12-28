// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpModifyTaskRequest extends TeaModel {
    /**
     * <p>The name of the OSS bucket.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-archive</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The ID of the region where the bucket resides. Specify this region when you call the operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The new scan concurrency. The value must be a positive integer. If omitted, the existing configuration is used.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("Concurrency")
    public Integer concurrency;

    /**
     * <p>The ID of the identification task. The value must match the task in the specified region and bucket.</p>
     * 
     * <strong>example:</strong>
     * <p>452801</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>Specifies whether to scan based on the incremental window. Set this parameter to true if the periodic task only needs to check newly added or modified objects within the window. Set this parameter to false or omit it to scan the configured scope in each cycle. The sampling rate and directory depth still take effect based on UnStructIdentifyRange.</p>
     */
    @NameInMap("IncrementScan")
    public Boolean incrementScan;

    /**
     * <p>Specifies whether to start the first scan as soon as possible. Set this parameter to true when you enable identification for the first time and want to obtain results as soon as possible. Set this parameter to false or omit it to start the scan at the scheduled time.</p>
     */
    @NameInMap("InstantlyScan")
    public Boolean instantlyScan;

    /**
     * <p>The language of the localizable text in the response. Common values include zh_cn for Simplified Chinese and en_us for English.</p>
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
     * <td><code>intervalType</code></td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>The scheduling cycle. Valid values: <code>EveryDay</code>, <code>EveryWeek</code>, and <code>EveryMonth</code>.</td>
     * </tr>
     * <tr>
     * <td><code>runHour</code></td>
     * <td>integer</td>
     * <td>Yes</td>
     * <td>The hour for the scheduled run, from 0 to 23.</td>
     * </tr>
     * <tr>
     * <td><code>runMinute</code></td>
     * <td>integer</td>
     * <td>Yes</td>
     * <td>The minute for the scheduled run, from 0 to 59.</td>
     * </tr>
     * <tr>
     * <td><code>intervalDate</code></td>
     * <td>string</td>
     * <td>Required for weekly or monthly schedules</td>
     * <td>The day within the cycle. Enter a numeric string, such as <code>&quot;1&quot;</code>. This parameter can be omitted for daily schedules.</td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><code>EveryDay</code>: Schedules the task at the specified time every day. This is suitable for buckets with high-frequency updates. <code>intervalDate</code> can be omitted.</li>
     * <li><code>EveryWeek</code>: Schedules the task on the selected days of the week. This is suitable for weekly aggregated objects. <code>intervalDate</code> ranges from 1 to 7, which correspond to Monday to Sunday.</li>
     * <li><code>EveryMonth</code>: Schedules the task on the selected days of the month. This is suitable for monthly archiving. <code>intervalDate</code> ranges from 1 to 28.</li>
     * </ul>
     * <p>For example, schedule the task at 02:00 every Monday.</p>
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
     * <p>The scan scope. Pass a serialized JSON object string when you call the operation. For <code>bucketList</code>, specify only the bucket defined by <code>BucketName</code>.</p>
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
     * <td><code>0</code>: Scans the entire bucket. This is suitable for unified identification by bucket. <code>1</code>: Selects objects based on <code>include</code> and <code>exclude</code>. This is suitable for limiting business directories or excluding archive directories.</td>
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
     * <td>Optional when <code>type</code> is set to <code>1</code>. Retains only objects that meet the configured inclusion conditions. If omitted, the inclusion scope is not limited.</td>
     * </tr>
     * <tr>
     * <td><code>exclude</code></td>
     * <td>object</td>
     * <td>No</td>
     * <td>Optional when <code>type</code> is set to <code>1</code>. Excludes objects that match any configured exclusion conditions. If omitted, no objects are excluded.</td>
     * </tr>
     * <tr>
     * <td><code>sampleRate</code></td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The denominator of the sampling rate. Valid values: <code>10</code>, <code>100</code>, <code>1000</code>, and <code>10000</code>, which correspond to sampling rates of 1/10, 1/100, 1/1000, and 1/10000. If omitted, a full scan is performed.</td>
     * </tr>
     * <tr>
     * <td><code>depth</code></td>
     * <td>integer</td>
     * <td>No</td>
     * <td>The maximum scan depth, ranging from 1 to 10. The depth of root-level objects is 1, and the depth of <code>reports/a.pdf</code> is 2. If omitted, all levels are scanned.</td>
     * </tr>
     * </tbody></table>
     * <p><code>include</code> and <code>exclude</code> use the same filtering structure. The following three keys are optional strings. Separate multiple values with commas, such as <code>&quot;.pdf,.csv&quot;</code>.</p>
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
     * <td>Matches any directory level where the object resides. Use directory names or relative paths without leading or trailing slashes.</td>
     * <td><code>&quot;reports,finance/daily&quot;</code></td>
     * </tr>
     * <tr>
     * <td><code>prefix</code></td>
     * <td>Matches the file name prefix after the directory is removed.</td>
     * <td><code>&quot;invoice-,report-&quot;</code></td>
     * </tr>
     * <tr>
     * <td><code>fileType</code></td>
     * <td>Matches the file name suffix. Use a suffix with a period to limit the file extension.</td>
     * <td><code>&quot;.pdf,.csv&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <p>For example, scan PDF and CSV files in the reports directory, exclude the reports/archive directory and its subdirectories, sample 1/100 of the files, and read up to the third level.</p>
     * <pre><code class="language-json">{
     *   &quot;type&quot;: 1,
     *   &quot;bucketList&quot;: [
     *     &quot;example-archive&quot;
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
     * <p>{&quot;type&quot;:0,&quot;bucketList&quot;:[&quot;example-archive&quot;]}</p>
     */
    @NameInMap("UnStructIdentifyRange")
    public String unStructIdentifyRange;

    public static SddpModifyTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        SddpModifyTaskRequest self = new SddpModifyTaskRequest();
        return TeaModel.build(map, self);
    }

    public SddpModifyTaskRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public SddpModifyTaskRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public SddpModifyTaskRequest setConcurrency(Integer concurrency) {
        this.concurrency = concurrency;
        return this;
    }
    public Integer getConcurrency() {
        return this.concurrency;
    }

    public SddpModifyTaskRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public SddpModifyTaskRequest setIncrementScan(Boolean incrementScan) {
        this.incrementScan = incrementScan;
        return this;
    }
    public Boolean getIncrementScan() {
        return this.incrementScan;
    }

    public SddpModifyTaskRequest setInstantlyScan(Boolean instantlyScan) {
        this.instantlyScan = instantlyScan;
        return this;
    }
    public Boolean getInstantlyScan() {
        return this.instantlyScan;
    }

    public SddpModifyTaskRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SddpModifyTaskRequest setScanPeriodConfig(String scanPeriodConfig) {
        this.scanPeriodConfig = scanPeriodConfig;
        return this;
    }
    public String getScanPeriodConfig() {
        return this.scanPeriodConfig;
    }

    public SddpModifyTaskRequest setUnStructIdentifyRange(String unStructIdentifyRange) {
        this.unStructIdentifyRange = unStructIdentifyRange;
        return this;
    }
    public String getUnStructIdentifyRange() {
        return this.unStructIdentifyRange;
    }

}
