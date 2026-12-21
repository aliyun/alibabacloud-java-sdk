// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateModelConcurrencyLimitRequest extends TeaModel {
    /**
     * <p>The list of per-member limits for consumer groups. Members of the same group are counted independently. If this parameter is omitted or an empty array is passed, all concurrency rules for the model are cleared.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;concurrency&quot;:300}]</p>
     */
    @NameInMap("consumerGroups")
    public java.util.List<UpdateModelConcurrencyLimitRequestConsumerGroups> consumerGroups;

    /**
     * <p>The complete list of consumer limits. Pass an empty array to clear the consumer limits for the model.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;concurrency&quot;:300}]</p>
     */
    @NameInMap("consumers")
    public java.util.List<UpdateModelConcurrencyLimitRequestConsumers> consumers;

    /**
     * <p>The revision returned by the last query. Set this parameter to 0 for the first configuration.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("expectedRevision")
    public Long expectedRevision;

    /**
     * <p>The maximum total number of concurrent requests for the model within the instance. If this parameter is omitted, the global limit is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>1800</p>
     */
    @NameInMap("globalConcurrency")
    public Long globalConcurrency;

    public static UpdateModelConcurrencyLimitRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateModelConcurrencyLimitRequest self = new UpdateModelConcurrencyLimitRequest();
        return TeaModel.build(map, self);
    }

    public UpdateModelConcurrencyLimitRequest setConsumerGroups(java.util.List<UpdateModelConcurrencyLimitRequestConsumerGroups> consumerGroups) {
        this.consumerGroups = consumerGroups;
        return this;
    }
    public java.util.List<UpdateModelConcurrencyLimitRequestConsumerGroups> getConsumerGroups() {
        return this.consumerGroups;
    }

    public UpdateModelConcurrencyLimitRequest setConsumers(java.util.List<UpdateModelConcurrencyLimitRequestConsumers> consumers) {
        this.consumers = consumers;
        return this;
    }
    public java.util.List<UpdateModelConcurrencyLimitRequestConsumers> getConsumers() {
        return this.consumers;
    }

    public UpdateModelConcurrencyLimitRequest setExpectedRevision(Long expectedRevision) {
        this.expectedRevision = expectedRevision;
        return this;
    }
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }

    public UpdateModelConcurrencyLimitRequest setGlobalConcurrency(Long globalConcurrency) {
        this.globalConcurrency = globalConcurrency;
        return this;
    }
    public Long getGlobalConcurrency() {
        return this.globalConcurrency;
    }

    public static class UpdateModelConcurrencyLimitRequestConsumerGroups extends TeaModel {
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

        public static UpdateModelConcurrencyLimitRequestConsumerGroups build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConcurrencyLimitRequestConsumerGroups self = new UpdateModelConcurrencyLimitRequestConsumerGroups();
            return TeaModel.build(map, self);
        }

        public UpdateModelConcurrencyLimitRequestConsumerGroups setConcurrency(Long concurrency) {
            this.concurrency = concurrency;
            return this;
        }
        public Long getConcurrency() {
            return this.concurrency;
        }

        public UpdateModelConcurrencyLimitRequestConsumerGroups setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

    }

    public static class UpdateModelConcurrencyLimitRequestConsumers extends TeaModel {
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

        public static UpdateModelConcurrencyLimitRequestConsumers build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConcurrencyLimitRequestConsumers self = new UpdateModelConcurrencyLimitRequestConsumers();
            return TeaModel.build(map, self);
        }

        public UpdateModelConcurrencyLimitRequestConsumers setConcurrency(Long concurrency) {
            this.concurrency = concurrency;
            return this;
        }
        public Long getConcurrency() {
            return this.concurrency;
        }

        public UpdateModelConcurrencyLimitRequestConsumers setConsumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }
        public String getConsumerId() {
            return this.consumerId;
        }

    }

}
