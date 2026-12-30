// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210;

import com.aliyun.tea.*;
import com.aliyun.modelstudio20260210.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        final String __userAgentInitialEndpoint = super._endpoint;
        this._productId = "ModelStudio";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("modelstudio", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <b>summary</b> : 
     * <p>Creates an account and directly adds a member.</p>
     * 
     * @param request AddOrganizationMemberRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddOrganizationMemberResponse
     */
    public AddOrganizationMemberResponse addOrganizationMemberWithOptions(AddOrganizationMemberRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountName)) {
            query.put("AccountName", request.accountName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgRoleCode)) {
            query.put("OrgRoleCode", request.orgRoleCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.specType)) {
            query.put("SpecType", request.specType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddOrganizationMember"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/organization/member-additions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddOrganizationMemberResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an account and directly adds a member.</p>
     * 
     * @param request AddOrganizationMemberRequest
     * @return AddOrganizationMemberResponse
     */
    public AddOrganizationMemberResponse addOrganizationMember(AddOrganizationMemberRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.addOrganizationMemberWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Assigns seats to member accounts in batches.</p>
     * 
     * @param request BatchAssignSeatsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchAssignSeatsResponse
     */
    public BatchAssignSeatsResponse batchAssignSeatsWithOptions(BatchAssignSeatsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountIds)) {
            query.put("AccountIds", request.accountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.locale)) {
            query.put("Locale", request.locale);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.seatType)) {
            query.put("SeatType", request.seatType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchAssignSeats"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/subscription/seat-assignments"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchAssignSeatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Assigns seats to member accounts in batches.</p>
     * 
     * @param request BatchAssignSeatsRequest
     * @return BatchAssignSeatsResponse
     */
    public BatchAssignSeatsResponse batchAssignSeats(BatchAssignSeatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchAssignSeatsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes member-level seats in bulk.</p>
     * 
     * @param tmpReq BatchRevokeSeatsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchRevokeSeatsResponse
     */
    public BatchRevokeSeatsResponse batchRevokeSeatsWithOptions(BatchRevokeSeatsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        BatchRevokeSeatsShrinkRequest request = new BatchRevokeSeatsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.items)) {
            request.itemsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.items, "Items", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.itemsShrink)) {
            query.put("Items", request.itemsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.locale)) {
            query.put("Locale", request.locale);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchRevokeSeats"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/subscription/seat-revocations"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchRevokeSeatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes member-level seats in bulk.</p>
     * 
     * @param request BatchRevokeSeatsRequest
     * @return BatchRevokeSeatsResponse
     */
    public BatchRevokeSeatsResponse batchRevokeSeats(BatchRevokeSeatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchRevokeSeatsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an API key as an authentication credential before you use large models or applications in Alibaba Cloud Model Studio.</p>
     * 
     * @param request CreateApiKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateApiKeyResponse
     */
    public CreateApiKeyResponse createApiKeyWithOptions(CreateApiKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.auth)) {
            body.put("auth", request.auth);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateApiKey"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/apikeys"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateApiKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an API key as an authentication credential before you use large models or applications in Alibaba Cloud Model Studio.</p>
     * 
     * @param request CreateApiKeyRequest
     * @return CreateApiKeyResponse
     */
    public CreateApiKeyResponse createApiKey(CreateApiKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createApiKeyWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>A user can have only one valid invitation link.
     * If the user already has a valid invitation link, this operation returns the existing link.
     * To create a new link, call the RevokeTokenPlanInviteLink operation to invalidate the current link.
     * This operation returns only the generated token. The invitation link is concatenated in the following format: <code>https://{host}/accept-invite?token=[token]&amp;orgId=[orgId]</code>.</p>
     * <ul>
     * <li>For the China site, the host is tokenplan-enterprise.bailian.aliyunportal.com.</li>
     * <li>For the international site, the host is tokenplan-enterprise.modelstudio.aliyunportal.com.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an invitation link for a TokenPlan member.</p>
     * 
     * @param request CreateTokenPlanInviteLinkRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateTokenPlanInviteLinkResponse
     */
    public CreateTokenPlanInviteLinkResponse createTokenPlanInviteLinkWithOptions(CreateTokenPlanInviteLinkRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expireType)) {
            query.put("ExpireType", request.expireType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ssoSource)) {
            query.put("SsoSource", request.ssoSource);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateTokenPlanInviteLink"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/invite/link/create"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateTokenPlanInviteLinkResponse());
    }

    /**
     * <b>description</b> :
     * <p>A user can have only one valid invitation link.
     * If the user already has a valid invitation link, this operation returns the existing link.
     * To create a new link, call the RevokeTokenPlanInviteLink operation to invalidate the current link.
     * This operation returns only the generated token. The invitation link is concatenated in the following format: <code>https://{host}/accept-invite?token=[token]&amp;orgId=[orgId]</code>.</p>
     * <ul>
     * <li>For the China site, the host is tokenplan-enterprise.bailian.aliyunportal.com.</li>
     * <li>For the international site, the host is tokenplan-enterprise.modelstudio.aliyunportal.com.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an invitation link for a TokenPlan member.</p>
     * 
     * @param request CreateTokenPlanInviteLinkRequest
     * @return CreateTokenPlanInviteLinkResponse
     */
    public CreateTokenPlanInviteLinkResponse createTokenPlanInviteLink(CreateTokenPlanInviteLinkRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createTokenPlanInviteLinkWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a UAC API key.</p>
     * 
     * @param request CreateTokenPlanKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateTokenPlanKeyResponse
     */
    public CreateTokenPlanKeyResponse createTokenPlanKeyWithOptions(CreateTokenPlanKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountId)) {
            query.put("AccountId", request.accountId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateTokenPlanKey"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/api-keys"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateTokenPlanKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a UAC API key.</p>
     * 
     * @param request CreateTokenPlanKeyRequest
     * @return CreateTokenPlanKeyResponse
     */
    public CreateTokenPlanKeyResponse createTokenPlanKey(CreateTokenPlanKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createTokenPlanKeyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a workspace.</p>
     * 
     * @param request CreateWorkspaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateWorkspaceResponse
     */
    public CreateWorkspaceResponse createWorkspaceWithOptions(CreateWorkspaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.serviceSite)) {
            query.put("serviceSite", request.serviceSite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceName)) {
            query.put("workspaceName", request.workspaceName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateWorkspace"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/workspaces"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a workspace.</p>
     * 
     * @param request CreateWorkspaceRequest
     * @return CreateWorkspaceResponse
     */
    public CreateWorkspaceResponse createWorkspace(CreateWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createWorkspaceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an authentication API key.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteApiKeyResponse
     */
    public DeleteApiKeyResponse deleteApiKeyWithOptions(String apiKeyId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteApiKey"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/apikeys/" + com.aliyun.openapiutil.Client.getEncodeParam(apiKeyId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteApiKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an authentication API key.</p>
     * @return DeleteApiKeyResponse
     */
    public DeleteApiKeyResponse deleteApiKey(String apiKeyId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteApiKeyWithOptions(apiKeyId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can delete a workspace only if it meets the following conditional requirements:</p>
     * <ol>
     * <li>The workspace is not the default workspace.</li>
     * <li>The workspace is not used to purchase other services, such as AMB.</li>
     * <li>The workspace is not granted to Resource Access Management (RAM) users or RAM roles in permission management.</li>
     * <li>No resources exist in the workspace, such as API keys, model deployments, or knowledge bases.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Deletes a workspace.</p>
     * 
     * @param request DeleteWorkspaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteWorkspaceResponse
     */
    public DeleteWorkspaceResponse deleteWorkspaceWithOptions(String workspaceId, DeleteWorkspaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteWorkspace"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspaceId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteWorkspaceResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can delete a workspace only if it meets the following conditional requirements:</p>
     * <ol>
     * <li>The workspace is not the default workspace.</li>
     * <li>The workspace is not used to purchase other services, such as AMB.</li>
     * <li>The workspace is not granted to Resource Access Management (RAM) users or RAM roles in permission management.</li>
     * <li>No resources exist in the workspace, such as API keys, model deployments, or knowledge bases.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Deletes a workspace.</p>
     * 
     * @param request DeleteWorkspaceRequest
     * @return DeleteWorkspaceResponse
     */
    public DeleteWorkspaceResponse deleteWorkspace(String workspaceId, DeleteWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteWorkspaceWithOptions(workspaceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You cannot disable an API key repeatedly.</p>
     * 
     * <b>summary</b> : 
     * <p>Disables an API key.</p>
     * 
     * @param request DisableApiKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableApiKeyResponse
     */
    public DisableApiKeyResponse disableApiKeyWithOptions(String apiKeyId, DisableApiKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableApiKey"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/apikeys/" + com.aliyun.openapiutil.Client.getEncodeParam(apiKeyId) + "/disable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableApiKeyResponse());
    }

    /**
     * <b>description</b> :
     * <p>You cannot disable an API key repeatedly.</p>
     * 
     * <b>summary</b> : 
     * <p>Disables an API key.</p>
     * 
     * @param request DisableApiKeyRequest
     * @return DisableApiKeyResponse
     */
    public DisableApiKeyResponse disableApiKey(String apiKeyId, DisableApiKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableApiKeyWithOptions(apiKeyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation performs a shutdown of log delivery of audit logs or inference logs for all models in a specified workspace.</p>
     * <h3>Before you begin</h3>
     * <p>The identity used to invoke the operation must have access permissions to the target workspace. Before the shutdown of audit logs, you must first perform a shutdown of inference logs for the same workspace.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Currently, only <code>resourceType=model</code> and <code>resourceId=all</code> are supported.</li>
     * <li>If both audit logs and inference logs are enabled, invoke this operation with <code>telemetryType=InferenceLog</code> first, and then invoke it with <code>telemetryType=AuditLog</code>.</li>
     * <li>Repeated invocations with the same configuration after shutdown do not update the configuration again. However, concurrent changes may still return a fault indicating that status changes are too frequent.</li>
     * <li>This operation performs a shutdown of the log delivery configuration. The retention of historical logs is managed by the data retention policy in Simple Log Service.</li>
     * <li>After a successful invocation, you can query the configuration by using <code>GetTelemetrySettings</code>. To re-enable the configuration, invoke <code>EnableTelemetry</code>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs a shutdown of log delivery of audit logs or inference logs for all models in a specified workspace.</p>
     * 
     * @param request DisableTelemetryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableTelemetryResponse
     */
    public DisableTelemetryResponse disableTelemetryWithOptions(DisableTelemetryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.locale)) {
            query.put("locale", request.locale);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("resourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.telemetryType)) {
            query.put("telemetryType", request.telemetryType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableTelemetry"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/telemetry-settings/disable"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableTelemetryResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation performs a shutdown of log delivery of audit logs or inference logs for all models in a specified workspace.</p>
     * <h3>Before you begin</h3>
     * <p>The identity used to invoke the operation must have access permissions to the target workspace. Before the shutdown of audit logs, you must first perform a shutdown of inference logs for the same workspace.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Currently, only <code>resourceType=model</code> and <code>resourceId=all</code> are supported.</li>
     * <li>If both audit logs and inference logs are enabled, invoke this operation with <code>telemetryType=InferenceLog</code> first, and then invoke it with <code>telemetryType=AuditLog</code>.</li>
     * <li>Repeated invocations with the same configuration after shutdown do not update the configuration again. However, concurrent changes may still return a fault indicating that status changes are too frequent.</li>
     * <li>This operation performs a shutdown of the log delivery configuration. The retention of historical logs is managed by the data retention policy in Simple Log Service.</li>
     * <li>After a successful invocation, you can query the configuration by using <code>GetTelemetrySettings</code>. To re-enable the configuration, invoke <code>EnableTelemetry</code>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs a shutdown of log delivery of audit logs or inference logs for all models in a specified workspace.</p>
     * 
     * @param request DisableTelemetryRequest
     * @return DisableTelemetryResponse
     */
    public DisableTelemetryResponse disableTelemetry(DisableTelemetryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.disableTelemetryWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You cannot enable an API key multiple times.</p>
     * 
     * <b>summary</b> : 
     * <p>Enables an API key.</p>
     * 
     * @param request EnableApiKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableApiKeyResponse
     */
    public EnableApiKeyResponse enableApiKeyWithOptions(String apiKeyId, EnableApiKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableApiKey"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/apikeys/" + com.aliyun.openapiutil.Client.getEncodeParam(apiKeyId) + "/enable"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableApiKeyResponse());
    }

    /**
     * <b>description</b> :
     * <p>You cannot enable an API key multiple times.</p>
     * 
     * <b>summary</b> : 
     * <p>Enables an API key.</p>
     * 
     * @param request EnableApiKeyRequest
     * @return EnableApiKeyResponse
     */
    public EnableApiKeyResponse enableApiKey(String apiKeyId, EnableApiKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enableApiKeyWithOptions(apiKeyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>Make sure that you fully understand the <a href="https://www.alibabacloud.com/help/en/sls/billing-overview/">Billable methods and pricing</a> of Simple Log Service before you invoke this operation.</em>*
     * This operation enables model log telemetry for a specified workspace and configures log delivery to a log storage instance after initialization.
     * The following telemetry types are supported:</p>
     * <ul>
     * <li><strong>Model audit logs</strong>: Records information such as the request identity, model name, duration, invocation status, and usage of model invocations.</li>
     * <li><strong>Model inference logs</strong>: Records the input and output information of model invocations.</li>
     * </ul>
     * <h3>Before you begin</h3>
     * <ol>
     * <li>Simple Log Service is activated, and the service-linked role for Simple Log Service is authorized.</li>
     * <li>The caller has access permissions to the target workspace.</li>
     * <li>You have called <code>InitTelemetryStoreInstance</code> to initialize the storage instance for the corresponding log type, and confirmed that <code>instanceStatus</code> is <code>Ready</code> by calling <code>GetTelemetryStoreInstance</code>.</li>
     * <li>Before enabling inference logs, you must first enable audit logs for the same workspace.
     * The mapping between the log types of this operation and the storage instance operations is as follows:<table>
     * <thead>
     * <tr>
     * <th><code>telemetryType</code> of this operation</th>
     * <th><code>serviceType</code> of the storage instance operation</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>AuditLog</code></td>
     * <td><code>ModelAuditLog</code></td>
     * </tr>
     * <tr>
     * <td><code>InferenceLog</code></td>
     * <td><code>ModelInferenceLog</code></td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ol>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Currently, log delivery can only be enabled for all models in the target workspace. <code>resourceType</code> must be set to <code>model</code>, and <code>resourceId</code> must be set to <code>all</code>.</li>
     * <li>You must call this operation separately to enable audit logs and inference logs.</li>
     * <li>Repeated calls with the same configuration that is already enabled do not update the configuration again. Concurrent changes may still return an error indicating that the status changes too frequently.</li>
     * <li>After a successful call, you can query the telemetry settings by calling <code>GetTelemetrySettings</code> and disable log delivery by calling <code>DisableTelemetry</code>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Enables audit or inference log delivery for all models in a specified workspace.</p>
     * 
     * @param request EnableTelemetryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableTelemetryResponse
     */
    public EnableTelemetryResponse enableTelemetryWithOptions(EnableTelemetryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.locale)) {
            query.put("locale", request.locale);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("resourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.telemetryType)) {
            query.put("telemetryType", request.telemetryType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableTelemetry"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/telemetry-settings/enable"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableTelemetryResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>Make sure that you fully understand the <a href="https://www.alibabacloud.com/help/en/sls/billing-overview/">Billable methods and pricing</a> of Simple Log Service before you invoke this operation.</em>*
     * This operation enables model log telemetry for a specified workspace and configures log delivery to a log storage instance after initialization.
     * The following telemetry types are supported:</p>
     * <ul>
     * <li><strong>Model audit logs</strong>: Records information such as the request identity, model name, duration, invocation status, and usage of model invocations.</li>
     * <li><strong>Model inference logs</strong>: Records the input and output information of model invocations.</li>
     * </ul>
     * <h3>Before you begin</h3>
     * <ol>
     * <li>Simple Log Service is activated, and the service-linked role for Simple Log Service is authorized.</li>
     * <li>The caller has access permissions to the target workspace.</li>
     * <li>You have called <code>InitTelemetryStoreInstance</code> to initialize the storage instance for the corresponding log type, and confirmed that <code>instanceStatus</code> is <code>Ready</code> by calling <code>GetTelemetryStoreInstance</code>.</li>
     * <li>Before enabling inference logs, you must first enable audit logs for the same workspace.
     * The mapping between the log types of this operation and the storage instance operations is as follows:<table>
     * <thead>
     * <tr>
     * <th><code>telemetryType</code> of this operation</th>
     * <th><code>serviceType</code> of the storage instance operation</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>AuditLog</code></td>
     * <td><code>ModelAuditLog</code></td>
     * </tr>
     * <tr>
     * <td><code>InferenceLog</code></td>
     * <td><code>ModelInferenceLog</code></td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ol>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Currently, log delivery can only be enabled for all models in the target workspace. <code>resourceType</code> must be set to <code>model</code>, and <code>resourceId</code> must be set to <code>all</code>.</li>
     * <li>You must call this operation separately to enable audit logs and inference logs.</li>
     * <li>Repeated calls with the same configuration that is already enabled do not update the configuration again. Concurrent changes may still return an error indicating that the status changes too frequently.</li>
     * <li>After a successful call, you can query the telemetry settings by calling <code>GetTelemetrySettings</code> and disable log delivery by calling <code>DisableTelemetry</code>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Enables audit or inference log delivery for all models in a specified workspace.</p>
     * 
     * @param request EnableTelemetryRequest
     * @return EnableTelemetryResponse
     */
    public EnableTelemetryResponse enableTelemetry(EnableTelemetryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.enableTelemetryWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information about a specified API key.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetApiKeyResponse
     */
    public GetApiKeyResponse getApiKeyWithOptions(String apiKeyId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetApiKey"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/apikeys/" + com.aliyun.openapiutil.Client.getEncodeParam(apiKeyId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetApiKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information about a specified API key.</p>
     * @return GetApiKeyResponse
     */
    public GetApiKeyResponse getApiKey(String apiKeyId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getApiKeyWithOptions(apiKeyId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the billing overview.</p>
     * 
     * @param tmpReq GetBillingOverviewRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBillingOverviewResponse
     */
    public GetBillingOverviewResponse getBillingOverviewWithOptions(GetBillingOverviewRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetBillingOverviewShrinkRequest request = new GetBillingOverviewShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filter)) {
            request.filterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filter, "filter", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.groupBy)) {
            request.groupByShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.groupBy, "groupBy", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.timePeriod)) {
            request.timePeriodShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.timePeriod, "timePeriod", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billMonth)) {
            query.put("billMonth", request.billMonth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterShrink)) {
            query.put("filter", request.filterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.granularity)) {
            query.put("granularity", request.granularity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupByShrink)) {
            query.put("groupBy", request.groupByShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.locale)) {
            query.put("locale", request.locale);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("regionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timePeriodShrink)) {
            query.put("timePeriod", request.timePeriodShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topNum)) {
            query.put("topNum", request.topNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zeroFilter)) {
            query.put("zeroFilter", request.zeroFilter);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBillingOverview"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/billing/overview"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBillingOverviewResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the billing overview.</p>
     * 
     * @param request GetBillingOverviewRequest
     * @return GetBillingOverviewResponse
     */
    public GetBillingOverviewResponse getBillingOverview(GetBillingOverviewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getBillingOverviewWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries billing trends.</p>
     * 
     * @param tmpReq GetBillingTrendRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBillingTrendResponse
     */
    public GetBillingTrendResponse getBillingTrendWithOptions(GetBillingTrendRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetBillingTrendShrinkRequest request = new GetBillingTrendShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filter)) {
            request.filterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filter, "filter", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.groupBy)) {
            request.groupByShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.groupBy, "groupBy", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.timePeriod)) {
            request.timePeriodShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.timePeriod, "timePeriod", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filterShrink)) {
            query.put("filter", request.filterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.granularity)) {
            query.put("granularity", request.granularity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupByShrink)) {
            query.put("groupBy", request.groupByShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeHistoryPeriod)) {
            query.put("includeHistoryPeriod", request.includeHistoryPeriod);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.locale)) {
            query.put("locale", request.locale);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("regionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timePeriodShrink)) {
            query.put("timePeriod", request.timePeriodShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topNum)) {
            query.put("topNum", request.topNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zeroFilter)) {
            query.put("zeroFilter", request.zeroFilter);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBillingTrend"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/billing/trend"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBillingTrendResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries billing trends.</p>
     * 
     * @param request GetBillingTrendRequest
     * @return GetBillingTrendResponse
     */
    public GetBillingTrendResponse getBillingTrend(GetBillingTrendRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getBillingTrendWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified organization by using the organization ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a specified organization.</p>
     * 
     * @param request GetOrganizationRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOrganizationResponse
     */
    public GetOrganizationResponse getOrganizationWithOptions(GetOrganizationRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOrganization"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/organization"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOrganizationResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified organization by using the organization ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details of a specified organization.</p>
     * 
     * @param request GetOrganizationRequest
     * @return GetOrganizationResponse
     */
    public GetOrganizationResponse getOrganization(GetOrganizationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getOrganizationWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the statistics information of organization members, including the total number of members, the number of administrators, the number of regular members, the number of members with allocated seats, and the number of members without allocated seats.</p>
     * 
     * @param request GetOrganizationMemberSeatStatsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOrganizationMemberSeatStatsResponse
     */
    public GetOrganizationMemberSeatStatsResponse getOrganizationMemberSeatStatsWithOptions(GetOrganizationMemberSeatStatsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOrganizationMemberSeatStats"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/organization/member-seat-stats"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOrganizationMemberSeatStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the statistics information of organization members, including the total number of members, the number of administrators, the number of regular members, the number of members with allocated seats, and the number of members without allocated seats.</p>
     * 
     * @param request GetOrganizationMemberSeatStatsRequest
     * @return GetOrganizationMemberSeatStatsResponse
     */
    public GetOrganizationMemberSeatStatsResponse getOrganizationMemberSeatStats(GetOrganizationMemberSeatStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getOrganizationMemberSeatStatsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on seat details with paging.</p>
     * 
     * @param request GetSubscriptionSeatDetailsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSubscriptionSeatDetailsResponse
     */
    public GetSubscriptionSeatDetailsResponse getSubscriptionSeatDetailsWithOptions(GetSubscriptionSeatDetailsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instanceCode)) {
            query.put("InstanceCode", request.instanceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryAssigned)) {
            query.put("QueryAssigned", request.queryAssigned);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.seatId)) {
            query.put("SeatId", request.seatId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.seatType)) {
            query.put("SeatType", request.seatType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statusList)) {
            query.put("StatusList", request.statusList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSubscriptionSeatDetails"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/subscription/seat-detail"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSubscriptionSeatDetailsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on seat details with paging.</p>
     * 
     * @param request GetSubscriptionSeatDetailsRequest
     * @return GetSubscriptionSeatDetailsResponse
     */
    public GetSubscriptionSeatDetailsResponse getSubscriptionSeatDetails(GetSubscriptionSeatDetailsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSubscriptionSeatDetailsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the member and seat count information for member management.</p>
     * 
     * @param request GetSubscriptionStatsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSubscriptionStatsResponse
     */
    public GetSubscriptionStatsResponse getSubscriptionStatsWithOptions(GetSubscriptionStatsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSubscriptionStats"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/subscription/stats"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSubscriptionStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the member and seat count information for member management.</p>
     * 
     * @param request GetSubscriptionStatsRequest
     * @return GetSubscriptionStatsResponse
     */
    public GetSubscriptionStatsResponse getSubscriptionStats(GetSubscriptionStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSubscriptionStatsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation queries the observability configurations for model audit logs or inference logs of the current account.</p>
     * <h3>Query scope</h3>
     * <ul>
     * <li>resourceType currently supports only <code>model</code>. resourceIds currently supports only <code>[&quot;all&quot;]</code>.</li>
     * <li>If a sub-workspace ID is used, only the configurations of that workspace are returned.</li>
     * <li>If a main workspace ID is used, configurations of multiple workspaces under the account may be returned. Refer to the workspaceId in each record.</li>
     * <li>Use telemetryType=AuditLog to query audit logs and telemetryType=InferenceLog to query inference logs.</li>
     * </ul>
     * <h3>Result description</h3>
     * <p>This operation returns the saved observability settings. It does not perform storage initialization or toggle operations, nor does it check the actual delivery status of Simple Log Service (SLS) or CloudMonitor (CMS) in real time. If no matching configuration is found, data: [] is returned. An empty array is not equivalent to returning a <code>disable</code> record.
     * telemetryStatus=<code>enable</code> indicates that the configuration is enabled, and <code>disable</code> indicates that the configuration is disabled. To verify the storage readiness, call GetTelemetryStoreInstance.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the observability settings for model audit logs or inference logs of the current account.</p>
     * 
     * @param tmpReq GetTelemetrySettingsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTelemetrySettingsResponse
     */
    public GetTelemetrySettingsResponse getTelemetrySettingsWithOptions(GetTelemetrySettingsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetTelemetrySettingsShrinkRequest request = new GetTelemetrySettingsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resourceIds)) {
            request.resourceIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resourceIds, "resourceIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.locale)) {
            query.put("locale", request.locale);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceIdsShrink)) {
            query.put("resourceIds", request.resourceIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.telemetryType)) {
            query.put("telemetryType", request.telemetryType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTelemetrySettings"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/telemetry-settings"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTelemetrySettingsResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation queries the observability configurations for model audit logs or inference logs of the current account.</p>
     * <h3>Query scope</h3>
     * <ul>
     * <li>resourceType currently supports only <code>model</code>. resourceIds currently supports only <code>[&quot;all&quot;]</code>.</li>
     * <li>If a sub-workspace ID is used, only the configurations of that workspace are returned.</li>
     * <li>If a main workspace ID is used, configurations of multiple workspaces under the account may be returned. Refer to the workspaceId in each record.</li>
     * <li>Use telemetryType=AuditLog to query audit logs and telemetryType=InferenceLog to query inference logs.</li>
     * </ul>
     * <h3>Result description</h3>
     * <p>This operation returns the saved observability settings. It does not perform storage initialization or toggle operations, nor does it check the actual delivery status of Simple Log Service (SLS) or CloudMonitor (CMS) in real time. If no matching configuration is found, data: [] is returned. An empty array is not equivalent to returning a <code>disable</code> record.
     * telemetryStatus=<code>enable</code> indicates that the configuration is enabled, and <code>disable</code> indicates that the configuration is disabled. To verify the storage readiness, call GetTelemetryStoreInstance.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the observability settings for model audit logs or inference logs of the current account.</p>
     * 
     * @param request GetTelemetrySettingsRequest
     * @return GetTelemetrySettingsResponse
     */
    public GetTelemetrySettingsResponse getTelemetrySettings(GetTelemetrySettingsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTelemetrySettingsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the activation status of Simple Log Service and the observability storage instance status for the log type associated with the current account. This operation does not create a new observability storage instance or enable log delivery for the workspace.</p>
     * <h3>Prerequisites and sharing scope</h3>
     * <ul>
     * <li>The caller has workspace access permissions and has completed the authorization of the service-linked role for Simple Log Service.</li>
     * <li>Model log storage instances are shared by account, current service region, and log type. The <code>workspaceId</code> is used for authentication and call context, and does not mean that each workspace has an independent storage instance.</li>
     * <li><code>serviceType=ModelAuditLog</code> corresponds to model audit logs. <code>ModelInferenceLog</code> corresponds to model inference logs.</li>
     * </ul>
     * <h3>Response status</h3>
     * <p>If Simple Log Service is not activated, the operation can still return <code>success=true</code> and <code>serviceOpenStatus=false</code>. In this case, the instance status and instance information may be empty. Activate Simple Log Service first.
     * If Simple Log Service is activated, determine the instance status based on <code>instanceStatus</code>:</p>
     * <table>
     * <thead>
     * <tr>
     * <th>instanceStatus</th>
     * <th>Meaning</th>
     * <th>Recommended action</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>NotExist</code></td>
     * <td>No storage instance is found.</td>
     * <td>Call <code>InitTelemetryStoreInstance</code> to initialize the instance.</td>
     * </tr>
     * <tr>
     * <td><code>NotReady</code></td>
     * <td>The instance is being initialized or is temporarily unavailable for queries.</td>
     * <td>Retry the query later.</td>
     * </tr>
     * <tr>
     * <td><code>Ready</code></td>
     * <td>The storage instance is ready.</td>
     * <td>Call <code>EnableTelemetry</code> to enable log delivery.</td>
     * </tr>
     * <tr>
     * <td><code>success=true</code> only indicates that the current query is successful. It does not mean that the instance is ready or that log delivery is enabled. To check the log delivery switch, call <code>GetTelemetrySettings</code>.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Queries the service activation status and observability storage instance status for the log type associated with the current account.</p>
     * 
     * @param request GetTelemetryStoreInstanceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTelemetryStoreInstanceResponse
     */
    public GetTelemetryStoreInstanceResponse getTelemetryStoreInstanceWithOptions(GetTelemetryStoreInstanceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.locale)) {
            query.put("locale", request.locale);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceType)) {
            query.put("serviceType", request.serviceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTelemetryStoreInstance"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/telemetry-store-instances"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTelemetryStoreInstanceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the activation status of Simple Log Service and the observability storage instance status for the log type associated with the current account. This operation does not create a new observability storage instance or enable log delivery for the workspace.</p>
     * <h3>Prerequisites and sharing scope</h3>
     * <ul>
     * <li>The caller has workspace access permissions and has completed the authorization of the service-linked role for Simple Log Service.</li>
     * <li>Model log storage instances are shared by account, current service region, and log type. The <code>workspaceId</code> is used for authentication and call context, and does not mean that each workspace has an independent storage instance.</li>
     * <li><code>serviceType=ModelAuditLog</code> corresponds to model audit logs. <code>ModelInferenceLog</code> corresponds to model inference logs.</li>
     * </ul>
     * <h3>Response status</h3>
     * <p>If Simple Log Service is not activated, the operation can still return <code>success=true</code> and <code>serviceOpenStatus=false</code>. In this case, the instance status and instance information may be empty. Activate Simple Log Service first.
     * If Simple Log Service is activated, determine the instance status based on <code>instanceStatus</code>:</p>
     * <table>
     * <thead>
     * <tr>
     * <th>instanceStatus</th>
     * <th>Meaning</th>
     * <th>Recommended action</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>NotExist</code></td>
     * <td>No storage instance is found.</td>
     * <td>Call <code>InitTelemetryStoreInstance</code> to initialize the instance.</td>
     * </tr>
     * <tr>
     * <td><code>NotReady</code></td>
     * <td>The instance is being initialized or is temporarily unavailable for queries.</td>
     * <td>Retry the query later.</td>
     * </tr>
     * <tr>
     * <td><code>Ready</code></td>
     * <td>The storage instance is ready.</td>
     * <td>Call <code>EnableTelemetry</code> to enable log delivery.</td>
     * </tr>
     * <tr>
     * <td><code>success=true</code> only indicates that the current query is successful. It does not mean that the instance is ready or that log delivery is enabled. To check the log delivery switch, call <code>GetTelemetrySettings</code>.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Queries the service activation status and observability storage instance status for the log type associated with the current account.</p>
     * 
     * @param request GetTelemetryStoreInstanceRequest
     * @return GetTelemetryStoreInstanceResponse
     */
    public GetTelemetryStoreInstanceResponse getTelemetryStoreInstance(GetTelemetryStoreInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTelemetryStoreInstanceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the account information from the TokenPlan management platform when logged on.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details and organization information of a TokenPlan account.</p>
     * 
     * @param request GetTokenPlanAccountDetailRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTokenPlanAccountDetailResponse
     */
    public GetTokenPlanAccountDetailResponse getTokenPlanAccountDetailWithOptions(GetTokenPlanAccountDetailRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTokenPlanAccountDetail"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/account"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTokenPlanAccountDetailResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the account information from the TokenPlan management platform when logged on.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the details and organization information of a TokenPlan account.</p>
     * 
     * @param request GetTokenPlanAccountDetailRequest
     * @return GetTokenPlanAccountDetailResponse
     */
    public GetTokenPlanAccountDetailResponse getTokenPlanAccountDetail(GetTokenPlanAccountDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTokenPlanAccountDetailWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation returns only the generated token and expiration time. The invitation link is concatenated in the following format: <code>https://{host}/accept-invite?token=[token]&amp;orgId=[orgId]</code>.</p>
     * <ul>
     * <li>For the China site, the host is tokenplan-enterprise.bailian.aliyunportal.com.</li>
     * <li>For the international site, the host is tokenplan-enterprise.modelstudio.aliyunportal.com.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the invitation link for a TokenPlan member.</p>
     * 
     * @param request GetTokenPlanInviteLinkRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTokenPlanInviteLinkResponse
     */
    public GetTokenPlanInviteLinkResponse getTokenPlanInviteLinkWithOptions(GetTokenPlanInviteLinkRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTokenPlanInviteLink"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/invite/link/get"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTokenPlanInviteLinkResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation returns only the generated token and expiration time. The invitation link is concatenated in the following format: <code>https://{host}/accept-invite?token=[token]&amp;orgId=[orgId]</code>.</p>
     * <ul>
     * <li>For the China site, the host is tokenplan-enterprise.bailian.aliyunportal.com.</li>
     * <li>For the international site, the host is tokenplan-enterprise.modelstudio.aliyunportal.com.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the invitation link for a TokenPlan member.</p>
     * 
     * @param request GetTokenPlanInviteLinkRequest
     * @return GetTokenPlanInviteLinkResponse
     */
    public GetTokenPlanInviteLinkResponse getTokenPlanInviteLink(GetTokenPlanInviteLinkRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTokenPlanInviteLinkWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the TokenPlan member invitation configuration.</p>
     * 
     * @param request GetTokenPlanOrgInviteConfigRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTokenPlanOrgInviteConfigResponse
     */
    public GetTokenPlanOrgInviteConfigResponse getTokenPlanOrgInviteConfigWithOptions(GetTokenPlanOrgInviteConfigRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTokenPlanOrgInviteConfig"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/invite/config/get"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTokenPlanOrgInviteConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the TokenPlan member invitation configuration.</p>
     * 
     * @param request GetTokenPlanOrgInviteConfigRequest
     * @return GetTokenPlanOrgInviteConfigResponse
     */
    public GetTokenPlanOrgInviteConfigResponse getTokenPlanOrgInviteConfig(GetTokenPlanOrgInviteConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTokenPlanOrgInviteConfigWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>Before you invoke this operation, make sure that you fully understand the <a href="https://www.alibabacloud.com/help/en/sls/billing-overview/">Billable methods and pricing</a> of Simple Log Service (SLS).</em>*
     * Initializes the observability storage instance for the specified log type of the current account. If the instance is ready, the current instance status is returned. If initialization is required, the corresponding storage resources are created or prepared. After initialization, you must invoke <code>EnableTelemetry</code> to enable log delivery for the workspace.</p>
     * <h3>Prerequisites and sharing scope</h3>
     * <ul>
     * <li>The caller has workspace access permissions and has completed the authorization of the service-linked role for Simple Log Service.</li>
     * <li>Activate Simple Log Service first. This operation does not activate Simple Log Service on your behalf.</li>
     * <li>Model log storage instances are shared by account, current service region, and log type. The <code>workspaceId</code> is used for authentication and call context, and does not mean that each workspace has an independent storage instance.</li>
     * <li><code>serviceType=ModelAuditLog</code> corresponds to model audit logs. <code>ModelInferenceLog</code> corresponds to model inference logs. The two log types must be initialized separately.</li>
     * </ul>
     * <h3>Status and What to do next</h3>
     * <p>If Simple Log Service is not activated, the operation can return a Normal response with <code>success=true</code> and <code>serviceOpenStatus=false</code>. The instance status and instance information may be empty. Activate Simple Log Service first.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>instanceStatus</th>
     * <th>Meaning</th>
     * <th>Recommended operation</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>NotExist</code></td>
     * <td>No storage instance is found.</td>
     * <td>Invoke <code>InitTelemetryStoreInstance</code> to initialize the instance.</td>
     * </tr>
     * <tr>
     * <td><code>NotReady</code></td>
     * <td>The instance is in initialization or is temporarily unqueryable.</td>
     * <td>Query again later.</td>
     * </tr>
     * <tr>
     * <td><code>Ready</code></td>
     * <td>The storage instance is ready.</td>
     * <td>Invoke <code>EnableTelemetry</code> to enable delivery.</td>
     * </tr>
     * <tr>
     * <td>Initialization may not be completed within a single invoke. If <code>NotReady</code> is returned, invoke <code>GetTelemetryStoreInstance</code> later to query the status, and then invoke <code>EnableTelemetry</code> after the status becomes <code>Ready</code>. If a ready instance already exists, repeated invokes return the existing instance status.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td><code>success=true</code> indicates that the current request is processed successfully. It does not indicate that the instance is ready or that log delivery for the workspace is enabled.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Initializes the observability storage instance for the specified log type of the current account and returns the service activation status and instance status.</p>
     * 
     * @param request InitTelemetryStoreInstanceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return InitTelemetryStoreInstanceResponse
     */
    public InitTelemetryStoreInstanceResponse initTelemetryStoreInstanceWithOptions(InitTelemetryStoreInstanceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.locale)) {
            query.put("locale", request.locale);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceType)) {
            query.put("serviceType", request.serviceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InitTelemetryStoreInstance"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/telemetry-store-instances"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InitTelemetryStoreInstanceResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>Before you invoke this operation, make sure that you fully understand the <a href="https://www.alibabacloud.com/help/en/sls/billing-overview/">Billable methods and pricing</a> of Simple Log Service (SLS).</em>*
     * Initializes the observability storage instance for the specified log type of the current account. If the instance is ready, the current instance status is returned. If initialization is required, the corresponding storage resources are created or prepared. After initialization, you must invoke <code>EnableTelemetry</code> to enable log delivery for the workspace.</p>
     * <h3>Prerequisites and sharing scope</h3>
     * <ul>
     * <li>The caller has workspace access permissions and has completed the authorization of the service-linked role for Simple Log Service.</li>
     * <li>Activate Simple Log Service first. This operation does not activate Simple Log Service on your behalf.</li>
     * <li>Model log storage instances are shared by account, current service region, and log type. The <code>workspaceId</code> is used for authentication and call context, and does not mean that each workspace has an independent storage instance.</li>
     * <li><code>serviceType=ModelAuditLog</code> corresponds to model audit logs. <code>ModelInferenceLog</code> corresponds to model inference logs. The two log types must be initialized separately.</li>
     * </ul>
     * <h3>Status and What to do next</h3>
     * <p>If Simple Log Service is not activated, the operation can return a Normal response with <code>success=true</code> and <code>serviceOpenStatus=false</code>. The instance status and instance information may be empty. Activate Simple Log Service first.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>instanceStatus</th>
     * <th>Meaning</th>
     * <th>Recommended operation</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>NotExist</code></td>
     * <td>No storage instance is found.</td>
     * <td>Invoke <code>InitTelemetryStoreInstance</code> to initialize the instance.</td>
     * </tr>
     * <tr>
     * <td><code>NotReady</code></td>
     * <td>The instance is in initialization or is temporarily unqueryable.</td>
     * <td>Query again later.</td>
     * </tr>
     * <tr>
     * <td><code>Ready</code></td>
     * <td>The storage instance is ready.</td>
     * <td>Invoke <code>EnableTelemetry</code> to enable delivery.</td>
     * </tr>
     * <tr>
     * <td>Initialization may not be completed within a single invoke. If <code>NotReady</code> is returned, invoke <code>GetTelemetryStoreInstance</code> later to query the status, and then invoke <code>EnableTelemetry</code> after the status becomes <code>Ready</code>. If a ready instance already exists, repeated invokes return the existing instance status.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td><code>success=true</code> indicates that the current request is processed successfully. It does not indicate that the instance is ready or that log delivery for the workspace is enabled.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Initializes the observability storage instance for the specified log type of the current account and returns the service activation status and instance status.</p>
     * 
     * @param request InitTelemetryStoreInstanceRequest
     * @return InitTelemetryStoreInstanceResponse
     */
    public InitTelemetryStoreInstanceResponse initTelemetryStoreInstance(InitTelemetryStoreInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.initTelemetryStoreInstanceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of API Key authentication credentials.</p>
     * 
     * @param request ListApiKeysRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListApiKeysResponse
     */
    public ListApiKeysResponse listApiKeysWithOptions(ListApiKeysRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.apiKeyId)) {
            query.put("apiKeyId", request.apiKeyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("orderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListApiKeys"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/apikeys"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListApiKeysResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of API Key authentication credentials.</p>
     * 
     * @param request ListApiKeysRequest
     * @return ListApiKeysResponse
     */
    public ListApiKeysResponse listApiKeys(ListApiKeysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listApiKeysWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the model throttling configurations for a workspace.</p>
     * 
     * @param request ListModelLimitsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListModelLimitsResponse
     */
    public ListModelLimitsResponse listModelLimitsWithOptions(ListModelLimitsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListModelLimits"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/models/limits"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListModelLimitsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the model throttling configurations for a workspace.</p>
     * 
     * @param request ListModelLimitsRequest
     * @return ListModelLimitsResponse
     */
    public ListModelLimitsResponse listModelLimits(ListModelLimitsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listModelLimitsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Specify the workspace to query by using <code>workspaceId</code> (required and cannot be empty).</li>
     * <li>Uses token-based pagination: <code>nextToken</code> is a string offset and is not required for the first page. The default value of <code>maxResults</code> is 20. If the value exceeds the upper limit, the <code>InvalidParameter.maxResults</code> error is returned.</li>
     * <li><code>authorizationScope</code> controls the query dimension: <code>AUTHORIZED</code> specifies models that are authorized for the specified action, and <code>AUTHORIZABLE</code> specifies all authorizable directories.</li>
     * <li><code>modelAction</code> specifies the authorization action dimension. Currently, only <code>INFERENCE</code> is supported. If this parameter is left empty, the default value <code>INFERENCE</code> is used.</li>
     * <li><code>filter</code> supports filtering by <code>name</code> (fuzzy match for model and name) or <code>model</code> (exact match for a single model).</li>
     * <li>Returns <code>TokenBasedPage</code>, which contains the authorization status (inference, fine-tuning, and deployment) and throttling information for each model.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries model authorizations in a workspace.</p>
     * 
     * @param request ListModelPermissionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListModelPermissionsResponse
     */
    public ListModelPermissionsResponse listModelPermissionsWithOptions(ListModelPermissionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authorizationScope)) {
            query.put("authorizationScope", request.authorizationScope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            query.put("filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelAction)) {
            query.put("modelAction", request.modelAction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListModelPermissions"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/models/permissions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListModelPermissionsResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Specify the workspace to query by using <code>workspaceId</code> (required and cannot be empty).</li>
     * <li>Uses token-based pagination: <code>nextToken</code> is a string offset and is not required for the first page. The default value of <code>maxResults</code> is 20. If the value exceeds the upper limit, the <code>InvalidParameter.maxResults</code> error is returned.</li>
     * <li><code>authorizationScope</code> controls the query dimension: <code>AUTHORIZED</code> specifies models that are authorized for the specified action, and <code>AUTHORIZABLE</code> specifies all authorizable directories.</li>
     * <li><code>modelAction</code> specifies the authorization action dimension. Currently, only <code>INFERENCE</code> is supported. If this parameter is left empty, the default value <code>INFERENCE</code> is used.</li>
     * <li><code>filter</code> supports filtering by <code>name</code> (fuzzy match for model and name) or <code>model</code> (exact match for a single model).</li>
     * <li>Returns <code>TokenBasedPage</code>, which contains the authorization status (inference, fine-tuning, and deployment) and throttling information for each model.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries model authorizations in a workspace.</p>
     * 
     * @param request ListModelPermissionsRequest
     * @return ListModelPermissionsResponse
     */
    public ListModelPermissionsResponse listModelPermissions(ListModelPermissionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listModelPermissionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of models.</p>
     * 
     * @param tmpReq ListModelsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListModelsResponse
     */
    public ListModelsResponse listModelsWithOptions(ListModelsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListModelsShrinkRequest request = new ListModelsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.capabilities)) {
            request.capabilitiesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.capabilities, "capabilities", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.features)) {
            request.featuresShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.features, "features", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.providers)) {
            request.providersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.providers, "providers", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.capabilitiesShrink)) {
            query.put("capabilities", request.capabilitiesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contextWindow)) {
            query.put("contextWindow", request.contextWindow);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.featuresShrink)) {
            query.put("features", request.featuresShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("language", request.language);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.providersShrink)) {
            query.put("providers", request.providersShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListModels"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/models"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListModelsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of models.</p>
     * 
     * @param request ListModelsRequest
     * @return ListModelsResponse
     */
    public ListModelsResponse listModels(ListModelsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listModelsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of organization members, including seat information. Supports filtering by name, status, and seat allocation status, and supports pagination.</p>
     * 
     * @param request ListOrganizationMembersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOrganizationMembersResponse
     */
    public ListOrganizationMembersResponse listOrganizationMembersWithOptions(ListOrganizationMembersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.hasSeat)) {
            query.put("HasSeat", request.hasSeat);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListOrganizationMembers"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/organization/members"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListOrganizationMembersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of organization members, including seat information. Supports filtering by name, status, and seat allocation status, and supports pagination.</p>
     * 
     * @param request ListOrganizationMembersRequest
     * @return ListOrganizationMembersResponse
     */
    public ListOrganizationMembersResponse listOrganizationMembers(ListOrganizationMembersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listOrganizationMembersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of shared packages by paging.</p>
     * 
     * @param request ListSubscriptionSharedPackagesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSubscriptionSharedPackagesResponse
     */
    public ListSubscriptionSharedPackagesResponse listSubscriptionSharedPackagesWithOptions(ListSubscriptionSharedPackagesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statusList)) {
            query.put("StatusList", request.statusList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSubscriptionSharedPackages"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/subscription/shared-packages"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSubscriptionSharedPackagesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of shared packages by paging.</p>
     * 
     * @param request ListSubscriptionSharedPackagesRequest
     * @return ListSubscriptionSharedPackagesResponse
     */
    public ListSubscriptionSharedPackagesResponse listSubscriptionSharedPackages(ListSubscriptionSharedPackagesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSubscriptionSharedPackagesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of workspaces.</p>
     * 
     * @param request ListWorkspacesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListWorkspacesResponse
     */
    public ListWorkspacesResponse listWorkspacesWithOptions(ListWorkspacesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("workspaceId", request.workspaceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceName)) {
            query.put("workspaceName", request.workspaceName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListWorkspaces"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/workspaces"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListWorkspacesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of workspaces.</p>
     * 
     * @param request ListWorkspacesRequest
     * @return ListWorkspacesResponse
     */
    public ListWorkspacesResponse listWorkspaces(ListWorkspacesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listWorkspacesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries budget details.</p>
     * 
     * @param tmpReq QueryPayAsYouGoQuotaRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryPayAsYouGoQuotaRuleResponse
     */
    public QueryPayAsYouGoQuotaRuleResponse queryPayAsYouGoQuotaRuleWithOptions(QueryPayAsYouGoQuotaRuleRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QueryPayAsYouGoQuotaRuleShrinkRequest request = new QueryPayAsYouGoQuotaRuleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.accSubObjValues)) {
            request.accSubObjValuesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.accSubObjValues, "accSubObjValues", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accSubObjType)) {
            query.put("accSubObjType", request.accSubObjType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.accSubObjValuesShrink)) {
            query.put("accSubObjValues", request.accSubObjValuesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.billTime)) {
            query.put("billTime", request.billTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryPayAsYouGoQuotaRule"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/budget/queryPayAsYouGoQuotaRule"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryPayAsYouGoQuotaRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries budget details.</p>
     * 
     * @param request QueryPayAsYouGoQuotaRuleRequest
     * @return QueryPayAsYouGoQuotaRuleResponse
     */
    public QueryPayAsYouGoQuotaRuleResponse queryPayAsYouGoQuotaRule(QueryPayAsYouGoQuotaRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.queryPayAsYouGoQuotaRuleWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes organization members. Before removal, checks whether the member holds a seat. If the member holds a seat, the removal is rejected.</p>
     * 
     * @param request RemoveOrganizationMemberRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveOrganizationMemberResponse
     */
    public RemoveOrganizationMemberResponse removeOrganizationMemberWithOptions(RemoveOrganizationMemberRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountIds)) {
            query.put("AccountIds", request.accountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.locale)) {
            query.put("Locale", request.locale);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveOrganizationMember"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/organization/member-removals"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveOrganizationMemberResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes organization members. Before removal, checks whether the member holds a seat. If the member holds a seat, the removal is rejected.</p>
     * 
     * @param request RemoveOrganizationMemberRequest
     * @return RemoveOrganizationMemberResponse
     */
    public RemoveOrganizationMemberResponse removeOrganizationMember(RemoveOrganizationMemberRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.removeOrganizationMemberWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Only the API key changes. The API key ID remains unchanged.</p>
     * 
     * <b>summary</b> : 
     * <p>Resets an API key.</p>
     * 
     * @param request ResetApiKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResetApiKeyResponse
     */
    public ResetApiKeyResponse resetApiKeyWithOptions(String apiKeyId, ResetApiKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResetApiKey"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/apikeys/" + com.aliyun.openapiutil.Client.getEncodeParam(apiKeyId) + "/reset"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResetApiKeyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Only the API key changes. The API key ID remains unchanged.</p>
     * 
     * <b>summary</b> : 
     * <p>Resets an API key.</p>
     * 
     * @param request ResetApiKeyRequest
     * @return ResetApiKeyResponse
     */
    public ResetApiKeyResponse resetApiKey(String apiKeyId, ResetApiKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.resetApiKeyWithOptions(apiKeyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes the TokenPlan member invitation link.</p>
     * 
     * @param request RevokeTokenPlanInviteLinkRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RevokeTokenPlanInviteLinkResponse
     */
    public RevokeTokenPlanInviteLinkResponse revokeTokenPlanInviteLinkWithOptions(RevokeTokenPlanInviteLinkRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RevokeTokenPlanInviteLink"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/invite/link/revoke"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RevokeTokenPlanInviteLinkResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes the TokenPlan member invitation link.</p>
     * 
     * @param request RevokeTokenPlanInviteLinkRequest
     * @return RevokeTokenPlanInviteLinkResponse
     */
    public RevokeTokenPlanInviteLinkResponse revokeTokenPlanInviteLink(RevokeTokenPlanInviteLinkRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.revokeTokenPlanInviteLinkWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Only the API key changes. The API key ID remains unchanged.</p>
     * 
     * <b>summary</b> : 
     * <p>Resets the UAC API key.</p>
     * 
     * @param request RotateTokenPlanKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RotateTokenPlanKeyResponse
     */
    public RotateTokenPlanKeyResponse rotateTokenPlanKeyWithOptions(RotateTokenPlanKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.apiKeyId)) {
            query.put("ApiKeyId", request.apiKeyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RotateTokenPlanKey"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/api-key-rotations"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RotateTokenPlanKeyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Only the API key changes. The API key ID remains unchanged.</p>
     * 
     * <b>summary</b> : 
     * <p>Resets the UAC API key.</p>
     * 
     * @param request RotateTokenPlanKeyRequest
     * @return RotateTokenPlanKeyResponse
     */
    public RotateTokenPlanKeyResponse rotateTokenPlanKey(RotateTokenPlanKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.rotateTokenPlanKeyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a budget.</p>
     * 
     * @param tmpReq SetPayAsYouGoQuotaRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetPayAsYouGoQuotaRuleResponse
     */
    public SetPayAsYouGoQuotaRuleResponse setPayAsYouGoQuotaRuleWithOptions(SetPayAsYouGoQuotaRuleRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SetPayAsYouGoQuotaRuleShrinkRequest request = new SetPayAsYouGoQuotaRuleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.accSubObjValues)) {
            request.accSubObjValuesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.accSubObjValues, "accSubObjValues", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accSubObjType)) {
            query.put("accSubObjType", request.accSubObjType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.accSubObjValuesShrink)) {
            query.put("accSubObjValues", request.accSubObjValuesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alertStatus)) {
            query.put("alertStatus", request.alertStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alertThresholdAmount)) {
            query.put("alertThresholdAmount", request.alertThresholdAmount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.thresholdAmount)) {
            query.put("thresholdAmount", request.thresholdAmount);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetPayAsYouGoQuotaRule"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/budget/setPayAsYouGoQuotaRule"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetPayAsYouGoQuotaRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a budget.</p>
     * 
     * @param request SetPayAsYouGoQuotaRuleRequest
     * @return SetPayAsYouGoQuotaRuleResponse
     */
    public SetPayAsYouGoQuotaRuleResponse setPayAsYouGoQuotaRule(SetPayAsYouGoQuotaRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.setPayAsYouGoQuotaRuleWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Configures the member invitation settings for a TokenPlan.</p>
     * 
     * @param request SetTokenPlanOrgInviteConfigRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetTokenPlanOrgInviteConfigResponse
     */
    public SetTokenPlanOrgInviteConfigResponse setTokenPlanOrgInviteConfigWithOptions(SetTokenPlanOrgInviteConfigRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.defaultRoleId)) {
            query.put("DefaultRoleId", request.defaultRoleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.seatAssignStrategy)) {
            query.put("SeatAssignStrategy", request.seatAssignStrategy);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetTokenPlanOrgInviteConfig"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/invite/config/set"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetTokenPlanOrgInviteConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Configures the member invitation settings for a TokenPlan.</p>
     * 
     * @param request SetTokenPlanOrgInviteConfigRequest
     * @return SetTokenPlanOrgInviteConfigResponse
     */
    public SetTokenPlanOrgInviteConfigResponse setTokenPlanOrgInviteConfig(SetTokenPlanOrgInviteConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.setTokenPlanOrgInviteConfigWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the information of an API key.</p>
     * 
     * @param request UpdateApiKeyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateApiKeyResponse
     */
    public UpdateApiKeyResponse updateApiKeyWithOptions(String apiKeyId, UpdateApiKeyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("description", request.description);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.auth)) {
            body.put("auth", request.auth);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateApiKey"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/apikeys/" + com.aliyun.openapiutil.Client.getEncodeParam(apiKeyId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateApiKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the information of an API key.</p>
     * 
     * @param request UpdateApiKeyRequest
     * @return UpdateApiKeyResponse
     */
    public UpdateApiKeyResponse updateApiKey(String apiKeyId, UpdateApiKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateApiKeyWithOptions(apiKeyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the model throttling settings for a workspace.</p>
     * 
     * @param tmpReq UpdateModelLimitsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateModelLimitsResponse
     */
    public UpdateModelLimitsResponse updateModelLimitsWithOptions(UpdateModelLimitsRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateModelLimitsShrinkRequest request = new UpdateModelLimitsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.workspaceLimits)) {
            request.workspaceLimitsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.workspaceLimits, "workspaceLimits", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            body.put("workspaceId", request.workspaceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceLimitsShrink)) {
            body.put("workspaceLimits", request.workspaceLimitsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateModelLimits"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/models/limits"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateModelLimitsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the model throttling settings for a workspace.</p>
     * 
     * @param request UpdateModelLimitsRequest
     * @return UpdateModelLimitsResponse
     */
    public UpdateModelLimitsResponse updateModelLimits(UpdateModelLimitsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateModelLimitsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the model authorization for a workspace.</p>
     * 
     * @param request UpdateModelPermissionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateModelPermissionsResponse
     */
    public UpdateModelPermissionsResponse updateModelPermissionsWithOptions(UpdateModelPermissionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accessAllEntities)) {
            body.put("accessAllEntities", request.accessAllEntities);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.models)) {
            body.put("models", request.models);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            body.put("workspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateModelPermissions"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/modelstudio/models/permissions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateModelPermissionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the model authorization for a workspace.</p>
     * 
     * @param request UpdateModelPermissionsRequest
     * @return UpdateModelPermissionsResponse
     */
    public UpdateModelPermissionsResponse updateModelPermissions(UpdateModelPermissionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateModelPermissionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the organization information.</p>
     * 
     * @param request UpdateOrganizationRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOrganizationResponse
     */
    public UpdateOrganizationResponse updateOrganizationWithOptions(UpdateOrganizationRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOrganization"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/organization"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOrganizationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the organization information.</p>
     * 
     * @param request UpdateOrganizationRequest
     * @return UpdateOrganizationResponse
     */
    public UpdateOrganizationResponse updateOrganization(UpdateOrganizationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateOrganizationWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the roles of organization members.</p>
     * 
     * @param request UpdateOrganizationMemberRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOrganizationMemberResponse
     */
    public UpdateOrganizationMemberResponse updateOrganizationMemberWithOptions(UpdateOrganizationMemberRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountIds)) {
            query.put("AccountIds", request.accountIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.newRoleCode)) {
            query.put("NewRoleCode", request.newRoleCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOrganizationMember"),
            new TeaPair("version", "2026-02-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/tokenplan/organization/members/update"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOrganizationMemberResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the roles of organization members.</p>
     * 
     * @param request UpdateOrganizationMemberRequest
     * @return UpdateOrganizationMemberResponse
     */
    public UpdateOrganizationMemberResponse updateOrganizationMember(UpdateOrganizationMemberRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateOrganizationMemberWithOptions(request, headers, runtime);
    }
}
