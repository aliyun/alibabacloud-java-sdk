// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventMetaCacheAllKeysRequest extends TeaModel {
    /**
     * <p>The keyword used to filter cache keys by name. You can specify a partial key name.</p>
     * 
     * <strong>example:</strong>
     * <p>_cms_rule</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The maximum number of cache keys to return for each type. Default value: 100. If you specify a value greater than 200, the value is treated as 200.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. This operation ignores the specified token. You can omit this parameter when you call the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The workspace identity. If specified, cache keys are filtered exactly by this identity. If omitted, a conditional query is performed based on other conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-cn-hangzhou-278432</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListEventMetaCacheAllKeysRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEventMetaCacheAllKeysRequest self = new ListEventMetaCacheAllKeysRequest();
        return TeaModel.build(map, self);
    }

    public ListEventMetaCacheAllKeysRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListEventMetaCacheAllKeysRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEventMetaCacheAllKeysRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEventMetaCacheAllKeysRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
