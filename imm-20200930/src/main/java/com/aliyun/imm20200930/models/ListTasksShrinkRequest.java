// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class ListTasksShrinkRequest extends TeaModel {
    /**
     * <p>The time range for the task end time. You can use this parameter to filter tasks that ended within a specific time period.</p>
     */
    @NameInMap("EndTimeRange")
    public String endTimeRangeShrink;

    /**
     * <p>The maximum number of tasks to return. Valid values: 1 to 100. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxResults")
    public Long maxResults;

    /**
     * <p>The pagination token.</p>
     * <p>If the total number of files exceeds the specified MaxResults value, this token is used for pagination. The list of file information is returned in lexicographical order starting from the NextToken.</p>
     * <blockquote>
     * <p>Leave this parameter empty when you call this operation for the first time in a query.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>MTIzNDU2Nzg6aW1tdGVzdDpleGFtcGxlYnVja2V0OmRhdGFzZXQwMDE6b3NzOi8vZXhhbXBsZWJ1Y2tldC9zYW1wbGVvYmplY3QxLmpwZw==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li><p>asc (default): ascending order</p>
     * </li>
     * <li><p>desc: descending order</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>asc</p>
     */
    @NameInMap("Order")
    public String order;

    /**
     * <p>The name of the project. For more information about how to obtain the project name, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>Specifies whether to return the initial request parameters used to create the task. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("RequestDefinition")
    public Boolean requestDefinition;

    /**
     * <p>The sorting rules for the returned node information list. Valid values:</p>
     * <ul>
     * <li><p>TaskId (default): the node ID.</p>
     * </li>
     * <li><p>StartTime: the node start time.</p>
     * </li>
     * <li><p>EndTime: the node end time.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>TaskId</p>
     */
    @NameInMap("Sort")
    public String sort;

    /**
     * <p>The time range for the task start time. You can use this parameter to filter tasks that started within a specific time period.</p>
     */
    @NameInMap("StartTimeRange")
    public String startTimeRangeShrink;

    /**
     * <p>The running status of the task. Valid values:</p>
     * <ul>
     * <li><p>Running: The task is running.</p>
     * </li>
     * <li><p>Succeeded: The task execution succeeded.</p>
     * </li>
     * <li><p>Failed: The task execution failed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Succeeded</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The custom task tag. If you specified the Tag parameter when creating a task, you can use this parameter to search for the task.</p>
     * 
     * <strong>example:</strong>
     * <p>test=val1</p>
     */
    @NameInMap("TagSelector")
    public String tagSelector;

    /**
     * <p>The list of task types to query.</p>
     */
    @NameInMap("TaskTypes")
    public String taskTypesShrink;

    public static ListTasksShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTasksShrinkRequest self = new ListTasksShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListTasksShrinkRequest setEndTimeRangeShrink(String endTimeRangeShrink) {
        this.endTimeRangeShrink = endTimeRangeShrink;
        return this;
    }
    public String getEndTimeRangeShrink() {
        return this.endTimeRangeShrink;
    }

    public ListTasksShrinkRequest setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public ListTasksShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTasksShrinkRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public ListTasksShrinkRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public ListTasksShrinkRequest setRequestDefinition(Boolean requestDefinition) {
        this.requestDefinition = requestDefinition;
        return this;
    }
    public Boolean getRequestDefinition() {
        return this.requestDefinition;
    }

    public ListTasksShrinkRequest setSort(String sort) {
        this.sort = sort;
        return this;
    }
    public String getSort() {
        return this.sort;
    }

    public ListTasksShrinkRequest setStartTimeRangeShrink(String startTimeRangeShrink) {
        this.startTimeRangeShrink = startTimeRangeShrink;
        return this;
    }
    public String getStartTimeRangeShrink() {
        return this.startTimeRangeShrink;
    }

    public ListTasksShrinkRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListTasksShrinkRequest setTagSelector(String tagSelector) {
        this.tagSelector = tagSelector;
        return this;
    }
    public String getTagSelector() {
        return this.tagSelector;
    }

    public ListTasksShrinkRequest setTaskTypesShrink(String taskTypesShrink) {
        this.taskTypesShrink = taskTypesShrink;
        return this;
    }
    public String getTaskTypesShrink() {
        return this.taskTypesShrink;
    }

}
