// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class ConfigWebCCRuleV2Request extends TeaModel {
    /**
     * <p>The domain name of the website service.</p>
     * <blockquote>
     * <p>The domain name must have a traffic forwarding rule configured for website services. You can call <a href="https://help.aliyun.com/document_detail/91724.html">DescribeDomains</a> to query all domain names.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The validity period of the rule. Unit: seconds. Default value: 0, which indicates that the rule permanently takes effect.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Expires")
    public Long expires;

    /**
     * <p>The configuration of the frequency control rule, expressed as a JSON-formatted string. The structure is as follows:</p>
     * <ul>
     * <li><p><strong>action</strong>: String type, required. The action to perform when a match occurs. Valid values:</p>
     * <ul>
     * <li><strong>block</strong>: Blocks the request.</li>
     * <li><strong>challenge</strong>: JavaScript Challenge.</li>
     * <li><strong>watch</strong>: Monitors the request.</li>
     * </ul>
     * </li>
     * <li><p><strong>name</strong>: String type, required. The name of the rule.</p>
     * </li>
     * <li><p><strong>condition</strong>: Map type, required. The match conditions. The structure is as follows:</p>
     * <blockquote>
     * <p>If multiple match conditions are specified, they are evaluated using the AND logical operator.</p>
     * </blockquote>
     * <ul>
     * <li><p><strong>field</strong>: String type, required. The match field.</p>
     * </li>
     * <li><p><strong>match_method</strong>: String type, required. The match method.</p>
     * <blockquote>
     * <p>For more information about the valid values of <strong>field</strong> and <strong>match_method</strong>, see the supplementary description below the request parameter table.</p>
     * </blockquote>
     * </li>
     * <li><p><strong>header_name</strong>: String type, optional. The name of the custom HTTP header field.</p>
     * <blockquote>
     * <p>This parameter is valid only when <strong>field</strong> is set to <strong>header</strong>.</p>
     * </blockquote>
     * </li>
     * <li><p><strong>content</strong>: String type, required. The match content.</p>
     * </li>
     * </ul>
     * </li>
     * <li><p><strong>ratelimit</strong>: String type, required. The rate limiting field. You can collect frequency statistics based on IP addresses or custom headers. The structure is as follows:</p>
     * <ul>
     * <li><strong>interval</strong>: Integer type, required. The statistical period. Unit: seconds.</li>
     * <li><strong>ttl</strong>: Integer type, required. The duration of the action. Unit: seconds.</li>
     * <li><strong>threshold</strong>: Integer type, required. The threshold.</li>
     * <li><strong>subkey</strong>: String type, optional. The name of the field. This parameter is required only when the statistical source is a header.</li>
     * <li><strong>target</strong>: String type, required. The statistical source. Valid values: <strong>ip</strong> and <strong>header</strong>.</li>
     * </ul>
     * </li>
     * <li><p><strong>status_code</strong>: String type, optional. Enabling status code field. You can collect statistics based on the number or frequency of status codes. The structure is as follows:</p>
     * <ul>
     * <li><strong>enabled</strong>: Boolean type, required. Specifies whether to enable status code statistics.</li>
     * <li><strong>code</strong>: Integer type, required. Enabling status code. Valid values: <strong>100</strong> to <strong>599</strong>.</li>
     * <li><strong>use_ratio</strong>: Boolean type, required. Specifies whether to use a ratio.</li>
     * <li><strong>ratio_threshold</strong>: Integer type, optional. The ratio of enabling status code. When a ratio is used, the action is triggered only when the ratio of the corresponding status code reaches the <strong>ratio_threshold</strong>. Valid values: <strong>1</strong> to <strong>100</strong>.</li>
     * <li><strong>count_threshold</strong>: Integer type, optional. The number of times enabling status code appears. When a ratio is not used, the action is triggered only when the number of times the corresponding status code appears reaches the <strong>count_threshold</strong>. Valid values: <strong>2</strong> to <strong>50000</strong>.</li>
     * </ul>
     * </li>
     * <li><p><strong>statistics</strong>: String type, optional. The deduplication statistics. This parameter can be left empty. If it is left empty, deduplication is not performed. The structure is as follows:</p>
     * <ul>
     * <li><strong>mode</strong>: String type, required. Specifies whether to enable deduplication for statistics. Valid values:<ul>
     * <li><strong>count</strong>: no deduplication</li>
     * <li><strong>distinct</strong>: deduplication</li>
     * </ul>
     * </li>
     * <li><strong>field</strong>: String type, required. The statistical source for deduplication. Valid values: <strong>ip</strong>, <strong>header</strong>, and <strong>uri</strong>.</li>
     * <li><strong>header_name</strong>: String type, optional. The name of the field. This parameter is required only when the statistical source is <strong>header</strong>.</li>
     * </ul>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;action&quot;:&quot;block&quot;,&quot;name&quot;:&quot;trdsss&quot;,&quot;statistics&quot;:{&quot;mode&quot;:&quot;count&quot;,&quot;field&quot;:&quot;header&quot;,&quot;header_name&quot;:&quot;hahah&quot;},&quot;ratelimit&quot;:{&quot;interval&quot;:60,&quot;ttl&quot;:300,&quot;threshold&quot;:70,&quot;target&quot;:&quot;ip&quot;},&quot;status_code&quot;:{&quot;enabled&quot;:true,&quot;code&quot;:404,&quot;use_ratio&quot;:true,&quot;ratio_threshold&quot;:80,&quot;count_threshold&quot;:2},&quot;condition&quot;:[{&quot;field&quot;:&quot;ip&quot;,&quot;match_method&quot;:&quot;belong&quot;,&quot;content&quot;:&quot;1.1.1.1&quot;}]}]</p>
     */
    @NameInMap("RuleList")
    public String ruleList;

    public static ConfigWebCCRuleV2Request build(java.util.Map<String, ?> map) throws Exception {
        ConfigWebCCRuleV2Request self = new ConfigWebCCRuleV2Request();
        return TeaModel.build(map, self);
    }

    public ConfigWebCCRuleV2Request setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public ConfigWebCCRuleV2Request setExpires(Long expires) {
        this.expires = expires;
        return this;
    }
    public Long getExpires() {
        return this.expires;
    }

    public ConfigWebCCRuleV2Request setRuleList(String ruleList) {
        this.ruleList = ruleList;
        return this;
    }
    public String getRuleList() {
        return this.ruleList;
    }

}
