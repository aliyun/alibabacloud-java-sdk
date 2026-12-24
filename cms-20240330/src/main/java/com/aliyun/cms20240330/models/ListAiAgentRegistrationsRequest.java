// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAiAgentRegistrationsRequest extends TeaModel {
    /**
     * <p>The maximum number of registration records to return per page. If you omit this parameter or specify a non-positive number, the default value 20 is used. If you specify a value greater than 100, the value 100 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Omit this parameter for the first query. For subsequent queries, pass the non-empty nextToken value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>c3lzOjIw</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The workspace identifier in the query context.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-0000000000000000-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListAiAgentRegistrationsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAiAgentRegistrationsRequest self = new ListAiAgentRegistrationsRequest();
        return TeaModel.build(map, self);
    }

    public ListAiAgentRegistrationsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAiAgentRegistrationsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAiAgentRegistrationsRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
