// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetP2PTokenResponseBody extends TeaModel {
    /**
     * <p>The short-lived P2P credential, which is valid for 10 minutes.</p>
     * 
     * <strong>example:</strong>
     * <p>0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("P2PToken")
    public String p2PToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetP2PTokenResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetP2PTokenResponseBody self = new GetP2PTokenResponseBody();
        return TeaModel.build(map, self);
    }

    public GetP2PTokenResponseBody setP2PToken(String p2PToken) {
        this.p2PToken = p2PToken;
        return this;
    }
    public String getP2PToken() {
        return this.p2PToken;
    }

    public GetP2PTokenResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
