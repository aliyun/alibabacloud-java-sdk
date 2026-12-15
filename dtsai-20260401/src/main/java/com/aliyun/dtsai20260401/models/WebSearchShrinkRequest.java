// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dtsai20260401.models;

import com.aliyun.tea.*;

public class WebSearchShrinkRequest extends TeaModel {
    /**
     * <p>The name of the agent.</p>
     * 
     * <strong>example:</strong>
     * <p>codex</p>
     */
    @NameInMap("AgentName")
    public String agentName;

    /**
     * <p>Specifies whether to return the original URLs of the search results on the search page. Default value: false. Currently, only Baidu search is supported. When set to true, the original URLs are returned in OriginalUrl if provided by the search engine.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeOriginalUrl")
    public Boolean includeOriginalUrl;

    /**
     * <p>Specifies whether to return screenshots of the search engine result pages. Default value: false. When set to true, you must use an engine that is available in the current region and supports screenshots. If the search is successful, the screenshots are returned in SearchPageScreenshots.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeScreenshot")
    public Boolean includeScreenshot;

    /**
     * <p>The maximum number of results to return. Default value: 10. Valid values: 1 to 50.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The search query statement.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Spring Boot</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The region ID. Supported regions include China North 2 (Beijing, <code>cn-beijing</code>) and Hong Kong (China) (<code>cn-hongkong</code>).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>This parameter is reserved. You do not need to specify it.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Reserved")
    public String reservedShrink;

    /**
     * <p>Specifies the search engine. Valid values vary by region. If this parameter is omitted, the default search policy of the current region is used.</p>
     * 
     * <strong>example:</strong>
     * <p>baidu</p>
     */
    @NameInMap("SearchEngine")
    public String searchEngine;

    /**
     * <p>A comma-separated list of domain names. The list can contain up to 100 domain names and up to 20,480 characters in total. Subdomains are included by default.</p>
     * 
     * <strong>example:</strong>
     * <p>spring.io,docs.spring.io</p>
     */
    @NameInMap("UrlScopeDomains")
    public String urlScopeDomains;

    /**
     * <p>The domain name scope mode. Valid values: allowOnly and deny. This parameter and UrlScopeDomains must be both omitted or both specified.</p>
     * 
     * <strong>example:</strong>
     * <p>allowOnly</p>
     */
    @NameInMap("UrlScopeMode")
    public String urlScopeMode;

    public static WebSearchShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        WebSearchShrinkRequest self = new WebSearchShrinkRequest();
        return TeaModel.build(map, self);
    }

    public WebSearchShrinkRequest setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }
    public String getAgentName() {
        return this.agentName;
    }

    public WebSearchShrinkRequest setIncludeOriginalUrl(Boolean includeOriginalUrl) {
        this.includeOriginalUrl = includeOriginalUrl;
        return this;
    }
    public Boolean getIncludeOriginalUrl() {
        return this.includeOriginalUrl;
    }

    public WebSearchShrinkRequest setIncludeScreenshot(Boolean includeScreenshot) {
        this.includeScreenshot = includeScreenshot;
        return this;
    }
    public Boolean getIncludeScreenshot() {
        return this.includeScreenshot;
    }

    public WebSearchShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public WebSearchShrinkRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public WebSearchShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public WebSearchShrinkRequest setReservedShrink(String reservedShrink) {
        this.reservedShrink = reservedShrink;
        return this;
    }
    public String getReservedShrink() {
        return this.reservedShrink;
    }

    public WebSearchShrinkRequest setSearchEngine(String searchEngine) {
        this.searchEngine = searchEngine;
        return this;
    }
    public String getSearchEngine() {
        return this.searchEngine;
    }

    public WebSearchShrinkRequest setUrlScopeDomains(String urlScopeDomains) {
        this.urlScopeDomains = urlScopeDomains;
        return this;
    }
    public String getUrlScopeDomains() {
        return this.urlScopeDomains;
    }

    public WebSearchShrinkRequest setUrlScopeMode(String urlScopeMode) {
        this.urlScopeMode = urlScopeMode;
        return this;
    }
    public String getUrlScopeMode() {
        return this.urlScopeMode;
    }

}
