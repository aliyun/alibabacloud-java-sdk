// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictFailure extends TeaModel {
    /**
     * <p>检测阶段的安全失败码，不是接口调用错误码。</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>安全通用失败说明，不包含客户配置、SQL、URL 或凭证。</p>
     */
    @NameInMap("message")
    public String message;

    public static AlertTargetConflictFailure build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictFailure self = new AlertTargetConflictFailure();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictFailure setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public AlertTargetConflictFailure setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

}
