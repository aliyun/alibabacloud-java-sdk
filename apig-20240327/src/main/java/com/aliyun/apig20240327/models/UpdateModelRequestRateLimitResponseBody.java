// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateModelRequestRateLimitResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. The value is Ok if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The saved quotas, version, and rule IDs for the current model.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;revision&quot;:1,&quot;appliedRevision&quot;:1,&quot;globalRpm&quot;:1800,&quot;consumers&quot;:[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;rpm&quot;:300}],&quot;globalRuleId&quot;:&quot;model-rpm/gw-example01/msc-example01/global&quot;,&quot;consumerRuleIds&quot;:{&quot;cs-example01&quot;:&quot;model-rpm/gw-example01/msc-example01/consumer/cs-example01&quot;}}</p>
     */
    @NameInMap("data")
    public UpdateModelRequestRateLimitResponseBodyData data;

    /**
     * <p>The cause of the error. This parameter can be omitted if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified gateway does not exist.</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>7A35E9B2-4C16-4E90-8A71-24F3BB508C01</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateModelRequestRateLimitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateModelRequestRateLimitResponseBody self = new UpdateModelRequestRateLimitResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateModelRequestRateLimitResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateModelRequestRateLimitResponseBody setData(UpdateModelRequestRateLimitResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateModelRequestRateLimitResponseBodyData getData() {
        return this.data;
    }

    public UpdateModelRequestRateLimitResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateModelRequestRateLimitResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdateModelRequestRateLimitResponseBodyDataConsumerGroups extends TeaModel {
        /**
         * <p>The consumer group ID. This parameter is required when submitting rules for the group.</p>
         * 
         * <strong>example:</strong>
         * <p>csg-example01</p>
         */
        @NameInMap("consumerGroupId")
        public String consumerGroupId;

        /**
         * <p>The requests per minute (RPM) limit for each member of the group using the model. This parameter is required when submitting rules for the group.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("rpm")
        public Long rpm;

        public static UpdateModelRequestRateLimitResponseBodyDataConsumerGroups build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelRequestRateLimitResponseBodyDataConsumerGroups self = new UpdateModelRequestRateLimitResponseBodyDataConsumerGroups();
            return TeaModel.build(map, self);
        }

        public UpdateModelRequestRateLimitResponseBodyDataConsumerGroups setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        public UpdateModelRequestRateLimitResponseBodyDataConsumerGroups setRpm(Long rpm) {
            this.rpm = rpm;
            return this;
        }
        public Long getRpm() {
            return this.rpm;
        }

    }

    public static class UpdateModelRequestRateLimitResponseBodyDataConsumers extends TeaModel {
        /**
         * <p>The consumer ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cs-example01</p>
         */
        @NameInMap("consumerId")
        public String consumerId;

        /**
         * <p>The requests per minute (RPM) limit for the consumer using the model.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("rpm")
        public Long rpm;

        public static UpdateModelRequestRateLimitResponseBodyDataConsumers build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelRequestRateLimitResponseBodyDataConsumers self = new UpdateModelRequestRateLimitResponseBodyDataConsumers();
            return TeaModel.build(map, self);
        }

        public UpdateModelRequestRateLimitResponseBodyDataConsumers setConsumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }
        public String getConsumerId() {
            return this.consumerId;
        }

        public UpdateModelRequestRateLimitResponseBodyDataConsumers setRpm(Long rpm) {
            this.rpm = rpm;
            return this;
        }
        public Long getRpm() {
            return this.rpm;
        }

    }

    public static class UpdateModelRequestRateLimitResponseBodyData extends TeaModel {
        /**
         * <p>The configuration version that was most recently and successfully delivered to the control plane.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("appliedRevision")
        public Long appliedRevision;

        /**
         * <p>The mapping of consumer group IDs to model rate limiting rule IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;csg-example01&quot;:&quot;model-rpm/gw-example01/msc-example01/consumer-group/csg-example01&quot;}</p>
         */
        @NameInMap("consumerGroupRuleIds")
        public java.util.Map<String, String> consumerGroupRuleIds;

        /**
         * <p>The list of per-member quotas for consumer groups. Members in the same group are counted independently.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;rpm&quot;:300}]</p>
         */
        @NameInMap("consumerGroups")
        public java.util.List<UpdateModelRequestRateLimitResponseBodyDataConsumerGroups> consumerGroups;

        /**
         * <p>The mapping of consumer IDs to model rate limiting rule IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cs-example01&quot;:&quot;model-rpm/gw-example01/msc-example01/consumer/cs-example01&quot;}</p>
         */
        @NameInMap("consumerRuleIds")
        public java.util.Map<String, String> consumerRuleIds;

        /**
         * <p>The list of configured consumer quotas for the model.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;rpm&quot;:300}]</p>
         */
        @NameInMap("consumers")
        public java.util.List<UpdateModelRequestRateLimitResponseBodyDataConsumers> consumers;

        /**
         * <p>The instance ID of the dedicated AI gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-example01</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>The global requests per minute (RPM) limit for the model shared by all consumers within the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        @NameInMap("globalRpm")
        public Long globalRpm;

        /**
         * <p>The rule ID for the global model quota. This ID corresponds to the rule hits in the gateway throttling logs. This field is returned only when a global quota is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>model-rpm/gw-example01/msc-example01/global</p>
         */
        @NameInMap("globalRuleId")
        public String globalRuleId;

        /**
         * <p>The actual model card ID that starts with mc- or msc-, or the logical model ID that starts with vm-.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-example01</p>
         */
        @NameInMap("modelId")
        public String modelId;

        /**
         * <p>The saved version shared by the model TPM and RPM configurations. Pass this value as expectedRevision for subsequent modifications.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("revision")
        public Long revision;

        public static UpdateModelRequestRateLimitResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelRequestRateLimitResponseBodyData self = new UpdateModelRequestRateLimitResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateModelRequestRateLimitResponseBodyData setAppliedRevision(Long appliedRevision) {
            this.appliedRevision = appliedRevision;
            return this;
        }
        public Long getAppliedRevision() {
            return this.appliedRevision;
        }

        public UpdateModelRequestRateLimitResponseBodyData setConsumerGroupRuleIds(java.util.Map<String, String> consumerGroupRuleIds) {
            this.consumerGroupRuleIds = consumerGroupRuleIds;
            return this;
        }
        public java.util.Map<String, String> getConsumerGroupRuleIds() {
            return this.consumerGroupRuleIds;
        }

        public UpdateModelRequestRateLimitResponseBodyData setConsumerGroups(java.util.List<UpdateModelRequestRateLimitResponseBodyDataConsumerGroups> consumerGroups) {
            this.consumerGroups = consumerGroups;
            return this;
        }
        public java.util.List<UpdateModelRequestRateLimitResponseBodyDataConsumerGroups> getConsumerGroups() {
            return this.consumerGroups;
        }

        public UpdateModelRequestRateLimitResponseBodyData setConsumerRuleIds(java.util.Map<String, String> consumerRuleIds) {
            this.consumerRuleIds = consumerRuleIds;
            return this;
        }
        public java.util.Map<String, String> getConsumerRuleIds() {
            return this.consumerRuleIds;
        }

        public UpdateModelRequestRateLimitResponseBodyData setConsumers(java.util.List<UpdateModelRequestRateLimitResponseBodyDataConsumers> consumers) {
            this.consumers = consumers;
            return this;
        }
        public java.util.List<UpdateModelRequestRateLimitResponseBodyDataConsumers> getConsumers() {
            return this.consumers;
        }

        public UpdateModelRequestRateLimitResponseBodyData setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public UpdateModelRequestRateLimitResponseBodyData setGlobalRpm(Long globalRpm) {
            this.globalRpm = globalRpm;
            return this;
        }
        public Long getGlobalRpm() {
            return this.globalRpm;
        }

        public UpdateModelRequestRateLimitResponseBodyData setGlobalRuleId(String globalRuleId) {
            this.globalRuleId = globalRuleId;
            return this;
        }
        public String getGlobalRuleId() {
            return this.globalRuleId;
        }

        public UpdateModelRequestRateLimitResponseBodyData setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public UpdateModelRequestRateLimitResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
