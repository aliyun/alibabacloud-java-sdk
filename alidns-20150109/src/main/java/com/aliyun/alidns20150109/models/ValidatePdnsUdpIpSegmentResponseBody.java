// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class ValidatePdnsUdpIpSegmentResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ValidatePdnsUdpIpSegmentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ValidatePdnsUdpIpSegmentResponseBody self = new ValidatePdnsUdpIpSegmentResponseBody();
        return TeaModel.build(map, self);
    }

    public ValidatePdnsUdpIpSegmentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
