// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListWorkspaceFilesRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return on a single page. Valid values: a positive integer. Default value: 20. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public String maxResults;

    /**
     * <p>The pagination cursor. Do not specify this parameter for the first query. For subsequent queries, pass the nextToken value returned in the response of the previous page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJjdXJzb3IiOiJleGFtcGxlIn0=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Filters files by the relative path prefix in the workspace. If you do not specify this parameter, files in all paths are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>output/</p>
     */
    @NameInMap("prefix")
    public String prefix;

    /**
     * <p>Filters files by category. Valid values: source (uploaded input files) and artifact (generated artifact files). If you do not specify this parameter, all files are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>artifact</p>
     */
    @NameInMap("type")
    public String type;

    public static ListWorkspaceFilesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceFilesRequest self = new ListWorkspaceFilesRequest();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceFilesRequest setMaxResults(String maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public String getMaxResults() {
        return this.maxResults;
    }

    public ListWorkspaceFilesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListWorkspaceFilesRequest setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }
    public String getPrefix() {
        return this.prefix;
    }

    public ListWorkspaceFilesRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
