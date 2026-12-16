// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ModifyP2pDesktopEgressModeResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>54925266-5f6c-4817-a004-094afcbc5e53</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ModifyP2pDesktopEgressModeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyP2pDesktopEgressModeResponseBody self = new ModifyP2pDesktopEgressModeResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyP2pDesktopEgressModeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
