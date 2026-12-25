// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class ValidateResponseRuleRequest extends TeaModel {
    /**
     * <p>The sample input mode. You cannot use both modes at the same time.</p>
     * <ul>
     * <li><strong>NORMALIZED</strong>: Use the normalized samples in SamplesJson (default).</li>
     * <li><strong>SOURCE_IDS</strong>: Read the current snapshot based on SourceType and SourceIdsJson to retrieve up to 100 samples.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NORMALIZED</p>
     */
    @NameInMap("InputMode")
    public String inputMode;

    /**
     * <p>The language of the response message.</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese (default).</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The region where the data management center is located.</p>
     * <ul>
     * <li><strong>cn-hangzhou</strong>: Assets in the Chinese mainland and Hong Kong (China).</li>
     * <li><strong>ap-southeast-1</strong>: Assets outside the Chinese mainland.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The JSON array string of the action configuration. When you add an alert tag, the value of eventTag is a JSON string of the tag array.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;actionType&quot;:&quot;addAlertTag&quot;,&quot;eventTag&quot;:&quot;[&quot;needs-review&quot;]&quot;}]</p>
     */
    @NameInMap("ResponseActionConfig")
    public String responseActionConfig;

    /**
     * <p>The action type. Separate multiple values with commas. If no action type is specified, the simulation result is UNKNOWN.</p>
     * <ul>
     * <li><strong>doPlaybook</strong>: Run a playbook.</li>
     * <li><strong>changeEventStatus</strong>: Change the event status.</li>
     * <li><strong>changeThreatLevel</strong>: Change the event threat level.</li>
     * <li><strong>addEventTag</strong>: Add an event tag.</li>
     * <li><strong>deleteEventTag</strong>: Delete an event tag.</li>
     * <li><strong>alertWhitelist</strong>: Add an alert to the whitelist.</li>
     * <li><strong>changeAlertStatus</strong>: Change the alert status.</li>
     * <li><strong>addAlertTag</strong>: Add an alert tag.</li>
     * <li><strong>deleteAlertTag</strong>: Delete an alert tag.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>addAlertTag</p>
     */
    @NameInMap("ResponseActionType")
    public String responseActionType;

    /**
     * <p>The JSON string of the matching condition. This parameter is required when you simulate a new rule. The maximum size is 64 KiB. The expression can contain up to 100 nodes. The depth of the root node is 0, and the maximum depth is 12.</p>
     * <p>The logic parameter specifies how subconditions are combined.</p>
     * <ul>
     * <li><strong>&amp;</strong>: All conditions are met.</li>
     * <li><strong>|</strong>: At least one condition is met.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;logic&quot;:&quot;&amp;&quot;,&quot;conditions&quot;:[{&quot;left&quot;:{&quot;value&quot;:&quot;alert_type&quot;},&quot;operator&quot;:&quot;equals&quot;,&quot;right&quot;:{&quot;value&quot;:&quot;malware&quot;}}]}</p>
     */
    @NameInMap("ResponseExecutionCondition")
    public String responseExecutionCondition;

    /**
     * <p>The rule execution mode. In simulation, neither mode executes actions.</p>
     * <ul>
     * <li><strong>EXECUTE</strong>: Formal execution.</li>
     * <li><strong>WATCH</strong>: Records only the evaluation results and does not execute actions.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>EXECUTE</p>
     */
    @NameInMap("ResponseExecutionMode")
    public String responseExecutionMode;

    /**
     * <p>The ID of the saved rule. This parameter is not required when you simulate a new rule.</p>
     * 
     * <strong>example:</strong>
     * <p>100001</p>
     */
    @NameInMap("ResponseRuleId")
    public Long responseRuleId;

    /**
     * <p>The trigger type. This parameter is required when you simulate a new rule.</p>
     * <ul>
     * <li><strong>alert</strong>: Alert generated.</li>
     * <li><strong>event</strong>: Event generated.</li>
     * <li><strong>event_update</strong>: Event updated.</li>
     * <li><strong>event_modify</strong>: Compatible value for event update.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>alert</p>
     */
    @NameInMap("ResponseTriggerType")
    public String responseTriggerType;

    /**
     * <p>Specifies whether to return the simulated samples.</p>
     * <ul>
     * <li><strong>true</strong>: Returns the samples. The total size of the samples and source information does not exceed 50 KiB.</li>
     * <li><strong>false</strong>: Does not return the samples (default).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReturnSamples")
    public Boolean returnSamples;

    /**
     * <p>The ID of the member accounts specified when an administrator views member data.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The view type.</p>
     * <ul>
     * <li><strong>0</strong>: Current Alibaba Cloud account.</li>
     * <li><strong>1</strong>: All accounts in the enterprise.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RoleType")
    public Integer roleType;

    /**
     * <p>The JSON array string of normalized samples. This parameter is required in NORMALIZED mode. The array must contain 1 to 100 objects, and the maximum size is 256 KiB. Samples must contain the fields referenced in the condition. For the event type, the data_type field must also be provided.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;alert_type&quot;:&quot;malware&quot;},{&quot;alert_type&quot;:&quot;other&quot;}]</p>
     */
    @NameInMap("SamplesJson")
    public String samplesJson;

    /**
     * <p>The JSON array string of source IDs. This parameter is required in SOURCE_IDS mode. The array must contain 1 to 20 IDs, and the maximum size is 4,096 bytes. Each ID must be 1 to 128 characters in length, start with a letter or a digit, and can contain letters, digits, underscores (_), periods (.), colons (:), and hyphens (-). If duplicate IDs exist, only the first occurrence is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;siem_0123456789abcdef0123456789abcdef&quot;]</p>
     */
    @NameInMap("SourceIdsJson")
    public String sourceIdsJson;

    /**
     * <p>The source type. This parameter is required in SOURCE_IDS mode.</p>
     * <ul>
     * <li><strong>alert</strong>: Alert.</li>
     * <li><strong>incident</strong>: Event.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>alert</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    public static ValidateResponseRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        ValidateResponseRuleRequest self = new ValidateResponseRuleRequest();
        return TeaModel.build(map, self);
    }

    public ValidateResponseRuleRequest setInputMode(String inputMode) {
        this.inputMode = inputMode;
        return this;
    }
    public String getInputMode() {
        return this.inputMode;
    }

    public ValidateResponseRuleRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ValidateResponseRuleRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ValidateResponseRuleRequest setResponseActionConfig(String responseActionConfig) {
        this.responseActionConfig = responseActionConfig;
        return this;
    }
    public String getResponseActionConfig() {
        return this.responseActionConfig;
    }

    public ValidateResponseRuleRequest setResponseActionType(String responseActionType) {
        this.responseActionType = responseActionType;
        return this;
    }
    public String getResponseActionType() {
        return this.responseActionType;
    }

    public ValidateResponseRuleRequest setResponseExecutionCondition(String responseExecutionCondition) {
        this.responseExecutionCondition = responseExecutionCondition;
        return this;
    }
    public String getResponseExecutionCondition() {
        return this.responseExecutionCondition;
    }

    public ValidateResponseRuleRequest setResponseExecutionMode(String responseExecutionMode) {
        this.responseExecutionMode = responseExecutionMode;
        return this;
    }
    public String getResponseExecutionMode() {
        return this.responseExecutionMode;
    }

    public ValidateResponseRuleRequest setResponseRuleId(Long responseRuleId) {
        this.responseRuleId = responseRuleId;
        return this;
    }
    public Long getResponseRuleId() {
        return this.responseRuleId;
    }

    public ValidateResponseRuleRequest setResponseTriggerType(String responseTriggerType) {
        this.responseTriggerType = responseTriggerType;
        return this;
    }
    public String getResponseTriggerType() {
        return this.responseTriggerType;
    }

    public ValidateResponseRuleRequest setReturnSamples(Boolean returnSamples) {
        this.returnSamples = returnSamples;
        return this;
    }
    public Boolean getReturnSamples() {
        return this.returnSamples;
    }

    public ValidateResponseRuleRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public ValidateResponseRuleRequest setRoleType(Integer roleType) {
        this.roleType = roleType;
        return this;
    }
    public Integer getRoleType() {
        return this.roleType;
    }

    public ValidateResponseRuleRequest setSamplesJson(String samplesJson) {
        this.samplesJson = samplesJson;
        return this;
    }
    public String getSamplesJson() {
        return this.samplesJson;
    }

    public ValidateResponseRuleRequest setSourceIdsJson(String sourceIdsJson) {
        this.sourceIdsJson = sourceIdsJson;
        return this;
    }
    public String getSourceIdsJson() {
        return this.sourceIdsJson;
    }

    public ValidateResponseRuleRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

}
