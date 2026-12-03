// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListErrorPagesRedirectRulesResponseBody extends TeaModel {
    /**
     * <p>The error code redirection configurations.</p>
     */
    @NameInMap("Configs")
    public java.util.List<ListErrorPagesRedirectRulesResponseBodyConfigs> configs;

    /**
     * <p>The page number. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Default value: 500. Valid values: 1 to 500.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>15C66C7B-671A-4297-9187-2C4477247A74</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    /**
     * <p>The total number of pages.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalPage")
    public Integer totalPage;

    public static ListErrorPagesRedirectRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListErrorPagesRedirectRulesResponseBody self = new ListErrorPagesRedirectRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListErrorPagesRedirectRulesResponseBody setConfigs(java.util.List<ListErrorPagesRedirectRulesResponseBodyConfigs> configs) {
        this.configs = configs;
        return this;
    }
    public java.util.List<ListErrorPagesRedirectRulesResponseBodyConfigs> getConfigs() {
        return this.configs;
    }

    public ListErrorPagesRedirectRulesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListErrorPagesRedirectRulesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListErrorPagesRedirectRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListErrorPagesRedirectRulesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public ListErrorPagesRedirectRulesResponseBody setTotalPage(Integer totalPage) {
        this.totalPage = totalPage;
        return this;
    }
    public Integer getTotalPage() {
        return this.totalPage;
    }

    public static class ListErrorPagesRedirectRulesResponseBodyConfigsErrorPagesRedirect extends TeaModel {
        /**
         * <p>The response status code used by the node when responding to the client with a redirect address. Valid values:</p>
         * <ul>
         * <li>400</li>
         * <li>403</li>
         * <li>404</li>
         * <li>405</li>
         * <li>414</li>
         * <li>416</li>
         * <li>500</li>
         * <li>501</li>
         * <li>502</li>
         * <li>503</li>
         * <li>504</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        @NameInMap("StatusCode")
        public String statusCode;

        /**
         * <p>The target URL after redirection.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://example.com/test">http://example.com/test</a></p>
         */
        @NameInMap("TargetURL")
        public String targetURL;

        public static ListErrorPagesRedirectRulesResponseBodyConfigsErrorPagesRedirect build(java.util.Map<String, ?> map) throws Exception {
            ListErrorPagesRedirectRulesResponseBodyConfigsErrorPagesRedirect self = new ListErrorPagesRedirectRulesResponseBodyConfigsErrorPagesRedirect();
            return TeaModel.build(map, self);
        }

        public ListErrorPagesRedirectRulesResponseBodyConfigsErrorPagesRedirect setStatusCode(String statusCode) {
            this.statusCode = statusCode;
            return this;
        }
        public String getStatusCode() {
            return this.statusCode;
        }

        public ListErrorPagesRedirectRulesResponseBodyConfigsErrorPagesRedirect setTargetURL(String targetURL) {
            this.targetURL = targetURL;
            return this;
        }
        public String getTargetURL() {
            return this.targetURL;
        }

    }

    public static class ListErrorPagesRedirectRulesResponseBodyConfigs extends TeaModel {
        /**
         * <p>The configuration ID.</p>
         * 
         * <strong>example:</strong>
         * <p>395386449776640</p>
         */
        @NameInMap("ConfigId")
        public Long configId;

        /**
         * <p>The configuration type. Valid values:</p>
         * <ul>
         * <li>global: Global configuration.</li>
         * <li>rule: Rule configuration.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>global</p>
         */
        @NameInMap("ConfigType")
        public String configType;

        /**
         * <p>The error code redirection.</p>
         */
        @NameInMap("ErrorPagesRedirect")
        public java.util.List<ListErrorPagesRedirectRulesResponseBodyConfigsErrorPagesRedirect> errorPagesRedirect;

        /**
         * <p>The rule content, which uses a conditional expression to match user requests. You do not need to set this parameter when adding a global configuration. Two usage scenarios are available:</p>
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
         * <p>The rule switch. You do not need to set this parameter when adding a global configuration. Valid values:</p>
         * <ul>
         * <li>on: Enabled.</li>
         * <li>off: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("RuleEnable")
        public String ruleEnable;

        /**
         * <p>The rule name. You do not need to set this parameter when adding a global configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>rule_example</p>
         */
        @NameInMap("RuleName")
        public String ruleName;

        /**
         * <p>The execution order of the rule. A smaller value indicates a higher priority.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Sequence")
        public Integer sequence;

        /**
         * <p>The version number of the site configuration. For sites with configuration version management enabled, you can use this parameter to specify the site version for which the configuration takes effect. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SiteVersion")
        public Integer siteVersion;

        public static ListErrorPagesRedirectRulesResponseBodyConfigs build(java.util.Map<String, ?> map) throws Exception {
            ListErrorPagesRedirectRulesResponseBodyConfigs self = new ListErrorPagesRedirectRulesResponseBodyConfigs();
            return TeaModel.build(map, self);
        }

        public ListErrorPagesRedirectRulesResponseBodyConfigs setConfigId(Long configId) {
            this.configId = configId;
            return this;
        }
        public Long getConfigId() {
            return this.configId;
        }

        public ListErrorPagesRedirectRulesResponseBodyConfigs setConfigType(String configType) {
            this.configType = configType;
            return this;
        }
        public String getConfigType() {
            return this.configType;
        }

        public ListErrorPagesRedirectRulesResponseBodyConfigs setErrorPagesRedirect(java.util.List<ListErrorPagesRedirectRulesResponseBodyConfigsErrorPagesRedirect> errorPagesRedirect) {
            this.errorPagesRedirect = errorPagesRedirect;
            return this;
        }
        public java.util.List<ListErrorPagesRedirectRulesResponseBodyConfigsErrorPagesRedirect> getErrorPagesRedirect() {
            return this.errorPagesRedirect;
        }

        public ListErrorPagesRedirectRulesResponseBodyConfigs setRule(String rule) {
            this.rule = rule;
            return this;
        }
        public String getRule() {
            return this.rule;
        }

        public ListErrorPagesRedirectRulesResponseBodyConfigs setRuleEnable(String ruleEnable) {
            this.ruleEnable = ruleEnable;
            return this;
        }
        public String getRuleEnable() {
            return this.ruleEnable;
        }

        public ListErrorPagesRedirectRulesResponseBodyConfigs setRuleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }
        public String getRuleName() {
            return this.ruleName;
        }

        public ListErrorPagesRedirectRulesResponseBodyConfigs setSequence(Integer sequence) {
            this.sequence = sequence;
            return this;
        }
        public Integer getSequence() {
            return this.sequence;
        }

        public ListErrorPagesRedirectRulesResponseBodyConfigs setSiteVersion(Integer siteVersion) {
            this.siteVersion = siteVersion;
            return this;
        }
        public Integer getSiteVersion() {
            return this.siteVersion;
        }

    }

}
