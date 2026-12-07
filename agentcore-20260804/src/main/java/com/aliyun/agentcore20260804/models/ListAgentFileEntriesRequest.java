// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListAgentFileEntriesRequest extends TeaModel {
    /**
     * <p>The path of the parent directory in the selected file space. The root directory is /, and subdirectories end with /. If omitted, items are listed from the root directory.</p>
     * 
     * <strong>example:</strong>
     * <p>/data/</p>
     */
    @NameInMap("directory")
    public String directory;

    /**
     * <p>Filters the current directory by item name. If omitted, all direct children are listed.</p>
     * 
     * <strong>example:</strong>
     * <p>notes</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The item type. Valid values:</p>
     * <ul>
     * <li>FILE: File.</li>
     * <li>DIRECTORY: Directory.
     * If omitted, both files and directories are listed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FILE</p>
     */
    @NameInMap("kind")
    public String kind;

    /**
     * <p>The maximum number of items to return in a single request. If omitted or set to 0, the value defaults to 20. If the value exceeds 100, it is capped at 100. Negative values are invalid.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Omit this parameter for the first request. For subsequent requests, pass the token exactly as returned. The directory, keyword, and type must remain consistent.</p>
     * 
     * <strong>example:</strong>
     * <p>page-token-02</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected. The pagination token applies only to the original space.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    /**
     * <p>The number of matched items to skip. Default value: 0. If a token is specified, items are skipped starting from the position of the token.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("skip")
    public Integer skip;

    public static ListAgentFileEntriesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAgentFileEntriesRequest self = new ListAgentFileEntriesRequest();
        return TeaModel.build(map, self);
    }

    public ListAgentFileEntriesRequest setDirectory(String directory) {
        this.directory = directory;
        return this;
    }
    public String getDirectory() {
        return this.directory;
    }

    public ListAgentFileEntriesRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListAgentFileEntriesRequest setKind(String kind) {
        this.kind = kind;
        return this;
    }
    public String getKind() {
        return this.kind;
    }

    public ListAgentFileEntriesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAgentFileEntriesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAgentFileEntriesRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public ListAgentFileEntriesRequest setSkip(Integer skip) {
        this.skip = skip;
        return this;
    }
    public Integer getSkip() {
        return this.skip;
    }

}
