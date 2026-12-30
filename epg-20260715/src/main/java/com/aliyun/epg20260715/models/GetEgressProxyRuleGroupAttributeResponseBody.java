// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class GetEgressProxyRuleGroupAttributeResponseBody extends TeaModel {
    /**
     * <p>The time when the egress rule group was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-10-16T15:34:56Z</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The description of the egress proxy rule group. The description must be 2 to 256 characters in length, and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
     * 
     * <strong>example:</strong>
     * <p>testEpg</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the egress IP pool associated with the egress proxy rule group.</p>
     * 
     * <strong>example:</strong>
     * <p>eppool-gw80d96a96ca0b00****</p>
     */
    @NameInMap("EgressProxyIpPoolId")
    public String egressProxyIpPoolId;

    /**
     * <p>The ID of the egress proxy rule group.</p>
     * 
     * <strong>example:</strong>
     * <p>eprg-uf60966a9633667c****</p>
     */
    @NameInMap("EgressProxyRuleGroupId")
    public String egressProxyRuleGroupId;

    /**
     * <p>The name of the egress proxy rule group. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>testEpg</p>
     */
    @NameInMap("EgressProxyRuleGroupName")
    public String egressProxyRuleGroupName;

    /**
     * <p>The list of egress proxy rules. The rules are grouped by effective phase and sorted by priority in ascending order within the same phase.</p>
     */
    @NameInMap("EgressProxyRules")
    public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRules egressProxyRules;

    /**
     * <p>The forwarding policy. This field is not returned when the forwarding mode is Direct and no upstream proxy is associated.</p>
     */
    @NameInMap("ForwardPolicy")
    public GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicy forwardPolicy;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>01A05AB5-5BED-56ED-8EE9-304FBC2F8537</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmzvr2nr****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The status of the egress rule group. Valid values:</p>
     * <ul>
     * <li><p><strong>Provisioning</strong>: creating</p>
     * </li>
     * <li><p><strong>Available</strong>: available</p>
     * </li>
     * <li><p><strong>Configuring</strong>: changing specifications</p>
     * </li>
     * <li><p><strong>Attaching</strong>: attaching</p>
     * </li>
     * <li><p><strong>Detaching</strong>: detaching</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Available</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The tags of the egress rule group.</p>
     */
    @NameInMap("Tags")
    public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyTags> tags;

    public static GetEgressProxyRuleGroupAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEgressProxyRuleGroupAttributeResponseBody self = new GetEgressProxyRuleGroupAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setEgressProxyIpPoolId(String egressProxyIpPoolId) {
        this.egressProxyIpPoolId = egressProxyIpPoolId;
        return this;
    }
    public String getEgressProxyIpPoolId() {
        return this.egressProxyIpPoolId;
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setEgressProxyRuleGroupId(String egressProxyRuleGroupId) {
        this.egressProxyRuleGroupId = egressProxyRuleGroupId;
        return this;
    }
    public String getEgressProxyRuleGroupId() {
        return this.egressProxyRuleGroupId;
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setEgressProxyRuleGroupName(String egressProxyRuleGroupName) {
        this.egressProxyRuleGroupName = egressProxyRuleGroupName;
        return this;
    }
    public String getEgressProxyRuleGroupName() {
        return this.egressProxyRuleGroupName;
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setEgressProxyRules(GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRules egressProxyRules) {
        this.egressProxyRules = egressProxyRules;
        return this;
    }
    public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRules getEgressProxyRules() {
        return this.egressProxyRules;
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setForwardPolicy(GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicy forwardPolicy) {
        this.forwardPolicy = forwardPolicy;
        return this;
    }
    public GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicy getForwardPolicy() {
        return this.forwardPolicy;
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetEgressProxyRuleGroupAttributeResponseBody setTags(java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyTags> getTags() {
        return this.tags;
    }

    public static class GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponseConditions extends TeaModel {
        /**
         * <p>The key of the matching condition. The value must match the effective phase of the rule and be used with the corresponding category of operator (ConditionOperator). Valid values:</p>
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
         * 
         * <strong>example:</strong>
         * <p>request:DestinationDomain</p>
         */
        @NameInMap("ConditionKey")
        public String conditionKey;

        /**
         * <p>The operator of the matching condition. Must be used with a condition key (ConditionKey). Valid values:</p>
         * <ul>
         * <li><p><strong>StringEquals</strong>: exact string equality.</p>
         * </li>
         * <li><p><strong>StringNotEquals</strong>: string inequality.</p>
         * </li>
         * <li><p><strong>StringEqualsIgnoreCase</strong>: case-insensitive exact string equality.</p>
         * </li>
         * <li><p><strong>StringNotEqualsIgnoreCase</strong>: case-insensitive string inequality.</p>
         * </li>
         * <li><p><strong>StringPrefixMatch</strong>: string prefix match.</p>
         * </li>
         * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: case-insensitive string prefix match.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatch</strong>: string prefix mismatch.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: case-insensitive string prefix mismatch.</p>
         * </li>
         * <li><p><strong>StringSuffixMatch</strong>: string suffix match.</p>
         * </li>
         * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: case-insensitive string suffix match.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatch</strong>: string suffix mismatch.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: case-insensitive string suffix mismatch.</p>
         * </li>
         * <li><p><strong>StringRegexMatch</strong>: string regular expression match.</p>
         * </li>
         * <li><p><strong>StringRegexNotMatch</strong>: string regular expression mismatch.</p>
         * </li>
         * <li><p><strong>StringWildcardMatch</strong>: string wildcard match.</p>
         * </li>
         * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: case-insensitive string wildcard match.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatch</strong>: string wildcard mismatch.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: case-insensitive string wildcard mismatch.</p>
         * </li>
         * <li><p><strong>IpAddress</strong>: the source IP address belongs to the specified IP address or CIDR block.</p>
         * </li>
         * <li><p><strong>NotIpAddress</strong>: the source IP address does not belong to the specified IP address or CIDR block.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>StringEquals</p>
         */
        @NameInMap("ConditionOperator")
        public String conditionOperator;

        /**
         * <p>The list of condition values.</p>
         */
        @NameInMap("ConditionValues")
        public java.util.List<String> conditionValues;

        public static GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponseConditions build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponseConditions self = new GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponseConditions();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponseConditions setConditionKey(String conditionKey) {
            this.conditionKey = conditionKey;
            return this;
        }
        public String getConditionKey() {
            return this.conditionKey;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponseConditions setConditionOperator(String conditionOperator) {
            this.conditionOperator = conditionOperator;
            return this;
        }
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponseConditions setConditionValues(java.util.List<String> conditionValues) {
            this.conditionValues = conditionValues;
            return this;
        }
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

    }

    public static class GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse extends TeaModel {
        /**
         * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
         * <ul>
         * <li><p><strong>Allow</strong>: allows the traffic that matches the rule to pass through.</p>
         * </li>
         * <li><p><strong>Deny</strong>: denies the traffic that matches the rule.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator must be unique within the same rule.</p>
         */
        @NameInMap("Conditions")
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponseConditions> conditions;

        /**
         * <p>The time when the egress proxy rule was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-15T11:58:34Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the egress proxy rule. The description must be 2 to 256 characters in length, and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the egress proxy rule.</p>
         * 
         * <strong>example:</strong>
         * <p>epr-gw80bb6a91dbb775****</p>
         */
        @NameInMap("EgressProxyRuleId")
        public String egressProxyRuleId;

        /**
         * <p>The name of the egress proxy rule. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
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
         * <p>3</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        public static GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse self = new GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse setConditions(java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponseConditions> conditions) {
            this.conditions = conditions;
            return this;
        }
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponseConditions> getConditions() {
            return this.conditions;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse setEgressProxyRuleId(String egressProxyRuleId) {
            this.egressProxyRuleId = egressProxyRuleId;
            return this;
        }
        public String getEgressProxyRuleId() {
            return this.egressProxyRuleId;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse setEgressProxyRuleName(String egressProxyRuleName) {
            this.egressProxyRuleName = egressProxyRuleName;
            return this;
        }
        public String getEgressProxyRuleName() {
            return this.egressProxyRuleName;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

    public static class GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDnsConditions extends TeaModel {
        /**
         * <p>The key of the matching condition. The value must match the effective phase of the rule and be used with the corresponding category of operator (ConditionOperator). Valid values:</p>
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
         * 
         * <strong>example:</strong>
         * <p>request:DestinationDomain</p>
         */
        @NameInMap("ConditionKey")
        public String conditionKey;

        /**
         * <p>The operator of the matching condition. Must be used with a condition key (ConditionKey). Valid values:</p>
         * <ul>
         * <li><p><strong>StringEquals</strong>: exact string equality.</p>
         * </li>
         * <li><p><strong>StringNotEquals</strong>: string inequality.</p>
         * </li>
         * <li><p><strong>StringEqualsIgnoreCase</strong>: case-insensitive exact string equality.</p>
         * </li>
         * <li><p><strong>StringNotEqualsIgnoreCase</strong>: case-insensitive string inequality.</p>
         * </li>
         * <li><p><strong>StringPrefixMatch</strong>: string prefix match.</p>
         * </li>
         * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: case-insensitive string prefix match.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatch</strong>: string prefix mismatch.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: case-insensitive string prefix mismatch.</p>
         * </li>
         * <li><p><strong>StringSuffixMatch</strong>: string suffix match.</p>
         * </li>
         * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: case-insensitive string suffix match.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatch</strong>: string suffix mismatch.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: case-insensitive string suffix mismatch.</p>
         * </li>
         * <li><p><strong>StringRegexMatch</strong>: string regular expression match.</p>
         * </li>
         * <li><p><strong>StringRegexNotMatch</strong>: string regular expression mismatch.</p>
         * </li>
         * <li><p><strong>StringWildcardMatch</strong>: string wildcard match.</p>
         * </li>
         * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: case-insensitive string wildcard match.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatch</strong>: string wildcard mismatch.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: case-insensitive string wildcard mismatch.</p>
         * </li>
         * <li><p><strong>IpAddress</strong>: the source IP address belongs to the specified IP address or CIDR block.</p>
         * </li>
         * <li><p><strong>NotIpAddress</strong>: the source IP address does not belong to the specified IP address or CIDR block.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>StringEquals</p>
         */
        @NameInMap("ConditionOperator")
        public String conditionOperator;

        /**
         * <p>The list of condition values.</p>
         */
        @NameInMap("ConditionValues")
        public java.util.List<String> conditionValues;

        public static GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDnsConditions build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDnsConditions self = new GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDnsConditions();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDnsConditions setConditionKey(String conditionKey) {
            this.conditionKey = conditionKey;
            return this;
        }
        public String getConditionKey() {
            return this.conditionKey;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDnsConditions setConditionOperator(String conditionOperator) {
            this.conditionOperator = conditionOperator;
            return this;
        }
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDnsConditions setConditionValues(java.util.List<String> conditionValues) {
            this.conditionValues = conditionValues;
            return this;
        }
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

    }

    public static class GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns extends TeaModel {
        /**
         * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
         * <ul>
         * <li><p><strong>Allow</strong>: allows the traffic that matches the rule to pass through.</p>
         * </li>
         * <li><p><strong>Deny</strong>: denies the traffic that matches the rule.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator must be unique within the same rule.</p>
         */
        @NameInMap("Conditions")
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDnsConditions> conditions;

        /**
         * <p>The time when the egress proxy rule was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-08-19T03:34:29Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the egress proxy rule. The description must be 2 to 256 characters in length, and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the egress proxy rule.</p>
         * 
         * <strong>example:</strong>
         * <p>epr-gw80bb6a91dbb775****</p>
         */
        @NameInMap("EgressProxyRuleId")
        public String egressProxyRuleId;

        /**
         * <p>The name of the egress proxy rule. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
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
         * <p>1</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        public static GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns self = new GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns setConditions(java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDnsConditions> conditions) {
            this.conditions = conditions;
            return this;
        }
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDnsConditions> getConditions() {
            return this.conditions;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns setEgressProxyRuleId(String egressProxyRuleId) {
            this.egressProxyRuleId = egressProxyRuleId;
            return this;
        }
        public String getEgressProxyRuleId() {
            return this.egressProxyRuleId;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns setEgressProxyRuleName(String egressProxyRuleName) {
            this.egressProxyRuleName = egressProxyRuleName;
            return this;
        }
        public String getEgressProxyRuleName() {
            return this.egressProxyRuleName;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

    public static class GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequestConditions extends TeaModel {
        /**
         * <p>The key of the matching condition. The value must match the effective phase of the rule and be used with the corresponding category of operator (ConditionOperator). Valid values:</p>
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
         * 
         * <strong>example:</strong>
         * <p>request:DestinationDomain</p>
         */
        @NameInMap("ConditionKey")
        public String conditionKey;

        /**
         * <p>The operator of the matching condition. Must be used with a condition key (ConditionKey). Valid values:</p>
         * <ul>
         * <li><p><strong>StringEquals</strong>: exact string equality.</p>
         * </li>
         * <li><p><strong>StringNotEquals</strong>: string inequality.</p>
         * </li>
         * <li><p><strong>StringEqualsIgnoreCase</strong>: case-insensitive exact string equality.</p>
         * </li>
         * <li><p><strong>StringNotEqualsIgnoreCase</strong>: case-insensitive string inequality.</p>
         * </li>
         * <li><p><strong>StringPrefixMatch</strong>: string prefix match.</p>
         * </li>
         * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: case-insensitive string prefix match.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatch</strong>: string prefix mismatch.</p>
         * </li>
         * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: case-insensitive string prefix mismatch.</p>
         * </li>
         * <li><p><strong>StringSuffixMatch</strong>: string suffix match.</p>
         * </li>
         * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: case-insensitive string suffix match.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatch</strong>: string suffix mismatch.</p>
         * </li>
         * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: case-insensitive string suffix mismatch.</p>
         * </li>
         * <li><p><strong>StringRegexMatch</strong>: string regular expression match.</p>
         * </li>
         * <li><p><strong>StringRegexNotMatch</strong>: string regular expression mismatch.</p>
         * </li>
         * <li><p><strong>StringWildcardMatch</strong>: string wildcard match.</p>
         * </li>
         * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: case-insensitive string wildcard match.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatch</strong>: string wildcard mismatch.</p>
         * </li>
         * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: case-insensitive string wildcard mismatch.</p>
         * </li>
         * <li><p><strong>IpAddress</strong>: the source IP address belongs to the specified IP address or CIDR block.</p>
         * </li>
         * <li><p><strong>NotIpAddress</strong>: the source IP address does not belong to the specified IP address or CIDR block.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>StringEquals</p>
         */
        @NameInMap("ConditionOperator")
        public String conditionOperator;

        /**
         * <p>The list of condition values.</p>
         */
        @NameInMap("ConditionValues")
        public java.util.List<String> conditionValues;

        public static GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequestConditions build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequestConditions self = new GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequestConditions();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequestConditions setConditionKey(String conditionKey) {
            this.conditionKey = conditionKey;
            return this;
        }
        public String getConditionKey() {
            return this.conditionKey;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequestConditions setConditionOperator(String conditionOperator) {
            this.conditionOperator = conditionOperator;
            return this;
        }
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequestConditions setConditionValues(java.util.List<String> conditionValues) {
            this.conditionValues = conditionValues;
            return this;
        }
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

    }

    public static class GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest extends TeaModel {
        /**
         * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
         * <ul>
         * <li><p><strong>Allow</strong>: allows the traffic that matches the rule to pass through.</p>
         * </li>
         * <li><p><strong>Deny</strong>: denies the traffic that matches the rule.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator must be unique within the same rule.</p>
         */
        @NameInMap("Conditions")
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequestConditions> conditions;

        /**
         * <p>The time when the egress proxy rule was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-12-20T15:58:33Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the egress proxy rule. The description must be 2 to 256 characters in length, and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the egress proxy rule.</p>
         * 
         * <strong>example:</strong>
         * <p>epr-gw80bb6a91dbb775****</p>
         */
        @NameInMap("EgressProxyRuleId")
        public String egressProxyRuleId;

        /**
         * <p>The name of the egress proxy rule. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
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
         * <p>2</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        public static GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest self = new GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest setConditions(java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequestConditions> conditions) {
            this.conditions = conditions;
            return this;
        }
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequestConditions> getConditions() {
            return this.conditions;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest setEgressProxyRuleId(String egressProxyRuleId) {
            this.egressProxyRuleId = egressProxyRuleId;
            return this;
        }
        public String getEgressProxyRuleId() {
            return this.egressProxyRuleId;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest setEgressProxyRuleName(String egressProxyRuleName) {
            this.egressProxyRuleName = egressProxyRuleName;
            return this;
        }
        public String getEgressProxyRuleName() {
            return this.egressProxyRuleName;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

    public static class GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRules extends TeaModel {
        /**
         * <p>The list of rules for the PostResponse stage (after the response is returned).</p>
         */
        @NameInMap("PostResponse")
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse> postResponse;

        /**
         * <p>The list of rules in the PreDns phase (before DNS resolution).</p>
         */
        @NameInMap("PreDns")
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns> preDns;

        /**
         * <p>The list of rules in the PreRequest phase (before request forwarding).</p>
         */
        @NameInMap("PreRequest")
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest> preRequest;

        public static GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRules build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRules self = new GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRules();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRules setPostResponse(java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse> postResponse) {
            this.postResponse = postResponse;
            return this;
        }
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPostResponse> getPostResponse() {
            return this.postResponse;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRules setPreDns(java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns> preDns) {
            this.preDns = preDns;
            return this;
        }
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreDns> getPreDns() {
            return this.preDns;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRules setPreRequest(java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest> preRequest) {
            this.preRequest = preRequest;
            return this;
        }
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyEgressProxyRulesPreRequest> getPreRequest() {
            return this.preRequest;
        }

    }

    public static class GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicyUpstreamProxies extends TeaModel {
        /**
         * <p>The ID of the upstream proxy.</p>
         * 
         * <strong>example:</strong>
         * <p>epus-bp1ab2cd3ef4gh****</p>
         */
        @NameInMap("EgressProxyUpstreamId")
        public String egressProxyUpstreamId;

        public static GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicyUpstreamProxies build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicyUpstreamProxies self = new GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicyUpstreamProxies();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicyUpstreamProxies setEgressProxyUpstreamId(String egressProxyUpstreamId) {
            this.egressProxyUpstreamId = egressProxyUpstreamId;
            return this;
        }
        public String getEgressProxyUpstreamId() {
            return this.egressProxyUpstreamId;
        }

    }

    public static class GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicy extends TeaModel {
        /**
         * <p>The forwarding mode. Valid values:</p>
         * <ul>
         * <li>Direct: direct forwarding</li>
         * <li>UpstreamProxy: forwarding through an upstream proxy</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Direct</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The list of associated upstream proxies.</p>
         */
        @NameInMap("UpstreamProxies")
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicyUpstreamProxies> upstreamProxies;

        public static GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicy self = new GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicy();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicy setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicy setUpstreamProxies(java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicyUpstreamProxies> upstreamProxies) {
            this.upstreamProxies = upstreamProxies;
            return this;
        }
        public java.util.List<GetEgressProxyRuleGroupAttributeResponseBodyForwardPolicyUpstreamProxies> getUpstreamProxies() {
            return this.upstreamProxies;
        }

    }

    public static class GetEgressProxyRuleGroupAttributeResponseBodyTags extends TeaModel {
        /**
         * <p>The tag key. The key can be up to 128 characters in length and cannot start with <code>aliyun</code> or <code>acs:</code>. It cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>testKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value. The value can be up to 256 characters in length and cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>testValue</p>
         */
        @NameInMap("Value")
        public String value;

        public static GetEgressProxyRuleGroupAttributeResponseBodyTags build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyRuleGroupAttributeResponseBodyTags self = new GetEgressProxyRuleGroupAttributeResponseBodyTags();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetEgressProxyRuleGroupAttributeResponseBodyTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
