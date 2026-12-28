// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501.models;

import com.aliyun.tea.*;

public class SendRcsMessageResponseBody extends TeaModel {
    /**
     * <p>The diagnostic information returned when partial permission verification fails, used to troubleshoot denied operations. Restrict access scope and mask sensitive information when logging.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;AuthAction&quot;:&quot;dysms:SendRcsMessage&quot;}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The request processing result code. Returns OK when accepted successfully. If the call fails, troubleshoot the cause based on the error code. For example, InvalidParameter indicates invalid request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The description of the request processing result for troubleshooting reference. Determine the acceptance result based on Success and Code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The business result returned when the request is accepted successfully. Save the original value of the messageId field to associate subsequent message status receipts. If a successful response lacks this field, keep the RequestId for verification to avoid automatic resending.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;messageId&quot;:&quot;52ea74aa-bf6a-4c33-b995-7bdb0204f661&quot;}</p>
     */
    @NameInMap("Model")
    public java.util.Map<String, ?> model;

    /**
     * <p>The request ID of this API call. Save this value for troubleshooting. Use Model.messageId to associate message receipts.</p>
     * 
     * <strong>example:</strong>
     * <p>B7418E45-4A09-4A9B-8B07-3E9233012F12</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Specifies whether the send request has been accepted. A value of true and a Code of OK indicate that the platform has accepted the request. Refer to the corresponding status receipt to check whether the message is delivered or read.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SendRcsMessageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SendRcsMessageResponseBody self = new SendRcsMessageResponseBody();
        return TeaModel.build(map, self);
    }

    public SendRcsMessageResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public SendRcsMessageResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SendRcsMessageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SendRcsMessageResponseBody setModel(java.util.Map<String, ?> model) {
        this.model = model;
        return this;
    }
    public java.util.Map<String, ?> getModel() {
        return this.model;
    }

    public SendRcsMessageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SendRcsMessageResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
