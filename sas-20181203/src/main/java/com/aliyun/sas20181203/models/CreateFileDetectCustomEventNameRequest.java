// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateFileDetectCustomEventNameRequest extends TeaModel {
    /**
     * <p>The alert name.</p>
     * 
     * <strong>example:</strong>
     * <p>WebShell</p>
     */
    @NameInMap("EventName")
    public String eventName;

    public static CreateFileDetectCustomEventNameRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateFileDetectCustomEventNameRequest self = new CreateFileDetectCustomEventNameRequest();
        return TeaModel.build(map, self);
    }

    public CreateFileDetectCustomEventNameRequest setEventName(String eventName) {
        this.eventName = eventName;
        return this;
    }
    public String getEventName() {
        return this.eventName;
    }

}
