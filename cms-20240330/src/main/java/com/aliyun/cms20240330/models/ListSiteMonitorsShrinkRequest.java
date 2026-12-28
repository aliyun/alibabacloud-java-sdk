// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListSiteMonitorsShrinkRequest extends TeaModel {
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
    public String tagsShrink;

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

    public static ListSiteMonitorsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSiteMonitorsShrinkRequest self = new ListSiteMonitorsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListSiteMonitorsShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSiteMonitorsShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSiteMonitorsShrinkRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ListSiteMonitorsShrinkRequest setTagsShrink(String tagsShrink) {
        this.tagsShrink = tagsShrink;
        return this;
    }
    public String getTagsShrink() {
        return this.tagsShrink;
    }

    public ListSiteMonitorsShrinkRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public ListSiteMonitorsShrinkRequest setTaskLabels(String taskLabels) {
        this.taskLabels = taskLabels;
        return this;
    }
    public String getTaskLabels() {
        return this.taskLabels;
    }

    public ListSiteMonitorsShrinkRequest setTaskState(Integer taskState) {
        this.taskState = taskState;
        return this;
    }
    public Integer getTaskState() {
        return this.taskState;
    }

    public ListSiteMonitorsShrinkRequest setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

}
