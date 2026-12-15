// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateDataAgentResponseBody extends TeaModel {
    /**
     * <p>The list of names of context models associated with the DataAgent after the update.</p>
     */
    @NameInMap("contextModels")
    public java.util.List<String> contextModels;

    /**
     * <p>The creation time in ISO 8601 format in the UTC time zone, accurate to seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-14T10:00:03Z</p>
     */
    @NameInMap("createdAt")
    public String createdAt;

    /**
     * <p>The updated description of the DataAgent. An empty string is returned if it is not set.</p>
     * 
     * <strong>example:</strong>
     * <p>Analyzes order and revenue-related logs and outputs daily summary reports</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The updated display name. An empty string <code>&quot;&quot;</code> is returned if it is not set (it is not backfilled with <code>name</code>). When displaying, fall back to <code>displayName || name</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>Order analysis assistant</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The name of the DataAgent, which is the same as the name passed in the request path.</p>
     * 
     * <strong>example:</strong>
     * <p>order-analysis-agent</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The ARN of the RAM role assumed by the DataAgent after the update. The format is acs:ram::123456789012****:role/<role name>.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::123456789012****:role/sls-dataagent-role</p>
     */
    @NameInMap("roleArn")
    public String roleArn;

    /**
     * <p>The updated system prompt. An empty string is returned if it is not set.</p>
     * 
     * <strong>example:</strong>
     * <p>You are a data analysis assistant in the order domain. Only answer questions related to orders and revenue. When uncertain, explain the reason instead of guessing</p>
     */
    @NameInMap("systemPrompt")
    public String systemPrompt;

    /**
     * <p>The time when this update takes effect. The format is the same as createdAt.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-14T11:20:35Z</p>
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

    public static UpdateDataAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateDataAgentResponseBody self = new UpdateDataAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateDataAgentResponseBody setContextModels(java.util.List<String> contextModels) {
        this.contextModels = contextModels;
        return this;
    }
    public java.util.List<String> getContextModels() {
        return this.contextModels;
    }

    public UpdateDataAgentResponseBody setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public String getCreatedAt() {
        return this.createdAt;
    }

    public UpdateDataAgentResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateDataAgentResponseBody setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateDataAgentResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateDataAgentResponseBody setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public UpdateDataAgentResponseBody setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }
    public String getSystemPrompt() {
        return this.systemPrompt;
    }

    public UpdateDataAgentResponseBody setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public UpdateDataAgentResponseBody setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}
