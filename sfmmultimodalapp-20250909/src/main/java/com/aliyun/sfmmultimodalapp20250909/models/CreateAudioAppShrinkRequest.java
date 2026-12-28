// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class CreateAudioAppShrinkRequest extends TeaModel {
    @NameInMap("AppName")
    public String appName;

    @NameInMap("ModelConfig")
    public String modelConfigShrink;

    @NameInMap("Prompt")
    public String prompt;

    /**
     * <strong>example:</strong>
     * <p>llm-xxx</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static CreateAudioAppShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAudioAppShrinkRequest self = new CreateAudioAppShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateAudioAppShrinkRequest setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public CreateAudioAppShrinkRequest setModelConfigShrink(String modelConfigShrink) {
        this.modelConfigShrink = modelConfigShrink;
        return this;
    }
    public String getModelConfigShrink() {
        return this.modelConfigShrink;
    }

    public CreateAudioAppShrinkRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public CreateAudioAppShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
