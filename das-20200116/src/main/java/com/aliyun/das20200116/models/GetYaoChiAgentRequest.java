// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class GetYaoChiAgentRequest extends TeaModel {
    /**
     * <p>Optional. The additional information in JSON string format.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("ExtraInfo")
    public String extraInfo;

    /**
     * <p>Optional. Required for multimodal interaction. The resource paths for multimodal resources, such as OSS paths. Separate multiple paths with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;yaochi-agent/112xxxxx/2026-06-06/9273yyyyy/iwzzzzz.png&quot;]</p>
     */
    @NameInMap("ImageKeys")
    public String imageKeys;

    /**
     * <p>The sequence number of the last event received by the client during a reconnection. The value must be a non-negative integer. You must include the original SessionId and QueryId, and keep the original request content unchanged.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("LastEventId")
    public Long lastEventId;

    /**
     * <p>The JSON string of the AG-UI message array. Each message contains an id and a role, and the array must contain at least one valid user message. This parameter is used only when Protocol is set to agui and is mutually exclusive with Query and Resume.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;id&quot;:&quot;u1&quot;,&quot;role&quot;:&quot;user&quot;,&quot;content&quot;:&quot;Hello&quot;}]</p>
     */
    @NameInMap("Messages")
    public String messages;

    /**
     * <p>The conversation protocol. If omitted, the original protocol is used. To use AG-UI, set this parameter to agui for every request.</p>
     * 
     * <strong>example:</strong>
     * <p>agui</p>
     */
    @NameInMap("Protocol")
    public String protocol;

    /**
     * <p>The natural language description of the query.</p>
     * 
     * <strong>example:</strong>
     * <p>Are there any issues or abnormalities with my instance rm-xxx?</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The JSON string of the AG-UI array for resuming an interaction. Pass the original SessionId, use the interruptId returned by the interrupt event, and specify the payload based on the interaction type. This parameter is mutually exclusive with Query and Messages.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;interruptId&quot;:&quot;confirmation&quot;,&quot;status&quot;:&quot;resolved&quot;,&quot;payload&quot;:{&quot;approved&quot;:true}}]</p>
     */
    @NameInMap("Resume")
    public String resume;

    /**
     * <p>Optional. The session ID in UUID format. If this parameter is not specified, a new session is created. To maintain context in a conversation, use the same session ID.</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-xxxxxxxxxxxx</p>
     */
    @NameInMap("SessionId")
    public String sessionId;

    /**
     * <p>Optional. The source cloud service. Specifies the cloud service to which the query belongs. Default value: yaochi.</p>
     * 
     * <strong>example:</strong>
     * <p>yaochi</p>
     */
    @NameInMap("Source")
    public String source;

    public static GetYaoChiAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        GetYaoChiAgentRequest self = new GetYaoChiAgentRequest();
        return TeaModel.build(map, self);
    }

    public GetYaoChiAgentRequest setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
        return this;
    }
    public String getExtraInfo() {
        return this.extraInfo;
    }

    public GetYaoChiAgentRequest setImageKeys(String imageKeys) {
        this.imageKeys = imageKeys;
        return this;
    }
    public String getImageKeys() {
        return this.imageKeys;
    }

    public GetYaoChiAgentRequest setLastEventId(Long lastEventId) {
        this.lastEventId = lastEventId;
        return this;
    }
    public Long getLastEventId() {
        return this.lastEventId;
    }

    public GetYaoChiAgentRequest setMessages(String messages) {
        this.messages = messages;
        return this;
    }
    public String getMessages() {
        return this.messages;
    }

    public GetYaoChiAgentRequest setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }
    public String getProtocol() {
        return this.protocol;
    }

    public GetYaoChiAgentRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public GetYaoChiAgentRequest setResume(String resume) {
        this.resume = resume;
        return this;
    }
    public String getResume() {
        return this.resume;
    }

    public GetYaoChiAgentRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public GetYaoChiAgentRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

}
