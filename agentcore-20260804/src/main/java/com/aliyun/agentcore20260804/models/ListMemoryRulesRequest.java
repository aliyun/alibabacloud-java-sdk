// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListMemoryRulesRequest extends TeaModel {
    /**
     * <p>Specifies whether the rule is enabled.</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The maximum number of records to return per page. Default value: 100. Valid values: 1 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The keyword used for fuzzy filtering by name.</p>
     * 
     * <strong>example:</strong>
     * <p>Preference</p>
     */
    @NameInMap("nameLike")
    public String nameLike;

    /**
     * <p>The token for the next page. Omit this parameter for the first query. To query the next page, use the value returned in the previous response and keep other filter conditions unchanged.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwMH0=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListMemoryRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMemoryRulesRequest self = new ListMemoryRulesRequest();
        return TeaModel.build(map, self);
    }

    public ListMemoryRulesRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public ListMemoryRulesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMemoryRulesRequest setNameLike(String nameLike) {
        this.nameLike = nameLike;
        return this;
    }
    public String getNameLike() {
        return this.nameLike;
    }

    public ListMemoryRulesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
