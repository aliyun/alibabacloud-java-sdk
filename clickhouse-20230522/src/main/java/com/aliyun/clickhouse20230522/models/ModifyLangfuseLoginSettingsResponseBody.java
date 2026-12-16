// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.clickhouse20230522.models;

import com.aliyun.tea.*;

public class ModifyLangfuseLoginSettingsResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F5178C10-1407-4987-9133-DE4DC9119F75</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ModifyLangfuseLoginSettingsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyLangfuseLoginSettingsResponseBody self = new ModifyLangfuseLoginSettingsResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyLangfuseLoginSettingsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
