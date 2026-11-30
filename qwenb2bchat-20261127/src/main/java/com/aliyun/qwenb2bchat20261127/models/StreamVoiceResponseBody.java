// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class StreamVoiceResponseBody extends TeaModel {
    /**
     * <p>Describes only the request identifier for the WebSocket access or handshake, and does not represent subsequent voice turns or audio results. After a successful connection, use the VoiceEvent text events and VoiceOutputAudio binary frames described below. The entire WSS connection cannot be processed as a single JSON response.</p>
     * 
     * <strong>example:</strong>
     * <p>example-platform-request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static StreamVoiceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        StreamVoiceResponseBody self = new StreamVoiceResponseBody();
        return TeaModel.build(map, self);
    }

    public StreamVoiceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
