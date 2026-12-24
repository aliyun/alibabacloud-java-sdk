// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420;

import com.aliyun.tea.*;
import com.aliyun.wyota20210420.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "wyota";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("wyota", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>添加终端</p>
     * 
     * @param request AddTerminalRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddTerminalResponse
     */
    public AddTerminalResponse addTerminalWithOptions(AddTerminalRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alias)) {
            body.put("Alias", request.alias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientType)) {
            body.put("ClientType", request.clientType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serialNumber)) {
            body.put("SerialNumber", request.serialNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.terminalGroupId)) {
            body.put("TerminalGroupId", request.terminalGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            body.put("Uuid", request.uuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddTerminal"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddTerminalResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>添加终端</p>
     * 
     * @param request AddTerminalRequest
     * @return AddTerminalResponse
     */
    public AddTerminalResponse addTerminal(AddTerminalRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addTerminalWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>添加终端</p>
     * 
     * @param request AddTerminalsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddTerminalsResponse
     */
    public AddTerminalsResponse addTerminalsWithOptions(AddTerminalsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addTerminalParams)) {
            bodyFlat.put("AddTerminalParams", request.addTerminalParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddTerminals"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddTerminalsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>添加终端</p>
     * 
     * @param request AddTerminalsRequest
     * @return AddTerminalsResponse
     */
    public AddTerminalsResponse addTerminals(AddTerminalsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addTerminalsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades a terminal group automatically and specifies whether to wake up terminals by using the Wuying gateway.</p>
     * 
     * @param request AutoUpgradeInOneGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AutoUpgradeInOneGroupResponse
     */
    public AutoUpgradeInOneGroupResponse autoUpgradeInOneGroupWithOptions(AutoUpgradeInOneGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.terminalGroupId)) {
            body.put("TerminalGroupId", request.terminalGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.wakeUpByAgw)) {
            body.put("WakeUpByAgw", request.wakeUpByAgw);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AutoUpgradeInOneGroup"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AutoUpgradeInOneGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades a terminal group automatically and specifies whether to wake up terminals by using the Wuying gateway.</p>
     * 
     * @param request AutoUpgradeInOneGroupRequest
     * @return AutoUpgradeInOneGroupResponse
     */
    public AutoUpgradeInOneGroupResponse autoUpgradeInOneGroup(AutoUpgradeInOneGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.autoUpgradeInOneGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds the specified resource groups to a virtual circuit in batches.</p>
     * 
     * @param request BatchAddRgToSdnRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchAddRgToSdnResponse
     */
    public BatchAddRgToSdnResponse batchAddRgToSdnWithOptions(BatchAddRgToSdnRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteId)) {
            body.put("OfficeSiteId", request.officeSiteId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteRegion)) {
            body.put("OfficeSiteRegion", request.officeSiteRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupIdJsonList)) {
            body.put("ResourceGroupIdJsonList", request.resourceGroupIdJsonList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupNameJsonList)) {
            body.put("ResourceGroupNameJsonList", request.resourceGroupNameJsonList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchAddRgToSdn"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchAddRgToSdnResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds the specified resource groups to a virtual circuit in batches.</p>
     * 
     * @param request BatchAddRgToSdnRequest
     * @return BatchAddRgToSdnResponse
     */
    public BatchAddRgToSdnResponse batchAddRgToSdn(BatchAddRgToSdnRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchAddRgToSdnWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Unbinds restricted logon devices in batches.</p>
     * 
     * @param request BatchUnbindDevicesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchUnbindDevicesResponse
     */
    public BatchUnbindDevicesResponse batchUnbindDevicesWithOptions(BatchUnbindDevicesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.batchUnbindDevicesParams)) {
            bodyFlat.put("BatchUnbindDevicesParams", request.batchUnbindDevicesParams);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchUnbindDevices"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchUnbindDevicesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Unbinds restricted logon devices in batches.</p>
     * 
     * @param request BatchUnbindDevicesRequest
     * @return BatchUnbindDevicesResponse
     */
    public BatchUnbindDevicesResponse batchUnbindDevices(BatchUnbindDevicesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchUnbindDevicesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Binds a user for passwordless logon.</p>
     * 
     * @param request BindAccountLessLoginUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BindAccountLessLoginUserResponse
     */
    public BindAccountLessLoginUserResponse bindAccountLessLoginUserWithOptions(BindAccountLessLoginUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endUserId)) {
            body.put("EndUserId", request.endUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serialNumber)) {
            body.put("SerialNumber", request.serialNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            body.put("Uuid", request.uuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BindAccountLessLoginUser"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BindAccountLessLoginUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Binds a user for passwordless logon.</p>
     * 
     * @param request BindAccountLessLoginUserRequest
     * @return BindAccountLessLoginUserResponse
     */
    public BindAccountLessLoginUserResponse bindAccountLessLoginUser(BindAccountLessLoginUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.bindAccountLessLoginUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>绑定免账号登录用户</p>
     * 
     * @param request BindPasswordFreeLoginUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BindPasswordFreeLoginUserResponse
     */
    public BindPasswordFreeLoginUserResponse bindPasswordFreeLoginUserWithOptions(BindPasswordFreeLoginUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endUserId)) {
            body.put("EndUserId", request.endUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serialNumber)) {
            body.put("SerialNumber", request.serialNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            body.put("Uuid", request.uuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BindPasswordFreeLoginUser"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BindPasswordFreeLoginUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>绑定免账号登录用户</p>
     * 
     * @param request BindPasswordFreeLoginUserRequest
     * @return BindPasswordFreeLoginUserResponse
     */
    public BindPasswordFreeLoginUserResponse bindPasswordFreeLoginUser(BindPasswordFreeLoginUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.bindPasswordFreeLoginUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Checks the binding status of a CNAME domain name.</p>
     * 
     * @param request CheckCustomDomainCnameBindRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckCustomDomainCnameBindResponse
     */
    public CheckCustomDomainCnameBindResponse checkCustomDomainCnameBindWithOptions(CheckCustomDomainCnameBindRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customDomain)) {
            body.put("CustomDomain", request.customDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckCustomDomainCnameBind"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckCustomDomainCnameBindResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Checks the binding status of a CNAME domain name.</p>
     * 
     * @param request CheckCustomDomainCnameBindRequest
     * @return CheckCustomDomainCnameBindResponse
     */
    public CheckCustomDomainCnameBindResponse checkCustomDomainCnameBind(CheckCustomDomainCnameBindRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkCustomDomainCnameBindWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Checks the effective scope of SDN for a specified workspace.</p>
     * 
     * @param request CheckSdnInEffectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckSdnInEffectResponse
     */
    public CheckSdnInEffectResponse checkSdnInEffectWithOptions(CheckSdnInEffectRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteId)) {
            body.put("OfficeSiteId", request.officeSiteId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteRegion)) {
            body.put("OfficeSiteRegion", request.officeSiteRegion);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckSdnInEffect"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckSdnInEffectResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Checks the effective scope of SDN for a specified workspace.</p>
     * 
     * @param request CheckSdnInEffectRequest
     * @return CheckSdnInEffectResponse
     */
    public CheckSdnInEffectResponse checkSdnInEffect(CheckSdnInEffectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkSdnInEffectWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the custom domain name enablement status for the current tenant.</p>
     * 
     * @param request CheckTenantCustomDomainRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckTenantCustomDomainResponse
     */
    public CheckTenantCustomDomainResponse checkTenantCustomDomainWithOptions(CheckTenantCustomDomainRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckTenantCustomDomain"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckTenantCustomDomainResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the custom domain name enablement status for the current tenant.</p>
     * 
     * @param request CheckTenantCustomDomainRequest
     * @return CheckTenantCustomDomainResponse
     */
    public CheckTenantCustomDomainResponse checkTenantCustomDomain(CheckTenantCustomDomainRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkTenantCustomDomainWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Closes a feedback record by issue ID and specifies the reason for closing.</p>
     * 
     * @param request CloseFeedbackIssueRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CloseFeedbackIssueResponse
     */
    public CloseFeedbackIssueResponse closeFeedbackIssueWithOptions(CloseFeedbackIssueRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.closeReason)) {
            body.put("CloseReason", request.closeReason);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.issueId)) {
            body.put("IssueId", request.issueId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CloseFeedbackIssue"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CloseFeedbackIssueResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Closes a feedback record by issue ID and specifies the reason for closing.</p>
     * 
     * @param request CloseFeedbackIssueRequest
     * @return CloseFeedbackIssueResponse
     */
    public CloseFeedbackIssueResponse closeFeedbackIssue(CloseFeedbackIssueRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.closeFeedbackIssueWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <ul>
     * <li>Call this operation over HTTPS POST. Sign the request by using an AccessKey pair or STS credentials, and grant the ecd:CreateUserInvitationCode permission. You can only create management codes for users and terminal groups that belong to the Alibaba Cloud account of the caller identity.</li>
     * <li>You must specify either EndUserIds or the single-user compatible parameter EndUserId. Batch requests support 1 to 100 users. An independent eight-digit management code is generated for each user. Empty items or duplicate users are not supported.</li>
     * <li>Users in a single request share the same TerminalGroupId and ValidityMinutes. Repeated calls can create multiple different management codes for the same user.</li>
     * <li>Both the users and the group must already exist and belong to the current account. The group must not be deleted. After parameter and user validation passes, the entire batch is written. The system does not create codes user by user or return partial results.</li>
     * <li>A management code is a terminal redemption credential. Provide it to the corresponding user only through trusted channels and avoid logging the complete code in public logs.</li>
     * <li>The Data field in the response is always an array, even if only one code is created. Creating a code does not mean that the terminal has completed management. A UUID and binding time are generated only after the device uses the code to complete management.</li>
     * <li>Status indicates only the usage status: ACTIVE means unused, and USED means used. To check whether a code has expired, refer to the Expired field returned by the server. The EXPIRED status is not used.</li>
     * <li>This operation does not have a ClientToken parameter for business idempotence. Resending a creation request may generate a new management code. If you encounter uncertain results such as timeouts, check whether the code has been created before retrying unconditionally.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates dedicated terminal management invitation codes for one or more users under the current Alibaba Cloud account, generates an eight-digit code for each user, and uniformly specifies the terminal group and validity period.</p>
     * 
     * @param request CreateUserInvitationCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateUserInvitationCodeResponse
     */
    public CreateUserInvitationCodeResponse createUserInvitationCodeWithOptions(CreateUserInvitationCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adDomain)) {
            body.put("AdDomain", request.adDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserId)) {
            body.put("EndUserId", request.endUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserIds)) {
            body.put("EndUserIds", request.endUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.terminalGroupId)) {
            body.put("TerminalGroupId", request.terminalGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userType)) {
            body.put("UserType", request.userType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.validityMinutes)) {
            body.put("ValidityMinutes", request.validityMinutes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateUserInvitationCode"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateUserInvitationCodeResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <ul>
     * <li>Call this operation over HTTPS POST. Sign the request by using an AccessKey pair or STS credentials, and grant the ecd:CreateUserInvitationCode permission. You can only create management codes for users and terminal groups that belong to the Alibaba Cloud account of the caller identity.</li>
     * <li>You must specify either EndUserIds or the single-user compatible parameter EndUserId. Batch requests support 1 to 100 users. An independent eight-digit management code is generated for each user. Empty items or duplicate users are not supported.</li>
     * <li>Users in a single request share the same TerminalGroupId and ValidityMinutes. Repeated calls can create multiple different management codes for the same user.</li>
     * <li>Both the users and the group must already exist and belong to the current account. The group must not be deleted. After parameter and user validation passes, the entire batch is written. The system does not create codes user by user or return partial results.</li>
     * <li>A management code is a terminal redemption credential. Provide it to the corresponding user only through trusted channels and avoid logging the complete code in public logs.</li>
     * <li>The Data field in the response is always an array, even if only one code is created. Creating a code does not mean that the terminal has completed management. A UUID and binding time are generated only after the device uses the code to complete management.</li>
     * <li>Status indicates only the usage status: ACTIVE means unused, and USED means used. To check whether a code has expired, refer to the Expired field returned by the server. The EXPIRED status is not used.</li>
     * <li>This operation does not have a ClientToken parameter for business idempotence. Resending a creation request may generate a new management code. If you encounter uncertain results such as timeouts, check whether the code has been created before retrying unconditionally.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates dedicated terminal management invitation codes for one or more users under the current Alibaba Cloud account, generates an eight-digit code for each user, and uniformly specifies the terminal group and validity period.</p>
     * 
     * @param request CreateUserInvitationCodeRequest
     * @return CreateUserInvitationCodeResponse
     */
    public CreateUserInvitationCodeResponse createUserInvitationCode(CreateUserInvitationCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createUserInvitationCodeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes endpoint devices from management based on their UUIDs.</p>
     * 
     * @param request DeleteClientsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteClientsResponse
     */
    public DeleteClientsResponse deleteClientsWithOptions(DeleteClientsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callerAliUid)) {
            query.put("CallerAliUid", request.callerAliUid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inManage)) {
            body.put("InManage", request.inManage);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uuids)) {
            bodyFlat.put("Uuids", request.uuids);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteClients"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteClientsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes endpoint devices from management based on their UUIDs.</p>
     * 
     * @param request DeleteClientsRequest
     * @return DeleteClientsResponse
     */
    public DeleteClientsResponse deleteClients(DeleteClientsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteClientsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a user agent server.</p>
     * 
     * @param request DeleteCustomProxyServerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCustomProxyServerResponse
     */
    public DeleteCustomProxyServerResponse deleteCustomProxyServerWithOptions(DeleteCustomProxyServerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteId)) {
            body.put("OfficeSiteId", request.officeSiteId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteRegion)) {
            body.put("OfficeSiteRegion", request.officeSiteRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.proxyId)) {
            body.put("ProxyId", request.proxyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCustomProxyServer"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCustomProxyServerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a user agent server.</p>
     * 
     * @param request DeleteCustomProxyServerRequest
     * @return DeleteCustomProxyServerResponse
     */
    public DeleteCustomProxyServerResponse deleteCustomProxyServer(DeleteCustomProxyServerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteCustomProxyServerWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a custom resource.</p>
     * 
     * @param request DeleteCustomResourceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCustomResourceResponse
     */
    public DeleteCustomResourceResponse deleteCustomResourceWithOptions(DeleteCustomResourceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customResourceId)) {
            body.put("CustomResourceId", request.customResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCustomResource"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCustomResourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a custom resource.</p>
     * 
     * @param request DeleteCustomResourceRequest
     * @return DeleteCustomResourceResponse
     */
    public DeleteCustomResourceResponse deleteCustomResource(DeleteCustomResourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteCustomResourceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified environment survey report by report ID.</p>
     * 
     * @param request DeleteEnvTestReportRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEnvTestReportResponse
     */
    public DeleteEnvTestReportResponse deleteEnvTestReportWithOptions(DeleteEnvTestReportRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.testId)) {
            body.put("TestId", request.testId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEnvTestReport"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEnvTestReportResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified environment survey report by report ID.</p>
     * 
     * @param request DeleteEnvTestReportRequest
     * @return DeleteEnvTestReportResponse
     */
    public DeleteEnvTestReportResponse deleteEnvTestReport(DeleteEnvTestReportRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteEnvTestReportWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified desktop client management invitation code.</p>
     * 
     * @param request DeleteInvitationCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteInvitationCodeResponse
     */
    public DeleteInvitationCodeResponse deleteInvitationCodeWithOptions(DeleteInvitationCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.invitationCode)) {
            body.put("InvitationCode", request.invitationCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteInvitationCode"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteInvitationCodeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified desktop client management invitation code.</p>
     * 
     * @param request DeleteInvitationCodeRequest
     * @return DeleteInvitationCodeResponse
     */
    public DeleteInvitationCodeResponse deleteInvitationCode(DeleteInvitationCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteInvitationCodeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified terminal group by terminal group ID.</p>
     * 
     * @param request DeleteTerminalGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteTerminalGroupResponse
     */
    public DeleteTerminalGroupResponse deleteTerminalGroupWithOptions(DeleteTerminalGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.terminalGroupId)) {
            body.put("TerminalGroupId", request.terminalGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteTerminalGroup"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteTerminalGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified terminal group by terminal group ID.</p>
     * 
     * @param request DeleteTerminalGroupRequest
     * @return DeleteTerminalGroupResponse
     */
    public DeleteTerminalGroupResponse deleteTerminalGroup(DeleteTerminalGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteTerminalGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an endpoint policy.</p>
     * 
     * @param request DeleteTerminalPolicyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteTerminalPolicyResponse
     */
    public DeleteTerminalPolicyResponse deleteTerminalPolicyWithOptions(DeleteTerminalPolicyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.terminalPolicyId)) {
            body.put("TerminalPolicyId", request.terminalPolicyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteTerminalPolicy"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteTerminalPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an endpoint policy.</p>
     * 
     * @param request DeleteTerminalPolicyRequest
     * @return DeleteTerminalPolicyResponse
     */
    public DeleteTerminalPolicyResponse deleteTerminalPolicy(DeleteTerminalPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteTerminalPolicyWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information of all managed clients.</p>
     * 
     * @param request DescribeClientsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeClientsResponse
     */
    public DescribeClientsResponse describeClientsWithOptions(DescribeClientsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callerAliUid)) {
            query.put("CallerAliUid", request.callerAliUid);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientType)) {
            body.put("ClientType", request.clientType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customResourceId)) {
            body.put("CustomResourceId", request.customResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customResourceStatus)) {
            body.put("CustomResourceStatus", request.customResourceStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inManage)) {
            body.put("InManage", request.inManage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeSubGroups)) {
            body.put("IncludeSubGroups", request.includeSubGroups);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            body.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.onlineStatus)) {
            body.put("OnlineStatus", request.onlineStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platform)) {
            body.put("Platform", request.platform);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKeyword)) {
            body.put("SearchKeyword", request.searchKeyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.terminalGroupId)) {
            body.put("TerminalGroupId", request.terminalGroupId);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uuids)) {
            bodyFlat.put("Uuids", request.uuids);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withBindUser)) {
            body.put("WithBindUser", request.withBindUser);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeClients"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeClientsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information of all managed clients.</p>
     * 
     * @param request DescribeClientsRequest
     * @return DescribeClientsResponse
     */
    public DescribeClientsResponse describeClients(DescribeClientsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeClientsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Downloads the template for batch importing restricted logon devices.</p>
     * 
     * @param request DownloadBindDevicesTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DownloadBindDevicesTemplateResponse
     */
    public DownloadBindDevicesTemplateResponse downloadBindDevicesTemplateWithOptions(DownloadBindDevicesTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DownloadBindDevicesTemplate"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DownloadBindDevicesTemplateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Downloads the template for batch importing restricted logon devices.</p>
     * 
     * @param request DownloadBindDevicesTemplateRequest
     * @return DownloadBindDevicesTemplateResponse
     */
    public DownloadBindDevicesTemplateResponse downloadBindDevicesTemplate(DownloadBindDevicesTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.downloadBindDevicesTemplateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves custom resource statistics information.</p>
     * 
     * @param request GetCustomResourceStatsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCustomResourceStatsResponse
     */
    public GetCustomResourceStatsResponse getCustomResourceStatsWithOptions(GetCustomResourceStatsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCustomResourceStats"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCustomResourceStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves custom resource statistics information.</p>
     * 
     * @param request GetCustomResourceStatsRequest
     * @return GetCustomResourceStatsResponse
     */
    public GetCustomResourceStatsResponse getCustomResourceStats(GetCustomResourceStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getCustomResourceStatsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the administrators associated with a Linggou Exclusive Edition workspace.</p>
     * 
     * @param request GetOfficeSiteBindAdminRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOfficeSiteBindAdminResponse
     */
    public GetOfficeSiteBindAdminResponse getOfficeSiteBindAdminWithOptions(GetOfficeSiteBindAdminRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteId)) {
            body.put("OfficeSiteId", request.officeSiteId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteRegion)) {
            body.put("OfficeSiteRegion", request.officeSiteRegion);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOfficeSiteBindAdmin"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOfficeSiteBindAdminResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the administrators associated with a Linggou Exclusive Edition workspace.</p>
     * 
     * @param request GetOfficeSiteBindAdminRequest
     * @return GetOfficeSiteBindAdminResponse
     */
    public GetOfficeSiteBindAdminResponse getOfficeSiteBindAdmin(GetOfficeSiteBindAdminRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOfficeSiteBindAdminWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries or creates a gateway binding token.</p>
     * 
     * @param request GetOrCreateAgwBindTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOrCreateAgwBindTokenResponse
     */
    public GetOrCreateAgwBindTokenResponse getOrCreateAgwBindTokenWithOptions(GetOrCreateAgwBindTokenRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.terminalGroupId)) {
            body.put("TerminalGroupId", request.terminalGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOrCreateAgwBindToken"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOrCreateAgwBindTokenResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries or creates a gateway binding token.</p>
     * 
     * @param request GetOrCreateAgwBindTokenRequest
     * @return GetOrCreateAgwBindTokenResponse
     */
    public GetOrCreateAgwBindTokenResponse getOrCreateAgwBindToken(GetOrCreateAgwBindTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOrCreateAgwBindTokenWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the invitation code for desktop client management. In query mode, if only TerminalGroupId is specified, the current invitation code and its expiration status are returned. In creation mode, if TerminalGroupId and an expiration duration (ExpireDays or ExpireMinutes) are specified, a new code is generated and overwrites the existing invitation code.</p>
     * 
     * @param request GetOrCreateInvitationCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOrCreateInvitationCodeResponse
     */
    public GetOrCreateInvitationCodeResponse getOrCreateInvitationCodeWithOptions(GetOrCreateInvitationCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expireDays)) {
            body.put("ExpireDays", request.expireDays);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireMinutes)) {
            body.put("ExpireMinutes", request.expireMinutes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.terminalGroupId)) {
            body.put("TerminalGroupId", request.terminalGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOrCreateInvitationCode"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOrCreateInvitationCodeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the invitation code for desktop client management. In query mode, if only TerminalGroupId is specified, the current invitation code and its expiration status are returned. In creation mode, if TerminalGroupId and an expiration duration (ExpireDays or ExpireMinutes) are specified, a new code is generated and overwrites the existing invitation code.</p>
     * 
     * @param request GetOrCreateInvitationCodeRequest
     * @return GetOrCreateInvitationCodeResponse
     */
    public GetOrCreateInvitationCodeResponse getOrCreateInvitationCode(GetOrCreateInvitationCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOrCreateInvitationCodeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the number of privileges that are pending activation, nearing expiration, or failed to activate.</p>
     * 
     * @param request GetRightsDashboardRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRightsDashboardResponse
     */
    public GetRightsDashboardResponse getRightsDashboardWithOptions(GetRightsDashboardRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRightsDashboard"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRightsDashboardResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the number of privileges that are pending activation, nearing expiration, or failed to activate.</p>
     * 
     * @param request GetRightsDashboardRequest
     * @return GetRightsDashboardResponse
     */
    public GetRightsDashboardResponse getRightsDashboard(GetRightsDashboardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getRightsDashboardWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the number of terminals.</p>
     * 
     * @param request GetTerminalCountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTerminalCountResponse
     */
    public GetTerminalCountResponse getTerminalCountWithOptions(GetTerminalCountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientType)) {
            body.put("ClientType", request.clientType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTerminalCount"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTerminalCountResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the number of terminals.</p>
     * 
     * @param request GetTerminalCountRequest
     * @return GetTerminalCountResponse
     */
    public GetTerminalCountResponse getTerminalCount(GetTerminalCountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getTerminalCountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the password-free logon information of users.</p>
     * 
     * @param request ListBindAccountLessLoginUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListBindAccountLessLoginUserResponse
     */
    public ListBindAccountLessLoginUserResponse listBindAccountLessLoginUserWithOptions(ListBindAccountLessLoginUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientType)) {
            body.put("ClientType", request.clientType);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endUserIds)) {
            bodyFlat.put("EndUserIds", request.endUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListBindAccountLessLoginUser"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListBindAccountLessLoginUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the password-free logon information of users.</p>
     * 
     * @param request ListBindAccountLessLoginUserRequest
     * @return ListBindAccountLessLoginUserResponse
     */
    public ListBindAccountLessLoginUserResponse listBindAccountLessLoginUser(ListBindAccountLessLoginUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listBindAccountLessLoginUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the location of the public IP address of a terminal based on the terminal type.</p>
     * 
     * @param request ListIpGeolocationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIpGeolocationResponse
     */
    public ListIpGeolocationResponse listIpGeolocationWithOptions(ListIpGeolocationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientType)) {
            body.put("ClientType", request.clientType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIpGeolocation"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIpGeolocationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the location of the public IP address of a terminal based on the terminal type.</p>
     * 
     * @param request ListIpGeolocationRequest
     * @return ListIpGeolocationResponse
     */
    public ListIpGeolocationResponse listIpGeolocation(ListIpGeolocationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listIpGeolocationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询终端列表</p>
     * 
     * @param request ListTerminalRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTerminalResponse
     */
    public ListTerminalResponse listTerminalWithOptions(ListTerminalRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alias)) {
            body.put("Alias", request.alias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.buildId)) {
            body.put("BuildId", request.buildId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientType)) {
            body.put("ClientType", request.clientType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inManage)) {
            body.put("InManage", request.inManage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ipv4)) {
            body.put("Ipv4", request.ipv4);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.locationInfo)) {
            body.put("LocationInfo", request.locationInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            body.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKeyword)) {
            body.put("SearchKeyword", request.searchKeyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serialNumber)) {
            body.put("SerialNumber", request.serialNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.terminalGroupId)) {
            body.put("TerminalGroupId", request.terminalGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            body.put("Uuid", request.uuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTerminal"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTerminalResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询终端列表</p>
     * 
     * @param request ListTerminalRequest
     * @return ListTerminalResponse
     */
    public ListTerminalResponse listTerminal(ListTerminalRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listTerminalWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list and count of restricted logon clients for users.</p>
     * 
     * @param request ListUserBindInfosRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListUserBindInfosResponse
     */
    public ListUserBindInfosResponse listUserBindInfosWithOptions(ListUserBindInfosRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adDomain)) {
            body.put("AdDomain", request.adDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientType)) {
            body.put("ClientType", request.clientType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.directoryId)) {
            body.put("DirectoryId", request.directoryId);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endUserIds)) {
            bodyFlat.put("EndUserIds", request.endUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userType)) {
            body.put("UserType", request.userType);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListUserBindInfos"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListUserBindInfosResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list and count of restricted logon clients for users.</p>
     * 
     * @param request ListUserBindInfosRequest
     * @return ListUserBindInfosResponse
     */
    public ListUserBindInfosResponse listUserBindInfos(ListUserBindInfosRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listUserBindInfosWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>To verify a management application, pass the InvitationCode returned during creation. A single user can have multiple invitation codes. A Status of USED indicates that the code has been bound, and BindTime is the completion time. When Status is ACTIVE and Uuid has a value, the device has occupied the code, and the binding is still pending confirmation. Only when an exact match record simultaneously meets the conditions of Status being ACTIVE, Expired being true, and Uuid being empty, it indicates that the code has expired and is not occupied by any device. If no record is found or an error occurs during the call, the binding result of the code cannot be determined.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query for user-specific terminal management invitation codes under the current Alibaba Cloud account to check the usage status, validity period, and bound terminals of a specified invitation code.</p>
     * 
     * @param request ListUserInvitationCodesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListUserInvitationCodesResponse
     */
    public ListUserInvitationCodesResponse listUserInvitationCodesWithOptions(ListUserInvitationCodesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adDomain)) {
            body.put("AdDomain", request.adDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserId)) {
            body.put("EndUserId", request.endUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.invitationCode)) {
            body.put("InvitationCode", request.invitationCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            body.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKeyword)) {
            body.put("SearchKeyword", request.searchKeyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.terminalGroupId)) {
            body.put("TerminalGroupId", request.terminalGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userName)) {
            body.put("UserName", request.userName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userType)) {
            body.put("UserType", request.userType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListUserInvitationCodes"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListUserInvitationCodesResponse());
    }

    /**
     * <b>description</b> :
     * <p>To verify a management application, pass the InvitationCode returned during creation. A single user can have multiple invitation codes. A Status of USED indicates that the code has been bound, and BindTime is the completion time. When Status is ACTIVE and Uuid has a value, the device has occupied the code, and the binding is still pending confirmation. Only when an exact match record simultaneously meets the conditions of Status being ACTIVE, Expired being true, and Uuid being empty, it indicates that the code has expired and is not occupied by any device. If no record is found or an error occurs during the call, the binding result of the code cannot be determined.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query for user-specific terminal management invitation codes under the current Alibaba Cloud account to check the usage status, validity period, and bound terminals of a specified invitation code.</p>
     * 
     * @param request ListUserInvitationCodesRequest
     * @return ListUserInvitationCodesResponse
     */
    public ListUserInvitationCodesResponse listUserInvitationCodes(ListUserInvitationCodesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listUserInvitationCodesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the distribution of endpoint versions.</p>
     * 
     * @param request ListVersionDistributionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListVersionDistributionResponse
     */
    public ListVersionDistributionResponse listVersionDistributionWithOptions(ListVersionDistributionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientType)) {
            body.put("ClientType", request.clientType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inManage)) {
            body.put("InManage", request.inManage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            body.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.versionType)) {
            body.put("VersionType", request.versionType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListVersionDistribution"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListVersionDistributionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the distribution of endpoint versions.</p>
     * 
     * @param request ListVersionDistributionRequest
     * @return ListVersionDistributionResponse
     */
    public ListVersionDistributionResponse listVersionDistribution(ListVersionDistributionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listVersionDistributionWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the egress mode of a single P2P desktop.</p>
     * 
     * @param request ModifyP2pDesktopEgressModeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyP2pDesktopEgressModeResponse
     */
    public ModifyP2pDesktopEgressModeResponse modifyP2pDesktopEgressModeWithOptions(ModifyP2pDesktopEgressModeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.desktopId)) {
            body.put("DesktopId", request.desktopId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressMode)) {
            body.put("EgressMode", request.egressMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            body.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyP2pDesktopEgressMode"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyP2pDesktopEgressModeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the egress mode of a single P2P desktop.</p>
     * 
     * @param request ModifyP2pDesktopEgressModeRequest
     * @return ModifyP2pDesktopEgressModeResponse
     */
    public ModifyP2pDesktopEgressModeResponse modifyP2pDesktopEgressMode(ModifyP2pDesktopEgressModeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyP2pDesktopEgressModeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the name of a virtual private line in a specified workspace.</p>
     * 
     * @param request ModifySdnNameRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifySdnNameResponse
     */
    public ModifySdnNameResponse modifySdnNameWithOptions(ModifySdnNameRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteId)) {
            body.put("OfficeSiteId", request.officeSiteId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteRegion)) {
            body.put("OfficeSiteRegion", request.officeSiteRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sdnId)) {
            body.put("SdnId", request.sdnId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifySdnName"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifySdnNameResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the name of a virtual private line in a specified workspace.</p>
     * 
     * @param request ModifySdnNameRequest
     * @return ModifySdnNameResponse
     */
    public ModifySdnNameResponse modifySdnName(ModifySdnNameRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifySdnNameWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>向终端发送运维命令</p>
     * 
     * @param request SendOpsMessageToTerminalsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendOpsMessageToTerminalsResponse
     */
    public SendOpsMessageToTerminalsResponse sendOpsMessageToTerminalsWithOptions(SendOpsMessageToTerminalsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.delay)) {
            query.put("Delay", request.delay);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.msg)) {
            body.put("Msg", request.msg);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.opDomain)) {
            body.put("OpDomain", request.opDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.opsAction)) {
            body.put("OpsAction", request.opsAction);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uuids)) {
            bodyFlat.put("Uuids", request.uuids);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.waitForAck)) {
            body.put("WaitForAck", request.waitForAck);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendOpsMessageToTerminals"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendOpsMessageToTerminalsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>向终端发送运维命令</p>
     * 
     * @param request SendOpsMessageToTerminalsRequest
     * @return SendOpsMessageToTerminalsResponse
     */
    public SendOpsMessageToTerminalsResponse sendOpsMessageToTerminals(SendOpsMessageToTerminalsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendOpsMessageToTerminalsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the location remark.</p>
     * 
     * @param request SetLocationInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetLocationInfoResponse
     */
    public SetLocationInfoResponse setLocationInfoWithOptions(SetLocationInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.locationInfo)) {
            body.put("LocationInfo", request.locationInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serialNumber)) {
            body.put("SerialNumber", request.serialNumber);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetLocationInfo"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetLocationInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the location remark.</p>
     * 
     * @param request SetLocationInfoRequest
     * @return SetLocationInfoResponse
     */
    public SetLocationInfoResponse setLocationInfo(SetLocationInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setLocationInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the office network ID for passwordless logon for a terminal group.</p>
     * 
     * @param request SetLoginConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetLoginConfigResponse
     */
    public SetLoginConfigResponse setLoginConfigWithOptions(SetLoginConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.hideOrgIdPage)) {
            body.put("HideOrgIdPage", request.hideOrgIdPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteId)) {
            body.put("OfficeSiteId", request.officeSiteId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.terminalGroupId)) {
            body.put("TerminalGroupId", request.terminalGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetLoginConfig"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetLoginConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the office network ID for passwordless logon for a terminal group.</p>
     * 
     * @param request SetLoginConfigRequest
     * @return SetLoginConfigResponse
     */
    public SetLoginConfigResponse setLoginConfig(SetLoginConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setLoginConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates an account-free logon user.</p>
     * 
     * @param request UnbindAccountLessLoginUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnbindAccountLessLoginUserResponse
     */
    public UnbindAccountLessLoginUserResponse unbindAccountLessLoginUserWithOptions(UnbindAccountLessLoginUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.serialNumber)) {
            body.put("SerialNumber", request.serialNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            body.put("Uuid", request.uuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnbindAccountLessLoginUser"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnbindAccountLessLoginUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates an account-free logon user.</p>
     * 
     * @param request UnbindAccountLessLoginUserRequest
     * @return UnbindAccountLessLoginUserResponse
     */
    public UnbindAccountLessLoginUserResponse unbindAccountLessLoginUser(UnbindAccountLessLoginUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.unbindAccountLessLoginUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates the specified custom access domain name.</p>
     * 
     * @param request UnbindCustomDomainRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnbindCustomDomainResponse
     */
    public UnbindCustomDomainResponse unbindCustomDomainWithOptions(UnbindCustomDomainRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customDomain)) {
            body.put("CustomDomain", request.customDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnbindCustomDomain"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnbindCustomDomainResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates the specified custom access domain name.</p>
     * 
     * @param request UnbindCustomDomainRequest
     * @return UnbindCustomDomainResponse
     */
    public UnbindCustomDomainResponse unbindCustomDomain(UnbindCustomDomainRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.unbindCustomDomainWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>解绑免密登录用户</p>
     * 
     * @param request UnbindPasswordFreeLoginUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnbindPasswordFreeLoginUserResponse
     */
    public UnbindPasswordFreeLoginUserResponse unbindPasswordFreeLoginUserWithOptions(UnbindPasswordFreeLoginUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mainBizType)) {
            body.put("MainBizType", request.mainBizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serialNumber)) {
            body.put("SerialNumber", request.serialNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            body.put("Uuid", request.uuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnbindPasswordFreeLoginUser"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnbindPasswordFreeLoginUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>解绑免密登录用户</p>
     * 
     * @param request UnbindPasswordFreeLoginUserRequest
     * @return UnbindPasswordFreeLoginUserResponse
     */
    public UnbindPasswordFreeLoginUserResponse unbindPasswordFreeLoginUser(UnbindPasswordFreeLoginUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.unbindPasswordFreeLoginUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Disassociates a specified on-premises device.</p>
     * 
     * @param request UnbindSdnDeviceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnbindSdnDeviceResponse
     */
    public UnbindSdnDeviceResponse unbindSdnDeviceWithOptions(UnbindSdnDeviceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            body.put("Uuid", request.uuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnbindSdnDevice"),
            new TeaPair("version", "2021-04-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnbindSdnDeviceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Disassociates a specified on-premises device.</p>
     * 
     * @param request UnbindSdnDeviceRequest
     * @return UnbindSdnDeviceResponse
     */
    public UnbindSdnDeviceResponse unbindSdnDevice(UnbindSdnDeviceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.unbindSdnDeviceWithOptions(request, runtime);
    }
}
