// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectsRequest extends TeaModel {
    /**
     * <p>关键词。</p>
     * 
     * <strong>example:</strong>
     * <p>登录</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>单页最多返回的记录数。</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>分页令牌。继续查询时沿用上一页返回的值，并保持筛选条件一致。</p>
     * 
     * <strong>example:</strong>
     * <p>eyJwYWdlIjoyfQ</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
     * 
     * <strong>example:</strong>
     * <p>web_app</p>
     */
    @NameInMap("ObjectType")
    public String objectType;

    /**
     * <p>测试对象引用类型。current_object 表示当前对象，agent_snapshot 表示指定版本的智能体快照。</p>
     * 
     * <strong>example:</strong>
     * <p>current_object</p>
     */
    @NameInMap("RefType")
    public String refType;

    /**
     * <p>工作空间 ID。使用目标工作空间的标识，可从 ListWorkspaces 的返回结果获取。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListTestObjectsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectsRequest self = new ListTestObjectsRequest();
        return TeaModel.build(map, self);
    }

    public ListTestObjectsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListTestObjectsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListTestObjectsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTestObjectsRequest setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }
    public String getObjectType() {
        return this.objectType;
    }

    public ListTestObjectsRequest setRefType(String refType) {
        this.refType = refType;
        return this;
    }
    public String getRefType() {
        return this.refType;
    }

    public ListTestObjectsRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
