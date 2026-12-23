// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class ListBatchesRequest extends TeaModel {
    /**
     * <p>The maximum number of files to return. Valid values: 0 to 100.
     * If you do not specify this parameter or set it to 0, the default value is 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.
     * If the total number of files exceeds the value of MaxResults, this token is used for pagination. The list of file information is returned in lexicographical order starting from the NextToken value.
     * Leave this parameter empty when you call this operation for the first time.</p>
     * 
     * <strong>example:</strong>
     * <p>MTIzNDU2Nzg6aW1tdGVzdDpleGFtcGxlYnVja2V0OmRhdGFzZXQwMDE6b3NzOi8vZXhhbXBsZWJ1Y2tldC9zYW1wbGVvYmplY3QxLmpwZw==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The sorting order. Valid values:</p>
     * <ul>
     * <li>ASC: Ascending order. Default value.</li>
     * <li>DES: Descending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ASC</p>
     */
    @NameInMap("Order")
    public String order;

    /**
     * <p>The name of the project. For information about how to obtain the project name, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The field used for sorting. Valid values:</p>
     * <ul>
     * <li>CreateTime: Sorts by task creation time.</li>
     * <li>UpdateTime: Sorts by task update time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2020-11-11T06:51:17.5Z</p>
     */
    @NameInMap("Sort")
    public String sort;

    /**
     * <p>The status of the batch task. Valid values:</p>
     * <ul>
     * <li>Ready: The task is ready. A newly created task is in the Ready state.</li>
     * <li>Running: The task is running. This is the normal state of an executing task.</li>
     * <li>Failed: The task failed. An error occurred during task execution and the task cannot be automatically recovered.</li>
     * <li>Suspended: The task is suspended.</li>
     * <li>Succeeded: The task is completed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Succeed</p>
     */
    @NameInMap("State")
    public String state;

    /**
     * <p>The custom task tags. If the Tags parameter is specified when a task is created, you can use this parameter to search for tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>test=val1</p>
     */
    @NameInMap("TagSelector")
    public String tagSelector;

    public static ListBatchesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListBatchesRequest self = new ListBatchesRequest();
        return TeaModel.build(map, self);
    }

    public ListBatchesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListBatchesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListBatchesRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public ListBatchesRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public ListBatchesRequest setSort(String sort) {
        this.sort = sort;
        return this;
    }
    public String getSort() {
        return this.sort;
    }

    public ListBatchesRequest setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public ListBatchesRequest setTagSelector(String tagSelector) {
        this.tagSelector = tagSelector;
        return this;
    }
    public String getTagSelector() {
        return this.tagSelector;
    }

}
