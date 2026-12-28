// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListSiteMonitorsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of entries returned on a single page for this query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token used to query the next page. Pass this value as is to the nextToken parameter in the next request.</p>
     * 
     * <strong>example:</strong>
     * <p>AQIDBAUGBwgJCgsMDQ4PEA</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The page number in the paginated results, returned as a string. When filtering by resource group or resource tag, 1 is returned. To continue querying, use nextToken.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public String pageNumber;

    /**
     * <p>The unique identifier of the request, which can be used to query call records and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>F2691B24-5D17-4F88-9D37-7BA39E621F54</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of site monitoring tasks returned by this query.</p>
     */
    @NameInMap("siteMonitors")
    public java.util.List<ListSiteMonitorsResponseBodySiteMonitors> siteMonitors;

    /**
     * <p>The total number of tasks that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListSiteMonitorsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSiteMonitorsResponseBody self = new ListSiteMonitorsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSiteMonitorsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSiteMonitorsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSiteMonitorsResponseBody setPageNumber(String pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public String getPageNumber() {
        return this.pageNumber;
    }

    public ListSiteMonitorsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSiteMonitorsResponseBody setSiteMonitors(java.util.List<ListSiteMonitorsResponseBodySiteMonitors> siteMonitors) {
        this.siteMonitors = siteMonitors;
        return this;
    }
    public java.util.List<ListSiteMonitorsResponseBodySiteMonitors> getSiteMonitors() {
        return this.siteMonitors;
    }

    public ListSiteMonitorsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListSiteMonitorsResponseBodySiteMonitorsTags extends TeaModel {
        /**
         * <p>The key of the resource tag.</p>
         * 
         * <strong>example:</strong>
         * <p>team</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The value of the resource tag, paired with the key of the same tag.</p>
         * 
         * <strong>example:</strong>
         * <p>a</p>
         */
        @NameInMap("value")
        public String value;

        public static ListSiteMonitorsResponseBodySiteMonitorsTags build(java.util.Map<String, ?> map) throws Exception {
            ListSiteMonitorsResponseBodySiteMonitorsTags self = new ListSiteMonitorsResponseBodySiteMonitorsTags();
            return TeaModel.build(map, self);
        }

        public ListSiteMonitorsResponseBodySiteMonitorsTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListSiteMonitorsResponseBodySiteMonitorsTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListSiteMonitorsResponseBodySiteMonitors extends TeaModel {
        /**
         * <p>The address of the monitored object for the node. The address format varies depending on the probe task type.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/health">https://example.com/health</a></p>
         */
        @NameInMap("address")
        public String address;

        /**
         * <p>The type of the detection point group that executes the probe. A value of PC indicates a PC detection point group.</p>
         * 
         * <strong>example:</strong>
         * <p>PC</p>
         */
        @NameInMap("agentGroup")
        public String agentGroup;

        /**
         * <p>The time when the site monitoring task was created, returned as a datetime string.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-15 09:30:00</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The interval for scheduled probing. The interval is measured in minutes for minute-level tasks and in milliseconds for millisecond-level tasks. A value of 0 indicates a one-time probe.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("interval")
        public Integer interval;

        /**
         * <p>The probe task configuration, returned as a JSON string. The configuration content varies depending on the task type. For example, HTTP probes can include the request method and timeout period.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;diagnosis_ping&quot;:false,&quot;http_method&quot;:&quot;get&quot;,&quot;ip_network&quot;:&quot;v4&quot;,&quot;diagnosis_mtr&quot;:false,&quot;assertions&quot;:[{&quot;type&quot;:&quot;response_time&quot;,&quot;operator&quot;:&quot;lessThan&quot;,&quot;target&quot;:5000}],&quot;time_out&quot;:60000}</p>
         */
        @NameInMap("option")
        public String option;

        /**
         * <p>The region of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-aek2example1234</p>
         */
        @NameInMap("resourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The resource tags.</p>
         */
        @NameInMap("tags")
        public java.util.List<ListSiteMonitorsResponseBodySiteMonitorsTags> tags;

        /**
         * <p>The ID of the site monitoring task, which can be used as a filter value for the taskId request parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>b6e69c04-8034-4cec-8c57-74dbf437f045</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The name of the site monitoring task.</p>
         * 
         * <strong>example:</strong>
         * <p>health-check</p>
         */
        @NameInMap("taskName")
        public String taskName;

        /**
         * <p>The running status of the site monitoring task. A value of 1 indicates that the task is running.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("taskState")
        public Integer taskState;

        /**
         * <p>The probe type of the site monitoring task, such as HTTP, PING, or DNS.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        @NameInMap("taskType")
        public String taskType;

        /**
         * <p>The time when the site monitoring task record was updated, returned as a datetime string.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-16 10:45:00</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        public static ListSiteMonitorsResponseBodySiteMonitors build(java.util.Map<String, ?> map) throws Exception {
            ListSiteMonitorsResponseBodySiteMonitors self = new ListSiteMonitorsResponseBodySiteMonitors();
            return TeaModel.build(map, self);
        }

        public ListSiteMonitorsResponseBodySiteMonitors setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setAgentGroup(String agentGroup) {
            this.agentGroup = agentGroup;
            return this;
        }
        public String getAgentGroup() {
            return this.agentGroup;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setInterval(Integer interval) {
            this.interval = interval;
            return this;
        }
        public Integer getInterval() {
            return this.interval;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setOption(String option) {
            this.option = option;
            return this;
        }
        public String getOption() {
            return this.option;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setTags(java.util.List<ListSiteMonitorsResponseBodySiteMonitorsTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<ListSiteMonitorsResponseBodySiteMonitorsTags> getTags() {
            return this.tags;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setTaskState(Integer taskState) {
            this.taskState = taskState;
            return this;
        }
        public Integer getTaskState() {
            return this.taskState;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setTaskType(String taskType) {
            this.taskType = taskType;
            return this;
        }
        public String getTaskType() {
            return this.taskType;
        }

        public ListSiteMonitorsResponseBodySiteMonitors setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
