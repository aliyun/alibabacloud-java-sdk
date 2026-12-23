// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220302.models;

import com.aliyun.tea.*;

public class TextModerationRequest extends TeaModel {
    /**
     * <p>The service is offline and unavailable. The type of the moderation service. Valid values:</p>
     * <ul>
     * <li>nickname_detection: user nicknames</li>
     * <li>chat_detection: chat interactions</li>
     * <li>comment_detection: feed comments</li>
     * <li>pgc_detection: professionally generated content (PGC) for teaching materials</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>nickname_detection</p>
     */
    @NameInMap("Service")
    public String service;

    /**
     * <p>The set of parameters required by the moderation service. The value is a JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;content&quot;:&quot;The map is still dark&quot;}</p>
     */
    @NameInMap("ServiceParameters")
    public String serviceParameters;

    public static TextModerationRequest build(java.util.Map<String, ?> map) throws Exception {
        TextModerationRequest self = new TextModerationRequest();
        return TeaModel.build(map, self);
    }

    public TextModerationRequest setService(String service) {
        this.service = service;
        return this;
    }
    public String getService() {
        return this.service;
    }

    public TextModerationRequest setServiceParameters(String serviceParameters) {
        this.serviceParameters = serviceParameters;
        return this;
    }
    public String getServiceParameters() {
        return this.serviceParameters;
    }

}
