// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class UpdateOptimizeTaskResponseBody extends TeaModel {
    /**
     * <p>The version number and update time returned when saving managed backtesting configurations. Idempotent replays return the original receipt from the first save.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;revision&quot;:19,&quot;updateTime&quot;:&quot;2026-12-15T06:00:00.123456Z&quot;}</p>
     */
    @NameInMap("extra")
    public java.util.Map<String, ?> extra;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-3D4E-5F6G-7H8I9J0K1L2M</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateOptimizeTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateOptimizeTaskResponseBody self = new UpdateOptimizeTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateOptimizeTaskResponseBody setExtra(java.util.Map<String, ?> extra) {
        this.extra = extra;
        return this;
    }
    public java.util.Map<String, ?> getExtra() {
        return this.extra;
    }

    public UpdateOptimizeTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
