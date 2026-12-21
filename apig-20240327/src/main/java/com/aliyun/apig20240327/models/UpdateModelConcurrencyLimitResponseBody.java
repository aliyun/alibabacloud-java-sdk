// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateModelConcurrencyLimitResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. The value is Ok if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The saved limits, version, and rule IDs of the current model.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;revision&quot;:1,&quot;appliedRevision&quot;:1,&quot;globalConcurrency&quot;:1800,&quot;consumers&quot;:[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;concurrency&quot;:300}],&quot;globalRuleId&quot;:&quot;model-concurrency/gw-example01/msc-example01/global&quot;,&quot;consumerRuleIds&quot;:{&quot;cs-example01&quot;:&quot;model-concurrency/gw-example01/msc-example01/consumer/cs-example01&quot;}}</p>
     */
    @NameInMap("data")
    public UpdateModelConcurrencyLimitResponseBodyData data;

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

    public static UpdateModelConcurrencyLimitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateModelConcurrencyLimitResponseBody self = new UpdateModelConcurrencyLimitResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateModelConcurrencyLimitResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateModelConcurrencyLimitResponseBody setData(UpdateModelConcurrencyLimitResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateModelConcurrencyLimitResponseBodyData getData() {
        return this.data;
    }

    public UpdateModelConcurrencyLimitResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateModelConcurrencyLimitResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdateModelConcurrencyLimitResponseBodyDataConsumerGroups extends TeaModel {
        /**
         * <p>The maximum number of concurrent requests for each member of the group using the model. This parameter is required when submitting rules for the group.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("concurrency")
        public Long concurrency;

        /**
         * <p>The consumer group ID. This parameter is required when submitting rules for the group.</p>
         * 
         * <strong>example:</strong>
         * <p>csg-example01</p>
         */
        @NameInMap("consumerGroupId")
        public String consumerGroupId;

        public static UpdateModelConcurrencyLimitResponseBodyDataConsumerGroups build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConcurrencyLimitResponseBodyDataConsumerGroups self = new UpdateModelConcurrencyLimitResponseBodyDataConsumerGroups();
            return TeaModel.build(map, self);
        }

        public UpdateModelConcurrencyLimitResponseBodyDataConsumerGroups setConcurrency(Long concurrency) {
            this.concurrency = concurrency;
            return this;
        }
        public Long getConcurrency() {
            return this.concurrency;
        }

        public UpdateModelConcurrencyLimitResponseBodyDataConsumerGroups setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

    }

    public static class UpdateModelConcurrencyLimitResponseBodyDataConsumers extends TeaModel {
        /**
         * <p>The maximum number of concurrent requests for the consumer using the model.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("concurrency")
        public Long concurrency;

        /**
         * <p>The consumer ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cs-example01</p>
         */
        @NameInMap("consumerId")
        public String consumerId;

        public static UpdateModelConcurrencyLimitResponseBodyDataConsumers build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConcurrencyLimitResponseBodyDataConsumers self = new UpdateModelConcurrencyLimitResponseBodyDataConsumers();
            return TeaModel.build(map, self);
        }

        public UpdateModelConcurrencyLimitResponseBodyDataConsumers setConcurrency(Long concurrency) {
            this.concurrency = concurrency;
            return this;
        }
        public Long getConcurrency() {
            return this.concurrency;
        }

        public UpdateModelConcurrencyLimitResponseBodyDataConsumers setConsumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }
        public String getConsumerId() {
            return this.consumerId;
        }

    }

    public static class UpdateModelConcurrencyLimitResponseBodyData extends TeaModel {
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
         * <p>The list of per-member limits for consumer groups. Members of the same group are counted independently.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;concurrency&quot;:300}]</p>
         */
        @NameInMap("consumerGroups")
        public java.util.List<UpdateModelConcurrencyLimitResponseBodyDataConsumerGroups> consumerGroups;

        /**
         * <p>The mapping from consumer IDs to model throttling rule IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cs-example01&quot;:&quot;model-concurrency/gw-example01/msc-example01/consumer/cs-example01&quot;}</p>
         */
        @NameInMap("consumerRuleIds")
        public java.util.Map<String, String> consumerRuleIds;

        /**
         * <p>The list of configured consumer limits for the model.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;concurrency&quot;:300}]</p>
         */
        @NameInMap("consumers")
        public java.util.List<UpdateModelConcurrencyLimitResponseBodyDataConsumers> consumers;

        /**
         * <p>The instance ID of the dedicated AI gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-example01</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>The maximum number of concurrent requests shared by all consumers for the model within the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        @NameInMap("globalConcurrency")
        public Long globalConcurrency;

        /**
         * <p>The rule ID of the global limit for the model, which can be matched with the rule hits in the gateway throttling logs. This parameter is returned only when the global limit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>model-concurrency/gw-example01/msc-example01/global</p>
         */
        @NameInMap("globalRuleId")
        public String globalRuleId;

        /**
         * <p>The actual model card ID, which starts with mc- or msc-, or the logical model ID, which starts with vm-.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-example01</p>
         */
        @NameInMap("modelId")
        public String modelId;

        /**
         * <p>The saved version shared by the model TPM, RPM, and concurrency configurations. Pass this value as expectedRevision for subsequent modifications.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("revision")
        public Long revision;

        public static UpdateModelConcurrencyLimitResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConcurrencyLimitResponseBodyData self = new UpdateModelConcurrencyLimitResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateModelConcurrencyLimitResponseBodyData setAppliedRevision(Long appliedRevision) {
            this.appliedRevision = appliedRevision;
            return this;
        }
        public Long getAppliedRevision() {
            return this.appliedRevision;
        }

        public UpdateModelConcurrencyLimitResponseBodyData setConsumerGroupRuleIds(java.util.Map<String, String> consumerGroupRuleIds) {
            this.consumerGroupRuleIds = consumerGroupRuleIds;
            return this;
        }
        public java.util.Map<String, String> getConsumerGroupRuleIds() {
            return this.consumerGroupRuleIds;
        }

        public UpdateModelConcurrencyLimitResponseBodyData setConsumerGroups(java.util.List<UpdateModelConcurrencyLimitResponseBodyDataConsumerGroups> consumerGroups) {
            this.consumerGroups = consumerGroups;
            return this;
        }
        public java.util.List<UpdateModelConcurrencyLimitResponseBodyDataConsumerGroups> getConsumerGroups() {
            return this.consumerGroups;
        }

        public UpdateModelConcurrencyLimitResponseBodyData setConsumerRuleIds(java.util.Map<String, String> consumerRuleIds) {
            this.consumerRuleIds = consumerRuleIds;
            return this;
        }
        public java.util.Map<String, String> getConsumerRuleIds() {
            return this.consumerRuleIds;
        }

        public UpdateModelConcurrencyLimitResponseBodyData setConsumers(java.util.List<UpdateModelConcurrencyLimitResponseBodyDataConsumers> consumers) {
            this.consumers = consumers;
            return this;
        }
        public java.util.List<UpdateModelConcurrencyLimitResponseBodyDataConsumers> getConsumers() {
            return this.consumers;
        }

        public UpdateModelConcurrencyLimitResponseBodyData setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public UpdateModelConcurrencyLimitResponseBodyData setGlobalConcurrency(Long globalConcurrency) {
            this.globalConcurrency = globalConcurrency;
            return this;
        }
        public Long getGlobalConcurrency() {
            return this.globalConcurrency;
        }

        public UpdateModelConcurrencyLimitResponseBodyData setGlobalRuleId(String globalRuleId) {
            this.globalRuleId = globalRuleId;
            return this;
        }
        public String getGlobalRuleId() {
            return this.globalRuleId;
        }

        public UpdateModelConcurrencyLimitResponseBodyData setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public UpdateModelConcurrencyLimitResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
