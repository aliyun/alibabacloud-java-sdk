// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class GetModelRequestRateLimitResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. The value is Ok if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The saved limits, revision, and rule IDs of the current model.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;revision&quot;:1,&quot;appliedRevision&quot;:1,&quot;globalRpm&quot;:1800,&quot;consumers&quot;:[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;rpm&quot;:300}],&quot;globalRuleId&quot;:&quot;model-rpm/gw-example01/msc-example01/global&quot;,&quot;consumerRuleIds&quot;:{&quot;cs-example01&quot;:&quot;model-rpm/gw-example01/msc-example01/consumer/cs-example01&quot;}}</p>
     */
    @NameInMap("data")
    public GetModelRequestRateLimitResponseBodyData data;

    /**
     * <p>The error message. This field is omitted if the request is successful.</p>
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

    public static GetModelRequestRateLimitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetModelRequestRateLimitResponseBody self = new GetModelRequestRateLimitResponseBody();
        return TeaModel.build(map, self);
    }

    public GetModelRequestRateLimitResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetModelRequestRateLimitResponseBody setData(GetModelRequestRateLimitResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetModelRequestRateLimitResponseBodyData getData() {
        return this.data;
    }

    public GetModelRequestRateLimitResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetModelRequestRateLimitResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetModelRequestRateLimitResponseBodyDataConsumerGroups extends TeaModel {
        /**
         * <p>The ID of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>csg-example01</p>
         */
        @NameInMap("consumerGroupId")
        public String consumerGroupId;

        /**
         * <p>The requests per minute (RPM) limit for each member of the group when using this model.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("rpm")
        public Long rpm;

        public static GetModelRequestRateLimitResponseBodyDataConsumerGroups build(java.util.Map<String, ?> map) throws Exception {
            GetModelRequestRateLimitResponseBodyDataConsumerGroups self = new GetModelRequestRateLimitResponseBodyDataConsumerGroups();
            return TeaModel.build(map, self);
        }

        public GetModelRequestRateLimitResponseBodyDataConsumerGroups setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        public GetModelRequestRateLimitResponseBodyDataConsumerGroups setRpm(Long rpm) {
            this.rpm = rpm;
            return this;
        }
        public Long getRpm() {
            return this.rpm;
        }

    }

    public static class GetModelRequestRateLimitResponseBodyDataConsumers extends TeaModel {
        /**
         * <p>The ID of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>cs-example01</p>
         */
        @NameInMap("consumerId")
        public String consumerId;

        /**
         * <p>The requests per minute (RPM) limit for the consumer when using this model.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("rpm")
        public Long rpm;

        public static GetModelRequestRateLimitResponseBodyDataConsumers build(java.util.Map<String, ?> map) throws Exception {
            GetModelRequestRateLimitResponseBodyDataConsumers self = new GetModelRequestRateLimitResponseBodyDataConsumers();
            return TeaModel.build(map, self);
        }

        public GetModelRequestRateLimitResponseBodyDataConsumers setConsumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }
        public String getConsumerId() {
            return this.consumerId;
        }

        public GetModelRequestRateLimitResponseBodyDataConsumers setRpm(Long rpm) {
            this.rpm = rpm;
            return this;
        }
        public Long getRpm() {
            return this.rpm;
        }

    }

    public static class GetModelRequestRateLimitResponseBodyData extends TeaModel {
        /**
         * <p>The configuration revision that was most recently applied to the control plane.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("appliedRevision")
        public Long appliedRevision;

        /**
         * <p>The mapping from consumer group IDs to model throttling rule IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;csg-example01&quot;:&quot;model-rpm/gw-example01/msc-example01/consumer-group/csg-example01&quot;}</p>
         */
        @NameInMap("consumerGroupRuleIds")
        public java.util.Map<String, String> consumerGroupRuleIds;

        /**
         * <p>The list of per-member limits for consumer groups. Members in the same group are counted independently.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;rpm&quot;:300}]</p>
         */
        @NameInMap("consumerGroups")
        public java.util.List<GetModelRequestRateLimitResponseBodyDataConsumerGroups> consumerGroups;

        /**
         * <p>The mapping from consumer IDs to model throttling rule IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cs-example01&quot;:&quot;model-rpm/gw-example01/msc-example01/consumer/cs-example01&quot;}</p>
         */
        @NameInMap("consumerRuleIds")
        public java.util.Map<String, String> consumerRuleIds;

        /**
         * <p>The list of configured consumer limits for this model.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;rpm&quot;:300}]</p>
         */
        @NameInMap("consumers")
        public java.util.List<GetModelRequestRateLimitResponseBodyDataConsumers> consumers;

        /**
         * <p>The instance ID of the dedicated AI gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-example01</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>The global requests per minute (RPM) limit shared by all consumers for this model within the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        @NameInMap("globalRpm")
        public Long globalRpm;

        /**
         * <p>The rule ID for the global limit of the model, which can be matched with the rule hits in the gateway throttling logs. This field is returned only when the global limit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>model-rpm/gw-example01/msc-example01/global</p>
         */
        @NameInMap("globalRuleId")
        public String globalRuleId;

        /**
         * <p>The actual model card ID (starting with mc- or msc-) or the logical model ID (starting with vm-).</p>
         * 
         * <strong>example:</strong>
         * <p>msc-example01</p>
         */
        @NameInMap("modelId")
        public String modelId;

        /**
         * <p>The saved revision shared by the tokens per minute (TPM) and requests per minute (RPM) configurations of the model. Pass this value as expectedRevision in subsequent modifications.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("revision")
        public Long revision;

        public static GetModelRequestRateLimitResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetModelRequestRateLimitResponseBodyData self = new GetModelRequestRateLimitResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetModelRequestRateLimitResponseBodyData setAppliedRevision(Long appliedRevision) {
            this.appliedRevision = appliedRevision;
            return this;
        }
        public Long getAppliedRevision() {
            return this.appliedRevision;
        }

        public GetModelRequestRateLimitResponseBodyData setConsumerGroupRuleIds(java.util.Map<String, String> consumerGroupRuleIds) {
            this.consumerGroupRuleIds = consumerGroupRuleIds;
            return this;
        }
        public java.util.Map<String, String> getConsumerGroupRuleIds() {
            return this.consumerGroupRuleIds;
        }

        public GetModelRequestRateLimitResponseBodyData setConsumerGroups(java.util.List<GetModelRequestRateLimitResponseBodyDataConsumerGroups> consumerGroups) {
            this.consumerGroups = consumerGroups;
            return this;
        }
        public java.util.List<GetModelRequestRateLimitResponseBodyDataConsumerGroups> getConsumerGroups() {
            return this.consumerGroups;
        }

        public GetModelRequestRateLimitResponseBodyData setConsumerRuleIds(java.util.Map<String, String> consumerRuleIds) {
            this.consumerRuleIds = consumerRuleIds;
            return this;
        }
        public java.util.Map<String, String> getConsumerRuleIds() {
            return this.consumerRuleIds;
        }

        public GetModelRequestRateLimitResponseBodyData setConsumers(java.util.List<GetModelRequestRateLimitResponseBodyDataConsumers> consumers) {
            this.consumers = consumers;
            return this;
        }
        public java.util.List<GetModelRequestRateLimitResponseBodyDataConsumers> getConsumers() {
            return this.consumers;
        }

        public GetModelRequestRateLimitResponseBodyData setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public GetModelRequestRateLimitResponseBodyData setGlobalRpm(Long globalRpm) {
            this.globalRpm = globalRpm;
            return this;
        }
        public Long getGlobalRpm() {
            return this.globalRpm;
        }

        public GetModelRequestRateLimitResponseBodyData setGlobalRuleId(String globalRuleId) {
            this.globalRuleId = globalRuleId;
            return this;
        }
        public String getGlobalRuleId() {
            return this.globalRuleId;
        }

        public GetModelRequestRateLimitResponseBodyData setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public GetModelRequestRateLimitResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
