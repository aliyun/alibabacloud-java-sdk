// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class QueryConsumerAuthorizationRulesRequest extends TeaModel {
    /**
     * <p>The API name.</p>
     * 
     * <strong>example:</strong>
     * <p>api-xx</p>
     */
    @NameInMap("apiNameLike")
    public String apiNameLike;

    /**
     * <p>The consumer group ID. If specified, the authorization rules of this consumer group are queried. You must specify at least one of the following parameters as a query condition: resourceId, parentResourceId, consumerId, and consumerGroupId.</p>
     * 
     * <strong>example:</strong>
     * <p>csg-8c13d2b4f8a1</p>
     */
    @NameInMap("consumerGroupId")
    public String consumerGroupId;

    /**
     * <p>The consumer group name for fuzzy match.</p>
     * 
     * <strong>example:</strong>
     * <p>team</p>
     */
    @NameInMap("consumerGroupNameLike")
    public String consumerGroupNameLike;

    /**
     * <p>The consumer ID. You must specify at least one of the following parameters as a query condition: resourceId, parentResourceId, consumerId, and consumerGroupId.</p>
     * 
     * <strong>example:</strong>
     * <p>cs-ct21c16m1hkp64hk6qmg</p>
     */
    @NameInMap("consumerId")
    public String consumerId;

    /**
     * <p>The consumer name.</p>
     * 
     * <strong>example:</strong>
     * <p>consumer-xxx</p>
     */
    @NameInMap("consumerNameLike")
    public String consumerNameLike;

    /**
     * <p>The environment ID.</p>
     * 
     * <strong>example:</strong>
     * <p>env-cpqnr6tlhtgubc***</p>
     */
    @NameInMap("environmentId")
    @Deprecated
    public String environmentId;

    /**
     * <p>The gateway ID. When provided, the server validates ownership and filters by the unique active default environment of this gateway. When provided together with environmentId, both must belong to the same gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-xxxxxxxx</p>
     */
    @NameInMap("gatewayId")
    public String gatewayId;

    /**
     * <p>Specifies whether to group by API.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("groupByApi")
    public Boolean groupByApi;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Integer pageNumber;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Integer pageSize;

    /**
     * <p>The parent resource ID. You must specify at least one of the following parameters as a query condition: resourceId, parentResourceId, consumerId, and consumerGroupId.</p>
     * 
     * <strong>example:</strong>
     * <p>ha-cn-li942gy8p01</p>
     */
    @NameInMap("parentResourceId")
    public String parentResourceId;

    /**
     * <p>The principal type. Valid values: Consumer and ConsumerGroup.</p>
     * 
     * <strong>example:</strong>
     * <p>ConsumerGroup</p>
     */
    @NameInMap("principalType")
    public String principalType;

    /**
     * <p>The resource ID. You must specify at least one of the following parameters as a query condition: resourceId, parentResourceId, consumerId, and consumerGroupId.</p>
     * 
     * <strong>example:</strong>
     * <p>ha-cn-li942gy8p03</p>
     */
    @NameInMap("resourceId")
    public String resourceId;

    /**
     * <p>The resource type.</p>
     * 
     * <strong>example:</strong>
     * <p>HttpApiRoute</p>
     */
    @NameInMap("resourceType")
    public String resourceType;

    /**
     * <p>The service source type.</p>
     * 
     * <strong>example:</strong>
     * <p>K8S</p>
     */
    @NameInMap("resourceTypes")
    public String resourceTypes;

    public static QueryConsumerAuthorizationRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryConsumerAuthorizationRulesRequest self = new QueryConsumerAuthorizationRulesRequest();
        return TeaModel.build(map, self);
    }

    public QueryConsumerAuthorizationRulesRequest setApiNameLike(String apiNameLike) {
        this.apiNameLike = apiNameLike;
        return this;
    }
    public String getApiNameLike() {
        return this.apiNameLike;
    }

    public QueryConsumerAuthorizationRulesRequest setConsumerGroupId(String consumerGroupId) {
        this.consumerGroupId = consumerGroupId;
        return this;
    }
    public String getConsumerGroupId() {
        return this.consumerGroupId;
    }

    public QueryConsumerAuthorizationRulesRequest setConsumerGroupNameLike(String consumerGroupNameLike) {
        this.consumerGroupNameLike = consumerGroupNameLike;
        return this;
    }
    public String getConsumerGroupNameLike() {
        return this.consumerGroupNameLike;
    }

    public QueryConsumerAuthorizationRulesRequest setConsumerId(String consumerId) {
        this.consumerId = consumerId;
        return this;
    }
    public String getConsumerId() {
        return this.consumerId;
    }

    public QueryConsumerAuthorizationRulesRequest setConsumerNameLike(String consumerNameLike) {
        this.consumerNameLike = consumerNameLike;
        return this;
    }
    public String getConsumerNameLike() {
        return this.consumerNameLike;
    }

    @Deprecated
    public QueryConsumerAuthorizationRulesRequest setEnvironmentId(String environmentId) {
        this.environmentId = environmentId;
        return this;
    }
    public String getEnvironmentId() {
        return this.environmentId;
    }

    public QueryConsumerAuthorizationRulesRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public QueryConsumerAuthorizationRulesRequest setGroupByApi(Boolean groupByApi) {
        this.groupByApi = groupByApi;
        return this;
    }
    public Boolean getGroupByApi() {
        return this.groupByApi;
    }

    public QueryConsumerAuthorizationRulesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public QueryConsumerAuthorizationRulesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public QueryConsumerAuthorizationRulesRequest setParentResourceId(String parentResourceId) {
        this.parentResourceId = parentResourceId;
        return this;
    }
    public String getParentResourceId() {
        return this.parentResourceId;
    }

    public QueryConsumerAuthorizationRulesRequest setPrincipalType(String principalType) {
        this.principalType = principalType;
        return this;
    }
    public String getPrincipalType() {
        return this.principalType;
    }

    public QueryConsumerAuthorizationRulesRequest setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public QueryConsumerAuthorizationRulesRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public QueryConsumerAuthorizationRulesRequest setResourceTypes(String resourceTypes) {
        this.resourceTypes = resourceTypes;
        return this;
    }
    public String getResourceTypes() {
        return this.resourceTypes;
    }

}
