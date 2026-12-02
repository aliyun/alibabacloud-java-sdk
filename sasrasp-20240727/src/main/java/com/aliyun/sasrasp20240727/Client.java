// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727;

import com.aliyun.tea.*;
import com.aliyun.sasrasp20240727.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "SasRasp";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("sasrasp", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Queries the attack prevention counters.</p>
     * 
     * @param request DescribeAttackProtectionCountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeAttackProtectionCountResponse
     */
    public DescribeAttackProtectionCountResponse describeAttackProtectionCountWithOptions(DescribeAttackProtectionCountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTimestamp)) {
            query.put("EndTimestamp", request.endTimestamp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTimestamp)) {
            query.put("StartTimestamp", request.startTimestamp);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeAttackProtectionCount"),
            new TeaPair("version", "2024-07-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeAttackProtectionCountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the attack prevention counters.</p>
     * 
     * @param request DescribeAttackProtectionCountRequest
     * @return DescribeAttackProtectionCountResponse
     */
    public DescribeAttackProtectionCountResponse describeAttackProtectionCount(DescribeAttackProtectionCountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeAttackProtectionCountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of attack information on the attack alert page.</p>
     * 
     * @param request DescribeAttacksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeAttacksResponse
     */
    public DescribeAttacksResponse describeAttacksWithOptions(DescribeAttacksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.applicationId)) {
            query.put("ApplicationId", request.applicationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attackHostId)) {
            query.put("AttackHostId", request.attackHostId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attackType)) {
            query.put("AttackType", request.attackType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attackUrl)) {
            query.put("AttackUrl", request.attackUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTimestamp)) {
            query.put("EndTimestamp", request.endTimestamp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.handleStatus)) {
            query.put("HandleStatus", request.handleStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.handlerType)) {
            query.put("HandlerType", request.handlerType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hostname)) {
            query.put("Hostname", request.hostname);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ip)) {
            query.put("Ip", request.ip);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pid)) {
            query.put("Pid", request.pid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.raspType)) {
            query.put("RaspType", request.raspType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("Region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remote)) {
            query.put("Remote", request.remote);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.severity)) {
            query.put("Severity", request.severity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTimestamp)) {
            query.put("StartTimestamp", request.startTimestamp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.unionId)) {
            query.put("UnionId", request.unionId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            body.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeAttacks"),
            new TeaPair("version", "2024-07-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeAttacksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of attack information on the attack alert page.</p>
     * 
     * @param request DescribeAttacksRequest
     * @return DescribeAttacksResponse
     */
    public DescribeAttacksResponse describeAttacks(DescribeAttacksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeAttacksWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the Runtime Application Self-Protection (RASP) accessed state of pods in a Serverless App Engine (SAE) application based on a list of pod IDs.</p>
     * 
     * @param request DescribeSaeMsgByPodListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSaeMsgByPodListResponse
     */
    public DescribeSaeMsgByPodListResponse describeSaeMsgByPodListWithOptions(DescribeSaeMsgByPodListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.podIdList)) {
            query.put("PodIdList", request.podIdList);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            body.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSaeMsgByPodList"),
            new TeaPair("version", "2024-07-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSaeMsgByPodListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the Runtime Application Self-Protection (RASP) accessed state of pods in a Serverless App Engine (SAE) application based on a list of pod IDs.</p>
     * 
     * @param request DescribeSaeMsgByPodListRequest
     * @return DescribeSaeMsgByPodListResponse
     */
    public DescribeSaeMsgByPodListResponse describeSaeMsgByPodList(DescribeSaeMsgByPodListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSaeMsgByPodListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the application group information of SAS RASP.</p>
     * 
     * @param request DescribeSasApplicationsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSasApplicationsResponse
     */
    public DescribeSasApplicationsResponse describeSasApplicationsWithOptions(DescribeSasApplicationsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.applicationName)) {
            query.put("ApplicationName", request.applicationName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.excludeHasIpTask)) {
            query.put("ExcludeHasIpTask", request.excludeHasIpTask);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protectionMode)) {
            query.put("ProtectionMode", request.protectionMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protectionSwitch)) {
            query.put("ProtectionSwitch", request.protectionSwitch);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.raspType)) {
            query.put("RaspType", request.raspType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortField)) {
            query.put("SortField", request.sortField);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            query.put("SortOrder", request.sortOrder);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSasApplications"),
            new TeaPair("version", "2024-07-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSasApplicationsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the application group information of SAS RASP.</p>
     * 
     * @param request DescribeSasApplicationsRequest
     * @return DescribeSasApplicationsResponse
     */
    public DescribeSasApplicationsResponse describeSasApplications(DescribeSasApplicationsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSasApplicationsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the RASP probe onboarding records of a specified application by using paging.</p>
     * 
     * @param request DescribeSasAttachRecordsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSasAttachRecordsResponse
     */
    public DescribeSasAttachRecordsResponse describeSasAttachRecordsWithOptions(DescribeSasAttachRecordsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.applicationId)) {
            query.put("ApplicationId", request.applicationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachRegionId)) {
            query.put("AttachRegionId", request.attachRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachState)) {
            query.put("AttachState", request.attachState);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachSwitch)) {
            query.put("AttachSwitch", request.attachSwitch);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ecsUuID)) {
            query.put("EcsUuID", request.ecsUuID);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hostIdList)) {
            query.put("HostIdList", request.hostIdList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.installState)) {
            query.put("InstallState", request.installState);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceName)) {
            query.put("InstanceName", request.instanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.internetIp)) {
            query.put("InternetIp", request.internetIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.intranetIp)) {
            query.put("IntranetIp", request.intranetIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.saeAppId)) {
            query.put("SaeAppId", request.saeAppId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vendorName)) {
            query.put("VendorName", request.vendorName);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            body.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSasAttachRecords"),
            new TeaPair("version", "2024-07-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSasAttachRecordsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the RASP probe onboarding records of a specified application by using paging.</p>
     * 
     * @param request DescribeSasAttachRecordsRequest
     * @return DescribeSasAttachRecordsResponse
     */
    public DescribeSasAttachRecordsResponse describeSasAttachRecords(DescribeSasAttachRecordsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSasAttachRecordsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the Runtime Application Self-Protection (RASP) onboarding details of a specified ECS asset by using paging.</p>
     * 
     * @param request DescribeSasEcsAttachMsgRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSasEcsAttachMsgResponse
     */
    public DescribeSasEcsAttachMsgResponse describeSasEcsAttachMsgWithOptions(DescribeSasEcsAttachMsgRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ecsUuID)) {
            query.put("EcsUuID", request.ecsUuID);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            body.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSasEcsAttachMsg"),
            new TeaPair("version", "2024-07-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSasEcsAttachMsgResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the Runtime Application Self-Protection (RASP) onboarding details of a specified ECS asset by using paging.</p>
     * 
     * @param request DescribeSasEcsAttachMsgRequest
     * @return DescribeSasEcsAttachMsgResponse
     */
    public DescribeSasEcsAttachMsgResponse describeSasEcsAttachMsg(DescribeSasEcsAttachMsgRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSasEcsAttachMsgWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve application protection instances and their associated applications, hosts, and RASP agents.</p>
     * 
     * @param request DescribeSasInstancesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSasInstancesResponse
     */
    public DescribeSasInstancesResponse describeSasInstancesWithOptions(DescribeSasInstancesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accessMethod)) {
            query.put("AccessMethod", request.accessMethod);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentVersion)) {
            query.put("AgentVersion", request.agentVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.applicationId)) {
            query.put("ApplicationId", request.applicationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.circuitSwitch)) {
            query.put("CircuitSwitch", request.circuitSwitch);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hostIdList)) {
            query.put("HostIdList", request.hostIdList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hostName)) {
            query.put("HostName", request.hostName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hostname)) {
            query.put("Hostname", request.hostname);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ip)) {
            query.put("Ip", request.ip);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.raspType)) {
            query.put("RaspType", request.raspType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.saleValidity)) {
            query.put("SaleValidity", request.saleValidity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.state)) {
            query.put("State", request.state);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSasInstances"),
            new TeaPair("version", "2024-07-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSasInstancesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve application protection instances and their associated applications, hosts, and RASP agents.</p>
     * 
     * @param request DescribeSasInstancesRequest
     * @return DescribeSasInstancesResponse
     */
    public DescribeSasInstancesResponse describeSasInstances(DescribeSasInstancesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSasInstancesWithOptions(request, runtime);
    }
}
