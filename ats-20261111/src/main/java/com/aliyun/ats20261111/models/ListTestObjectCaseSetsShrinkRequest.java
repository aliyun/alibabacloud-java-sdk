// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectCaseSetsShrinkRequest extends TeaModel {
    /**
     * <p>本页最多返回的条数，默认 20。</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>同一 Action 和筛选条件下上一页返回的游标。</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>ListTestObjects 或 GetTestObject 返回的 current_object 引用。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TestObjectRef")
    public String testObjectRefShrink;

    /**
     * <p>已授权工作空间 UUID。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListTestObjectCaseSetsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectCaseSetsShrinkRequest self = new ListTestObjectCaseSetsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListTestObjectCaseSetsShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListTestObjectCaseSetsShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTestObjectCaseSetsShrinkRequest setTestObjectRefShrink(String testObjectRefShrink) {
        this.testObjectRefShrink = testObjectRefShrink;
        return this;
    }
    public String getTestObjectRefShrink() {
        return this.testObjectRefShrink;
    }

    public ListTestObjectCaseSetsShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
