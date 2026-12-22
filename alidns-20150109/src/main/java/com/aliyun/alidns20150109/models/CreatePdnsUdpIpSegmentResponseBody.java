// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class CreatePdnsUdpIpSegmentResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The validation result code returned when the IP address range is created. This parameter is empty if the validation succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>PdnsUdpIpSegment.Ip.Overlapped</p>
     */
    @NameInMap("ValidMessage")
    public String validMessage;

    public static CreatePdnsUdpIpSegmentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreatePdnsUdpIpSegmentResponseBody self = new CreatePdnsUdpIpSegmentResponseBody();
        return TeaModel.build(map, self);
    }

    public CreatePdnsUdpIpSegmentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreatePdnsUdpIpSegmentResponseBody setValidMessage(String validMessage) {
        this.validMessage = validMessage;
        return this;
    }
    public String getValidMessage() {
        return this.validMessage;
    }

}
