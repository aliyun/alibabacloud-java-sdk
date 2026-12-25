// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120;

import com.aliyun.tea.*;
import com.aliyun.sddp20260120.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Sddp";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("cn-hongkong", "sddp-api.cn-hongkong.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("sddp", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Checks the permissions, DPI engine, and running conditions of an instance before creating column encryption. You must check both ErrorCode and ErrorMessage in the response. Only an ErrorCode value of Success indicates that the check is passed. A successful request itself does not indicate that the instance meets all encryption conditions. This check does not create a column encryption rule.
     * Parameter examples are for format illustration only. When you invoke the operation, replace them with the region, resource identity, and configuration values obtained from the current account.
     * Use the endpoint for service registration of the region where the target asset is located and apply the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Checks the prerequisites for column encryption on an instance.</p>
     * 
     * @param request CheckDataMaskingInstanceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckDataMaskingInstanceResponse
     */
    public CheckDataMaskingInstanceResponse checkDataMaskingInstanceWithOptions(CheckDataMaskingInstanceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckDataMaskingInstance"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckDataMaskingInstanceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Checks the permissions, DPI engine, and running conditions of an instance before creating column encryption. You must check both ErrorCode and ErrorMessage in the response. Only an ErrorCode value of Success indicates that the check is passed. A successful request itself does not indicate that the instance meets all encryption conditions. This check does not create a column encryption rule.
     * Parameter examples are for format illustration only. When you invoke the operation, replace them with the region, resource identity, and configuration values obtained from the current account.
     * Use the endpoint for service registration of the region where the target asset is located and apply the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Checks the prerequisites for column encryption on an instance.</p>
     * 
     * @param request CheckDataMaskingInstanceRequest
     * @return CheckDataMaskingInstanceResponse
     */
    public CheckDataMaskingInstanceResponse checkDataMaskingInstance(CheckDataMaskingInstanceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkDataMaskingInstanceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a custom rule.</p>
     * 
     * @param request CreateAuditRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAuditRuleResponse
     */
    public CreateAuditRuleResponse createAuditRuleWithOptions(CreateAuditRuleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aggConfig)) {
            query.put("AggConfig", request.aggConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.category)) {
            query.put("Category", request.category);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            query.put("Content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contentCategory)) {
            query.put("ContentCategory", request.contentCategory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.matchType)) {
            query.put("MatchType", request.matchType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelRuleIds)) {
            query.put("ModelRuleIds", request.modelRuleIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevelId)) {
            query.put("RiskLevelId", request.riskLevelId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleType)) {
            query.put("RuleType", request.ruleType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceIp)) {
            query.put("SourceIp", request.sourceIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statExpress)) {
            query.put("StatExpress", request.statExpress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.supportForm)) {
            query.put("SupportForm", request.supportForm);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.target)) {
            query.put("Target", request.target);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateRuleIds)) {
            query.put("TemplateRuleIds", request.templateRuleIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.warnLevel)) {
            query.put("WarnLevel", request.warnLevel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAuditRule"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAuditRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a custom rule.</p>
     * 
     * @param request CreateAuditRuleRequest
     * @return CreateAuditRuleResponse
     */
    public CreateAuditRuleResponse createAuditRule(CreateAuditRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAuditRuleWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can include multiple assets in a single request and specify the features to configure for each asset. Before enabling a feature, the service verifies whether the asset exists, whether the feature is supported, and the available authorization quota. If you need to manually connect to a database, specify the account, password, and database name based on the asset type.
     * After the request passes the verification, the service processes the authorization asynchronously. A returned <code>RequestId</code> indicates that the request is accepted. You can call <code>ListDataAssets</code> to query the feature status of the assets.</p>
     * 
     * <b>summary</b> : 
     * <p>Grants authorization for sensitive data detection, data auditing, data detection and response, and configuration risk features for specified data assets in batches.</p>
     * 
     * @param tmpReq CreateDataAssetRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDataAssetResponse
     */
    public CreateDataAssetResponse createDataAssetWithOptions(CreateDataAssetRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateDataAssetShrinkRequest request = new CreateDataAssetShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.dataAssetList)) {
            request.dataAssetListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.dataAssetList, "DataAssetList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataAssetListShrink)) {
            query.put("DataAssetList", request.dataAssetListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataAsset"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDataAssetResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can include multiple assets in a single request and specify the features to configure for each asset. Before enabling a feature, the service verifies whether the asset exists, whether the feature is supported, and the available authorization quota. If you need to manually connect to a database, specify the account, password, and database name based on the asset type.
     * After the request passes the verification, the service processes the authorization asynchronously. A returned <code>RequestId</code> indicates that the request is accepted. You can call <code>ListDataAssets</code> to query the feature status of the assets.</p>
     * 
     * <b>summary</b> : 
     * <p>Grants authorization for sensitive data detection, data auditing, data detection and response, and configuration risk features for specified data assets in batches.</p>
     * 
     * @param request CreateDataAssetRequest
     * @return CreateDataAssetResponse
     */
    public CreateDataAssetResponse createDataAsset(CreateDataAssetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDataAssetWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a column encryption rule for specified databases, tables, and columns under the same instance. Before you invoke this operation, check the instance status, supported algorithms, keys, target columns, and accounts. SubRuleList is a list of targets grouped by table, and Columns is a comma-separated character string of column names. Accounts in UserList are granted the fullAccess plaintext access permissions. A successful request only indicates that the request is accepted. You must invoke ListDataMaskingColumns and ListDataAssetAccounts to confirm the column status, account access permissions, and expiration time.
     * The parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained by querying the current account when you invoke this operation.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.
     * This operation returns only RequestId. Request acceptance does not mean that the business operation is complete. You should read back the status as described in the operation description.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a column encryption rule.</p>
     * 
     * @param tmpReq CreateDataMaskingRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDataMaskingRuleResponse
     */
    public CreateDataMaskingRuleResponse createDataMaskingRuleWithOptions(CreateDataMaskingRuleRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateDataMaskingRuleShrinkRequest request = new CreateDataMaskingRuleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.subRuleList)) {
            request.subRuleListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.subRuleList, "SubRuleList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.userList)) {
            request.userListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.userList, "UserList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.encAlgorithm)) {
            query.put("EncAlgorithm", request.encAlgorithm);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.encryptionKeyId)) {
            query.put("EncryptionKeyId", request.encryptionKeyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.encryptionKeyMode)) {
            query.put("EncryptionKeyMode", request.encryptionKeyMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.engineType)) {
            query.put("EngineType", request.engineType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireTime)) {
            query.put("ExpireTime", request.expireTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireTimeOperation)) {
            query.put("ExpireTimeOperation", request.expireTimeOperation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskHandleId)) {
            query.put("RiskHandleId", request.riskHandleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subRuleListShrink)) {
            query.put("SubRuleList", request.subRuleListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userListShrink)) {
            query.put("UserList", request.userListShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataMaskingRule"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDataMaskingRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a column encryption rule for specified databases, tables, and columns under the same instance. Before you invoke this operation, check the instance status, supported algorithms, keys, target columns, and accounts. SubRuleList is a list of targets grouped by table, and Columns is a comma-separated character string of column names. Accounts in UserList are granted the fullAccess plaintext access permissions. A successful request only indicates that the request is accepted. You must invoke ListDataMaskingColumns and ListDataAssetAccounts to confirm the column status, account access permissions, and expiration time.
     * The parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained by querying the current account when you invoke this operation.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.
     * This operation returns only RequestId. Request acceptance does not mean that the business operation is complete. You should read back the status as described in the operation description.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a column encryption rule.</p>
     * 
     * @param request CreateDataMaskingRuleRequest
     * @return CreateDataMaskingRuleResponse
     */
    public CreateDataMaskingRuleResponse createDataMaskingRule(CreateDataMaskingRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDataMaskingRuleWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Corrects column-level detection results in Data Security Center in batches. After you submit the data columns to be corrected and the target detection rules, the service creates or updates the corresponding correction records.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates multiple correction records.</p>
     * 
     * @param request CreateRevisionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateRevisionsResponse
     */
    public CreateRevisionsResponse createRevisionsWithOptions(CreateRevisionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isSyncReadOnlyResult)) {
            query.put("IsSyncReadOnlyResult", request.isSyncReadOnlyResult);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.revisionList)) {
            query.put("RevisionList", request.revisionList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateRevisions"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateRevisionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Corrects column-level detection results in Data Security Center in batches. After you submit the data columns to be corrected and the target detection rules, the service creates or updates the corresponding correction records.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates multiple correction records.</p>
     * 
     * @param request CreateRevisionsRequest
     * @return CreateRevisionsResponse
     */
    public CreateRevisionsResponse createRevisions(CreateRevisionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createRevisionsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Disables encryption rules for specified columns in the same instance. SubRuleList precisely specifies databases, tables, and columns. If no rule is matched, no new operation object is created. The shutdown request is processed asynchronously. Use ListDataMaskingColumns to verify that the columns recover to NotEncrypted or that the target rules are removed. DeleteFailed indicates that the shutdown operation failed.
     * Parameter examples are for format illustration only. When you invoke the API, replace them with the region, resource identity, and configuration values queried for the current account.
     * Use the service registration endpoint of the region where the target asset is located, and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.
     * This API operation returns only RequestId. Request acceptance does not mean that the business operation is completed. You should read back the status as described in the API documentation.</p>
     * 
     * <b>summary</b> : 
     * <p>Disables encryption for specified columns.</p>
     * 
     * @param tmpReq DeleteDataMaskingRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDataMaskingRuleResponse
     */
    public DeleteDataMaskingRuleResponse deleteDataMaskingRuleWithOptions(DeleteDataMaskingRuleRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteDataMaskingRuleShrinkRequest request = new DeleteDataMaskingRuleShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.subRuleList)) {
            request.subRuleListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.subRuleList, "SubRuleList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.engineType)) {
            query.put("EngineType", request.engineType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subRuleListShrink)) {
            query.put("SubRuleList", request.subRuleListShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataMaskingRule"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDataMaskingRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Disables encryption rules for specified columns in the same instance. SubRuleList precisely specifies databases, tables, and columns. If no rule is matched, no new operation object is created. The shutdown request is processed asynchronously. Use ListDataMaskingColumns to verify that the columns recover to NotEncrypted or that the target rules are removed. DeleteFailed indicates that the shutdown operation failed.
     * Parameter examples are for format illustration only. When you invoke the API, replace them with the region, resource identity, and configuration values queried for the current account.
     * Use the service registration endpoint of the region where the target asset is located, and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.
     * This API operation returns only RequestId. Request acceptance does not mean that the business operation is completed. You should read back the status as described in the API documentation.</p>
     * 
     * <b>summary</b> : 
     * <p>Disables encryption for specified columns.</p>
     * 
     * @param request DeleteDataMaskingRuleRequest
     * @return DeleteDataMaskingRuleResponse
     */
    public DeleteDataMaskingRuleResponse deleteDataMaskingRule(DeleteDataMaskingRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDataMaskingRuleWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Submit a detection task</h3>
     * <p>Call DetectOssObject in the region where the bucket is located. Pass BucketRegionId, BucketName, ObjectKey, and TemplateId, and omit ResultId. Save the returned ResultId for subsequent queries. Omitting ResultId each time submits a new task.
     * The following example uses template 10 to detect a CSV file. Replace the template ID and object information in the example with actual values.</p>
     * <pre><code class="language-text">BucketRegionId=cn-zhangjiakou
     * BucketName=example-bucket
     * ObjectKey=examples/devices.csv
     * TemplateId=10
     * </code></pre>
     * <h3>Query detection results</h3>
     * <p>Use the account that submitted the task to call DetectOssObject again in the same region. Keep BucketRegionId, BucketName, and ObjectKey unchanged, and pass the ResultId returned during submission. You can omit TemplateId at this time.
     * The following is an example of query parameters. Replace ResultId with the value returned during submission.</p>
     * <pre><code class="language-text">BucketRegionId=cn-zhangjiakou
     * BucketName=example-bucket
     * ObjectKey=examples/devices.csv
     * ResultId=832bce4f-2bb5-40cb-9777-b4502ac955af
     * </code></pre>
     * <ul>
     * <li>PROCESSING indicates that detection is in progress. Use the same ResultId to query again later.</li>
     * <li>SUCCESS indicates that detection is complete. Read Result.IsSensitive to determine whether sensitive data is matched.</li>
     * <li>FAILED indicates that detection failed. Troubleshoot the issue based on ErrorMessage.
     * The task status cache is retained for 24 hours. Query it promptly. If scan_not_found is returned, verify the account, region, bucket, object name, and ResultId. You must resubmit the task after the task record expires.</li>
     * </ul>
     * <h3>Interpret matched results</h3>
     * <p>For example, if one rule in a file is matched 100 times and the API returns 10 samples, RuleCount is 1, Count for the rule is 100, and SensitiveCount is 10.
     * Data in SensitiveData may contain the original sensitive text. Restrict access permissions and avoid writing samples directly to logs.</p>
     * 
     * <b>summary</b> : 
     * <p>Asynchronously detects an OSS object by using a specified detection template, or queries the task status, rule hits, and sensitive data samples by using a result ID.</p>
     * 
     * @param request DetectOssObjectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectOssObjectResponse
     */
    public DetectOssObjectResponse detectOssObjectWithOptions(DetectOssObjectRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectKey)) {
            query.put("ObjectKey", request.objectKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resultId)) {
            query.put("ResultId", request.resultId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectOssObject"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectOssObjectResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Submit a detection task</h3>
     * <p>Call DetectOssObject in the region where the bucket is located. Pass BucketRegionId, BucketName, ObjectKey, and TemplateId, and omit ResultId. Save the returned ResultId for subsequent queries. Omitting ResultId each time submits a new task.
     * The following example uses template 10 to detect a CSV file. Replace the template ID and object information in the example with actual values.</p>
     * <pre><code class="language-text">BucketRegionId=cn-zhangjiakou
     * BucketName=example-bucket
     * ObjectKey=examples/devices.csv
     * TemplateId=10
     * </code></pre>
     * <h3>Query detection results</h3>
     * <p>Use the account that submitted the task to call DetectOssObject again in the same region. Keep BucketRegionId, BucketName, and ObjectKey unchanged, and pass the ResultId returned during submission. You can omit TemplateId at this time.
     * The following is an example of query parameters. Replace ResultId with the value returned during submission.</p>
     * <pre><code class="language-text">BucketRegionId=cn-zhangjiakou
     * BucketName=example-bucket
     * ObjectKey=examples/devices.csv
     * ResultId=832bce4f-2bb5-40cb-9777-b4502ac955af
     * </code></pre>
     * <ul>
     * <li>PROCESSING indicates that detection is in progress. Use the same ResultId to query again later.</li>
     * <li>SUCCESS indicates that detection is complete. Read Result.IsSensitive to determine whether sensitive data is matched.</li>
     * <li>FAILED indicates that detection failed. Troubleshoot the issue based on ErrorMessage.
     * The task status cache is retained for 24 hours. Query it promptly. If scan_not_found is returned, verify the account, region, bucket, object name, and ResultId. You must resubmit the task after the task record expires.</li>
     * </ul>
     * <h3>Interpret matched results</h3>
     * <p>For example, if one rule in a file is matched 100 times and the API returns 10 samples, RuleCount is 1, Count for the rule is 100, and SensitiveCount is 10.
     * Data in SensitiveData may contain the original sensitive text. Restrict access permissions and avoid writing samples directly to logs.</p>
     * 
     * <b>summary</b> : 
     * <p>Asynchronously detects an OSS object by using a specified detection template, or queries the task status, rule hits, and sensitive data samples by using a result ID.</p>
     * 
     * @param request DetectOssObjectRequest
     * @return DetectOssObjectResponse
     */
    public DetectOssObjectResponse detectOssObject(DetectOssObjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectOssObjectWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the permission statistics of database accounts in the current region by product scope. Plaintext accounts correspond to FullAccessCount. Restricted access and decryption-prohibited accounts are counted in RestrictedAccessCount and NoneAccessCount, respectively. The number of accounts without configured permissions can be obtained by subtracting the number of the preceding three types of accounts from TotalCount. This operation does not accept filter conditions such as instances, databases, tables, or columns.
     * Parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke this operation.
     * Use the service registration endpoint of the region where the target asset resides and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must be consistent with those of the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the statistics on account permissions for column encryption.</p>
     * 
     * @param request GetDataMaskingAccountCountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDataMaskingAccountCountResponse
     */
    public GetDataMaskingAccountCountResponse getDataMaskingAccountCountWithOptions(GetDataMaskingAccountCountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productIds)) {
            query.put("ProductIds", request.productIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataMaskingAccountCount"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDataMaskingAccountCountResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the permission statistics of database accounts in the current region by product scope. Plaintext accounts correspond to FullAccessCount. Restricted access and decryption-prohibited accounts are counted in RestrictedAccessCount and NoneAccessCount, respectively. The number of accounts without configured permissions can be obtained by subtracting the number of the preceding three types of accounts from TotalCount. This operation does not accept filter conditions such as instances, databases, tables, or columns.
     * Parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke this operation.
     * Use the service registration endpoint of the region where the target asset resides and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must be consistent with those of the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the statistics on account permissions for column encryption.</p>
     * 
     * @param request GetDataMaskingAccountCountRequest
     * @return GetDataMaskingAccountCountResponse
     */
    public GetDataMaskingAccountCountResponse getDataMaskingAccountCount(GetDataMaskingAccountCountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDataMaskingAccountCountWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the total number of columns, the number of sensitive columns, the number of encrypted columns, and the number of columns that failed to be encrypted by region, product, and categorization and classification template. This operation returns data for statistics cards and does not follow the filtering by instance, database name, table name, column name, or model in the column list.
     * To be compatible with historical detection results, if the specified template yields no initial results and is not filtered by sensitivity level or detection model, a backoff to the built-in general detection results may occur. To strictly verify template attribution, use the sensitivity level or model conditions within the template for verification.
     * Parameter examples are for format illustration only. When you invoke this operation, replace them with the region, resource identity, and configuration values obtained from the current account.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match those of the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the statistics on the number of encrypted columns.</p>
     * 
     * @param request GetDataMaskingColumnCountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDataMaskingColumnCountResponse
     */
    public GetDataMaskingColumnCountResponse getDataMaskingColumnCountWithOptions(GetDataMaskingColumnCountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productIds)) {
            query.put("ProductIds", request.productIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataMaskingColumnCount"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDataMaskingColumnCountResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the total number of columns, the number of sensitive columns, the number of encrypted columns, and the number of columns that failed to be encrypted by region, product, and categorization and classification template. This operation returns data for statistics cards and does not follow the filtering by instance, database name, table name, column name, or model in the column list.
     * To be compatible with historical detection results, if the specified template yields no initial results and is not filtered by sensitivity level or detection model, a backoff to the built-in general detection results may occur. To strictly verify template attribution, use the sensitivity level or model conditions within the template for verification.
     * Parameter examples are for format illustration only. When you invoke this operation, replace them with the region, resource identity, and configuration values obtained from the current account.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match those of the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the statistics on the number of encrypted columns.</p>
     * 
     * @param request GetDataMaskingColumnCountRequest
     * @return GetDataMaskingColumnCountResponse
     */
    public GetDataMaskingColumnCountResponse getDataMaskingColumnCount(GetDataMaskingColumnCountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDataMaskingColumnCountWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the instance engine, current kernel version, maintenance window, and KMS encryption support. After a kernel upgrade, you can read back CurrentKernelVersion to verify the target version. If ErrorCode or ErrorMessage is present, handle the property query exception first.
     * Parameter examples are for format illustration only. When you call the API, replace them with the region, resource ID, and configuration values obtained from the current account.
     * Use the endpoint of the region where the target asset is located and set the common parameter RegionId, such as cn-zhangjiakou. The product code and instance ID must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the engine and kernel attributes of an instance.</p>
     * 
     * @param request GetInstanceAttributeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetInstanceAttributeResponse
     */
    public GetInstanceAttributeResponse getInstanceAttributeWithOptions(GetInstanceAttributeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetInstanceAttribute"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetInstanceAttributeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the instance engine, current kernel version, maintenance window, and KMS encryption support. After a kernel upgrade, you can read back CurrentKernelVersion to verify the target version. If ErrorCode or ErrorMessage is present, handle the property query exception first.
     * Parameter examples are for format illustration only. When you call the API, replace them with the region, resource ID, and configuration values obtained from the current account.
     * Use the endpoint of the region where the target asset is located and set the common parameter RegionId, such as cn-zhangjiakou. The product code and instance ID must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the engine and kernel attributes of an instance.</p>
     * 
     * @param request GetInstanceAttributeRequest
     * @return GetInstanceAttributeResponse
     */
    public GetInstanceAttributeResponse getInstanceAttribute(GetInstanceAttributeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getInstanceAttributeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query of audit risk rules and returns rule information, alert statistics, and handling statuses. You can filter results by rule name, rule category, instance, or risk level.</p>
     * 
     * @param request ListAuditRiskRulesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAuditRiskRulesResponse
     */
    public ListAuditRiskRulesResponse listAuditRiskRulesWithOptions(ListAuditRiskRulesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alarmSource)) {
            query.put("AlarmSource", request.alarmSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.handleEndTime)) {
            query.put("HandleEndTime", request.handleEndTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.handleStartTime)) {
            query.put("HandleStartTime", request.handleStartTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.handleStatus)) {
            query.put("HandleStatus", request.handleStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleCategoryId)) {
            query.put("RuleCategoryId", request.ruleCategoryId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleCategoryIds)) {
            query.put("RuleCategoryIds", request.ruleCategoryIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleId)) {
            query.put("RuleId", request.ruleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleName)) {
            query.put("RuleName", request.ruleName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.warnLevel)) {
            query.put("WarnLevel", request.warnLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.warnLevelName)) {
            query.put("WarnLevelName", request.warnLevelName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAuditRiskRules"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAuditRiskRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query of audit risk rules and returns rule information, alert statistics, and handling statuses. You can filter results by rule name, rule category, instance, or risk level.</p>
     * 
     * @param request ListAuditRiskRulesRequest
     * @return ListAuditRiskRulesResponse
     */
    public ListAuditRiskRulesResponse listAuditRiskRules(ListAuditRiskRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAuditRiskRulesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for the columns in a data table and the detection results. If both DataAssetSourceId and InstanceName are specified, DataAssetSourceId takes precedence. In PostgreSQL and Oracle scenarios, you can use the schema.table format for TableName and pass the corresponding EngineType. To query the execution status of column encryption, call ListDataMaskingColumns.
     * To be compatible with historical detection results, if the specified template has no first-screen results and is not filtered by sensitivity level or detection model, the results may fall back to the built-in general detection results. If strict template attribution is required, use the level or model conditions within the template for verification.
     * The parameter examples are for format illustration only. Replace them with the region, resource ID, and configuration values obtained from the current account when you invoke the API.
     * Use the endpoint of the region where the target asset is located, and set the common parameter RegionId, such as cn-zhangjiakou. The product code and instance ID must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries data table columns and detection results.</p>
     * 
     * @param request ListColumnsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListColumnsResponse
     */
    public ListColumnsResponse listColumnsWithOptions(ListColumnsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataAssetSourceId)) {
            query.put("DataAssetSourceId", request.dataAssetSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceName)) {
            query.put("DataSourceName", request.dataSourceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.engineType)) {
            query.put("EngineType", request.engineType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceName)) {
            query.put("InstanceName", request.instanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.onlyColumnName)) {
            query.put("OnlyColumnName", request.onlyColumnName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevelId)) {
            query.put("RiskLevelId", request.riskLevelId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleId)) {
            query.put("RuleId", request.ruleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableName)) {
            query.put("TableName", request.tableName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListColumns"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListColumnsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for the columns in a data table and the detection results. If both DataAssetSourceId and InstanceName are specified, DataAssetSourceId takes precedence. In PostgreSQL and Oracle scenarios, you can use the schema.table format for TableName and pass the corresponding EngineType. To query the execution status of column encryption, call ListDataMaskingColumns.
     * To be compatible with historical detection results, if the specified template has no first-screen results and is not filtered by sensitivity level or detection model, the results may fall back to the built-in general detection results. If strict template attribution is required, use the level or model conditions within the template for verification.
     * The parameter examples are for format illustration only. Replace them with the region, resource ID, and configuration values obtained from the current account when you invoke the API.
     * Use the endpoint of the region where the target asset is located, and set the common parameter RegionId, such as cn-zhangjiakou. The product code and instance ID must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries data table columns and detection results.</p>
     * 
     * @param request ListColumnsRequest
     * @return ListColumnsResponse
     */
    public ListColumnsResponse listColumns(ListColumnsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listColumnsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query. This paging operation retrieves database accounts and their column encryption access permissions. This operation is used to select plaintext accounts when creating rules, and to verify AuthRole, EncryptionKeyMode, and ExpireTime before and after modifying account access permissions. AccountName filters by the exact database account name. When creating a column encryption rule or modifying account access permissions, set UserList[].AccountId to Items[].AccountName. Items[].Id is only the ID of the Data Security Center (DSC) data asset account record and is not used for account access permissions configuration.
     * Parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke the API.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries database accounts and column encryption permissions.</p>
     * 
     * @param request ListDataAssetAccountsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAssetAccountsResponse
     */
    public ListDataAssetAccountsResponse listDataAssetAccountsWithOptions(ListDataAssetAccountsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountName)) {
            query.put("AccountName", request.accountName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authDb)) {
            query.put("AuthDb", request.authDb);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authRole)) {
            query.put("AuthRole", request.authRole);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productIds)) {
            query.put("ProductIds", request.productIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAssetAccounts"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAssetAccountsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query. This paging operation retrieves database accounts and their column encryption access permissions. This operation is used to select plaintext accounts when creating rules, and to verify AuthRole, EncryptionKeyMode, and ExpireTime before and after modifying account access permissions. AccountName filters by the exact database account name. When creating a column encryption rule or modifying account access permissions, set UserList[].AccountId to Items[].AccountName. Items[].Id is only the ID of the Data Security Center (DSC) data asset account record and is not used for account access permissions configuration.
     * Parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke the API.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries database accounts and column encryption permissions.</p>
     * 
     * @param request ListDataAssetAccountsRequest
     * @return ListDataAssetAccountsResponse
     */
    public ListDataAssetAccountsResponse listDataAssetAccounts(ListDataAssetAccountsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAssetAccountsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query on columns and their encryption status, sensitivity levels, and detection models. Supports paging and combined filtering by template, product, instance, database, table, column name, model, and sensitivity level. Use this operation to read back data after the creation or shutdown of a rule. Processing and Deleting are intermediate states, while Failed and DeleteFailed indicate operation failures. The capitalization of the RiskLeveLId parameter name must be preserved exactly as written.
     * When querying by product, use a single ProductId or the corresponding ProductCode. The current column query cannot rely on ProductIds for multi-product filtering. Query each product separately for multiple products.
     * To ensure compatibility with historical detection results, if the specified template yields no initial results and is not filtered by sensitivity level or detection model, the results may fall back to the built-in general detection results. To strictly verify template attribution, use the level or model conditions within the template simultaneously.
     * Parameter examples are for format illustration only. Replace them with the region, resource identifiers, and configuration values obtained from the current account when making a call.
     * Use the service registration endpoint of the region where the target asset is located and specify the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the column encryption status and detection results.</p>
     * 
     * @param request ListDataMaskingColumnsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataMaskingColumnsResponse
     */
    public ListDataMaskingColumnsResponse listDataMaskingColumnsWithOptions(ListDataMaskingColumnsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.columnName)) {
            query.put("ColumnName", request.columnName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbName)) {
            query.put("DbName", request.dbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.engineType)) {
            query.put("EngineType", request.engineType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maskingStatus)) {
            query.put("MaskingStatus", request.maskingStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productIds)) {
            query.put("ProductIds", request.productIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLeveLId)) {
            query.put("RiskLeveLId", request.riskLeveLId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevelIds)) {
            query.put("RiskLevelIds", request.riskLevelIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableName)) {
            query.put("TableName", request.tableName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateRuleIds)) {
            query.put("TemplateRuleIds", request.templateRuleIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataMaskingColumns"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataMaskingColumnsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query on columns and their encryption status, sensitivity levels, and detection models. Supports paging and combined filtering by template, product, instance, database, table, column name, model, and sensitivity level. Use this operation to read back data after the creation or shutdown of a rule. Processing and Deleting are intermediate states, while Failed and DeleteFailed indicate operation failures. The capitalization of the RiskLeveLId parameter name must be preserved exactly as written.
     * When querying by product, use a single ProductId or the corresponding ProductCode. The current column query cannot rely on ProductIds for multi-product filtering. Query each product separately for multiple products.
     * To ensure compatibility with historical detection results, if the specified template yields no initial results and is not filtered by sensitivity level or detection model, the results may fall back to the built-in general detection results. To strictly verify template attribution, use the level or model conditions within the template simultaneously.
     * Parameter examples are for format illustration only. Replace them with the region, resource identifiers, and configuration values obtained from the current account when making a call.
     * Use the service registration endpoint of the region where the target asset is located and specify the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the column encryption status and detection results.</p>
     * 
     * @param request ListDataMaskingColumnsRequest
     * @return ListDataMaskingColumnsResponse
     */
    public ListDataMaskingColumnsResponse listDataMaskingColumns(ListDataMaskingColumnsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataMaskingColumnsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the available column encryption algorithms for a specified instance and the reasons for any restrictions on each algorithm. Before selecting an algorithm, check the ErrorCode and ErrorMessage of the corresponding item. Do not assume that all instances support the same set of algorithms.
     * Parameter examples are for format illustration only. When you invoke the API, replace them with the region, resource identities, and configuration values obtained from the current account.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the column encryption algorithms supported by an instance.</p>
     * 
     * @param request ListDataMaskingEncryptionAlgorithmsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataMaskingEncryptionAlgorithmsResponse
     */
    public ListDataMaskingEncryptionAlgorithmsResponse listDataMaskingEncryptionAlgorithmsWithOptions(ListDataMaskingEncryptionAlgorithmsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataMaskingEncryptionAlgorithms"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataMaskingEncryptionAlgorithmsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the available column encryption algorithms for a specified instance and the reasons for any restrictions on each algorithm. Before selecting an algorithm, check the ErrorCode and ErrorMessage of the corresponding item. Do not assume that all instances support the same set of algorithms.
     * Parameter examples are for format illustration only. When you invoke the API, replace them with the region, resource identities, and configuration values obtained from the current account.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the column encryption algorithms supported by an instance.</p>
     * 
     * @param request ListDataMaskingEncryptionAlgorithmsRequest
     * @return ListDataMaskingEncryptionAlgorithmsResponse
     */
    public ListDataMaskingEncryptionAlgorithmsResponse listDataMaskingEncryptionAlgorithms(ListDataMaskingEncryptionAlgorithmsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataMaskingEncryptionAlgorithmsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for column encryption instances and supports conditions such as product, detection template, database, table, and column. The scope of instance-level status filtering differs from that of column-level status filtering. To find all unencrypted sensitive columns, first enumerate the instances of the target product, and then use ListDataMaskingColumns to filter by NotEncrypted to avoid missing partially encrypted instances.
     * When exact filtering by EngineType is required, you must use paging to read all candidates and filter by the returned values because some query paths do not apply this parameter. The matching semantics of InstanceId vary with query combinations. Verify the complete instance identity returned for exact positioning.
     * Parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke the operation.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries column-encrypted instances.</p>
     * 
     * @param request ListDataMaskingInstancesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataMaskingInstancesResponse
     */
    public ListDataMaskingInstancesResponse listDataMaskingInstancesWithOptions(ListDataMaskingInstancesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.columnName)) {
            query.put("ColumnName", request.columnName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbName)) {
            query.put("DbName", request.dbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.engineType)) {
            query.put("EngineType", request.engineType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.managedAccount)) {
            query.put("ManagedAccount", request.managedAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maskingStatus)) {
            query.put("MaskingStatus", request.maskingStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelTagId)) {
            query.put("ModelTagId", request.modelTagId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productIds)) {
            query.put("ProductIds", request.productIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevelId)) {
            query.put("RiskLevelId", request.riskLevelId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevelIds)) {
            query.put("RiskLevelIds", request.riskLevelIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableName)) {
            query.put("TableName", request.tableName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateRuleIds)) {
            query.put("TemplateRuleIds", request.templateRuleIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataMaskingInstances"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataMaskingInstancesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for column encryption instances and supports conditions such as product, detection template, database, table, and column. The scope of instance-level status filtering differs from that of column-level status filtering. To find all unencrypted sensitive columns, first enumerate the instances of the target product, and then use ListDataMaskingColumns to filter by NotEncrypted to avoid missing partially encrypted instances.
     * When exact filtering by EngineType is required, you must use paging to read all candidates and filter by the returned values because some query paths do not apply this parameter. The matching semantics of InstanceId vary with query combinations. Verify the complete instance identity returned for exact positioning.
     * Parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke the operation.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries column-encrypted instances.</p>
     * 
     * @param request ListDataMaskingInstancesRequest
     * @return ListDataMaskingInstancesResponse
     */
    public ListDataMaskingInstancesResponse listDataMaskingInstances(ListDataMaskingInstancesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataMaskingInstancesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for paging through managed data sources. In relational database scenarios, locate the instance by using ProductCode and InstanceId, and select a database from Items[].DbName. This operation queries the database inventory and does not filter by data categorization and classification templates.
     * The parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke the operation.
     * Use the endpoint for service registration in the region where the target asset is located, and configure the RegionId common parameter in Settings, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the databases of an instance.</p>
     * 
     * @param request ListDataSourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataSourcesResponse
     */
    public ListDataSourcesResponse listDataSourcesWithOptions(ListDataSourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.connectStatus)) {
            query.put("ConnectStatus", request.connectStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataAssetId)) {
            query.put("DataAssetId", request.dataAssetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceId)) {
            query.put("DataSourceId", request.dataSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbName)) {
            query.put("DbName", request.dbName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.engineType)) {
            query.put("EngineType", request.engineType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.identifyStatus)) {
            query.put("IdentifyStatus", request.identifyStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.port)) {
            query.put("Port", request.port);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceIp)) {
            query.put("SourceIp", request.sourceIp);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataSources"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataSourcesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for paging through managed data sources. In relational database scenarios, locate the instance by using ProductCode and InstanceId, and select a database from Items[].DbName. This operation queries the database inventory and does not filter by data categorization and classification templates.
     * The parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke the operation.
     * Use the endpoint for service registration in the region where the target asset is located, and configure the RegionId common parameter in Settings, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the databases of an instance.</p>
     * 
     * @param request ListDataSourcesRequest
     * @return ListDataSourcesResponse
     */
    public ListDataSourcesResponse listDataSources(ListDataSourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataSourcesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries valid detection models in a specified template and returns a RuleList. If TemplateId is not specified, the currently enabled template is used. The model ID is obtained from RuleList[].Id and can be used to filter TemplateRuleIds. Parameter examples are for format illustration only. When you call this operation, replace them with the region, resource IDs, and configuration values of the current account.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the detection models in a template.</p>
     * 
     * @param request ListIdentifyModelsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIdentifyModelsResponse
     */
    public ListIdentifyModelsResponse listIdentifyModelsWithOptions(ListIdentifyModelsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.featureType)) {
            query.put("FeatureType", request.featureType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterAuditModel)) {
            query.put("FilterAuditModel", request.filterAuditModel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIdentifyModels"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIdentifyModelsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries valid detection models in a specified template and returns a RuleList. If TemplateId is not specified, the currently enabled template is used. The model ID is obtained from RuleList[].Id and can be used to filter TemplateRuleIds. Parameter examples are for format illustration only. When you call this operation, replace them with the region, resource IDs, and configuration values of the current account.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the detection models in a template.</p>
     * 
     * @param request ListIdentifyModelsRequest
     * @return ListIdentifyModelsResponse
     */
    public ListIdentifyModelsResponse listIdentifyModels(ListIdentifyModelsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listIdentifyModelsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the identities and aliases of available KMS keys for the column encryption configuration of a specified instance. Before using a KMS key, verify the key status and usage conditions by invoking the DescribeKey operation of KMS. This operation does not return the plaintext of the key.
     * The parameter examples are for format illustration only. When you invoke this operation, replace them with the region, resource identities, and configuration values obtained from the current account.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the available KMS keys for column encryption.</p>
     * 
     * @param request ListKmsKeysRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListKmsKeysResponse
     */
    public ListKmsKeysResponse listKmsKeysWithOptions(ListKmsKeysRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListKmsKeys"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListKmsKeysResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the identities and aliases of available KMS keys for the column encryption configuration of a specified instance. Before using a KMS key, verify the key status and usage conditions by invoking the DescribeKey operation of KMS. This operation does not return the plaintext of the key.
     * The parameter examples are for format illustration only. When you invoke this operation, replace them with the region, resource identities, and configuration values obtained from the current account.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the available KMS keys for column encryption.</p>
     * 
     * @param request ListKmsKeysRequest
     * @return ListKmsKeysResponse
     */
    public ListKmsKeysResponse listKmsKeys(ListKmsKeysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listKmsKeysWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the available kernel versions for an instance. To upgrade, select the target version from KernelVersions[].KernelVersion. Do not manually construct the version number.
     * The parameter examples are for format illustration only. When calling this operation, replace them with the region, resource ID, and configuration values obtained for the current account.
     * Use the endpoint of the region where the target asset is located, and set the common parameter RegionId, such as cn-zhangjiakou. The product code and instance ID must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the kernel versions available for upgrade.</p>
     * 
     * @param request ListMiniEngineVersionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMiniEngineVersionsResponse
     */
    public ListMiniEngineVersionsResponse listMiniEngineVersionsWithOptions(ListMiniEngineVersionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMiniEngineVersions"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMiniEngineVersionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the available kernel versions for an instance. To upgrade, select the target version from KernelVersions[].KernelVersion. Do not manually construct the version number.
     * The parameter examples are for format illustration only. When calling this operation, replace them with the region, resource ID, and configuration values obtained for the current account.
     * Use the endpoint of the region where the target asset is located, and set the common parameter RegionId, such as cn-zhangjiakou. The product code and instance ID must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the kernel versions available for upgrade.</p>
     * 
     * @param request ListMiniEngineVersionsRequest
     * @return ListMiniEngineVersionsResponse
     */
    public ListMiniEngineVersionsResponse listMiniEngineVersions(ListMiniEngineVersionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listMiniEngineVersionsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of regions where the assets owned by the current account are located, which is used to select the RegionId for subsequent region-specific API operations. You can filter the regions based on whether auditing and detection are enabled. The returned region list is not equivalent to the list of all regions supported by cloud services.
     * The parameter examples are for illustrative purposes only. When you call this operation, replace them with the regions, resource IDs, and configuration values obtained by querying the current account.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the regions where assets are located.</p>
     * 
     * @param request ListRegionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListRegionsResponse
     */
    public ListRegionsResponse listRegionsWithOptions(ListRegionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.audited)) {
            query.put("Audited", request.audited);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.identified)) {
            query.put("Identified", request.identified);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.loadAll)) {
            query.put("LoadAll", request.loadAll);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListRegions"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListRegionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of regions where the assets owned by the current account are located, which is used to select the RegionId for subsequent region-specific API operations. You can filter the regions based on whether auditing and detection are enabled. The returned region list is not equivalent to the list of all regions supported by cloud services.
     * The parameter examples are for illustrative purposes only. When you call this operation, replace them with the regions, resource IDs, and configuration values obtained by querying the current account.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the regions where assets are located.</p>
     * 
     * @param request ListRegionsRequest
     * @return ListRegionsResponse
     */
    public ListRegionsResponse listRegions(ListRegionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listRegionsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the sensitivity levels in a data classification template. Pass the level ID in subsequent queries. Do not use level names such as S1 or S2 directly as the RiskLevelId. Parameter examples are for format illustration only. Replace them with the region, resource identifiers, and configuration values obtained from the current account when making the call.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the sensitivity levels of a template.</p>
     * 
     * @param request ListRiskLevelsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListRiskLevelsResponse
     */
    public ListRiskLevelsResponse listRiskLevelsWithOptions(ListRiskLevelsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.featureType)) {
            query.put("FeatureType", request.featureType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListRiskLevels"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListRiskLevelsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the sensitivity levels in a data classification template. Pass the level ID in subsequent queries. Do not use level names such as S1 or S2 directly as the RiskLevelId. Parameter examples are for format illustration only. Replace them with the region, resource identifiers, and configuration values obtained from the current account when making the call.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the sensitivity levels of a template.</p>
     * 
     * @param request ListRiskLevelsRequest
     * @return ListRiskLevelsResponse
     */
    public ListRiskLevelsResponse listRiskLevels(ListRiskLevelsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listRiskLevelsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries database tables and detection results in a database by using paging. For relational databases, pass DataAssetSourceId=instance identity and DataSourceName=database name. Table names in PostgreSQL and Oracle may contain a schema prefix. Pass the table name as is for subsequent column queries.
     * To be compatible with historical detection results, if the specified template has no initial results and is not filtered by sensitivity level or detection model, the results may fall back to the built-in general detection results. To strictly verify the template attribution, use the level or model conditions within the template for verification.
     * The parameter examples are for format illustration only. Replace them with the region, resource identities, and configuration values obtained from the current account when you invoke the API.
     * Use the endpoint of the region where the target asset is located, and set the common parameter RegionId, such as cn-zhangjiakou. The product code and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries database tables.</p>
     * 
     * @param request ListTablesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTablesResponse
     */
    public ListTablesResponse listTablesWithOptions(ListTablesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataAssetSourceId)) {
            query.put("DataAssetSourceId", request.dataAssetSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceName)) {
            query.put("DataSourceName", request.dataSourceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.marker)) {
            query.put("Marker", request.marker);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevelId)) {
            query.put("RiskLevelId", request.riskLevelId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleId)) {
            query.put("RuleId", request.ruleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTables"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTablesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries database tables and detection results in a database by using paging. For relational databases, pass DataAssetSourceId=instance identity and DataSourceName=database name. Table names in PostgreSQL and Oracle may contain a schema prefix. Pass the table name as is for subsequent column queries.
     * To be compatible with historical detection results, if the specified template has no initial results and is not filtered by sensitivity level or detection model, the results may fall back to the built-in general detection results. To strictly verify the template attribution, use the level or model conditions within the template for verification.
     * The parameter examples are for format illustration only. Replace them with the region, resource identities, and configuration values obtained from the current account when you invoke the API.
     * Use the endpoint of the region where the target asset is located, and set the common parameter RegionId, such as cn-zhangjiakou. The product code and instance identity must match the target asset.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries database tables.</p>
     * 
     * @param request ListTablesRequest
     * @return ListTablesResponse
     */
    public ListTablesResponse listTables(ListTablesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listTablesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the classification and grading templates available for the current account. Use Items[].Id as the TemplateId for subsequent API operations. The detection model and sensitivity level must be from the same template. Parameter examples are for format illustration only. Replace them with the region, resource identifiers, and configuration values obtained from the current account when making the call.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries classification and grading templates.</p>
     * 
     * @param request ListTemplatesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTemplatesResponse
     */
    public ListTemplatesResponse listTemplatesWithOptions(ListTemplatesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.featureType)) {
            query.put("FeatureType", request.featureType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.usageScenario)) {
            query.put("UsageScenario", request.usageScenario);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTemplates"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTemplatesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the classification and grading templates available for the current account. Use Items[].Id as the TemplateId for subsequent API operations. The detection model and sensitivity level must be from the same template. Parameter examples are for format illustration only. Replace them with the region, resource identifiers, and configuration values obtained from the current account when making the call.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries classification and grading templates.</p>
     * 
     * @param request ListTemplatesRequest
     * @return ListTemplatesResponse
     */
    public ListTemplatesResponse listTemplates(ListTemplatesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listTemplatesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries sensitive data statistics summarized by overview, data catalog, or region. If CountType is set to 41, overview statistics are returned. If CountType is set to 42, data catalog statistics for a specified product are returned. If CountType is set to 43, data aggregated by region and template is returned. The column encryption console uses CountType=43 and ProductCodeList to obtain region and template candidates. The statistics may be derived from generated summary results and do not indicate that a recently initiated synchronization or encryption operation has been completed.
     * Parameter examples are for format illustration only. When calling the API, replace them with the regions, resource identifiers, and configuration values obtained from the current account.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the summary of sensitive data.</p>
     * 
     * @param request ListTotalSensitiveInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTotalSensitiveInfoResponse
     */
    public ListTotalSensitiveInfoResponse listTotalSensitiveInfoWithOptions(ListTotalSensitiveInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.countType)) {
            query.put("CountType", request.countType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCodeList)) {
            query.put("ProductCodeList", request.productCodeList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTotalSensitiveInfo"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTotalSensitiveInfoResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries sensitive data statistics summarized by overview, data catalog, or region. If CountType is set to 41, overview statistics are returned. If CountType is set to 42, data catalog statistics for a specified product are returned. If CountType is set to 43, data aggregated by region and template is returned. The column encryption console uses CountType=43 and ProductCodeList to obtain region and template candidates. The statistics may be derived from generated summary results and do not indicate that a recently initiated synchronization or encryption operation has been completed.
     * Parameter examples are for format illustration only. When calling the API, replace them with the regions, resource identifiers, and configuration values obtained from the current account.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the summary of sensitive data.</p>
     * 
     * @param request ListTotalSensitiveInfoRequest
     * @return ListTotalSensitiveInfoResponse
     */
    public ListTotalSensitiveInfoResponse listTotalSensitiveInfo(ListTotalSensitiveInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listTotalSensitiveInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Triggers asset synchronization for a specified product in the current region. The scope applies to the product and region, and is not limited to a specific instance. A successful request only indicates that the request is accepted. You can then verify asset changes by checking the lists of instances, databases, tables, and columns. This operation does not return a public node identity for polling.
     * Parameter examples are provided for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke this operation.
     * Use the service registration endpoint of the region where the target assets reside and the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match those of the target assets.
     * This operation returns only the RequestId. Acceptance of the request does not mean that the operation is complete. You should query the status as described in the operation description.</p>
     * 
     * <b>summary</b> : 
     * <p>Synchronizes the assets of a specified product in a region.</p>
     * 
     * @param request SyncDataAssetsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SyncDataAssetsResponse
     */
    public SyncDataAssetsResponse syncDataAssetsWithOptions(SyncDataAssetsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SyncDataAssets"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SyncDataAssetsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Triggers asset synchronization for a specified product in the current region. The scope applies to the product and region, and is not limited to a specific instance. A successful request only indicates that the request is accepted. You can then verify asset changes by checking the lists of instances, databases, tables, and columns. This operation does not return a public node identity for polling.
     * Parameter examples are provided for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke this operation.
     * Use the service registration endpoint of the region where the target assets reside and the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match those of the target assets.
     * This operation returns only the RequestId. Acceptance of the request does not mean that the operation is complete. You should query the status as described in the operation description.</p>
     * 
     * <b>summary</b> : 
     * <p>Synchronizes the assets of a specified product in a region.</p>
     * 
     * @param request SyncDataAssetsRequest
     * @return SyncDataAssetsResponse
     */
    public SyncDataAssetsResponse syncDataAssets(SyncDataAssetsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.syncDataAssetsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Modifies the instance-level column encryption algorithm and key configuration, which affects the column encryption configuration of the instance. The current implementation supports ApsaraDB RDS for MySQL and PolarDB-X 2.0. Query the algorithms and keys supported by the instance first. This operation does not have the EncryptionKeyMode parameter. Configure it according to the usage conditions of EncryptionKeyId. After a successful request, read back the instance encryption configuration and column status. Do not determine completion solely based on the RequestId.
     * The parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke the operation.
     * Use the service registration endpoint of the region where the target asset is located, and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.
     * This operation returns only the RequestId. Request acceptance does not mean the business operation is complete. Read back the status as described in the operation description.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the column encryption algorithm and key for an instance.</p>
     * 
     * @param request UpdateDataMaskingEncryptionAlgorithmRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDataMaskingEncryptionAlgorithmResponse
     */
    public UpdateDataMaskingEncryptionAlgorithmResponse updateDataMaskingEncryptionAlgorithmWithOptions(UpdateDataMaskingEncryptionAlgorithmRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.encryptionAlgorithm)) {
            query.put("EncryptionAlgorithm", request.encryptionAlgorithm);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.encryptionKeyId)) {
            query.put("EncryptionKeyId", request.encryptionKeyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDataMaskingEncryptionAlgorithm"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDataMaskingEncryptionAlgorithmResponse());
    }

    /**
     * <b>description</b> :
     * <p>Modifies the instance-level column encryption algorithm and key configuration, which affects the column encryption configuration of the instance. The current implementation supports ApsaraDB RDS for MySQL and PolarDB-X 2.0. Query the algorithms and keys supported by the instance first. This operation does not have the EncryptionKeyMode parameter. Configure it according to the usage conditions of EncryptionKeyId. After a successful request, read back the instance encryption configuration and column status. Do not determine completion solely based on the RequestId.
     * The parameter examples are for format illustration only. Replace them with the region, resource identity, and configuration values obtained from the current account when you invoke the operation.
     * Use the service registration endpoint of the region where the target asset is located, and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.
     * This operation returns only the RequestId. Request acceptance does not mean the business operation is complete. Read back the status as described in the operation description.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the column encryption algorithm and key for an instance.</p>
     * 
     * @param request UpdateDataMaskingEncryptionAlgorithmRequest
     * @return UpdateDataMaskingEncryptionAlgorithmResponse
     */
    public UpdateDataMaskingEncryptionAlgorithmResponse updateDataMaskingEncryptionAlgorithm(UpdateDataMaskingEncryptionAlgorithmRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateDataMaskingEncryptionAlgorithmWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Configures the same column encryption access permissions for a batch of database accounts. UserList can include accounts from different instances of the same product in the same region. Each item must include InstanceId and AccountId. fullAccess allows plaintext access, restrictedAccess allows restricted access, and noneAccess prohibits decryption and is supported only by specific DPI engines and key patterns. Only fullAccess supports an expiration time. After a successful request, invoke ListDataAssetAccounts to verify the configuration.
     * The parameter examples are for format illustration only. When you invoke this operation, replace them with the region, resource identities, and configuration values of the current account.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match those of the target asset.
     * This operation returns only RequestId. A successful request does not indicate that the operation is completed. You must verify the status as described in the operation description.</p>
     * 
     * <b>summary</b> : 
     * <p>Configures column encryption permissions for multiple database accounts.</p>
     * 
     * @param tmpReq UpdateDataMaskingUsersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDataMaskingUsersResponse
     */
    public UpdateDataMaskingUsersResponse updateDataMaskingUsersWithOptions(UpdateDataMaskingUsersRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateDataMaskingUsersShrinkRequest request = new UpdateDataMaskingUsersShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.userList)) {
            request.userListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.userList, "UserList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authRole)) {
            query.put("AuthRole", request.authRole);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireTime)) {
            query.put("ExpireTime", request.expireTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireTimeOperation)) {
            query.put("ExpireTimeOperation", request.expireTimeOperation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userListShrink)) {
            query.put("UserList", request.userListShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDataMaskingUsers"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDataMaskingUsersResponse());
    }

    /**
     * <b>description</b> :
     * <p>Configures the same column encryption access permissions for a batch of database accounts. UserList can include accounts from different instances of the same product in the same region. Each item must include InstanceId and AccountId. fullAccess allows plaintext access, restrictedAccess allows restricted access, and noneAccess prohibits decryption and is supported only by specific DPI engines and key patterns. Only fullAccess supports an expiration time. After a successful request, invoke ListDataAssetAccounts to verify the configuration.
     * The parameter examples are for format illustration only. When you invoke this operation, replace them with the region, resource identities, and configuration values of the current account.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match those of the target asset.
     * This operation returns only RequestId. A successful request does not indicate that the operation is completed. You must verify the status as described in the operation description.</p>
     * 
     * <b>summary</b> : 
     * <p>Configures column encryption permissions for multiple database accounts.</p>
     * 
     * @param request UpdateDataMaskingUsersRequest
     * @return UpdateDataMaskingUsersResponse
     */
    public UpdateDataMaskingUsersResponse updateDataMaskingUsers(UpdateDataMaskingUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateDataMaskingUsersWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Upgrades the database kernel of a specified instance at a selected time. Invoke ListMiniEngineVersions to select a version, and check the current status and maintenance window of the instance. If you set UpgradeTime to SpecifyTime, you must provide a future SwitchTime. PolarDB-X 2.0 does not support the SpecifyTime options. The upgrade is an asynchronous operation. Invoke GetInstanceAttribute to check the CurrentKernelVersion and verify the result.
     * Parameter examples are provided for format illustration only. When you invoke this operation, replace them with the region, resource identity, and configuration values of your current account.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.
     * This operation returns only RequestId. Request acceptance does not indicate that the operation is complete. Check the status as described in the operation description.</p>
     * 
     * <b>summary</b> : 
     * <p>Upgrades the database kernel of an instance.</p>
     * 
     * @param request UpgradeKernelVersionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpgradeKernelVersionResponse
     */
    public UpgradeKernelVersionResponse upgradeKernelVersionWithOptions(UpgradeKernelVersionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kernelVersion)) {
            query.put("KernelVersion", request.kernelVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            query.put("ProductId", request.productId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.switchTime)) {
            query.put("SwitchTime", request.switchTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.upgradeTime)) {
            query.put("UpgradeTime", request.upgradeTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpgradeKernelVersion"),
            new TeaPair("version", "2026-01-20"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpgradeKernelVersionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Upgrades the database kernel of a specified instance at a selected time. Invoke ListMiniEngineVersions to select a version, and check the current status and maintenance window of the instance. If you set UpgradeTime to SpecifyTime, you must provide a future SwitchTime. PolarDB-X 2.0 does not support the SpecifyTime options. The upgrade is an asynchronous operation. Invoke GetInstanceAttribute to check the CurrentKernelVersion and verify the result.
     * Parameter examples are provided for format illustration only. When you invoke this operation, replace them with the region, resource identity, and configuration values of your current account.
     * Use the service registration endpoint of the region where the target asset is located and configure the Settings for the common parameter RegionId, such as cn-zhangjiakou. The product encoding and instance identity must match the target asset.
     * This operation returns only RequestId. Request acceptance does not indicate that the operation is complete. Check the status as described in the operation description.</p>
     * 
     * <b>summary</b> : 
     * <p>Upgrades the database kernel of an instance.</p>
     * 
     * @param request UpgradeKernelVersionRequest
     * @return UpgradeKernelVersionResponse
     */
    public UpgradeKernelVersionResponse upgradeKernelVersion(UpgradeKernelVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.upgradeKernelVersionWithOptions(request, runtime);
    }
}
