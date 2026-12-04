// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetLogTicketResponseBody extends TeaModel {
    /**
     * <p>The Simple Log Service ticket.</p>
     * 
     * <strong>example:</strong>
     * <p>bpFk***********************************************************************************************************************************************************************************************************************************************************************cNp4</p>
     */
    @NameInMap("LogTicket")
    public String logTicket;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>173326*******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetLogTicketResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLogTicketResponseBody self = new GetLogTicketResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLogTicketResponseBody setLogTicket(String logTicket) {
        this.logTicket = logTicket;
        return this;
    }
    public String getLogTicket() {
        return this.logTicket;
    }

    public GetLogTicketResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
