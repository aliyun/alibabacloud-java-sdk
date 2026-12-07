// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class StartRtcRobotInstanceRequest extends TeaModel {
    /**
     * <p>The RTC access token, which you must generate by using the RTC AppKey.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>abc***123</p>
     */
    @NameInMap("AuthToken")
    public String authToken;

    /**
     * <p>The RTC channel ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testId</p>
     */
    @NameInMap("ChannelId")
    public String channelId;

    /**
     * <p>The advanced call configurations. If specified, these configurations override the default configurations set when the AI agent was created. Otherwise, the default configurations are used.</p>
     */
    @NameInMap("Config")
    public StartRtcRobotInstanceRequestConfig config;

    /**
     * <p>The AI agent ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ca28b08ad3464ebcb42e5c0f7c6d2e89</p>
     */
    @NameInMap("RobotId")
    public String robotId;

    /**
     * <p>The custom user information.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("UserData")
    public String userData;

    /**
     * <p>The ID of the AI agent in the channel.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my-robot</p>
     */
    @NameInMap("UserId")
    public String userId;

    public static StartRtcRobotInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        StartRtcRobotInstanceRequest self = new StartRtcRobotInstanceRequest();
        return TeaModel.build(map, self);
    }

    public StartRtcRobotInstanceRequest setAuthToken(String authToken) {
        this.authToken = authToken;
        return this;
    }
    public String getAuthToken() {
        return this.authToken;
    }

    public StartRtcRobotInstanceRequest setChannelId(String channelId) {
        this.channelId = channelId;
        return this;
    }
    public String getChannelId() {
        return this.channelId;
    }

    public StartRtcRobotInstanceRequest setConfig(StartRtcRobotInstanceRequestConfig config) {
        this.config = config;
        return this;
    }
    public StartRtcRobotInstanceRequestConfig getConfig() {
        return this.config;
    }

    public StartRtcRobotInstanceRequest setRobotId(String robotId) {
        this.robotId = robotId;
        return this;
    }
    public String getRobotId() {
        return this.robotId;
    }

    public StartRtcRobotInstanceRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public StartRtcRobotInstanceRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public static class StartRtcRobotInstanceRequestConfig extends TeaModel {
        /**
         * <p>The maximum silence threshold at the end of an Automatic Speech Recognition (ASR) sentence, in milliseconds. When the user stops speaking and the silence duration reaches this threshold, the speech recognition service determines that the current sentence has ended. A smaller value enables faster responses, while a larger value helps preserve pauses within a sentence. This is not the timeout for hanging up due to user unresponsiveness. The default value for standard engines is <code>400</code>. The actual behavior may vary based on the specific ASR model and sentence segmentation strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        @NameInMap("AsrMaxSilence")
        public Integer asrMaxSilence;

        /**
         * <p>Specifies whether voice interruption is allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableVoiceInterrupt")
        public Boolean enableVoiceInterrupt;

        /**
         * <p>The greeting message, which is the first sentence the AI agent proactively speaks after the user joins the call.</p>
         * 
         * <strong>example:</strong>
         * <p>Hello, how can I help you?</p>
         */
        @NameInMap("Greeting")
        public String greeting;

        /**
         * <p>Specifies whether to enable voiceprint recognition and primary speaker identification to help distinguish the primary speaker from other speakers and reduce interference from non-primary speakers. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.
         * Default value: false. The effectiveness depends on the voiceprint registration status and the recognition results of the engine. This parameter does not act as an authentication switch.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("UseVoiceprint")
        public Boolean useVoiceprint;

        /**
         * <p>The tolerance duration after a remote user leaves the call, in seconds. If the user does not reconnect within this duration, the agent instance automatically stops. This parameter can be used to tolerate brief disconnections. The default value for standard engines is <code>5</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("UserOfflineTimeout")
        public Integer userOfflineTimeout;

        /**
         * <p>The timeout duration for waiting for the remote user to be ready after the agent successfully joins the call, in seconds. If the user does not become ready within this duration, the instance automatically stops. The default value for standard engines is <code>60</code>. This applies only to the initial wait for the user to be ready and does not represent the maximum duration of the entire call.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("UserOnlineTimeout")
        public Integer userOnlineTimeout;

        /**
         * <p>The voice ID.</p>
         * 
         * <strong>example:</strong>
         * <p>zhixiaoxia</p>
         */
        @NameInMap("VoiceId")
        public String voiceId;

        /**
         * <p>The voiceprint profile identifier, used to locate voiceprint storage within the same account and support subsequent read or update operations. This parameter is typically used with <code>UseVoiceprint=true</code>. It is not a text-to-speech (TTS) voice ID or voiceprint vector content. There is no fixed default ID. Use a stable business identifier that does not contain sensitive plaintext information.</p>
         * 
         * <strong>example:</strong>
         * <p>vp-user-001</p>
         */
        @NameInMap("VoiceprintId")
        public String voiceprintId;

        /**
         * <p>The audio volume parameter for the audio published by the agent to the RTC channel. This parameter adjusts the volume of the agent&quot;s voice heard by remote users. It does not control the microphone capture volume or the device system volume. The default value for the RTC transmission node is <code>100</code>, but the actual value depends on the workflow configuration. Use <code>100</code> as the recommended example value. Do not interpret <code>0</code> as the default value.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Volume")
        public Long volume;

        public static StartRtcRobotInstanceRequestConfig build(java.util.Map<String, ?> map) throws Exception {
            StartRtcRobotInstanceRequestConfig self = new StartRtcRobotInstanceRequestConfig();
            return TeaModel.build(map, self);
        }

        public StartRtcRobotInstanceRequestConfig setAsrMaxSilence(Integer asrMaxSilence) {
            this.asrMaxSilence = asrMaxSilence;
            return this;
        }
        public Integer getAsrMaxSilence() {
            return this.asrMaxSilence;
        }

        public StartRtcRobotInstanceRequestConfig setEnableVoiceInterrupt(Boolean enableVoiceInterrupt) {
            this.enableVoiceInterrupt = enableVoiceInterrupt;
            return this;
        }
        public Boolean getEnableVoiceInterrupt() {
            return this.enableVoiceInterrupt;
        }

        public StartRtcRobotInstanceRequestConfig setGreeting(String greeting) {
            this.greeting = greeting;
            return this;
        }
        public String getGreeting() {
            return this.greeting;
        }

        public StartRtcRobotInstanceRequestConfig setUseVoiceprint(Boolean useVoiceprint) {
            this.useVoiceprint = useVoiceprint;
            return this;
        }
        public Boolean getUseVoiceprint() {
            return this.useVoiceprint;
        }

        public StartRtcRobotInstanceRequestConfig setUserOfflineTimeout(Integer userOfflineTimeout) {
            this.userOfflineTimeout = userOfflineTimeout;
            return this;
        }
        public Integer getUserOfflineTimeout() {
            return this.userOfflineTimeout;
        }

        public StartRtcRobotInstanceRequestConfig setUserOnlineTimeout(Integer userOnlineTimeout) {
            this.userOnlineTimeout = userOnlineTimeout;
            return this;
        }
        public Integer getUserOnlineTimeout() {
            return this.userOnlineTimeout;
        }

        public StartRtcRobotInstanceRequestConfig setVoiceId(String voiceId) {
            this.voiceId = voiceId;
            return this;
        }
        public String getVoiceId() {
            return this.voiceId;
        }

        public StartRtcRobotInstanceRequestConfig setVoiceprintId(String voiceprintId) {
            this.voiceprintId = voiceprintId;
            return this;
        }
        public String getVoiceprintId() {
            return this.voiceprintId;
        }

        public StartRtcRobotInstanceRequestConfig setVolume(Long volume) {
            this.volume = volume;
            return this;
        }
        public Long getVolume() {
            return this.volume;
        }

    }

}
