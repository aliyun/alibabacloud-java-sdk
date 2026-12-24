// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class FunctionRestriction extends TeaModel {
    /**
     * <p>Specifies whether invocations are disabled.</p>
     */
    @NameInMap("disable")
    public Boolean disable;

    /**
     * <p>The last modification time of the function invocation limit configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-01T10:00:00Z</p>
     */
    @NameInMap("lastModifiedTime")
    public String lastModifiedTime;

    /**
     * <p>The reason for disabling function invocations.</p>
     * 
     * <strong>example:</strong>
     * <p>Function invocation is disabled.</p>
     */
    @NameInMap("reason")
    public String reason;

    public static FunctionRestriction build(java.util.Map<String, ?> map) throws Exception {
        FunctionRestriction self = new FunctionRestriction();
        return TeaModel.build(map, self);
    }

    public FunctionRestriction setDisable(Boolean disable) {
        this.disable = disable;
        return this;
    }
    public Boolean getDisable() {
        return this.disable;
    }

    public FunctionRestriction setLastModifiedTime(String lastModifiedTime) {
        this.lastModifiedTime = lastModifiedTime;
        return this;
    }
    public String getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    public FunctionRestriction setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

}
