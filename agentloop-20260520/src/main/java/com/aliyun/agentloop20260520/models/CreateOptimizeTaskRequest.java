// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateOptimizeTaskRequest extends TeaModel {
    /**
     * <p>The type-specific configurations. The example shows a draft configuration for RSIOptimize. Optional prompts for SkillOptimize use inline Markdown. The body is saved to inputs.prompt.content and must be non-empty UTF-8 text with a maximum size of 16 KiB.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ioVersion&quot;:2}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, ?> config;

    /**
     * <p>The name of the optimization task. The name of a new service task is specified by the caller and must be unique within the same AgentSpace.</p>
     * 
     * <strong>example:</strong>
     * <p>efficiency-analysis</p>
     */
    @NameInMap("optimizeTaskName")
    public String optimizeTaskName;

    /**
     * <p>The initial status of the task. Valid values for persistent status are Enabled, Disabled, and Draft. Default value: Enabled. DryRun performs creation validation as Enabled and skips persistence if the validation succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>Enabled</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The types of tasks that can be created depend on the task capabilities enabled on the server. Valid types include SkillOptimize, EfficiencyAnalysis, SOPGeneration, EvalMining, PolicyMining, AssetMining, ToolReport, EnvironmentReport, PatternReport, RSIOptimize, IssueGeneration, FixIssue, and PackageRolloutScan. Historical ExperienceMining tasks can still be queried. Memory stores are managed through ContextStore.</p>
     * 
     * <strong>example:</strong>
     * <p>EfficiencyAnalysis</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>The idempotency token.</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4-1234-5678-90ab-cdef12345678</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateOptimizeTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateOptimizeTaskRequest self = new CreateOptimizeTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateOptimizeTaskRequest setConfig(java.util.Map<String, ?> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    public CreateOptimizeTaskRequest setOptimizeTaskName(String optimizeTaskName) {
        this.optimizeTaskName = optimizeTaskName;
        return this;
    }
    public String getOptimizeTaskName() {
        return this.optimizeTaskName;
    }

    public CreateOptimizeTaskRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CreateOptimizeTaskRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public CreateOptimizeTaskRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}
