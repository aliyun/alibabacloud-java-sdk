// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class AgentEventStopReason extends TeaModel {
    /**
     * <p>The list of associated event IDs.</p>
     */
    @NameInMap("EventIds")
    public java.util.List<String> eventIds;

    /**
     * <p>The type.</p>
     * 
     * <strong>example:</strong>
     * <p>requires_action</p>
     */
    @NameInMap("Type")
    public String type;

    public static AgentEventStopReason build(java.util.Map<String, ?> map) throws Exception {
        AgentEventStopReason self = new AgentEventStopReason();
        return TeaModel.build(map, self);
    }

    public AgentEventStopReason setEventIds(java.util.List<String> eventIds) {
        this.eventIds = eventIds;
        return this;
    }
    public java.util.List<String> getEventIds() {
        return this.eventIds;
    }

    public AgentEventStopReason setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
