// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dtsai20260401.models;

import com.aliyun.tea.*;

public class WebSearchRequest extends TeaModel {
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
    public java.util.Map<String, ?> reserved;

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

    public static WebSearchRequest build(java.util.Map<String, ?> map) throws Exception {
        WebSearchRequest self = new WebSearchRequest();
        return TeaModel.build(map, self);
    }

    public WebSearchRequest setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }
    public String getAgentName() {
        return this.agentName;
    }

    public WebSearchRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public WebSearchRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public WebSearchRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public WebSearchRequest setReserved(java.util.Map<String, ?> reserved) {
        this.reserved = reserved;
        return this;
    }
    public java.util.Map<String, ?> getReserved() {
        return this.reserved;
    }

    public WebSearchRequest setSearchEngine(String searchEngine) {
        this.searchEngine = searchEngine;
        return this;
    }
    public String getSearchEngine() {
        return this.searchEngine;
    }

    public WebSearchRequest setUrlScopeDomains(String urlScopeDomains) {
        this.urlScopeDomains = urlScopeDomains;
        return this;
    }
    public String getUrlScopeDomains() {
        return this.urlScopeDomains;
    }

    public WebSearchRequest setUrlScopeMode(String urlScopeMode) {
        this.urlScopeMode = urlScopeMode;
        return this;
    }
    public String getUrlScopeMode() {
        return this.urlScopeMode;
    }

}
