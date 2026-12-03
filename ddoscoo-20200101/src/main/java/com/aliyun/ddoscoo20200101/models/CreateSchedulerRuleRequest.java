// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class CreateSchedulerRuleRequest extends TeaModel {
    /**
     * <p>The details of the CDN interaction rule. The value is a character string in JSON format. The structure is as follows:</p>
     * <ul>
     * <li><strong>ParamType</strong>: the type of CDN interaction. This parameter is required and must be a character string. Valid values:<ul>
     * <li><strong>cdn</strong>: CDN interaction </li>
     * <li><strong>dcdn</strong>: DCDN interaction</li>
     * </ul>
     * </li>
     * <li><strong>ParamData</strong>: the parameters for CDN interaction. This parameter is required and must be a map. The structure is as follows:<ul>
     * <li><strong>Domain</strong>: the accelerated domain name in CDN. This parameter is required and must be a character string.</li>
     * <li><strong>Cname</strong>: the CNAME of the accelerated domain name. This parameter is required and must be a character string.</li>
     * <li><strong>AccessQps</strong>: the threshold for access QPS. This parameter is required and must be an integer. If the QPS exceeds the threshold, traffic is switched to Anti-DDoS Pro and Anti-DDoS Premium.</li>
     * <li><strong>UpstreamQps</strong>: the threshold for back-to-origin QPS. This parameter is optional and must be an integer. If the QPS is lower than the threshold, traffic is switched to CDN.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ParamType&quot;:&quot;cdn&quot;,&quot;ParamData&quot;:{&quot;Domain&quot;:&quot;example.aliyundoc.com&quot;,&quot;Cname&quot;:&quot;demo.aliyundoc.com&quot;,&quot;AccessQps&quot;:100,&quot;UpstreamQps&quot;:100}}</p>
     */
    @NameInMap("Param")
    public String param;

    /**
     * <p>The ID of the resource group to which the Anti-DDoS Pro or Anti-DDoS Premium instance belongs in Resource Management. By default, this parameter is empty, which indicates that the instance belongs to the default resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The name of the rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testrule</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    /**
     * <p>The type of the rule. Valid values:</p>
     * <ul>
     * <li><strong>2</strong>: tiered protection</li>
     * <li><strong>3</strong>: cross-border acceleration</li>
     * <li><strong>5</strong>: CDN or DCDN interaction</li>
     * <li><strong>6</strong>: cloud service interaction</li>
     * <li><strong>8</strong>: secure acceleration</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("RuleType")
    public Integer ruleType;

    /**
     * <p>The details of the general interaction rule. The value is a character string in JSON format. The structure is as follows:</p>
     * <ul>
     * <li><strong>Type</strong>: the address format of the resource for interaction. This parameter is required and must be a character string. Valid values:<ul>
     * <li><strong>A</strong>: IP address</li>
     * <li><strong>CNAME</strong>: domain name</li>
     * </ul>
     * </li>
     * <li><strong>Value</strong>: the address of the resource for interaction. This parameter is required and must be a character string.</li>
     * <li><strong>Priority</strong>: the priority of the rule. This parameter is required and must be an integer. Valid values: <strong>0</strong> to <strong>100</strong>. A larger value indicates a higher priority.</li>
     * <li><strong>ValueType</strong>: the type of the resource for interaction. This parameter is required and must be an integer. Valid values:<ul>
     * <li><strong>1</strong>: IP address of Anti-DDoS Pro and Anti-DDoS Premium</li>
     * <li><strong>2</strong>: IP addresses of cloud resources (tiered protection)</li>
     * <li><strong>3</strong>: IP address of an acceleration line (cross-border acceleration)</li>
     * <li><strong>5</strong>: accelerated domain name (CDN interaction)</li>
     * <li><strong>6</strong>: IP addresses of cloud resources (cloud service interaction)</li>
     * </ul>
     * </li>
     * <li><strong>RegionId</strong>: the region ID. This parameter is optional and must be a character string. It is required when <strong>ValueType</strong> is set to <strong>2</strong>.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Type&quot;:&quot;A&quot;, &quot;Value&quot;:&quot;1.1.XX.XX&quot;, &quot;Priority&quot;:80,&quot;ValueType&quot;:2, &quot;RegionId&quot;:&quot;cn-hangzhou&quot; },{&quot;Type&quot;:&quot;A&quot;, &quot;Value&quot;:&quot;203.199.XX.XX&quot;, &quot;Priority&quot;:80,&quot;ValueType&quot;:1}]</p>
     */
    @NameInMap("Rules")
    public String rules;

    public static CreateSchedulerRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSchedulerRuleRequest self = new CreateSchedulerRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateSchedulerRuleRequest setParam(String param) {
        this.param = param;
        return this;
    }
    public String getParam() {
        return this.param;
    }

    public CreateSchedulerRuleRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateSchedulerRuleRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public CreateSchedulerRuleRequest setRuleType(Integer ruleType) {
        this.ruleType = ruleType;
        return this;
    }
    public Integer getRuleType() {
        return this.ruleType;
    }

    public CreateSchedulerRuleRequest setRules(String rules) {
        this.rules = rules;
        return this;
    }
    public String getRules() {
        return this.rules;
    }

}
