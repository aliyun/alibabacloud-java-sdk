// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateDataAgentResponseBody extends TeaModel {
    /**
     * <p>The list of context model names associated with the DataAgent.</p>
     */
    @NameInMap("contextModels")
    public java.util.List<String> contextModels;

    /**
     * <p>The creation time. The time is in ISO 8601 format in the UTC time zone and accurate to seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-14T10:00:03Z</p>
     */
    @NameInMap("createdAt")
    public String createdAt;

    /**
     * <p>The description of the DataAgent. An empty string is returned if it is not set.</p>
     * 
     * <strong>example:</strong>
     * <p>Responsible for analyzing order and revenue-related logs and outputting daily summary reports</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name. An empty string <code>&quot;&quot;</code> is returned if it is not set (it is not backfilled with <code>name</code>). For display, fall back to <code>displayName || name</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>Order Analysis Assistant</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The name of the DataAgent.</p>
     * 
     * <strong>example:</strong>
     * <p>order-analysis-agent</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The ARN of the RAM role assumed by the DataAgent.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::123456789012****:role/sls-dataagent-role</p>
     */
    @NameInMap("roleArn")
    public String roleArn;

    /**
     * <p>The system prompt of the DataAgent. An empty string is returned if it is not set.</p>
     * 
     * <strong>example:</strong>
     * <p>You are a data analytics assistant in the order domain. Only answer questions related to orders and revenue. If you are unsure, explain the reason instead of guessing</p>
     */
    @NameInMap("systemPrompt")
    public String systemPrompt;

    /**
     * <p>The time of the last update. The format is the same as that of createdAt.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-15T09:20:31Z</p>
     */
    @NameInMap("updatedAt")
    public String updatedAt;

    /**
     * <p>The ID of the Alibaba Cloud account to which the DataAgent belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789012****</p>
     */
    @NameInMap("userId")
    public String userId;

    public static CreateDataAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDataAgentResponseBody self = new CreateDataAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDataAgentResponseBody setContextModels(java.util.List<String> contextModels) {
        this.contextModels = contextModels;
        return this;
    }
    public java.util.List<String> getContextModels() {
        return this.contextModels;
    }

    public CreateDataAgentResponseBody setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public String getCreatedAt() {
        return this.createdAt;
    }

    public CreateDataAgentResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateDataAgentResponseBody setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateDataAgentResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateDataAgentResponseBody setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public CreateDataAgentResponseBody setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }
    public String getSystemPrompt() {
        return this.systemPrompt;
    }

    public CreateDataAgentResponseBody setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public CreateDataAgentResponseBody setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}
