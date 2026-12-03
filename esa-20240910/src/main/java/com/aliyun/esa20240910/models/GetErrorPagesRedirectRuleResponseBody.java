// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetErrorPagesRedirectRuleResponseBody extends TeaModel {
    /**
     * <p>The configuration ID. You can obtain the configuration ID by calling the <a href="https://help.aliyun.com/document_detail/2867498.html">ListCompressionRules</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>352816096987136</p>
     */
    @NameInMap("ConfigId")
    public Long configId;

    /**
     * <p>The configuration type. You can use this parameter to query global configurations or rule configurations. Valid values:</p>
     * <ul>
     * <li>global: Queries global configurations.</li>
     * <li>rule: Queries rule configurations.</li>
     * </ul>
     * <p>This parameter is optional. If you do not specify this parameter, global and rule configurations are not distinguished. This parameter takes effect only when the functionName parameter is specified.</p>
     * 
     * <strong>example:</strong>
     * <p>rule</p>
     */
    @NameInMap("ConfigType")
    public String configType;

    /**
     * <p>The error code redirect.</p>
     */
    @NameInMap("ErrorPagesRedirect")
    public java.util.List<GetErrorPagesRedirectRuleResponseBodyErrorPagesRedirect> errorPagesRedirect;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CB1A380B-09F0-41BB-280B-72F8FD6DA2FE</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The rule content. A conditional expression is used to match user requests. You do not need to set this parameter when adding a global configuration. Two scenarios are available:</p>
     * <ul>
     * <li>Match all incoming requests: Set the value to true.</li>
     * <li>Match specified requests: Set the value to a custom expression, such as (http.host eq &quot;video.example.com&quot;).</li>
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

    public static GetErrorPagesRedirectRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetErrorPagesRedirectRuleResponseBody self = new GetErrorPagesRedirectRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public GetErrorPagesRedirectRuleResponseBody setConfigId(Long configId) {
        this.configId = configId;
        return this;
    }
    public Long getConfigId() {
        return this.configId;
    }

    public GetErrorPagesRedirectRuleResponseBody setConfigType(String configType) {
        this.configType = configType;
        return this;
    }
    public String getConfigType() {
        return this.configType;
    }

    public GetErrorPagesRedirectRuleResponseBody setErrorPagesRedirect(java.util.List<GetErrorPagesRedirectRuleResponseBodyErrorPagesRedirect> errorPagesRedirect) {
        this.errorPagesRedirect = errorPagesRedirect;
        return this;
    }
    public java.util.List<GetErrorPagesRedirectRuleResponseBodyErrorPagesRedirect> getErrorPagesRedirect() {
        return this.errorPagesRedirect;
    }

    public GetErrorPagesRedirectRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetErrorPagesRedirectRuleResponseBody setRule(String rule) {
        this.rule = rule;
        return this;
    }
    public String getRule() {
        return this.rule;
    }

    public GetErrorPagesRedirectRuleResponseBody setRuleEnable(String ruleEnable) {
        this.ruleEnable = ruleEnable;
        return this;
    }
    public String getRuleEnable() {
        return this.ruleEnable;
    }

    public GetErrorPagesRedirectRuleResponseBody setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public GetErrorPagesRedirectRuleResponseBody setSequence(Integer sequence) {
        this.sequence = sequence;
        return this;
    }
    public Integer getSequence() {
        return this.sequence;
    }

    public GetErrorPagesRedirectRuleResponseBody setSiteVersion(Integer siteVersion) {
        this.siteVersion = siteVersion;
        return this;
    }
    public Integer getSiteVersion() {
        return this.siteVersion;
    }

    public static class GetErrorPagesRedirectRuleResponseBodyErrorPagesRedirect extends TeaModel {
        /**
         * <p>The response status code used when the node responds to the client with a redirect address. Valid values:</p>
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
         * <p>The target URL address after redirection.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://example.com/test">http://example.com/test</a></p>
         */
        @NameInMap("TargetURL")
        public String targetURL;

        public static GetErrorPagesRedirectRuleResponseBodyErrorPagesRedirect build(java.util.Map<String, ?> map) throws Exception {
            GetErrorPagesRedirectRuleResponseBodyErrorPagesRedirect self = new GetErrorPagesRedirectRuleResponseBodyErrorPagesRedirect();
            return TeaModel.build(map, self);
        }

        public GetErrorPagesRedirectRuleResponseBodyErrorPagesRedirect setStatusCode(String statusCode) {
            this.statusCode = statusCode;
            return this;
        }
        public String getStatusCode() {
            return this.statusCode;
        }

        public GetErrorPagesRedirectRuleResponseBodyErrorPagesRedirect setTargetURL(String targetURL) {
            this.targetURL = targetURL;
            return this;
        }
        public String getTargetURL() {
            return this.targetURL;
        }

    }

}
