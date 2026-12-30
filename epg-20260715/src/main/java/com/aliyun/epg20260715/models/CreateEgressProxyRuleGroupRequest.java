// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class CreateEgressProxyRuleGroupRequest extends TeaModel {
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
     * <p>The description of the egress rule group. It must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
     * 
     * <strong>example:</strong>
     * <p>testEpg</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Specifies whether to perform only a dry run on the request. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: The system checks the request without creating the rule group. The system checks whether the required parameters are specified, the request format, and the service limits. If the request fails the check, the corresponding error is returned. If the request passes the check, the DryRunOperation error code is returned.</p>
     * </li>
     * <li><p><strong>false</strong> (default): The system sends a normal request. If the request passes the check, an HTTP 2xx status code is returned and the operation is performed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the egress IP address pool associated with the egress rule group.</p>
     * 
     * <strong>example:</strong>
     * <p>eppool-gw80d96a96ca0b00****</p>
     */
    @NameInMap("EgressProxyIpPoolId")
    public String egressProxyIpPoolId;

    /**
     * <p>The name of the egress rule group. The name must be 2 to 128 characters in length, and must start with a letter or Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testEpg</p>
     */
    @NameInMap("EgressProxyRuleGroupName")
    public String egressProxyRuleGroupName;

    /**
     * <p>The list of egress rules grouped by effective phase (PreDns, PreRequest, and PostResponse).</p>
     */
    @NameInMap("EgressProxyRules")
    public CreateEgressProxyRuleGroupRequestEgressProxyRules egressProxyRules;

    /**
     * <p>The forwarding policy.</p>
     */
    @NameInMap("ForwardPolicy")
    public CreateEgressProxyRuleGroupRequestForwardPolicy forwardPolicy;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-gw80bb6a94f835db****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateEgressProxyRuleGroupRequestTag> tag;

    public static CreateEgressProxyRuleGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateEgressProxyRuleGroupRequest self = new CreateEgressProxyRuleGroupRequest();
        return TeaModel.build(map, self);
    }

    public CreateEgressProxyRuleGroupRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateEgressProxyRuleGroupRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateEgressProxyRuleGroupRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public CreateEgressProxyRuleGroupRequest setEgressProxyIpPoolId(String egressProxyIpPoolId) {
        this.egressProxyIpPoolId = egressProxyIpPoolId;
        return this;
    }
    public String getEgressProxyIpPoolId() {
        return this.egressProxyIpPoolId;
    }

    public CreateEgressProxyRuleGroupRequest setEgressProxyRuleGroupName(String egressProxyRuleGroupName) {
        this.egressProxyRuleGroupName = egressProxyRuleGroupName;
        return this;
    }
    public String getEgressProxyRuleGroupName() {
        return this.egressProxyRuleGroupName;
    }

    public CreateEgressProxyRuleGroupRequest setEgressProxyRules(CreateEgressProxyRuleGroupRequestEgressProxyRules egressProxyRules) {
        this.egressProxyRules = egressProxyRules;
        return this;
    }
    public CreateEgressProxyRuleGroupRequestEgressProxyRules getEgressProxyRules() {
        return this.egressProxyRules;
    }

    public CreateEgressProxyRuleGroupRequest setForwardPolicy(CreateEgressProxyRuleGroupRequestForwardPolicy forwardPolicy) {
        this.forwardPolicy = forwardPolicy;
        return this;
    }
    public CreateEgressProxyRuleGroupRequestForwardPolicy getForwardPolicy() {
        return this.forwardPolicy;
    }

    public CreateEgressProxyRuleGroupRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateEgressProxyRuleGroupRequest setTag(java.util.List<CreateEgressProxyRuleGroupRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateEgressProxyRuleGroupRequestTag> getTag() {
        return this.tag;
    }

    public static class CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponseConditions extends TeaModel {
        /**
         * <p>The key of the matching condition. The value must match the effective phase of the rule and be used with the corresponding category of operator (ConditionOperator). Valid values:</p>
         * <ul>
         * <li><p><strong>request:SourceIp</strong>: The source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
         * </li>
         * <li><p><strong>request:DestinationDomain</strong>: The destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
         * </li>
         * <li><p><strong>request:Http:Uri</strong>: The URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:Method</strong>: The HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:UserAgent</strong>: The User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:ContentType</strong>: The Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:Header</strong>: The HTTP request header. Used with string operators. Supported in the PreRequest phase. When you use this key, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
         * </li>
         * <li><p><strong>request:Protocol</strong>: The request protocol. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>request:SourceIp</p>
         */
        @NameInMap("ConditionKey")
        public String conditionKey;

        /**
         * <p>The operator of the matching condition. It must be used with a condition key (ConditionKey). Valid values:</p>
         * <ul>
         * <li><p><strong>StringEquals</strong>: The string exactly matches.</p>
         * </li>
         * <li><p><strong>StringNotEquals</strong>: The string does not match.</p>
         * </li>
         * <li><p><strong>StringEqualsIgnoreCase</strong>: The string exactly matches regardless of case.</p>
         * </li>
         * <li><p><strong>StringNotEqualsIgnoreCase</strong>: The string does not match regardless of case.</p>
         * </li>
         * <li><p><strong>StringPrefixMatch</strong>: The string prefix matches.</p>
         * </li>
         * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: The string prefix matches regardless of case.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatch</strong>: The string prefix does not match.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: The string prefix does not match regardless of case.</p>
         * </li>
         * <li><p><strong>StringSuffixMatch</strong>: The string suffix matches.</p>
         * </li>
         * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: The string suffix matches regardless of case.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatch</strong>: The string suffix does not match.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: The string suffix does not match regardless of case.</p>
         * </li>
         * <li><p><strong>StringRegexMatch</strong>: The string matches the regular expression.</p>
         * </li>
         * <li><p><strong>StringRegexNotMatch</strong>: The string does not match the regular expression.</p>
         * </li>
         * <li><p><strong>StringWildcardMatch</strong>: The string matches the wildcard.</p>
         * </li>
         * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: The string matches the wildcard regardless of case.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatch</strong>: The string does not match the wildcard.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: The string does not match the wildcard regardless of case.</p>
         * </li>
         * <li><p><strong>IpAddress</strong>: The source IP address belongs to the specified IP address or CIDR block.</p>
         * </li>
         * <li><p><strong>NotIpAddress</strong>: The source IP address does not belong to the specified IP address or CIDR block.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>IpAddress</p>
         */
        @NameInMap("ConditionOperator")
        public String conditionOperator;

        /**
         * <p>The list of condition values.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ConditionValues")
        public java.util.List<String> conditionValues;

        public static CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponseConditions build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponseConditions self = new CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponseConditions();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponseConditions setConditionKey(String conditionKey) {
            this.conditionKey = conditionKey;
            return this;
        }
        public String getConditionKey() {
            return this.conditionKey;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponseConditions setConditionOperator(String conditionOperator) {
            this.conditionOperator = conditionOperator;
            return this;
        }
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponseConditions setConditionValues(java.util.List<String> conditionValues) {
            this.conditionValues = conditionValues;
            return this;
        }
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

    }

    public static class CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse extends TeaModel {
        /**
         * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
         * <ul>
         * <li><p><strong>Allow</strong>: Allows the traffic that matches the rule.</p>
         * </li>
         * <li><p><strong>Deny</strong>: Blocks the traffic that matches the rule.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator cannot be duplicated within the same rule.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Conditions")
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponseConditions> conditions;

        /**
         * <p>The description of the egress rule. The value must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The name of the egress rule. The name must be 2 to 128 characters in length, and must start with a letter or Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("EgressProxyRuleName")
        public String egressProxyRuleName;

        /**
         * <p>The priority of the egress rule within its phase. Valid values: 1 to 1000. A smaller value indicates a higher priority. Within the same phase of a rule group, the priority of rules cannot be duplicated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        public static CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse self = new CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse setConditions(java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponseConditions> conditions) {
            this.conditions = conditions;
            return this;
        }
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponseConditions> getConditions() {
            return this.conditions;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse setEgressProxyRuleName(String egressProxyRuleName) {
            this.egressProxyRuleName = egressProxyRuleName;
            return this;
        }
        public String getEgressProxyRuleName() {
            return this.egressProxyRuleName;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

    public static class CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDnsConditions extends TeaModel {
        /**
         * <p>The key of the matching condition. The value must match the effective phase of the rule and be used with the corresponding category of operator (ConditionOperator). Valid values:</p>
         * <ul>
         * <li><p><strong>request:SourceIp</strong>: The source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
         * </li>
         * <li><p><strong>request:DestinationDomain</strong>: The destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
         * </li>
         * <li><p><strong>request:Http:Uri</strong>: The URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:Method</strong>: The HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:UserAgent</strong>: The User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:ContentType</strong>: The Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:Header</strong>: The HTTP request header. Used with string operators. Supported in the PreRequest phase. When you use this key, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
         * </li>
         * <li><p><strong>request:Protocol</strong>: The request protocol. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>request:SourceIp</p>
         */
        @NameInMap("ConditionKey")
        public String conditionKey;

        /**
         * <p>The operator of the matching condition. It must be used with a condition key (ConditionKey). Valid values:</p>
         * <ul>
         * <li><p><strong>StringEquals</strong>: The string exactly matches.</p>
         * </li>
         * <li><p><strong>StringNotEquals</strong>: The string does not match.</p>
         * </li>
         * <li><p><strong>StringEqualsIgnoreCase</strong>: The string exactly matches regardless of case.</p>
         * </li>
         * <li><p><strong>StringNotEqualsIgnoreCase</strong>: The string does not match regardless of case.</p>
         * </li>
         * <li><p><strong>StringPrefixMatch</strong>: The string prefix matches.</p>
         * </li>
         * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: The string prefix matches regardless of case.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatch</strong>: The string prefix does not match.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: The string prefix does not match regardless of case.</p>
         * </li>
         * <li><p><strong>StringSuffixMatch</strong>: The string suffix matches.</p>
         * </li>
         * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: The string suffix matches regardless of case.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatch</strong>: The string suffix does not match.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: The string suffix does not match regardless of case.</p>
         * </li>
         * <li><p><strong>StringRegexMatch</strong>: The string matches the regular expression.</p>
         * </li>
         * <li><p><strong>StringRegexNotMatch</strong>: The string does not match the regular expression.</p>
         * </li>
         * <li><p><strong>StringWildcardMatch</strong>: The string matches the wildcard.</p>
         * </li>
         * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: The string matches the wildcard regardless of case.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatch</strong>: The string does not match the wildcard.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: The string does not match the wildcard regardless of case.</p>
         * </li>
         * <li><p><strong>IpAddress</strong>: The source IP address belongs to the specified IP address or CIDR block.</p>
         * </li>
         * <li><p><strong>NotIpAddress</strong>: The source IP address does not belong to the specified IP address or CIDR block.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>IpAddress</p>
         */
        @NameInMap("ConditionOperator")
        public String conditionOperator;

        /**
         * <p>The list of condition values.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ConditionValues")
        public java.util.List<String> conditionValues;

        public static CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDnsConditions build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDnsConditions self = new CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDnsConditions();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDnsConditions setConditionKey(String conditionKey) {
            this.conditionKey = conditionKey;
            return this;
        }
        public String getConditionKey() {
            return this.conditionKey;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDnsConditions setConditionOperator(String conditionOperator) {
            this.conditionOperator = conditionOperator;
            return this;
        }
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDnsConditions setConditionValues(java.util.List<String> conditionValues) {
            this.conditionValues = conditionValues;
            return this;
        }
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

    }

    public static class CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns extends TeaModel {
        /**
         * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
         * <ul>
         * <li><p><strong>Allow</strong>: Allows the traffic that matches the rule.</p>
         * </li>
         * <li><p><strong>Deny</strong>: Blocks the traffic that matches the rule.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator cannot be duplicated within the same rule.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Conditions")
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDnsConditions> conditions;

        /**
         * <p>The description of the egress rule. The description must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The name of the egress rule. The name must be 2 to 128 characters in length, and must start with a letter or Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("EgressProxyRuleName")
        public String egressProxyRuleName;

        /**
         * <p>The priority of the egress rule within its phase. Valid values: 1 to 1000. A smaller value indicates a higher priority. Within the same phase of a rule group, the priority of rules cannot be duplicated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        public static CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns self = new CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns setConditions(java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDnsConditions> conditions) {
            this.conditions = conditions;
            return this;
        }
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDnsConditions> getConditions() {
            return this.conditions;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns setEgressProxyRuleName(String egressProxyRuleName) {
            this.egressProxyRuleName = egressProxyRuleName;
            return this;
        }
        public String getEgressProxyRuleName() {
            return this.egressProxyRuleName;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

    public static class CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequestConditions extends TeaModel {
        /**
         * <p>The key of the matching condition. The value must match the effective phase of the rule and be used with the corresponding category of operator (ConditionOperator). Valid values:</p>
         * <ul>
         * <li><p><strong>request:SourceIp</strong>: The source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
         * </li>
         * <li><p><strong>request:DestinationDomain</strong>: The destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
         * </li>
         * <li><p><strong>request:Http:Uri</strong>: The URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:Method</strong>: The HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:UserAgent</strong>: The User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:ContentType</strong>: The Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
         * </li>
         * <li><p><strong>request:Http:Header</strong>: The HTTP request header. Used with string operators. Supported in the PreRequest phase. When you use this key, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
         * </li>
         * <li><p><strong>request:Protocol</strong>: The request protocol. Used with string operators. Supported in the PreRequest phase.</p>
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
         * <p>The operator of the matching condition. It must be used with a condition key (ConditionKey). Valid values:</p>
         * <ul>
         * <li><p><strong>StringEquals</strong>: The string exactly matches.</p>
         * </li>
         * <li><p><strong>StringNotEquals</strong>: The string does not match.</p>
         * </li>
         * <li><p><strong>StringEqualsIgnoreCase</strong>: The string exactly matches regardless of case.</p>
         * </li>
         * <li><p><strong>StringNotEqualsIgnoreCase</strong>: The string does not match regardless of case.</p>
         * </li>
         * <li><p><strong>StringPrefixMatch</strong>: The string prefix matches.</p>
         * </li>
         * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: The string prefix matches regardless of case.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatch</strong>: The string prefix does not match.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: The string prefix does not match regardless of case.</p>
         * </li>
         * <li><p><strong>StringSuffixMatch</strong>: The string suffix matches.</p>
         * </li>
         * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: The string suffix matches regardless of case.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatch</strong>: The string suffix does not match.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: The string suffix does not match regardless of case.</p>
         * </li>
         * <li><p><strong>StringRegexMatch</strong>: The string matches the regular expression.</p>
         * </li>
         * <li><p><strong>StringRegexNotMatch</strong>: The string does not match the regular expression.</p>
         * </li>
         * <li><p><strong>StringWildcardMatch</strong>: The string matches the wildcard.</p>
         * </li>
         * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: The string matches the wildcard regardless of case.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatch</strong>: The string does not match the wildcard.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: The string does not match the wildcard regardless of case.</p>
         * </li>
         * <li><p><strong>IpAddress</strong>: The source IP address belongs to the specified IP address or CIDR block.</p>
         * </li>
         * <li><p><strong>NotIpAddress</strong>: The source IP address does not belong to the specified IP address or CIDR block.</p>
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

        public static CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequestConditions build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequestConditions self = new CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequestConditions();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequestConditions setConditionKey(String conditionKey) {
            this.conditionKey = conditionKey;
            return this;
        }
        public String getConditionKey() {
            return this.conditionKey;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequestConditions setConditionOperator(String conditionOperator) {
            this.conditionOperator = conditionOperator;
            return this;
        }
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequestConditions setConditionValues(java.util.List<String> conditionValues) {
            this.conditionValues = conditionValues;
            return this;
        }
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

    }

    public static class CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest extends TeaModel {
        /**
         * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
         * <ul>
         * <li><p><strong>Allow</strong>: Allows the traffic that matches the rule.</p>
         * </li>
         * <li><p><strong>Deny</strong>: Blocks the traffic that matches the rule.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator cannot be duplicated within the same rule.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Conditions")
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequestConditions> conditions;

        /**
         * <p>The description of the egress rule. The description must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The name of the egress rule. The name must be 2 to 128 characters in length, and must start with a letter or Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("EgressProxyRuleName")
        public String egressProxyRuleName;

        /**
         * <p>The priority of the egress rule within its phase. Valid values: 1 to 1000. A smaller value indicates a higher priority. Within the same phase of a rule group, the priority of rules cannot be duplicated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        public static CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest self = new CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest setConditions(java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequestConditions> conditions) {
            this.conditions = conditions;
            return this;
        }
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequestConditions> getConditions() {
            return this.conditions;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest setEgressProxyRuleName(String egressProxyRuleName) {
            this.egressProxyRuleName = egressProxyRuleName;
            return this;
        }
        public String getEgressProxyRuleName() {
            return this.egressProxyRuleName;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

    public static class CreateEgressProxyRuleGroupRequestEgressProxyRules extends TeaModel {
        /**
         * <p>The list of rules for the PostResponse phase (after the response is returned).</p>
         */
        @NameInMap("PostResponse")
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse> postResponse;

        /**
         * <p>The list of rules for the PreDns phase (before DNS resolution).</p>
         */
        @NameInMap("PreDns")
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns> preDns;

        /**
         * <p>The list of rules for the PreRequest stage (before request forwarding).</p>
         */
        @NameInMap("PreRequest")
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest> preRequest;

        public static CreateEgressProxyRuleGroupRequestEgressProxyRules build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyRuleGroupRequestEgressProxyRules self = new CreateEgressProxyRuleGroupRequestEgressProxyRules();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRules setPostResponse(java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse> postResponse) {
            this.postResponse = postResponse;
            return this;
        }
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPostResponse> getPostResponse() {
            return this.postResponse;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRules setPreDns(java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns> preDns) {
            this.preDns = preDns;
            return this;
        }
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreDns> getPreDns() {
            return this.preDns;
        }

        public CreateEgressProxyRuleGroupRequestEgressProxyRules setPreRequest(java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest> preRequest) {
            this.preRequest = preRequest;
            return this;
        }
        public java.util.List<CreateEgressProxyRuleGroupRequestEgressProxyRulesPreRequest> getPreRequest() {
            return this.preRequest;
        }

    }

    public static class CreateEgressProxyRuleGroupRequestForwardPolicyUpstreamProxies extends TeaModel {
        /**
         * <p>The ID of the upstream proxy. When UpstreamProxies is specified, this ID must be provided for each list item.</p>
         * 
         * <strong>example:</strong>
         * <p>epus-bp1ab2cd3ef4gh****</p>
         */
        @NameInMap("EgressProxyUpstreamId")
        public String egressProxyUpstreamId;

        public static CreateEgressProxyRuleGroupRequestForwardPolicyUpstreamProxies build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyRuleGroupRequestForwardPolicyUpstreamProxies self = new CreateEgressProxyRuleGroupRequestForwardPolicyUpstreamProxies();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyRuleGroupRequestForwardPolicyUpstreamProxies setEgressProxyUpstreamId(String egressProxyUpstreamId) {
            this.egressProxyUpstreamId = egressProxyUpstreamId;
            return this;
        }
        public String getEgressProxyUpstreamId() {
            return this.egressProxyUpstreamId;
        }

    }

    public static class CreateEgressProxyRuleGroupRequestForwardPolicy extends TeaModel {
        /**
         * <p>Required when ForwardPolicy is specified. Direct indicates direct forwarding, and UpstreamProxy indicates forwarding through an upstream proxy.</p>
         * 
         * <strong>example:</strong>
         * <p>Direct</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The list of associated upstream proxies. This parameter is required when Mode is set to UpstreamProxy and must not be specified when Mode is set to Direct.</p>
         */
        @NameInMap("UpstreamProxies")
        public java.util.List<CreateEgressProxyRuleGroupRequestForwardPolicyUpstreamProxies> upstreamProxies;

        public static CreateEgressProxyRuleGroupRequestForwardPolicy build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyRuleGroupRequestForwardPolicy self = new CreateEgressProxyRuleGroupRequestForwardPolicy();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyRuleGroupRequestForwardPolicy setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public CreateEgressProxyRuleGroupRequestForwardPolicy setUpstreamProxies(java.util.List<CreateEgressProxyRuleGroupRequestForwardPolicyUpstreamProxies> upstreamProxies) {
            this.upstreamProxies = upstreamProxies;
            return this;
        }
        public java.util.List<CreateEgressProxyRuleGroupRequestForwardPolicyUpstreamProxies> getUpstreamProxies() {
            return this.upstreamProxies;
        }

    }

    public static class CreateEgressProxyRuleGroupRequestTag extends TeaModel {
        /**
         * <p>The tag key. It can be up to 128 characters in length, cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>testKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value. It can be up to 256 characters in length and cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>testValue</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEgressProxyRuleGroupRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyRuleGroupRequestTag self = new CreateEgressProxyRuleGroupRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyRuleGroupRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateEgressProxyRuleGroupRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
