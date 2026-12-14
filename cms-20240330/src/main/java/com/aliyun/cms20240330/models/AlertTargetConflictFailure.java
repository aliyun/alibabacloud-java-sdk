// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictFailure extends TeaModel {
    /**
     * <p>The security failure code during the detection phase, which is not an API call error code.</p>
     * 
     * <strong>example:</strong>
     * <p>DETECTION_READ_TIMEOUT</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The general security failure description, which does not contain customer configurations, SQL statements, URLs, or credentials.</p>
     * 
     * <strong>example:</strong>
     * <p>The detection timed out while reading source data. Try again later</p>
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
