// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class PostCustomizeRuleRequest extends TeaModel {
    /**
     * <p>The type of the threat.</p>
     * 
     * <strong>example:</strong>
     * <p>WEBSHELL</p>
     */
    @NameInMap("AlertType")
    public String alertType;

    /**
     * <p>The Medusa code for the threat type.</p>
     * 
     * <strong>example:</strong>
     * <p>${siem_rule_type_process_abnormal_command}</p>
     */
    @NameInMap("AlertTypeMds")
    public String alertTypeMds;

    /**
     * <p>The MITRE ATT&amp;CK attack techniques associated with the custom rule.</p>
     * 
     * <strong>example:</strong>
     * <p>T1595.002 Vulnerability Scanning</p>
     */
    @NameInMap("AttCk")
    public String attCk;

    /**
     * <p>The extended information for event generation. This field has a value only when EventTransferType is set to allToSingle. It specifies the cycle length and cycle unit of the alert aggregation window.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;time&quot;:&quot;1&quot;,&quot;unit&quot;:&quot;MINUTE&quot;}</p>
     */
    @NameInMap("EventTransferExt")
    public String eventTransferExt;

    /**
     * <p>Specifies whether to convert alerts into events. Valid values:</p>
     * <ul>
     * <li>0: Do not convert.</li>
     * <li>1: Convert.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("EventTransferSwitch")
    public Integer eventTransferSwitch;

    /**
     * <p>The method used to generate events. Valid values:</p>
     * <ul>
     * <li>default: Default built-in method.</li>
     * <li>singleToSingle: Generate one event for each alert.</li>
     * <li>allToSingle: Generate one event for all alerts within a cycle.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>allToSingle</p>
     */
    @NameInMap("EventTransferType")
    public String eventTransferType;

    /**
     * <p>The ID of the custom rule.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The log source corresponding to the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud_siem_aegis_sas_alert</p>
     */
    @NameInMap("LogSource")
    public String logSource;

    /**
     * <p>The Medusa code for the log source corresponding to the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>${sas.cloudsiem.prod.cloud_siem_aegis_sas_alert}</p>
     */
    @NameInMap("LogSourceMds")
    public String logSourceMds;

    /**
     * <p>The log type corresponding to the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>ALERT_ACTIVITY</p>
     */
    @NameInMap("LogType")
    public String logType;

    /**
     * <p>The Medusa code for the log type corresponding to the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>${security_event_config.event_name.webshellName_clientav}</p>
     */
    @NameInMap("LogTypeMds")
    public String logTypeMds;

    /**
     * <p>The length of the rule window.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;time&quot;:&quot;1&quot;,&quot;unit&quot;:&quot;HOUR&quot;}</p>
     */
    @NameInMap("QueryCycle")
    public String queryCycle;

    /**
     * <p>The region of the data management center for Threat Analysis. You must select the region of the management center based on the region where your assets are located. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: Assets are located in the Chinese mainland and Hong Kong (China).</li>
     * <li>ap-southeast-1: Assets are located outside China.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the user whose perspective the administrator switches to.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The view type. Valid values:</p>
     * <ul>
     * <li>0: Current Alibaba Cloud account view.</li>
     * <li>1: View of all accounts under the enterprise.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RoleType")
    public Integer roleType;

    /**
     * <p>The JSON string of the query conditions for the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>[[{&quot;not&quot;:false,&quot;left&quot;:&quot;alert_name&quot;,&quot;operator&quot;:&quot;=&quot;,&quot;right&quot;:&quot;WEBSHELL&quot;}]]</p>
     */
    @NameInMap("RuleCondition")
    public String ruleCondition;

    /**
     * <p>The description of the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>this rule is for waf scan</p>
     */
    @NameInMap("RuleDesc")
    public String ruleDesc;

    /**
     * <p>The log aggregation fields in JSON array format.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;asset_id&quot;]</p>
     */
    @NameInMap("RuleGroup")
    public String ruleGroup;

    /**
     * <p>The name of the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>waf_scan</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    /**
     * <p>The JSON string of the threshold configuration for the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;aggregateFunction&quot;:&quot;count&quot;,&quot;aggregateFunctionName&quot;:&quot;count&quot;,&quot;field&quot;:&quot;activity_name&quot;,&quot;operator&quot;:&quot;&lt;=&quot;,&quot;value&quot;:1}</p>
     */
    @NameInMap("RuleThreshold")
    public String ruleThreshold;

    /**
     * <p>The threat level. Valid values:</p>
     * <ul>
     * <li>serious: High-risk.</li>
     * <li>suspicious: Medium-risk.</li>
     * <li>remind: Low-risk.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>remind</p>
     */
    @NameInMap("ThreatLevel")
    public String threatLevel;

    public static PostCustomizeRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        PostCustomizeRuleRequest self = new PostCustomizeRuleRequest();
        return TeaModel.build(map, self);
    }

    public PostCustomizeRuleRequest setAlertType(String alertType) {
        this.alertType = alertType;
        return this;
    }
    public String getAlertType() {
        return this.alertType;
    }

    public PostCustomizeRuleRequest setAlertTypeMds(String alertTypeMds) {
        this.alertTypeMds = alertTypeMds;
        return this;
    }
    public String getAlertTypeMds() {
        return this.alertTypeMds;
    }

    public PostCustomizeRuleRequest setAttCk(String attCk) {
        this.attCk = attCk;
        return this;
    }
    public String getAttCk() {
        return this.attCk;
    }

    public PostCustomizeRuleRequest setEventTransferExt(String eventTransferExt) {
        this.eventTransferExt = eventTransferExt;
        return this;
    }
    public String getEventTransferExt() {
        return this.eventTransferExt;
    }

    public PostCustomizeRuleRequest setEventTransferSwitch(Integer eventTransferSwitch) {
        this.eventTransferSwitch = eventTransferSwitch;
        return this;
    }
    public Integer getEventTransferSwitch() {
        return this.eventTransferSwitch;
    }

    public PostCustomizeRuleRequest setEventTransferType(String eventTransferType) {
        this.eventTransferType = eventTransferType;
        return this;
    }
    public String getEventTransferType() {
        return this.eventTransferType;
    }

    public PostCustomizeRuleRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public PostCustomizeRuleRequest setLogSource(String logSource) {
        this.logSource = logSource;
        return this;
    }
    public String getLogSource() {
        return this.logSource;
    }

    public PostCustomizeRuleRequest setLogSourceMds(String logSourceMds) {
        this.logSourceMds = logSourceMds;
        return this;
    }
    public String getLogSourceMds() {
        return this.logSourceMds;
    }

    public PostCustomizeRuleRequest setLogType(String logType) {
        this.logType = logType;
        return this;
    }
    public String getLogType() {
        return this.logType;
    }

    public PostCustomizeRuleRequest setLogTypeMds(String logTypeMds) {
        this.logTypeMds = logTypeMds;
        return this;
    }
    public String getLogTypeMds() {
        return this.logTypeMds;
    }

    public PostCustomizeRuleRequest setQueryCycle(String queryCycle) {
        this.queryCycle = queryCycle;
        return this;
    }
    public String getQueryCycle() {
        return this.queryCycle;
    }

    public PostCustomizeRuleRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public PostCustomizeRuleRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public PostCustomizeRuleRequest setRoleType(Integer roleType) {
        this.roleType = roleType;
        return this;
    }
    public Integer getRoleType() {
        return this.roleType;
    }

    public PostCustomizeRuleRequest setRuleCondition(String ruleCondition) {
        this.ruleCondition = ruleCondition;
        return this;
    }
    public String getRuleCondition() {
        return this.ruleCondition;
    }

    public PostCustomizeRuleRequest setRuleDesc(String ruleDesc) {
        this.ruleDesc = ruleDesc;
        return this;
    }
    public String getRuleDesc() {
        return this.ruleDesc;
    }

    public PostCustomizeRuleRequest setRuleGroup(String ruleGroup) {
        this.ruleGroup = ruleGroup;
        return this;
    }
    public String getRuleGroup() {
        return this.ruleGroup;
    }

    public PostCustomizeRuleRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public PostCustomizeRuleRequest setRuleThreshold(String ruleThreshold) {
        this.ruleThreshold = ruleThreshold;
        return this;
    }
    public String getRuleThreshold() {
        return this.ruleThreshold;
    }

    public PostCustomizeRuleRequest setThreatLevel(String threatLevel) {
        this.threatLevel = threatLevel;
        return this;
    }
    public String getThreatLevel() {
        return this.threatLevel;
    }

}
