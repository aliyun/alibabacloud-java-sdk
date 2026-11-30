// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class CreateFlussInstanceResponseBody extends TeaModel {
    /**
     * <p>The order information returned after the instance is created, including the order ID and the instance ID.</p>
     */
    @NameInMap("OrderInfo")
    public CreateFlussInstanceResponseBodyOrderInfo orderInfo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>67F33190-946B-1105-B6A1-E2DF0426DD51</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CreateFlussInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateFlussInstanceResponseBody self = new CreateFlussInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateFlussInstanceResponseBody setOrderInfo(CreateFlussInstanceResponseBodyOrderInfo orderInfo) {
        this.orderInfo = orderInfo;
        return this;
    }
    public CreateFlussInstanceResponseBodyOrderInfo getOrderInfo() {
        return this.orderInfo;
    }

    public CreateFlussInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateFlussInstanceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateFlussInstanceResponseBodyOrderInfo extends TeaModel {
        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>fluss-cn-xxx</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>210406354694567</p>
         */
        @NameInMap("OrderId")
        public Long orderId;

        public static CreateFlussInstanceResponseBodyOrderInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateFlussInstanceResponseBodyOrderInfo self = new CreateFlussInstanceResponseBodyOrderInfo();
            return TeaModel.build(map, self);
        }

        public CreateFlussInstanceResponseBodyOrderInfo setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateFlussInstanceResponseBodyOrderInfo setOrderId(Long orderId) {
            this.orderId = orderId;
            return this;
        }
        public Long getOrderId() {
            return this.orderId;
        }

    }

}
