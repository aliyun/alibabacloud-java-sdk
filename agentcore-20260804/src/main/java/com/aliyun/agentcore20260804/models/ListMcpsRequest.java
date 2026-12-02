// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListMcpsRequest extends TeaModel {
    /**
     * <p>Filters the results by custom tag. The value must exactly match the tag.</p>
     * 
     * <strong>example:</strong>
     * <p>Knowledge base</p>
     */
    @NameInMap("customTag")
    public String customTag;

    /**
     * <p>Specifies whether to return the full configuration of the virtual MCP. Default value: false. If this parameter is set to false, only the revision number, status, source, and number of tools are returned. To obtain the full configuration, call GetMcp or explicitly set this parameter to true.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("includeVirtualConfig")
    public Boolean includeVirtualConfig;

    /**
     * <p>The maximum number of entries to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The MCP service name or service ID. This parameter is used in conjunction with SearchType.</p>
     * 
     * <strong>example:</strong>
     * <p>my-mcp-server</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The pagination token for the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>next-page-token</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Filters the results by official usage tag.</p>
     * 
     * <strong>example:</strong>
     * <p>KNOWLEDGE_BASE</p>
     */
    @NameInMap("officialTag")
    public String officialTag;

    /**
     * <p>The name matching mode. This parameter takes effect only when Name is specified. Valid values: accurate (exact match) and blur (fuzzy match). Default value: blur.</p>
     * 
     * <strong>example:</strong>
     * <p>blur</p>
     */
    @NameInMap("searchType")
    public String searchType;

    /**
     * <p>Filters the results by MCP type. If this parameter is not specified, all types are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>VIRTUAL</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>Specifies whether the service is still subject to the official template usage constraints.</p>
     */
    @NameInMap("usageActive")
    public Boolean usageActive;

    public static ListMcpsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMcpsRequest self = new ListMcpsRequest();
        return TeaModel.build(map, self);
    }

    public ListMcpsRequest setCustomTag(String customTag) {
        this.customTag = customTag;
        return this;
    }
    public String getCustomTag() {
        return this.customTag;
    }

    public ListMcpsRequest setIncludeVirtualConfig(Boolean includeVirtualConfig) {
        this.includeVirtualConfig = includeVirtualConfig;
        return this;
    }
    public Boolean getIncludeVirtualConfig() {
        return this.includeVirtualConfig;
    }

    public ListMcpsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMcpsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListMcpsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListMcpsRequest setOfficialTag(String officialTag) {
        this.officialTag = officialTag;
        return this;
    }
    public String getOfficialTag() {
        return this.officialTag;
    }

    public ListMcpsRequest setSearchType(String searchType) {
        this.searchType = searchType;
        return this;
    }
    public String getSearchType() {
        return this.searchType;
    }

    public ListMcpsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public ListMcpsRequest setUsageActive(Boolean usageActive) {
        this.usageActive = usageActive;
        return this;
    }
    public Boolean getUsageActive() {
        return this.usageActive;
    }

}
