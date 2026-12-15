// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetDataAgentResponseBody extends TeaModel {
    /**
     * <p>The list of names of context models associated with the DataAgent.</p>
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
     * <p>The description of the DataAgent. An empty string is returned if it is not set.</p>
     * 
     * <strong>example:</strong>
     * <p>Analyzes order and revenue-related logs and generates daily summary reports</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name. If not set, an empty string <code>&quot;&quot;</code> is returned instead of falling back to the <code>name</code>. For display purposes, use <code>displayName || name</code> as a fallback.</p>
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
     * <p>You are a data analysis assistant for the order domain. Only answer questions related to orders and revenue. If you are unsure, explain the reason instead of guessing</p>
     */
    @NameInMap("systemPrompt")
    public String systemPrompt;

    /**
     * <p>The time of the last update, in the same format as createdAt.</p>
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

    public static GetDataAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDataAgentResponseBody self = new GetDataAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDataAgentResponseBody setContextModels(java.util.List<String> contextModels) {
        this.contextModels = contextModels;
        return this;
    }
    public java.util.List<String> getContextModels() {
        return this.contextModels;
    }

    public GetDataAgentResponseBody setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public String getCreatedAt() {
        return this.createdAt;
    }

    public GetDataAgentResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetDataAgentResponseBody setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public GetDataAgentResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetDataAgentResponseBody setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public GetDataAgentResponseBody setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }
    public String getSystemPrompt() {
        return this.systemPrompt;
    }

    public GetDataAgentResponseBody setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public GetDataAgentResponseBody setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}
