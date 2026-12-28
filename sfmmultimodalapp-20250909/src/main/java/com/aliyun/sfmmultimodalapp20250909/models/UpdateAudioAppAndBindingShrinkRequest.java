// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class UpdateAudioAppAndBindingShrinkRequest extends TeaModel {
    @NameInMap("AppId")
    public String appId;

    @NameInMap("AppName")
    public String appName;

    @NameInMap("ModelConfig")
    public String modelConfigShrink;

    @NameInMap("Prompt")
    public String prompt;

    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static UpdateAudioAppAndBindingShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAudioAppAndBindingShrinkRequest self = new UpdateAudioAppAndBindingShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAudioAppAndBindingShrinkRequest setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public UpdateAudioAppAndBindingShrinkRequest setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public UpdateAudioAppAndBindingShrinkRequest setModelConfigShrink(String modelConfigShrink) {
        this.modelConfigShrink = modelConfigShrink;
        return this;
    }
    public String getModelConfigShrink() {
        return this.modelConfigShrink;
    }

    public UpdateAudioAppAndBindingShrinkRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public UpdateAudioAppAndBindingShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
