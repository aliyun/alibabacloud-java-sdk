// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class CreateConsumerAuthorizationRulesRequest extends TeaModel {
    /**
     * <p>The consumer authorization rules.</p>
     */
    @NameInMap("authorizationRules")
    public java.util.List<CreateConsumerAuthorizationRulesRequestAuthorizationRules> authorizationRules;

    public static CreateConsumerAuthorizationRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateConsumerAuthorizationRulesRequest self = new CreateConsumerAuthorizationRulesRequest();
        return TeaModel.build(map, self);
    }

    public CreateConsumerAuthorizationRulesRequest setAuthorizationRules(java.util.List<CreateConsumerAuthorizationRulesRequestAuthorizationRules> authorizationRules) {
        this.authorizationRules = authorizationRules;
        return this;
    }
    public java.util.List<CreateConsumerAuthorizationRulesRequestAuthorizationRules> getAuthorizationRules() {
        return this.authorizationRules;
    }

    public static class CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier extends TeaModel {
        /**
         * <p>The ID of the environment.</p>
         * 
         * <strong>example:</strong>
         * <p>env-******</p>
         */
        @NameInMap("environmentId")
        @Deprecated
        public String environmentId;

        /**
         * <p>The gateway ID. When provided, the server validates ownership and resolves the unique active default environment of this gateway. When provided together with environmentId, both must belong to the same gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-xxxxxxxx</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>The ID of the parent resource.</p>
         * 
         * <strong>example:</strong>
         * <p>api-******</p>
         */
        @NameInMap("parentResourceId")
        public String parentResourceId;

        /**
         * <p>The ID of the target resource to be authorized. The required ID type is determined by resourceType, and the prefix must match.</p>
         * 
         * <strong>example:</strong>
         * <p>ha-cn-li942gy8p03</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <p>The resource information.</p>
         */
        @NameInMap("resources")
        public java.util.List<String> resources;

        public static CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier build(java.util.Map<String, ?> map) throws Exception {
            CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier self = new CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier setEnvironmentId(String environmentId) {
            this.environmentId = environmentId;
            return this;
        }
        public String getEnvironmentId() {
            return this.environmentId;
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier setParentResourceId(String parentResourceId) {
            this.parentResourceId = parentResourceId;
            return this;
        }
        public String getParentResourceId() {
            return this.parentResourceId;
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier setResources(java.util.List<String> resources) {
            this.resources = resources;
            return this;
        }
        public java.util.List<String> getResources() {
            return this.resources;
        }

    }

    public static class CreateConsumerAuthorizationRulesRequestAuthorizationRules extends TeaModel {
        /**
         * <p>The ID of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>csg-8c13d2b4f8a1</p>
         */
        @NameInMap("consumerGroupId")
        public String consumerGroupId;

        /**
         * <p>The ID of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>cs-******</p>
         */
        @NameInMap("consumerId")
        public String consumerId;

        /**
         * <p>The expiration mode. Currently, only LongTerm is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>LongTerm</p>
         */
        @NameInMap("expireMode")
        public String expireMode;

        /**
         * <p>The expiration timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1741162221</p>
         */
        @NameInMap("expireTimestamp")
        public Long expireTimestamp;

        /**
         * <p>The type of the authorized principal.</p>
         * 
         * <strong>example:</strong>
         * <p>ConsumerGroup</p>
         */
        @NameInMap("principalType")
        public String principalType;

        /**
         * <p>The resource identifier, which is provided to non-standard code sources as a unique identifier for space reuse.</p>
         */
        @NameInMap("resourceIdentifier")
        public CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier resourceIdentifier;

        /**
         * <p>The type of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>HttpApiRoute</p>
         */
        @NameInMap("resourceType")
        public String resourceType;

        public static CreateConsumerAuthorizationRulesRequestAuthorizationRules build(java.util.Map<String, ?> map) throws Exception {
            CreateConsumerAuthorizationRulesRequestAuthorizationRules self = new CreateConsumerAuthorizationRulesRequestAuthorizationRules();
            return TeaModel.build(map, self);
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRules setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRules setConsumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }
        public String getConsumerId() {
            return this.consumerId;
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRules setExpireMode(String expireMode) {
            this.expireMode = expireMode;
            return this;
        }
        public String getExpireMode() {
            return this.expireMode;
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRules setExpireTimestamp(Long expireTimestamp) {
            this.expireTimestamp = expireTimestamp;
            return this;
        }
        public Long getExpireTimestamp() {
            return this.expireTimestamp;
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRules setPrincipalType(String principalType) {
            this.principalType = principalType;
            return this;
        }
        public String getPrincipalType() {
            return this.principalType;
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRules setResourceIdentifier(CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier resourceIdentifier) {
            this.resourceIdentifier = resourceIdentifier;
            return this;
        }
        public CreateConsumerAuthorizationRulesRequestAuthorizationRulesResourceIdentifier getResourceIdentifier() {
            return this.resourceIdentifier;
        }

        public CreateConsumerAuthorizationRulesRequestAuthorizationRules setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

    }

}
