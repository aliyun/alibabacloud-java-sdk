// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListKnowledgeFilesRequest extends TeaModel {
    /**
     * <p>目录路径</p>
     * 
     * <strong>example:</strong>
     * <p>regression/login</p>
     */
    @NameInMap("DirectoryPath")
    public String directoryPath;

    /**
     * <p>关键词</p>
     * 
     * <strong>example:</strong>
     * <p>登录</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>领域返回的不透明标识</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>bb8ffd40-5fad-5833-872b-13cd89778b3e</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <p>每页条数</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>服务端生成的分页游标</p>
     * 
     * <strong>example:</strong>
     * <p>eyJwYWdlIjoyfQ</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>UUID 标识</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListKnowledgeFilesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListKnowledgeFilesRequest self = new ListKnowledgeFilesRequest();
        return TeaModel.build(map, self);
    }

    public ListKnowledgeFilesRequest setDirectoryPath(String directoryPath) {
        this.directoryPath = directoryPath;
        return this;
    }
    public String getDirectoryPath() {
        return this.directoryPath;
    }

    public ListKnowledgeFilesRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListKnowledgeFilesRequest setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public ListKnowledgeFilesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListKnowledgeFilesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListKnowledgeFilesRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
