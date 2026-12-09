// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925;

import com.aliyun.tea.*;
import com.aliyun.hdr20170925.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "hdr";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("hdr", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
    }


    public String getEndpoint(String productId, String regionId, String endpointRule, String network, String suffix, java.util.Map<String, String> endpointMap, String endpoint) throws Exception {
        if (!com.aliyun.teautil.Common.empty(endpoint)) {
            return endpoint;
        }

        if (!com.aliyun.teautil.Common.isUnset(endpointMap) && !com.aliyun.teautil.Common.empty(endpointMap.get(regionId))) {
            return endpointMap.get(regionId);
        }

        return com.aliyun.endpointutil.Client.getEndpointRules(productId, regionId, endpointRule, network, suffix);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds instances to a protection group.</p>
     * 
     * @param request AddProtectionEntitiesIntoGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddProtectionEntitiesIntoGroupResponse
     */
    public AddProtectionEntitiesIntoGroupResponse addProtectionEntitiesIntoGroupWithOptions(AddProtectionEntitiesIntoGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentPort)) {
            body.put("AgentPort", request.agentPort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deletionProtection)) {
            body.put("DeletionProtection", request.deletionProtection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIds)) {
            body.put("InstanceIds", request.instanceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageSetId)) {
            body.put("StorageSetId", request.storageSetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageSetPartitionNumber)) {
            body.put("StorageSetPartitionNumber", request.storageSetPartitionNumber);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddProtectionEntitiesIntoGroup"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddProtectionEntitiesIntoGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds instances to a protection group.</p>
     * 
     * @param request AddProtectionEntitiesIntoGroupRequest
     * @return AddProtectionEntitiesIntoGroupResponse
     */
    public AddProtectionEntitiesIntoGroupResponse addProtectionEntitiesIntoGroup(AddProtectionEntitiesIntoGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addProtectionEntitiesIntoGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Replaces the recovery point.</p>
     * 
     * @param request ChangeRecoveryPointRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChangeRecoveryPointResponse
     */
    public ChangeRecoveryPointResponse changeRecoveryPointWithOptions(ChangeRecoveryPointRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.eipAddressId)) {
            query.put("EipAddressId", request.eipAddressId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryCpu)) {
            query.put("RecoveryCpu", request.recoveryCpu);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryEssdPerformanceLevel)) {
            query.put("RecoveryEssdPerformanceLevel", request.recoveryEssdPerformanceLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryInstanceName)) {
            query.put("RecoveryInstanceName", request.recoveryInstanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryInstanceType)) {
            query.put("RecoveryInstanceType", request.recoveryInstanceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryIpAddress)) {
            query.put("RecoveryIpAddress", request.recoveryIpAddress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryMemory)) {
            query.put("RecoveryMemory", request.recoveryMemory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryNetwork)) {
            query.put("RecoveryNetwork", request.recoveryNetwork);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPointId)) {
            query.put("RecoveryPointId", request.recoveryPointId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPointTime)) {
            query.put("RecoveryPointTime", request.recoveryPointTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPostScriptContent)) {
            query.put("RecoveryPostScriptContent", request.recoveryPostScriptContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPostScriptType)) {
            query.put("RecoveryPostScriptType", request.recoveryPostScriptType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryReserveIp)) {
            query.put("RecoveryReserveIp", request.recoveryReserveIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryUseDhcp)) {
            query.put("RecoveryUseDhcp", request.recoveryUseDhcp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryUseEssd)) {
            query.put("RecoveryUseEssd", request.recoveryUseEssd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryUseSsd)) {
            query.put("RecoveryUseSsd", request.recoveryUseSsd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ChangeRecoveryPoint"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ChangeRecoveryPointResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Replaces the recovery point.</p>
     * 
     * @param request ChangeRecoveryPointRequest
     * @return ChangeRecoveryPointResponse
     */
    public ChangeRecoveryPointResponse changeRecoveryPoint(ChangeRecoveryPointRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.changeRecoveryPointWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Confirms a failover.</p>
     * 
     * @param request CommitFailoverRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CommitFailoverResponse
     */
    public CommitFailoverResponse commitFailoverWithOptions(CommitFailoverRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CommitFailover"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CommitFailoverResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Confirms a failover.</p>
     * 
     * @param request CommitFailoverRequest
     * @return CommitFailoverResponse
     */
    public CommitFailoverResponse commitFailover(CommitFailoverRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.commitFailoverWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a site pair.</p>
     * 
     * @param request CreateDrSitePairRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDrSitePairResponse
     */
    public CreateDrSitePairResponse createDrSitePairWithOptions(CreateDrSitePairRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoCreateDrVpc)) {
            body.put("AutoCreateDrVpc", request.autoCreateDrVpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteCloudId)) {
            body.put("PrimarySiteCloudId", request.primarySiteCloudId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteName)) {
            body.put("PrimarySiteName", request.primarySiteName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteRegionId)) {
            body.put("PrimarySiteRegionId", request.primarySiteRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteType)) {
            body.put("PrimarySiteType", request.primarySiteType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteVpcId)) {
            body.put("PrimarySiteVpcId", request.primarySiteVpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteZoneId)) {
            body.put("PrimarySiteZoneId", request.primarySiteZoneId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationType)) {
            body.put("ReplicationType", request.replicationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteCloudId)) {
            body.put("SecondarySiteCloudId", request.secondarySiteCloudId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteName)) {
            body.put("SecondarySiteName", request.secondarySiteName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteRegionId)) {
            body.put("SecondarySiteRegionId", request.secondarySiteRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteType)) {
            body.put("SecondarySiteType", request.secondarySiteType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteVpcId)) {
            body.put("SecondarySiteVpcId", request.secondarySiteVpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteZoneId)) {
            body.put("SecondarySiteZoneId", request.secondarySiteZoneId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairType)) {
            body.put("SitePairType", request.sitePairType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDrSitePair"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDrSitePairResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a site pair.</p>
     * 
     * @param request CreateDrSitePairRequest
     * @return CreateDrSitePairResponse
     */
    public CreateDrSitePairResponse createDrSitePair(CreateDrSitePairRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDrSitePairWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a network mapping.</p>
     * 
     * @param request CreateNetworkMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateNetworkMappingResponse
     */
    public CreateNetworkMappingResponse createNetworkMappingWithOptions(CreateNetworkMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.primaryInfrastructureId)) {
            body.put("PrimaryInfrastructureId", request.primaryInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primaryNetworkId)) {
            body.put("PrimaryNetworkId", request.primaryNetworkId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondaryInfrastructureId)) {
            body.put("SecondaryInfrastructureId", request.secondaryInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondaryNetworkId)) {
            body.put("SecondaryNetworkId", request.secondaryNetworkId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.siteScopeType)) {
            body.put("SiteScopeType", request.siteScopeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneMappingId)) {
            body.put("ZoneMappingId", request.zoneMappingId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateNetworkMapping"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateNetworkMappingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a network mapping.</p>
     * 
     * @param request CreateNetworkMappingRequest
     * @return CreateNetworkMappingResponse
     */
    public CreateNetworkMappingResponse createNetworkMapping(CreateNetworkMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createNetworkMappingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Create a protection group.</p>
     * 
     * @param request CreateProtectionGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateProtectionGroupResponse
     */
    public CreateProtectionGroupResponse createProtectionGroupWithOptions(CreateProtectionGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.drStorageSetId)) {
            body.put("DrStorageSetId", request.drStorageSetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primaryInfrastructureId)) {
            body.put("PrimaryInfrastructureId", request.primaryInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primaryZoneId)) {
            body.put("PrimaryZoneId", request.primaryZoneId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productStorageSetId)) {
            body.put("ProductStorageSetId", request.productStorageSetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicaBandwidth)) {
            body.put("ReplicaBandwidth", request.replicaBandwidth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rpo)) {
            body.put("Rpo", request.rpo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondaryInfrastructureId)) {
            body.put("SecondaryInfrastructureId", request.secondaryInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondaryZoneId)) {
            body.put("SecondaryZoneId", request.secondaryZoneId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateProtectionGroup"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateProtectionGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Create a protection group.</p>
     * 
     * @param request CreateProtectionGroupRequest
     * @return CreateProtectionGroupResponse
     */
    public CreateProtectionGroupResponse createProtectionGroup(CreateProtectionGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createProtectionGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a recovery plan.</p>
     * 
     * @param request CreateRecoveryPlanRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateRecoveryPlanResponse
     */
    public CreateRecoveryPlanResponse createRecoveryPlanWithOptions(CreateRecoveryPlanRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            query.put("Content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("Direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            query.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateRecoveryPlan"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateRecoveryPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a recovery plan.</p>
     * 
     * @param request CreateRecoveryPlanRequest
     * @return CreateRecoveryPlanResponse
     */
    public CreateRecoveryPlanResponse createRecoveryPlan(CreateRecoveryPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createRecoveryPlanWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a security group mapping.</p>
     * 
     * @param request CreateSecurityGroupMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSecurityGroupMappingResponse
     */
    public CreateSecurityGroupMappingResponse createSecurityGroupMappingWithOptions(CreateSecurityGroupMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoCreateSecurityGroup)) {
            body.put("AutoCreateSecurityGroup", request.autoCreateSecurityGroup);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.autoSyncRule)) {
            body.put("AutoSyncRule", request.autoSyncRule);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createSecurityGroupName)) {
            body.put("CreateSecurityGroupName", request.createSecurityGroupName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primaryInfrastructureId)) {
            body.put("PrimaryInfrastructureId", request.primaryInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySecurityGroupId)) {
            body.put("PrimarySecurityGroupId", request.primarySecurityGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondaryInfrastructureId)) {
            body.put("SecondaryInfrastructureId", request.secondaryInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySecurityGroupId)) {
            body.put("SecondarySecurityGroupId", request.secondarySecurityGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.siteScopeType)) {
            body.put("SiteScopeType", request.siteScopeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneMappingId)) {
            body.put("ZoneMappingId", request.zoneMappingId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSecurityGroupMapping"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSecurityGroupMappingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a security group mapping.</p>
     * 
     * @param request CreateSecurityGroupMappingRequest
     * @return CreateSecurityGroupMappingResponse
     */
    public CreateSecurityGroupMappingResponse createSecurityGroupMapping(CreateSecurityGroupMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSecurityGroupMappingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a disaster recovery site pair.</p>
     * 
     * @param request CreateSitePairRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSitePairResponse
     */
    public CreateSitePairResponse createSitePairWithOptions(CreateSitePairRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteName)) {
            query.put("PrimarySiteName", request.primarySiteName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteRegionId)) {
            query.put("PrimarySiteRegionId", request.primarySiteRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteType)) {
            query.put("PrimarySiteType", request.primarySiteType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteVpcId)) {
            query.put("PrimarySiteVpcId", request.primarySiteVpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteZoneId)) {
            query.put("PrimarySiteZoneId", request.primarySiteZoneId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteName)) {
            query.put("SecondarySiteName", request.secondarySiteName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteRegionId)) {
            query.put("SecondarySiteRegionId", request.secondarySiteRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteType)) {
            query.put("SecondarySiteType", request.secondarySiteType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteVpcId)) {
            query.put("SecondarySiteVpcId", request.secondarySiteVpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteZoneId)) {
            query.put("SecondarySiteZoneId", request.secondarySiteZoneId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairType)) {
            query.put("SitePairType", request.sitePairType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSitePair"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSitePairResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a disaster recovery site pair.</p>
     * 
     * @param request CreateSitePairRequest
     * @return CreateSitePairResponse
     */
    public CreateSitePairResponse createSitePair(CreateSitePairRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSitePairWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a zone mapping.</p>
     * 
     * @param request CreateZoneMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateZoneMappingResponse
     */
    public CreateZoneMappingResponse createZoneMappingWithOptions(CreateZoneMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.primaryZoneId)) {
            body.put("PrimaryZoneId", request.primaryZoneId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondaryZoneId)) {
            body.put("SecondaryZoneId", request.secondaryZoneId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateZoneMapping"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateZoneMappingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a zone mapping.</p>
     * 
     * @param request CreateZoneMappingRequest
     * @return CreateZoneMappingResponse
     */
    public CreateZoneMappingResponse createZoneMapping(CreateZoneMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createZoneMappingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a site pair.</p>
     * 
     * @param request DeleteDrSitePairRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDrSitePairResponse
     */
    public DeleteDrSitePairResponse deleteDrSitePairWithOptions(DeleteDrSitePairRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDrSitePair"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDrSitePairResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a site pair.</p>
     * 
     * @param request DeleteDrSitePairRequest
     * @return DeleteDrSitePairResponse
     */
    public DeleteDrSitePairResponse deleteDrSitePair(DeleteDrSitePairRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDrSitePairWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a network mapping.</p>
     * 
     * @param request DeleteNetworkMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteNetworkMappingResponse
     */
    public DeleteNetworkMappingResponse deleteNetworkMappingWithOptions(DeleteNetworkMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.networkMappingId)) {
            body.put("NetworkMappingId", request.networkMappingId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.siteScopeType)) {
            body.put("SiteScopeType", request.siteScopeType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteNetworkMapping"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteNetworkMappingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a network mapping.</p>
     * 
     * @param request DeleteNetworkMappingRequest
     * @return DeleteNetworkMappingResponse
     */
    public DeleteNetworkMappingResponse deleteNetworkMapping(DeleteNetworkMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteNetworkMappingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a protection group.</p>
     * 
     * @param request DeleteProtectionGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteProtectionGroupResponse
     */
    public DeleteProtectionGroupResponse deleteProtectionGroupWithOptions(DeleteProtectionGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteProtectionGroup"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteProtectionGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a protection group.</p>
     * 
     * @param request DeleteProtectionGroupRequest
     * @return DeleteProtectionGroupResponse
     */
    public DeleteProtectionGroupResponse deleteProtectionGroup(DeleteProtectionGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteProtectionGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified recovery plan based on the recovery plan ID.</p>
     * 
     * @param request DeleteRecoveryPlanRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteRecoveryPlanResponse
     */
    public DeleteRecoveryPlanResponse deleteRecoveryPlanWithOptions(DeleteRecoveryPlanRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPlanId)) {
            query.put("RecoveryPlanId", request.recoveryPlanId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteRecoveryPlan"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteRecoveryPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified recovery plan based on the recovery plan ID.</p>
     * 
     * @param request DeleteRecoveryPlanRequest
     * @return DeleteRecoveryPlanResponse
     */
    public DeleteRecoveryPlanResponse deleteRecoveryPlan(DeleteRecoveryPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteRecoveryPlanWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a security group mapping.</p>
     * 
     * @param request DeleteSecurityGroupMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSecurityGroupMappingResponse
     */
    public DeleteSecurityGroupMappingResponse deleteSecurityGroupMappingWithOptions(DeleteSecurityGroupMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityGroupMappingId)) {
            body.put("SecurityGroupMappingId", request.securityGroupMappingId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.siteScopeType)) {
            body.put("SiteScopeType", request.siteScopeType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSecurityGroupMapping"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSecurityGroupMappingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a security group mapping.</p>
     * 
     * @param request DeleteSecurityGroupMappingRequest
     * @return DeleteSecurityGroupMappingResponse
     */
    public DeleteSecurityGroupMappingResponse deleteSecurityGroupMapping(DeleteSecurityGroupMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteSecurityGroupMappingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a site pair.</p>
     * 
     * @param request DeleteSitePairRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSitePairResponse
     */
    public DeleteSitePairResponse deleteSitePairWithOptions(DeleteSitePairRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            query.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSitePair"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSitePairResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a site pair.</p>
     * 
     * @param request DeleteSitePairRequest
     * @return DeleteSitePairResponse
     */
    public DeleteSitePairResponse deleteSitePair(DeleteSitePairRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteSitePairWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a zone mapping.</p>
     * 
     * @param request DeleteZoneMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteZoneMappingResponse
     */
    public DeleteZoneMappingResponse deleteZoneMappingWithOptions(DeleteZoneMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneMappingId)) {
            body.put("ZoneMappingId", request.zoneMappingId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteZoneMapping"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteZoneMappingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a zone mapping.</p>
     * 
     * @param request DeleteZoneMappingRequest
     * @return DeleteZoneMappingResponse
     */
    public DeleteZoneMappingResponse deleteZoneMapping(DeleteZoneMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteZoneMappingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the available instance types for scenarios such as disaster recovery drills, failover, and failback.</p>
     * 
     * @param request DescribeAvailableInstanceTypesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeAvailableInstanceTypesResponse
     */
    public DescribeAvailableInstanceTypesResponse describeAvailableInstanceTypesWithOptions(DescribeAvailableInstanceTypesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.chargeType)) {
            query.put("ChargeType", request.chargeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.diskType)) {
            query.put("DiskType", request.diskType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            query.put("Filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ioOptimized)) {
            query.put("IoOptimized", request.ioOptimized);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.network)) {
            query.put("Network", request.network);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("Region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortBy)) {
            query.put("SortBy", request.sortBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userClient)) {
            query.put("UserClient", request.userClient);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneId)) {
            query.put("ZoneId", request.zoneId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeAvailableInstanceTypes"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeAvailableInstanceTypesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the available instance types for scenarios such as disaster recovery drills, failover, and failback.</p>
     * 
     * @param request DescribeAvailableInstanceTypesRequest
     * @return DescribeAvailableInstanceTypesResponse
     */
    public DescribeAvailableInstanceTypesResponse describeAvailableInstanceTypes(DescribeAvailableInstanceTypesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeAvailableInstanceTypesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the disaster recovery site pairs.</p>
     * 
     * @param request DescribeDrSitePairsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeDrSitePairsResponse
     */
    public DescribeDrSitePairsResponse describeDrSitePairsWithOptions(DescribeDrSitePairsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            body.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairIds)) {
            body.put("SitePairIds", request.sitePairIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairType)) {
            body.put("SitePairType", request.sitePairType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statistics)) {
            body.put("Statistics", request.statistics);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeDrSitePairs"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeDrSitePairsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the disaster recovery site pairs.</p>
     * 
     * @param request DescribeDrSitePairsRequest
     * @return DescribeDrSitePairsResponse
     */
    public DescribeDrSitePairsResponse describeDrSitePairs(DescribeDrSitePairsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeDrSitePairsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the site infrastructure information. Hybrid Disaster Recovery supports IDC-to-cloud disaster recovery, cross-region disaster recovery, and cross-zone disaster recovery. The infrastructure used by sites varies across scenarios. For example, the source site for IDC-to-cloud disaster recovery may use physical servers or vCenter as the infrastructure, whereas cross-region and cross-zone disaster recovery primarily use Alibaba Cloud as the infrastructure.</p>
     * 
     * @param request DescribeInfrastructuresRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeInfrastructuresResponse
     */
    public DescribeInfrastructuresResponse describeInfrastructuresWithOptions(DescribeInfrastructuresRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.siteId)) {
            query.put("SiteId", request.siteId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeInfrastructures"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeInfrastructuresResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the site infrastructure information. Hybrid Disaster Recovery supports IDC-to-cloud disaster recovery, cross-region disaster recovery, and cross-zone disaster recovery. The infrastructure used by sites varies across scenarios. For example, the source site for IDC-to-cloud disaster recovery may use physical servers or vCenter as the infrastructure, whereas cross-region and cross-zone disaster recovery primarily use Alibaba Cloud as the infrastructure.</p>
     * 
     * @param request DescribeInfrastructuresRequest
     * @return DescribeInfrastructuresResponse
     */
    public DescribeInfrastructuresResponse describeInfrastructures(DescribeInfrastructuresRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeInfrastructuresWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the network mappings.</p>
     * 
     * @param request DescribeNetworkMappingsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeNetworkMappingsResponse
     */
    public DescribeNetworkMappingsResponse describeNetworkMappingsWithOptions(DescribeNetworkMappingsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.networkMappingId)) {
            body.put("NetworkMappingId", request.networkMappingId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.siteScopeType)) {
            body.put("SiteScopeType", request.siteScopeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneMappingId)) {
            body.put("ZoneMappingId", request.zoneMappingId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeNetworkMappings"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeNetworkMappingsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the network mappings.</p>
     * 
     * @param request DescribeNetworkMappingsRequest
     * @return DescribeNetworkMappingsResponse
     */
    public DescribeNetworkMappingsResponse describeNetworkMappings(DescribeNetworkMappingsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeNetworkMappingsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of protected instances.</p>
     * 
     * @deprecated OpenAPI DescribeProtectionEntities is deprecated, please use hdr::2017-09-25::DescribeProtectionInstances instead.
     * 
     * @param request DescribeProtectionEntitiesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeProtectionEntitiesResponse
     */
    @Deprecated
    // Deprecated
    public DescribeProtectionEntitiesResponse describeProtectionEntitiesWithOptions(DescribeProtectionEntitiesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            body.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceName)) {
            body.put("InstanceName", request.instanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            body.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protectionInstanceId)) {
            body.put("ProtectionInstanceId", request.protectionInstanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statuses)) {
            body.put("Statuses", request.statuses);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeProtectionEntities"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeProtectionEntitiesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of protected instances.</p>
     * 
     * @deprecated OpenAPI DescribeProtectionEntities is deprecated, please use hdr::2017-09-25::DescribeProtectionInstances instead.
     * 
     * @param request DescribeProtectionEntitiesRequest
     * @return DescribeProtectionEntitiesResponse
     */
    @Deprecated
    // Deprecated
    public DescribeProtectionEntitiesResponse describeProtectionEntities(DescribeProtectionEntitiesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeProtectionEntitiesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of protection groups.</p>
     * 
     * @param request DescribeProtectionGroupsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeProtectionGroupsResponse
     */
    public DescribeProtectionGroupsResponse describeProtectionGroupsWithOptions(DescribeProtectionGroupsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.directions)) {
            body.put("Directions", request.directions);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            body.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remoteCloudId)) {
            body.put("RemoteCloudId", request.remoteCloudId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationTypes)) {
            body.put("ReplicationTypes", request.replicationTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairTypes)) {
            body.put("SitePairTypes", request.sitePairTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statuses)) {
            body.put("Statuses", request.statuses);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeProtectionGroups"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeProtectionGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of protection groups.</p>
     * 
     * @param request DescribeProtectionGroupsRequest
     * @return DescribeProtectionGroupsResponse
     */
    public DescribeProtectionGroupsResponse describeProtectionGroups(DescribeProtectionGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeProtectionGroupsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a recovery plan.</p>
     * 
     * @param request DescribeRecoveryPlanRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeRecoveryPlanResponse
     */
    public DescribeRecoveryPlanResponse describeRecoveryPlanWithOptions(DescribeRecoveryPlanRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPlanId)) {
            query.put("RecoveryPlanId", request.recoveryPlanId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeRecoveryPlan"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeRecoveryPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a recovery plan.</p>
     * 
     * @param request DescribeRecoveryPlanRequest
     * @return DescribeRecoveryPlanResponse
     */
    public DescribeRecoveryPlanResponse describeRecoveryPlan(DescribeRecoveryPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeRecoveryPlanWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the recovery plans in a site pair.</p>
     * 
     * @param request DescribeRecoveryPlansRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeRecoveryPlansResponse
     */
    public DescribeRecoveryPlansResponse describeRecoveryPlansWithOptions(DescribeRecoveryPlansRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            query.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeRecoveryPlans"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeRecoveryPlansResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the recovery plans in a site pair.</p>
     * 
     * @param request DescribeRecoveryPlansRequest
     * @return DescribeRecoveryPlansResponse
     */
    public DescribeRecoveryPlansResponse describeRecoveryPlans(DescribeRecoveryPlansRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeRecoveryPlansWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries available recovery points.</p>
     * 
     * @param request DescribeRecoveryPointsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeRecoveryPointsResponse
     */
    public DescribeRecoveryPointsResponse describeRecoveryPointsWithOptions(DescribeRecoveryPointsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeRecoveryPoints"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeRecoveryPointsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries available recovery points.</p>
     * 
     * @param request DescribeRecoveryPointsRequest
     * @return DescribeRecoveryPointsResponse
     */
    public DescribeRecoveryPointsResponse describeRecoveryPoints(DescribeRecoveryPointsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeRecoveryPointsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries protected servers.</p>
     * 
     * @param request DescribeServerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeServerResponse
     */
    public DescribeServerResponse describeServerWithOptions(DescribeServerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeServer"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeServerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries protected servers.</p>
     * 
     * @param request DescribeServerRequest
     * @return DescribeServerResponse
     */
    public DescribeServerResponse describeServer(DescribeServerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeServerWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries protected servers.</p>
     * 
     * @param request DescribeServersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeServersResponse
     */
    public DescribeServersResponse describeServersWithOptions(DescribeServersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverIds)) {
            query.put("ServerIds", request.serverIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            query.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeServers"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeServersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries protected servers.</p>
     * 
     * @param request DescribeServersRequest
     * @return DescribeServersResponse
     */
    public DescribeServersResponse describeServers(DescribeServersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeServersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the site information.</p>
     * 
     * @param request DescribeSiteRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSiteResponse
     */
    public DescribeSiteResponse describeSiteWithOptions(DescribeSiteRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.siteId)) {
            query.put("SiteId", request.siteId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSite"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSiteResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the site information.</p>
     * 
     * @param request DescribeSiteRequest
     * @return DescribeSiteResponse
     */
    public DescribeSiteResponse describeSite(DescribeSiteRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSiteWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries site pair information.</p>
     * 
     * @param request DescribeSitePairRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSitePairResponse
     */
    public DescribeSitePairResponse describeSitePairWithOptions(DescribeSitePairRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            query.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSitePair"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSitePairResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries site pair information.</p>
     * 
     * @param request DescribeSitePairRequest
     * @return DescribeSitePairResponse
     */
    public DescribeSitePairResponse describeSitePair(DescribeSitePairRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSitePairWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the security group mappings of a site pair.</p>
     * 
     * @param request DescribeSitePairSecurityGroupMappingsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSitePairSecurityGroupMappingsResponse
     */
    public DescribeSitePairSecurityGroupMappingsResponse describeSitePairSecurityGroupMappingsWithOptions(DescribeSitePairSecurityGroupMappingsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityGroupMappingId)) {
            body.put("SecurityGroupMappingId", request.securityGroupMappingId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.siteScopeType)) {
            body.put("SiteScopeType", request.siteScopeType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSitePairSecurityGroupMappings"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSitePairSecurityGroupMappingsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the security group mappings of a site pair.</p>
     * 
     * @param request DescribeSitePairSecurityGroupMappingsRequest
     * @return DescribeSitePairSecurityGroupMappingsResponse
     */
    public DescribeSitePairSecurityGroupMappingsResponse describeSitePairSecurityGroupMappings(DescribeSitePairSecurityGroupMappingsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSitePairSecurityGroupMappingsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Query performance statistics for a site.</p>
     * 
     * @param request DescribeSitePairStatisticsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSitePairStatisticsResponse
     */
    public DescribeSitePairStatisticsResponse describeSitePairStatisticsWithOptions(DescribeSitePairStatisticsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            query.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSitePairStatistics"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSitePairStatisticsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Query performance statistics for a site.</p>
     * 
     * @param request DescribeSitePairStatisticsRequest
     * @return DescribeSitePairStatisticsResponse
     */
    public DescribeSitePairStatisticsResponse describeSitePairStatistics(DescribeSitePairStatisticsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSitePairStatisticsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Query site pair information.</p>
     * 
     * @param request DescribeSitePairsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSitePairsResponse
     */
    public DescribeSitePairsResponse describeSitePairsWithOptions(DescribeSitePairsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairType)) {
            query.put("SitePairType", request.sitePairType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSitePairs"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSitePairsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Query site pair information.</p>
     * 
     * @param request DescribeSitePairsRequest
     * @return DescribeSitePairsResponse
     */
    public DescribeSitePairsResponse describeSitePairs(DescribeSitePairsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSitePairsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the overview information.</p>
     * 
     * @param request DescribeSummaryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSummaryResponse
     */
    public DescribeSummaryResponse describeSummaryWithOptions(DescribeSummaryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSummary"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSummaryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the overview information.</p>
     * 
     * @param request DescribeSummaryRequest
     * @return DescribeSummaryResponse
     */
    public DescribeSummaryResponse describeSummary(DescribeSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSummaryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified task by task ID.</p>
     * 
     * @param request DescribeTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeTaskResponse
     */
    public DescribeTaskResponse describeTaskWithOptions(DescribeTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeTask"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified task by task ID.</p>
     * 
     * @param request DescribeTaskRequest
     * @return DescribeTaskResponse
     */
    public DescribeTaskResponse describeTask(DescribeTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeTaskWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists tasks.</p>
     * 
     * @param request DescribeTasksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeTasksResponse
     */
    public DescribeTasksResponse describeTasksWithOptions(DescribeTasksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            query.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortBy)) {
            query.put("SortBy", request.sortBy);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeTasks"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists tasks.</p>
     * 
     * @param request DescribeTasksRequest
     * @return DescribeTasksResponse
     */
    public DescribeTasksResponse describeTasks(DescribeTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeTasksWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of zone mappings.</p>
     * 
     * @param request DescribeZoneMappingsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeZoneMappingsResponse
     */
    public DescribeZoneMappingsResponse describeZoneMappingsWithOptions(DescribeZoneMappingsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.siteScopeType)) {
            body.put("SiteScopeType", request.siteScopeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneMappingId)) {
            body.put("ZoneMappingId", request.zoneMappingId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeZoneMappings"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeZoneMappingsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of zone mappings.</p>
     * 
     * @param request DescribeZoneMappingsRequest
     * @return DescribeZoneMappingsResponse
     */
    public DescribeZoneMappingsResponse describeZoneMappings(DescribeZoneMappingsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeZoneMappingsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Stop replication.</p>
     * 
     * @param request DisableReplicationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableReplicationResponse
     */
    public DisableReplicationResponse disableReplicationWithOptions(DisableReplicationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableReplication"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableReplicationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Stop replication.</p>
     * 
     * @param request DisableReplicationRequest
     * @return DisableReplicationResponse
     */
    public DisableReplicationResponse disableReplication(DisableReplicationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.disableReplicationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Starts replication.</p>
     * 
     * @param request EnableReplicationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableReplicationResponse
     */
    public EnableReplicationResponse enableReplicationWithOptions(EnableReplicationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.crashConsistentPointPolicy)) {
            query.put("CrashConsistentPointPolicy", request.crashConsistentPointPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryNetwork)) {
            query.put("RecoveryNetwork", request.recoveryNetwork);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationNetwork)) {
            query.put("ReplicationNetwork", request.replicationNetwork);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationUseEssd)) {
            query.put("ReplicationUseEssd", request.replicationUseEssd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationUseSsd)) {
            query.put("ReplicationUseSsd", request.replicationUseSsd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableReplication"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableReplicationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Starts replication.</p>
     * 
     * @param request EnableReplicationRequest
     * @return EnableReplicationResponse
     */
    public EnableReplicationResponse enableReplication(EnableReplicationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.enableReplicationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Failback.</p>
     * 
     * @param request FailbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return FailbackResponse
     */
    public FailbackResponse failbackWithOptions(FailbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.recoveryCpu)) {
            query.put("RecoveryCpu", request.recoveryCpu);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryInfrastructureId)) {
            query.put("RecoveryInfrastructureId", request.recoveryInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryInstanceName)) {
            query.put("RecoveryInstanceName", request.recoveryInstanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryInstanceType)) {
            query.put("RecoveryInstanceType", request.recoveryInstanceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryIpAddress)) {
            query.put("RecoveryIpAddress", request.recoveryIpAddress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryMemory)) {
            query.put("RecoveryMemory", request.recoveryMemory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryNetwork)) {
            query.put("RecoveryNetwork", request.recoveryNetwork);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPointId)) {
            query.put("RecoveryPointId", request.recoveryPointId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPostScriptContent)) {
            query.put("RecoveryPostScriptContent", request.recoveryPostScriptContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPostScriptType)) {
            query.put("RecoveryPostScriptType", request.recoveryPostScriptType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryReserveIp)) {
            query.put("RecoveryReserveIp", request.recoveryReserveIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryUseDhcp)) {
            query.put("RecoveryUseDhcp", request.recoveryUseDhcp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "Failback"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FailbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Failback.</p>
     * 
     * @param request FailbackRequest
     * @return FailbackResponse
     */
    public FailbackResponse failback(FailbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.failbackWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a forced failover.</p>
     * 
     * @param request ForcedFailoverRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ForcedFailoverResponse
     */
    public ForcedFailoverResponse forcedFailoverWithOptions(ForcedFailoverRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.eipAddressId)) {
            query.put("EipAddressId", request.eipAddressId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryCpu)) {
            query.put("RecoveryCpu", request.recoveryCpu);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryEssdPerformanceLevel)) {
            query.put("RecoveryEssdPerformanceLevel", request.recoveryEssdPerformanceLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryInstanceName)) {
            query.put("RecoveryInstanceName", request.recoveryInstanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryInstanceType)) {
            query.put("RecoveryInstanceType", request.recoveryInstanceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryIpAddress)) {
            query.put("RecoveryIpAddress", request.recoveryIpAddress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryMemory)) {
            query.put("RecoveryMemory", request.recoveryMemory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryNetwork)) {
            query.put("RecoveryNetwork", request.recoveryNetwork);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPointId)) {
            query.put("RecoveryPointId", request.recoveryPointId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPointTime)) {
            query.put("RecoveryPointTime", request.recoveryPointTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPostScriptContent)) {
            query.put("RecoveryPostScriptContent", request.recoveryPostScriptContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPostScriptType)) {
            query.put("RecoveryPostScriptType", request.recoveryPostScriptType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryReserveIp)) {
            query.put("RecoveryReserveIp", request.recoveryReserveIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryUseDhcp)) {
            query.put("RecoveryUseDhcp", request.recoveryUseDhcp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryUseEssd)) {
            query.put("RecoveryUseEssd", request.recoveryUseEssd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryUseSsd)) {
            query.put("RecoveryUseSsd", request.recoveryUseSsd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ForcedFailover"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ForcedFailoverResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a forced failover.</p>
     * 
     * @param request ForcedFailoverRequest
     * @return ForcedFailoverResponse
     */
    public ForcedFailoverResponse forcedFailover(ForcedFailoverRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.forcedFailoverWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Add servers to protection.</p>
     * 
     * @param request RegisterServersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RegisterServersResponse
     */
    public RegisterServersResponse registerServersWithOptions(RegisterServersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentPort)) {
            query.put("AgentPort", request.agentPort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverInstancesInfo)) {
            query.put("ServerInstancesInfo", request.serverInstancesInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            query.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RegisterServers"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RegisterServersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Add servers to protection.</p>
     * 
     * @param request RegisterServersRequest
     * @return RegisterServersResponse
     */
    public RegisterServersResponse registerServers(RegisterServersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.registerServersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes protected instances from a protection group.</p>
     * 
     * @param request RemoveProtectionEntitiesFromGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveProtectionEntitiesFromGroupResponse
     */
    public RemoveProtectionEntitiesFromGroupResponse removeProtectionEntitiesFromGroupWithOptions(RemoveProtectionEntitiesFromGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deletionProtection)) {
            body.put("DeletionProtection", request.deletionProtection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.entityIds)) {
            body.put("EntityIds", request.entityIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveProtectionEntitiesFromGroup"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveProtectionEntitiesFromGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes protected instances from a protection group.</p>
     * 
     * @param request RemoveProtectionEntitiesFromGroupRequest
     * @return RemoveProtectionEntitiesFromGroupResponse
     */
    public RemoveProtectionEntitiesFromGroupResponse removeProtectionEntitiesFromGroup(RemoveProtectionEntitiesFromGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeProtectionEntitiesFromGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Stops reverse replication.</p>
     * 
     * @param request ReversedDisableReplicationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ReversedDisableReplicationResponse
     */
    public ReversedDisableReplicationResponse reversedDisableReplicationWithOptions(ReversedDisableReplicationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ReversedDisableReplication"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ReversedDisableReplicationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Stops reverse replication.</p>
     * 
     * @param request ReversedDisableReplicationRequest
     * @return ReversedDisableReplicationResponse
     */
    public ReversedDisableReplicationResponse reversedDisableReplication(ReversedDisableReplicationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.reversedDisableReplicationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Start reverse replication.</p>
     * 
     * @param request ReversedEnableReplicationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ReversedEnableReplicationResponse
     */
    public ReversedEnableReplicationResponse reversedEnableReplicationWithOptions(ReversedEnableReplicationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appConsistentPointPolicy)) {
            query.put("AppConsistentPointPolicy", request.appConsistentPointPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.crashConsistentPointPolicy)) {
            query.put("CrashConsistentPointPolicy", request.crashConsistentPointPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryNetwork)) {
            query.put("RecoveryNetwork", request.recoveryNetwork);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationComputeResource)) {
            query.put("ReplicationComputeResource", request.replicationComputeResource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationDatastore)) {
            query.put("ReplicationDatastore", request.replicationDatastore);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationDns)) {
            query.put("ReplicationDns", request.replicationDns);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationGateway)) {
            query.put("ReplicationGateway", request.replicationGateway);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationInfrastructureId)) {
            query.put("ReplicationInfrastructureId", request.replicationInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationIpAddress)) {
            query.put("ReplicationIpAddress", request.replicationIpAddress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationLocation)) {
            query.put("ReplicationLocation", request.replicationLocation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationNetMask)) {
            query.put("ReplicationNetMask", request.replicationNetMask);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationNetwork)) {
            query.put("ReplicationNetwork", request.replicationNetwork);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationUseDhcp)) {
            query.put("ReplicationUseDhcp", request.replicationUseDhcp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicationUseOriginalInstance)) {
            query.put("ReplicationUseOriginalInstance", request.replicationUseOriginalInstance);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shadowInstanceType)) {
            query.put("ShadowInstanceType", request.shadowInstanceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ReversedEnableReplication"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ReversedEnableReplicationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Start reverse replication.</p>
     * 
     * @param request ReversedEnableReplicationRequest
     * @return ReversedEnableReplicationResponse
     */
    public ReversedEnableReplicationResponse reversedEnableReplication(ReversedEnableReplicationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.reversedEnableReplicationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Reverse-registers a protected instance. This operation registers a protected instance that has completed a failover from the destination site back to the source site to prepare for reverse replication and failback.</p>
     * 
     * @param request ReversedRegisterServerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ReversedRegisterServerResponse
     */
    public ReversedRegisterServerResponse reversedRegisterServerWithOptions(ReversedRegisterServerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentVersion)) {
            query.put("AgentVersion", request.agentVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bootMode)) {
            query.put("BootMode", request.bootMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cpu)) {
            query.put("Cpu", request.cpu);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.disks)) {
            query.put("Disks", request.disks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hostname)) {
            query.put("Hostname", request.hostname);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ipAddress)) {
            query.put("IpAddress", request.ipAddress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memory)) {
            query.put("Memory", request.memory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.osDetail)) {
            query.put("OsDetail", request.osDetail);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.osType)) {
            query.put("OsType", request.osType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userUid)) {
            query.put("UserUid", request.userUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.volumes)) {
            query.put("Volumes", request.volumes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ReversedRegisterServer"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ReversedRegisterServerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Reverse-registers a protected instance. This operation registers a protected instance that has completed a failover from the destination site back to the source site to prepare for reverse replication and failback.</p>
     * 
     * @param request ReversedRegisterServerRequest
     * @return ReversedRegisterServerResponse
     */
    public ReversedRegisterServerResponse reversedRegisterServer(ReversedRegisterServerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.reversedRegisterServerWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Cleans up the disaster recovery drills environment.</p>
     * 
     * @param request TestCleanupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TestCleanupResponse
     */
    public TestCleanupResponse testCleanupWithOptions(TestCleanupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TestCleanup"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TestCleanupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Cleans up the disaster recovery drills environment.</p>
     * 
     * @param request TestCleanupRequest
     * @return TestCleanupResponse
     */
    public TestCleanupResponse testCleanup(TestCleanupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.testCleanupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a disaster recovery drill.</p>
     * 
     * @param request TestFailoverRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TestFailoverResponse
     */
    public TestFailoverResponse testFailoverWithOptions(TestFailoverRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.eipAddressId)) {
            query.put("EipAddressId", request.eipAddressId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryCpu)) {
            query.put("RecoveryCpu", request.recoveryCpu);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryEssdPerformanceLevel)) {
            query.put("RecoveryEssdPerformanceLevel", request.recoveryEssdPerformanceLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryInstanceName)) {
            query.put("RecoveryInstanceName", request.recoveryInstanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryInstanceType)) {
            query.put("RecoveryInstanceType", request.recoveryInstanceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryIpAddress)) {
            query.put("RecoveryIpAddress", request.recoveryIpAddress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryMemory)) {
            query.put("RecoveryMemory", request.recoveryMemory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryNetwork)) {
            query.put("RecoveryNetwork", request.recoveryNetwork);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPointId)) {
            query.put("RecoveryPointId", request.recoveryPointId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPointTime)) {
            query.put("RecoveryPointTime", request.recoveryPointTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPostScriptContent)) {
            query.put("RecoveryPostScriptContent", request.recoveryPostScriptContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPostScriptType)) {
            query.put("RecoveryPostScriptType", request.recoveryPostScriptType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryReserveIp)) {
            query.put("RecoveryReserveIp", request.recoveryReserveIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryUseDhcp)) {
            query.put("RecoveryUseDhcp", request.recoveryUseDhcp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryUseEssd)) {
            query.put("RecoveryUseEssd", request.recoveryUseEssd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryUseSsd)) {
            query.put("RecoveryUseSsd", request.recoveryUseSsd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TestFailover"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TestFailoverResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a disaster recovery drill.</p>
     * 
     * @param request TestFailoverRequest
     * @return TestFailoverResponse
     */
    public TestFailoverResponse testFailover(TestFailoverRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.testFailoverWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Reverse register the instance that completed failover. This operation registers the instance from the destination site back to the source site to prepare the system for reverse replication and failback.</p>
     * 
     * @param request TriggerReversedRegisterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TriggerReversedRegisterResponse
     */
    public TriggerReversedRegisterResponse triggerReversedRegisterWithOptions(TriggerReversedRegisterRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TriggerReversedRegister"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TriggerReversedRegisterResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Reverse register the instance that completed failover. This operation registers the instance from the destination site back to the source site to prepare the system for reverse replication and failback.</p>
     * 
     * @param request TriggerReversedRegisterRequest
     * @return TriggerReversedRegisterResponse
     */
    public TriggerReversedRegisterResponse triggerReversedRegister(TriggerReversedRegisterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.triggerReversedRegisterWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes a protected server from the backup service.</p>
     * 
     * @param request UnregisterServerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnregisterServerResponse
     */
    public UnregisterServerResponse unregisterServerWithOptions(UnregisterServerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverId)) {
            query.put("ServerId", request.serverId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnregisterServer"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnregisterServerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes a protected server from the backup service.</p>
     * 
     * @param request UnregisterServerRequest
     * @return UnregisterServerResponse
     */
    public UnregisterServerResponse unregisterServer(UnregisterServerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.unregisterServerWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the site pair information.</p>
     * 
     * @param request UpdateDrSitePairRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDrSitePairResponse
     */
    public UpdateDrSitePairResponse updateDrSitePairWithOptions(UpdateDrSitePairRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.primarySiteName)) {
            body.put("PrimarySiteName", request.primarySiteName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySiteName)) {
            body.put("SecondarySiteName", request.secondarySiteName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDrSitePair"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDrSitePairResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the site pair information.</p>
     * 
     * @param request UpdateDrSitePairRequest
     * @return UpdateDrSitePairResponse
     */
    public UpdateDrSitePairResponse updateDrSitePair(UpdateDrSitePairRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateDrSitePairWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a network mapping.</p>
     * 
     * @param request UpdateNetworkMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateNetworkMappingResponse
     */
    public UpdateNetworkMappingResponse updateNetworkMappingWithOptions(UpdateNetworkMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.drInfrastructureId)) {
            body.put("DrInfrastructureId", request.drInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.networkMappingId)) {
            body.put("NetworkMappingId", request.networkMappingId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primaryNetworkId)) {
            body.put("PrimaryNetworkId", request.primaryNetworkId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productInfrastructureId)) {
            body.put("ProductInfrastructureId", request.productInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondaryNetworkId)) {
            body.put("SecondaryNetworkId", request.secondaryNetworkId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.siteScopeType)) {
            body.put("SiteScopeType", request.siteScopeType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateNetworkMapping"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateNetworkMappingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a network mapping.</p>
     * 
     * @param request UpdateNetworkMappingRequest
     * @return UpdateNetworkMappingResponse
     */
    public UpdateNetworkMappingResponse updateNetworkMapping(UpdateNetworkMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateNetworkMappingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the information of a protection group.</p>
     * 
     * @param request UpdateProtectionGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateProtectionGroupResponse
     */
    public UpdateProtectionGroupResponse updateProtectionGroupWithOptions(UpdateProtectionGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.drStorageSetId)) {
            body.put("DrStorageSetId", request.drStorageSetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productStorageSetId)) {
            body.put("ProductStorageSetId", request.productStorageSetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replicaBandwidth)) {
            body.put("ReplicaBandwidth", request.replicaBandwidth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rpo)) {
            body.put("Rpo", request.rpo);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProtectionGroup"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateProtectionGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the information of a protection group.</p>
     * 
     * @param request UpdateProtectionGroupRequest
     * @return UpdateProtectionGroupResponse
     */
    public UpdateProtectionGroupResponse updateProtectionGroup(UpdateProtectionGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateProtectionGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the content of a recovery plan.</p>
     * 
     * @param request UpdateRecoveryPlanRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateRecoveryPlanResponse
     */
    public UpdateRecoveryPlanResponse updateRecoveryPlanWithOptions(UpdateRecoveryPlanRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            query.put("Content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recoveryPlanId)) {
            query.put("RecoveryPlanId", request.recoveryPlanId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateRecoveryPlan"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateRecoveryPlanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the content of a recovery plan.</p>
     * 
     * @param request UpdateRecoveryPlanRequest
     * @return UpdateRecoveryPlanResponse
     */
    public UpdateRecoveryPlanResponse updateRecoveryPlan(UpdateRecoveryPlanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateRecoveryPlanWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the security group mapping.</p>
     * 
     * @param request UpdateSecurityGroupMappingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSecurityGroupMappingResponse
     */
    public UpdateSecurityGroupMappingResponse updateSecurityGroupMappingWithOptions(UpdateSecurityGroupMappingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoCreateSecurityGroup)) {
            body.put("AutoCreateSecurityGroup", request.autoCreateSecurityGroup);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.autoSyncRule)) {
            body.put("AutoSyncRule", request.autoSyncRule);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createSecurityGroupName)) {
            body.put("CreateSecurityGroupName", request.createSecurityGroupName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.drInfrastructureId)) {
            body.put("DrInfrastructureId", request.drInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primarySecurityGroupId)) {
            body.put("PrimarySecurityGroupId", request.primarySecurityGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productInfrastructureId)) {
            body.put("ProductInfrastructureId", request.productInfrastructureId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondarySecurityGroupId)) {
            body.put("SecondarySecurityGroupId", request.secondarySecurityGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityGroupMappingId)) {
            body.put("SecurityGroupMappingId", request.securityGroupMappingId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sitePairId)) {
            body.put("SitePairId", request.sitePairId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.siteScopeType)) {
            body.put("SiteScopeType", request.siteScopeType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSecurityGroupMapping"),
            new TeaPair("version", "2017-09-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSecurityGroupMappingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the security group mapping.</p>
     * 
     * @param request UpdateSecurityGroupMappingRequest
     * @return UpdateSecurityGroupMappingResponse
     */
    public UpdateSecurityGroupMappingResponse updateSecurityGroupMapping(UpdateSecurityGroupMappingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateSecurityGroupMappingWithOptions(request, runtime);
    }
}
