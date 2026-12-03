// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListCacheRulesResponseBody extends TeaModel {
    /**
     * <p>The configurations in the response.</p>
     */
    @NameInMap("Configs")
    public java.util.List<ListCacheRulesResponseBodyConfigs> configs;

    /**
     * <p>The current page number, which is the same as the PageNumber request parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>36af3fcc-43d0-441c-86b1-428951dc8225</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of records.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    /**
     * <p>The total number of pages.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TotalPage")
    public Integer totalPage;

    public static ListCacheRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCacheRulesResponseBody self = new ListCacheRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCacheRulesResponseBody setConfigs(java.util.List<ListCacheRulesResponseBodyConfigs> configs) {
        this.configs = configs;
        return this;
    }
    public java.util.List<ListCacheRulesResponseBodyConfigs> getConfigs() {
        return this.configs;
    }

    public ListCacheRulesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListCacheRulesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListCacheRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListCacheRulesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public ListCacheRulesResponseBody setTotalPage(Integer totalPage) {
        this.totalPage = totalPage;
        return this;
    }
    public Integer getTotalPage() {
        return this.totalPage;
    }

    public static class ListCacheRulesResponseBodyConfigs extends TeaModel {
        /**
         * <p>The additional cacheable ports. You can enable the caching feature on specified ports.</p>
         * <ul>
         * <li>Valid values: 8880, 2052, 2082, 2086, 2095, 2053, 2083, 2087, and 2096.</li>
         * <li>You can specify multiple ports separated by commas (,).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>8880,2052,2086</p>
         */
        @NameInMap("AdditionalCacheablePorts")
        public String additionalCacheablePorts;

        /**
         * <p>The browser cache mode. Valid values:</p>
         * <ul>
         * <li>no_cache: does not cache content.</li>
         * <li>follow_origin: follows the cache policy of the origin server.</li>
         * <li>override_origin: overrides the cache policy of the origin server.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>no_cache</p>
         */
        @NameInMap("BrowserCacheMode")
        public String browserCacheMode;

        /**
         * <p>The browser cache TTL. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("BrowserCacheTtl")
        public String browserCacheTtl;

        /**
         * <p>The bypass cache mode. Valid values:</p>
         * <ul>
         * <li>cache_all: caches all requests.</li>
         * <li>bypass_all: bypasses the cache for all requests.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cache_all</p>
         */
        @NameInMap("BypassCache")
        public String bypassCache;

        /**
         * <p>Specifies whether to enable cache deception armor. This feature defends against web cache deception attacks. Only verified cache content is cached. Valid values:</p>
         * <ul>
         * <li>on: enables the feature.</li>
         * <li>off: disables the feature.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("CacheDeceptionArmor")
        public String cacheDeceptionArmor;

        /**
         * <p>The cache reserve eligibility. This parameter controls whether user requests bypass cache reserve nodes when being routed to the origin server. Valid values:</p>
         * <ul>
         * <li>bypass_cache_reserve: requests bypass cache reserve.</li>
         * <li>eligible_for_cache_reserve: requests are eligible for cache reserve.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>bypass_cache_reserve</p>
         */
        @NameInMap("CacheReserveEligibility")
        public String cacheReserveEligibility;

        /**
         * <p>Specifies whether to check the presence of specified cookies when generating a cache key. If a specified cookie exists, its name is added to the cache key. Cookie names are not case-sensitive. You can specify multiple cookie names separated by spaces. Cookie names support the following characters:</p>
         * <ul>
         * <li>Symbols: ! # $ % &amp; &quot; * + - . ^ _ ` | ~</li>
         * <li>Digits: 0-9</li>
         * <li>Letters: lowercase letters a-z</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cookiename1 cookiename2</p>
         */
        @NameInMap("CheckPresenceCookie")
        public String checkPresenceCookie;

        /**
         * <p>Specifies whether to check the presence of specified headers when generating a cache key. If a specified header exists, its name is added to the cache key. Header names are not case-sensitive. You can specify multiple header names separated by spaces. Header names support the following characters:</p>
         * <ul>
         * <li>Symbols: ! # $ % &amp; &quot; * + - . ^ _ ` | ~</li>
         * <li>Digits: 0-9</li>
         * <li>Letters: lowercase letters a-z</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>headername1 headername2</p>
         */
        @NameInMap("CheckPresenceHeader")
        public String checkPresenceHeader;

        /**
         * <p>The configuration ID.</p>
         * 
         * <strong>example:</strong>
         * <p>395386449776640</p>
         */
        @NameInMap("ConfigId")
        public Long configId;

        /**
         * <p>The configuration type. You can use this parameter to query global configurations or rule configurations. Valid values:</p>
         * <ul>
         * <li>global: queries global configurations.</li>
         * <li>rule: queries rule configurations.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>global</p>
         */
        @NameInMap("ConfigType")
        public String configType;

        /**
         * <p>The edge node cache mode. Valid values:</p>
         * <ul>
         * <li>follow_origin: follows the cache policy of the origin server if it exists. Otherwise, the default cache policy is used.</li>
         * <li>no_cache: does not cache content.</li>
         * <li>override_origin: overrides the cache policy of the origin server.</li>
         * <li>follow_origin_bypass: follows the cache policy of the origin server if it exists. Otherwise, content is not cached.</li>
         * <li>follow_origin_override: follows the cache policy of the origin server if it exists. Otherwise, a custom cache TTL is used.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>follow_origin</p>
         */
        @NameInMap("EdgeCacheMode")
        public String edgeCacheMode;

        /**
         * <p>The edge node cache TTL. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("EdgeCacheTtl")
        public String edgeCacheTtl;

        /**
         * <p>The status code cache TTL. Unit: seconds.</p>
         * <ul>
         * <li>You can set the cache TTL for a specific status code. For example, 404=10 indicates that the 404 status code is cached for 10 seconds.</li>
         * <li>You can set the cache TTL for 4xx or 5xx status codes. For example, 4xx=10 indicates that all 4xx status codes are cached for 10 seconds.</li>
         * <li>You can set the cache TTL for multiple status codes. Separate multiple status codes with commas (,).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>5xx=0,404=10</p>
         */
        @NameInMap("EdgeStatusCodeCacheTtl")
        public String edgeStatusCodeCacheTtl;

        /**
         * <p>The cookie names and their values to be included when generating a cache key. Cookie names are not case-sensitive. Separate multiple values with spaces. Cookie names support the following characters:</p>
         * <ul>
         * <li>Symbols: ! # $ % &amp; &quot; * + - . ^ _ ` | ~</li>
         * <li>Digits: 0-9</li>
         * <li>Letters: lowercase letters a-z</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cookiename1 cookiename2</p>
         */
        @NameInMap("IncludeCookie")
        public String includeCookie;

        /**
         * <p>The header names and their values to be included when generating a cache key. Header names are not case-sensitive. You can specify multiple values separated by spaces. Header names support the following characters:</p>
         * <ul>
         * <li>Symbols: ! # $ % &amp; &quot; * + - . ^ _ ` | ~</li>
         * <li>Digits: 0-9</li>
         * <li>Letters: lowercase letters a-z</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>headername1 headername2</p>
         */
        @NameInMap("IncludeHeader")
        public String includeHeader;

        /**
         * <p>The cache key processing mode for POST caching. Valid values:</p>
         * <ul>
         * <li>md5: calculates the MD5 hash of the body content and adds the MD5 value to the cache key.</li>
         * <li>ignore: ignores the body content in the cache key.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ignore</p>
         */
        @NameInMap("PostBodyCacheKey")
        public String postBodyCacheKey;

        /**
         * <p>The body size limit for POST caching. The value is a number. Unit: KB. The supported body size ranges from 1 KB to 8 KB. If this parameter is left empty, the default value 8 KB is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PostBodySizeLimit")
        public String postBodySizeLimit;

        /**
         * <p>The POST cache feature switch.</p>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("PostCache")
        public String postCache;

        /**
         * <p>The query strings to be reserved or excluded when generating a cache key. You can specify multiple values separated by spaces.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("QueryString")
        public String queryString;

        /**
         * <p>The query string processing mode used when generating a cache key. Valid values:</p>
         * <ul>
         * <li>ignore_all: ignores all query strings.</li>
         * <li>exclude_query_string: excludes specified query strings.</li>
         * <li>reserve_all: reserves all query strings. This is the default value.</li>
         * <li>include_query_string: includes specified query strings.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ignore_all</p>
         */
        @NameInMap("QueryStringMode")
        public String queryStringMode;

        /**
         * <p>The rule content. A conditional expression is used to match user requests. You do not need to specify this parameter when adding a global configuration. This parameter applies to the following scenarios:</p>
         * <ul>
         * <li>Match all incoming requests: Set the value to true.</li>
         * <li>Match specific requests: Set the value to a custom expression, such as (http.host eq &quot;video.example.com&quot;).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>(http.host eq &quot;video.example.com&quot;)</p>
         */
        @NameInMap("Rule")
        public String rule;

        /**
         * <p>The rule switch. You do not need to specify this parameter when adding a global configuration. Valid values:</p>
         * <ul>
         * <li>on: enables the rule.</li>
         * <li>off: disables the rule.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("RuleEnable")
        public String ruleEnable;

        /**
         * <p>The rule name. You do not need to specify this parameter when adding a global configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>rule_example</p>
         */
        @NameInMap("RuleName")
        public String ruleName;

        /**
         * <p>The rule execution order. A smaller value indicates a higher execution priority.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Sequence")
        public Integer sequence;

        /**
         * <p>Specifies whether to serve stale content. After this feature is enabled, edge nodes can use cached stale files to respond to user requests when the origin server is unavailable. Valid values:</p>
         * <ul>
         * <li>on: enables the feature.</li>
         * <li>off: disables the feature.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("ServeStale")
        public String serveStale;

        /**
         * <p>The site configuration version number. For sites with configuration version management enabled, you can use this parameter to specify the site version for which the configuration takes effect. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SiteVersion")
        public Integer siteVersion;

        /**
         * <p>Specifies whether to sort query strings. Valid values:</p>
         * <ul>
         * <li>on: enables query string sorting.</li>
         * <li>off: disables query string sorting.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("SortQueryStringForCache")
        public String sortQueryStringForCache;

        /**
         * <p>Specifies whether to include the type of the client when generating a cache key. Valid values:</p>
         * <ul>
         * <li>on: enabled.</li>
         * <li>off: shutdown.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("UserDeviceType")
        public String userDeviceType;

        /**
         * <p>Specifies whether to include the client geographic location when generating a cache key. Valid values:</p>
         * <ul>
         * <li>on: includes the client geographic location.</li>
         * <li>off: does not include the client geographic location.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("UserGeo")
        public String userGeo;

        /**
         * <p>Specifies whether to include the client language type when generating a cache key. Valid values:</p>
         * <ul>
         * <li>on: includes the client language type.</li>
         * <li>off: does not include the client language type.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("UserLanguage")
        public String userLanguage;

        public static ListCacheRulesResponseBodyConfigs build(java.util.Map<String, ?> map) throws Exception {
            ListCacheRulesResponseBodyConfigs self = new ListCacheRulesResponseBodyConfigs();
            return TeaModel.build(map, self);
        }

        public ListCacheRulesResponseBodyConfigs setAdditionalCacheablePorts(String additionalCacheablePorts) {
            this.additionalCacheablePorts = additionalCacheablePorts;
            return this;
        }
        public String getAdditionalCacheablePorts() {
            return this.additionalCacheablePorts;
        }

        public ListCacheRulesResponseBodyConfigs setBrowserCacheMode(String browserCacheMode) {
            this.browserCacheMode = browserCacheMode;
            return this;
        }
        public String getBrowserCacheMode() {
            return this.browserCacheMode;
        }

        public ListCacheRulesResponseBodyConfigs setBrowserCacheTtl(String browserCacheTtl) {
            this.browserCacheTtl = browserCacheTtl;
            return this;
        }
        public String getBrowserCacheTtl() {
            return this.browserCacheTtl;
        }

        public ListCacheRulesResponseBodyConfigs setBypassCache(String bypassCache) {
            this.bypassCache = bypassCache;
            return this;
        }
        public String getBypassCache() {
            return this.bypassCache;
        }

        public ListCacheRulesResponseBodyConfigs setCacheDeceptionArmor(String cacheDeceptionArmor) {
            this.cacheDeceptionArmor = cacheDeceptionArmor;
            return this;
        }
        public String getCacheDeceptionArmor() {
            return this.cacheDeceptionArmor;
        }

        public ListCacheRulesResponseBodyConfigs setCacheReserveEligibility(String cacheReserveEligibility) {
            this.cacheReserveEligibility = cacheReserveEligibility;
            return this;
        }
        public String getCacheReserveEligibility() {
            return this.cacheReserveEligibility;
        }

        public ListCacheRulesResponseBodyConfigs setCheckPresenceCookie(String checkPresenceCookie) {
            this.checkPresenceCookie = checkPresenceCookie;
            return this;
        }
        public String getCheckPresenceCookie() {
            return this.checkPresenceCookie;
        }

        public ListCacheRulesResponseBodyConfigs setCheckPresenceHeader(String checkPresenceHeader) {
            this.checkPresenceHeader = checkPresenceHeader;
            return this;
        }
        public String getCheckPresenceHeader() {
            return this.checkPresenceHeader;
        }

        public ListCacheRulesResponseBodyConfigs setConfigId(Long configId) {
            this.configId = configId;
            return this;
        }
        public Long getConfigId() {
            return this.configId;
        }

        public ListCacheRulesResponseBodyConfigs setConfigType(String configType) {
            this.configType = configType;
            return this;
        }
        public String getConfigType() {
            return this.configType;
        }

        public ListCacheRulesResponseBodyConfigs setEdgeCacheMode(String edgeCacheMode) {
            this.edgeCacheMode = edgeCacheMode;
            return this;
        }
        public String getEdgeCacheMode() {
            return this.edgeCacheMode;
        }

        public ListCacheRulesResponseBodyConfigs setEdgeCacheTtl(String edgeCacheTtl) {
            this.edgeCacheTtl = edgeCacheTtl;
            return this;
        }
        public String getEdgeCacheTtl() {
            return this.edgeCacheTtl;
        }

        public ListCacheRulesResponseBodyConfigs setEdgeStatusCodeCacheTtl(String edgeStatusCodeCacheTtl) {
            this.edgeStatusCodeCacheTtl = edgeStatusCodeCacheTtl;
            return this;
        }
        public String getEdgeStatusCodeCacheTtl() {
            return this.edgeStatusCodeCacheTtl;
        }

        public ListCacheRulesResponseBodyConfigs setIncludeCookie(String includeCookie) {
            this.includeCookie = includeCookie;
            return this;
        }
        public String getIncludeCookie() {
            return this.includeCookie;
        }

        public ListCacheRulesResponseBodyConfigs setIncludeHeader(String includeHeader) {
            this.includeHeader = includeHeader;
            return this;
        }
        public String getIncludeHeader() {
            return this.includeHeader;
        }

        public ListCacheRulesResponseBodyConfigs setPostBodyCacheKey(String postBodyCacheKey) {
            this.postBodyCacheKey = postBodyCacheKey;
            return this;
        }
        public String getPostBodyCacheKey() {
            return this.postBodyCacheKey;
        }

        public ListCacheRulesResponseBodyConfigs setPostBodySizeLimit(String postBodySizeLimit) {
            this.postBodySizeLimit = postBodySizeLimit;
            return this;
        }
        public String getPostBodySizeLimit() {
            return this.postBodySizeLimit;
        }

        public ListCacheRulesResponseBodyConfigs setPostCache(String postCache) {
            this.postCache = postCache;
            return this;
        }
        public String getPostCache() {
            return this.postCache;
        }

        public ListCacheRulesResponseBodyConfigs setQueryString(String queryString) {
            this.queryString = queryString;
            return this;
        }
        public String getQueryString() {
            return this.queryString;
        }

        public ListCacheRulesResponseBodyConfigs setQueryStringMode(String queryStringMode) {
            this.queryStringMode = queryStringMode;
            return this;
        }
        public String getQueryStringMode() {
            return this.queryStringMode;
        }

        public ListCacheRulesResponseBodyConfigs setRule(String rule) {
            this.rule = rule;
            return this;
        }
        public String getRule() {
            return this.rule;
        }

        public ListCacheRulesResponseBodyConfigs setRuleEnable(String ruleEnable) {
            this.ruleEnable = ruleEnable;
            return this;
        }
        public String getRuleEnable() {
            return this.ruleEnable;
        }

        public ListCacheRulesResponseBodyConfigs setRuleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }
        public String getRuleName() {
            return this.ruleName;
        }

        public ListCacheRulesResponseBodyConfigs setSequence(Integer sequence) {
            this.sequence = sequence;
            return this;
        }
        public Integer getSequence() {
            return this.sequence;
        }

        public ListCacheRulesResponseBodyConfigs setServeStale(String serveStale) {
            this.serveStale = serveStale;
            return this;
        }
        public String getServeStale() {
            return this.serveStale;
        }

        public ListCacheRulesResponseBodyConfigs setSiteVersion(Integer siteVersion) {
            this.siteVersion = siteVersion;
            return this;
        }
        public Integer getSiteVersion() {
            return this.siteVersion;
        }

        public ListCacheRulesResponseBodyConfigs setSortQueryStringForCache(String sortQueryStringForCache) {
            this.sortQueryStringForCache = sortQueryStringForCache;
            return this;
        }
        public String getSortQueryStringForCache() {
            return this.sortQueryStringForCache;
        }

        public ListCacheRulesResponseBodyConfigs setUserDeviceType(String userDeviceType) {
            this.userDeviceType = userDeviceType;
            return this;
        }
        public String getUserDeviceType() {
            return this.userDeviceType;
        }

        public ListCacheRulesResponseBodyConfigs setUserGeo(String userGeo) {
            this.userGeo = userGeo;
            return this;
        }
        public String getUserGeo() {
            return this.userGeo;
        }

        public ListCacheRulesResponseBodyConfigs setUserLanguage(String userLanguage) {
            this.userLanguage = userLanguage;
            return this;
        }
        public String getUserLanguage() {
            return this.userLanguage;
        }

    }

}
