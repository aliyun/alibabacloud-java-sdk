// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetIntegrationPolicyResponseBody extends TeaModel {
    /**
     * <p>The access policy.</p>
     */
    @NameInMap("policy")
    public GetIntegrationPolicyResponseBodyPolicy policy;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0B9377D9-C56B-5C2E-A8A4-A01D6CC3F4B8</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetIntegrationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetIntegrationPolicyResponseBody self = new GetIntegrationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public GetIntegrationPolicyResponseBody setPolicy(GetIntegrationPolicyResponseBodyPolicy policy) {
        this.policy = policy;
        return this;
    }
    public GetIntegrationPolicyResponseBodyPolicy getPolicy() {
        return this.policy;
    }

    public GetIntegrationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess extends TeaModel {
        /**
         * <p>The access control type of the Classic Load Balancer (CLB) listener. Valid values:</p>
         * <ul>
         * <li>off: Disabled.</li>
         * <li>white: Whitelist.</li>
         * <li>black: Blacklist.
         * This field is omitted for Network Load Balancer (NLB) instances.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>white</p>
         */
        @NameInMap("aclType")
        public String aclType;

        /**
         * <p>Indicates whether the control plane can access the internal API server. If this field is not returned, the accessibility cannot be determined in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("controlPlaneAccessible")
        public Boolean controlPlaneAccessible;

        /**
         * <p>Indicates whether the data plane can access the internal API server. If this field is not returned, the accessibility cannot be determined in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("dataPlaneAccessible")
        public Boolean dataPlaneAccessible;

        /**
         * <p>The access control entries for the internal API server port listener. Bare IP addresses are normalized to /32 or /128. This field is omitted for Network Load Balancer (NLB) instances.</p>
         */
        @NameInMap("entries")
        public java.util.List<String> entries;

        /**
         * <p>The ID of the internal load balancer instance for the control plane. Both Classic Load Balancer (CLB) instances with the lb- prefix and Network Load Balancer (NLB) instances with the nlb- prefix are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>lb-bp1example123456789</p>
         */
        @NameInMap("loadBalancerId")
        public String loadBalancerId;

        public static GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess self = new GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess setAclType(String aclType) {
            this.aclType = aclType;
            return this;
        }
        public String getAclType() {
            return this.aclType;
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess setControlPlaneAccessible(Boolean controlPlaneAccessible) {
            this.controlPlaneAccessible = controlPlaneAccessible;
            return this;
        }
        public Boolean getControlPlaneAccessible() {
            return this.controlPlaneAccessible;
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess setDataPlaneAccessible(Boolean dataPlaneAccessible) {
            this.dataPlaneAccessible = dataPlaneAccessible;
            return this;
        }
        public Boolean getDataPlaneAccessible() {
            return this.dataPlaneAccessible;
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess setEntries(java.util.List<String> entries) {
            this.entries = entries;
            return this;
        }
        public java.util.List<String> getEntries() {
            return this.entries;
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess setLoadBalancerId(String loadBalancerId) {
            this.loadBalancerId = loadBalancerId;
            return this;
        }
        public String getLoadBalancerId() {
            return this.loadBalancerId;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicyBindResource extends TeaModel {
        /**
         * <p>The internal API server connectivity of the cluster attached to the access policy. This field is returned only when you query a single Container Service (CS) policy and obtain the internal load balancer information.</p>
         */
        @NameInMap("apiServerAccess")
        public GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess apiServerAccess;

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00b1630f02814f95a9bce717d8d56bb2</p>
         */
        @NameInMap("clusterId")
        public String clusterId;

        /**
         * <p>The cluster type.</p>
         * 
         * <strong>example:</strong>
         * <p>ManagedKubernetes</p>
         */
        @NameInMap("clusterType")
        public String clusterType;

        /**
         * <p>The actual owner UID of the bound resource in cross-account scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>12xxxx</p>
         */
        @NameInMap("entityUserId")
        public String entityUserId;

        /**
         * <p>The VPC CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>10.12.0.1/16</p>
         */
        @NameInMap("vpcCidr")
        public String vpcCidr;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-2zegqpeyxplhtmdg70xnr</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static GetIntegrationPolicyResponseBodyPolicyBindResource build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyBindResource self = new GetIntegrationPolicyResponseBodyPolicyBindResource();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResource setApiServerAccess(GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess apiServerAccess) {
            this.apiServerAccess = apiServerAccess;
            return this;
        }
        public GetIntegrationPolicyResponseBodyPolicyBindResourceApiServerAccess getApiServerAccess() {
            return this.apiServerAccess;
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResource setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResource setClusterType(String clusterType) {
            this.clusterType = clusterType;
            return this;
        }
        public String getClusterType() {
            return this.clusterType;
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResource setEntityUserId(String entityUserId) {
            this.entityUserId = entityUserId;
            return this;
        }
        public String getEntityUserId() {
            return this.entityUserId;
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResource setVpcCidr(String vpcCidr) {
            this.vpcCidr = vpcCidr;
            return this;
        }
        public String getVpcCidr() {
            return this.vpcCidr;
        }

        public GetIntegrationPolicyResponseBodyPolicyBindResource setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesAnnotations extends TeaModel {
        /**
         * <p>The operation to perform.</p>
         * 
         * <strong>example:</strong>
         * <p>add</p>
         */
        @NameInMap("op")
        public String op;

        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>use</p>
         */
        @NameInMap("tagKey")
        public String tagKey;

        /**
         * <p>The tag values.</p>
         */
        @NameInMap("tagValues")
        public java.util.List<String> tagValues;

        public static GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesAnnotations build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesAnnotations self = new GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesAnnotations();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesAnnotations setOp(String op) {
            this.op = op;
            return this;
        }
        public String getOp() {
            return this.op;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesAnnotations setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesAnnotations setTagValues(java.util.List<String> tagValues) {
            this.tagValues = tagValues;
            return this;
        }
        public java.util.List<String> getTagValues() {
            return this.tagValues;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesFieldRules extends TeaModel {
        /**
         * <p>The unique identifier of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("fieldKey")
        public String fieldKey;

        /**
         * <p>The field values.</p>
         */
        @NameInMap("fieldValues")
        public java.util.List<String> fieldValues;

        /**
         * <p>The operation to perform.</p>
         * 
         * <strong>example:</strong>
         * <p>add</p>
         */
        @NameInMap("op")
        public String op;

        public static GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesFieldRules build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesFieldRules self = new GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesFieldRules();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesFieldRules setFieldKey(String fieldKey) {
            this.fieldKey = fieldKey;
            return this;
        }
        public String getFieldKey() {
            return this.fieldKey;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesFieldRules setFieldValues(java.util.List<String> fieldValues) {
            this.fieldValues = fieldValues;
            return this;
        }
        public java.util.List<String> getFieldValues() {
            return this.fieldValues;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesFieldRules setOp(String op) {
            this.op = op;
            return this;
        }
        public String getOp() {
            return this.op;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesIpMatchRule extends TeaModel {
        /**
         * <p>The IP CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>10.10.0.1/16</p>
         */
        @NameInMap("ipCidr")
        public String ipCidr;

        /**
         * <p>The key of the IP field.</p>
         * 
         * <strong>example:</strong>
         * <p>test-key</p>
         */
        @NameInMap("ipFieldKey")
        public String ipFieldKey;

        public static GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesIpMatchRule build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesIpMatchRule self = new GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesIpMatchRule();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesIpMatchRule setIpCidr(String ipCidr) {
            this.ipCidr = ipCidr;
            return this;
        }
        public String getIpCidr() {
            return this.ipCidr;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesIpMatchRule setIpFieldKey(String ipFieldKey) {
            this.ipFieldKey = ipFieldKey;
            return this;
        }
        public String getIpFieldKey() {
            return this.ipFieldKey;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesLabels extends TeaModel {
        /**
         * <p>The operation to perform.</p>
         * 
         * <strong>example:</strong>
         * <p>add</p>
         */
        @NameInMap("op")
        public String op;

        /**
         * <p>The tag key of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>key1</p>
         */
        @NameInMap("tagKey")
        public String tagKey;

        /**
         * <p>The list of tag values.</p>
         */
        @NameInMap("tagValues")
        public java.util.List<String> tagValues;

        public static GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesLabels build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesLabels self = new GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesLabels();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesLabels setOp(String op) {
            this.op = op;
            return this;
        }
        public String getOp() {
            return this.op;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesLabels setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesLabels setTagValues(java.util.List<String> tagValues) {
            this.tagValues = tagValues;
            return this;
        }
        public java.util.List<String> getTagValues() {
            return this.tagValues;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesTags extends TeaModel {
        /**
         * <p>The operation to perform.</p>
         * 
         * <strong>example:</strong>
         * <p>add</p>
         */
        @NameInMap("op")
        public String op;

        /**
         * <p>The tag key of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>key2</p>
         */
        @NameInMap("tagKey")
        public String tagKey;

        /**
         * <p>The list of tag values.</p>
         */
        @NameInMap("tagValues")
        public java.util.List<String> tagValues;

        public static GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesTags build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesTags self = new GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesTags();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesTags setOp(String op) {
            this.op = op;
            return this;
        }
        public String getOp() {
            return this.op;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesTags setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesTags setTagValues(java.util.List<String> tagValues) {
            this.tagValues = tagValues;
            return this;
        }
        public java.util.List<String> getTagValues() {
            return this.tagValues;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules extends TeaModel {
        /**
         * <p>The annotations.</p>
         */
        @NameInMap("annotations")
        public java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesAnnotations> annotations;

        /**
         * <p>The list of entity types.</p>
         */
        @NameInMap("entityTypes")
        public java.util.List<String> entityTypes;

        /**
         * <p>The list of field rules.</p>
         */
        @NameInMap("fieldRules")
        public java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesFieldRules> fieldRules;

        /**
         * <p>The instance IDs.</p>
         */
        @NameInMap("instanceIds")
        public java.util.List<String> instanceIds;

        /**
         * <p>The IP match rule.</p>
         */
        @NameInMap("ipMatchRule")
        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesIpMatchRule ipMatchRule;

        /**
         * <p>The labels.</p>
         */
        @NameInMap("labels")
        public java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesLabels> labels;

        /**
         * <p>The list of region IDs.</p>
         */
        @NameInMap("regionIds")
        public java.util.List<String> regionIds;

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-aek3aqsuvlv3yyq</p>
         */
        @NameInMap("resourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The tag values.</p>
         */
        @NameInMap("tags")
        public java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesTags> tags;

        public static GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules self = new GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules setAnnotations(java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesAnnotations> annotations) {
            this.annotations = annotations;
            return this;
        }
        public java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesAnnotations> getAnnotations() {
            return this.annotations;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules setEntityTypes(java.util.List<String> entityTypes) {
            this.entityTypes = entityTypes;
            return this;
        }
        public java.util.List<String> getEntityTypes() {
            return this.entityTypes;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules setFieldRules(java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesFieldRules> fieldRules) {
            this.fieldRules = fieldRules;
            return this;
        }
        public java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesFieldRules> getFieldRules() {
            return this.fieldRules;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules setInstanceIds(java.util.List<String> instanceIds) {
            this.instanceIds = instanceIds;
            return this;
        }
        public java.util.List<String> getInstanceIds() {
            return this.instanceIds;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules setIpMatchRule(GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesIpMatchRule ipMatchRule) {
            this.ipMatchRule = ipMatchRule;
            return this;
        }
        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesIpMatchRule getIpMatchRule() {
            return this.ipMatchRule;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules setLabels(java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesLabels> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesLabels> getLabels() {
            return this.labels;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules setRegionIds(java.util.List<String> regionIds) {
            this.regionIds = regionIds;
            return this;
        }
        public java.util.List<String> getRegionIds() {
            return this.regionIds;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules setTags(java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRulesTags> getTags() {
            return this.tags;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicyEntityGroup extends TeaModel {
        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Access policy for production environment resources</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The entity group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>eg-b79f65d11fb94e779867cf937c3a3002</p>
         */
        @NameInMap("entityGroupId")
        public String entityGroupId;

        /**
         * <p>The entity group name.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-database</p>
         */
        @NameInMap("entityGroupName")
        public String entityGroupName;

        /**
         * <p>The entity rules.</p>
         */
        @NameInMap("entityRules")
        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules entityRules;

        /**
         * <p>Used for queries.</p>
         * 
         * <strong>example:</strong>
         * <p>status: 200 AND totalTime &gt; 0.5</p>
         */
        @NameInMap("query")
        public String query;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-heyuan</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>u123456</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>The workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>test-api</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static GetIntegrationPolicyResponseBodyPolicyEntityGroup build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyEntityGroup self = new GetIntegrationPolicyResponseBodyPolicyEntityGroup();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroup setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroup setEntityGroupId(String entityGroupId) {
            this.entityGroupId = entityGroupId;
            return this;
        }
        public String getEntityGroupId() {
            return this.entityGroupId;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroup setEntityGroupName(String entityGroupName) {
            this.entityGroupName = entityGroupName;
            return this;
        }
        public String getEntityGroupName() {
            return this.entityGroupName;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroup setEntityRules(GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules entityRules) {
            this.entityRules = entityRules;
            return this;
        }
        public GetIntegrationPolicyResponseBodyPolicyEntityGroupEntityRules getEntityRules() {
            return this.entityRules;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroup setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroup setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroup setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public GetIntegrationPolicyResponseBodyPolicyEntityGroup setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicyManagedInfo extends TeaModel {
        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-xxxxxx</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-xxxxxxxxx</p>
         */
        @NameInMap("vswitchId")
        public String vswitchId;

        public static GetIntegrationPolicyResponseBodyPolicyManagedInfo build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyManagedInfo self = new GetIntegrationPolicyResponseBodyPolicyManagedInfo();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyManagedInfo setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public GetIntegrationPolicyResponseBodyPolicyManagedInfo setVswitchId(String vswitchId) {
            this.vswitchId = vswitchId;
            return this;
        }
        public String getVswitchId() {
            return this.vswitchId;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicyTags extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>use</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>db</p>
         */
        @NameInMap("value")
        public String value;

        public static GetIntegrationPolicyResponseBodyPolicyTags build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicyTags self = new GetIntegrationPolicyResponseBodyPolicyTags();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicyTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetIntegrationPolicyResponseBodyPolicyTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetIntegrationPolicyResponseBodyPolicy extends TeaModel {
        /**
         * <p>The names of all components installed in this policy.</p>
         */
        @NameInMap("addonNames")
        public java.util.List<String> addonNames;

        /**
         * <p>The policy version.</p>
         * 
         * <strong>example:</strong>
         * <p>v2</p>
         */
        @NameInMap("apiVersion")
        public String apiVersion;

        /**
         * <p>The information about the bound resources.</p>
         */
        @NameInMap("bindResource")
        public GetIntegrationPolicyResponseBodyPolicyBindResource bindResource;

        /**
         * <p>The umodel installation status in the container environment.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("csUmodelStatus")
        public Boolean csUmodelStatus;

        /**
         * <p>The entity group.</p>
         */
        @NameInMap("entityGroup")
        public GetIntegrationPolicyResponseBodyPolicyEntityGroup entityGroup;

        /**
         * <p>The policy management information.</p>
         */
        @NameInMap("managedInfo")
        public GetIntegrationPolicyResponseBodyPolicyManagedInfo managedInfo;

        /**
         * <p>The policy ID.</p>
         * 
         * <strong>example:</strong>
         * <p>policy-c9efed2b99c348d49e589c5f780fc074</p>
         */
        @NameInMap("policyId")
        public String policyId;

        /**
         * <p>The policy name.</p>
         * 
         * <strong>example:</strong>
         * <p>ControlPolicy4DetailVportInfo</p>
         */
        @NameInMap("policyName")
        public String policyName;

        /**
         * <p>The access policy type.</p>
         * 
         * <strong>example:</strong>
         * <p>CS</p>
         */
        @NameInMap("policyType")
        public String policyType;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-heyuan</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-xxxxx</p>
         */
        @NameInMap("resourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The tag key.</p>
         */
        @NameInMap("tags")
        public java.util.List<GetIntegrationPolicyResponseBodyPolicyTags> tags;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>u123456</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>The workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>prometheus</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static GetIntegrationPolicyResponseBodyPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetIntegrationPolicyResponseBodyPolicy self = new GetIntegrationPolicyResponseBodyPolicy();
            return TeaModel.build(map, self);
        }

        public GetIntegrationPolicyResponseBodyPolicy setAddonNames(java.util.List<String> addonNames) {
            this.addonNames = addonNames;
            return this;
        }
        public java.util.List<String> getAddonNames() {
            return this.addonNames;
        }

        public GetIntegrationPolicyResponseBodyPolicy setApiVersion(String apiVersion) {
            this.apiVersion = apiVersion;
            return this;
        }
        public String getApiVersion() {
            return this.apiVersion;
        }

        public GetIntegrationPolicyResponseBodyPolicy setBindResource(GetIntegrationPolicyResponseBodyPolicyBindResource bindResource) {
            this.bindResource = bindResource;
            return this;
        }
        public GetIntegrationPolicyResponseBodyPolicyBindResource getBindResource() {
            return this.bindResource;
        }

        public GetIntegrationPolicyResponseBodyPolicy setCsUmodelStatus(Boolean csUmodelStatus) {
            this.csUmodelStatus = csUmodelStatus;
            return this;
        }
        public Boolean getCsUmodelStatus() {
            return this.csUmodelStatus;
        }

        public GetIntegrationPolicyResponseBodyPolicy setEntityGroup(GetIntegrationPolicyResponseBodyPolicyEntityGroup entityGroup) {
            this.entityGroup = entityGroup;
            return this;
        }
        public GetIntegrationPolicyResponseBodyPolicyEntityGroup getEntityGroup() {
            return this.entityGroup;
        }

        public GetIntegrationPolicyResponseBodyPolicy setManagedInfo(GetIntegrationPolicyResponseBodyPolicyManagedInfo managedInfo) {
            this.managedInfo = managedInfo;
            return this;
        }
        public GetIntegrationPolicyResponseBodyPolicyManagedInfo getManagedInfo() {
            return this.managedInfo;
        }

        public GetIntegrationPolicyResponseBodyPolicy setPolicyId(String policyId) {
            this.policyId = policyId;
            return this;
        }
        public String getPolicyId() {
            return this.policyId;
        }

        public GetIntegrationPolicyResponseBodyPolicy setPolicyName(String policyName) {
            this.policyName = policyName;
            return this;
        }
        public String getPolicyName() {
            return this.policyName;
        }

        public GetIntegrationPolicyResponseBodyPolicy setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

        public GetIntegrationPolicyResponseBodyPolicy setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetIntegrationPolicyResponseBodyPolicy setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public GetIntegrationPolicyResponseBodyPolicy setTags(java.util.List<GetIntegrationPolicyResponseBodyPolicyTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<GetIntegrationPolicyResponseBodyPolicyTags> getTags() {
            return this.tags;
        }

        public GetIntegrationPolicyResponseBodyPolicy setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public GetIntegrationPolicyResponseBodyPolicy setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
