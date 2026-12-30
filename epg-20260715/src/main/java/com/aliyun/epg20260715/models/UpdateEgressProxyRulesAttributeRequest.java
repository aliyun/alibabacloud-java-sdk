// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class UpdateEgressProxyRulesAttributeRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request.</p>
     * <p>You can use the client to generate the value, but you must ensure that it is unique among different requests. The ClientToken parameter can contain only ASCII characters.</p>
     * <blockquote>
     * <p>Note If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId of each API request is different.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>5A2CFF0E-5718-45B5-9D4D-70B******</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to perform only a dry run on the request. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: performs a dry run and does not update the rules. The system checks whether required parameters are specified, the request format is valid, and the service limits are met. If the request fails the dry run, an error message is returned. If the request passes the dry run, the DryRunOperation error code is returned.</p>
     * </li>
     * <li><p><strong>false</strong> (default): performs a normal request. If the request passes the dry run, an HTTP 2xx status code is returned and the operation is performed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the egress rule group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>eprg-gw80bb6a95380edb****</p>
     */
    @NameInMap("EgressProxyRuleGroupId")
    public String egressProxyRuleGroupId;

    /**
     * <p>The list of egress proxy rules.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("EgressProxyRules")
    public java.util.List<UpdateEgressProxyRulesAttributeRequestEgressProxyRules> egressProxyRules;

    public static UpdateEgressProxyRulesAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateEgressProxyRulesAttributeRequest self = new UpdateEgressProxyRulesAttributeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateEgressProxyRulesAttributeRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateEgressProxyRulesAttributeRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public UpdateEgressProxyRulesAttributeRequest setEgressProxyRuleGroupId(String egressProxyRuleGroupId) {
        this.egressProxyRuleGroupId = egressProxyRuleGroupId;
        return this;
    }
    public String getEgressProxyRuleGroupId() {
        return this.egressProxyRuleGroupId;
    }

    public UpdateEgressProxyRulesAttributeRequest setEgressProxyRules(java.util.List<UpdateEgressProxyRulesAttributeRequestEgressProxyRules> egressProxyRules) {
        this.egressProxyRules = egressProxyRules;
        return this;
    }
    public java.util.List<UpdateEgressProxyRulesAttributeRequestEgressProxyRules> getEgressProxyRules() {
        return this.egressProxyRules;
    }

    public static class UpdateEgressProxyRulesAttributeRequestEgressProxyRulesAddConditions extends TeaModel {
        /**
         * <p>The key of the match condition. The value must match the effective phase of the rule and be used with the corresponding category of operator. Valid values:</p>
         * <ul>
         * <li><p><strong>request:SourceIp</strong>: the source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
         * </li>
         * <li><p><strong>request:DestinationDomain</strong>: the destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
         * </li>
         * <li><p><strong>request:Http:Uri</strong>: the URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:Method</strong>: the HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:UserAgent</strong>: the User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:ContentType</strong>: the Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:Header</strong>: the HTTP request header. Used with string operators. Supported in the PreRequest phase. When used, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
         * </li>
         * <li><p><strong>request:Protocol</strong>: the request protocol. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>request:DestinationDomain</p>
         */
        @NameInMap("ConditionKey")
        public String conditionKey;

        /**
         * <p>The operator of the match condition. Must be used with a condition key. Valid values:</p>
         * <ul>
         * <li><p><strong>StringEquals</strong>: exact string match.</p>
         * </li>
         * <li><p><strong>StringNotEquals</strong>: string not equal.</p>
         * </li>
         * <li><p><strong>StringEqualsIgnoreCase</strong>: case-insensitive exact string match.</p>
         * </li>
         * <li><p><strong>StringNotEqualsIgnoreCase</strong>: case-insensitive string not equal.</p>
         * </li>
         * <li><p><strong>StringPrefixMatch</strong>: string prefix match.</p>
         * </li>
         * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: case-insensitive string prefix match.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatch</strong>: string prefix not match.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: case-insensitive string prefix not match.</p>
         * </li>
         * <li><p><strong>StringSuffixMatch</strong>: string suffix match.</p>
         * </li>
         * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: case-insensitive string suffix match.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatch</strong>: string suffix not match.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: case-insensitive string suffix not match.</p>
         * </li>
         * <li><p><strong>StringRegexMatch</strong>: string regular expression match.</p>
         * </li>
         * <li><p><strong>StringRegexNotMatch</strong>: string regular expression not match.</p>
         * </li>
         * <li><p><strong>StringWildcardMatch</strong>: string wildcard match.</p>
         * </li>
         * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: case-insensitive string wildcard match.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatch</strong>: string wildcard not match.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: case-insensitive string wildcard not match.</p>
         * </li>
         * <li><p><strong>IpAddress</strong>: the source IP address belongs to the specified IP address or CIDR block.</p>
         * </li>
         * <li><p><strong>NotIpAddress</strong>: the source IP address does not belong to the specified IP address or CIDR block.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>StringEquals</p>
         */
        @NameInMap("ConditionOperator")
        public String conditionOperator;

        /**
         * <p>The list of condition values.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ConditionValues")
        public java.util.List<String> conditionValues;

        public static UpdateEgressProxyRulesAttributeRequestEgressProxyRulesAddConditions build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyRulesAttributeRequestEgressProxyRulesAddConditions self = new UpdateEgressProxyRulesAttributeRequestEgressProxyRulesAddConditions();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRulesAddConditions setConditionKey(String conditionKey) {
            this.conditionKey = conditionKey;
            return this;
        }
        public String getConditionKey() {
            return this.conditionKey;
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRulesAddConditions setConditionOperator(String conditionOperator) {
            this.conditionOperator = conditionOperator;
            return this;
        }
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRulesAddConditions setConditionValues(java.util.List<String> conditionValues) {
            this.conditionValues = conditionValues;
            return this;
        }
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

    }

    public static class UpdateEgressProxyRulesAttributeRequestEgressProxyRulesRemoveConditions extends TeaModel {
        /**
         * <p>The key of the match condition. The value must match the effective phase of the rule and be used with the corresponding category of operator. Valid values:</p>
         * <ul>
         * <li><p><strong>request:SourceIp</strong>: the source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
         * </li>
         * <li><p><strong>request:DestinationDomain</strong>: the destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
         * </li>
         * <li><p><strong>request:Http:Uri</strong>: the URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:Method</strong>: the HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:UserAgent</strong>: the User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:ContentType</strong>: the Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:Header</strong>: the HTTP request header. Used with string operators. Supported in the PreRequest phase. When used, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
         * </li>
         * <li><p><strong>request:Protocol</strong>: the request protocol. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>request:DestinationDomain</p>
         */
        @NameInMap("ConditionKey")
        public String conditionKey;

        /**
         * <p>The operator of the match condition. Must be used with a condition key. Valid values:</p>
         * <ul>
         * <li><p><strong>StringEquals</strong>: exact string match.</p>
         * </li>
         * <li><p><strong>StringNotEquals</strong>: string not equal.</p>
         * </li>
         * <li><p><strong>StringEqualsIgnoreCase</strong>: case-insensitive exact string match.</p>
         * </li>
         * <li><p><strong>StringNotEqualsIgnoreCase</strong>: case-insensitive string not equal.</p>
         * </li>
         * <li><p><strong>StringPrefixMatch</strong>: string prefix match.</p>
         * </li>
         * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: case-insensitive string prefix match.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatch</strong>: string prefix not match.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: case-insensitive string prefix not match.</p>
         * </li>
         * <li><p><strong>StringSuffixMatch</strong>: string suffix match.</p>
         * </li>
         * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: case-insensitive string suffix match.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatch</strong>: string suffix not match.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: case-insensitive string suffix not match.</p>
         * </li>
         * <li><p><strong>StringRegexMatch</strong>: string regular expression match.</p>
         * </li>
         * <li><p><strong>StringRegexNotMatch</strong>: string regular expression not match.</p>
         * </li>
         * <li><p><strong>StringWildcardMatch</strong>: string wildcard match.</p>
         * </li>
         * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: case-insensitive string wildcard match.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatch</strong>: string wildcard not match.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: case-insensitive string wildcard not match.</p>
         * </li>
         * <li><p><strong>IpAddress</strong>: the source IP address belongs to the specified IP address or CIDR block.</p>
         * </li>
         * <li><p><strong>NotIpAddress</strong>: the source IP address does not belong to the specified IP address or CIDR block.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>StringEquals</p>
         */
        @NameInMap("ConditionOperator")
        public String conditionOperator;

        /**
         * <p>The list of condition values.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ConditionValues")
        public java.util.List<String> conditionValues;

        public static UpdateEgressProxyRulesAttributeRequestEgressProxyRulesRemoveConditions build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyRulesAttributeRequestEgressProxyRulesRemoveConditions self = new UpdateEgressProxyRulesAttributeRequestEgressProxyRulesRemoveConditions();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRulesRemoveConditions setConditionKey(String conditionKey) {
            this.conditionKey = conditionKey;
            return this;
        }
        public String getConditionKey() {
            return this.conditionKey;
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRulesRemoveConditions setConditionOperator(String conditionOperator) {
            this.conditionOperator = conditionOperator;
            return this;
        }
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRulesRemoveConditions setConditionValues(java.util.List<String> conditionValues) {
            this.conditionValues = conditionValues;
            return this;
        }
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

    }

    public static class UpdateEgressProxyRulesAttributeRequestEgressProxyRules extends TeaModel {
        /**
         * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
         * <ul>
         * <li><p><strong>Allow</strong>: allows the traffic that matches the rule.</p>
         * </li>
         * <li><p><strong>Deny</strong>: blocks the traffic that matches the rule.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>The list of match conditions added to the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues).</p>
         */
        @NameInMap("AddConditions")
        public java.util.List<UpdateEgressProxyRulesAttributeRequestEgressProxyRulesAddConditions> addConditions;

        /**
         * <p>The description of the egress proxy rule.
         * The description must be 2 to 256 characters in length. It can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the egress proxy rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>epr-gw80bb6a91dbb775****</p>
         */
        @NameInMap("EgressProxyRuleId")
        public String egressProxyRuleId;

        /**
         * <p>The name of the egress proxy rule. The name must be 2 to 128 characters in length. It must start with a letter or a Chinese character and can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("EgressProxyRuleName")
        public String egressProxyRuleName;

        /**
         * <p>The priority of the egress proxy rule within its phase. Valid values: 1 to 1000. A smaller value indicates a higher priority. Rule priorities must be unique within the same phase of a rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        /**
         * <p>The list of match conditions removed from the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues).</p>
         */
        @NameInMap("RemoveConditions")
        public java.util.List<UpdateEgressProxyRulesAttributeRequestEgressProxyRulesRemoveConditions> removeConditions;

        public static UpdateEgressProxyRulesAttributeRequestEgressProxyRules build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyRulesAttributeRequestEgressProxyRules self = new UpdateEgressProxyRulesAttributeRequestEgressProxyRules();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRules setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRules setAddConditions(java.util.List<UpdateEgressProxyRulesAttributeRequestEgressProxyRulesAddConditions> addConditions) {
            this.addConditions = addConditions;
            return this;
        }
        public java.util.List<UpdateEgressProxyRulesAttributeRequestEgressProxyRulesAddConditions> getAddConditions() {
            return this.addConditions;
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRules setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRules setEgressProxyRuleId(String egressProxyRuleId) {
            this.egressProxyRuleId = egressProxyRuleId;
            return this;
        }
        public String getEgressProxyRuleId() {
            return this.egressProxyRuleId;
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRules setEgressProxyRuleName(String egressProxyRuleName) {
            this.egressProxyRuleName = egressProxyRuleName;
            return this;
        }
        public String getEgressProxyRuleName() {
            return this.egressProxyRuleName;
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRules setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public UpdateEgressProxyRulesAttributeRequestEgressProxyRules setRemoveConditions(java.util.List<UpdateEgressProxyRulesAttributeRequestEgressProxyRulesRemoveConditions> removeConditions) {
            this.removeConditions = removeConditions;
            return this;
        }
        public java.util.List<UpdateEgressProxyRulesAttributeRequestEgressProxyRulesRemoveConditions> getRemoveConditions() {
            return this.removeConditions;
        }

    }

}
