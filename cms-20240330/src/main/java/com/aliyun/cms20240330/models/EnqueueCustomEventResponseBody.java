// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnqueueCustomEventResponseBody extends TeaModel {
    /**
     * <p>The IDs of the events reported in this request in normal mode. If multiple events are reported at a time, the IDs are separated by commas.</p>
     * 
     * <strong>example:</strong>
     * <p>e3da2c139b02463a9d60b5545b1ca1f5</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>cms_c7a819b420c648bda8e1f5d02634c987</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static EnqueueCustomEventResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnqueueCustomEventResponseBody self = new EnqueueCustomEventResponseBody();
        return TeaModel.build(map, self);
    }

    public EnqueueCustomEventResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public EnqueueCustomEventResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
