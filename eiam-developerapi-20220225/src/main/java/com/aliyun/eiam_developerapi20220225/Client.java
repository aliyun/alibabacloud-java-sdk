// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam_developerapi20220225;

import com.aliyun.tea.*;
import com.aliyun.eiam_developerapi20220225.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        final String __userAgentInitialEndpoint = super._endpoint;
        this._productId = "Eiam-developerapi";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("eiam-developerapi", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Adds an EIAM account to multiple EIAM organizations as subordinate organizations. If the account already belongs to the specified organizations, no update is performed.</p>
     * 
     * @param request AddUserToOrganizationalUnitsRequest
     * @param headers AddUserToOrganizationalUnitsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddUserToOrganizationalUnitsResponse
     */
    public AddUserToOrganizationalUnitsResponse addUserToOrganizationalUnitsWithOptions(String instanceId, String applicationId, String userId, AddUserToOrganizationalUnitsRequest request, AddUserToOrganizationalUnitsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.organizationalUnitIds)) {
            body.put("organizationalUnitIds", request.organizationalUnitIds);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddUserToOrganizationalUnits"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/" + com.aliyun.openapiutil.Client.getEncodeParam(userId) + "/actions/addUserToOrganizationalUnits"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new AddUserToOrganizationalUnitsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds an EIAM account to multiple EIAM organizations as subordinate organizations. If the account already belongs to the specified organizations, no update is performed.</p>
     * 
     * @param request AddUserToOrganizationalUnitsRequest
     * @return AddUserToOrganizationalUnitsResponse
     */
    public AddUserToOrganizationalUnitsResponse addUserToOrganizationalUnits(String instanceId, String applicationId, String userId, AddUserToOrganizationalUnitsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        AddUserToOrganizationalUnitsHeaders headers = new AddUserToOrganizationalUnitsHeaders();
        return this.addUserToOrganizationalUnitsWithOptions(instanceId, applicationId, userId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds multiple EIAM accounts to an EIAM group. If an account already belongs to the group, no update is performed.</p>
     * 
     * @param request AddUsersToGroupRequest
     * @param headers AddUsersToGroupHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddUsersToGroupResponse
     */
    public AddUsersToGroupResponse addUsersToGroupWithOptions(String instanceId, String applicationId, String groupId, AddUsersToGroupRequest request, AddUsersToGroupHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.userIds)) {
            body.put("userIds", request.userIds);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddUsersToGroup"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/groups/" + com.aliyun.openapiutil.Client.getEncodeParam(groupId) + "/actions/addUsersToGroup"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new AddUsersToGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds multiple EIAM accounts to an EIAM group. If an account already belongs to the group, no update is performed.</p>
     * 
     * @param request AddUsersToGroupRequest
     * @return AddUsersToGroupResponse
     */
    public AddUsersToGroupResponse addUsersToGroup(String instanceId, String applicationId, String groupId, AddUsersToGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        AddUsersToGroupHeaders headers = new AddUsersToGroupHeaders();
        return this.addUsersToGroupWithOptions(instanceId, applicationId, groupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a group.</p>
     * 
     * @param request CreateGroupRequest
     * @param headers CreateGroupHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGroupResponse
     */
    public CreateGroupResponse createGroupWithOptions(String instanceId, String applicationId, CreateGroupRequest request, CreateGroupHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.groupExternalId)) {
            body.put("groupExternalId", request.groupExternalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupName)) {
            body.put("groupName", request.groupName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGroup"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/groups"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new CreateGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a group.</p>
     * 
     * @param request CreateGroupRequest
     * @return CreateGroupResponse
     */
    public CreateGroupResponse createGroup(String instanceId, String applicationId, CreateGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateGroupHeaders headers = new CreateGroupHeaders();
        return this.createGroupWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an organizational unit under a specified organization.</p>
     * 
     * @param request CreateOrganizationalUnitRequest
     * @param headers CreateOrganizationalUnitHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOrganizationalUnitResponse
     */
    public CreateOrganizationalUnitResponse createOrganizationalUnitWithOptions(String instanceId, String applicationId, CreateOrganizationalUnitRequest request, CreateOrganizationalUnitHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.organizationalUnitExternalId)) {
            body.put("organizationalUnitExternalId", request.organizationalUnitExternalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.organizationalUnitName)) {
            body.put("organizationalUnitName", request.organizationalUnitName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentId)) {
            body.put("parentId", request.parentId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOrganizationalUnit"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/organizationalUnits"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new CreateOrganizationalUnitResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an organizational unit under a specified organization.</p>
     * 
     * @param request CreateOrganizationalUnitRequest
     * @return CreateOrganizationalUnitResponse
     */
    public CreateOrganizationalUnitResponse createOrganizationalUnit(String instanceId, String applicationId, CreateOrganizationalUnitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateOrganizationalUnitHeaders headers = new CreateOrganizationalUnitHeaders();
        return this.createOrganizationalUnitWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an EIAM account in a specified organization.</p>
     * 
     * @param request CreateUserRequest
     * @param headers CreateUserHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateUserResponse
     */
    public CreateUserResponse createUserWithOptions(String instanceId, String applicationId, CreateUserRequest request, CreateUserHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customFields)) {
            body.put("customFields", request.customFields);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.email)) {
            body.put("email", request.email);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.emailVerified)) {
            body.put("emailVerified", request.emailVerified);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            body.put("password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.passwordInitializationConfig)) {
            body.put("passwordInitializationConfig", request.passwordInitializationConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumber)) {
            body.put("phoneNumber", request.phoneNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumberVerified)) {
            body.put("phoneNumberVerified", request.phoneNumberVerified);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneRegion)) {
            body.put("phoneRegion", request.phoneRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.primaryOrganizationalUnitId)) {
            body.put("primaryOrganizationalUnitId", request.primaryOrganizationalUnitId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userExternalId)) {
            body.put("userExternalId", request.userExternalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            body.put("username", request.username);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateUser"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new CreateUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an EIAM account in a specified organization.</p>
     * 
     * @param request CreateUserRequest
     * @return CreateUserResponse
     */
    public CreateUserResponse createUser(String instanceId, String applicationId, CreateUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateUserHeaders headers = new CreateUserHeaders();
        return this.createUserWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API uses an access token issued by IDaaS for authentication and authorization.
     * Ensure that the access token has the permission to manage static credentials for the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|credential:manage</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates an account-specific credential.</p>
     * 
     * @param request CreateUserExclusiveCredentialRequest
     * @param headers CreateUserExclusiveCredentialHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateUserExclusiveCredentialResponse
     */
    public CreateUserExclusiveCredentialResponse createUserExclusiveCredentialWithOptions(String instanceId, CreateUserExclusiveCredentialRequest request, CreateUserExclusiveCredentialHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialContent)) {
            body.put("credentialContent", request.credentialContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialExternalId)) {
            body.put("credentialExternalId", request.credentialExternalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialIdentifier)) {
            body.put("credentialIdentifier", request.credentialIdentifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialName)) {
            body.put("credentialName", request.credentialName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialScenarioLabel)) {
            body.put("credentialScenarioLabel", request.credentialScenarioLabel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialType)) {
            body.put("credentialType", request.credentialType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.returnCiphertext)) {
            body.put("returnCiphertext", request.returnCiphertext);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateUserExclusiveCredential"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/credentials/_/actions/createUserExclusive"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new CreateUserExclusiveCredentialResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API uses an access token issued by IDaaS for authentication and authorization.
     * Ensure that the access token has the permission to manage static credentials for the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|credential:manage</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates an account-specific credential.</p>
     * 
     * @param request CreateUserExclusiveCredentialRequest
     * @return CreateUserExclusiveCredentialResponse
     */
    public CreateUserExclusiveCredentialResponse createUserExclusiveCredential(String instanceId, CreateUserExclusiveCredentialRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateUserExclusiveCredentialHeaders headers = new CreateUserExclusiveCredentialHeaders();
        return this.createUserExclusiveCredentialWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified group.</p>
     * 
     * @param request DeleteGroupRequest
     * @param headers DeleteGroupHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGroupResponse
     */
    public DeleteGroupResponse deleteGroupWithOptions(String instanceId, String applicationId, String groupId, DeleteGroupRequest request, DeleteGroupHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGroup"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/groups/" + com.aliyun.openapiutil.Client.getEncodeParam(groupId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new DeleteGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified group.</p>
     * 
     * @param request DeleteGroupRequest
     * @return DeleteGroupResponse
     */
    public DeleteGroupResponse deleteGroup(String instanceId, String applicationId, String groupId, DeleteGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteGroupHeaders headers = new DeleteGroupHeaders();
        return this.deleteGroupWithOptions(instanceId, applicationId, groupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified organizational unit.</p>
     * 
     * @param request DeleteOrganizationalUnitRequest
     * @param headers DeleteOrganizationalUnitHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteOrganizationalUnitResponse
     */
    public DeleteOrganizationalUnitResponse deleteOrganizationalUnitWithOptions(String instanceId, String applicationId, String organizationalUnitId, DeleteOrganizationalUnitRequest request, DeleteOrganizationalUnitHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteOrganizationalUnit"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/organizationalUnits/" + com.aliyun.openapiutil.Client.getEncodeParam(organizationalUnitId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new DeleteOrganizationalUnitResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified organizational unit.</p>
     * 
     * @param request DeleteOrganizationalUnitRequest
     * @return DeleteOrganizationalUnitResponse
     */
    public DeleteOrganizationalUnitResponse deleteOrganizationalUnit(String instanceId, String applicationId, String organizationalUnitId, DeleteOrganizationalUnitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteOrganizationalUnitHeaders headers = new DeleteOrganizationalUnitHeaders();
        return this.deleteOrganizationalUnitWithOptions(instanceId, applicationId, organizationalUnitId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an EIAM account.</p>
     * 
     * @param request DeleteUserRequest
     * @param headers DeleteUserHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteUserResponse
     */
    public DeleteUserResponse deleteUserWithOptions(String instanceId, String applicationId, String userId, DeleteUserRequest request, DeleteUserHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteUser"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/" + com.aliyun.openapiutil.Client.getEncodeParam(userId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new DeleteUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an EIAM account.</p>
     * 
     * @param request DeleteUserRequest
     * @return DeleteUserResponse
     */
    public DeleteUserResponse deleteUser(String instanceId, String applicationId, String userId, DeleteUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteUserHeaders headers = new DeleteUserHeaders();
        return this.deleteUserWithOptions(instanceId, applicationId, userId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Disables an Employee Identity and Access Management (EIAM) account.</p>
     * 
     * @param request DisableUserRequest
     * @param headers DisableUserHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableUserResponse
     */
    public DisableUserResponse disableUserWithOptions(String instanceId, String applicationId, String userId, DisableUserRequest request, DisableUserHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableUser"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/" + com.aliyun.openapiutil.Client.getEncodeParam(userId) + "/actions/disable"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new DisableUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Disables an Employee Identity and Access Management (EIAM) account.</p>
     * 
     * @param request DisableUserRequest
     * @return DisableUserResponse
     */
    public DisableUserResponse disableUser(String instanceId, String applicationId, String userId, DisableUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DisableUserHeaders headers = new DisableUserHeaders();
        return this.disableUserWithOptions(instanceId, applicationId, userId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Enables a specified EIAM account.</p>
     * 
     * @param request EnableUserRequest
     * @param headers EnableUserHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableUserResponse
     */
    public EnableUserResponse enableUserWithOptions(String instanceId, String applicationId, String userId, EnableUserRequest request, EnableUserHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableUser"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/" + com.aliyun.openapiutil.Client.getEncodeParam(userId) + "/actions/enable"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new EnableUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Enables a specified EIAM account.</p>
     * 
     * @param request EnableUserRequest
     * @return EnableUserResponse
     */
    public EnableUserResponse enableUser(String instanceId, String applicationId, String userId, EnableUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        EnableUserHeaders headers = new EnableUserHeaders();
        return this.enableUserWithOptions(instanceId, applicationId, userId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API performs authentication and authorization based on an access token issued by IDaaS.
     * Make sure that the access token you pass has the functional authorization to access the built-in Privileged Access Management (PAM) application in IDaaS and obtain authentication tokens.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:obtain</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a valid OAuth authentication token.</p>
     * 
     * @param request FetchOAuthAuthenticationTokenRequest
     * @param headers FetchOAuthAuthenticationTokenHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return FetchOAuthAuthenticationTokenResponse
     */
    public FetchOAuthAuthenticationTokenResponse fetchOAuthAuthenticationTokenWithOptions(String instanceId, FetchOAuthAuthenticationTokenRequest request, FetchOAuthAuthenticationTokenHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialProviderIdentifier)) {
            body.put("credentialProviderIdentifier", request.credentialProviderIdentifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customParameters)) {
            body.put("customParameters", request.customParameters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.forceAuthentication)) {
            body.put("forceAuthentication", request.forceAuthentication);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            body.put("scope", request.scope);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FetchOAuthAuthenticationToken"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authenticationTokens/_/actions/fetchOAuthAccessToken"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new FetchOAuthAuthenticationTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API performs authentication and authorization based on an access token issued by IDaaS.
     * Make sure that the access token you pass has the functional authorization to access the built-in Privileged Access Management (PAM) application in IDaaS and obtain authentication tokens.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:obtain</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a valid OAuth authentication token.</p>
     * 
     * @param request FetchOAuthAuthenticationTokenRequest
     * @return FetchOAuthAuthenticationTokenResponse
     */
    public FetchOAuthAuthenticationTokenResponse fetchOAuthAuthenticationToken(String instanceId, FetchOAuthAuthenticationTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        FetchOAuthAuthenticationTokenHeaders headers = new FetchOAuthAuthenticationTokenHeaders();
        return this.fetchOAuthAuthenticationTokenWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Generates a device flow code.</p>
     * 
     * @param request GenerateDeviceCodeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GenerateDeviceCodeResponse
     */
    public GenerateDeviceCodeResponse generateDeviceCodeWithOptions(String instanceId, String applicationId, GenerateDeviceCodeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            query.put("scope", request.scope);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GenerateDeviceCode"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/oauth2/device/code"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GenerateDeviceCodeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Generates a device flow code.</p>
     * 
     * @param request GenerateDeviceCodeRequest
     * @return GenerateDeviceCodeResponse
     */
    public GenerateDeviceCodeResponse generateDeviceCode(String instanceId, String applicationId, GenerateDeviceCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.generateDeviceCodeWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API performs authentication and authorization based on an access token issued by IDaaS.
     * Make sure that the passed access token has the functional authorization to access the built-in Privileged Access Management (PAM) application of IDaaS and obtain authentication tokens.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:obtain</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Generates a JWT authentication token.</p>
     * 
     * @param request GenerateJwtAuthenticationTokenRequest
     * @param headers GenerateJwtAuthenticationTokenHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GenerateJwtAuthenticationTokenResponse
     */
    public GenerateJwtAuthenticationTokenResponse generateJwtAuthenticationTokenWithOptions(String instanceId, GenerateJwtAuthenticationTokenRequest request, GenerateJwtAuthenticationTokenHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.audiences)) {
            body.put("audiences", request.audiences);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialProviderIdentifier)) {
            body.put("credentialProviderIdentifier", request.credentialProviderIdentifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customClaims)) {
            body.put("customClaims", request.customClaims);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expiration)) {
            body.put("expiration", request.expiration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeDerivedShortToken)) {
            body.put("includeDerivedShortToken", request.includeDerivedShortToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.issuer)) {
            body.put("issuer", request.issuer);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subject)) {
            body.put("subject", request.subject);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GenerateJwtAuthenticationToken"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authenticationTokens/_/actions/generateJwt"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GenerateJwtAuthenticationTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API performs authentication and authorization based on an access token issued by IDaaS.
     * Make sure that the passed access token has the functional authorization to access the built-in Privileged Access Management (PAM) application of IDaaS and obtain authentication tokens.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:obtain</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Generates a JWT authentication token.</p>
     * 
     * @param request GenerateJwtAuthenticationTokenRequest
     * @return GenerateJwtAuthenticationTokenResponse
     */
    public GenerateJwtAuthenticationTokenResponse generateJwtAuthenticationToken(String instanceId, GenerateJwtAuthenticationTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GenerateJwtAuthenticationTokenHeaders headers = new GenerateJwtAuthenticationTokenHeaders();
        return this.generateJwtAuthenticationTokenWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Supported grant types: authorization code, device flow, refresh token, client credentials, and password.</p>
     * <h3>1. Authorization code grant (Authorization Code)</h3>
     * <p>Applicable scenario: Standard OAuth 2.0 authorization code flow, suitable for web applications with frontend interaction.
     * Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=authorization_code
     * &amp;code={authorization_code}
     * &amp;redirect_uri={redirect_uri}
     * &amp;client_id={client_id}
     * &amp;client_secret={client_secret}
     * </code></pre>
     * <p>Parameter description:
     * ● code: The authorization code obtained from the authorization endpoint.
     * ● redirect_uri: Must be the same as the redirect_uri used when obtaining the code.</p>
     * <h3>1.1 Authorization code grant for public clients</h3>
     * <p>Applicable scenario: Suitable for applications that cannot securely store secrets, such as SPAs and native applications. In this flow, client_secret is not required, but the PKCE mechanism must be used. Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=authorization_code
     * &amp;code={authorization_code}
     * &amp;redirect_uri={redirect_uri}
     * &amp;client_id={client_id}
     * &amp;code_verifier={code_verifier}
     * </code></pre>
     * <p>Parameter description:
     * ● code_verifier: The verification key in the PKCE mechanism. It is generated by the client when initiating the authorization request and is used to derive the code_challenge. When exchanging the token, this value must be submitted as is and must match the value used to generate the code_challenge.
     * Java example for generating code_verifier and code_challenge:</p>
     * <pre><code class="language-java">String codeVerifier = Base64.getUrlEncoder().withoutPadding().encodeToString(new SecureRandom().generateSeed(43));
     * String codeChallenge = Base64.getUrlEncoder().withoutPadding().encodeToString(java.security.MessageDigest.getInstance(&quot;SHA-256&quot;).digest(codeVerifier.getBytes()));
     * </code></pre>
     * <h3>2. Device flow</h3>
     * <p>Applicable scenario: Suitable for input-constrained devices such as TVs and IoT devices. Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=urn:ietf:params:oauth:grant-type:device_code
     * &amp;device_code={device_code}
     * &amp;client_id={client_id}
     * &amp;client_secret={client_secret}
     * </code></pre>
     * <p>Obtaining the device code: You must first call <code>/oauth2/device/code</code> to obtain the device_code and user_code.</p>
     * <h3>2.1 Device flow for public clients</h3>
     * <p>Applicable scenario: Suitable for public clients where interactive logon is inconvenient. Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=urn:ietf:params:oauth:grant-type:device_code
     * &amp;device_code={device_code}
     * &amp;client_id={client_id}
     * </code></pre>
     * <h3>3. Refresh token</h3>
     * <p>Applicable scenario: Use a refresh_token to obtain a new access_token. Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=refresh_token
     * &amp;refresh_token={refresh_token}
     * &amp;client_id={client_id}
     * &amp;client_secret={client_secret}
     * </code></pre>
     * <h3>4. Client credentials grant</h3>
     * <p>Applicable scenario: Server-to-server authentication without user involvement. Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=client_credentials
     * &amp;client_id={client_id}
     * &amp;client_secret={client_secret}
     * &amp;scope={scope}
     * </code></pre>
     * <h3>5. Password grant</h3>
     * <p>Applicable scenario: Traditional username and password authentication (use with caution). Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=password
     * &amp;username={username}
     * &amp;password={password}
     * &amp;client_id={client_id}
     * &amp;scope={scope}
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Generates an access token for an application in a specified IDaaS EIAM instance by using credential information.</p>
     * 
     * @param request GenerateTokenRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GenerateTokenResponse
     */
    public GenerateTokenResponse generateTokenWithOptions(String instanceId, String applicationId, GenerateTokenRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientId)) {
            query.put("client_id", request.clientId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientSecret)) {
            query.put("client_secret", request.clientSecret);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.code)) {
            query.put("code", request.code);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.codeVerifier)) {
            query.put("code_verifier", request.codeVerifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deviceCode)) {
            query.put("device_code", request.deviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.exclusiveTag)) {
            query.put("exclusive_tag", request.exclusiveTag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.grantType)) {
            query.put("grant_type", request.grantType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            query.put("password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.redirectUri)) {
            query.put("redirect_uri", request.redirectUri);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.refreshToken)) {
            query.put("refresh_token", request.refreshToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            query.put("scope", request.scope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            query.put("username", request.username);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GenerateToken"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/oauth2/token"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GenerateTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p>Supported grant types: authorization code, device flow, refresh token, client credentials, and password.</p>
     * <h3>1. Authorization code grant (Authorization Code)</h3>
     * <p>Applicable scenario: Standard OAuth 2.0 authorization code flow, suitable for web applications with frontend interaction.
     * Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=authorization_code
     * &amp;code={authorization_code}
     * &amp;redirect_uri={redirect_uri}
     * &amp;client_id={client_id}
     * &amp;client_secret={client_secret}
     * </code></pre>
     * <p>Parameter description:
     * ● code: The authorization code obtained from the authorization endpoint.
     * ● redirect_uri: Must be the same as the redirect_uri used when obtaining the code.</p>
     * <h3>1.1 Authorization code grant for public clients</h3>
     * <p>Applicable scenario: Suitable for applications that cannot securely store secrets, such as SPAs and native applications. In this flow, client_secret is not required, but the PKCE mechanism must be used. Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=authorization_code
     * &amp;code={authorization_code}
     * &amp;redirect_uri={redirect_uri}
     * &amp;client_id={client_id}
     * &amp;code_verifier={code_verifier}
     * </code></pre>
     * <p>Parameter description:
     * ● code_verifier: The verification key in the PKCE mechanism. It is generated by the client when initiating the authorization request and is used to derive the code_challenge. When exchanging the token, this value must be submitted as is and must match the value used to generate the code_challenge.
     * Java example for generating code_verifier and code_challenge:</p>
     * <pre><code class="language-java">String codeVerifier = Base64.getUrlEncoder().withoutPadding().encodeToString(new SecureRandom().generateSeed(43));
     * String codeChallenge = Base64.getUrlEncoder().withoutPadding().encodeToString(java.security.MessageDigest.getInstance(&quot;SHA-256&quot;).digest(codeVerifier.getBytes()));
     * </code></pre>
     * <h3>2. Device flow</h3>
     * <p>Applicable scenario: Suitable for input-constrained devices such as TVs and IoT devices. Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=urn:ietf:params:oauth:grant-type:device_code
     * &amp;device_code={device_code}
     * &amp;client_id={client_id}
     * &amp;client_secret={client_secret}
     * </code></pre>
     * <p>Obtaining the device code: You must first call <code>/oauth2/device/code</code> to obtain the device_code and user_code.</p>
     * <h3>2.1 Device flow for public clients</h3>
     * <p>Applicable scenario: Suitable for public clients where interactive logon is inconvenient. Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=urn:ietf:params:oauth:grant-type:device_code
     * &amp;device_code={device_code}
     * &amp;client_id={client_id}
     * </code></pre>
     * <h3>3. Refresh token</h3>
     * <p>Applicable scenario: Use a refresh_token to obtain a new access_token. Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=refresh_token
     * &amp;refresh_token={refresh_token}
     * &amp;client_id={client_id}
     * &amp;client_secret={client_secret}
     * </code></pre>
     * <h3>4. Client credentials grant</h3>
     * <p>Applicable scenario: Server-to-server authentication without user involvement. Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=client_credentials
     * &amp;client_id={client_id}
     * &amp;client_secret={client_secret}
     * &amp;scope={scope}
     * </code></pre>
     * <h3>5. Password grant</h3>
     * <p>Applicable scenario: Traditional username and password authentication (use with caution). Call example:</p>
     * <pre><code>POST /v2/{instanceId}/{applicationId}/oauth2/token
     * Content-Type: application/x-www-form-urlencoded
     * grant_type=password
     * &amp;username={username}
     * &amp;password={password}
     * &amp;client_id={client_id}
     * &amp;scope={scope}
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Generates an access token for an application in a specified IDaaS EIAM instance by using credential information.</p>
     * 
     * @param request GenerateTokenRequest
     * @return GenerateTokenResponse
     */
    public GenerateTokenResponse generateToken(String instanceId, String applicationId, GenerateTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.generateTokenWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Generates an application authentication token from the instance-level authorization server token endpoint.</p>
     * 
     * @param request GenerateTokenByAuthorizationServerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GenerateTokenByAuthorizationServerResponse
     */
    public GenerateTokenByAuthorizationServerResponse generateTokenByAuthorizationServerWithOptions(String instanceId, String authorizationServerId, GenerateTokenByAuthorizationServerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.applicationFederatedCredentialName)) {
            query.put("application_federated_credential_name", request.applicationFederatedCredentialName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientAssertion)) {
            query.put("client_assertion", request.clientAssertion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientAssertionType)) {
            query.put("client_assertion_type", request.clientAssertionType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientId)) {
            query.put("client_id", request.clientId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientSecret)) {
            query.put("client_secret", request.clientSecret);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientX509)) {
            query.put("client_x509", request.clientX509);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientX509Chain)) {
            query.put("client_x509_chain", request.clientX509Chain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.code)) {
            query.put("code", request.code);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.codeVerifier)) {
            query.put("code_verifier", request.codeVerifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deviceCode)) {
            query.put("device_code", request.deviceCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.grantType)) {
            query.put("grant_type", request.grantType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            query.put("password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.redirectUri)) {
            query.put("redirect_uri", request.redirectUri);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.refreshToken)) {
            query.put("refresh_token", request.refreshToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            query.put("scope", request.scope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            query.put("username", request.username);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GenerateTokenByAuthorizationServer"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authorizationServer/" + com.aliyun.openapiutil.Client.getEncodeParam(authorizationServerId) + "/oauth2/token"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GenerateTokenByAuthorizationServerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Generates an application authentication token from the instance-level authorization server token endpoint.</p>
     * 
     * @param request GenerateTokenByAuthorizationServerRequest
     * @return GenerateTokenByAuthorizationServerResponse
     */
    public GenerateTokenByAuthorizationServerResponse generateTokenByAuthorizationServer(String instanceId, String authorizationServerId, GenerateTokenByAuthorizationServerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.generateTokenByAuthorizationServerWithOptions(instanceId, authorizationServerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>You can set the synchronization scope in Application Management in the IDaaS console. After you create an application, you have permission to call this API by default.</li>
     * </ul>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>The GetApplicationProvisioningScope operation retrieves the synchronization scope of an application in a specific instance.</p>
     * 
     * @param request GetApplicationProvisioningScopeRequest
     * @param headers GetApplicationProvisioningScopeHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetApplicationProvisioningScopeResponse
     */
    public GetApplicationProvisioningScopeResponse getApplicationProvisioningScopeWithOptions(String instanceId, String applicationId, GetApplicationProvisioningScopeRequest request, GetApplicationProvisioningScopeHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetApplicationProvisioningScope"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/provisioningScope"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetApplicationProvisioningScopeResponse());
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <ul>
     * <li>You can set the synchronization scope in Application Management in the IDaaS console. After you create an application, you have permission to call this API by default.</li>
     * </ul>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>The GetApplicationProvisioningScope operation retrieves the synchronization scope of an application in a specific instance.</p>
     * 
     * @param request GetApplicationProvisioningScopeRequest
     * @return GetApplicationProvisioningScopeResponse
     */
    public GetApplicationProvisioningScopeResponse getApplicationProvisioningScope(String instanceId, String applicationId, GetApplicationProvisioningScopeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetApplicationProvisioningScopeHeaders headers = new GetApplicationProvisioningScopeHeaders();
        return this.getApplicationProvisioningScopeWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified group.</p>
     * 
     * @param request GetGroupRequest
     * @param headers GetGroupHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGroupResponse
     */
    public GetGroupResponse getGroupWithOptions(String instanceId, String applicationId, String groupId, GetGroupRequest request, GetGroupHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGroup"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/groups/" + com.aliyun.openapiutil.Client.getEncodeParam(groupId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified group.</p>
     * 
     * @param request GetGroupRequest
     * @return GetGroupResponse
     */
    public GetGroupResponse getGroup(String instanceId, String applicationId, String groupId, GetGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetGroupHeaders headers = new GetGroupHeaders();
        return this.getGroupWithOptions(instanceId, applicationId, groupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the current status and authorization result of an OAuth authorization session.</p>
     * 
     * @param request GetOAuthAuthorizationSessionRequest
     * @param headers GetOAuthAuthorizationSessionHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOAuthAuthorizationSessionResponse
     */
    public GetOAuthAuthorizationSessionResponse getOAuthAuthorizationSessionWithOptions(String instanceId, GetOAuthAuthorizationSessionRequest request, GetOAuthAuthorizationSessionHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.sessionUri)) {
            body.put("sessionUri", request.sessionUri);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOAuthAuthorizationSession"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/oauthAuthorizationSessions/_/actions/get"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetOAuthAuthorizationSessionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the current status and authorization result of an OAuth authorization session.</p>
     * 
     * @param request GetOAuthAuthorizationSessionRequest
     * @return GetOAuthAuthorizationSessionResponse
     */
    public GetOAuthAuthorizationSessionResponse getOAuthAuthorizationSession(String instanceId, GetOAuthAuthorizationSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetOAuthAuthorizationSessionHeaders headers = new GetOAuthAuthorizationSessionHeaders();
        return this.getOAuthAuthorizationSessionWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified organizational unit.</p>
     * 
     * @param request GetOrganizationalUnitRequest
     * @param headers GetOrganizationalUnitHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOrganizationalUnitResponse
     */
    public GetOrganizationalUnitResponse getOrganizationalUnitWithOptions(String instanceId, String applicationId, String organizationalUnitId, GetOrganizationalUnitRequest request, GetOrganizationalUnitHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOrganizationalUnit"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/organizationalUnits/" + com.aliyun.openapiutil.Client.getEncodeParam(organizationalUnitId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetOrganizationalUnitResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified organizational unit.</p>
     * 
     * @param request GetOrganizationalUnitRequest
     * @return GetOrganizationalUnitResponse
     */
    public GetOrganizationalUnitResponse getOrganizationalUnit(String instanceId, String applicationId, String organizationalUnitId, GetOrganizationalUnitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetOrganizationalUnitHeaders headers = new GetOrganizationalUnitHeaders();
        return this.getOrganizationalUnitWithOptions(instanceId, applicationId, organizationalUnitId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the ID of an organizational unit based on the external ID</p>
     * 
     * @param request GetOrganizationalUnitIdByExternalIdRequest
     * @param headers GetOrganizationalUnitIdByExternalIdHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOrganizationalUnitIdByExternalIdResponse
     */
    public GetOrganizationalUnitIdByExternalIdResponse getOrganizationalUnitIdByExternalIdWithOptions(String instanceId, String applicationId, GetOrganizationalUnitIdByExternalIdRequest request, GetOrganizationalUnitIdByExternalIdHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.organizationalUnitExternalId)) {
            body.put("organizationalUnitExternalId", request.organizationalUnitExternalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.organizationalUnitSourceId)) {
            body.put("organizationalUnitSourceId", request.organizationalUnitSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.organizationalUnitSourceType)) {
            body.put("organizationalUnitSourceType", request.organizationalUnitSourceType);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOrganizationalUnitIdByExternalId"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/organizationalUnits/_/actions/getOrganizationalUnitIdByExternalId"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetOrganizationalUnitIdByExternalIdResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains the ID of an organizational unit based on the external ID</p>
     * 
     * @param request GetOrganizationalUnitIdByExternalIdRequest
     * @return GetOrganizationalUnitIdByExternalIdResponse
     */
    public GetOrganizationalUnitIdByExternalIdResponse getOrganizationalUnitIdByExternalId(String instanceId, String applicationId, GetOrganizationalUnitIdByExternalIdRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetOrganizationalUnitIdByExternalIdHeaders headers = new GetOrganizationalUnitIdByExternalIdHeaders();
        return this.getOrganizationalUnitIdByExternalIdWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an EIAM account.</p>
     * 
     * @param request GetUserRequest
     * @param headers GetUserHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUserResponse
     */
    public GetUserResponse getUserWithOptions(String instanceId, String applicationId, String userId, GetUserRequest request, GetUserHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUser"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/" + com.aliyun.openapiutil.Client.getEncodeParam(userId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an EIAM account.</p>
     * 
     * @param request GetUserRequest
     * @return GetUserResponse
     */
    public GetUserResponse getUser(String instanceId, String applicationId, String userId, GetUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetUserHeaders headers = new GetUserHeaders();
        return this.getUserWithOptions(instanceId, applicationId, userId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the EIAM account ID by email address.</p>
     * 
     * @param request GetUserIdByEmailRequest
     * @param headers GetUserIdByEmailHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUserIdByEmailResponse
     */
    public GetUserIdByEmailResponse getUserIdByEmailWithOptions(String instanceId, String applicationId, GetUserIdByEmailRequest request, GetUserIdByEmailHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.email)) {
            body.put("email", request.email);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUserIdByEmail"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/_/actions/getUserIdByEmail"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetUserIdByEmailResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the EIAM account ID by email address.</p>
     * 
     * @param request GetUserIdByEmailRequest
     * @return GetUserIdByEmailResponse
     */
    public GetUserIdByEmailResponse getUserIdByEmail(String instanceId, String applicationId, GetUserIdByEmailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetUserIdByEmailHeaders headers = new GetUserIdByEmailHeaders();
        return this.getUserIdByEmailWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the ID of an Employee Identity and Access Management (EIAM) account based on the mobile number.</p>
     * 
     * @param request GetUserIdByPhoneNumberRequest
     * @param headers GetUserIdByPhoneNumberHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUserIdByPhoneNumberResponse
     */
    public GetUserIdByPhoneNumberResponse getUserIdByPhoneNumberWithOptions(String instanceId, String applicationId, GetUserIdByPhoneNumberRequest request, GetUserIdByPhoneNumberHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumber)) {
            body.put("phoneNumber", request.phoneNumber);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUserIdByPhoneNumber"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/_/actions/getUserIdByPhoneNumber"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetUserIdByPhoneNumberResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the ID of an Employee Identity and Access Management (EIAM) account based on the mobile number.</p>
     * 
     * @param request GetUserIdByPhoneNumberRequest
     * @return GetUserIdByPhoneNumberResponse
     */
    public GetUserIdByPhoneNumberResponse getUserIdByPhoneNumber(String instanceId, String applicationId, GetUserIdByPhoneNumberRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetUserIdByPhoneNumberHeaders headers = new GetUserIdByPhoneNumberHeaders();
        return this.getUserIdByPhoneNumberWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the ID of an Employee Identity and Access Management (EIAM) account based on the external ID.</p>
     * 
     * @param request GetUserIdByUserExternalIdRequest
     * @param headers GetUserIdByUserExternalIdHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUserIdByUserExternalIdResponse
     */
    public GetUserIdByUserExternalIdResponse getUserIdByUserExternalIdWithOptions(String instanceId, String applicationId, GetUserIdByUserExternalIdRequest request, GetUserIdByUserExternalIdHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.userExternalId)) {
            body.put("userExternalId", request.userExternalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userSourceId)) {
            body.put("userSourceId", request.userSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userSourceType)) {
            body.put("userSourceType", request.userSourceType);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUserIdByUserExternalId"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/_/actions/getUserIdByExternalId"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetUserIdByUserExternalIdResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the ID of an Employee Identity and Access Management (EIAM) account based on the external ID.</p>
     * 
     * @param request GetUserIdByUserExternalIdRequest
     * @return GetUserIdByUserExternalIdResponse
     */
    public GetUserIdByUserExternalIdResponse getUserIdByUserExternalId(String instanceId, String applicationId, GetUserIdByUserExternalIdRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetUserIdByUserExternalIdHeaders headers = new GetUserIdByUserExternalIdHeaders();
        return this.getUserIdByUserExternalIdWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the ID of an Employee Identity and Access Management (EIAM) account based on the username.</p>
     * 
     * @param request GetUserIdByUsernameRequest
     * @param headers GetUserIdByUsernameHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUserIdByUsernameResponse
     */
    public GetUserIdByUsernameResponse getUserIdByUsernameWithOptions(String instanceId, String applicationId, GetUserIdByUsernameRequest request, GetUserIdByUsernameHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            body.put("username", request.username);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUserIdByUsername"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/_/actions/getUserIdByUsername"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetUserIdByUsernameResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the ID of an Employee Identity and Access Management (EIAM) account based on the username.</p>
     * 
     * @param request GetUserIdByUsernameRequest
     * @return GetUserIdByUsernameResponse
     */
    public GetUserIdByUsernameResponse getUserIdByUsername(String instanceId, String applicationId, GetUserIdByUsernameRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetUserIdByUsernameHeaders headers = new GetUserIdByUsernameHeaders();
        return this.getUserIdByUsernameWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information about a user by using the user token.</p>
     * 
     * @param request GetUserInfoRequest
     * @param headers GetUserInfoHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUserInfoResponse
     */
    public GetUserInfoResponse getUserInfoWithOptions(String instanceId, String applicationId, GetUserInfoRequest request, GetUserInfoHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUserInfo"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/oauth2/userinfo"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new GetUserInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information about a user by using the user token.</p>
     * 
     * @param request GetUserInfoRequest
     * @return GetUserInfoResponse
     */
    public GetUserInfoResponse getUserInfo(String instanceId, String applicationId, GetUserInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        GetUserInfoHeaders headers = new GetUserInfoHeaders();
        return this.getUserInfoWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Prerequisites</h2>
     * <p>Use an access token issued by IDaaS. The token must have the &quot;Obtain cloud role access credentials&quot; permission in Privileged Access Management (PAM), which corresponds to the OAuth scope <code>urn:cloud:idaas:pam|cloud_account_role:obtain_access_credential</code>. The query target is determined by the token, so you do not need to pass a user ID or application ID.</p>
     * <h2>Query scope</h2>
     * <ul>
     * <li>To query only directly authorized cloud roles, omit <code>includePermissionTemplateRoles</code> or set it to <code>false</code>.</li>
     * <li>To also query cloud roles authorized through permission templates, pass <code>includePermissionTemplateRoles=true</code> on each page. Only templates that are enabled, have a usage type matching the current principal, and are associated with roles are merged. User principals correspond to human-user templates, and application principals correspond to machine-user templates. If a role has multiple authorization paths, it is deduplicated by role ID before pagination.</li>
     * </ul>
     * <h2>Pagination and credential exchange</h2>
     * <p>Do not pass <code>nextToken</code> in the first request. To continue the query, keep the instance, calling principal, and query mode unchanged, and pass the <code>nextToken</code> returned from the previous page as is. When switching the query mode, restart the query from the first page.
     * The list may contain disabled roles. When temporary credentials are required, select an enabled target role from <code>entities</code> and pass its <code>cloudAccountRoleExternalId</code> to <code>ObtainCloudAccountRoleAccessCredential</code>. Access permissions are re-verified during credential exchange.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query for cloud roles with authorization for the current user or application. You can use paging to simultaneously query roles with authorization through permission templates. This operation returns only role information and does not issue temporary access credentials.</p>
     * 
     * @param request ListAssumableCloudAccountRolesRequest
     * @param headers ListAssumableCloudAccountRolesHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAssumableCloudAccountRolesResponse
     */
    public ListAssumableCloudAccountRolesResponse listAssumableCloudAccountRolesWithOptions(String instanceId, ListAssumableCloudAccountRolesRequest request, ListAssumableCloudAccountRolesHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.includePermissionTemplateRoles)) {
            query.put("includePermissionTemplateRoles", request.includePermissionTemplateRoles);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAssumableCloudAccountRoles"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/cloudAccountRoles/_/actions/listAssumableCloudAccountRoles"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ListAssumableCloudAccountRolesResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Prerequisites</h2>
     * <p>Use an access token issued by IDaaS. The token must have the &quot;Obtain cloud role access credentials&quot; permission in Privileged Access Management (PAM), which corresponds to the OAuth scope <code>urn:cloud:idaas:pam|cloud_account_role:obtain_access_credential</code>. The query target is determined by the token, so you do not need to pass a user ID or application ID.</p>
     * <h2>Query scope</h2>
     * <ul>
     * <li>To query only directly authorized cloud roles, omit <code>includePermissionTemplateRoles</code> or set it to <code>false</code>.</li>
     * <li>To also query cloud roles authorized through permission templates, pass <code>includePermissionTemplateRoles=true</code> on each page. Only templates that are enabled, have a usage type matching the current principal, and are associated with roles are merged. User principals correspond to human-user templates, and application principals correspond to machine-user templates. If a role has multiple authorization paths, it is deduplicated by role ID before pagination.</li>
     * </ul>
     * <h2>Pagination and credential exchange</h2>
     * <p>Do not pass <code>nextToken</code> in the first request. To continue the query, keep the instance, calling principal, and query mode unchanged, and pass the <code>nextToken</code> returned from the previous page as is. When switching the query mode, restart the query from the first page.
     * The list may contain disabled roles. When temporary credentials are required, select an enabled target role from <code>entities</code> and pass its <code>cloudAccountRoleExternalId</code> to <code>ObtainCloudAccountRoleAccessCredential</code>. Access permissions are re-verified during credential exchange.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query for cloud roles with authorization for the current user or application. You can use paging to simultaneously query roles with authorization through permission templates. This operation returns only role information and does not issue temporary access credentials.</p>
     * 
     * @param request ListAssumableCloudAccountRolesRequest
     * @return ListAssumableCloudAccountRolesResponse
     */
    public ListAssumableCloudAccountRolesResponse listAssumableCloudAccountRoles(String instanceId, ListAssumableCloudAccountRolesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListAssumableCloudAccountRolesHeaders headers = new ListAssumableCloudAccountRolesHeaders();
        return this.listAssumableCloudAccountRolesWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API authenticates and authorizes requests based on an access token issued by IDaaS.
     * Ensure that the provided access token is authorized to query authentication tokens in the built-in Privileged Access Management (PAM) application of IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:read</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Lists authentication tokens.</p>
     * 
     * @param request ListAuthenticationTokensRequest
     * @param headers ListAuthenticationTokensHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAuthenticationTokensResponse
     */
    public ListAuthenticationTokensResponse listAuthenticationTokensWithOptions(String instanceId, ListAuthenticationTokensRequest request, ListAuthenticationTokensHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerId)) {
            query.put("consumerId", request.consumerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialProviderIdentifier)) {
            query.put("credentialProviderIdentifier", request.credentialProviderIdentifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expired)) {
            query.put("expired", request.expired);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.revoked)) {
            query.put("revoked", request.revoked);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAuthenticationTokens"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authenticationTokens"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ListAuthenticationTokensResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API authenticates and authorizes requests based on an access token issued by IDaaS.
     * Ensure that the provided access token is authorized to query authentication tokens in the built-in Privileged Access Management (PAM) application of IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:read</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Lists authentication tokens.</p>
     * 
     * @param request ListAuthenticationTokensRequest
     * @return ListAuthenticationTokensResponse
     */
    public ListAuthenticationTokensResponse listAuthenticationTokens(String instanceId, ListAuthenticationTokensRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListAuthenticationTokensHeaders headers = new ListAuthenticationTokensHeaders();
        return this.listAuthenticationTokensWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves information about Employee Identity and Access Management (EIAM) groups by page.</p>
     * 
     * @param request ListGroupsRequest
     * @param headers ListGroupsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGroupsResponse
     */
    public ListGroupsResponse listGroupsWithOptions(String instanceId, String applicationId, ListGroupsRequest request, ListGroupsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.groupNameStartWith)) {
            query.put("groupNameStartWith", request.groupNameStartWith);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGroups"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/groups"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ListGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves information about Employee Identity and Access Management (EIAM) groups by page.</p>
     * 
     * @param request ListGroupsRequest
     * @return ListGroupsResponse
     */
    public ListGroupsResponse listGroups(String instanceId, String applicationId, ListGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListGroupsHeaders headers = new ListGroupsHeaders();
        return this.listGroupsWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the groups that an EIAM user is a member of.</p>
     * 
     * @param request ListGroupsForUserRequest
     * @param headers ListGroupsForUserHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGroupsForUserResponse
     */
    public ListGroupsForUserResponse listGroupsForUserWithOptions(String instanceId, String applicationId, String userId, ListGroupsForUserRequest request, ListGroupsForUserHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGroupsForUser"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/" + com.aliyun.openapiutil.Client.getEncodeParam(userId) + "/actions/listGroupsForUser"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ListGroupsForUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the groups that an EIAM user is a member of.</p>
     * 
     * @param request ListGroupsForUserRequest
     * @return ListGroupsForUserResponse
     */
    public ListGroupsForUserResponse listGroupsForUser(String instanceId, String applicationId, String userId, ListGroupsForUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListGroupsForUserHeaders headers = new ListGroupsForUserHeaders();
        return this.listGroupsForUserWithOptions(instanceId, applicationId, userId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information about all the parent organizational units of an organizational unit.</p>
     * 
     * @param request ListOrganizationalUnitParentIdsRequest
     * @param headers ListOrganizationalUnitParentIdsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOrganizationalUnitParentIdsResponse
     */
    public ListOrganizationalUnitParentIdsResponse listOrganizationalUnitParentIdsWithOptions(String instanceId, String applicationId, String organizationalUnitId, ListOrganizationalUnitParentIdsRequest request, ListOrganizationalUnitParentIdsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListOrganizationalUnitParentIds"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/organizationalUnits/" + com.aliyun.openapiutil.Client.getEncodeParam(organizationalUnitId) + "/parentIds"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ListOrganizationalUnitParentIdsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information about all the parent organizational units of an organizational unit.</p>
     * 
     * @param request ListOrganizationalUnitParentIdsRequest
     * @return ListOrganizationalUnitParentIdsResponse
     */
    public ListOrganizationalUnitParentIdsResponse listOrganizationalUnitParentIds(String instanceId, String applicationId, String organizationalUnitId, ListOrganizationalUnitParentIdsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListOrganizationalUnitParentIdsHeaders headers = new ListOrganizationalUnitParentIdsHeaders();
        return this.listOrganizationalUnitParentIdsWithOptions(instanceId, applicationId, organizationalUnitId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>To retrieve the direct child organizations of the root organization, set the request parameter as follows:</p>
     * <pre><code>{
     *   &quot;parentOrganizationalUnitId&quot;: &quot;ou_root&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query to retrieve organization information from EIAM.</p>
     * 
     * @param request ListOrganizationalUnitsRequest
     * @param headers ListOrganizationalUnitsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOrganizationalUnitsResponse
     */
    public ListOrganizationalUnitsResponse listOrganizationalUnitsWithOptions(String instanceId, String applicationId, ListOrganizationalUnitsRequest request, ListOrganizationalUnitsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentId)) {
            query.put("parentId", request.parentId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListOrganizationalUnits"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/organizationalUnits"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ListOrganizationalUnitsResponse());
    }

    /**
     * <b>description</b> :
     * <p>To retrieve the direct child organizations of the root organization, set the request parameter as follows:</p>
     * <pre><code>{
     *   &quot;parentOrganizationalUnitId&quot;: &quot;ou_root&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query to retrieve organization information from EIAM.</p>
     * 
     * @param request ListOrganizationalUnitsRequest
     * @return ListOrganizationalUnitsResponse
     */
    public ListOrganizationalUnitsResponse listOrganizationalUnits(String instanceId, String applicationId, ListOrganizationalUnitsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListOrganizationalUnitsHeaders headers = new ListOrganizationalUnitsHeaders();
        return this.listOrganizationalUnitsWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query for EIAM account information.</p>
     * 
     * @param request ListUsersRequest
     * @param headers ListUsersHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListUsersResponse
     */
    public ListUsersResponse listUsersWithOptions(String instanceId, String applicationId, ListUsersRequest request, ListUsersHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.organizationalUnitId)) {
            query.put("organizationalUnitId", request.organizationalUnitId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListUsers"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ListUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query for EIAM account information.</p>
     * 
     * @param request ListUsersRequest
     * @return ListUsersResponse
     */
    public ListUsersResponse listUsers(String instanceId, String applicationId, ListUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListUsersHeaders headers = new ListUsersHeaders();
        return this.listUsersWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries accounts in an Employee Identity and Access Management (EIAM) group.</p>
     * 
     * @param request ListUsersForGroupRequest
     * @param headers ListUsersForGroupHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListUsersForGroupResponse
     */
    public ListUsersForGroupResponse listUsersForGroupWithOptions(String instanceId, String applicationId, String groupId, ListUsersForGroupRequest request, ListUsersForGroupHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListUsersForGroup"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/groups/" + com.aliyun.openapiutil.Client.getEncodeParam(groupId) + "/actions/listUsersForGroup"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ListUsersForGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries accounts in an Employee Identity and Access Management (EIAM) group.</p>
     * 
     * @param request ListUsersForGroupRequest
     * @return ListUsersForGroupResponse
     */
    public ListUsersForGroupResponse listUsersForGroup(String instanceId, String applicationId, String groupId, ListUsersForGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ListUsersForGroupHeaders headers = new ListUsersForGroupHeaders();
        return this.listUsersForGroupWithOptions(instanceId, applicationId, groupId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API authenticates and authorizes requests based on an access token issued by IDaaS.
     * Make sure that the access token you pass has the functional authorization to access the built-in Privileged Access Management (PAM) application of IDaaS and obtain cloud account role access credentials.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|cloud_account_role:obtain_access_credential</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the temporary access credentials for a cloud account role.</p>
     * 
     * @param request ObtainCloudAccountRoleAccessCredentialRequest
     * @param headers ObtainCloudAccountRoleAccessCredentialHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ObtainCloudAccountRoleAccessCredentialResponse
     */
    public ObtainCloudAccountRoleAccessCredentialResponse obtainCloudAccountRoleAccessCredentialWithOptions(String instanceId, ObtainCloudAccountRoleAccessCredentialRequest request, ObtainCloudAccountRoleAccessCredentialHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cloudAccountRoleExternalId)) {
            query.put("cloudAccountRoleExternalId", request.cloudAccountRoleExternalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.durationSeconds)) {
            query.put("durationSeconds", request.durationSeconds);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ObtainCloudAccountRoleAccessCredential"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/cloudAccountRoles/_/actions/obtainAccessCredential"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ObtainCloudAccountRoleAccessCredentialResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API authenticates and authorizes requests based on an access token issued by IDaaS.
     * Make sure that the access token you pass has the functional authorization to access the built-in Privileged Access Management (PAM) application of IDaaS and obtain cloud account role access credentials.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|cloud_account_role:obtain_access_credential</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the temporary access credentials for a cloud account role.</p>
     * 
     * @param request ObtainCloudAccountRoleAccessCredentialRequest
     * @return ObtainCloudAccountRoleAccessCredentialResponse
     */
    public ObtainCloudAccountRoleAccessCredentialResponse obtainCloudAccountRoleAccessCredential(String instanceId, ObtainCloudAccountRoleAccessCredentialRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ObtainCloudAccountRoleAccessCredentialHeaders headers = new ObtainCloudAccountRoleAccessCredentialHeaders();
        return this.obtainCloudAccountRoleAccessCredentialWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API performs authentication and authorization based on an access token issued by IDaaS.
     * Ensure that the access token passed in has the functional authorization to obtain static credentials for the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|credential:obtain</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries credential information and retrieves the credential plaintext.</p>
     * 
     * @param request ObtainCredentialRequest
     * @param headers ObtainCredentialHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ObtainCredentialResponse
     */
    public ObtainCredentialResponse obtainCredentialWithOptions(String instanceId, ObtainCredentialRequest request, ObtainCredentialHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialIdentifier)) {
            query.put("credentialIdentifier", request.credentialIdentifier);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ObtainCredential"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/credentials/_/actions/obtain"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ObtainCredentialResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API performs authentication and authorization based on an access token issued by IDaaS.
     * Ensure that the access token passed in has the functional authorization to obtain static credentials for the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|credential:obtain</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries credential information and retrieves the credential plaintext.</p>
     * 
     * @param request ObtainCredentialRequest
     * @return ObtainCredentialResponse
     */
    public ObtainCredentialResponse obtainCredential(String instanceId, ObtainCredentialRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ObtainCredentialHeaders headers = new ObtainCredentialHeaders();
        return this.obtainCredentialWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API performs authentication and authorization based on an access token issued by IDaaS.
     * Ensure that the provided access token is authorized to access the &quot;Obtain Authentication Token&quot; feature of the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:obtain</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the plaintext of a JWT authentication token.</p>
     * 
     * @param request ObtainJwtAuthenticationTokenRequest
     * @param headers ObtainJwtAuthenticationTokenHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ObtainJwtAuthenticationTokenResponse
     */
    public ObtainJwtAuthenticationTokenResponse obtainJwtAuthenticationTokenWithOptions(String instanceId, ObtainJwtAuthenticationTokenRequest request, ObtainJwtAuthenticationTokenHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authenticationTokenId)) {
            body.put("authenticationTokenId", request.authenticationTokenId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumerId)) {
            body.put("consumerId", request.consumerId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ObtainJwtAuthenticationToken"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authenticationTokens/_/actions/obtainJwt"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ObtainJwtAuthenticationTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API performs authentication and authorization based on an access token issued by IDaaS.
     * Ensure that the provided access token is authorized to access the &quot;Obtain Authentication Token&quot; feature of the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:obtain</code>.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the plaintext of a JWT authentication token.</p>
     * 
     * @param request ObtainJwtAuthenticationTokenRequest
     * @return ObtainJwtAuthenticationTokenResponse
     */
    public ObtainJwtAuthenticationTokenResponse obtainJwtAuthenticationToken(String instanceId, ObtainJwtAuthenticationTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ObtainJwtAuthenticationTokenHeaders headers = new ObtainJwtAuthenticationTokenHeaders();
        return this.obtainJwtAuthenticationTokenWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a JWT authentication token based on a derived short token.</p>
     * 
     * @param request ObtainJwtAuthenticationTokenByDerivedShortTokenRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ObtainJwtAuthenticationTokenByDerivedShortTokenResponse
     */
    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponse obtainJwtAuthenticationTokenByDerivedShortTokenWithOptions(String instanceId, ObtainJwtAuthenticationTokenByDerivedShortTokenRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.derivedShortToken)) {
            body.put("derivedShortToken", request.derivedShortToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ObtainJwtAuthenticationTokenByDerivedShortToken"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authenticationTokens/_/actions/obtainJwtByDerivedShortToken"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ObtainJwtAuthenticationTokenByDerivedShortTokenResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a JWT authentication token based on a derived short token.</p>
     * 
     * @param request ObtainJwtAuthenticationTokenByDerivedShortTokenRequest
     * @return ObtainJwtAuthenticationTokenByDerivedShortTokenResponse
     */
    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponse obtainJwtAuthenticationTokenByDerivedShortToken(String instanceId, ObtainJwtAuthenticationTokenByDerivedShortTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.obtainJwtAuthenticationTokenByDerivedShortTokenWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies information about an Employee Identity and Access Management (EIAM) group.</p>
     * 
     * @param request PatchGroupRequest
     * @param headers PatchGroupHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return PatchGroupResponse
     */
    public PatchGroupResponse patchGroupWithOptions(String instanceId, String applicationId, String groupId, PatchGroupRequest request, PatchGroupHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.groupName)) {
            body.put("groupName", request.groupName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PatchGroup"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/groups/" + com.aliyun.openapiutil.Client.getEncodeParam(groupId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new PatchGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies information about an Employee Identity and Access Management (EIAM) group.</p>
     * 
     * @param request PatchGroupRequest
     * @return PatchGroupResponse
     */
    public PatchGroupResponse patchGroup(String instanceId, String applicationId, String groupId, PatchGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        PatchGroupHeaders headers = new PatchGroupHeaders();
        return this.patchGroupWithOptions(instanceId, applicationId, groupId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The operation conforms to the HTTP PATCH request method. The value of a parameter is modified only if the parameter is specified in the request.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies an EIAM organizational unit.</p>
     * 
     * @param request PatchOrganizationalUnitRequest
     * @param headers PatchOrganizationalUnitHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return PatchOrganizationalUnitResponse
     */
    public PatchOrganizationalUnitResponse patchOrganizationalUnitWithOptions(String instanceId, String applicationId, String organizationalUnitId, PatchOrganizationalUnitRequest request, PatchOrganizationalUnitHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.organizationalUnitName)) {
            body.put("organizationalUnitName", request.organizationalUnitName);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PatchOrganizationalUnit"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/organizationalUnits/" + com.aliyun.openapiutil.Client.getEncodeParam(organizationalUnitId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new PatchOrganizationalUnitResponse());
    }

    /**
     * <b>description</b> :
     * <p>The operation conforms to the HTTP PATCH request method. The value of a parameter is modified only if the parameter is specified in the request.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies an EIAM organizational unit.</p>
     * 
     * @param request PatchOrganizationalUnitRequest
     * @return PatchOrganizationalUnitResponse
     */
    public PatchOrganizationalUnitResponse patchOrganizationalUnit(String instanceId, String applicationId, String organizationalUnitId, PatchOrganizationalUnitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        PatchOrganizationalUnitHeaders headers = new PatchOrganizationalUnitHeaders();
        return this.patchOrganizationalUnitWithOptions(instanceId, applicationId, organizationalUnitId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Moves an organizational unit.</p>
     * 
     * @param request PatchOrganizationalUnitParentIdRequest
     * @param headers PatchOrganizationalUnitParentIdHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return PatchOrganizationalUnitParentIdResponse
     */
    public PatchOrganizationalUnitParentIdResponse patchOrganizationalUnitParentIdWithOptions(String instanceId, String applicationId, String organizationalUnitId, PatchOrganizationalUnitParentIdRequest request, PatchOrganizationalUnitParentIdHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.parentId)) {
            body.put("parentId", request.parentId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PatchOrganizationalUnitParentId"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/organizationalUnits/" + com.aliyun.openapiutil.Client.getEncodeParam(organizationalUnitId) + "/parentId"),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new PatchOrganizationalUnitParentIdResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Moves an organizational unit.</p>
     * 
     * @param request PatchOrganizationalUnitParentIdRequest
     * @return PatchOrganizationalUnitParentIdResponse
     */
    public PatchOrganizationalUnitParentIdResponse patchOrganizationalUnitParentId(String instanceId, String applicationId, String organizationalUnitId, PatchOrganizationalUnitParentIdRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        PatchOrganizationalUnitParentIdHeaders headers = new PatchOrganizationalUnitParentIdHeaders();
        return this.patchOrganizationalUnitParentIdWithOptions(instanceId, applicationId, organizationalUnitId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The operation conforms to the HTTP PATCH request method. The value of a parameter is modified only if the parameter is specified in the request.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies an Employee Identity and Access Management (EIAM) account.</p>
     * 
     * @param request PatchUserRequest
     * @param headers PatchUserHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return PatchUserResponse
     */
    public PatchUserResponse patchUserWithOptions(String instanceId, String applicationId, String userId, PatchUserRequest request, PatchUserHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customFields)) {
            body.put("customFields", request.customFields);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.email)) {
            body.put("email", request.email);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.emailVerified)) {
            body.put("emailVerified", request.emailVerified);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumber)) {
            body.put("phoneNumber", request.phoneNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumberVerified)) {
            body.put("phoneNumberVerified", request.phoneNumberVerified);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneRegion)) {
            body.put("phoneRegion", request.phoneRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            body.put("username", request.username);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PatchUser"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/" + com.aliyun.openapiutil.Client.getEncodeParam(userId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new PatchUserResponse());
    }

    /**
     * <b>description</b> :
     * <p>The operation conforms to the HTTP PATCH request method. The value of a parameter is modified only if the parameter is specified in the request.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies an Employee Identity and Access Management (EIAM) account.</p>
     * 
     * @param request PatchUserRequest
     * @return PatchUserResponse
     */
    public PatchUserResponse patchUser(String instanceId, String applicationId, String userId, PatchUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        PatchUserHeaders headers = new PatchUserHeaders();
        return this.patchUserWithOptions(instanceId, applicationId, userId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API authenticates and authorizes requests based on an access token issued by IDaaS.
     * Make sure that the access token you pass is authorized with the Manage Authentication Tokens permission for the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:manage</code>.
     * Notice: Currently, only JWT authentication tokens support this operation.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Recovers an authentication token.</p>
     * 
     * @param request ReinstateAuthenticationTokenRequest
     * @param headers ReinstateAuthenticationTokenHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ReinstateAuthenticationTokenResponse
     */
    public ReinstateAuthenticationTokenResponse reinstateAuthenticationTokenWithOptions(String instanceId, ReinstateAuthenticationTokenRequest request, ReinstateAuthenticationTokenHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.token)) {
            body.put("token", request.token);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tokenTypeHint)) {
            body.put("token_type_hint", request.tokenTypeHint);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ReinstateAuthenticationToken"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authenticationTokens/_/actions/reinstate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ReinstateAuthenticationTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API authenticates and authorizes requests based on an access token issued by IDaaS.
     * Make sure that the access token you pass is authorized with the Manage Authentication Tokens permission for the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:manage</code>.
     * Notice: Currently, only JWT authentication tokens support this operation.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Recovers an authentication token.</p>
     * 
     * @param request ReinstateAuthenticationTokenRequest
     * @return ReinstateAuthenticationTokenResponse
     */
    public ReinstateAuthenticationTokenResponse reinstateAuthenticationToken(String instanceId, ReinstateAuthenticationTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ReinstateAuthenticationTokenHeaders headers = new ReinstateAuthenticationTokenHeaders();
        return this.reinstateAuthenticationTokenWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API authenticates and authorizes requests based on an access token issued by IDaaS.
     * Ensure that the provided access token is authorized to manage authentication tokens in the built-in Privileged Access Management (PAM) application of IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:manage</code>.
     * Notice: Currently, only JWT authentication tokens support this operation.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Recovers an authentication token based on the consumer.</p>
     * 
     * @param request ReinstateAuthenticationTokenByConsumerRequest
     * @param headers ReinstateAuthenticationTokenByConsumerHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return ReinstateAuthenticationTokenByConsumerResponse
     */
    public ReinstateAuthenticationTokenByConsumerResponse reinstateAuthenticationTokenByConsumerWithOptions(String instanceId, ReinstateAuthenticationTokenByConsumerRequest request, ReinstateAuthenticationTokenByConsumerHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerId)) {
            body.put("consumerId", request.consumerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialProviderIdentifier)) {
            body.put("credentialProviderIdentifier", request.credentialProviderIdentifier);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ReinstateAuthenticationTokenByConsumer"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authenticationTokens/_/actions/reinstateByConsumer"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ReinstateAuthenticationTokenByConsumerResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API authenticates and authorizes requests based on an access token issued by IDaaS.
     * Ensure that the provided access token is authorized to manage authentication tokens in the built-in Privileged Access Management (PAM) application of IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:manage</code>.
     * Notice: Currently, only JWT authentication tokens support this operation.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Recovers an authentication token based on the consumer.</p>
     * 
     * @param request ReinstateAuthenticationTokenByConsumerRequest
     * @return ReinstateAuthenticationTokenByConsumerResponse
     */
    public ReinstateAuthenticationTokenByConsumerResponse reinstateAuthenticationTokenByConsumer(String instanceId, ReinstateAuthenticationTokenByConsumerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        ReinstateAuthenticationTokenByConsumerHeaders headers = new ReinstateAuthenticationTokenByConsumerHeaders();
        return this.reinstateAuthenticationTokenByConsumerWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes an EIAM account from one or more EIAM organizational units. The operation succeeds even if the account is not in the specified organizational units.</p>
     * 
     * @param request RemoveUserFromOrganizationalUnitsRequest
     * @param headers RemoveUserFromOrganizationalUnitsHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveUserFromOrganizationalUnitsResponse
     */
    public RemoveUserFromOrganizationalUnitsResponse removeUserFromOrganizationalUnitsWithOptions(String instanceId, String applicationId, String userId, RemoveUserFromOrganizationalUnitsRequest request, RemoveUserFromOrganizationalUnitsHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.organizationalUnitIds)) {
            body.put("organizationalUnitIds", request.organizationalUnitIds);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveUserFromOrganizationalUnits"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/" + com.aliyun.openapiutil.Client.getEncodeParam(userId) + "/actions/removeUserFromOrganizationalUnits"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new RemoveUserFromOrganizationalUnitsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes an EIAM account from one or more EIAM organizational units. The operation succeeds even if the account is not in the specified organizational units.</p>
     * 
     * @param request RemoveUserFromOrganizationalUnitsRequest
     * @return RemoveUserFromOrganizationalUnitsResponse
     */
    public RemoveUserFromOrganizationalUnitsResponse removeUserFromOrganizationalUnits(String instanceId, String applicationId, String userId, RemoveUserFromOrganizationalUnitsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        RemoveUserFromOrganizationalUnitsHeaders headers = new RemoveUserFromOrganizationalUnitsHeaders();
        return this.removeUserFromOrganizationalUnitsWithOptions(instanceId, applicationId, userId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes multiple Employee Identity and Access Management (EIAM) accounts from an EIAM group. If an account does not belong to the group, the removal succeeds by default.</p>
     * 
     * @param request RemoveUsersFromGroupRequest
     * @param headers RemoveUsersFromGroupHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveUsersFromGroupResponse
     */
    public RemoveUsersFromGroupResponse removeUsersFromGroupWithOptions(String instanceId, String applicationId, String groupId, RemoveUsersFromGroupRequest request, RemoveUsersFromGroupHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.userIds)) {
            body.put("userIds", request.userIds);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveUsersFromGroup"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/groups/" + com.aliyun.openapiutil.Client.getEncodeParam(groupId) + "/actions/removeUsersFromGroup"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new RemoveUsersFromGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes multiple Employee Identity and Access Management (EIAM) accounts from an EIAM group. If an account does not belong to the group, the removal succeeds by default.</p>
     * 
     * @param request RemoveUsersFromGroupRequest
     * @return RemoveUsersFromGroupResponse
     */
    public RemoveUsersFromGroupResponse removeUsersFromGroup(String instanceId, String applicationId, String groupId, RemoveUsersFromGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        RemoveUsersFromGroupHeaders headers = new RemoveUsersFromGroupHeaders();
        return this.removeUsersFromGroupWithOptions(instanceId, applicationId, groupId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API uses an access token issued by IDaaS for authentication and authorization.
     * Ensure that the provided access token is authorized to manage authentication tokens for the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:manage</code>.
     * Notice: Currently, only JWT-based authentication tokens support this operation.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Revokes an authentication token.</p>
     * 
     * @param request RevokeAuthenticationTokenRequest
     * @param headers RevokeAuthenticationTokenHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return RevokeAuthenticationTokenResponse
     */
    public RevokeAuthenticationTokenResponse revokeAuthenticationTokenWithOptions(String instanceId, RevokeAuthenticationTokenRequest request, RevokeAuthenticationTokenHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.token)) {
            body.put("token", request.token);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tokenTypeHint)) {
            body.put("token_type_hint", request.tokenTypeHint);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RevokeAuthenticationToken"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authenticationTokens/_/actions/revoke"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new RevokeAuthenticationTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API uses an access token issued by IDaaS for authentication and authorization.
     * Ensure that the provided access token is authorized to manage authentication tokens for the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:manage</code>.
     * Notice: Currently, only JWT-based authentication tokens support this operation.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Revokes an authentication token.</p>
     * 
     * @param request RevokeAuthenticationTokenRequest
     * @return RevokeAuthenticationTokenResponse
     */
    public RevokeAuthenticationTokenResponse revokeAuthenticationToken(String instanceId, RevokeAuthenticationTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        RevokeAuthenticationTokenHeaders headers = new RevokeAuthenticationTokenHeaders();
        return this.revokeAuthenticationTokenWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API performs identity authentication and authorization based on the access token issued by IDaaS.
     * Ensure that the access token you pass has the required permissions to access the &quot;Manage Authentication Tokens&quot; feature of the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:manage</code>.
     * Notice: Currently, only JWT authentication tokens support this operation.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Revokes an authentication token based on the consumer.</p>
     * 
     * @param request RevokeAuthenticationTokenByConsumerRequest
     * @param headers RevokeAuthenticationTokenByConsumerHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return RevokeAuthenticationTokenByConsumerResponse
     */
    public RevokeAuthenticationTokenByConsumerResponse revokeAuthenticationTokenByConsumerWithOptions(String instanceId, RevokeAuthenticationTokenByConsumerRequest request, RevokeAuthenticationTokenByConsumerHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerId)) {
            body.put("consumerId", request.consumerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialProviderIdentifier)) {
            body.put("credentialProviderIdentifier", request.credentialProviderIdentifier);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RevokeAuthenticationTokenByConsumer"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authenticationTokens/_/actions/revokeByConsumer"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new RevokeAuthenticationTokenByConsumerResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API performs identity authentication and authorization based on the access token issued by IDaaS.
     * Ensure that the access token you pass has the required permissions to access the &quot;Manage Authentication Tokens&quot; feature of the built-in Privileged Access Management (PAM) application in IDaaS.</p>
     * <blockquote>
     * <p>The corresponding scope is <code>urn:cloud:idaas:pam|authentication_token:manage</code>.
     * Notice: Currently, only JWT authentication tokens support this operation.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Revokes an authentication token based on the consumer.</p>
     * 
     * @param request RevokeAuthenticationTokenByConsumerRequest
     * @return RevokeAuthenticationTokenByConsumerResponse
     */
    public RevokeAuthenticationTokenByConsumerResponse revokeAuthenticationTokenByConsumer(String instanceId, RevokeAuthenticationTokenByConsumerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        RevokeAuthenticationTokenByConsumerHeaders headers = new RevokeAuthenticationTokenByConsumerHeaders();
        return this.revokeAuthenticationTokenByConsumerWithOptions(instanceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes a specified access token or refresh token.</p>
     * 
     * @param request RevokeTokenRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RevokeTokenResponse
     */
    public RevokeTokenResponse revokeTokenWithOptions(String instanceId, String applicationId, RevokeTokenRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientId)) {
            query.put("client_id", request.clientId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientSecret)) {
            query.put("client_secret", request.clientSecret);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.token)) {
            query.put("token", request.token);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tokenTypeHint)) {
            query.put("token_type_hint", request.tokenTypeHint);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RevokeToken"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/oauth2/revoke"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new RevokeTokenResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes a specified access token or refresh token.</p>
     * 
     * @param request RevokeTokenRequest
     * @return RevokeTokenResponse
     */
    public RevokeTokenResponse revokeToken(String instanceId, String applicationId, RevokeTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.revokeTokenWithOptions(instanceId, applicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the primary organization for an EIAM account. This operation removes the account from the old primary organization and adds it to the new one.</p>
     * 
     * @param request SetUserPrimaryOrganizationalUnitRequest
     * @param headers SetUserPrimaryOrganizationalUnitHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetUserPrimaryOrganizationalUnitResponse
     */
    public SetUserPrimaryOrganizationalUnitResponse setUserPrimaryOrganizationalUnitWithOptions(String instanceId, String applicationId, String userId, SetUserPrimaryOrganizationalUnitRequest request, SetUserPrimaryOrganizationalUnitHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.organizationalUnitId)) {
            body.put("organizationalUnitId", request.organizationalUnitId);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetUserPrimaryOrganizationalUnit"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/" + com.aliyun.openapiutil.Client.getEncodeParam(userId) + "/actions/setUserPrimaryOrganizationalUnit"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new SetUserPrimaryOrganizationalUnitResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the primary organization for an EIAM account. This operation removes the account from the old primary organization and adds it to the new one.</p>
     * 
     * @param request SetUserPrimaryOrganizationalUnitRequest
     * @return SetUserPrimaryOrganizationalUnitResponse
     */
    public SetUserPrimaryOrganizationalUnitResponse setUserPrimaryOrganizationalUnit(String instanceId, String applicationId, String userId, SetUserPrimaryOrganizationalUnitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        SetUserPrimaryOrganizationalUnitHeaders headers = new SetUserPrimaryOrganizationalUnitHeaders();
        return this.setUserPrimaryOrganizationalUnitWithOptions(instanceId, applicationId, userId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the password information of a specified EIAM account.</p>
     * 
     * @param request UpdateUserPasswordRequest
     * @param headers UpdateUserPasswordHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateUserPasswordResponse
     */
    public UpdateUserPasswordResponse updateUserPasswordWithOptions(String instanceId, String applicationId, String userId, UpdateUserPasswordRequest request, UpdateUserPasswordHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            body.put("password", request.password);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.authorization)) {
            realHeaders.put("Authorization", com.aliyun.teautil.Common.toJSONString(headers.authorization));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateUserPassword"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/" + com.aliyun.openapiutil.Client.getEncodeParam(applicationId) + "/users/" + com.aliyun.openapiutil.Client.getEncodeParam(userId) + "/actions/updateUserPassword"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new UpdateUserPasswordResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the password information of a specified EIAM account.</p>
     * 
     * @param request UpdateUserPasswordRequest
     * @return UpdateUserPasswordResponse
     */
    public UpdateUserPasswordResponse updateUserPassword(String instanceId, String applicationId, String userId, UpdateUserPasswordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateUserPasswordHeaders headers = new UpdateUserPasswordHeaders();
        return this.updateUserPasswordWithOptions(instanceId, applicationId, userId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Currently, only JWT authentication tokens support this operation.</notice></p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Validates an authentication token.</p>
     * 
     * @param request ValidateAuthenticationTokenRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ValidateAuthenticationTokenResponse
     */
    public ValidateAuthenticationTokenResponse validateAuthenticationTokenWithOptions(String instanceId, ValidateAuthenticationTokenRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.token)) {
            body.put("token", request.token);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tokenTypeHint)) {
            body.put("token_type_hint", request.tokenTypeHint);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ValidateAuthenticationToken"),
            new TeaPair("version", "2022-02-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/" + com.aliyun.openapiutil.Client.getEncodeParam(instanceId) + "/authenticationTokens/_/actions/validate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "Anonymous"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.doROARequest(params.action, params.version, params.protocol, params.method, params.authType, params.pathname, params.bodyType, req, runtime), new ValidateAuthenticationTokenResponse());
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Currently, only JWT authentication tokens support this operation.</notice></p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Validates an authentication token.</p>
     * 
     * @param request ValidateAuthenticationTokenRequest
     * @return ValidateAuthenticationTokenResponse
     */
    public ValidateAuthenticationTokenResponse validateAuthenticationToken(String instanceId, ValidateAuthenticationTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.validateAuthenticationTokenWithOptions(instanceId, request, headers, runtime);
    }
}
