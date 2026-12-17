// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwencreate20261120.models;

import com.aliyun.tea.*;

public class ActivateQwenCreateApiResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. <code>OK</code> indicates that the API operation returned the activation result. To check whether the service is activated, refer to <code>data.status</code>. If an error occurs, the corresponding error code is returned, such as <code>BAD_REQUEST</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The activation result for the Alibaba Cloud account to which the caller belongs, including the activation status and the reason if applicable. If a RAM user calls this operation, the result of the parent Alibaba Cloud account is returned.</p>
     */
    @NameInMap("data")
    public ActivateQwenCreateApiResponseBodyData data;

    /**
     * <p>The text description of <code>code</code>. If <code>code</code> is <code>OK</code>, the value is <code>success</code>. If the activation fails or the order needs to be verified, refer to <code>data.failMessage</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The ID of the request. Provide this value when you troubleshoot API call issues or contact technical support.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-request-001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ActivateQwenCreateApiResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ActivateQwenCreateApiResponseBody self = new ActivateQwenCreateApiResponseBody();
        return TeaModel.build(map, self);
    }

    public ActivateQwenCreateApiResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ActivateQwenCreateApiResponseBody setData(ActivateQwenCreateApiResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ActivateQwenCreateApiResponseBodyData getData() {
        return this.data;
    }

    public ActivateQwenCreateApiResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ActivateQwenCreateApiResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ActivateQwenCreateApiResponseBodyData extends TeaModel {
        /**
         * <p>The reason for failure or unsubscription when the status is <code>FAILED</code>, or the items to be verified when the status is <code>PENDING_CONFIRMATION</code>. This field is omitted when the status is <code>ACTIVE</code> or <code>ACTIVATING</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>The service has been unsubscribed and reactivation is not supported in the current period</p>
         */
        @NameInMap("failMessage")
        public String failMessage;

        /**
         * <p>The activation status. Valid values: <code>ACTIVATING</code>: The activation is in progress. <code>ACTIVE</code>: The service is activated. <code>FAILED</code>: The activation failed or the service is unsubscribed. <code>PENDING_CONFIRMATION</code>: The order or activation result is not confirmed. Contact technical support to verify the original order.</p>
         * 
         * <strong>example:</strong>
         * <p>FAILED</p>
         */
        @NameInMap("status")
        public String status;

        public static ActivateQwenCreateApiResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ActivateQwenCreateApiResponseBodyData self = new ActivateQwenCreateApiResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ActivateQwenCreateApiResponseBodyData setFailMessage(String failMessage) {
            this.failMessage = failMessage;
            return this;
        }
        public String getFailMessage() {
            return this.failMessage;
        }

        public ActivateQwenCreateApiResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
