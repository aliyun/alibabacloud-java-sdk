// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class DescribeNotifyConfigResponseBody extends TeaModel {
    /**
     * <p>The OSS output directory prefix for sentence-level audio recording, in the format of <code>oss://&lt;bucket&gt;/&lt;prefix&gt;/</code>. This field is required when custom OSS recording is enabled. The service automatically generates the recording directory and WAV file names under this prefix. This is not the path to a specific final WAV file, nor is it an HTTPS download URL.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-bucket/ai-agent-recordings/</p>
     */
    @NameInMap("AudioOssPath")
    public String audioOssPath;

    /**
     * <p>The URL used to receive callback notifications.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://customer.com/callback">http://customer.com/callback</a></p>
     */
    @NameInMap("CallbackUrl")
    public String callbackUrl;

    /**
     * <p>Indicates whether to enable the user OSS output for sentence-level audio recording. Valid values:</p>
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
     * <p>Indicates whether notifications are enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableNotify")
    public Boolean enableNotify;

    /**
     * <p>The event types. If not specified, all event types are selected. Valid values:</p>
     * <ul>
     * <li>agent_start: The agent is ready.</li>
     * <li>agent_stop: The agent is stopped.</li>
     * <li>error: A task error occurred.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>agent_start,agent_stop,error</p>
     */
    @NameInMap("EventTypes")
    public String eventTypes;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>7B117AF5-2A16-412C-B127-FA6175ED1AD0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The authentication token for callbacks. This token is included in the Authorization header of the callback request.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJhcHBpZCI6ICIxMjM0MTIzNxxxxx</p>
     */
    @NameInMap("Token")
    public String token;

    public static DescribeNotifyConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeNotifyConfigResponseBody self = new DescribeNotifyConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeNotifyConfigResponseBody setAudioOssPath(String audioOssPath) {
        this.audioOssPath = audioOssPath;
        return this;
    }
    public String getAudioOssPath() {
        return this.audioOssPath;
    }

    public DescribeNotifyConfigResponseBody setCallbackUrl(String callbackUrl) {
        this.callbackUrl = callbackUrl;
        return this;
    }
    public String getCallbackUrl() {
        return this.callbackUrl;
    }

    public DescribeNotifyConfigResponseBody setEnableAudioRecording(Boolean enableAudioRecording) {
        this.enableAudioRecording = enableAudioRecording;
        return this;
    }
    public Boolean getEnableAudioRecording() {
        return this.enableAudioRecording;
    }

    public DescribeNotifyConfigResponseBody setEnableNotify(Boolean enableNotify) {
        this.enableNotify = enableNotify;
        return this;
    }
    public Boolean getEnableNotify() {
        return this.enableNotify;
    }

    public DescribeNotifyConfigResponseBody setEventTypes(String eventTypes) {
        this.eventTypes = eventTypes;
        return this;
    }
    public String getEventTypes() {
        return this.eventTypes;
    }

    public DescribeNotifyConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeNotifyConfigResponseBody setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

}
