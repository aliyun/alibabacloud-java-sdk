// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class SetNotifyConfigRequest extends TeaModel {
    /**
     * <p>The agent ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>39f8e0bc005e4f309379701645f4****</p>
     */
    @NameInMap("AIAgentId")
    public String AIAgentId;

    /**
     * <p>Required when custom OSS recording is enabled. The Object Storage Service (OSS) output directory prefix for sentence-level audio recording, in the format of <code>oss://&lt;bucket&gt;/&lt;prefix&gt;/</code>. The service automatically generates the recording directory and WAV file names under this prefix. This is not the path to a specific final WAV file, nor is it an HTTPS download URL.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-bucket/ai-agent-recordings/</p>
     */
    @NameInMap("AudioOssPath")
    public String audioOssPath;

    /**
     * <p>The URL for receiving callback notifications. By default, this parameter is not specified.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://customer.com/callback">http://customer.com/callback</a></p>
     */
    @NameInMap("CallbackUrl")
    public String callbackUrl;

    /**
     * <p>Specifies whether to enable user OSS output for sentence-level audio recording. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.
     * When this feature is enabled, you must also enable notifications, configure a callback URL, specify a valid OSS directory, and subscribe to the corresponding recording events.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableAudioRecording")
    public Boolean enableAudioRecording;

    /**
     * <p>Specifies whether to enable or disable event callbacks.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableNotify")
    public Boolean enableNotify;

    /**
     * <p>The event types. If you do not specify this parameter, all event types are selected. Valid values:</p>
     * <ul>
     * <li>agent_start: The agent is ready.</li>
     * <li>agent_stop: The agent is stopped.</li>
     * <li>error: A task error occurs.</li>
     * <li>session_start: The session is ready.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>agent_start,agent_stop,error</p>
     */
    @NameInMap("EventTypes")
    public String eventTypes;

    /**
     * <p>The authentication token for callbacks. This token is included in the Authorization header of the callback request. By default, this parameter is not specified.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJhcHBpZCI6ICIxMjM0MTIzNxxxxx</p>
     */
    @NameInMap("Token")
    public String token;

    public static SetNotifyConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        SetNotifyConfigRequest self = new SetNotifyConfigRequest();
        return TeaModel.build(map, self);
    }

    public SetNotifyConfigRequest setAIAgentId(String AIAgentId) {
        this.AIAgentId = AIAgentId;
        return this;
    }
    public String getAIAgentId() {
        return this.AIAgentId;
    }

    public SetNotifyConfigRequest setAudioOssPath(String audioOssPath) {
        this.audioOssPath = audioOssPath;
        return this;
    }
    public String getAudioOssPath() {
        return this.audioOssPath;
    }

    public SetNotifyConfigRequest setCallbackUrl(String callbackUrl) {
        this.callbackUrl = callbackUrl;
        return this;
    }
    public String getCallbackUrl() {
        return this.callbackUrl;
    }

    public SetNotifyConfigRequest setEnableAudioRecording(Boolean enableAudioRecording) {
        this.enableAudioRecording = enableAudioRecording;
        return this;
    }
    public Boolean getEnableAudioRecording() {
        return this.enableAudioRecording;
    }

    public SetNotifyConfigRequest setEnableNotify(Boolean enableNotify) {
        this.enableNotify = enableNotify;
        return this;
    }
    public Boolean getEnableNotify() {
        return this.enableNotify;
    }

    public SetNotifyConfigRequest setEventTypes(String eventTypes) {
        this.eventTypes = eventTypes;
        return this;
    }
    public String getEventTypes() {
        return this.eventTypes;
    }

    public SetNotifyConfigRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

}
