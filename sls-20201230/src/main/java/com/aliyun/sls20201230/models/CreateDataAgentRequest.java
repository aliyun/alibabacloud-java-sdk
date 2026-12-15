// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateDataAgentRequest extends TeaModel {
    /**
     * <p>The list of context model names associated with the DataAgent. Context models provide business semantics (data sources, metrics, dimensions, and terms) for the DataAgent. After association, the DataAgent can locate your log data when answering questions.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("contextModels")
    public java.util.List<String> contextModels;

    /**
     * <p>The description of the DataAgent. It is used to describe its scope of responsibilities and applicable scenarios. It is only for display and search purposes and does not affect runtime behavior. The keyword parameter in the list operation performs fuzzy matching with this description.</p>
     * 
     * <strong>example:</strong>
     * <p>Responsible for analyzing order and revenue-related logs and outputting daily summary reports</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name. A short title for UI display. It can contain Chinese characters, spaces, and punctuation marks, with a maximum length of 256 characters (calculated by character count, not byte count). If this parameter is not passed or an empty string is passed, it indicates that it is not set. In this case, the operation returns an empty string <code>&quot;&quot;</code> (it is not backfilled with <code>name</code>). For display, you can fall back to <code>displayName || name</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>Order Analysis Assistant</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The name of the DataAgent. It must be unique within the same account. It can contain only uppercase and lowercase letters, digits, underscores (_), and hyphens (-), and must be 4 to 128 characters in length. It cannot be modified after creation. Subsequent queries, updates, and deletions of the DataAgent and its sessions use this name to locate the resource.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>order-analysis-agent</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The ARN of the RAM role that the DataAgent assumes to access resources in your account. The format is acs:ram::<Alibaba Cloud account UID>:role/<Role name>. The role must allow Simple Log Service to assume it so that the DataAgent can read your data with its permissions. If you call this operation as a RAM user or by assuming a role, the caller must also have the ram:PassRole permission for the role. Otherwise, a 401 error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::123456789012****:role/sls-dataagent-role</p>
     */
    @NameInMap("roleArn")
    public String roleArn;

    /**
     * <p>The system prompt of the DataAgent. It is used to set its role positioning, capability boundaries, and response style.</p>
     * 
     * <strong>example:</strong>
     * <p>You are a data analytics assistant in the order domain. Only answer questions related to orders and revenue. If you are unsure, explain the reason instead of guessing</p>
     */
    @NameInMap("systemPrompt")
    public String systemPrompt;

    public static CreateDataAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDataAgentRequest self = new CreateDataAgentRequest();
        return TeaModel.build(map, self);
    }

    public CreateDataAgentRequest setContextModels(java.util.List<String> contextModels) {
        this.contextModels = contextModels;
        return this;
    }
    public java.util.List<String> getContextModels() {
        return this.contextModels;
    }

    public CreateDataAgentRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateDataAgentRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateDataAgentRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateDataAgentRequest setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public CreateDataAgentRequest setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }
    public String getSystemPrompt() {
        return this.systemPrompt;
    }

}
