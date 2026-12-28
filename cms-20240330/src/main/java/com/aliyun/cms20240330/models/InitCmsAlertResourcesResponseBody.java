// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class InitCmsAlertResourcesResponseBody extends TeaModel {
    /**
     * <p>The business status code. The string <code>200</code> is returned when the alert resources are successfully initialized.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The error message returned when initialization fails. This field is omitted when initialization succeeds. An example of this field is the <code>InvalidWorkspaceName</code> error (HTTP 400) prompt returned when the workspace name contains invalid characters. A <code>code</code> value of <code>200</code> indicates successful initialization.</p>
     * 
     * <strong>example:</strong>
     * <p>The workspace name contains invalid characters.</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>7D36CBD2-8BE4-4C41-9B28-1A52BF7B54E9</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static InitCmsAlertResourcesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        InitCmsAlertResourcesResponseBody self = new InitCmsAlertResourcesResponseBody();
        return TeaModel.build(map, self);
    }

    public InitCmsAlertResourcesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public InitCmsAlertResourcesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public InitCmsAlertResourcesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
