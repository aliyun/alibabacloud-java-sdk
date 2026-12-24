// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListTasksResponseBody extends TeaModel {
    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The OSS identification tasks on the current page.</p>
     */
    @NameInMap("Items")
    public java.util.List<SddpListTasksResponseBodyItems> items;

    /**
     * <p>The number of entries returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static SddpListTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpListTasksResponseBody self = new SddpListTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpListTasksResponseBody setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public SddpListTasksResponseBody setItems(java.util.List<SddpListTasksResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<SddpListTasksResponseBodyItems> getItems() {
        return this.items;
    }

    public SddpListTasksResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public SddpListTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SddpListTasksResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class SddpListTasksResponseBodyItems extends TeaModel {
        /**
         * <p>The time when the task was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797552000000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The ID of the identification task.</p>
         * 
         * <strong>example:</strong>
         * <p>452801</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Indicates whether incremental scan is enabled for the task. A value of true indicates that incremental scan is enabled, and a value of false indicates that it is disabled.</p>
         */
        @NameInMap("IncrementScan")
        public Boolean incrementScan;

        /**
         * <p>The ID of the data asset instance. This operation returns the name of the bucket associated with the task.</p>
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
         * <p>The end time of the last run, which corresponds to LastEndTime. The value is a UNIX timestamp in milliseconds. This parameter is empty if the end time is not recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>1797555600000</p>
         */
        @NameInMap("LastFinishTime")
        public Long lastFinishTime;

        /**
         * <p>The start time of the last run. The value is a UNIX timestamp in milliseconds. This parameter is empty if no run records are available.</p>
         * 
         * <strong>example:</strong>
         * <p>1797552000000</p>
         */
        @NameInMap("LastStartTime")
        public Long lastStartTime;

        /**
         * <p>The name of the identification task. The task name is the bucket name.</p>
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
         * <p>The scheduling status of the identification task. Valid values: <code>1</code> (Enabled, which allows periodic scheduling) and <code>2</code> (Paused, during which no subsequent periodic tasks are generated). You can call the SddpUpdateTaskStatus operation to modify the status.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The saved scan scope, returned as a JSON object string. After parsing, type is an integer. A value of <code>0</code> indicates the entire bucket, and <code>1</code> indicates filtering by condition. bucketList is a string array. include and exclude are optional objects that contain the string keys path, prefix, and fileType. sampleRate and depth are optional integers. instantlyScan and incrementScan are booleans that record the immediate scan and incremental scan settings saved when the task is created or updated. For complete rules, see UnStructIdentifyRange in SddpCreateTask.</p>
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

        public static SddpListTasksResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            SddpListTasksResponseBodyItems self = new SddpListTasksResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public SddpListTasksResponseBodyItems setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public SddpListTasksResponseBodyItems setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public SddpListTasksResponseBodyItems setIncrementScan(Boolean incrementScan) {
            this.incrementScan = incrementScan;
            return this;
        }
        public Boolean getIncrementScan() {
            return this.incrementScan;
        }

        public SddpListTasksResponseBodyItems setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public SddpListTasksResponseBodyItems setInstantlyScan(Boolean instantlyScan) {
            this.instantlyScan = instantlyScan;
            return this;
        }
        public Boolean getInstantlyScan() {
            return this.instantlyScan;
        }

        public SddpListTasksResponseBodyItems setLastEndTime(Long lastEndTime) {
            this.lastEndTime = lastEndTime;
            return this;
        }
        public Long getLastEndTime() {
            return this.lastEndTime;
        }

        public SddpListTasksResponseBodyItems setLastFinishTime(Long lastFinishTime) {
            this.lastFinishTime = lastFinishTime;
            return this;
        }
        public Long getLastFinishTime() {
            return this.lastFinishTime;
        }

        public SddpListTasksResponseBodyItems setLastStartTime(Long lastStartTime) {
            this.lastStartTime = lastStartTime;
            return this;
        }
        public Long getLastStartTime() {
            return this.lastStartTime;
        }

        public SddpListTasksResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SddpListTasksResponseBodyItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public SddpListTasksResponseBodyItems setScanPeriodConfig(String scanPeriodConfig) {
            this.scanPeriodConfig = scanPeriodConfig;
            return this;
        }
        public String getScanPeriodConfig() {
            return this.scanPeriodConfig;
        }

        public SddpListTasksResponseBodyItems setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public SddpListTasksResponseBodyItems setUnStructIdentifyRange(String unStructIdentifyRange) {
            this.unStructIdentifyRange = unStructIdentifyRange;
            return this;
        }
        public String getUnStructIdentifyRange() {
            return this.unStructIdentifyRange;
        }

    }

}
