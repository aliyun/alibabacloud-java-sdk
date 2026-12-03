// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateErrorPagesRedirectRuleRequest extends TeaModel {
    /**
     * <p>The error code redirection.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ErrorPagesRedirect")
    public java.util.List<CreateErrorPagesRedirectRuleRequestErrorPagesRedirect> errorPagesRedirect;

    /**
     * <p>The rule content, which uses conditional expressions to match user requests. You do not need to set this parameter when adding a global configuration. Two scenarios are supported:</p>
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
     * <p>The execution sequence of the rule. A smaller value indicates a higher priority.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Sequence")
    public Integer sequence;

    /**
     * <p>The site ID. You can obtain the site ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>478016908379824</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    /**
     * <p>The version number of the site configuration. For sites with configuration version management enabled, you can use this parameter to specify the site version for which the configuration takes effect. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SiteVersion")
    public Integer siteVersion;

    public static CreateErrorPagesRedirectRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateErrorPagesRedirectRuleRequest self = new CreateErrorPagesRedirectRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateErrorPagesRedirectRuleRequest setErrorPagesRedirect(java.util.List<CreateErrorPagesRedirectRuleRequestErrorPagesRedirect> errorPagesRedirect) {
        this.errorPagesRedirect = errorPagesRedirect;
        return this;
    }
    public java.util.List<CreateErrorPagesRedirectRuleRequestErrorPagesRedirect> getErrorPagesRedirect() {
        return this.errorPagesRedirect;
    }

    public CreateErrorPagesRedirectRuleRequest setRule(String rule) {
        this.rule = rule;
        return this;
    }
    public String getRule() {
        return this.rule;
    }

    public CreateErrorPagesRedirectRuleRequest setRuleEnable(String ruleEnable) {
        this.ruleEnable = ruleEnable;
        return this;
    }
    public String getRuleEnable() {
        return this.ruleEnable;
    }

    public CreateErrorPagesRedirectRuleRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public CreateErrorPagesRedirectRuleRequest setSequence(Integer sequence) {
        this.sequence = sequence;
        return this;
    }
    public Integer getSequence() {
        return this.sequence;
    }

    public CreateErrorPagesRedirectRuleRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public CreateErrorPagesRedirectRuleRequest setSiteVersion(Integer siteVersion) {
        this.siteVersion = siteVersion;
        return this;
    }
    public Integer getSiteVersion() {
        return this.siteVersion;
    }

    public static class CreateErrorPagesRedirectRuleRequestErrorPagesRedirect extends TeaModel {
        /**
         * <p>The response status code used when the node responds to the client with a redirection address. Valid values:</p>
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
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        @NameInMap("StatusCode")
        public String statusCode;

        /**
         * <p>The target URL after redirection.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://example.com/test">http://example.com/test</a></p>
         */
        @NameInMap("TargetURL")
        public String targetURL;

        public static CreateErrorPagesRedirectRuleRequestErrorPagesRedirect build(java.util.Map<String, ?> map) throws Exception {
            CreateErrorPagesRedirectRuleRequestErrorPagesRedirect self = new CreateErrorPagesRedirectRuleRequestErrorPagesRedirect();
            return TeaModel.build(map, self);
        }

        public CreateErrorPagesRedirectRuleRequestErrorPagesRedirect setStatusCode(String statusCode) {
            this.statusCode = statusCode;
            return this;
        }
        public String getStatusCode() {
            return this.statusCode;
        }

        public CreateErrorPagesRedirectRuleRequestErrorPagesRedirect setTargetURL(String targetURL) {
            this.targetURL = targetURL;
            return this;
        }
        public String getTargetURL() {
            return this.targetURL;
        }

    }

}
