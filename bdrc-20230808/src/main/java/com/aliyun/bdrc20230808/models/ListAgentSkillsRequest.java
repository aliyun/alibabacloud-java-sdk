// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class ListAgentSkillsRequest extends TeaModel {
    /**
     * <p>The page size. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Obtain it from the response of the previous query. Do not specify this parameter for the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>MTA=</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static ListAgentSkillsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAgentSkillsRequest self = new ListAgentSkillsRequest();
        return TeaModel.build(map, self);
    }

    public ListAgentSkillsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAgentSkillsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
