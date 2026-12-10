// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListFeatureTestingReferencesShrinkRequest extends TeaModel {
    /**
     * <p>功能目录中的真实功能 UUID。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("FeatureId")
    public String featureId;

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
     * <p>task_scope 读取已确认任务，execution 读取已持久化执行范围中的引用。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ReferenceType")
    public String referenceType;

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

    public static ListFeatureTestingReferencesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListFeatureTestingReferencesShrinkRequest self = new ListFeatureTestingReferencesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListFeatureTestingReferencesShrinkRequest setFeatureId(String featureId) {
        this.featureId = featureId;
        return this;
    }
    public String getFeatureId() {
        return this.featureId;
    }

    public ListFeatureTestingReferencesShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListFeatureTestingReferencesShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListFeatureTestingReferencesShrinkRequest setReferenceType(String referenceType) {
        this.referenceType = referenceType;
        return this;
    }
    public String getReferenceType() {
        return this.referenceType;
    }

    public ListFeatureTestingReferencesShrinkRequest setTestObjectRefShrink(String testObjectRefShrink) {
        this.testObjectRefShrink = testObjectRefShrink;
        return this;
    }
    public String getTestObjectRefShrink() {
        return this.testObjectRefShrink;
    }

    public ListFeatureTestingReferencesShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
