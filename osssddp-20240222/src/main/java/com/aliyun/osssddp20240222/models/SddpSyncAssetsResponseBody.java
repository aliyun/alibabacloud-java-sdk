// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpSyncAssetsResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the asset synchronization request is accepted. A value of true indicates that the synchronization request is sent and the assets are subsequently updated.</p>
     */
    @NameInMap("Accepted")
    public Boolean accepted;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SddpSyncAssetsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpSyncAssetsResponseBody self = new SddpSyncAssetsResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpSyncAssetsResponseBody setAccepted(Boolean accepted) {
        this.accepted = accepted;
        return this;
    }
    public Boolean getAccepted() {
        return this.accepted;
    }

    public SddpSyncAssetsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
