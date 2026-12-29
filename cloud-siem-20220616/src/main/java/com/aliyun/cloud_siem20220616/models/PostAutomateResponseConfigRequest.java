// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class PostAutomateResponseConfigRequest extends TeaModel {
    /**
     * <p>The action configuration of the automated response rule, in JSON array format.</p>
     * 
     * <strong>example:</strong>
     * <p>[
     *       {
     *             &quot;actionType&quot;: &quot;doPlaybook&quot;,
     *             &quot;playbookName&quot;: &quot;WafBlockIP&quot;,
     *             &quot;playbookUuid&quot;: &quot;bdad6220-6584-41b2-9704-fc6584568758&quot;
     *       }
     * ]</p>
     */
    @NameInMap("ActionConfig")
    public String actionConfig;

    /**
     * <p>The type of the action. Separate multiple values with commas. Valid values:</p>
     * <ul>
     * <li><strong>doPlaybook</strong>: execute playbook</li>
     * <li><strong>changeEventStatus</strong>: change event status</li>
     * <li><strong>changeThreatLevel</strong>: change event threat level</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>doPlaybook,changeEventStatus</p>
     */
    @NameInMap("ActionType")
    public String actionType;

    /**
     * <p>The type of the automated response. Valid values:</p>
     * <ul>
     * <li><strong>event</strong>: event</li>
     * <li><strong>alert</strong>: alert</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>event</p>
     */
    @NameInMap("AutoResponseType")
    public String autoResponseType;

    /**
     * <p>The trigger condition of the automated response rule, in JSON format.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;left&quot;:{&quot;value&quot;:&quot;alert_name&quot;},&quot;operator&quot;:&quot;containsString&quot;,&quot;right&quot;:{&quot;value&quot;:&quot;webshell_online&quot;}}]</p>
     */
    @NameInMap("ExecutionCondition")
    public String executionCondition;

    /**
     * <p>The ID of the automated response rule.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The region where the data management center of Threat Analysis is located. Select the region of the management center based on the region where your assets are located. Valid values:</p>
     * <ul>
     * <li><strong>cn-hangzhou</strong>: Assets are located in the Chinese mainland and Hong Kong (China).</li>
     * <li><strong>ap-southeast-1</strong>: Assets are located outside the Chinese mainland.</li>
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
     * <li>0: The view of the current Alibaba Cloud account.</li>
     * <li>1: The view of all accounts in the enterprise.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RoleType")
    public Integer roleType;

    /**
     * <p>The name of the automated response rule.</p>
     * 
     * <strong>example:</strong>
     * <p>cfw kill quara book</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    /**
     * <p>The ID of the user who created the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>17108579417****</p>
     */
    @NameInMap("SubUserId")
    public Long subUserId;

    public static PostAutomateResponseConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        PostAutomateResponseConfigRequest self = new PostAutomateResponseConfigRequest();
        return TeaModel.build(map, self);
    }

    public PostAutomateResponseConfigRequest setActionConfig(String actionConfig) {
        this.actionConfig = actionConfig;
        return this;
    }
    public String getActionConfig() {
        return this.actionConfig;
    }

    public PostAutomateResponseConfigRequest setActionType(String actionType) {
        this.actionType = actionType;
        return this;
    }
    public String getActionType() {
        return this.actionType;
    }

    public PostAutomateResponseConfigRequest setAutoResponseType(String autoResponseType) {
        this.autoResponseType = autoResponseType;
        return this;
    }
    public String getAutoResponseType() {
        return this.autoResponseType;
    }

    public PostAutomateResponseConfigRequest setExecutionCondition(String executionCondition) {
        this.executionCondition = executionCondition;
        return this;
    }
    public String getExecutionCondition() {
        return this.executionCondition;
    }

    public PostAutomateResponseConfigRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public PostAutomateResponseConfigRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public PostAutomateResponseConfigRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public PostAutomateResponseConfigRequest setRoleType(Integer roleType) {
        this.roleType = roleType;
        return this;
    }
    public Integer getRoleType() {
        return this.roleType;
    }

    public PostAutomateResponseConfigRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public PostAutomateResponseConfigRequest setSubUserId(Long subUserId) {
        this.subUserId = subUserId;
        return this;
    }
    public Long getSubUserId() {
        return this.subUserId;
    }

}
