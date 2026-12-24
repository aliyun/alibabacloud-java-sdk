// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308;

import com.aliyun.tea.*;
import com.aliyun.eds_user20210308.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "eds-user";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("eds-user", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Associates specified user groups with a specified logon policy.</p>
     * 
     * @param request AttachUserLoginPolicyUserGroupsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AttachUserLoginPolicyUserGroupsResponse
     */
    public AttachUserLoginPolicyUserGroupsResponse attachUserLoginPolicyUserGroupsWithOptions(AttachUserLoginPolicyUserGroupsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyId)) {
            query.put("PolicyId", request.policyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userGroupIds)) {
            query.put("UserGroupIds", request.userGroupIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AttachUserLoginPolicyUserGroups"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AttachUserLoginPolicyUserGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Associates specified user groups with a specified logon policy.</p>
     * 
     * @param request AttachUserLoginPolicyUserGroupsRequest
     * @return AttachUserLoginPolicyUserGroupsResponse
     */
    public AttachUserLoginPolicyUserGroupsResponse attachUserLoginPolicyUserGroups(AttachUserLoginPolicyUserGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.attachUserLoginPolicyUserGroupsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Grants SASE service authorization.</p>
     * 
     * @param request AuthorizeSaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AuthorizeSaseResponse
     */
    public AuthorizeSaseResponse authorizeSaseWithOptions(AuthorizeSaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AuthorizeSase"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AuthorizeSaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Grants SASE service authorization.</p>
     * 
     * @param request AuthorizeSaseRequest
     * @return AuthorizeSaseResponse
     */
    public AuthorizeSaseResponse authorizeSase(AuthorizeSaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.authorizeSaseWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes custom user properties in batches.</p>
     * 
     * @param request BatchDeleteUserPropertiesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchDeleteUserPropertiesResponse
     */
    public BatchDeleteUserPropertiesResponse batchDeleteUserPropertiesWithOptions(BatchDeleteUserPropertiesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.properties)) {
            query.put("Properties", request.properties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.users)) {
            query.put("Users", request.users);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchDeleteUserProperties"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchDeleteUserPropertiesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes custom user properties in batches.</p>
     * 
     * @param request BatchDeleteUserPropertiesRequest
     * @return BatchDeleteUserPropertiesResponse
     */
    public BatchDeleteUserPropertiesResponse batchDeleteUserProperties(BatchDeleteUserPropertiesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchDeleteUserPropertiesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>A convenience account with local administrator permissions can install software or modify specific system settings on the cloud desktop.</p>
     * 
     * <b>summary</b> : 
     * <p>Grants or revokes local administrator permissions on a cloud desktop for a convenience account.</p>
     * 
     * @param request BatchSetDesktopManagerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchSetDesktopManagerResponse
     */
    public BatchSetDesktopManagerResponse batchSetDesktopManagerWithOptions(BatchSetDesktopManagerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isDesktopManager)) {
            body.put("IsDesktopManager", request.isDesktopManager);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.users)) {
            body.put("Users", request.users);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchSetDesktopManager"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchSetDesktopManagerResponse());
    }

    /**
     * <b>description</b> :
     * <p>A convenience account with local administrator permissions can install software or modify specific system settings on the cloud desktop.</p>
     * 
     * <b>summary</b> : 
     * <p>Grants or revokes local administrator permissions on a cloud desktop for a convenience account.</p>
     * 
     * @param request BatchSetDesktopManagerRequest
     * @return BatchSetDesktopManagerResponse
     */
    public BatchSetDesktopManagerResponse batchSetDesktopManager(BatchSetDesktopManagerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchSetDesktopManagerWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sets custom user properties in batches.</p>
     * 
     * @param request BatchSetUserPropertiesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchSetUserPropertiesResponse
     */
    public BatchSetUserPropertiesResponse batchSetUserPropertiesWithOptions(BatchSetUserPropertiesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.properties)) {
            query.put("Properties", request.properties);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.users)) {
            query.put("Users", request.users);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchSetUserProperties"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchSetUserPropertiesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sets custom user properties in batches.</p>
     * 
     * @param request BatchSetUserPropertiesRequest
     * @return BatchSetUserPropertiesResponse
     */
    public BatchSetUserPropertiesResponse batchSetUserProperties(BatchSetUserPropertiesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchSetUserPropertiesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels SASE tasks.</p>
     * 
     * @param request CancelSaseTasksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelSaseTasksResponse
     */
    public CancelSaseTasksResponse cancelSaseTasksWithOptions(CancelSaseTasksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskIds)) {
            query.put("TaskIds", request.taskIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelSaseTasks"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelSaseTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels SASE tasks.</p>
     * 
     * @param request CancelSaseTasksRequest
     * @return CancelSaseTasksResponse
     */
    public CancelSaseTasksResponse cancelSaseTasks(CancelSaseTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.cancelSaseTasksWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the logon password of a user in administrator activation mode.</p>
     * 
     * @param request ChangeUserPasswordRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChangeUserPasswordResponse
     */
    public ChangeUserPasswordResponse changeUserPasswordWithOptions(ChangeUserPasswordRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserId)) {
            body.put("EndUserId", request.endUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.newPassword)) {
            body.put("NewPassword", request.newPassword);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ChangeUserPassword"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ChangeUserPasswordResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the logon password of a user in administrator activation mode.</p>
     * 
     * @param request ChangeUserPasswordRequest
     * @return ChangeUserPasswordResponse
     */
    public ChangeUserPasswordResponse changeUserPassword(ChangeUserPasswordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.changeUserPasswordWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries whether the current caller has SASE service authorization.</p>
     * 
     * @param request CheckSasePermissionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckSasePermissionResponse
     */
    public CheckSasePermissionResponse checkSasePermissionWithOptions(CheckSasePermissionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckSasePermission"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckSasePermissionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries whether the current caller has SASE service authorization.</p>
     * 
     * @param request CheckSasePermissionRequest
     * @return CheckSasePermissionResponse
     */
    public CheckSasePermissionResponse checkSasePermission(CheckSasePermissionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkSasePermissionWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the number of convenience accounts associated with a specified custom property.</p>
     * 
     * @param request CheckUsedPropertyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckUsedPropertyResponse
     */
    public CheckUsedPropertyResponse checkUsedPropertyWithOptions(CheckUsedPropertyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyId)) {
            query.put("PropertyId", request.propertyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckUsedProperty"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckUsedPropertyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the number of convenience accounts associated with a specified custom property.</p>
     * 
     * @param request CheckUsedPropertyRequest
     * @return CheckUsedPropertyResponse
     */
    public CheckUsedPropertyResponse checkUsedProperty(CheckUsedPropertyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkUsedPropertyWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the number of convenience accounts associated with a specified custom property value.</p>
     * 
     * @param request CheckUsedPropertyValueRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckUsedPropertyValueResponse
     */
    public CheckUsedPropertyValueResponse checkUsedPropertyValueWithOptions(CheckUsedPropertyValueRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyId)) {
            query.put("PropertyId", request.propertyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyValueId)) {
            query.put("PropertyValueId", request.propertyValueId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckUsedPropertyValue"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckUsedPropertyValueResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the number of convenience accounts associated with a specified custom property value.</p>
     * 
     * @param request CheckUsedPropertyValueRequest
     * @return CheckUsedPropertyValueResponse
     */
    public CheckUsedPropertyValueResponse checkUsedPropertyValue(CheckUsedPropertyValueRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkUsedPropertyValueWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a user group.</p>
     * 
     * @param request CreateGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGroupResponse
     */
    public CreateGroupResponse createGroupWithOptions(CreateGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupName)) {
            query.put("GroupName", request.groupName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentGroupId)) {
            query.put("ParentGroupId", request.parentGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.solutionId)) {
            query.put("SolutionId", request.solutionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGroup"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a user group.</p>
     * 
     * @param request CreateGroupRequest
     * @return CreateGroupResponse
     */
    public CreateGroupResponse createGroup(CreateGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an organization.</p>
     * 
     * @param request CreateOrgRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOrgResponse
     */
    public CreateOrgResponse createOrgWithOptions(CreateOrgRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgName)) {
            query.put("OrgName", request.orgName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentOrgId)) {
            query.put("ParentOrgId", request.parentOrgId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOrg"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateOrgResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an organization.</p>
     * 
     * @param request CreateOrgRequest
     * @return CreateOrgResponse
     */
    public CreateOrgResponse createOrg(CreateOrgRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createOrgWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can create up to 10 different properties under an Alibaba Cloud account. Each property includes a property key (PropertyKey) and multiple property values (PropertyValue).</li>
     * <li>You can add up to 50 different property values to a single property.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a user property.</p>
     * 
     * @param request CreatePropertyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePropertyResponse
     */
    public CreatePropertyResponse createPropertyWithOptions(CreatePropertyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyKey)) {
            body.put("PropertyKey", request.propertyKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyValues)) {
            body.put("PropertyValues", request.propertyValues);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateProperty"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePropertyResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can create up to 10 different properties under an Alibaba Cloud account. Each property includes a property key (PropertyKey) and multiple property values (PropertyValue).</li>
     * <li>You can add up to 50 different property values to a single property.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a user property.</p>
     * 
     * @param request CreatePropertyRequest
     * @return CreatePropertyResponse
     */
    public CreatePropertyResponse createProperty(CreatePropertyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createPropertyWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The number of resource groups in each categorization is subject to the enterprise resource group quota limit. By default, a maximum of 20 resource groups are allowed for each categorization, but the quota limit configured for your enterprise may vary. If the quota limit is reached, the ExceedNumberQuota error is returned. You can invoke the DescribeResourceGroups operation to query the number of existing resource groups in the corresponding categorization.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a resource group.</p>
     * 
     * @param request CreateResourceGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateResourceGroupResponse
     */
    public CreateResourceGroupResponse createResourceGroupWithOptions(CreateResourceGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAliyunResourceGroup)) {
            query.put("EnableAliyunResourceGroup", request.enableAliyunResourceGroup);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isResourceGroupWithOfficeSite)) {
            query.put("IsResourceGroupWithOfficeSite", request.isResourceGroupWithOfficeSite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platform)) {
            query.put("Platform", request.platform);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceClassification)) {
            query.put("ResourceClassification", request.resourceClassification);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupDescription)) {
            query.put("ResourceGroupDescription", request.resourceGroupDescription);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupName)) {
            query.put("ResourceGroupName", request.resourceGroupName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateResourceGroup"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateResourceGroupResponse());
    }

    /**
     * <b>description</b> :
     * <p>The number of resource groups in each categorization is subject to the enterprise resource group quota limit. By default, a maximum of 20 resource groups are allowed for each categorization, but the quota limit configured for your enterprise may vary. If the quota limit is reached, the ExceedNumberQuota error is returned. You can invoke the DescribeResourceGroups operation to query the number of existing resource groups in the corresponding categorization.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a resource group.</p>
     * 
     * @param request CreateResourceGroupRequest
     * @return CreateResourceGroupResponse
     */
    public CreateResourceGroupResponse createResourceGroup(CreateResourceGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createResourceGroupWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;A convenience account is an account system dedicated to Wuying Workspace, which is suitable for simple scenarios where you do not want to connect to an enterprise Active Directory (AD). The information of a convenience account includes the username, email address, and phone number. The username is required, and you must specify at least one of the email address and phone number.
     * &lt;props=&quot;intl&quot;&gt;A convenience account is an account system dedicated to Wuying Workspace, which is suitable for simple scenarios where you do not want to connect to an enterprise Active Directory (AD). The information of a convenience account includes the username and email address, both of which are required.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a convenience account for an end user.</p>
     * 
     * @param request CreateUsersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateUsersResponse
     */
    public CreateUsersResponse createUsersWithOptions(CreateUsersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoLockTime)) {
            query.put("AutoLockTime", request.autoLockTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isLocalAdmin)) {
            query.put("IsLocalAdmin", request.isLocalAdmin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.passwordExpireDays)) {
            query.put("PasswordExpireDays", request.passwordExpireDays);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            body.put("Password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.users)) {
            body.put("Users", request.users);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateUsers"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateUsersResponse());
    }

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;A convenience account is an account system dedicated to Wuying Workspace, which is suitable for simple scenarios where you do not want to connect to an enterprise Active Directory (AD). The information of a convenience account includes the username, email address, and phone number. The username is required, and you must specify at least one of the email address and phone number.
     * &lt;props=&quot;intl&quot;&gt;A convenience account is an account system dedicated to Wuying Workspace, which is suitable for simple scenarios where you do not want to connect to an enterprise Active Directory (AD). The information of a convenience account includes the username and email address, both of which are required.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a convenience account for an end user.</p>
     * 
     * @param request CreateUsersRequest
     * @return CreateUsersResponse
     */
    public CreateUsersResponse createUsers(CreateUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createUsersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a resource group.</p>
     * 
     * @param request DeleteResourceGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteResourceGroupResponse
     */
    public DeleteResourceGroupResponse deleteResourceGroupWithOptions(DeleteResourceGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupIds)) {
            query.put("ResourceGroupIds", request.resourceGroupIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteResourceGroup"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteResourceGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a resource group.</p>
     * 
     * @param request DeleteResourceGroupRequest
     * @return DeleteResourceGroupResponse
     */
    public DeleteResourceGroupResponse deleteResourceGroup(DeleteResourceGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteResourceGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes the identity provider metadata of a specified SAML identity source.</p>
     * 
     * @param request DeleteSamlIdpMetadataRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSamlIdpMetadataResponse
     */
    public DeleteSamlIdpMetadataResponse deleteSamlIdpMetadataWithOptions(DeleteSamlIdpMetadataRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.idpId)) {
            body.put("IdpId", request.idpId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSamlIdpMetadata"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSamlIdpMetadataResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes the identity provider metadata of a specified SAML identity source.</p>
     * 
     * @param request DeleteSamlIdpMetadataRequest
     * @return DeleteSamlIdpMetadataResponse
     */
    public DeleteSamlIdpMetadataResponse deleteSamlIdpMetadata(DeleteSamlIdpMetadataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteSamlIdpMetadataWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates a user from a user property.</p>
     * 
     * @param request DeleteUserPropertyValueRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteUserPropertyValueResponse
     */
    public DeleteUserPropertyValueResponse deleteUserPropertyValueWithOptions(DeleteUserPropertyValueRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyId)) {
            body.put("PropertyId", request.propertyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyValueId)) {
            body.put("PropertyValueId", request.propertyValueId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userId)) {
            body.put("UserId", request.userId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteUserPropertyValue"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteUserPropertyValueResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates a user from a user property.</p>
     * 
     * @param request DeleteUserPropertyValueRequest
     * @return DeleteUserPropertyValueResponse
     */
    public DeleteUserPropertyValueResponse deleteUserPropertyValue(DeleteUserPropertyValueRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteUserPropertyValueWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of bound RAM user IDs.</p>
     * 
     * @param request DescribeBoundRamUsersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeBoundRamUsersResponse
     */
    public DescribeBoundRamUsersResponse describeBoundRamUsersWithOptions(DescribeBoundRamUsersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeBoundRamUsers"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeBoundRamUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of bound RAM user IDs.</p>
     * 
     * @param request DescribeBoundRamUsersRequest
     * @return DescribeBoundRamUsersResponse
     */
    public DescribeBoundRamUsersResponse describeBoundRamUsers(DescribeBoundRamUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeBoundRamUsersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the members of a user group.</p>
     * 
     * @param request DescribeGroupUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGroupUserResponse
     */
    public DescribeGroupUserResponse describeGroupUserWithOptions(DescribeGroupUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            query.put("Filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            query.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.solutionId)) {
            query.put("SolutionId", request.solutionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGroupUser"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGroupUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the members of a user group.</p>
     * 
     * @param request DescribeGroupUserRequest
     * @return DescribeGroupUserResponse
     */
    public DescribeGroupUserResponse describeGroupUser(DescribeGroupUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGroupUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries user groups.</p>
     * 
     * @param request DescribeGroupsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGroupsResponse
     */
    public DescribeGroupsResponse describeGroupsWithOptions(DescribeGroupsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.excludeAttachedLoginPolicyGroups)) {
            query.put("ExcludeAttachedLoginPolicyGroups", request.excludeAttachedLoginPolicyGroups);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            query.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupName)) {
            query.put("GroupName", request.groupName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.idpId)) {
            query.put("IdpId", request.idpId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.loginPolicyId)) {
            query.put("LoginPolicyId", request.loginPolicyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.solutionId)) {
            query.put("SolutionId", request.solutionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transferFileNeedApproval)) {
            query.put("TransferFileNeedApproval", request.transferFileNeedApproval);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGroups"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries user groups.</p>
     * 
     * @param request DescribeGroupsRequest
     * @return DescribeGroupsResponse
     */
    public DescribeGroupsResponse describeGroups(DescribeGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGroupsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the content of an API key.</p>
     * 
     * @param request DescribeKeyContentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeKeyContentResponse
     */
    public DescribeKeyContentResponse describeKeyContentWithOptions(DescribeKeyContentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keyId)) {
            query.put("KeyId", request.keyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeKeyContent"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeKeyContentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the content of an API key.</p>
     * 
     * @param request DescribeKeyContentRequest
     * @return DescribeKeyContentResponse
     */
    public DescribeKeyContentResponse describeKeyContent(DescribeKeyContentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeKeyContentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the virtual MFA devices bound to convenience accounts.</p>
     * 
     * @param request DescribeMfaDevicesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeMfaDevicesResponse
     */
    public DescribeMfaDevicesResponse describeMfaDevicesWithOptions(DescribeMfaDevicesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adDomain)) {
            query.put("AdDomain", request.adDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserIds)) {
            query.put("EndUserIds", request.endUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            query.put("Filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serialNumbers)) {
            query.put("SerialNumbers", request.serialNumbers);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeMfaDevices"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeMfaDevicesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the virtual MFA devices bound to convenience accounts.</p>
     * 
     * @param request DescribeMfaDevicesRequest
     * @return DescribeMfaDevicesResponse
     */
    public DescribeMfaDevicesResponse describeMfaDevices(DescribeMfaDevicesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeMfaDevicesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries subordinate organizations.</p>
     * 
     * @param request DescribeOrgByLayerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeOrgByLayerResponse
     */
    public DescribeOrgByLayerResponse describeOrgByLayerWithOptions(DescribeOrgByLayerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgName)) {
            body.put("OrgName", request.orgName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentOrgId)) {
            body.put("ParentOrgId", request.parentOrgId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeOrgByLayer"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeOrgByLayerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries subordinate organizations.</p>
     * 
     * @param request DescribeOrgByLayerRequest
     * @return DescribeOrgByLayerResponse
     */
    public DescribeOrgByLayerResponse describeOrgByLayer(DescribeOrgByLayerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeOrgByLayerWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Organizations use a tree structure. The root organization ID is org-aliyun-wy-org-id.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of organizations.</p>
     * 
     * @param tmpReq DescribeOrgsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeOrgsResponse
     */
    public DescribeOrgsResponse describeOrgsWithOptions(DescribeOrgsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DescribeOrgsShrinkRequest request = new DescribeOrgsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.showExtras)) {
            request.showExtrasShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.showExtras, "ShowExtras", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeOrgIds)) {
            query.put("IncludeOrgIds", request.includeOrgIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isQueryAllSubOrgs)) {
            query.put("IsQueryAllSubOrgs", request.isQueryAllSubOrgs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgName)) {
            query.put("OrgName", request.orgName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentOrgId)) {
            query.put("ParentOrgId", request.parentOrgId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.showExtrasShrink)) {
            query.put("ShowExtras", request.showExtrasShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeOrgs"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeOrgsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Organizations use a tree structure. The root organization ID is org-aliyun-wy-org-id.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of organizations.</p>
     * 
     * @param request DescribeOrgsRequest
     * @return DescribeOrgsResponse
     */
    public DescribeOrgsResponse describeOrgs(DescribeOrgsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeOrgsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries resource groups.</p>
     * 
     * @param request DescribeResourceGroupsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeResourceGroupsResponse
     */
    public DescribeResourceGroupsResponse describeResourceGroupsWithOptions(DescribeResourceGroupsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aliyunResourceGroupIds)) {
            query.put("AliyunResourceGroupIds", request.aliyunResourceGroupIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.needContainResourceGroupWithOfficeSite)) {
            query.put("NeedContainResourceGroupWithOfficeSite", request.needContainResourceGroupWithOfficeSite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platform)) {
            query.put("Platform", request.platform);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceClassification)) {
            query.put("ResourceClassification", request.resourceClassification);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupIds)) {
            query.put("ResourceGroupIds", request.resourceGroupIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupName)) {
            query.put("ResourceGroupName", request.resourceGroupName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeResourceGroups"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeResourceGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries resource groups.</p>
     * 
     * @param request DescribeResourceGroupsRequest
     * @return DescribeResourceGroupsResponse
     */
    public DescribeResourceGroupsResponse describeResourceGroups(DescribeResourceGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeResourceGroupsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries applications.</p>
     * 
     * @param request DescribeThirdAppsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeThirdAppsResponse
     */
    public DescribeThirdAppsResponse describeThirdAppsWithOptions(DescribeThirdAppsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKeys)) {
            query.put("AppKeys", request.appKeys);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeThirdApps"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeThirdAppsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries applications.</p>
     * 
     * @param request DescribeThirdAppsRequest
     * @return DescribeThirdAppsResponse
     */
    public DescribeThirdAppsResponse describeThirdApps(DescribeThirdAppsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeThirdAppsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic information of a user.</p>
     * 
     * @param request DescribeUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeUserResponse
     */
    public DescribeUserResponse describeUserWithOptions(DescribeUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserId)) {
            query.put("EndUserId", request.endUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.requireExtraAttributes)) {
            query.put("RequireExtraAttributes", request.requireExtraAttributes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeUser"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic information of a user.</p>
     * 
     * @param request DescribeUserRequest
     * @return DescribeUserResponse
     */
    public DescribeUserResponse describeUser(DescribeUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries logon policies.</p>
     * 
     * @param request DescribeUserLoginPoliciesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeUserLoginPoliciesResponse
     */
    public DescribeUserLoginPoliciesResponse describeUserLoginPoliciesWithOptions(DescribeUserLoginPoliciesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyIds)) {
            query.put("PolicyIds", request.policyIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeUserLoginPolicies"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeUserLoginPoliciesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries logon policies.</p>
     * 
     * @param request DescribeUserLoginPoliciesRequest
     * @return DescribeUserLoginPoliciesResponse
     */
    public DescribeUserLoginPoliciesResponse describeUserLoginPolicies(DescribeUserLoginPoliciesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeUserLoginPoliciesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information about convenience accounts, such as usernames, email addresses, and remarks.</p>
     * 
     * @param tmpReq DescribeUsersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeUsersResponse
     */
    public DescribeUsersResponse describeUsersWithOptions(DescribeUsersRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DescribeUsersShrinkRequest request = new DescribeUsersShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filterMap)) {
            request.filterMapShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filterMap, "FilterMap", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filterWithAssignedResource)) {
            request.filterWithAssignedResourceShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filterWithAssignedResource, "FilterWithAssignedResource", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filterWithAssignedResources)) {
            request.filterWithAssignedResourcesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filterWithAssignedResources, "FilterWithAssignedResources", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.showExtras)) {
            request.showExtrasShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.showExtras, "ShowExtras", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            query.put("Filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterMapShrink)) {
            query.put("FilterMap", request.filterMapShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            body.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserIds)) {
            body.put("EndUserIds", request.endUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.excludeEndUserIds)) {
            body.put("ExcludeEndUserIds", request.excludeEndUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.excludeGroupId)) {
            body.put("ExcludeGroupId", request.excludeGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterWithAssignedResourceShrink)) {
            body.put("FilterWithAssignedResource", request.filterWithAssignedResourceShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterWithAssignedResourcesShrink)) {
            body.put("FilterWithAssignedResources", request.filterWithAssignedResourcesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isQueryAllSubOrgs)) {
            body.put("IsQueryAllSubOrgs", request.isQueryAllSubOrgs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgId)) {
            body.put("OrgId", request.orgId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.showExtrasShrink)) {
            body.put("ShowExtras", request.showExtrasShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.solutionId)) {
            body.put("SolutionId", request.solutionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeUsers"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information about convenience accounts, such as usernames, email addresses, and remarks.</p>
     * 
     * @param request DescribeUsersRequest
     * @return DescribeUsersResponse
     */
    public DescribeUsersResponse describeUsers(DescribeUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeUsersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic information of users.</p>
     * 
     * @param request DescribeUsersBasicInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeUsersBasicInfoResponse
     */
    public DescribeUsersBasicInfoResponse describeUsersBasicInfoWithOptions(DescribeUsersBasicInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserIds)) {
            query.put("EndUserIds", request.endUserIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeUsersBasicInfo"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeUsersBasicInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic information of users.</p>
     * 
     * @param request DescribeUsersBasicInfoRequest
     * @return DescribeUsersBasicInfoResponse
     */
    public DescribeUsersBasicInfoResponse describeUsersBasicInfo(DescribeUsersBasicInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeUsersBasicInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic user information by WyId.</p>
     * 
     * @param request DescribeUsersBasicInfoByWyIdRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeUsersBasicInfoByWyIdResponse
     */
    public DescribeUsersBasicInfoByWyIdResponse describeUsersBasicInfoByWyIdWithOptions(DescribeUsersBasicInfoByWyIdRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.wyIds)) {
            query.put("WyIds", request.wyIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeUsersBasicInfoByWyId"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeUsersBasicInfoByWyIdResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic user information by WyId.</p>
     * 
     * @param request DescribeUsersBasicInfoByWyIdRequest
     * @return DescribeUsersBasicInfoByWyIdResponse
     */
    public DescribeUsersBasicInfoByWyIdResponse describeUsersBasicInfoByWyId(DescribeUsersBasicInfoByWyIdRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeUsersBasicInfoByWyIdWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates the specified user groups from the logon policy.</p>
     * 
     * @param request DetachUserLoginPolicyUserGroupsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetachUserLoginPolicyUserGroupsResponse
     */
    public DetachUserLoginPolicyUserGroupsResponse detachUserLoginPolicyUserGroupsWithOptions(DetachUserLoginPolicyUserGroupsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userGroupIds)) {
            query.put("UserGroupIds", request.userGroupIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetachUserLoginPolicyUserGroups"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetachUserLoginPolicyUserGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates the specified user groups from the logon policy.</p>
     * 
     * @param request DetachUserLoginPolicyUserGroupsRequest
     * @return DetachUserLoginPolicyUserGroupsResponse
     */
    public DetachUserLoginPolicyUserGroupsResponse detachUserLoginPolicyUserGroups(DetachUserLoginPolicyUserGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detachUserLoginPolicyUserGroupsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Imports users from a file.</p>
     * 
     * @param request FileImportUsersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return FileImportUsersResponse
     */
    public FileImportUsersResponse fileImportUsersWithOptions(FileImportUsersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoLockTime)) {
            body.put("AutoLockTime", request.autoLockTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filePath)) {
            body.put("FilePath", request.filePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isLocalAdmin)) {
            body.put("IsLocalAdmin", request.isLocalAdmin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerType)) {
            body.put("OwnerType", request.ownerType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.passwordExpireDays)) {
            body.put("PasswordExpireDays", request.passwordExpireDays);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FileImportUsers"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FileImportUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Imports users from a file.</p>
     * 
     * @param request FileImportUsersRequest
     * @return FileImportUsersResponse
     */
    public FileImportUsersResponse fileImportUsers(FileImportUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.fileImportUsersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries convenience account information filtered by user property.</p>
     * 
     * @param tmpReq FilterUsersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return FilterUsersResponse
     */
    public FilterUsersResponse filterUsersWithOptions(FilterUsersRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        FilterUsersShrinkRequest request = new FilterUsersShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filterMap)) {
            request.filterMapShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filterMap, "FilterMap", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.orderParam)) {
            request.orderParamShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.orderParam, "OrderParam", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.excludeEndUserIds)) {
            query.put("ExcludeEndUserIds", request.excludeEndUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            query.put("Filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterMapShrink)) {
            query.put("FilterMap", request.filterMapShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeDesktopCount)) {
            query.put("IncludeDesktopCount", request.includeDesktopCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeDesktopGroupCount)) {
            query.put("IncludeDesktopGroupCount", request.includeDesktopGroupCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeEndUserIds)) {
            query.put("IncludeEndUserIds", request.includeEndUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeOrgInfo)) {
            query.put("IncludeOrgInfo", request.includeOrgInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeSupportIdps)) {
            query.put("IncludeSupportIdps", request.includeSupportIdps);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isQueryAllSubOrgs)) {
            query.put("IsQueryAllSubOrgs", request.isQueryAllSubOrgs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderParamShrink)) {
            query.put("OrderParam", request.orderParamShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgId)) {
            query.put("OrgId", request.orgId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerType)) {
            query.put("OwnerType", request.ownerType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyFilterParam)) {
            query.put("PropertyFilterParam", request.propertyFilterParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyKeyValueFilterParam)) {
            query.put("PropertyKeyValueFilterParam", request.propertyKeyValueFilterParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.showExtras)) {
            query.put("ShowExtras", request.showExtras);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FilterUsers"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FilterUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries convenience account information filtered by user property.</p>
     * 
     * @param request FilterUsersRequest
     * @return FilterUsersResponse
     */
    public FilterUsersResponse filterUsers(FilterUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.filterUsersWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>For security purposes, you can lock convenience accounts. Locked convenience users cannot log on to Wuying terminals and therefore cannot access any Wuying cloud resources.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/283609.html">DescribeUsers</a> to query convenience account information. If the returned <code>Status</code> value is 0, the convenience account is not locked. If the <code>Status</code> value is 9, the convenience account is locked.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the number of Active Directory (AD) users.</p>
     * 
     * @param request GetAdUsersCountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAdUsersCountResponse
     */
    public GetAdUsersCountResponse getAdUsersCountWithOptions(GetAdUsersCountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            body.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.solutionId)) {
            body.put("SolutionId", request.solutionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAdUsersCount"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAdUsersCountResponse());
    }

    /**
     * <b>description</b> :
     * <p>For security purposes, you can lock convenience accounts. Locked convenience users cannot log on to Wuying terminals and therefore cannot access any Wuying cloud resources.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/283609.html">DescribeUsers</a> to query convenience account information. If the returned <code>Status</code> value is 0, the convenience account is not locked. If the <code>Status</code> value is 9, the convenience account is locked.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the number of Active Directory (AD) users.</p>
     * 
     * @param request GetAdUsersCountRequest
     * @return GetAdUsersCountResponse
     */
    public GetAdUsersCountResponse getAdUsersCount(GetAdUsersCountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAdUsersCountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information of the currently logged-on administrator based on the authorization code.</p>
     * 
     * @param request GetManagerInfoByAuthCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetManagerInfoByAuthCodeResponse
     */
    public GetManagerInfoByAuthCodeResponse getManagerInfoByAuthCodeWithOptions(GetManagerInfoByAuthCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authCode)) {
            query.put("AuthCode", request.authCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetManagerInfoByAuthCode"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetManagerInfoByAuthCodeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the information of the currently logged-on administrator based on the authorization code.</p>
     * 
     * @param request GetManagerInfoByAuthCodeRequest
     * @return GetManagerInfoByAuthCodeResponse
     */
    public GetManagerInfoByAuthCodeResponse getManagerInfoByAuthCode(GetManagerInfoByAuthCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getManagerInfoByAuthCodeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the password configuration of a tenant.</p>
     * 
     * @param request GetTenantPasswordStrategyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTenantPasswordStrategyResponse
     */
    public GetTenantPasswordStrategyResponse getTenantPasswordStrategyWithOptions(GetTenantPasswordStrategyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTenantPasswordStrategy"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTenantPasswordStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the password configuration of a tenant.</p>
     * 
     * @param request GetTenantPasswordStrategyRequest
     * @return GetTenantPasswordStrategyResponse
     */
    public GetTenantPasswordStrategyResponse getTenantPasswordStrategy(GetTenantPasswordStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getTenantPasswordStrategyWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>For security purposes, you can lock convenience accounts. Locked convenience users cannot log on to Wuying terminals and therefore cannot access any Wuying cloud resources.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/283609.html">DescribeUsers</a> to query convenience account information. If the <code>Status</code> value in the returned data is 0, the convenience account is not locked. If the <code>Status</code> value is 9, the convenience account is locked.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the total number of Wuying convenience users.</p>
     * 
     * @param request GetUsersCountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUsersCountResponse
     */
    public GetUsersCountResponse getUsersCountWithOptions(GetUsersCountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            body.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.solutionId)) {
            body.put("SolutionId", request.solutionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUsersCount"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetUsersCountResponse());
    }

    /**
     * <b>description</b> :
     * <p>For security purposes, you can lock convenience accounts. Locked convenience users cannot log on to Wuying terminals and therefore cannot access any Wuying cloud resources.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/283609.html">DescribeUsers</a> to query convenience account information. If the <code>Status</code> value in the returned data is 0, the convenience account is not locked. If the <code>Status</code> value is 9, the convenience account is locked.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the total number of Wuying convenience users.</p>
     * 
     * @param request GetUsersCountRequest
     * @return GetUsersCountResponse
     */
    public GetUsersCountResponse getUsersCount(GetUsersCountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getUsersCountWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Initializes the organization ID.</p>
     * 
     * @param request InitTenantAliasRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return InitTenantAliasResponse
     */
    public InitTenantAliasResponse initTenantAliasWithOptions(InitTenantAliasRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InitTenantAlias"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InitTenantAliasResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Initializes the organization ID.</p>
     * 
     * @param request InitTenantAliasRequest
     * @return InitTenantAliasResponse
     */
    public InitTenantAliasResponse initTenantAlias(InitTenantAliasRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.initTenantAliasWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries all AD workspaces for a tenant.</p>
     * 
     * @param request ListAdOfficeSitesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAdOfficeSitesResponse
     */
    public ListAdOfficeSitesResponse listAdOfficeSitesWithOptions(ListAdOfficeSitesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAdOfficeSites"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAdOfficeSitesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries all AD workspaces for a tenant.</p>
     * 
     * @param request ListAdOfficeSitesRequest
     * @return ListAdOfficeSitesResponse
     */
    public ListAdOfficeSitesResponse listAdOfficeSites(ListAdOfficeSitesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAdOfficeSitesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of user properties under the current account.</p>
     * 
     * @param request ListPropertyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPropertyResponse
     */
    public ListPropertyResponse listPropertyWithOptions(ListPropertyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListProperty"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPropertyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of user properties under the current account.</p>
     * 
     * @param request ListPropertyRequest
     * @return ListPropertyResponse
     */
    public ListPropertyResponse listProperty(ListPropertyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listPropertyWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of property values for a specific user property.</p>
     * 
     * @param request ListPropertyValueRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPropertyValueResponse
     */
    public ListPropertyValueResponse listPropertyValueWithOptions(ListPropertyValueRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyId)) {
            query.put("PropertyId", request.propertyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPropertyValue"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPropertyValueResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of property values for a specific user property.</p>
     * 
     * @param request ListPropertyValueRequest
     * @return ListPropertyValueResponse
     */
    public ListPropertyValueResponse listPropertyValue(ListPropertyValueRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listPropertyValueWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>After the device is locked, the status of the virtual MFA device changes to LOCKED. When the corresponding convenience account logs on to a Wuying terminal through an office network with MFA enabled, the logon fails because the MFA device cannot be authenticated. You can call <a href="~~UnlockMfaDevice~~">UnlockMfaDevice</a> to unlock the device.</p>
     * 
     * <b>summary</b> : 
     * <p>Locks the virtual MFA device bound to a convenience account.</p>
     * 
     * @param request LockMfaDeviceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return LockMfaDeviceResponse
     */
    public LockMfaDeviceResponse lockMfaDeviceWithOptions(LockMfaDeviceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adDomain)) {
            query.put("AdDomain", request.adDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serialNumber)) {
            query.put("SerialNumber", request.serialNumber);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LockMfaDevice"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LockMfaDeviceResponse());
    }

    /**
     * <b>description</b> :
     * <p>After the device is locked, the status of the virtual MFA device changes to LOCKED. When the corresponding convenience account logs on to a Wuying terminal through an office network with MFA enabled, the logon fails because the MFA device cannot be authenticated. You can call <a href="~~UnlockMfaDevice~~">UnlockMfaDevice</a> to unlock the device.</p>
     * 
     * <b>summary</b> : 
     * <p>Locks the virtual MFA device bound to a convenience account.</p>
     * 
     * @param request LockMfaDeviceRequest
     * @return LockMfaDeviceResponse
     */
    public LockMfaDeviceResponse lockMfaDevice(LockMfaDeviceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.lockMfaDeviceWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>For security purposes, you can lock convenience accounts. Locked convenience users cannot log on to cloud desktop terminals and therefore cannot access any cloud desktop resources.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/283609.html">DescribeUsers</a> to query convenience account information. If the <code>Status</code> value in the response is 0, the convenience account is not locked. If the <code>Status</code> value is 9, the convenience account is locked.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Locks one or more convenience accounts. Locked convenience accounts cannot log on to cloud desktop terminals.</p>
     * 
     * @param request LockUsersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return LockUsersResponse
     */
    public LockUsersResponse lockUsersWithOptions(LockUsersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.logoutSession)) {
            query.put("LogoutSession", request.logoutSession);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.users)) {
            body.put("Users", request.users);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LockUsers"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LockUsersResponse());
    }

    /**
     * <b>description</b> :
     * <p>For security purposes, you can lock convenience accounts. Locked convenience users cannot log on to cloud desktop terminals and therefore cannot access any cloud desktop resources.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/283609.html">DescribeUsers</a> to query convenience account information. If the <code>Status</code> value in the response is 0, the convenience account is not locked. If the <code>Status</code> value is 9, the convenience account is locked.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Locks one or more convenience accounts. Locked convenience accounts cannot log on to cloud desktop terminals.</p>
     * 
     * @param request LockUsersRequest
     * @return LockUsersResponse
     */
    public LockUsersResponse lockUsers(LockUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.lockUsersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the name and description of a user group.</p>
     * 
     * @param request ModifyGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyGroupResponse
     */
    public ModifyGroupResponse modifyGroupWithOptions(ModifyGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            query.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.newGroupName)) {
            query.put("NewGroupName", request.newGroupName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyGroup"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the name and description of a user group.</p>
     * 
     * @param request ModifyGroupRequest
     * @return ModifyGroupResponse
     */
    public ModifyGroupResponse modifyGroup(ModifyGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the status of an identity source.</p>
     * 
     * @param request ModifyIdpStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyIdpStatusResponse
     */
    public ModifyIdpStatusResponse modifyIdpStatusWithOptions(ModifyIdpStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.idpId)) {
            query.put("IdpId", request.idpId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyIdpStatus"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyIdpStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the status of an identity source.</p>
     * 
     * @param request ModifyIdpStatusRequest
     * @return ModifyIdpStatusResponse
     */
    public ModifyIdpStatusResponse modifyIdpStatus(ModifyIdpStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyIdpStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Enables or disables the logon method for a specified identity source.</p>
     * 
     * @param request ModifyLoginMethodStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyLoginMethodStatusResponse
     */
    public ModifyLoginMethodStatusResponse modifyLoginMethodStatusWithOptions(ModifyLoginMethodStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            query.put("Enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.idpId)) {
            query.put("IdpId", request.idpId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyLoginMethodStatus"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyLoginMethodStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Enables or disables the logon method for a specified identity source.</p>
     * 
     * @param request ModifyLoginMethodStatusRequest
     * @return ModifyLoginMethodStatusResponse
     */
    public ModifyLoginMethodStatusResponse modifyLoginMethodStatus(ModifyLoginMethodStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyLoginMethodStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an organization.</p>
     * 
     * @param request ModifyOrgRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyOrgResponse
     */
    public ModifyOrgResponse modifyOrgWithOptions(ModifyOrgRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgId)) {
            query.put("OrgId", request.orgId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgName)) {
            query.put("OrgName", request.orgName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyOrg"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyOrgResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an organization.</p>
     * 
     * @param request ModifyOrgRequest
     * @return ModifyOrgResponse
     */
    public ModifyOrgResponse modifyOrg(ModifyOrgRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyOrgWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the contact information of a convenience account.</p>
     * 
     * @param request ModifyUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyUserResponse
     */
    public ModifyUserResponse modifyUserWithOptions(ModifyUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.email)) {
            query.put("Email", request.email);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserId)) {
            query.put("EndUserId", request.endUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phone)) {
            query.put("Phone", request.phone);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyUser"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the contact information of a convenience account.</p>
     * 
     * @param request ModifyUserRequest
     * @return ModifyUserResponse
     */
    public ModifyUserResponse modifyUser(ModifyUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the basic information of a user.</p>
     * 
     * @param request ModifyUserBasicInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyUserBasicInfoResponse
     */
    public ModifyUserBasicInfoResponse modifyUserBasicInfoWithOptions(ModifyUserBasicInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.email)) {
            query.put("Email", request.email);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserId)) {
            query.put("EndUserId", request.endUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phone)) {
            query.put("Phone", request.phone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.realNickName)) {
            query.put("RealNickName", request.realNickName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyUserBasicInfo"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyUserBasicInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the basic information of a user.</p>
     * 
     * @param request ModifyUserBasicInfoRequest
     * @return ModifyUserBasicInfoResponse
     */
    public ModifyUserBasicInfoResponse modifyUserBasicInfo(ModifyUserBasicInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyUserBasicInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the order of logon policies. The request parameters provide the policy IDs arranged in the target order.</p>
     * 
     * @param request ModifyUserLoginPolicyOrderRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyUserLoginPolicyOrderResponse
     */
    public ModifyUserLoginPolicyOrderResponse modifyUserLoginPolicyOrderWithOptions(ModifyUserLoginPolicyOrderRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyIds)) {
            query.put("PolicyIds", request.policyIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyUserLoginPolicyOrder"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyUserLoginPolicyOrderResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the order of logon policies. The request parameters provide the policy IDs arranged in the target order.</p>
     * 
     * @param request ModifyUserLoginPolicyOrderRequest
     * @return ModifyUserLoginPolicyOrderResponse
     */
    public ModifyUserLoginPolicyOrderResponse modifyUserLoginPolicyOrder(ModifyUserLoginPolicyOrderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyUserLoginPolicyOrderWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the password expiration period in days for the specified users in batches.</p>
     * 
     * @param request ModifyUserPasswordExpireDaysRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyUserPasswordExpireDaysResponse
     */
    public ModifyUserPasswordExpireDaysResponse modifyUserPasswordExpireDaysWithOptions(ModifyUserPasswordExpireDaysRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserIds)) {
            body.put("EndUserIds", request.endUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.passwordExpireDays)) {
            body.put("PasswordExpireDays", request.passwordExpireDays);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyUserPasswordExpireDays"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyUserPasswordExpireDaysResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the password expiration period in days for the specified users in batches.</p>
     * 
     * @param request ModifyUserPasswordExpireDaysRequest
     * @return ModifyUserPasswordExpireDaysResponse
     */
    public ModifyUserPasswordExpireDaysResponse modifyUserPasswordExpireDays(ModifyUserPasswordExpireDaysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyUserPasswordExpireDaysWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the logon policy.</p>
     * 
     * @param request ModifyUserPolicyBasicInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyUserPolicyBasicInfoResponse
     */
    public ModifyUserPolicyBasicInfoResponse modifyUserPolicyBasicInfoWithOptions(ModifyUserPolicyBasicInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyId)) {
            query.put("PolicyId", request.policyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyUserPolicyBasicInfo"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyUserPolicyBasicInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the logon policy.</p>
     * 
     * @param request ModifyUserPolicyBasicInfoRequest
     * @return ModifyUserPolicyBasicInfoResponse
     */
    public ModifyUserPolicyBasicInfoResponse modifyUserPolicyBasicInfo(ModifyUserPolicyBasicInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyUserPolicyBasicInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Moves an organization.</p>
     * 
     * @param request MoveOrgRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return MoveOrgResponse
     */
    public MoveOrgResponse moveOrgWithOptions(MoveOrgRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.newParentOrgId)) {
            body.put("NewParentOrgId", request.newParentOrgId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgId)) {
            body.put("OrgId", request.orgId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MoveOrg"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MoveOrgResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Moves an organization.</p>
     * 
     * @param request MoveOrgRequest
     * @return MoveOrgResponse
     */
    public MoveOrgResponse moveOrg(MoveOrgRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.moveOrgWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Moves users to the target organizational structure.</p>
     * 
     * @param request MoveUserOrgRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return MoveUserOrgResponse
     */
    public MoveUserOrgResponse moveUserOrgWithOptions(MoveUserOrgRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserIds)) {
            body.put("EndUserIds", request.endUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgId)) {
            body.put("OrgId", request.orgId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MoveUserOrg"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MoveUserOrgResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Moves users to the target organizational structure.</p>
     * 
     * @param request MoveUserOrgRequest
     * @return MoveUserOrgResponse
     */
    public MoveUserOrgResponse moveUserOrg(MoveUserOrgRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.moveUserOrgWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Processes keys.</p>
     * 
     * @param request OperateThirdAppSecretsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return OperateThirdAppSecretsResponse
     */
    public OperateThirdAppSecretsResponse operateThirdAppSecretsWithOptions(OperateThirdAppSecretsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operateType)) {
            query.put("OperateType", request.operateType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "OperateThirdAppSecrets"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new OperateThirdAppSecretsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Processes keys.</p>
     * 
     * @param request OperateThirdAppSecretsRequest
     * @return OperateThirdAppSecretsResponse
     */
    public OperateThirdAppSecretsResponse operateThirdAppSecrets(OperateThirdAppSecretsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.operateThirdAppSecretsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Prepares MCP delegated access authorization for cloud desktop pool resources for a specified end user. If the user does not exist, automatic creation of a convenience account is performed and a delegated access credential is issued.</p>
     * 
     * @param tmpReq PrepareMcpAuthorizationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return PrepareMcpAuthorizationResponse
     */
    public PrepareMcpAuthorizationResponse prepareMcpAuthorizationWithOptions(PrepareMcpAuthorizationRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        PrepareMcpAuthorizationShrinkRequest request = new PrepareMcpAuthorizationShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resource)) {
            request.resourceShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resource, "Resource", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserId)) {
            body.put("EndUserId", request.endUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expiration)) {
            body.put("Expiration", request.expiration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceShrink)) {
            body.put("Resource", request.resourceShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PrepareMcpAuthorization"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PrepareMcpAuthorizationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Prepares MCP delegated access authorization for cloud desktop pool resources for a specified end user. If the user does not exist, automatic creation of a convenience account is performed and a delegated access credential is issued.</p>
     * 
     * @param request PrepareMcpAuthorizationRequest
     * @return PrepareMcpAuthorizationResponse
     */
    public PrepareMcpAuthorizationResponse prepareMcpAuthorization(PrepareMcpAuthorizationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.prepareMcpAuthorizationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the user synchronization status.</p>
     * 
     * @param request QuerySyncStatusByAliUidRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySyncStatusByAliUidResponse
     */
    public QuerySyncStatusByAliUidResponse querySyncStatusByAliUidWithOptions(QuerySyncStatusByAliUidRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySyncStatusByAliUid"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySyncStatusByAliUidResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the user synchronization status.</p>
     * 
     * @param request QuerySyncStatusByAliUidRequest
     * @return QuerySyncStatusByAliUidResponse
     */
    public QuerySyncStatusByAliUidResponse querySyncStatusByAliUid(QuerySyncStatusByAliUidRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySyncStatusByAliUidWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes one or more user groups. Batch operations are supported.</p>
     * 
     * @param request RemoveGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveGroupResponse
     */
    public RemoveGroupResponse removeGroupWithOptions(RemoveGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            query.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupIds)) {
            query.put("GroupIds", request.groupIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveGroup"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes one or more user groups. Batch operations are supported.</p>
     * 
     * @param request RemoveGroupRequest
     * @return RemoveGroupResponse
     */
    public RemoveGroupResponse removeGroup(RemoveGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeGroupWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deleting the virtual MFA device bound to a convenience user unbinds the MFA device, which is equivalent to resetting or disabling the MFA device. The convenience user must bind a new virtual MFA device when logging on to the Wuying terminal.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes the virtual MFA device bound to a convenience user.</p>
     * 
     * @param request RemoveMfaDeviceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveMfaDeviceResponse
     */
    public RemoveMfaDeviceResponse removeMfaDeviceWithOptions(RemoveMfaDeviceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adDomain)) {
            query.put("AdDomain", request.adDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serialNumber)) {
            query.put("SerialNumber", request.serialNumber);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveMfaDevice"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveMfaDeviceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deleting the virtual MFA device bound to a convenience user unbinds the MFA device, which is equivalent to resetting or disabling the MFA device. The convenience user must bind a new virtual MFA device when logging on to the Wuying terminal.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes the virtual MFA device bound to a convenience user.</p>
     * 
     * @param request RemoveMfaDeviceRequest
     * @return RemoveMfaDeviceResponse
     */
    public RemoveMfaDeviceResponse removeMfaDevice(RemoveMfaDeviceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeMfaDeviceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes an organization.</p>
     * 
     * @param request RemoveOrgRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveOrgResponse
     */
    public RemoveOrgResponse removeOrgWithOptions(RemoveOrgRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgId)) {
            body.put("OrgId", request.orgId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveOrg"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveOrgResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes an organization.</p>
     * 
     * @param request RemoveOrgRequest
     * @return RemoveOrgResponse
     */
    public RemoveOrgResponse removeOrg(RemoveOrgRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeOrgWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes an organization and its child organizations.</p>
     * 
     * @param request RemoveOrgChildrenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveOrgChildrenResponse
     */
    public RemoveOrgChildrenResponse removeOrgChildrenWithOptions(RemoveOrgChildrenRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orgId)) {
            body.put("OrgId", request.orgId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveOrgChildren"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveOrgChildrenResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes an organization and its child organizations.</p>
     * 
     * @param request RemoveOrgChildrenRequest
     * @return RemoveOrgChildrenResponse
     */
    public RemoveOrgChildrenResponse removeOrgChildren(RemoveOrgChildrenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeOrgChildrenWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a set of user properties.</p>
     * 
     * @param request RemovePropertyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemovePropertyResponse
     */
    public RemovePropertyResponse removePropertyWithOptions(RemovePropertyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.propertyId)) {
            body.put("PropertyId", request.propertyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveProperty"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemovePropertyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a set of user properties.</p>
     * 
     * @param request RemovePropertyRequest
     * @return RemovePropertyResponse
     */
    public RemovePropertyResponse removeProperty(RemovePropertyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removePropertyWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an application.</p>
     * 
     * @param request RemoveThirdAppsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveThirdAppsResponse
     */
    public RemoveThirdAppsResponse removeThirdAppsWithOptions(RemoveThirdAppsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKeys)) {
            query.put("AppKeys", request.appKeys);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveThirdApps"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveThirdAppsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an application.</p>
     * 
     * @param request RemoveThirdAppsRequest
     * @return RemoveThirdAppsResponse
     */
    public RemoveThirdAppsResponse removeThirdApps(RemoveThirdAppsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeThirdAppsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a logon policy.</p>
     * 
     * @param request RemoveUserLoginPoliciesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveUserLoginPoliciesResponse
     */
    public RemoveUserLoginPoliciesResponse removeUserLoginPoliciesWithOptions(RemoveUserLoginPoliciesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyIds)) {
            query.put("PolicyIds", request.policyIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveUserLoginPolicies"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveUserLoginPoliciesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a logon policy.</p>
     * 
     * @param request RemoveUserLoginPoliciesRequest
     * @return RemoveUserLoginPoliciesResponse
     */
    public RemoveUserLoginPoliciesResponse removeUserLoginPolicies(RemoveUserLoginPoliciesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeUserLoginPoliciesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes one or more convenience users.</p>
     * 
     * @param request RemoveUsersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveUsersResponse
     */
    public RemoveUsersResponse removeUsersWithOptions(RemoveUsersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.unbindDesktops)) {
            query.put("UnbindDesktops", request.unbindDesktops);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.users)) {
            body.put("Users", request.users);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveUsers"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes one or more convenience users.</p>
     * 
     * @param request RemoveUsersRequest
     * @return RemoveUsersResponse
     */
    public RemoveUsersResponse removeUsers(RemoveUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeUsersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an administrator.</p>
     * 
     * @param request RemoveWaIdsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveWaIdsResponse
     */
    public RemoveWaIdsResponse removeWaIdsWithOptions(RemoveWaIdsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platform)) {
            query.put("Platform", request.platform);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.waIds)) {
            query.put("WaIds", request.waIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveWaIds"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveWaIdsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an administrator.</p>
     * 
     * @param request RemoveWaIdsRequest
     * @return RemoveWaIdsResponse
     */
    public RemoveWaIdsResponse removeWaIds(RemoveWaIdsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeWaIdsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Resets the password of a convenience user, including generating a password reset token and sending a password reset email to the email address of the convenience user.</p>
     * 
     * @param request ResetUserPasswordRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResetUserPasswordResponse
     */
    public ResetUserPasswordResponse resetUserPasswordWithOptions(ResetUserPasswordRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notifyType)) {
            body.put("NotifyType", request.notifyType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.users)) {
            body.put("Users", request.users);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResetUserPassword"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResetUserPasswordResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Resets the password of a convenience user, including generating a password reset token and sending a password reset email to the email address of the convenience user.</p>
     * 
     * @param request ResetUserPasswordRequest
     * @return ResetUserPasswordResponse
     */
    public ResetUserPasswordResponse resetUserPassword(ResetUserPasswordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.resetUserPasswordWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the tenant administrator status for a specified convenience account.</p>
     * 
     * @param request SetManagerUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetManagerUserResponse
     */
    public SetManagerUserResponse setManagerUserWithOptions(SetManagerUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserId)) {
            query.put("EndUserId", request.endUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isTenantManager)) {
            query.put("IsTenantManager", request.isTenantManager);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetManagerUser"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetManagerUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sets the tenant administrator status for a specified convenience account.</p>
     * 
     * @param request SetManagerUserRequest
     * @return SetManagerUserResponse
     */
    public SetManagerUserResponse setManagerUser(SetManagerUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setManagerUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sets custom user property values.</p>
     * 
     * @param request SetUserPropertiesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetUserPropertiesResponse
     */
    public SetUserPropertiesResponse setUserPropertiesWithOptions(SetUserPropertiesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.properties)) {
            query.put("Properties", request.properties);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.userId)) {
            body.put("UserId", request.userId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userName)) {
            body.put("UserName", request.userName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetUserProperties"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetUserPropertiesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sets custom user property values.</p>
     * 
     * @param request SetUserPropertiesRequest
     * @return SetUserPropertiesResponse
     */
    public SetUserPropertiesResponse setUserProperties(SetUserPropertiesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setUserPropertiesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Associates a user property with a specified user.</p>
     * 
     * @param request SetUserPropertyValueRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetUserPropertyValueResponse
     */
    public SetUserPropertyValueResponse setUserPropertyValueWithOptions(SetUserPropertyValueRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyId)) {
            body.put("PropertyId", request.propertyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyValueId)) {
            body.put("PropertyValueId", request.propertyValueId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userId)) {
            body.put("UserId", request.userId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userName)) {
            body.put("UserName", request.userName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetUserPropertyValue"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetUserPropertyValueResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Associates a user property with a specified user.</p>
     * 
     * @param request SetUserPropertyValueRequest
     * @return SetUserPropertyValueResponse
     */
    public SetUserPropertyValueResponse setUserPropertyValue(SetUserPropertyValueRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setUserPropertyValueWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Stops a user synchronization task.</p>
     * 
     * @param request StopSyncRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return StopSyncResponse
     */
    public StopSyncResponse stopSyncWithOptions(StopSyncRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adDomain)) {
            query.put("AdDomain", request.adDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.idpId)) {
            query.put("IdpId", request.idpId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.officeSiteId)) {
            query.put("OfficeSiteId", request.officeSiteId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StopSync"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StopSyncResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Stops a user synchronization task.</p>
     * 
     * @param request StopSyncRequest
     * @return StopSyncResponse
     */
    public StopSyncResponse stopSync(StopSyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.stopSyncWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Enables or disables the workspace logon feature.</p>
     * 
     * @param request SwitchOfficeSiteLoginRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SwitchOfficeSiteLoginResponse
     */
    public SwitchOfficeSiteLoginResponse switchOfficeSiteLoginWithOptions(SwitchOfficeSiteLoginRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            query.put("Enabled", request.enabled);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SwitchOfficeSiteLogin"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SwitchOfficeSiteLoginResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Enables or disables the workspace logon feature.</p>
     * 
     * @param request SwitchOfficeSiteLoginRequest
     * @return SwitchOfficeSiteLoginResponse
     */
    public SwitchOfficeSiteLoginResponse switchOfficeSiteLogin(SwitchOfficeSiteLoginRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.switchOfficeSiteLoginWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Synchronizes all education information.</p>
     * 
     * @param runtime runtime options for this request RuntimeOptions
     * @return SyncAllEduInfoResponse
     */
    public SyncAllEduInfoResponse syncAllEduInfoWithOptions(com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SyncAllEduInfo"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SyncAllEduInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Synchronizes all education information.</p>
     * @return SyncAllEduInfoResponse
     */
    public SyncAllEduInfoResponse syncAllEduInfo() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.syncAllEduInfoWithOptions(runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Transfers resources to a resource group.</p>
     * 
     * @param request TransferResourcesIntoGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TransferResourcesIntoGroupResponse
     */
    public TransferResourcesIntoGroupResponse transferResourcesIntoGroupWithOptions(TransferResourcesIntoGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platform)) {
            query.put("Platform", request.platform);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resources)) {
            query.put("Resources", request.resources);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TransferResourcesIntoGroup"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TransferResourcesIntoGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Transfers resources to a resource group.</p>
     * 
     * @param request TransferResourcesIntoGroupRequest
     * @return TransferResourcesIntoGroupResponse
     */
    public TransferResourcesIntoGroupResponse transferResourcesIntoGroup(TransferResourcesIntoGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.transferResourcesIntoGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Moves resources out of a resource group.</p>
     * 
     * @param request TransferResourcesOutofGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TransferResourcesOutofGroupResponse
     */
    public TransferResourcesOutofGroupResponse transferResourcesOutofGroupWithOptions(TransferResourcesOutofGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appRuleId)) {
            query.put("AppRuleId", request.appRuleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platform)) {
            query.put("Platform", request.platform);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyId)) {
            query.put("PolicyId", request.policyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resources)) {
            query.put("Resources", request.resources);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetResourceGroupId)) {
            query.put("TargetResourceGroupId", request.targetResourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timerId)) {
            query.put("TimerId", request.timerId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TransferResourcesOutofGroup"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TransferResourcesOutofGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Moves resources out of a resource group.</p>
     * 
     * @param request TransferResourcesOutofGroupRequest
     * @return TransferResourcesOutofGroupResponse
     */
    public TransferResourcesOutofGroupResponse transferResourcesOutofGroup(TransferResourcesOutofGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.transferResourcesOutofGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Transfers user resources.</p>
     * 
     * @param request TransferUserResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TransferUserResourcesResponse
     */
    public TransferUserResourcesResponse transferUserResourcesWithOptions(TransferUserResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceUser)) {
            query.put("SourceUser", request.sourceUser);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetUser)) {
            query.put("TargetUser", request.targetUser);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TransferUserResources"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TransferUserResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Transfers user resources.</p>
     * 
     * @param request TransferUserResourcesRequest
     * @return TransferUserResourcesResponse
     */
    public TransferUserResourcesResponse transferUserResources(TransferUserResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.transferUserResourcesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Unlocks the virtual MFA device bound to a convenience account.</p>
     * 
     * @param request UnlockMfaDeviceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnlockMfaDeviceResponse
     */
    public UnlockMfaDeviceResponse unlockMfaDeviceWithOptions(UnlockMfaDeviceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adDomain)) {
            query.put("AdDomain", request.adDomain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serialNumber)) {
            query.put("SerialNumber", request.serialNumber);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnlockMfaDevice"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnlockMfaDeviceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Unlocks the virtual MFA device bound to a convenience account.</p>
     * 
     * @param request UnlockMfaDeviceRequest
     * @return UnlockMfaDeviceResponse
     */
    public UnlockMfaDeviceResponse unlockMfaDevice(UnlockMfaDeviceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.unlockMfaDeviceWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Locked convenience users cannot log on to Wuying terminals and therefore cannot access any Wuying cloud resources. To allow a convenience user to log on to a Wuying terminal, you must unlock the user first.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/283609.html">DescribeUsers</a> to query the information of convenience users. If the <code>Status</code> parameter in the response is 0, the convenience user is not locked. If the <code>Status</code> parameter is 9, the convenience user is locked.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Unlocks one or more convenience users. Unlocked convenience users can log on to Wuying terminals.</p>
     * 
     * @param request UnlockUsersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnlockUsersResponse
     */
    public UnlockUsersResponse unlockUsersWithOptions(UnlockUsersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoLockTime)) {
            query.put("AutoLockTime", request.autoLockTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.users)) {
            body.put("Users", request.users);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnlockUsers"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnlockUsersResponse());
    }

    /**
     * <b>description</b> :
     * <p>Locked convenience users cannot log on to Wuying terminals and therefore cannot access any Wuying cloud resources. To allow a convenience user to log on to a Wuying terminal, you must unlock the user first.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/283609.html">DescribeUsers</a> to query the information of convenience users. If the <code>Status</code> parameter in the response is 0, the convenience user is not locked. If the <code>Status</code> parameter is 9, the convenience user is locked.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Unlocks one or more convenience users. Unlocked convenience users can log on to Wuying terminals.</p>
     * 
     * @param request UnlockUsersRequest
     * @return UnlockUsersResponse
     */
    public UnlockUsersResponse unlockUsers(UnlockUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.unlockUsersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates user properties.</p>
     * 
     * @param request UpdatePropertyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePropertyResponse
     */
    public UpdatePropertyResponse updatePropertyWithOptions(UpdatePropertyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.propertyId)) {
            body.put("PropertyId", request.propertyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyKey)) {
            body.put("PropertyKey", request.propertyKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.propertyValues)) {
            body.put("PropertyValues", request.propertyValues);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProperty"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePropertyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates user properties.</p>
     * 
     * @param request UpdatePropertyRequest
     * @return UpdatePropertyResponse
     */
    public UpdatePropertyResponse updateProperty(UpdatePropertyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updatePropertyWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds users to a user group in batches.</p>
     * 
     * @param request UserBatchJoinGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UserBatchJoinGroupResponse
     */
    public UserBatchJoinGroupResponse userBatchJoinGroupWithOptions(UserBatchJoinGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserIds)) {
            body.put("EndUserIds", request.endUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UserBatchJoinGroup"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UserBatchJoinGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds users to a user group in batches.</p>
     * 
     * @param request UserBatchJoinGroupRequest
     * @return UserBatchJoinGroupResponse
     */
    public UserBatchJoinGroupResponse userBatchJoinGroup(UserBatchJoinGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.userBatchJoinGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes multiple users from a user group.</p>
     * 
     * @param request UserBatchQuitGroupRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UserBatchQuitGroupResponse
     */
    public UserBatchQuitGroupResponse userBatchQuitGroupWithOptions(UserBatchQuitGroupRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            body.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endUserIds)) {
            body.put("EndUserIds", request.endUserIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UserBatchQuitGroup"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UserBatchQuitGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes multiple users from a user group.</p>
     * 
     * @param request UserBatchQuitGroupRequest
     * @return UserBatchQuitGroupResponse
     */
    public UserBatchQuitGroupResponse userBatchQuitGroup(UserBatchQuitGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.userBatchQuitGroupWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Checks whether the resource ownership in a resource group is unique.</p>
     * 
     * @param request VerifyResourceOwnershipUniqueRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return VerifyResourceOwnershipUniqueResponse
     */
    public VerifyResourceOwnershipUniqueResponse verifyResourceOwnershipUniqueWithOptions(VerifyResourceOwnershipUniqueRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessChannel)) {
            query.put("BusinessChannel", request.businessChannel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupIds)) {
            query.put("ResourceGroupIds", request.resourceGroupIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VerifyResourceOwnershipUnique"),
            new TeaPair("version", "2021-03-08"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VerifyResourceOwnershipUniqueResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Checks whether the resource ownership in a resource group is unique.</p>
     * 
     * @param request VerifyResourceOwnershipUniqueRequest
     * @return VerifyResourceOwnershipUniqueResponse
     */
    public VerifyResourceOwnershipUniqueResponse verifyResourceOwnershipUnique(VerifyResourceOwnershipUniqueRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.verifyResourceOwnershipUniqueWithOptions(request, runtime);
    }
}
