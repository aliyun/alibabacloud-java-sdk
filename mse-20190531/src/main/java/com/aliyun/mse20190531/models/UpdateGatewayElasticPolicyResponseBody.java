// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateGatewayElasticPolicyResponseBody extends TeaModel {
    /**
     * <p>The business status code. A value of 200 indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>The update result of the elastic policy, which includes the unique ID of the target gateway.</p>
     */
    @NameInMap("Data")
    public UpdateGatewayElasticPolicyResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the request processing result. If the request fails, the cause of the failure is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>The request is processed successfully</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique ID of the request. You can provide this ID for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-5678-4ABC-9DEF-0123456789AB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. A value of true indicates success, and a value of false indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static UpdateGatewayElasticPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateGatewayElasticPolicyResponseBody self = new UpdateGatewayElasticPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateGatewayElasticPolicyResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public UpdateGatewayElasticPolicyResponseBody setData(UpdateGatewayElasticPolicyResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateGatewayElasticPolicyResponseBodyData getData() {
        return this.data;
    }

    public UpdateGatewayElasticPolicyResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateGatewayElasticPolicyResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateGatewayElasticPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateGatewayElasticPolicyResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateGatewayElasticPolicyResponseBodyData extends TeaModel {
        /**
         * <p>The unique ID of the gateway updated in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-1a2b3c4d5e6f****</p>
         */
        @NameInMap("GatewayUniqueId")
        public String gatewayUniqueId;

        public static UpdateGatewayElasticPolicyResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateGatewayElasticPolicyResponseBodyData self = new UpdateGatewayElasticPolicyResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateGatewayElasticPolicyResponseBodyData setGatewayUniqueId(String gatewayUniqueId) {
            this.gatewayUniqueId = gatewayUniqueId;
            return this;
        }
        public String getGatewayUniqueId() {
            return this.gatewayUniqueId;
        }

    }

}
