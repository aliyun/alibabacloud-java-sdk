// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateDataAgentRequest extends TeaModel {
    /**
     * <p>The list of names of context models associated with the DataAgent. This parameter is required and must contain at least one context model. The update performs a full replacement. The list submitted in this request becomes the complete set of associations after the update.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("contextModels")
    public java.util.List<String> contextModels;

    /**
     * <p>The description of the DataAgent. It is used to describe its scope of responsibilities and applicable scenarios. It is only for display and search purposes and does not affect runtime behavior. If this parameter is not passed or an empty string is passed, the description is cleared. The keyword parameter in the list operation performs a fuzzy match with this description.</p>
     * 
     * <strong>example:</strong>
     * <p>Analyzes order and revenue-related logs and outputs daily summary reports</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name, which can be up to 256 characters in length and can contain Chinese characters. <strong>This operation performs a full replacement: omitting this field is equivalent to passing an empty string, which clears the existing display name</strong>. To retain the existing display name, submit it together with its original value.</p>
     * 
     * <strong>example:</strong>
     * <p>Order analysis assistant</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The ARN of the RAM role assumed by DataAgent to access resources in your account. The format is acs:ram::&lt;Alibaba Cloud account ID&gt;:role/&lt;role name&gt;. This parameter is required. If you call this operation as a RAM user or by assuming a role, the caller must also have the ram:PassRole permission on this role. Otherwise, a 401 error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::123456789012****:role/sls-dataagent-role</p>
     */
    @NameInMap("roleArn")
    public String roleArn;

    /**
     * <p>The system prompt of the DataAgent. It is used to set its role positioning, capability boundaries, and response style. If this parameter is not passed or an empty string is passed, the system prompt is cleared.</p>
     * 
     * <strong>example:</strong>
     * <p>You are a data analysis assistant in the order domain. Only answer questions related to orders and revenue. When uncertain, explain the reason instead of guessing</p>
     */
    @NameInMap("systemPrompt")
    public String systemPrompt;

    public static UpdateDataAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDataAgentRequest self = new UpdateDataAgentRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDataAgentRequest setContextModels(java.util.List<String> contextModels) {
        this.contextModels = contextModels;
        return this;
    }
    public java.util.List<String> getContextModels() {
        return this.contextModels;
    }

    public UpdateDataAgentRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateDataAgentRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateDataAgentRequest setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public UpdateDataAgentRequest setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }
    public String getSystemPrompt() {
        return this.systemPrompt;
    }

}
