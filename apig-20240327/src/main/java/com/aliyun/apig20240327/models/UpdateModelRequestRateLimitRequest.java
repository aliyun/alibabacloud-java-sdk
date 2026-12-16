// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateModelRequestRateLimitRequest extends TeaModel {
    /**
     * <p>The list of per-member quotas for consumer groups. Members in the same group are counted independently. Omitting this parameter or passing an empty array clears all RPM group rules for the model.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;rpm&quot;:300}]</p>
     */
    @NameInMap("consumerGroups")
    public java.util.List<UpdateModelRequestRateLimitRequestConsumerGroups> consumerGroups;

    /**
     * <p>The complete list of consumer quotas. Pass an empty array to clear the consumer quotas for the model.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;rpm&quot;:300}]</p>
     */
    @NameInMap("consumers")
    public java.util.List<UpdateModelRequestRateLimitRequestConsumers> consumers;

    /**
     * <p>The revision returned by the last query. Set this parameter to 0 for the initial configuration.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("expectedRevision")
    public Long expectedRevision;

    /**
     * <p>The global requests per minute (RPM) limit for the model within the instance. Omitting this parameter disables the global quota.</p>
     * 
     * <strong>example:</strong>
     * <p>1800</p>
     */
    @NameInMap("globalRpm")
    public Long globalRpm;

    public static UpdateModelRequestRateLimitRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateModelRequestRateLimitRequest self = new UpdateModelRequestRateLimitRequest();
        return TeaModel.build(map, self);
    }

    public UpdateModelRequestRateLimitRequest setConsumerGroups(java.util.List<UpdateModelRequestRateLimitRequestConsumerGroups> consumerGroups) {
        this.consumerGroups = consumerGroups;
        return this;
    }
    public java.util.List<UpdateModelRequestRateLimitRequestConsumerGroups> getConsumerGroups() {
        return this.consumerGroups;
    }

    public UpdateModelRequestRateLimitRequest setConsumers(java.util.List<UpdateModelRequestRateLimitRequestConsumers> consumers) {
        this.consumers = consumers;
        return this;
    }
    public java.util.List<UpdateModelRequestRateLimitRequestConsumers> getConsumers() {
        return this.consumers;
    }

    public UpdateModelRequestRateLimitRequest setExpectedRevision(Long expectedRevision) {
        this.expectedRevision = expectedRevision;
        return this;
    }
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }

    public UpdateModelRequestRateLimitRequest setGlobalRpm(Long globalRpm) {
        this.globalRpm = globalRpm;
        return this;
    }
    public Long getGlobalRpm() {
        return this.globalRpm;
    }

    public static class UpdateModelRequestRateLimitRequestConsumerGroups extends TeaModel {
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

        public static UpdateModelRequestRateLimitRequestConsumerGroups build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelRequestRateLimitRequestConsumerGroups self = new UpdateModelRequestRateLimitRequestConsumerGroups();
            return TeaModel.build(map, self);
        }

        public UpdateModelRequestRateLimitRequestConsumerGroups setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        public UpdateModelRequestRateLimitRequestConsumerGroups setRpm(Long rpm) {
            this.rpm = rpm;
            return this;
        }
        public Long getRpm() {
            return this.rpm;
        }

    }

    public static class UpdateModelRequestRateLimitRequestConsumers extends TeaModel {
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

        public static UpdateModelRequestRateLimitRequestConsumers build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelRequestRateLimitRequestConsumers self = new UpdateModelRequestRateLimitRequestConsumers();
            return TeaModel.build(map, self);
        }

        public UpdateModelRequestRateLimitRequestConsumers setConsumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }
        public String getConsumerId() {
            return this.consumerId;
        }

        public UpdateModelRequestRateLimitRequestConsumers setRpm(Long rpm) {
            this.rpm = rpm;
            return this;
        }
        public Long getRpm() {
            return this.rpm;
        }

    }

}
