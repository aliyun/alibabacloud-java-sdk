// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715;

import com.aliyun.tea.*;
import com.aliyun.epg20260715.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        final String __userAgentInitialEndpoint = super._endpoint;
        this._productId = "EPG";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("epg", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
        super._endpoint = this._endpoint;
        try {
            java.lang.Object __uaAttributes = com.aliyun.teaopenapi.Client.class.getField("_attributeMap").get(this);
            if (__uaAttributes != null) {
                @SuppressWarnings("unchecked")
                java.util.Map<String, String> __uaMetadata = (java.util.Map<String, String>) __uaAttributes.getClass().getField("key").get(__uaAttributes);
                if (__uaMetadata != null) {
                    __uaMetadata.put("productVersion", __getProductVersion());
                    if (super._endpoint == null || super._endpoint.isEmpty()) {
                        __uaMetadata.put("endpointSource", "u");
                    } else if (!java.util.Objects.equals(super._endpoint, __userAgentInitialEndpoint)) {
                        __uaMetadata.put("endpointSource", "l");
                    } else {
                        __uaMetadata.put("endpointSource", "p");
                    }
                }
            }
        } catch (java.lang.ReflectiveOperationException | java.lang.RuntimeException | java.lang.LinkageError __uaUnavailable) {
            // Optional UA metadata must not prevent construction with an older core.
        }
    }

    private static String __getProductVersion() {
        try (java.io.InputStream input = Client.class.getResourceAsStream("sdk-ua/Client.properties")) {
            if (input != null) {
                java.util.Properties properties = new java.util.Properties();
                properties.load(input);
                String version = properties.getProperty("sdk.project.version");
                if (version != null && version.matches("[0-9][A-Za-z0-9._+-]{0,127}")) {
                    return version;
                }
            }
        } catch (java.io.IOException | java.lang.RuntimeException ignored) {
            // Missing or malformed optional metadata must not break the request.
        }
        return "u";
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
     * <b>description</b> :
     * <p>When you call this operation to add IP addresses to an egress proxy IP address pool, note the following:</p>
     * <ul>
     * <li>You can add IP addresses only when the egress proxy IP address pool is in the <strong>Available</strong> state.</li>
     * <li>The type of the IP addresses to be added must match the address type (AddressType) of the IP address pool:<ul>
     * <li>If the IP address pool uses private addresses (Intranet), you can add private IPv4 addresses in a vSwitch by specifying PrivateIpv4Address, or automatically allocate private IPv4 addresses by specifying IpCount.</li>
     * <li>If the IP address pool uses public addresses (Internet), you can add elastic IP addresses (EIPs) by specifying EipAllocationId.</li>
     * </ul>
     * </li>
     * <li>The IP addresses to be added must not duplicate existing IP addresses in the IP address pool, and must be unique within the same request.</li>
     * <li>The <strong>AddIpAddressesToEgressProxyIpPool</strong> operation is asynchronous. After the operation is called, the IP addresses are not immediately added, and the system continues to process the addition task in the background. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the status of the egress proxy IP address pool:<ul>
     * <li>If the egress proxy IP address pool is in the <strong>Configuring</strong> state, the configuration change is in progress.</li>
     * <li>If the egress proxy IP address pool is in the <strong>Available</strong> state, the IP addresses are added.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds IP addresses to an egress proxy IP address pool.</p>
     * 
     * @param request AddIpAddressesToEgressProxyIpPoolRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddIpAddressesToEgressProxyIpPoolResponse
     */
    public AddIpAddressesToEgressProxyIpPoolResponse addIpAddressesToEgressProxyIpPoolWithOptions(AddIpAddressesToEgressProxyIpPoolRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolId)) {
            body.put("EgressProxyIpPoolId", request.egressProxyIpPoolId);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.zoneMappings)) {
            bodyFlat.put("ZoneMappings", request.zoneMappings);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddIpAddressesToEgressProxyIpPool"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddIpAddressesToEgressProxyIpPoolResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to add IP addresses to an egress proxy IP address pool, note the following:</p>
     * <ul>
     * <li>You can add IP addresses only when the egress proxy IP address pool is in the <strong>Available</strong> state.</li>
     * <li>The type of the IP addresses to be added must match the address type (AddressType) of the IP address pool:<ul>
     * <li>If the IP address pool uses private addresses (Intranet), you can add private IPv4 addresses in a vSwitch by specifying PrivateIpv4Address, or automatically allocate private IPv4 addresses by specifying IpCount.</li>
     * <li>If the IP address pool uses public addresses (Internet), you can add elastic IP addresses (EIPs) by specifying EipAllocationId.</li>
     * </ul>
     * </li>
     * <li>The IP addresses to be added must not duplicate existing IP addresses in the IP address pool, and must be unique within the same request.</li>
     * <li>The <strong>AddIpAddressesToEgressProxyIpPool</strong> operation is asynchronous. After the operation is called, the IP addresses are not immediately added, and the system continues to process the addition task in the background. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the status of the egress proxy IP address pool:<ul>
     * <li>If the egress proxy IP address pool is in the <strong>Configuring</strong> state, the configuration change is in progress.</li>
     * <li>If the egress proxy IP address pool is in the <strong>Available</strong> state, the IP addresses are added.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds IP addresses to an egress proxy IP address pool.</p>
     * 
     * @param request AddIpAddressesToEgressProxyIpPoolRequest
     * @return AddIpAddressesToEgressProxyIpPoolResponse
     */
    public AddIpAddressesToEgressProxyIpPoolResponse addIpAddressesToEgressProxyIpPool(AddIpAddressesToEgressProxyIpPoolRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addIpAddressesToEgressProxyIpPoolWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to attach egress rule groups to an egress proxy configuration, note the following items:</p>
     * <ul>
     * <li>This operation attaches one or more egress rule groups to a specified egress configuration and specifies the priority of each egress rule group in the egress configuration.</li>
     * <li>The <strong>AttachEgressProxyRuleGroupsToConfiguration</strong> operation is asynchronous. After the request is sent, the system returns a response, but the egress rule groups are not yet attached. The attachment task is still running in the background. You can call GetEgressProxyConfigurationAttribute to query the status of the egress configuration:<ul>
     * <li>If the egress configuration is in the <strong>Configuring</strong> state, the configuration is being updated.</li>
     * <li>If the egress configuration is in the <strong>Available</strong> state, the attachment is successful.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Attaches egress rule groups to an egress configuration.</p>
     * 
     * @param request AttachEgressProxyRuleGroupsToConfigurationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AttachEgressProxyRuleGroupsToConfigurationResponse
     */
    public AttachEgressProxyRuleGroupsToConfigurationResponse attachEgressProxyRuleGroupsToConfigurationWithOptions(AttachEgressProxyRuleGroupsToConfigurationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationId)) {
            body.put("EgressProxyConfigurationId", request.egressProxyConfigurationId);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroups)) {
            bodyFlat.put("EgressProxyRuleGroups", request.egressProxyRuleGroups);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AttachEgressProxyRuleGroupsToConfiguration"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AttachEgressProxyRuleGroupsToConfigurationResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to attach egress rule groups to an egress proxy configuration, note the following items:</p>
     * <ul>
     * <li>This operation attaches one or more egress rule groups to a specified egress configuration and specifies the priority of each egress rule group in the egress configuration.</li>
     * <li>The <strong>AttachEgressProxyRuleGroupsToConfiguration</strong> operation is asynchronous. After the request is sent, the system returns a response, but the egress rule groups are not yet attached. The attachment task is still running in the background. You can call GetEgressProxyConfigurationAttribute to query the status of the egress configuration:<ul>
     * <li>If the egress configuration is in the <strong>Configuring</strong> state, the configuration is being updated.</li>
     * <li>If the egress configuration is in the <strong>Available</strong> state, the attachment is successful.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Attaches egress rule groups to an egress configuration.</p>
     * 
     * @param request AttachEgressProxyRuleGroupsToConfigurationRequest
     * @return AttachEgressProxyRuleGroupsToConfigurationResponse
     */
    public AttachEgressProxyRuleGroupsToConfigurationResponse attachEgressProxyRuleGroupsToConfiguration(AttachEgressProxyRuleGroupsToConfigurationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.attachEgressProxyRuleGroupsToConfigurationWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Take note of the following when you call this operation to create an egress proxy configuration:</p>
     * <ul>
     * <li>The <strong>CreateEgressProxyConfiguration</strong> operation is asynchronous. The system returns the ID of the egress proxy configuration, but the configuration is not yet created. The creation task is still running in the background. You can call GetEgressProxyConfigurationAttribute to query the status of the egress proxy configuration:<ul>
     * <li>If the egress proxy configuration is in the <strong>Provisioning</strong> state, the configuration is being created.</li>
     * <li>If the egress proxy configuration is in the <strong>Available</strong> state, the configuration is created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an egress proxy configuration.</p>
     * 
     * @param request CreateEgressProxyConfigurationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEgressProxyConfigurationResponse
     */
    public CreateEgressProxyConfigurationResponse createEgressProxyConfigurationWithOptions(CreateEgressProxyConfigurationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.defaultRulePhaseActions)) {
            bodyFlat.put("DefaultRulePhaseActions", request.defaultRulePhaseActions);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationName)) {
            body.put("EgressProxyConfigurationName", request.egressProxyConfigurationName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            bodyFlat.put("Tag", request.tag);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEgressProxyConfiguration"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEgressProxyConfigurationResponse());
    }

    /**
     * <b>description</b> :
     * <p>Take note of the following when you call this operation to create an egress proxy configuration:</p>
     * <ul>
     * <li>The <strong>CreateEgressProxyConfiguration</strong> operation is asynchronous. The system returns the ID of the egress proxy configuration, but the configuration is not yet created. The creation task is still running in the background. You can call GetEgressProxyConfigurationAttribute to query the status of the egress proxy configuration:<ul>
     * <li>If the egress proxy configuration is in the <strong>Provisioning</strong> state, the configuration is being created.</li>
     * <li>If the egress proxy configuration is in the <strong>Available</strong> state, the configuration is created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an egress proxy configuration.</p>
     * 
     * @param request CreateEgressProxyConfigurationRequest
     * @return CreateEgressProxyConfigurationResponse
     */
    public CreateEgressProxyConfigurationResponse createEgressProxyConfiguration(CreateEgressProxyConfigurationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createEgressProxyConfigurationWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The <strong>CreateEgressProxyGateway</strong> operation is asynchronous. After you call this operation, the system returns an instance ID, but the egress proxy gateway instance is not yet created and the creation task is still running in the background. You can call GetEgressProxyGatewayAttribute to query the creation status of the egress proxy gateway instance:</p>
     * <ul>
     * <li>When the egress proxy gateway instance is in the <strong>Provisioning</strong> state, the instance is being created.</li>
     * <li>When the egress proxy gateway instance is in the <strong>Active</strong> state, the instance is created.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an egress proxy gateway instance.</p>
     * 
     * @param request CreateEgressProxyGatewayRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEgressProxyGatewayResponse
     */
    public CreateEgressProxyGatewayResponse createEgressProxyGatewayWithOptions(CreateEgressProxyGatewayRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationId)) {
            body.put("EgressProxyConfigurationId", request.egressProxyConfigurationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyGatewayName)) {
            body.put("EgressProxyGatewayName", request.egressProxyGatewayName);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.listenerProperties)) {
            bodyFlat.put("ListenerProperties", request.listenerProperties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            bodyFlat.put("Tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tlsInterceptProperties)) {
            bodyFlat.put("TlsInterceptProperties", request.tlsInterceptProperties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            body.put("VpcId", request.vpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneMappings)) {
            bodyFlat.put("ZoneMappings", request.zoneMappings);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEgressProxyGateway"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEgressProxyGatewayResponse());
    }

    /**
     * <b>description</b> :
     * <p>The <strong>CreateEgressProxyGateway</strong> operation is asynchronous. After you call this operation, the system returns an instance ID, but the egress proxy gateway instance is not yet created and the creation task is still running in the background. You can call GetEgressProxyGatewayAttribute to query the creation status of the egress proxy gateway instance:</p>
     * <ul>
     * <li>When the egress proxy gateway instance is in the <strong>Provisioning</strong> state, the instance is being created.</li>
     * <li>When the egress proxy gateway instance is in the <strong>Active</strong> state, the instance is created.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an egress proxy gateway instance.</p>
     * 
     * @param request CreateEgressProxyGatewayRequest
     * @return CreateEgressProxyGatewayResponse
     */
    public CreateEgressProxyGatewayResponse createEgressProxyGateway(CreateEgressProxyGatewayRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createEgressProxyGatewayWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to create an egress proxy IP pool under a specified egress proxy gateway, take note of the following items:</p>
     * <ul>
     * <li>The address type (AddressType) of the egress proxy IP pool cannot be modified after creation. If the value is set to private network address (Intranet), only private network IPv4 addresses in a vSwitch are supported. If the value is set to public IP address (Internet), only elastic IP addresses (EIPs) are supported.</li>
     * <li>If the scheduling algorithm (Scheduler) is set to ConsistentHash, you must specify a hash factor (HashFactor). If the hash factor is set to HttpHeader, you must also specify the corresponding HTTP request header name.</li>
     * <li>The <strong>CreateEgressProxyIpPool</strong> operation is asynchronous. After you call this operation, the system returns an egress proxy IP pool ID, but the IP pool is not yet created and the creation task is still running in the background. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the creation status of the egress proxy IP pool:<ul>
     * <li>If the egress proxy IP pool is in the <strong>Provisioning</strong> state, the IP pool is being created.</li>
     * <li>If the egress proxy IP pool is in the <strong>Available</strong> state, the IP pool is created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an egress proxy IP pool under a specified egress proxy gateway.</p>
     * 
     * @param request CreateEgressProxyIpPoolRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEgressProxyIpPoolResponse
     */
    public CreateEgressProxyIpPoolResponse createEgressProxyIpPoolWithOptions(CreateEgressProxyIpPoolRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addressType)) {
            body.put("AddressType", request.addressType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyGatewayId)) {
            body.put("EgressProxyGatewayId", request.egressProxyGatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolName)) {
            body.put("EgressProxyIpPoolName", request.egressProxyIpPoolName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hashFactor)) {
            body.put("HashFactor", request.hashFactor);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hashHeaderName)) {
            body.put("HashHeaderName", request.hashHeaderName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduler)) {
            body.put("Scheduler", request.scheduler);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            bodyFlat.put("Tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneMappings)) {
            bodyFlat.put("ZoneMappings", request.zoneMappings);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEgressProxyIpPool"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEgressProxyIpPoolResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to create an egress proxy IP pool under a specified egress proxy gateway, take note of the following items:</p>
     * <ul>
     * <li>The address type (AddressType) of the egress proxy IP pool cannot be modified after creation. If the value is set to private network address (Intranet), only private network IPv4 addresses in a vSwitch are supported. If the value is set to public IP address (Internet), only elastic IP addresses (EIPs) are supported.</li>
     * <li>If the scheduling algorithm (Scheduler) is set to ConsistentHash, you must specify a hash factor (HashFactor). If the hash factor is set to HttpHeader, you must also specify the corresponding HTTP request header name.</li>
     * <li>The <strong>CreateEgressProxyIpPool</strong> operation is asynchronous. After you call this operation, the system returns an egress proxy IP pool ID, but the IP pool is not yet created and the creation task is still running in the background. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the creation status of the egress proxy IP pool:<ul>
     * <li>If the egress proxy IP pool is in the <strong>Provisioning</strong> state, the IP pool is being created.</li>
     * <li>If the egress proxy IP pool is in the <strong>Available</strong> state, the IP pool is created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an egress proxy IP pool under a specified egress proxy gateway.</p>
     * 
     * @param request CreateEgressProxyIpPoolRequest
     * @return CreateEgressProxyIpPoolResponse
     */
    public CreateEgressProxyIpPoolResponse createEgressProxyIpPool(CreateEgressProxyIpPoolRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createEgressProxyIpPoolWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to create an egress rule group, take note of the following items:</p>
     * <ul>
     * <li>You can create egress rules in batches by effective phase (PreDns, PreRequest, and PostResponse) while creating the rule group.</li>
     * <li>Within the same effective phase of a rule group, the priority of rules cannot be duplicated. The priority value ranges from 1 to 1000. A smaller value indicates a higher priority.</li>
     * <li>This operation is asynchronous. The system returns the ID of the created egress rule group, but the rule group is not yet created. The creation task is still running in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Provisioning</strong> state, the rule group is being created.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rule group is created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an egress rule group.</p>
     * 
     * @param request CreateEgressProxyRuleGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEgressProxyRuleGroupResponse
     */
    public CreateEgressProxyRuleGroupResponse createEgressProxyRuleGroupWithOptions(CreateEgressProxyRuleGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolId)) {
            body.put("EgressProxyIpPoolId", request.egressProxyIpPoolId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupName)) {
            body.put("EgressProxyRuleGroupName", request.egressProxyRuleGroupName);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRules)) {
            bodyFlat.put("EgressProxyRules", request.egressProxyRules);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.forwardPolicy)) {
            bodyFlat.put("ForwardPolicy", request.forwardPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            bodyFlat.put("Tag", request.tag);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEgressProxyRuleGroup"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEgressProxyRuleGroupResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to create an egress rule group, take note of the following items:</p>
     * <ul>
     * <li>You can create egress rules in batches by effective phase (PreDns, PreRequest, and PostResponse) while creating the rule group.</li>
     * <li>Within the same effective phase of a rule group, the priority of rules cannot be duplicated. The priority value ranges from 1 to 1000. A smaller value indicates a higher priority.</li>
     * <li>This operation is asynchronous. The system returns the ID of the created egress rule group, but the rule group is not yet created. The creation task is still running in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Provisioning</strong> state, the rule group is being created.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rule group is created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an egress rule group.</p>
     * 
     * @param request CreateEgressProxyRuleGroupRequest
     * @return CreateEgressProxyRuleGroupResponse
     */
    public CreateEgressProxyRuleGroupResponse createEgressProxyRuleGroup(CreateEgressProxyRuleGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createEgressProxyRuleGroupWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to create multiple egress proxy rules in a specified egress rule group, note the following items:</p>
     * <ul>
     * <li>Egress rules are created in groups based on the effective phase (PreDns, PreRequest, and PostResponse).</li>
     * <li>Within the same effective phase of the same egress rule group, rule priorities cannot be duplicated.</li>
     * <li>Valid values for the priority range from 1 to 1000. A smaller value indicates a higher priority.</li>
     * <li>This operation is asynchronous. The system returns the IDs of the created egress rules, but the rules are not yet created. The creation task is still running in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Provisioning</strong> state, the rules are being created.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rules are created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates multiple egress proxy rules.</p>
     * 
     * @param request CreateEgressProxyRulesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEgressProxyRulesResponse
     */
    public CreateEgressProxyRulesResponse createEgressProxyRulesWithOptions(CreateEgressProxyRulesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupId)) {
            body.put("EgressProxyRuleGroupId", request.egressProxyRuleGroupId);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRules)) {
            bodyFlat.put("EgressProxyRules", request.egressProxyRules);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEgressProxyRules"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEgressProxyRulesResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to create multiple egress proxy rules in a specified egress rule group, note the following items:</p>
     * <ul>
     * <li>Egress rules are created in groups based on the effective phase (PreDns, PreRequest, and PostResponse).</li>
     * <li>Within the same effective phase of the same egress rule group, rule priorities cannot be duplicated.</li>
     * <li>Valid values for the priority range from 1 to 1000. A smaller value indicates a higher priority.</li>
     * <li>This operation is asynchronous. The system returns the IDs of the created egress rules, but the rules are not yet created. The creation task is still running in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Provisioning</strong> state, the rules are being created.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rules are created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates multiple egress proxy rules.</p>
     * 
     * @param request CreateEgressProxyRulesRequest
     * @return CreateEgressProxyRulesResponse
     */
    public CreateEgressProxyRulesResponse createEgressProxyRules(CreateEgressProxyRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createEgressProxyRulesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an egress configuration.</p>
     * 
     * @param request DeleteEgressProxyConfigurationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEgressProxyConfigurationResponse
     */
    public DeleteEgressProxyConfigurationResponse deleteEgressProxyConfigurationWithOptions(DeleteEgressProxyConfigurationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationId)) {
            body.put("EgressProxyConfigurationId", request.egressProxyConfigurationId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEgressProxyConfiguration"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEgressProxyConfigurationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an egress configuration.</p>
     * 
     * @param request DeleteEgressProxyConfigurationRequest
     * @return DeleteEgressProxyConfigurationResponse
     */
    public DeleteEgressProxyConfigurationResponse deleteEgressProxyConfiguration(DeleteEgressProxyConfigurationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteEgressProxyConfigurationWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><code>EgressProxyGatewayId</code> is a required parameter used to specify the instance ID of the egress proxy gateway to delete.</li>
     * <li><code>ClientToken</code> is an optional parameter used to ensure the idempotence of the request.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes an egress proxy gateway instance.</p>
     * 
     * @param request DeleteEgressProxyGatewayRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEgressProxyGatewayResponse
     */
    public DeleteEgressProxyGatewayResponse deleteEgressProxyGatewayWithOptions(DeleteEgressProxyGatewayRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyGatewayId)) {
            body.put("EgressProxyGatewayId", request.egressProxyGatewayId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEgressProxyGateway"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEgressProxyGatewayResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><code>EgressProxyGatewayId</code> is a required parameter used to specify the instance ID of the egress proxy gateway to delete.</li>
     * <li><code>ClientToken</code> is an optional parameter used to ensure the idempotence of the request.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes an egress proxy gateway instance.</p>
     * 
     * @param request DeleteEgressProxyGatewayRequest
     * @return DeleteEgressProxyGatewayResponse
     */
    public DeleteEgressProxyGatewayResponse deleteEgressProxyGateway(DeleteEgressProxyGatewayRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteEgressProxyGatewayWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>EgressProxyIpPoolId</strong> is a required parameter. You must specify the ID of the egress proxy IP address pool to delete.</li>
     * <li><strong>ClientToken</strong> is an optional parameter used to ensure the idempotence of the request.</li>
     * <li><strong>DryRun</strong> is an optional parameter. Default value: <code>false</code>. If you set this parameter to <code>true</code>, the system only prechecks the request without actually performing the delete operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes an egress proxy IP address pool.</p>
     * 
     * @param request DeleteEgressProxyIpPoolRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEgressProxyIpPoolResponse
     */
    public DeleteEgressProxyIpPoolResponse deleteEgressProxyIpPoolWithOptions(DeleteEgressProxyIpPoolRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolId)) {
            body.put("EgressProxyIpPoolId", request.egressProxyIpPoolId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEgressProxyIpPool"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEgressProxyIpPoolResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>EgressProxyIpPoolId</strong> is a required parameter. You must specify the ID of the egress proxy IP address pool to delete.</li>
     * <li><strong>ClientToken</strong> is an optional parameter used to ensure the idempotence of the request.</li>
     * <li><strong>DryRun</strong> is an optional parameter. Default value: <code>false</code>. If you set this parameter to <code>true</code>, the system only prechecks the request without actually performing the delete operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes an egress proxy IP address pool.</p>
     * 
     * @param request DeleteEgressProxyIpPoolRequest
     * @return DeleteEgressProxyIpPoolResponse
     */
    public DeleteEgressProxyIpPoolResponse deleteEgressProxyIpPool(DeleteEgressProxyIpPoolRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteEgressProxyIpPoolWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an egress rule group.</p>
     * 
     * @param request DeleteEgressProxyRuleGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEgressProxyRuleGroupResponse
     */
    public DeleteEgressProxyRuleGroupResponse deleteEgressProxyRuleGroupWithOptions(DeleteEgressProxyRuleGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupId)) {
            body.put("EgressProxyRuleGroupId", request.egressProxyRuleGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEgressProxyRuleGroup"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEgressProxyRuleGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an egress rule group.</p>
     * 
     * @param request DeleteEgressProxyRuleGroupRequest
     * @return DeleteEgressProxyRuleGroupResponse
     */
    public DeleteEgressProxyRuleGroupResponse deleteEgressProxyRuleGroup(DeleteEgressProxyRuleGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteEgressProxyRuleGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes egress proxy rules in batches.</p>
     * 
     * @param request DeleteEgressProxyRulesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEgressProxyRulesResponse
     */
    public DeleteEgressProxyRulesResponse deleteEgressProxyRulesWithOptions(DeleteEgressProxyRulesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupId)) {
            body.put("EgressProxyRuleGroupId", request.egressProxyRuleGroupId);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleIds)) {
            bodyFlat.put("EgressProxyRuleIds", request.egressProxyRuleIds);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEgressProxyRules"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEgressProxyRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes egress proxy rules in batches.</p>
     * 
     * @param request DeleteEgressProxyRulesRequest
     * @return DeleteEgressProxyRulesResponse
     */
    public DeleteEgressProxyRulesResponse deleteEgressProxyRules(DeleteEgressProxyRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteEgressProxyRulesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the available regions.</p>
     * 
     * @param request DescribeRegionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegionsWithOptions(DescribeRegionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.acceptLanguage)) {
            body.put("AcceptLanguage", request.acceptLanguage);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeRegions"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeRegionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the available regions.</p>
     * 
     * @param request DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegions(DescribeRegionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeRegionsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries zones.</p>
     * 
     * @param request DescribeZonesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeZonesResponse
     */
    public DescribeZonesResponse describeZonesWithOptions(DescribeZonesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.acceptLanguage)) {
            body.put("AcceptLanguage", request.acceptLanguage);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeZones"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeZonesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries zones.</p>
     * 
     * @param request DescribeZonesRequest
     * @return DescribeZonesResponse
     */
    public DescribeZonesResponse describeZones(DescribeZonesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeZonesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to disassociate egress proxy rule groups from an egress proxy configuration, take note of the following items:</p>
     * <ul>
     * <li>This operation disassociates one or more egress proxy rule groups from a specified egress proxy configuration. After the disassociation, these egress proxy rule groups no longer take effect in the egress proxy configuration.</li>
     * <li>The <strong>DetachEgressProxyRuleGroupsFromConfiguration</strong> operation is asynchronous. After you send a request, the system returns a response, but the egress proxy rule groups are not immediately disassociated. The disassociation task is still running in the background. You can call the GetEgressProxyConfigurationAttribute operation to query the status of the egress proxy configuration:<ul>
     * <li>If the egress proxy configuration is in the <strong>Configuring</strong> state, the configuration is being updated.</li>
     * <li>If the egress proxy configuration is in the <strong>Available</strong> state, the disassociation is successful.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Disassociates egress proxy rule groups from an egress proxy configuration.</p>
     * 
     * @param request DetachEgressProxyRuleGroupsFromConfigurationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetachEgressProxyRuleGroupsFromConfigurationResponse
     */
    public DetachEgressProxyRuleGroupsFromConfigurationResponse detachEgressProxyRuleGroupsFromConfigurationWithOptions(DetachEgressProxyRuleGroupsFromConfigurationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationId)) {
            body.put("EgressProxyConfigurationId", request.egressProxyConfigurationId);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupIds)) {
            bodyFlat.put("EgressProxyRuleGroupIds", request.egressProxyRuleGroupIds);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetachEgressProxyRuleGroupsFromConfiguration"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetachEgressProxyRuleGroupsFromConfigurationResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to disassociate egress proxy rule groups from an egress proxy configuration, take note of the following items:</p>
     * <ul>
     * <li>This operation disassociates one or more egress proxy rule groups from a specified egress proxy configuration. After the disassociation, these egress proxy rule groups no longer take effect in the egress proxy configuration.</li>
     * <li>The <strong>DetachEgressProxyRuleGroupsFromConfiguration</strong> operation is asynchronous. After you send a request, the system returns a response, but the egress proxy rule groups are not immediately disassociated. The disassociation task is still running in the background. You can call the GetEgressProxyConfigurationAttribute operation to query the status of the egress proxy configuration:<ul>
     * <li>If the egress proxy configuration is in the <strong>Configuring</strong> state, the configuration is being updated.</li>
     * <li>If the egress proxy configuration is in the <strong>Available</strong> state, the disassociation is successful.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Disassociates egress proxy rule groups from an egress proxy configuration.</p>
     * 
     * @param request DetachEgressProxyRuleGroupsFromConfigurationRequest
     * @return DetachEgressProxyRuleGroupsFromConfigurationResponse
     */
    public DetachEgressProxyRuleGroupsFromConfigurationResponse detachEgressProxyRuleGroupsFromConfiguration(DetachEgressProxyRuleGroupsFromConfigurationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detachEgressProxyRuleGroupsFromConfigurationWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyConfigurationAttribute</em>* is a synchronous API operation. After you call this operation, it returns the details of the specified egress proxy configuration in real time.
     * You can determine the current status of the egress proxy configuration based on the returned <strong>Status</strong> parameter. For example, <strong>Provisioning</strong> indicates that the configuration is being created, and <strong>Available</strong> indicates that the configuration is created and available.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an egress proxy configuration.</p>
     * 
     * @param request GetEgressProxyConfigurationAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEgressProxyConfigurationAttributeResponse
     */
    public GetEgressProxyConfigurationAttributeResponse getEgressProxyConfigurationAttributeWithOptions(GetEgressProxyConfigurationAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationId)) {
            body.put("EgressProxyConfigurationId", request.egressProxyConfigurationId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEgressProxyConfigurationAttribute"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEgressProxyConfigurationAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyConfigurationAttribute</em>* is a synchronous API operation. After you call this operation, it returns the details of the specified egress proxy configuration in real time.
     * You can determine the current status of the egress proxy configuration based on the returned <strong>Status</strong> parameter. For example, <strong>Provisioning</strong> indicates that the configuration is being created, and <strong>Available</strong> indicates that the configuration is created and available.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an egress proxy configuration.</p>
     * 
     * @param request GetEgressProxyConfigurationAttributeRequest
     * @return GetEgressProxyConfigurationAttributeResponse
     */
    public GetEgressProxyConfigurationAttributeResponse getEgressProxyConfigurationAttribute(GetEgressProxyConfigurationAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getEgressProxyConfigurationAttributeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyGatewayAttribute</em>* is a synchronous operation that returns the current attributes of the egress proxy gateway in real time.
     * You can determine the current status of the egress proxy gateway based on the returned <strong>Status</strong> value. For example, <strong>Provisioning</strong> indicates that the gateway is being created, <strong>Active</strong> indicates that the gateway is running, <strong>Configuring</strong> indicates that the gateway configuration is being changed, and <strong>Inactive</strong> indicates that the gateway is stopped.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an egress proxy gateway instance.</p>
     * 
     * @param request GetEgressProxyGatewayAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEgressProxyGatewayAttributeResponse
     */
    public GetEgressProxyGatewayAttributeResponse getEgressProxyGatewayAttributeWithOptions(GetEgressProxyGatewayAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyGatewayId)) {
            body.put("EgressProxyGatewayId", request.egressProxyGatewayId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEgressProxyGatewayAttribute"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEgressProxyGatewayAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyGatewayAttribute</em>* is a synchronous operation that returns the current attributes of the egress proxy gateway in real time.
     * You can determine the current status of the egress proxy gateway based on the returned <strong>Status</strong> value. For example, <strong>Provisioning</strong> indicates that the gateway is being created, <strong>Active</strong> indicates that the gateway is running, <strong>Configuring</strong> indicates that the gateway configuration is being changed, and <strong>Inactive</strong> indicates that the gateway is stopped.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an egress proxy gateway instance.</p>
     * 
     * @param request GetEgressProxyGatewayAttributeRequest
     * @return GetEgressProxyGatewayAttributeResponse
     */
    public GetEgressProxyGatewayAttributeResponse getEgressProxyGatewayAttribute(GetEgressProxyGatewayAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getEgressProxyGatewayAttributeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyIpPoolAttribute</em>* is a synchronous API operation that returns the current attribute information of the egress proxy IP pool in real time after it is called.
     * You can determine the current status of the egress proxy IP pool based on the returned <strong>Status</strong> parameter. For example, <strong>Provisioning</strong> indicates that the pool is being created, <strong>Available</strong> indicates that the pool is available, and <strong>Configuring</strong> indicates that the pool is being reconfigured.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an egress proxy IP pool.</p>
     * 
     * @param request GetEgressProxyIpPoolAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEgressProxyIpPoolAttributeResponse
     */
    public GetEgressProxyIpPoolAttributeResponse getEgressProxyIpPoolAttributeWithOptions(GetEgressProxyIpPoolAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolId)) {
            body.put("EgressProxyIpPoolId", request.egressProxyIpPoolId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEgressProxyIpPoolAttribute"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEgressProxyIpPoolAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyIpPoolAttribute</em>* is a synchronous API operation that returns the current attribute information of the egress proxy IP pool in real time after it is called.
     * You can determine the current status of the egress proxy IP pool based on the returned <strong>Status</strong> parameter. For example, <strong>Provisioning</strong> indicates that the pool is being created, <strong>Available</strong> indicates that the pool is available, and <strong>Configuring</strong> indicates that the pool is being reconfigured.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an egress proxy IP pool.</p>
     * 
     * @param request GetEgressProxyIpPoolAttributeRequest
     * @return GetEgressProxyIpPoolAttributeResponse
     */
    public GetEgressProxyIpPoolAttributeResponse getEgressProxyIpPoolAttribute(GetEgressProxyIpPoolAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getEgressProxyIpPoolAttributeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyRuleGroupAttribute</em>* is a synchronous operation that returns the current attributes of an egress proxy rule group in real time.
     * The list of egress rules is grouped by effective stage. Rules within the same stage are sorted in ascending order of priority.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an egress proxy rule group.</p>
     * 
     * @param request GetEgressProxyRuleGroupAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEgressProxyRuleGroupAttributeResponse
     */
    public GetEgressProxyRuleGroupAttributeResponse getEgressProxyRuleGroupAttributeWithOptions(GetEgressProxyRuleGroupAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupId)) {
            body.put("EgressProxyRuleGroupId", request.egressProxyRuleGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEgressProxyRuleGroupAttribute"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEgressProxyRuleGroupAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyRuleGroupAttribute</em>* is a synchronous operation that returns the current attributes of an egress proxy rule group in real time.
     * The list of egress rules is grouped by effective stage. Rules within the same stage are sorted in ascending order of priority.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an egress proxy rule group.</p>
     * 
     * @param request GetEgressProxyRuleGroupAttributeRequest
     * @return GetEgressProxyRuleGroupAttributeResponse
     */
    public GetEgressProxyRuleGroupAttributeResponse getEgressProxyRuleGroupAttribute(GetEgressProxyRuleGroupAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getEgressProxyRuleGroupAttributeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>ListEgressProxyConfigurations</em>* is a synchronous operation that returns a list of egress proxy configurations that meet the specified conditions in real time. The results are paginated by using <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data has been returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> parameter in the next call to continue the query.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries egress proxy configurations.</p>
     * 
     * @param request ListEgressProxyConfigurationsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEgressProxyConfigurationsResponse
     */
    public ListEgressProxyConfigurationsResponse listEgressProxyConfigurationsWithOptions(ListEgressProxyConfigurationsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationIds)) {
            bodyFlat.put("EgressProxyConfigurationIds", request.egressProxyConfigurationIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationNames)) {
            bodyFlat.put("EgressProxyConfigurationNames", request.egressProxyConfigurationNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skip)) {
            body.put("Skip", request.skip);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            bodyFlat.put("Tag", request.tag);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEgressProxyConfigurations"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEgressProxyConfigurationsResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>ListEgressProxyConfigurations</em>* is a synchronous operation that returns a list of egress proxy configurations that meet the specified conditions in real time. The results are paginated by using <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data has been returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> parameter in the next call to continue the query.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries egress proxy configurations.</p>
     * 
     * @param request ListEgressProxyConfigurationsRequest
     * @return ListEgressProxyConfigurationsResponse
     */
    public ListEgressProxyConfigurationsResponse listEgressProxyConfigurations(ListEgressProxyConfigurationsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listEgressProxyConfigurationsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can invoke this API operation to perform a paged query on egress proxy gateway instances in a specified region and return the basic information of each instance.
     * You can perform a filtered query based on conditional parameters such as the egress proxy gateway instance ID, name, VPC, status, associated egress proxy configuration, resource group, or label.
     * <strong>ListEgressProxyGateways</strong> is a synchronization operation. After you invoke the operation, it returns a list of egress proxy gateway instances that meet the specified conditions in real-time. The results support paging through <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data is returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> parameter the next time you invoke the operation to continue the paged query.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries egress proxy gateway instances.</p>
     * 
     * @param request ListEgressProxyGatewaysRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEgressProxyGatewaysResponse
     */
    public ListEgressProxyGatewaysResponse listEgressProxyGatewaysWithOptions(ListEgressProxyGatewaysRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationIds)) {
            bodyFlat.put("EgressProxyConfigurationIds", request.egressProxyConfigurationIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyGatewayIds)) {
            bodyFlat.put("EgressProxyGatewayIds", request.egressProxyGatewayIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyGatewayNames)) {
            bodyFlat.put("EgressProxyGatewayNames", request.egressProxyGatewayNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skip)) {
            body.put("Skip", request.skip);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            bodyFlat.put("Tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcIds)) {
            bodyFlat.put("VpcIds", request.vpcIds);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEgressProxyGateways"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEgressProxyGatewaysResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can invoke this API operation to perform a paged query on egress proxy gateway instances in a specified region and return the basic information of each instance.
     * You can perform a filtered query based on conditional parameters such as the egress proxy gateway instance ID, name, VPC, status, associated egress proxy configuration, resource group, or label.
     * <strong>ListEgressProxyGateways</strong> is a synchronization operation. After you invoke the operation, it returns a list of egress proxy gateway instances that meet the specified conditions in real-time. The results support paging through <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data is returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> parameter the next time you invoke the operation to continue the paged query.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries egress proxy gateway instances.</p>
     * 
     * @param request ListEgressProxyGatewaysRequest
     * @return ListEgressProxyGatewaysResponse
     */
    public ListEgressProxyGatewaysResponse listEgressProxyGateways(ListEgressProxyGatewaysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listEgressProxyGatewaysWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Invokes this API operation to perform a paged query of egress proxy IP pools.
     * You can filter the query results by egress proxy gateway ID, egress proxy IP pool ID, egress proxy IP pool name, status, or tag.
     * <strong>ListEgressProxyIpPools</strong> is a synchronous API operation that returns a list of egress proxy IP pools that meet the specified conditions in real time after you invoke it. The response is paginated by using <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data has been returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> parameter in the next invocation to continue the paged query.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries egress proxy IP pools.</p>
     * 
     * @param request ListEgressProxyIpPoolsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEgressProxyIpPoolsResponse
     */
    public ListEgressProxyIpPoolsResponse listEgressProxyIpPoolsWithOptions(ListEgressProxyIpPoolsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyGatewayIds)) {
            bodyFlat.put("EgressProxyGatewayIds", request.egressProxyGatewayIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolIds)) {
            bodyFlat.put("EgressProxyIpPoolIds", request.egressProxyIpPoolIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolNames)) {
            bodyFlat.put("EgressProxyIpPoolNames", request.egressProxyIpPoolNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skip)) {
            body.put("Skip", request.skip);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            bodyFlat.put("Tag", request.tag);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEgressProxyIpPools"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEgressProxyIpPoolsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Invokes this API operation to perform a paged query of egress proxy IP pools.
     * You can filter the query results by egress proxy gateway ID, egress proxy IP pool ID, egress proxy IP pool name, status, or tag.
     * <strong>ListEgressProxyIpPools</strong> is a synchronous API operation that returns a list of egress proxy IP pools that meet the specified conditions in real time after you invoke it. The response is paginated by using <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data has been returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> parameter in the next invocation to continue the paged query.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries egress proxy IP pools.</p>
     * 
     * @param request ListEgressProxyIpPoolsRequest
     * @return ListEgressProxyIpPoolsResponse
     */
    public ListEgressProxyIpPoolsResponse listEgressProxyIpPools(ListEgressProxyIpPoolsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listEgressProxyIpPoolsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls this API operation to query egress proxy rule groups in a specified region by page.
     * You can filter the query results by egress proxy rule group ID, name, status, resource group, or tag.
     * <strong>ListEgressProxyRuleGroups</strong> is a synchronous API operation that returns the list of egress proxy rule groups that meet the conditions in real time. The returned results are paginated by using <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data has been returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> for the next call to continue the query.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries egress proxy rule groups.</p>
     * 
     * @param request ListEgressProxyRuleGroupsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEgressProxyRuleGroupsResponse
     */
    public ListEgressProxyRuleGroupsResponse listEgressProxyRuleGroupsWithOptions(ListEgressProxyRuleGroupsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupIds)) {
            bodyFlat.put("EgressProxyRuleGroupIds", request.egressProxyRuleGroupIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupNames)) {
            bodyFlat.put("EgressProxyRuleGroupNames", request.egressProxyRuleGroupNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skip)) {
            body.put("Skip", request.skip);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            bodyFlat.put("Tag", request.tag);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEgressProxyRuleGroups"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEgressProxyRuleGroupsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls this API operation to query egress proxy rule groups in a specified region by page.
     * You can filter the query results by egress proxy rule group ID, name, status, resource group, or tag.
     * <strong>ListEgressProxyRuleGroups</strong> is a synchronous API operation that returns the list of egress proxy rule groups that meet the conditions in real time. The returned results are paginated by using <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data has been returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> for the next call to continue the query.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries egress proxy rule groups.</p>
     * 
     * @param request ListEgressProxyRuleGroupsRequest
     * @return ListEgressProxyRuleGroupsResponse
     */
    public ListEgressProxyRuleGroupsResponse listEgressProxyRuleGroups(ListEgressProxyRuleGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listEgressProxyRuleGroupsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the tags associated with the specified resources.</p>
     * 
     * @param request ListTagResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResourcesWithOptions(ListTagResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            bodyFlat.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            bodyFlat.put("Tag", request.tag);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTagResources"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the tags associated with the specified resources.</p>
     * 
     * @param request ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResources(ListTagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listTagResourcesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Moves a resource to another resource group. After the resource is moved, it belongs to the new resource group. For valid values of ResourceType, see the parameter description.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the resource group of a resource.</p>
     * 
     * @param request MoveResourceGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return MoveResourceGroupResponse
     */
    public MoveResourceGroupResponse moveResourceGroupWithOptions(MoveResourceGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.newResourceGroupId)) {
            body.put("NewResourceGroupId", request.newResourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            body.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MoveResourceGroup"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MoveResourceGroupResponse());
    }

    /**
     * <b>description</b> :
     * <p>Moves a resource to another resource group. After the resource is moved, it belongs to the new resource group. For valid values of ResourceType, see the parameter description.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the resource group of a resource.</p>
     * 
     * @param request MoveResourceGroupRequest
     * @return MoveResourceGroupResponse
     */
    public MoveResourceGroupResponse moveResourceGroup(MoveResourceGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.moveResourceGroupWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to remove IP addresses from an egress proxy IP address pool, take note of the following items:</p>
     * <ul>
     * <li>You can remove IP addresses only when the egress proxy IP address pool is in the <strong>Available</strong> state.</li>
     * <li>The type of the addresses to be removed must match the address type (AddressType) of the IPAM pool:<ul>
     * <li>If the IPAM pool uses private endpoints (Intranet), specify the private network IPv4 addresses to be removed by using PrivateIpv4Address.</li>
     * <li>If the IPAM pool uses public IP addresses (Internet), specify the elastic IP addresses (EIPs) to be removed by using EipAllocationId.</li>
     * </ul>
     * </li>
     * <li>The addresses to be removed must already exist in the IP address pool. You cannot specify the same address multiple times in a single request.</li>
     * <li>At least one IP address must be retained in each zone. You cannot remove all addresses in a zone.</li>
     * <li>The <strong>RemoveIpAddressesFromEgressProxyIpPool</strong> operation is asynchronous. After the operation is called, the addresses are not immediately removed, and the removal task is still running in the background. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the status of the egress proxy IP address pool:<ul>
     * <li>If the egress proxy IP address pool is in the <strong>Configuring</strong> state, the configuration is being changed.</li>
     * <li>If the egress proxy IP address pool is in the <strong>Available</strong> state, the addresses are removed.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Removes IP addresses from an egress proxy IP address pool.</p>
     * 
     * @param request RemoveIpAddressesFromEgressProxyIpPoolRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveIpAddressesFromEgressProxyIpPoolResponse
     */
    public RemoveIpAddressesFromEgressProxyIpPoolResponse removeIpAddressesFromEgressProxyIpPoolWithOptions(RemoveIpAddressesFromEgressProxyIpPoolRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolId)) {
            body.put("EgressProxyIpPoolId", request.egressProxyIpPoolId);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.zoneMappings)) {
            bodyFlat.put("ZoneMappings", request.zoneMappings);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveIpAddressesFromEgressProxyIpPool"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveIpAddressesFromEgressProxyIpPoolResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to remove IP addresses from an egress proxy IP address pool, take note of the following items:</p>
     * <ul>
     * <li>You can remove IP addresses only when the egress proxy IP address pool is in the <strong>Available</strong> state.</li>
     * <li>The type of the addresses to be removed must match the address type (AddressType) of the IPAM pool:<ul>
     * <li>If the IPAM pool uses private endpoints (Intranet), specify the private network IPv4 addresses to be removed by using PrivateIpv4Address.</li>
     * <li>If the IPAM pool uses public IP addresses (Internet), specify the elastic IP addresses (EIPs) to be removed by using EipAllocationId.</li>
     * </ul>
     * </li>
     * <li>The addresses to be removed must already exist in the IP address pool. You cannot specify the same address multiple times in a single request.</li>
     * <li>At least one IP address must be retained in each zone. You cannot remove all addresses in a zone.</li>
     * <li>The <strong>RemoveIpAddressesFromEgressProxyIpPool</strong> operation is asynchronous. After the operation is called, the addresses are not immediately removed, and the removal task is still running in the background. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the status of the egress proxy IP address pool:<ul>
     * <li>If the egress proxy IP address pool is in the <strong>Configuring</strong> state, the configuration is being changed.</li>
     * <li>If the egress proxy IP address pool is in the <strong>Available</strong> state, the addresses are removed.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Removes IP addresses from an egress proxy IP address pool.</p>
     * 
     * @param request RemoveIpAddressesFromEgressProxyIpPoolRequest
     * @return RemoveIpAddressesFromEgressProxyIpPoolResponse
     */
    public RemoveIpAddressesFromEgressProxyIpPoolResponse removeIpAddressesFromEgressProxyIpPool(RemoveIpAddressesFromEgressProxyIpPoolRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeIpAddressesFromEgressProxyIpPoolWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates and attaches tags to the specified resources.</p>
     * 
     * @param request TagResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResourcesWithOptions(TagResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            bodyFlat.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            bodyFlat.put("Tag", request.tag);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TagResources"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates and attaches tags to the specified resources.</p>
     * 
     * @param request TagResourcesRequest
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResources(TagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.tagResourcesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes tags from the specified resources.</p>
     * 
     * @param request UntagResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResourcesWithOptions(UntagResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.all)) {
            body.put("All", request.all);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            bodyFlat.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagKey)) {
            bodyFlat.put("TagKey", request.tagKey);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UntagResources"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UntagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes tags from the specified resources.</p>
     * 
     * @param request UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResources(UntagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.untagResourcesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to update an egress proxy configuration, note the following items:</p>
     * <ul>
     * <li>The <strong>UpdateEgressProxyConfigurationAttribute</strong> operation is asynchronous. After the system returns a response, the configuration attributes are not yet updated, and the update task is still running in the background. You can call GetEgressProxyConfigurationAttribute to query the status of the egress proxy configuration:<ul>
     * <li>If the egress proxy configuration is in the <strong>Configuring</strong> state, the configuration is being updated.</li>
     * <li>If the egress proxy configuration is in the <strong>Available</strong> state, the configuration is updated.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the attributes of an egress proxy configuration.</p>
     * 
     * @param request UpdateEgressProxyConfigurationAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEgressProxyConfigurationAttributeResponse
     */
    public UpdateEgressProxyConfigurationAttributeResponse updateEgressProxyConfigurationAttributeWithOptions(UpdateEgressProxyConfigurationAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.defaultRulePhaseActions)) {
            bodyFlat.put("DefaultRulePhaseActions", request.defaultRulePhaseActions);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationId)) {
            body.put("EgressProxyConfigurationId", request.egressProxyConfigurationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyConfigurationName)) {
            body.put("EgressProxyConfigurationName", request.egressProxyConfigurationName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroups)) {
            bodyFlat.put("EgressProxyRuleGroups", request.egressProxyRuleGroups);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEgressProxyConfigurationAttribute"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEgressProxyConfigurationAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to update an egress proxy configuration, note the following items:</p>
     * <ul>
     * <li>The <strong>UpdateEgressProxyConfigurationAttribute</strong> operation is asynchronous. After the system returns a response, the configuration attributes are not yet updated, and the update task is still running in the background. You can call GetEgressProxyConfigurationAttribute to query the status of the egress proxy configuration:<ul>
     * <li>If the egress proxy configuration is in the <strong>Configuring</strong> state, the configuration is being updated.</li>
     * <li>If the egress proxy configuration is in the <strong>Available</strong> state, the configuration is updated.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the attributes of an egress proxy configuration.</p>
     * 
     * @param request UpdateEgressProxyConfigurationAttributeRequest
     * @return UpdateEgressProxyConfigurationAttributeResponse
     */
    public UpdateEgressProxyConfigurationAttributeResponse updateEgressProxyConfigurationAttribute(UpdateEgressProxyConfigurationAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateEgressProxyConfigurationAttributeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The <strong>UpdateEgressProxyGatewayAttribute</strong> operation is asynchronous. After you call this operation, the system returns a request ID, but the attributes of the egress proxy gateway instance are not immediately modified. The modification task is still running in the background. You can call <strong>GetEgressProxyGatewayAttribute</strong> to query the status of the egress proxy gateway instance:</p>
     * <ul>
     * <li>If the egress proxy gateway instance is in the <strong>Configuring</strong> state, the attributes are being modified.</li>
     * <li>If the egress proxy gateway instance is in the <strong>Active</strong> state, the attributes are modified.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Modifies the attributes of an egress proxy gateway instance.</p>
     * 
     * @param request UpdateEgressProxyGatewayAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEgressProxyGatewayAttributeResponse
     */
    public UpdateEgressProxyGatewayAttributeResponse updateEgressProxyGatewayAttributeWithOptions(UpdateEgressProxyGatewayAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addListenerProperties)) {
            bodyFlat.put("AddListenerProperties", request.addListenerProperties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.defaultEgressProxyIpPoolId)) {
            body.put("DefaultEgressProxyIpPoolId", request.defaultEgressProxyIpPoolId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyGatewayId)) {
            body.put("EgressProxyGatewayId", request.egressProxyGatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyGatewayName)) {
            body.put("EgressProxyGatewayName", request.egressProxyGatewayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.removeListenerProperties)) {
            bodyFlat.put("RemoveListenerProperties", request.removeListenerProperties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tlsInterceptProperties)) {
            bodyFlat.put("TlsInterceptProperties", request.tlsInterceptProperties);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEgressProxyGatewayAttribute"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEgressProxyGatewayAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p>The <strong>UpdateEgressProxyGatewayAttribute</strong> operation is asynchronous. After you call this operation, the system returns a request ID, but the attributes of the egress proxy gateway instance are not immediately modified. The modification task is still running in the background. You can call <strong>GetEgressProxyGatewayAttribute</strong> to query the status of the egress proxy gateway instance:</p>
     * <ul>
     * <li>If the egress proxy gateway instance is in the <strong>Configuring</strong> state, the attributes are being modified.</li>
     * <li>If the egress proxy gateway instance is in the <strong>Active</strong> state, the attributes are modified.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Modifies the attributes of an egress proxy gateway instance.</p>
     * 
     * @param request UpdateEgressProxyGatewayAttributeRequest
     * @return UpdateEgressProxyGatewayAttributeResponse
     */
    public UpdateEgressProxyGatewayAttributeResponse updateEgressProxyGatewayAttribute(UpdateEgressProxyGatewayAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateEgressProxyGatewayAttributeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The <strong>UpdateEgressProxyIpPoolAttribute</strong> operation is asynchronous. After the operation is called, the attributes of the egress proxy IP address pool are not immediately updated, and the backend update task is still in progress. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the status of the egress proxy IP address pool:</p>
     * <ul>
     * <li>If the egress proxy IP address pool is in the <strong>Configuring</strong> state, the attributes are being updated.</li>
     * <li>If the egress proxy IP address pool is in the <strong>Available</strong> state, the attributes are updated.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the attributes of an egress proxy IP address pool.</p>
     * 
     * @param request UpdateEgressProxyIpPoolAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEgressProxyIpPoolAttributeResponse
     */
    public UpdateEgressProxyIpPoolAttributeResponse updateEgressProxyIpPoolAttributeWithOptions(UpdateEgressProxyIpPoolAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolId)) {
            body.put("EgressProxyIpPoolId", request.egressProxyIpPoolId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolName)) {
            body.put("EgressProxyIpPoolName", request.egressProxyIpPoolName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hashFactor)) {
            body.put("HashFactor", request.hashFactor);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hashHeaderName)) {
            body.put("HashHeaderName", request.hashHeaderName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduler)) {
            body.put("Scheduler", request.scheduler);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEgressProxyIpPoolAttribute"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEgressProxyIpPoolAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p>The <strong>UpdateEgressProxyIpPoolAttribute</strong> operation is asynchronous. After the operation is called, the attributes of the egress proxy IP address pool are not immediately updated, and the backend update task is still in progress. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the status of the egress proxy IP address pool:</p>
     * <ul>
     * <li>If the egress proxy IP address pool is in the <strong>Configuring</strong> state, the attributes are being updated.</li>
     * <li>If the egress proxy IP address pool is in the <strong>Available</strong> state, the attributes are updated.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the attributes of an egress proxy IP address pool.</p>
     * 
     * @param request UpdateEgressProxyIpPoolAttributeRequest
     * @return UpdateEgressProxyIpPoolAttributeResponse
     */
    public UpdateEgressProxyIpPoolAttributeResponse updateEgressProxyIpPoolAttribute(UpdateEgressProxyIpPoolAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateEgressProxyIpPoolAttributeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to update the attributes of an egress rule group, take note of the following items:</p>
     * <ul>
     * <li>The <strong>UpdateEgressProxyRuleGroupAttribute</strong> operation is asynchronous. After you send the request, the system returns a request ID, but the attributes of the egress rule group are not immediately updated. The update task is still running in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Configuring</strong> state, the rule group is being updated.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rule group is updated.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the attributes of an egress rule group.</p>
     * 
     * @param request UpdateEgressProxyRuleGroupAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEgressProxyRuleGroupAttributeResponse
     */
    public UpdateEgressProxyRuleGroupAttributeResponse updateEgressProxyRuleGroupAttributeWithOptions(UpdateEgressProxyRuleGroupAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyIpPoolId)) {
            body.put("EgressProxyIpPoolId", request.egressProxyIpPoolId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupId)) {
            body.put("EgressProxyRuleGroupId", request.egressProxyRuleGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupName)) {
            body.put("EgressProxyRuleGroupName", request.egressProxyRuleGroupName);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.forwardPolicy)) {
            bodyFlat.put("ForwardPolicy", request.forwardPolicy);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEgressProxyRuleGroupAttribute"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEgressProxyRuleGroupAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to update the attributes of an egress rule group, take note of the following items:</p>
     * <ul>
     * <li>The <strong>UpdateEgressProxyRuleGroupAttribute</strong> operation is asynchronous. After you send the request, the system returns a request ID, but the attributes of the egress rule group are not immediately updated. The update task is still running in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Configuring</strong> state, the rule group is being updated.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rule group is updated.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the attributes of an egress rule group.</p>
     * 
     * @param request UpdateEgressProxyRuleGroupAttributeRequest
     * @return UpdateEgressProxyRuleGroupAttributeResponse
     */
    public UpdateEgressProxyRuleGroupAttributeResponse updateEgressProxyRuleGroupAttribute(UpdateEgressProxyRuleGroupAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateEgressProxyRuleGroupAttributeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to batch update the attributes of existing egress rules in a specified egress rule group, note the following items:</p>
     * <ul>
     * <li>When you modify matching conditions, use AddConditions to add conditions and RemoveConditions to remove conditions.</li>
     * <li>When you modify the priority (Priority), the priorities of rules in the same effective stage of the same egress rule group must be unique. Valid values: 1 to 1000. A smaller value indicates a higher priority.</li>
     * <li>This operation is asynchronous. After the system returns a request ID, the modification task continues to run in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Configuring</strong> state, the rules are being modified.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rules are successfully modified.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the attributes of egress proxy rules in batches.</p>
     * 
     * @param request UpdateEgressProxyRulesAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEgressProxyRulesAttributeResponse
     */
    public UpdateEgressProxyRulesAttributeResponse updateEgressProxyRulesAttributeWithOptions(UpdateEgressProxyRulesAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("DryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRuleGroupId)) {
            body.put("EgressProxyRuleGroupId", request.egressProxyRuleGroupId);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.egressProxyRules)) {
            bodyFlat.put("EgressProxyRules", request.egressProxyRules);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEgressProxyRulesAttribute"),
            new TeaPair("version", "2026-07-15"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEgressProxyRulesAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to batch update the attributes of existing egress rules in a specified egress rule group, note the following items:</p>
     * <ul>
     * <li>When you modify matching conditions, use AddConditions to add conditions and RemoveConditions to remove conditions.</li>
     * <li>When you modify the priority (Priority), the priorities of rules in the same effective stage of the same egress rule group must be unique. Valid values: 1 to 1000. A smaller value indicates a higher priority.</li>
     * <li>This operation is asynchronous. After the system returns a request ID, the modification task continues to run in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Configuring</strong> state, the rules are being modified.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rules are successfully modified.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the attributes of egress proxy rules in batches.</p>
     * 
     * @param request UpdateEgressProxyRulesAttributeRequest
     * @return UpdateEgressProxyRulesAttributeResponse
     */
    public UpdateEgressProxyRulesAttributeResponse updateEgressProxyRulesAttribute(UpdateEgressProxyRulesAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateEgressProxyRulesAttributeWithOptions(request, runtime);
    }
}
