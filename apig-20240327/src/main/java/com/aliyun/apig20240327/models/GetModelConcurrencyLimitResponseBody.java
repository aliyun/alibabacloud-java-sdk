// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class GetModelConcurrencyLimitResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. The value is Ok if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The saved quotas, versions, and rule IDs for the current model.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;revision&quot;:1,&quot;appliedRevision&quot;:1,&quot;globalConcurrency&quot;:1800,&quot;consumers&quot;:[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;concurrency&quot;:300}],&quot;globalRuleId&quot;:&quot;model-concurrency/gw-example01/msc-example01/global&quot;,&quot;consumerRuleIds&quot;:{&quot;cs-example01&quot;:&quot;model-concurrency/gw-example01/msc-example01/consumer/cs-example01&quot;}}</p>
     */
    @NameInMap("data")
    public GetModelConcurrencyLimitResponseBodyData data;

    /**
     * <p>The cause of the error. This field can be omitted if the request is successful.</p>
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

    public static GetModelConcurrencyLimitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetModelConcurrencyLimitResponseBody self = new GetModelConcurrencyLimitResponseBody();
        return TeaModel.build(map, self);
    }

    public GetModelConcurrencyLimitResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetModelConcurrencyLimitResponseBody setData(GetModelConcurrencyLimitResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetModelConcurrencyLimitResponseBodyData getData() {
        return this.data;
    }

    public GetModelConcurrencyLimitResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetModelConcurrencyLimitResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetModelConcurrencyLimitResponseBodyDataConsumerGroups extends TeaModel {
        /**
         * <p>The maximum number of concurrent requests for each member of the group using this model.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("concurrency")
        public Long concurrency;

        /**
         * <p>The ID of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>csg-example01</p>
         */
        @NameInMap("consumerGroupId")
        public String consumerGroupId;

        public static GetModelConcurrencyLimitResponseBodyDataConsumerGroups build(java.util.Map<String, ?> map) throws Exception {
            GetModelConcurrencyLimitResponseBodyDataConsumerGroups self = new GetModelConcurrencyLimitResponseBodyDataConsumerGroups();
            return TeaModel.build(map, self);
        }

        public GetModelConcurrencyLimitResponseBodyDataConsumerGroups setConcurrency(Long concurrency) {
            this.concurrency = concurrency;
            return this;
        }
        public Long getConcurrency() {
            return this.concurrency;
        }

        public GetModelConcurrencyLimitResponseBodyDataConsumerGroups setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

    }

    public static class GetModelConcurrencyLimitResponseBodyDataConsumers extends TeaModel {
        /**
         * <p>The maximum number of concurrent requests for this consumer using this model.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("concurrency")
        public Long concurrency;

        /**
         * <p>The ID of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>cs-example01</p>
         */
        @NameInMap("consumerId")
        public String consumerId;

        public static GetModelConcurrencyLimitResponseBodyDataConsumers build(java.util.Map<String, ?> map) throws Exception {
            GetModelConcurrencyLimitResponseBodyDataConsumers self = new GetModelConcurrencyLimitResponseBodyDataConsumers();
            return TeaModel.build(map, self);
        }

        public GetModelConcurrencyLimitResponseBodyDataConsumers setConcurrency(Long concurrency) {
            this.concurrency = concurrency;
            return this;
        }
        public Long getConcurrency() {
            return this.concurrency;
        }

        public GetModelConcurrencyLimitResponseBodyDataConsumers setConsumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }
        public String getConsumerId() {
            return this.consumerId;
        }

    }

    public static class GetModelConcurrencyLimitResponseBodyData extends TeaModel {
        /**
         * <p>The configuration version that was most recently delivered to the control plane successfully.</p>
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
         * <p>{&quot;csg-example01&quot;:&quot;model-concurrency/gw-example01/msc-example01/consumer-group/csg-example01&quot;}</p>
         */
        @NameInMap("consumerGroupRuleIds")
        public java.util.Map<String, String> consumerGroupRuleIds;

        /**
         * <p>The list of per-member quotas for consumer groups. Members of the same group are counted independently.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;concurrency&quot;:300}]</p>
         */
        @NameInMap("consumerGroups")
        public java.util.List<GetModelConcurrencyLimitResponseBodyDataConsumerGroups> consumerGroups;

        /**
         * <p>The mapping from consumer IDs to model throttling rule IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cs-example01&quot;:&quot;model-concurrency/gw-example01/msc-example01/consumer/cs-example01&quot;}</p>
         */
        @NameInMap("consumerRuleIds")
        public java.util.Map<String, String> consumerRuleIds;

        /**
         * <p>The list of configured consumer quotas for this model.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;concurrency&quot;:300}]</p>
         */
        @NameInMap("consumers")
        public java.util.List<GetModelConcurrencyLimitResponseBodyDataConsumers> consumers;

        /**
         * <p>The instance ID of the dedicated AI gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-example01</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>The maximum number of concurrent requests shared by all consumers for this model within the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        @NameInMap("globalConcurrency")
        public Long globalConcurrency;

        /**
         * <p>The rule ID for the global quota of the model, which can be matched with the rule hits in the gateway throttling logs. This field is returned only when the global quota is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>model-concurrency/gw-example01/msc-example01/global</p>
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
         * <p>The saved version shared by the TPM, RPM, and concurrency configurations of the model. Pass this value as expectedRevision for subsequent modifications.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("revision")
        public Long revision;

        public static GetModelConcurrencyLimitResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetModelConcurrencyLimitResponseBodyData self = new GetModelConcurrencyLimitResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetModelConcurrencyLimitResponseBodyData setAppliedRevision(Long appliedRevision) {
            this.appliedRevision = appliedRevision;
            return this;
        }
        public Long getAppliedRevision() {
            return this.appliedRevision;
        }

        public GetModelConcurrencyLimitResponseBodyData setConsumerGroupRuleIds(java.util.Map<String, String> consumerGroupRuleIds) {
            this.consumerGroupRuleIds = consumerGroupRuleIds;
            return this;
        }
        public java.util.Map<String, String> getConsumerGroupRuleIds() {
            return this.consumerGroupRuleIds;
        }

        public GetModelConcurrencyLimitResponseBodyData setConsumerGroups(java.util.List<GetModelConcurrencyLimitResponseBodyDataConsumerGroups> consumerGroups) {
            this.consumerGroups = consumerGroups;
            return this;
        }
        public java.util.List<GetModelConcurrencyLimitResponseBodyDataConsumerGroups> getConsumerGroups() {
            return this.consumerGroups;
        }

        public GetModelConcurrencyLimitResponseBodyData setConsumerRuleIds(java.util.Map<String, String> consumerRuleIds) {
            this.consumerRuleIds = consumerRuleIds;
            return this;
        }
        public java.util.Map<String, String> getConsumerRuleIds() {
            return this.consumerRuleIds;
        }

        public GetModelConcurrencyLimitResponseBodyData setConsumers(java.util.List<GetModelConcurrencyLimitResponseBodyDataConsumers> consumers) {
            this.consumers = consumers;
            return this;
        }
        public java.util.List<GetModelConcurrencyLimitResponseBodyDataConsumers> getConsumers() {
            return this.consumers;
        }

        public GetModelConcurrencyLimitResponseBodyData setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public GetModelConcurrencyLimitResponseBodyData setGlobalConcurrency(Long globalConcurrency) {
            this.globalConcurrency = globalConcurrency;
            return this;
        }
        public Long getGlobalConcurrency() {
            return this.globalConcurrency;
        }

        public GetModelConcurrencyLimitResponseBodyData setGlobalRuleId(String globalRuleId) {
            this.globalRuleId = globalRuleId;
            return this;
        }
        public String getGlobalRuleId() {
            return this.globalRuleId;
        }

        public GetModelConcurrencyLimitResponseBodyData setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public GetModelConcurrencyLimitResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
