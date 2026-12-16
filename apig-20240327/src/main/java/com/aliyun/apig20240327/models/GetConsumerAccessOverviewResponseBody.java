// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class GetConsumerAccessOverviewResponseBody extends TeaModel {
    /**
     * <p>The response status code. Ok indicates a successful request, and a specific business error code indicates a failed request.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result returned by the consumer operation.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;gateway&quot;:{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;name&quot;:&quot;team-ai-gateway&quot;},&quot;identityDescription&quot;:&quot;对话服务使用的消费者&quot;,&quot;resources&quot;:[{&quot;resourceId&quot;:&quot;api-example01&quot;,&quot;name&quot;:&quot;team-chat&quot;,&quot;resourceType&quot;:&quot;ModelApi&quot;,&quot;models&quot;:[],&quot;modelGroups&quot;:[]}],&quot;quotas&quot;:[],&quot;impacts&quot;:[{&quot;gateway&quot;:{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;name&quot;:&quot;team-ai-gateway&quot;},&quot;resources&quot;:[&quot;team-chat&quot;],&quot;authorizationCounts&quot;:{&quot;modelApis&quot;:1,&quot;mcpServers&quot;:0,&quot;agentApis&quot;:0}}],&quot;modelTpmLimits&quot;:[{&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;consumerTpm&quot;:300,&quot;globalTpm&quot;:1800}],&quot;complete&quot;:true}</p>
     */
    @NameInMap("data")
    public GetConsumerAccessOverviewResponseBodyData data;

    /**
     * <p>The response message that describes the request processing result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetConsumerAccessOverviewResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetConsumerAccessOverviewResponseBody self = new GetConsumerAccessOverviewResponseBody();
        return TeaModel.build(map, self);
    }

    public GetConsumerAccessOverviewResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetConsumerAccessOverviewResponseBody setData(GetConsumerAccessOverviewResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetConsumerAccessOverviewResponseBodyData getData() {
        return this.data;
    }

    public GetConsumerAccessOverviewResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetConsumerAccessOverviewResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetConsumerAccessOverviewResponseBodyDataGateway extends TeaModel {
        /**
         * <p>The ID of the AI gateway instance to which the resource belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-d00000000000000000000</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>The name of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer</p>
         */
        @NameInMap("name")
        public String name;

        public static GetConsumerAccessOverviewResponseBodyDataGateway build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataGateway self = new GetConsumerAccessOverviewResponseBodyDataGateway();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataGateway setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public GetConsumerAccessOverviewResponseBodyDataGateway setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataImpactsAuthorizationCounts extends TeaModel {
        /**
         * <p>The number of agent APIs with configured authorizations.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("agentApis")
        public Integer agentApis;

        /**
         * <p>The number of MCP servers with configured authorizations.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("mcpServers")
        public Integer mcpServers;

        /**
         * <p>The number of model APIs with configured authorizations.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("modelApis")
        public Integer modelApis;

        public static GetConsumerAccessOverviewResponseBodyDataImpactsAuthorizationCounts build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataImpactsAuthorizationCounts self = new GetConsumerAccessOverviewResponseBodyDataImpactsAuthorizationCounts();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataImpactsAuthorizationCounts setAgentApis(Integer agentApis) {
            this.agentApis = agentApis;
            return this;
        }
        public Integer getAgentApis() {
            return this.agentApis;
        }

        public GetConsumerAccessOverviewResponseBodyDataImpactsAuthorizationCounts setMcpServers(Integer mcpServers) {
            this.mcpServers = mcpServers;
            return this;
        }
        public Integer getMcpServers() {
            return this.mcpServers;
        }

        public GetConsumerAccessOverviewResponseBodyDataImpactsAuthorizationCounts setModelApis(Integer modelApis) {
            this.modelApis = modelApis;
            return this;
        }
        public Integer getModelApis() {
            return this.modelApis;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataImpactsGateway extends TeaModel {
        /**
         * <p>The ID of the AI gateway instance to which the resource belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-d00000000000000000000</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>The name of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer</p>
         */
        @NameInMap("name")
        public String name;

        public static GetConsumerAccessOverviewResponseBodyDataImpactsGateway build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataImpactsGateway self = new GetConsumerAccessOverviewResponseBodyDataImpactsGateway();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataImpactsGateway setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public GetConsumerAccessOverviewResponseBodyDataImpactsGateway setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataImpacts extends TeaModel {
        /**
         * <p>The number of authorization configurations grouped by resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;modelApis&quot;:1,&quot;mcpServers&quot;:0,&quot;agentApis&quot;:0}</p>
         */
        @NameInMap("authorizationCounts")
        public GetConsumerAccessOverviewResponseBodyDataImpactsAuthorizationCounts authorizationCounts;

        /**
         * <p>The identifier and name of the gateway in the current context.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;name&quot;:&quot;team-ai-gateway&quot;}</p>
         */
        @NameInMap("gateway")
        public GetConsumerAccessOverviewResponseBodyDataImpactsGateway gateway;

        /**
         * <p>The collection of resources for which the consumer is authorized.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;team-chat&quot;]</p>
         */
        @NameInMap("resources")
        public java.util.List<String> resources;

        public static GetConsumerAccessOverviewResponseBodyDataImpacts build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataImpacts self = new GetConsumerAccessOverviewResponseBodyDataImpacts();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataImpacts setAuthorizationCounts(GetConsumerAccessOverviewResponseBodyDataImpactsAuthorizationCounts authorizationCounts) {
            this.authorizationCounts = authorizationCounts;
            return this;
        }
        public GetConsumerAccessOverviewResponseBodyDataImpactsAuthorizationCounts getAuthorizationCounts() {
            return this.authorizationCounts;
        }

        public GetConsumerAccessOverviewResponseBodyDataImpacts setGateway(GetConsumerAccessOverviewResponseBodyDataImpactsGateway gateway) {
            this.gateway = gateway;
            return this;
        }
        public GetConsumerAccessOverviewResponseBodyDataImpactsGateway getGateway() {
            return this.gateway;
        }

        public GetConsumerAccessOverviewResponseBodyDataImpacts setResources(java.util.List<String> resources) {
            this.resources = resources;
            return this;
        }
        public java.util.List<String> getResources() {
            return this.resources;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataModelRpmLimitsConsumerGroups extends TeaModel {
        /**
         * <p>The stable consumer group ID corresponding to the inherited rule.</p>
         * 
         * <strong>example:</strong>
         * <p>csg-example01</p>
         */
        @NameInMap("consumerGroupId")
        public String consumerGroupId;

        /**
         * <p>The current name of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>team-apps</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The maximum requests per minute for each member of the group on this model.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("rpm")
        public Long rpm;

        public static GetConsumerAccessOverviewResponseBodyDataModelRpmLimitsConsumerGroups build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataModelRpmLimitsConsumerGroups self = new GetConsumerAccessOverviewResponseBodyDataModelRpmLimitsConsumerGroups();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataModelRpmLimitsConsumerGroups setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelRpmLimitsConsumerGroups setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelRpmLimitsConsumerGroups setRpm(Long rpm) {
            this.rpm = rpm;
            return this;
        }
        public Long getRpm() {
            return this.rpm;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataModelRpmLimits extends TeaModel {
        /**
         * <p>The groups to which the consumer currently belongs and that have configured limits for the model.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;name&quot;:&quot;team-apps&quot;,&quot;rpm&quot;:300}]</p>
         */
        @NameInMap("consumerGroups")
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataModelRpmLimitsConsumerGroups> consumerGroups;

        /**
         * <p>The maximum requests per minute for the current consumer using this model. This field is returned only when a rule is configured for this consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("consumerRpm")
        public Long consumerRpm;

        /**
         * <p>The lowest requests per minute limit among individual and effective group rules. The global model limit applies separately.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("effectiveRpm")
        public Long effectiveRpm;

        /**
         * <p>The maximum requests per minute shared by all consumers for this model within the instance. This field is returned only when a global model limit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        @NameInMap("globalRpm")
        public Long globalRpm;

        /**
         * <p>The actual model card ID (starting with mc- or msc-) or the logical model ID (starting with vm-).</p>
         * 
         * <strong>example:</strong>
         * <p>msc-example01</p>
         */
        @NameInMap("modelId")
        public String modelId;

        public static GetConsumerAccessOverviewResponseBodyDataModelRpmLimits build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataModelRpmLimits self = new GetConsumerAccessOverviewResponseBodyDataModelRpmLimits();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataModelRpmLimits setConsumerGroups(java.util.List<GetConsumerAccessOverviewResponseBodyDataModelRpmLimitsConsumerGroups> consumerGroups) {
            this.consumerGroups = consumerGroups;
            return this;
        }
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataModelRpmLimitsConsumerGroups> getConsumerGroups() {
            return this.consumerGroups;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelRpmLimits setConsumerRpm(Long consumerRpm) {
            this.consumerRpm = consumerRpm;
            return this;
        }
        public Long getConsumerRpm() {
            return this.consumerRpm;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelRpmLimits setEffectiveRpm(Long effectiveRpm) {
            this.effectiveRpm = effectiveRpm;
            return this;
        }
        public Long getEffectiveRpm() {
            return this.effectiveRpm;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelRpmLimits setGlobalRpm(Long globalRpm) {
            this.globalRpm = globalRpm;
            return this;
        }
        public Long getGlobalRpm() {
            return this.globalRpm;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelRpmLimits setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataModelTpmLimitsConsumerGroups extends TeaModel {
        /**
         * <p>The stable consumer group ID corresponding to the inherited rule.</p>
         * 
         * <strong>example:</strong>
         * <p>csg-example01</p>
         */
        @NameInMap("consumerGroupId")
        public String consumerGroupId;

        /**
         * <p>The current name of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>team-apps</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The maximum number of tokens per minute for each member of the group on this model.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("tpm")
        public Long tpm;

        public static GetConsumerAccessOverviewResponseBodyDataModelTpmLimitsConsumerGroups build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataModelTpmLimitsConsumerGroups self = new GetConsumerAccessOverviewResponseBodyDataModelTpmLimitsConsumerGroups();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataModelTpmLimitsConsumerGroups setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelTpmLimitsConsumerGroups setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelTpmLimitsConsumerGroups setTpm(Long tpm) {
            this.tpm = tpm;
            return this;
        }
        public Long getTpm() {
            return this.tpm;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataModelTpmLimits extends TeaModel {
        /**
         * <p>The groups to which the consumer currently belongs and that have configured limits for the model.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;name&quot;:&quot;team-apps&quot;,&quot;tpm&quot;:300}]</p>
         */
        @NameInMap("consumerGroups")
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataModelTpmLimitsConsumerGroups> consumerGroups;

        /**
         * <p>The maximum number of tokens per minute that the current consumer can use for the model. Returned only when a rule is configured for the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("consumerTpm")
        public Long consumerTpm;

        /**
         * <p>The lowest tokens per minute limit among individual and effective group rules. The global model limit applies separately.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("effectiveTpm")
        public Long effectiveTpm;

        /**
         * <p>The maximum number of tokens per minute shared by all consumers for the model within the instance. Returned only when a global limit is configured for the model.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        @NameInMap("globalTpm")
        public Long globalTpm;

        /**
         * <p>The physical model card ID starting with msc- or the logical model ID starting with vm-.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-example01</p>
         */
        @NameInMap("modelId")
        public String modelId;

        public static GetConsumerAccessOverviewResponseBodyDataModelTpmLimits build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataModelTpmLimits self = new GetConsumerAccessOverviewResponseBodyDataModelTpmLimits();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataModelTpmLimits setConsumerGroups(java.util.List<GetConsumerAccessOverviewResponseBodyDataModelTpmLimitsConsumerGroups> consumerGroups) {
            this.consumerGroups = consumerGroups;
            return this;
        }
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataModelTpmLimitsConsumerGroups> getConsumerGroups() {
            return this.consumerGroups;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelTpmLimits setConsumerTpm(Long consumerTpm) {
            this.consumerTpm = consumerTpm;
            return this;
        }
        public Long getConsumerTpm() {
            return this.consumerTpm;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelTpmLimits setEffectiveTpm(Long effectiveTpm) {
            this.effectiveTpm = effectiveTpm;
            return this;
        }
        public Long getEffectiveTpm() {
            return this.effectiveTpm;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelTpmLimits setGlobalTpm(Long globalTpm) {
            this.globalTpm = globalTpm;
            return this;
        }
        public Long getGlobalTpm() {
            return this.globalTpm;
        }

        public GetConsumerAccessOverviewResponseBodyDataModelTpmLimits setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataQuotas extends TeaModel {
        /**
         * <p>The quota limit for the current rule. The unit of measurement is the same as the unit field.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000</p>
         */
        @NameInMap("limit")
        public Long limit;

        /**
         * <p>The name of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The multiplier for the custom period.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("periodMultiplier")
        public Long periodMultiplier;

        /**
         * <p>The type of the quota period. Valid values: day, week, and month.</p>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("periodType")
        public String periodType;

        /**
         * <p>The ID of the quota rule.</p>
         * 
         * <strong>example:</strong>
         * <p>qr-d00000000000000000000</p>
         */
        @NameInMap("ruleId")
        public String ruleId;

        /**
         * <p>The ID of the subject to which the quota belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cs-d00000000000000000000</p>
         */
        @NameInMap("subjectId")
        public String subjectId;

        /**
         * <p>The name of the subject to which the quota belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer</p>
         */
        @NameInMap("subjectName")
        public String subjectName;

        /**
         * <p>The type of the quota subject. Valid values: consumer and consumer_group.</p>
         * 
         * <strong>example:</strong>
         * <p>consumer</p>
         */
        @NameInMap("subjectType")
        public String subjectType;

        /**
         * <p>The unit of measurement for the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>token</p>
         */
        @NameInMap("unit")
        public String unit;

        /**
         * <p>The used quota within the current period for the rule. The unit of measurement is the same as the unit field.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("used")
        public Double used;

        /**
         * <p>The alignment method for the period window. Valid values: calendar for natural periods and epoch for custom base periods.</p>
         * 
         * <strong>example:</strong>
         * <p>calendar</p>
         */
        @NameInMap("windowAlignment")
        public String windowAlignment;

        public static GetConsumerAccessOverviewResponseBodyDataQuotas build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataQuotas self = new GetConsumerAccessOverviewResponseBodyDataQuotas();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setLimit(Long limit) {
            this.limit = limit;
            return this;
        }
        public Long getLimit() {
            return this.limit;
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setPeriodMultiplier(Long periodMultiplier) {
            this.periodMultiplier = periodMultiplier;
            return this;
        }
        public Long getPeriodMultiplier() {
            return this.periodMultiplier;
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setRuleId(String ruleId) {
            this.ruleId = ruleId;
            return this;
        }
        public String getRuleId() {
            return this.ruleId;
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setSubjectId(String subjectId) {
            this.subjectId = subjectId;
            return this;
        }
        public String getSubjectId() {
            return this.subjectId;
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setSubjectName(String subjectName) {
            this.subjectName = subjectName;
            return this;
        }
        public String getSubjectName() {
            return this.subjectName;
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setSubjectType(String subjectType) {
            this.subjectType = subjectType;
            return this;
        }
        public String getSubjectType() {
            return this.subjectType;
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setUsed(Double used) {
            this.used = used;
            return this;
        }
        public Double getUsed() {
            return this.used;
        }

        public GetConsumerAccessOverviewResponseBodyDataQuotas setWindowAlignment(String windowAlignment) {
            this.windowAlignment = windowAlignment;
            return this;
        }
        public String getWindowAlignment() {
            return this.windowAlignment;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState extends TeaModel {
        /**
         * <p>The applied authorization revision number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("appliedRevision")
        public Long appliedRevision;

        /**
         * <p>The expected authorization revision number to be delivered.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("desiredRevision")
        public Long desiredRevision;

        /**
         * <p>The error description when processing fails. Empty when no error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>Configuration delivery failed</p>
         */
        @NameInMap("errorMessage")
        public String errorMessage;

        /**
         * <p>The entitlement delivery status. Valid values: Pending, Applying, Committed, and Failed.</p>
         * 
         * <strong>example:</strong>
         * <p>Committed</p>
         */
        @NameInMap("status")
        public String status;

        public static GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState self = new GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState setAppliedRevision(Long appliedRevision) {
            this.appliedRevision = appliedRevision;
            return this;
        }
        public Long getAppliedRevision() {
            return this.appliedRevision;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState setDesiredRevision(Long desiredRevision) {
            this.desiredRevision = desiredRevision;
            return this;
        }
        public Long getDesiredRevision() {
            return this.desiredRevision;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels extends TeaModel {
        /**
         * <p>The name of the consumer group that grants this authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer-group</p>
         */
        @NameInMap("consumerGroupName")
        public String consumerGroupName;

        /**
         * <p>The model identifier. A source model card ID is used for a standard model, and a vm- prefix identifier is used for a logical model endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-d00000000000000000000</p>
         */
        @NameInMap("modelCardId")
        public String modelCardId;

        /**
         * <p>The model source ID, which is the modelSourceId returned by CreateAiModelSource.</p>
         * 
         * <strong>example:</strong>
         * <p>ms-d00000000000000000000</p>
         */
        @NameInMap("modelSourceId")
        public String modelSourceId;

        /**
         * <p>The display name of the model source.</p>
         * 
         * <strong>example:</strong>
         * <p>Model Studio model source</p>
         */
        @NameInMap("modelSourceName")
        public String modelSourceName;

        /**
         * <p>The model type. Valid values: Model and LogicalModel.</p>
         * 
         * <strong>example:</strong>
         * <p>Model</p>
         */
        @NameInMap("modelType")
        public String modelType;

        /**
         * <p>The name of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer</p>
         */
        @NameInMap("name")
        public String name;

        public static GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels self = new GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels setConsumerGroupName(String consumerGroupName) {
            this.consumerGroupName = consumerGroupName;
            return this;
        }
        public String getConsumerGroupName() {
            return this.consumerGroupName;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels setModelCardId(String modelCardId) {
            this.modelCardId = modelCardId;
            return this;
        }
        public String getModelCardId() {
            return this.modelCardId;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels setModelSourceId(String modelSourceId) {
            this.modelSourceId = modelSourceId;
            return this;
        }
        public String getModelSourceId() {
            return this.modelSourceId;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels setModelSourceName(String modelSourceName) {
            this.modelSourceName = modelSourceName;
            return this;
        }
        public String getModelSourceName() {
            return this.modelSourceName;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups extends TeaModel {
        /**
         * <p>The name of the consumer group that grants this authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer-group</p>
         */
        @NameInMap("consumerGroupName")
        public String consumerGroupName;

        /**
         * <p>The model group ID, which is the modelGroupId returned by CreateModelGroup.</p>
         * 
         * <strong>example:</strong>
         * <p>mg-d00000000000000000000</p>
         */
        @NameInMap("modelGroupId")
        public String modelGroupId;

        /**
         * <p>The list of accessible model endpoints within the current resource scope.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;modelCardId&quot;:&quot;msc-example01&quot;,&quot;name&quot;:&quot;text-chat&quot;,&quot;modelType&quot;:&quot;Model&quot;,&quot;modelSourceId&quot;:&quot;ms-example01&quot;,&quot;modelSourceName&quot;:&quot;team-model-source&quot;}]</p>
         */
        @NameInMap("models")
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels> models;

        /**
         * <p>The name of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer</p>
         */
        @NameInMap("name")
        public String name;

        public static GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups self = new GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups setConsumerGroupName(String consumerGroupName) {
            this.consumerGroupName = consumerGroupName;
            return this;
        }
        public String getConsumerGroupName() {
            return this.consumerGroupName;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups setModelGroupId(String modelGroupId) {
            this.modelGroupId = modelGroupId;
            return this;
        }
        public String getModelGroupId() {
            return this.modelGroupId;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups setModels(java.util.List<GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels> models) {
            this.models = models;
            return this;
        }
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataResourcesModelGroupsModels> getModels() {
            return this.models;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataResourcesModels extends TeaModel {
        /**
         * <p>The name of the consumer group that grants this authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer-group</p>
         */
        @NameInMap("consumerGroupName")
        public String consumerGroupName;

        /**
         * <p>The model identifier. A source model card ID is used for a standard model, and a vm- prefix identifier is used for a logical model endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-d00000000000000000000</p>
         */
        @NameInMap("modelCardId")
        public String modelCardId;

        /**
         * <p>The model source ID, which is the modelSourceId returned by CreateAiModelSource.</p>
         * 
         * <strong>example:</strong>
         * <p>ms-d00000000000000000000</p>
         */
        @NameInMap("modelSourceId")
        public String modelSourceId;

        /**
         * <p>The display name of the model source.</p>
         * 
         * <strong>example:</strong>
         * <p>Model Studio model source</p>
         */
        @NameInMap("modelSourceName")
        public String modelSourceName;

        /**
         * <p>The model type. Valid values: Model and LogicalModel.</p>
         * 
         * <strong>example:</strong>
         * <p>Model</p>
         */
        @NameInMap("modelType")
        public String modelType;

        /**
         * <p>The name of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer</p>
         */
        @NameInMap("name")
        public String name;

        public static GetConsumerAccessOverviewResponseBodyDataResourcesModels build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataResourcesModels self = new GetConsumerAccessOverviewResponseBodyDataResourcesModels();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModels setConsumerGroupName(String consumerGroupName) {
            this.consumerGroupName = consumerGroupName;
            return this;
        }
        public String getConsumerGroupName() {
            return this.consumerGroupName;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModels setModelCardId(String modelCardId) {
            this.modelCardId = modelCardId;
            return this;
        }
        public String getModelCardId() {
            return this.modelCardId;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModels setModelSourceId(String modelSourceId) {
            this.modelSourceId = modelSourceId;
            return this;
        }
        public String getModelSourceId() {
            return this.modelSourceId;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModels setModelSourceName(String modelSourceName) {
            this.modelSourceName = modelSourceName;
            return this;
        }
        public String getModelSourceName() {
            return this.modelSourceName;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModels setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public GetConsumerAccessOverviewResponseBodyDataResourcesModels setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyDataResources extends TeaModel {
        /**
         * <p>Specifies whether the authorization scope of the resource includes all models.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("allModels")
        public Boolean allModels;

        /**
         * <p>Specifies whether the authorization scope of the MCP resource includes all tools.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("allTools")
        public Boolean allTools;

        /**
         * <p>The name of the consumer group that grants this authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer-group</p>
         */
        @NameInMap("consumerGroupName")
        public String consumerGroupName;

        /**
         * <p>The desired and applied states of the model entitlement projection. Omitted when no state row exists.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;desiredRevision&quot;:2,&quot;appliedRevision&quot;:1,&quot;status&quot;:&quot;Pending&quot;}</p>
         */
        @NameInMap("entitlementState")
        public GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState entitlementState;

        /**
         * <p>Null for long-term authorizations. Formatted as RFC3339 for short-term authorizations that support lossless projection. Omitted when unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-31T23:59:59Z</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("expireTime")
        public String expireTime;

        /**
         * <p>The accessible model groups and their model collections.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;modelGroupId&quot;:&quot;mg-example01&quot;,&quot;name&quot;:&quot;chat-models&quot;,&quot;models&quot;:[{&quot;modelCardId&quot;:&quot;msc-example01&quot;,&quot;name&quot;:&quot;text-chat&quot;,&quot;modelType&quot;:&quot;Model&quot;,&quot;modelSourceId&quot;:&quot;ms-example01&quot;,&quot;modelSourceName&quot;:&quot;team-model-source&quot;}]}]</p>
         */
        @NameInMap("modelGroups")
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups> modelGroups;

        /**
         * <p>The list of accessible model endpoints within the current resource scope.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;modelCardId&quot;:&quot;msc-example01&quot;,&quot;name&quot;:&quot;text-chat&quot;,&quot;modelType&quot;:&quot;Model&quot;,&quot;modelSourceId&quot;:&quot;ms-example01&quot;,&quot;modelSourceName&quot;:&quot;team-model-source&quot;}]</p>
         */
        @NameInMap("models")
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataResourcesModels> models;

        /**
         * <p>The name of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-consumer</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The immutable identifier of the authorized resource.</p>
         * 
         * <strong>example:</strong>
         * <p>api-d00000000000000000000</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <p>The resource type. Valid values: ModelApi, MCP, and Agent.</p>
         * 
         * <strong>example:</strong>
         * <p>ModelApi</p>
         */
        @NameInMap("resourceType")
        public String resourceType;

        /**
         * <p>The list of MCP tool names that can be called within the resource scope.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;search&quot;]</p>
         */
        @NameInMap("tools")
        public java.util.List<String> tools;

        public static GetConsumerAccessOverviewResponseBodyDataResources build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyDataResources self = new GetConsumerAccessOverviewResponseBodyDataResources();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setAllModels(Boolean allModels) {
            this.allModels = allModels;
            return this;
        }
        public Boolean getAllModels() {
            return this.allModels;
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setAllTools(Boolean allTools) {
            this.allTools = allTools;
            return this;
        }
        public Boolean getAllTools() {
            return this.allTools;
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setConsumerGroupName(String consumerGroupName) {
            this.consumerGroupName = consumerGroupName;
            return this;
        }
        public String getConsumerGroupName() {
            return this.consumerGroupName;
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setEntitlementState(GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState entitlementState) {
            this.entitlementState = entitlementState;
            return this;
        }
        public GetConsumerAccessOverviewResponseBodyDataResourcesEntitlementState getEntitlementState() {
            return this.entitlementState;
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setModelGroups(java.util.List<GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups> modelGroups) {
            this.modelGroups = modelGroups;
            return this;
        }
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataResourcesModelGroups> getModelGroups() {
            return this.modelGroups;
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setModels(java.util.List<GetConsumerAccessOverviewResponseBodyDataResourcesModels> models) {
            this.models = models;
            return this;
        }
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataResourcesModels> getModels() {
            return this.models;
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public GetConsumerAccessOverviewResponseBodyDataResources setTools(java.util.List<String> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<String> getTools() {
            return this.tools;
        }

    }

    public static class GetConsumerAccessOverviewResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether the query result is complete. A successful response returns a complete projection.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("complete")
        public Boolean complete;

        /**
         * <p>The identifier and name of the gateway in the current context.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;name&quot;:&quot;team-ai-gateway&quot;}</p>
         */
        @NameInMap("gateway")
        public GetConsumerAccessOverviewResponseBodyDataGateway gateway;

        /**
         * <p>The description text of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>Consumer for business applications</p>
         */
        @NameInMap("identityDescription")
        public String identityDescription;

        /**
         * <p>The impact of authorization configurations for the consumer in readable gateways within the local region.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;gateway&quot;:{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;name&quot;:&quot;team-ai-gateway&quot;},&quot;resources&quot;:[&quot;team-chat&quot;],&quot;authorizationCounts&quot;:{&quot;modelApis&quot;:1,&quot;mcpServers&quot;:0,&quot;agentApis&quot;:0}}]</p>
         */
        @NameInMap("impacts")
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataImpacts> impacts;

        /**
         * <p>The list of models in the target dedicated instance that have a configured global limit or current consumer limit. Returned when includeModelRpm is set to true. An empty array is returned if no matching models are found.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;consumerRpm&quot;:300,&quot;globalRpm&quot;:1800}]</p>
         */
        @NameInMap("modelRpmLimits")
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataModelRpmLimits> modelRpmLimits;

        /**
         * <p>The list of models with configured global or consumer-specific TPM limits in the target dedicated instance. Returned when includeModelTpm is set to true. An empty array is returned if no matching models exist.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;consumerTpm&quot;:300,&quot;globalTpm&quot;:1800}]</p>
         */
        @NameInMap("modelTpmLimits")
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataModelTpmLimits> modelTpmLimits;

        /**
         * <p>The quota rules and usage for the consumer and its associated consumer groups.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;ruleId&quot;:&quot;rule-example01&quot;,&quot;subjectId&quot;:&quot;cs-example01&quot;,&quot;subjectType&quot;:&quot;consumer&quot;,&quot;subjectName&quot;:&quot;team-app&quot;,&quot;name&quot;:&quot;daily-tokens&quot;,&quot;limit&quot;:100000,&quot;used&quot;:1250,&quot;unit&quot;:&quot;Token&quot;,&quot;periodType&quot;:&quot;day&quot;,&quot;windowAlignment&quot;:&quot;calendar&quot;}]</p>
         */
        @NameInMap("quotas")
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataQuotas> quotas;

        /**
         * <p>The collection of resources for which the consumer is authorized.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;resourceId&quot;:&quot;api-example01&quot;,&quot;name&quot;:&quot;team-chat&quot;,&quot;resourceType&quot;:&quot;ModelApi&quot;,&quot;models&quot;:[{&quot;modelCardId&quot;:&quot;msc-example01&quot;,&quot;name&quot;:&quot;text-chat&quot;,&quot;modelType&quot;:&quot;Model&quot;,&quot;modelSourceId&quot;:&quot;ms-example01&quot;,&quot;modelSourceName&quot;:&quot;team-model-source&quot;}],&quot;modelGroups&quot;:[]}]</p>
         */
        @NameInMap("resources")
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataResources> resources;

        public static GetConsumerAccessOverviewResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetConsumerAccessOverviewResponseBodyData self = new GetConsumerAccessOverviewResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetConsumerAccessOverviewResponseBodyData setComplete(Boolean complete) {
            this.complete = complete;
            return this;
        }
        public Boolean getComplete() {
            return this.complete;
        }

        public GetConsumerAccessOverviewResponseBodyData setGateway(GetConsumerAccessOverviewResponseBodyDataGateway gateway) {
            this.gateway = gateway;
            return this;
        }
        public GetConsumerAccessOverviewResponseBodyDataGateway getGateway() {
            return this.gateway;
        }

        public GetConsumerAccessOverviewResponseBodyData setIdentityDescription(String identityDescription) {
            this.identityDescription = identityDescription;
            return this;
        }
        public String getIdentityDescription() {
            return this.identityDescription;
        }

        public GetConsumerAccessOverviewResponseBodyData setImpacts(java.util.List<GetConsumerAccessOverviewResponseBodyDataImpacts> impacts) {
            this.impacts = impacts;
            return this;
        }
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataImpacts> getImpacts() {
            return this.impacts;
        }

        public GetConsumerAccessOverviewResponseBodyData setModelRpmLimits(java.util.List<GetConsumerAccessOverviewResponseBodyDataModelRpmLimits> modelRpmLimits) {
            this.modelRpmLimits = modelRpmLimits;
            return this;
        }
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataModelRpmLimits> getModelRpmLimits() {
            return this.modelRpmLimits;
        }

        public GetConsumerAccessOverviewResponseBodyData setModelTpmLimits(java.util.List<GetConsumerAccessOverviewResponseBodyDataModelTpmLimits> modelTpmLimits) {
            this.modelTpmLimits = modelTpmLimits;
            return this;
        }
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataModelTpmLimits> getModelTpmLimits() {
            return this.modelTpmLimits;
        }

        public GetConsumerAccessOverviewResponseBodyData setQuotas(java.util.List<GetConsumerAccessOverviewResponseBodyDataQuotas> quotas) {
            this.quotas = quotas;
            return this;
        }
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataQuotas> getQuotas() {
            return this.quotas;
        }

        public GetConsumerAccessOverviewResponseBodyData setResources(java.util.List<GetConsumerAccessOverviewResponseBodyDataResources> resources) {
            this.resources = resources;
            return this;
        }
        public java.util.List<GetConsumerAccessOverviewResponseBodyDataResources> getResources() {
            return this.resources;
        }

    }

}
