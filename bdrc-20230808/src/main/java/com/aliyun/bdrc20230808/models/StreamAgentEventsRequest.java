// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class StreamAgentEventsRequest extends TeaModel {
    /**
     * <p>Specifies the event ID after which to start receiving events for breakpoint resumption. If this parameter is not specified, the reception starts from the beginning.</p>
     * 
     * <strong>example:</strong>
     * <p>evt_00***2gh8</p>
     */
    @NameInMap("LastEventId")
    public String lastEventId;

    public static StreamAgentEventsRequest build(java.util.Map<String, ?> map) throws Exception {
        StreamAgentEventsRequest self = new StreamAgentEventsRequest();
        return TeaModel.build(map, self);
    }

    public StreamAgentEventsRequest setLastEventId(String lastEventId) {
        this.lastEventId = lastEventId;
        return this;
    }
    public String getLastEventId() {
        return this.lastEventId;
    }

}
