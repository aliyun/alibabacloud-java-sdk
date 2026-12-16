// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListMcpServersShrinkRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return for this request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Do not specify this parameter for the first query. For subsequent queries, specify the NextToken returned in the previous response to retrieve the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The search keyword for fuzzy matching by MCP server name.</p>
     * 
     * <strong>example:</strong>
     * <p>mcp</p>
     */
    @NameInMap("Q")
    public String q;

    /**
     * <p>The visibility levels used to filter results. You can specify multiple values.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;TENANT&quot;]</p>
     */
    @NameInMap("Visibility")
    public String visibilityShrink;

    public static ListMcpServersShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMcpServersShrinkRequest self = new ListMcpServersShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListMcpServersShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMcpServersShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListMcpServersShrinkRequest setQ(String q) {
        this.q = q;
        return this;
    }
    public String getQ() {
        return this.q;
    }

    public ListMcpServersShrinkRequest setVisibilityShrink(String visibilityShrink) {
        this.visibilityShrink = visibilityShrink;
        return this;
    }
    public String getVisibilityShrink() {
        return this.visibilityShrink;
    }

}
