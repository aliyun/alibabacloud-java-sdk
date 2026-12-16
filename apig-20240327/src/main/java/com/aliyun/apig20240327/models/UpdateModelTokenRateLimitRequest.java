// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateModelTokenRateLimitRequest extends TeaModel {
    /**
     * <p>The list of per-member limits for API consumer groups. Members of the same group are counted independently. If omitted, the original configuration is retained. Pass an empty array to clear all group rules for this model.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;tpm&quot;:300}]</p>
     */
    @NameInMap("consumerGroups")
    public java.util.List<UpdateModelTokenRateLimitRequestConsumerGroups> consumerGroups;

    /**
     * <p>The complete list of API consumer limits. Pass an empty array to clear the API consumer limits for this model.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;tpm&quot;:300}]</p>
     */
    @NameInMap("consumers")
    public java.util.List<UpdateModelTokenRateLimitRequestConsumers> consumers;

    /**
     * <p>The revision returned from the last query. Set this parameter to 0 for the first configuration.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("expectedRevision")
    public Long expectedRevision;

    /**
     * <p>The total tokens per minute (TPM) limit for the model within the instance. If omitted, the global limit is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>1800</p>
     */
    @NameInMap("globalTpm")
    public Long globalTpm;

    public static UpdateModelTokenRateLimitRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateModelTokenRateLimitRequest self = new UpdateModelTokenRateLimitRequest();
        return TeaModel.build(map, self);
    }

    public UpdateModelTokenRateLimitRequest setConsumerGroups(java.util.List<UpdateModelTokenRateLimitRequestConsumerGroups> consumerGroups) {
        this.consumerGroups = consumerGroups;
        return this;
    }
    public java.util.List<UpdateModelTokenRateLimitRequestConsumerGroups> getConsumerGroups() {
        return this.consumerGroups;
    }

    public UpdateModelTokenRateLimitRequest setConsumers(java.util.List<UpdateModelTokenRateLimitRequestConsumers> consumers) {
        this.consumers = consumers;
        return this;
    }
    public java.util.List<UpdateModelTokenRateLimitRequestConsumers> getConsumers() {
        return this.consumers;
    }

    public UpdateModelTokenRateLimitRequest setExpectedRevision(Long expectedRevision) {
        this.expectedRevision = expectedRevision;
        return this;
    }
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }

    public UpdateModelTokenRateLimitRequest setGlobalTpm(Long globalTpm) {
        this.globalTpm = globalTpm;
        return this;
    }
    public Long getGlobalTpm() {
        return this.globalTpm;
    }

    public static class UpdateModelTokenRateLimitRequestConsumerGroups extends TeaModel {
        /**
         * <p>The ID of the API consumer group. This parameter is required when submitting rules for this group.</p>
         * 
         * <strong>example:</strong>
         * <p>csg-example01</p>
         */
        @NameInMap("consumerGroupId")
        public String consumerGroupId;

        /**
         * <p>The tokens per minute (TPM) limit for each member of the group using this model. This parameter is required when submitting rules for this group.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("tpm")
        public Long tpm;

        public static UpdateModelTokenRateLimitRequestConsumerGroups build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelTokenRateLimitRequestConsumerGroups self = new UpdateModelTokenRateLimitRequestConsumerGroups();
            return TeaModel.build(map, self);
        }

        public UpdateModelTokenRateLimitRequestConsumerGroups setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        public UpdateModelTokenRateLimitRequestConsumerGroups setTpm(Long tpm) {
            this.tpm = tpm;
            return this;
        }
        public Long getTpm() {
            return this.tpm;
        }

    }

    public static class UpdateModelTokenRateLimitRequestConsumers extends TeaModel {
        /**
         * <p>The ID of the API consumer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cs-example01</p>
         */
        @NameInMap("consumerId")
        public String consumerId;

        /**
         * <p>The tokens per minute (TPM) limit for the API consumer using this model.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("tpm")
        public Long tpm;

        public static UpdateModelTokenRateLimitRequestConsumers build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelTokenRateLimitRequestConsumers self = new UpdateModelTokenRateLimitRequestConsumers();
            return TeaModel.build(map, self);
        }

        public UpdateModelTokenRateLimitRequestConsumers setConsumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }
        public String getConsumerId() {
            return this.consumerId;
        }

        public UpdateModelTokenRateLimitRequestConsumers setTpm(Long tpm) {
            this.tpm = tpm;
            return this;
        }
        public Long getTpm() {
            return this.tpm;
        }

    }

}
