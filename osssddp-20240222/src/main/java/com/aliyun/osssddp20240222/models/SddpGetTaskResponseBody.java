// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetTaskResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request. You can use the ID to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The task details, including the scheduling configuration, scan scope, enabling status, and run time.</p>
     */
    @NameInMap("TaskDetail")
    public SddpGetTaskResponseBodyTaskDetail taskDetail;

    public static SddpGetTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpGetTaskResponseBody self = new SddpGetTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpGetTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SddpGetTaskResponseBody setTaskDetail(SddpGetTaskResponseBodyTaskDetail taskDetail) {
        this.taskDetail = taskDetail;
        return this;
    }
    public SddpGetTaskResponseBodyTaskDetail getTaskDetail() {
        return this.taskDetail;
    }

    public static class SddpGetTaskResponseBodyTaskDetail extends TeaModel {
        /**
         * <p>The number of concurrent scans configured for the task.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("Concurrency")
        public Integer concurrency;

        /**
         * <p>The time when the task was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797552000000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The ID of the recognition task.</p>
         * 
         * <strong>example:</strong>
         * <p>452801</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Specifies whether incremental scanning is enabled for the task. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         */
        @NameInMap("IncrementScan")
        public Boolean incrementScan;

        /**
         * <p>The ID of the data asset instance. This operation returns the name of the bucket that corresponds to the task.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The saved immediate scan option. A value of true indicates that immediate scheduling is required when the configuration is saved.</p>
         */
        @NameInMap("InstantlyScan")
        public Boolean instantlyScan;

        /**
         * <p>The end time of the last run. The value is a UNIX timestamp in milliseconds. This parameter is empty if the end time is not recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>1797555600000</p>
         */
        @NameInMap("LastEndTime")
        public Long lastEndTime;

        /**
         * <p>The completion time of the last run, which corresponds to LastEndTime. The value is a UNIX timestamp in milliseconds. This parameter is empty if the end time is not recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>1797555600000</p>
         */
        @NameInMap("LastFinishTime")
        public Long lastFinishTime;

        /**
         * <p>The start time of the last run. The value is a UNIX timestamp in milliseconds. This parameter is empty if no run records exist.</p>
         * 
         * <strong>example:</strong>
         * <p>1797552000000</p>
         */
        @NameInMap("LastStartTime")
        public Long lastStartTime;

        /**
         * <p>The name of the recognition task, which uses the bucket name.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the OSS region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The saved periodic scheduling configuration, returned as a JSON object string. After parsing, intervalType is a string and can be <code>EveryDay</code> (daily), <code>EveryWeek</code> (weekly), or <code>EveryMonth</code> (monthly). runHour and runMinute are integers. intervalDate is the day value within the period, ranging from 1 to 7 for weekly and 1 to 28 for monthly. For complete rules, see ScanPeriodConfig in SddpCreateTask.</p>
         * <pre><code class="language-json">{
         *   &quot;intervalType&quot;: &quot;EveryWeek&quot;,
         *   &quot;intervalDate&quot;: &quot;1&quot;,
         *   &quot;runHour&quot;: 2,
         *   &quot;runMinute&quot;: 0
         * }
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>{&quot;intervalType&quot;:&quot;EveryDay&quot;,&quot;runHour&quot;:2,&quot;runMinute&quot;:0}</p>
         */
        @NameInMap("ScanPeriodConfig")
        public String scanPeriodConfig;

        /**
         * <p>The scheduling switch of the recognition task. Valid values:</p>
         * <ul>
         * <li><code>1</code>: Enabled. Periodic scheduling is allowed.</li>
         * <li><code>2</code>: Paused. Subsequent periodic tasks are not generated during the pause period.
         * You can modify the value by calling SddpUpdateTaskStatus.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The saved scan scope, returned as a JSON object string. After parsing, type is an integer. Valid values: <code>0</code> (the entire bucket) and <code>1</code> (filtered by conditions). bucketList is a string array. include and exclude are optional objects that contain the string keys path, prefix, and fileType. sampleRate and depth are optional integers. instantlyScan and incrementScan are booleans, which record the immediate scan and incremental scan settings saved when the task is created or updated. For complete rules, see UnStructIdentifyRange in SddpCreateTask.</p>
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
         *   &quot;depth&quot;: 3,
         *   &quot;instantlyScan&quot;: false,
         *   &quot;incrementScan&quot;: true
         * }
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:0,&quot;bucketList&quot;:[&quot;example-archive&quot;]}</p>
         */
        @NameInMap("UnStructIdentifyRange")
        public String unStructIdentifyRange;

        public static SddpGetTaskResponseBodyTaskDetail build(java.util.Map<String, ?> map) throws Exception {
            SddpGetTaskResponseBodyTaskDetail self = new SddpGetTaskResponseBodyTaskDetail();
            return TeaModel.build(map, self);
        }

        public SddpGetTaskResponseBodyTaskDetail setConcurrency(Integer concurrency) {
            this.concurrency = concurrency;
            return this;
        }
        public Integer getConcurrency() {
            return this.concurrency;
        }

        public SddpGetTaskResponseBodyTaskDetail setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public SddpGetTaskResponseBodyTaskDetail setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public SddpGetTaskResponseBodyTaskDetail setIncrementScan(Boolean incrementScan) {
            this.incrementScan = incrementScan;
            return this;
        }
        public Boolean getIncrementScan() {
            return this.incrementScan;
        }

        public SddpGetTaskResponseBodyTaskDetail setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public SddpGetTaskResponseBodyTaskDetail setInstantlyScan(Boolean instantlyScan) {
            this.instantlyScan = instantlyScan;
            return this;
        }
        public Boolean getInstantlyScan() {
            return this.instantlyScan;
        }

        public SddpGetTaskResponseBodyTaskDetail setLastEndTime(Long lastEndTime) {
            this.lastEndTime = lastEndTime;
            return this;
        }
        public Long getLastEndTime() {
            return this.lastEndTime;
        }

        public SddpGetTaskResponseBodyTaskDetail setLastFinishTime(Long lastFinishTime) {
            this.lastFinishTime = lastFinishTime;
            return this;
        }
        public Long getLastFinishTime() {
            return this.lastFinishTime;
        }

        public SddpGetTaskResponseBodyTaskDetail setLastStartTime(Long lastStartTime) {
            this.lastStartTime = lastStartTime;
            return this;
        }
        public Long getLastStartTime() {
            return this.lastStartTime;
        }

        public SddpGetTaskResponseBodyTaskDetail setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SddpGetTaskResponseBodyTaskDetail setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public SddpGetTaskResponseBodyTaskDetail setScanPeriodConfig(String scanPeriodConfig) {
            this.scanPeriodConfig = scanPeriodConfig;
            return this;
        }
        public String getScanPeriodConfig() {
            return this.scanPeriodConfig;
        }

        public SddpGetTaskResponseBodyTaskDetail setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public SddpGetTaskResponseBodyTaskDetail setUnStructIdentifyRange(String unStructIdentifyRange) {
            this.unStructIdentifyRange = unStructIdentifyRange;
            return this;
        }
        public String getUnStructIdentifyRange() {
            return this.unStructIdentifyRange;
        }

    }

}
