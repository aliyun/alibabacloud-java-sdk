// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetTestObjectShrinkRequest extends TeaModel {
    /**
     * <p>请求 current_object 所选目标类型的功能覆盖与最近可见终态测试摘要。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeOverviewMetrics")
    public Boolean includeOverviewMetrics;

    /**
     * <p>测试对象引用。可从 ListTestObjects 获取。查询当前对象时使用类型和 ID，引用智能体快照时同时提供版本和摘要。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TestObjectRef")
    public String testObjectRefShrink;

    /**
     * <p>工作空间 ID。使用目标工作空间的标识，可从 ListWorkspaces 的返回结果获取。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetTestObjectShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTestObjectShrinkRequest self = new GetTestObjectShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetTestObjectShrinkRequest setIncludeOverviewMetrics(Boolean includeOverviewMetrics) {
        this.includeOverviewMetrics = includeOverviewMetrics;
        return this;
    }
    public Boolean getIncludeOverviewMetrics() {
        return this.includeOverviewMetrics;
    }

    public GetTestObjectShrinkRequest setTestObjectRefShrink(String testObjectRefShrink) {
        this.testObjectRefShrink = testObjectRefShrink;
        return this;
    }
    public String getTestObjectRefShrink() {
        return this.testObjectRefShrink;
    }

    public GetTestObjectShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
