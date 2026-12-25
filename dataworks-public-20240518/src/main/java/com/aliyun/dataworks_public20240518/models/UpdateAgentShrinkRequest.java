// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateAgentShrinkRequest extends TeaModel {
    /**
     * <p>The list of callable sub-agent references. Non-empty references must refer to agents that are visible to the caller. The agent cannot reference itself or form a call cycle. Omit this parameter if no modification is needed. Do not use an empty array as a general way to retain or clear references.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Name&quot;:&quot;data-analysis&quot;}]</p>
     */
    @NameInMap("CallableAgents")
    public String callableAgentsShrink;

    /**
     * <p>The description of the agent.</p>
     * 
     * <strong>example:</strong>
     * <p>Data analytics assistant</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The display name of the agent.</p>
     * 
     * <strong>example:</strong>
     * <p>My Assistant</p>
     */
    @NameInMap("DisplayName")
    public String displayName;

    /**
     * <p>The optional workspace environment variables. If omitted, the original values are retained. Passing an empty object clears the values, and passing a non-empty object replaces them entirely. The changes take effect for new managed sessions after publication. Both keys and values are strings. Variables are stored in plaintext. Do not store secrets or other sensitive information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;reportMode&quot;:&quot;compact&quot;}</p>
     */
    @NameInMap("EnvVars")
    public String envVarsShrink;

    /**
     * <p>The agent definition version used for concurrency control. We recommend that you explicitly specify the AgentVersion obtained from GetAgent for each call. The update is rejected if the version does not match the current version on the server. To ensure compatibility with different deployment versions, do not rely on the server-side processing when this parameter is omitted.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("ExpectedVersion")
    public Integer expectedVersion;

    /**
     * <p>The list of expert suite references. If omitted, existing references are retained. An explicit empty array clears the references. For official suites, specify only Source=OFFICIAL and SuiteId. Version, VersionSelector, or client artifact fields are not accepted. For custom suites, use SuiteId, and you can explicitly specify an existing integer Version.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;SuiteId&quot;:&quot;suite_example&quot;,&quot;Version&quot;:3}]</p>
     */
    @NameInMap("ExpertSuites")
    public String expertSuitesShrink;

    /**
     * <p>Updates the default configurations of the agent by field. Omitted fields retain their original values. If this object is passed together with the legacy Model parameter, the specified fields in this object override the corresponding legacy values.</p>
     */
    @NameInMap("InitialConfigOptions")
    public String initialConfigOptionsShrink;

    /**
     * <p>The extended metadata. If omitted, the existing metadata is retained. If passed, the business metadata is updated, and the server retains the protected system metadata.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Metadata")
    public String metadataShrink;

    /**
     * <p>The model configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *           &quot;modelName&quot;: &quot;dataworks-public-bailian/qwen-max&quot;
     *         }</p>
     */
    @NameInMap("Model")
    public String modelShrink;

    /**
     * <p>The name of the agent to be updated. Use the Name returned by GetAgent. This field is used to locate the target agent and is not used for renaming.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my-agent</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Specifies whether to publish the agent immediately after the update. Valid values:</p>
     * <ul>
     * <li>true: Saves a new draft version and then requests publication.</li>
     * <li>false or omitted: Saves only the definition.
     * Saving and publishing are not atomic operations. If the operation fails, call GetAgent to read the current version before retrying, instead of blindly repeating the update.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("PublishImmediately")
    public Boolean publishImmediately;

    /**
     * <p>The list of skill references. Omit this parameter if no modification is needed. Do not use an empty array to indicate retention or clearing. For official skills, specify only Source=OFFICIAL and SkillId. Name, Version, VersionSelector, or client artifact fields are not accepted. For custom skills, specify Name, and you can explicitly specify an existing integer Version.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Source&quot;:&quot;OFFICIAL&quot;,&quot;SkillId&quot;:&quot;dataworks-semantic&quot;}]</p>
     */
    @NameInMap("Skills")
    public String skillsShrink;

    /**
     * <p>The system prompt.</p>
     * 
     * <strong>example:</strong>
     * <p>You are an excellent ETL engineer</p>
     */
    @NameInMap("SystemPrompt")
    public String systemPrompt;

    /**
     * <p>The list of tool references. Omit this parameter if no modification is needed. The new backend retains existing tools even if an empty array is passed. A non-empty array replaces the references. Each item must include Kind and the corresponding configuration, and cannot contain only Name. Replace the MCP service and tool names in the example with actual values available to the current identity.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Kind&quot;:&quot;MCP_TOOLSET&quot;,&quot;McpServerName&quot;:&quot;mcp-a&quot;,&quot;McpItems&quot;:[&quot;only-this-tool&quot;]}]</p>
     */
    @NameInMap("Tools")
    public String toolsShrink;

    /**
     * <p>The visibility level.<br>Valid values:<br>- <code>TENANT</code>: Visible within the account.<br>- <code>PROJECT</code>: Visible to specified projects.<br>- <code>USER</code>: Visible to specified users.</p>
     * 
     * <strong>example:</strong>
     * <p>TENANT</p>
     */
    @NameInMap("Visibility")
    public String visibility;

    /**
     * <p>The visibility scope. The applicable fields depend on the Visibility value.</p>
     */
    @NameInMap("VisibilityScope")
    public String visibilityScopeShrink;

    public static UpdateAgentShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAgentShrinkRequest self = new UpdateAgentShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAgentShrinkRequest setCallableAgentsShrink(String callableAgentsShrink) {
        this.callableAgentsShrink = callableAgentsShrink;
        return this;
    }
    public String getCallableAgentsShrink() {
        return this.callableAgentsShrink;
    }

    public UpdateAgentShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateAgentShrinkRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateAgentShrinkRequest setEnvVarsShrink(String envVarsShrink) {
        this.envVarsShrink = envVarsShrink;
        return this;
    }
    public String getEnvVarsShrink() {
        return this.envVarsShrink;
    }

    public UpdateAgentShrinkRequest setExpectedVersion(Integer expectedVersion) {
        this.expectedVersion = expectedVersion;
        return this;
    }
    public Integer getExpectedVersion() {
        return this.expectedVersion;
    }

    public UpdateAgentShrinkRequest setExpertSuitesShrink(String expertSuitesShrink) {
        this.expertSuitesShrink = expertSuitesShrink;
        return this;
    }
    public String getExpertSuitesShrink() {
        return this.expertSuitesShrink;
    }

    public UpdateAgentShrinkRequest setInitialConfigOptionsShrink(String initialConfigOptionsShrink) {
        this.initialConfigOptionsShrink = initialConfigOptionsShrink;
        return this;
    }
    public String getInitialConfigOptionsShrink() {
        return this.initialConfigOptionsShrink;
    }

    public UpdateAgentShrinkRequest setMetadataShrink(String metadataShrink) {
        this.metadataShrink = metadataShrink;
        return this;
    }
    public String getMetadataShrink() {
        return this.metadataShrink;
    }

    public UpdateAgentShrinkRequest setModelShrink(String modelShrink) {
        this.modelShrink = modelShrink;
        return this;
    }
    public String getModelShrink() {
        return this.modelShrink;
    }

    public UpdateAgentShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateAgentShrinkRequest setPublishImmediately(Boolean publishImmediately) {
        this.publishImmediately = publishImmediately;
        return this;
    }
    public Boolean getPublishImmediately() {
        return this.publishImmediately;
    }

    public UpdateAgentShrinkRequest setSkillsShrink(String skillsShrink) {
        this.skillsShrink = skillsShrink;
        return this;
    }
    public String getSkillsShrink() {
        return this.skillsShrink;
    }

    public UpdateAgentShrinkRequest setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }
    public String getSystemPrompt() {
        return this.systemPrompt;
    }

    public UpdateAgentShrinkRequest setToolsShrink(String toolsShrink) {
        this.toolsShrink = toolsShrink;
        return this;
    }
    public String getToolsShrink() {
        return this.toolsShrink;
    }

    public UpdateAgentShrinkRequest setVisibility(String visibility) {
        this.visibility = visibility;
        return this;
    }
    public String getVisibility() {
        return this.visibility;
    }

    public UpdateAgentShrinkRequest setVisibilityScopeShrink(String visibilityScopeShrink) {
        this.visibilityScopeShrink = visibilityScopeShrink;
        return this;
    }
    public String getVisibilityScopeShrink() {
        return this.visibilityScopeShrink;
    }

}
