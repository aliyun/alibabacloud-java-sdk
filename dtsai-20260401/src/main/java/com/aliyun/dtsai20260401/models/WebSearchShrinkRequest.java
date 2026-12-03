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
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>Reserved for the system. You do not need to specify this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Reserved")
    public String reservedShrink;

    /**
     * <p>The search engine to use. A value of baidu specifies Baidu Search. If this parameter is omitted, the current default search policy of the service is used.</p>
     * 
     * <strong>example:</strong>
     * <p>baidu</p>
     */
    @NameInMap("SearchEngine")
    public String searchEngine;

    /**
     * <p>A comma-separated list of domain names. The list can contain up to 100 domain names and be up to 20,480 characters in length. Subdomains are included by default.</p>
     * 
     * <strong>example:</strong>
     * <p>spring.io,docs.spring.io</p>
     */
    @NameInMap("UrlScopeDomains")
    public String urlScopeDomains;

    /**
     * <p>The domain name scope mode. Valid values: allowOnly and deny. This parameter must be specified or omitted together with UrlScopeDomains.</p>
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
