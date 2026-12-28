// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListSiteMonitorsRequest extends TeaModel {
    /**
     * <p>The maximum number of tasks to return on a single page. If this parameter is omitted or set to 0, the value 10 is used. If the value exceeds 200, the value 200 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Omit this parameter for the first query. To query subsequent pages, keep the filter conditions and page size unchanged, and pass the nextToken value returned in the previous response as is.</p>
     * 
     * <strong>example:</strong>
     * <p>AQIDBAUGBwgJCgsMDQ4PEA</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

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
    public java.util.List<ListSiteMonitorsRequestTags> tags;

    /**
     * <p>The ID of the site monitoring task used for filtering. You can use the value from siteMonitors[].taskId in the response. Resource pagination supports only one task ID at a time.</p>
     * 
     * <strong>example:</strong>
     * <p>b6e69c04-8034-4cec-8c57-74dbf437f045</p>
     */
    @NameInMap("taskId")
    public String taskId;

    /**
     * <p>The JSON object string used to filter tasks by label. The keys of the object are label names, and the values are label values.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;workspace&quot;:&quot;demo&quot;}</p>
     */
    @NameInMap("taskLabels")
    public String taskLabels;

    /**
     * <p>Filters tasks by running status. A value of 1 indicates that the task is running.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("taskState")
    public Integer taskState;

    /**
     * <p>The type of the probe task used for filtering, such as HTTP, PING, or DNS.</p>
     * 
     * <strong>example:</strong>
     * <p>HTTP</p>
     */
    @NameInMap("taskType")
    public String taskType;

    public static ListSiteMonitorsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSiteMonitorsRequest self = new ListSiteMonitorsRequest();
        return TeaModel.build(map, self);
    }

    public ListSiteMonitorsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSiteMonitorsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSiteMonitorsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ListSiteMonitorsRequest setTags(java.util.List<ListSiteMonitorsRequestTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<ListSiteMonitorsRequestTags> getTags() {
        return this.tags;
    }

    public ListSiteMonitorsRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public ListSiteMonitorsRequest setTaskLabels(String taskLabels) {
        this.taskLabels = taskLabels;
        return this;
    }
    public String getTaskLabels() {
        return this.taskLabels;
    }

    public ListSiteMonitorsRequest setTaskState(Integer taskState) {
        this.taskState = taskState;
        return this;
    }
    public Integer getTaskState() {
        return this.taskState;
    }

    public ListSiteMonitorsRequest setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

    public static class ListSiteMonitorsRequestTags extends TeaModel {
        /**
         * <p>The key of the resource tag used for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>team</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The value of the resource tag used for filtering, paired with the key of the same tag.</p>
         * 
         * <strong>example:</strong>
         * <p>a</p>
         */
        @NameInMap("value")
        public String value;

        public static ListSiteMonitorsRequestTags build(java.util.Map<String, ?> map) throws Exception {
            ListSiteMonitorsRequestTags self = new ListSiteMonitorsRequestTags();
            return TeaModel.build(map, self);
        }

        public ListSiteMonitorsRequestTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListSiteMonitorsRequestTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
