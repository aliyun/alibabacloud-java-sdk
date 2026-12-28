// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222;

import com.aliyun.tea.*;
import com.aliyun.osssddp20240222.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "OssSddp";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("osssddp", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Queries the version information of Sensitive Data Discovery and Protection (SDDP).</p>
     * 
     * @param request GetSddpVersionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSddpVersionResponse
     */
    public GetSddpVersionResponse getSddpVersionWithOptions(GetSddpVersionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSddpVersion"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSddpVersionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the version information of Sensitive Data Discovery and Protection (SDDP).</p>
     * 
     * @param request GetSddpVersionRequest
     * @return GetSddpVersionResponse
     */
    public GetSddpVersionResponse getSddpVersion(GetSddpVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSddpVersionWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates multiple OSS console recognition tasks.</p>
     * 
     * @param request SddpBatchCreateTasksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpBatchCreateTasksResponse
     */
    public SddpBatchCreateTasksResponse sddpBatchCreateTasksWithOptions(SddpBatchCreateTasksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketList)) {
            query.put("BucketList", request.bucketList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.concurrency)) {
            query.put("Concurrency", request.concurrency);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.incrementScan)) {
            query.put("IncrementScan", request.incrementScan);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instantlyScan)) {
            query.put("InstantlyScan", request.instantlyScan);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanPeriodConfig)) {
            query.put("ScanPeriodConfig", request.scanPeriodConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.unStructIdentifyRange)) {
            query.put("UnStructIdentifyRange", request.unStructIdentifyRange);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpBatchCreateTasks"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpBatchCreateTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates multiple OSS console recognition tasks.</p>
     * 
     * @param request SddpBatchCreateTasksRequest
     * @return SddpBatchCreateTasksResponse
     */
    public SddpBatchCreateTasksResponse sddpBatchCreateTasks(SddpBatchCreateTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpBatchCreateTasksWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>If the role does not exist, Exists returns false. Call SddpCreateServiceLinkedRole to create the role.</p>
     * 
     * <b>summary</b> : 
     * <p>Checks whether a service-linked role for Sensitive Data Discovery and Protection has been created for the current account.</p>
     * 
     * @param request SddpCheckServiceLinkedRoleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpCheckServiceLinkedRoleResponse
     */
    public SddpCheckServiceLinkedRoleResponse sddpCheckServiceLinkedRoleWithOptions(SddpCheckServiceLinkedRoleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpCheckServiceLinkedRole"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpCheckServiceLinkedRoleResponse());
    }

    /**
     * <b>description</b> :
     * <p>If the role does not exist, Exists returns false. Call SddpCreateServiceLinkedRole to create the role.</p>
     * 
     * <b>summary</b> : 
     * <p>Checks whether a service-linked role for Sensitive Data Discovery and Protection has been created for the current account.</p>
     * 
     * @param request SddpCheckServiceLinkedRoleRequest
     * @return SddpCheckServiceLinkedRoleResponse
     */
    public SddpCheckServiceLinkedRoleResponse sddpCheckServiceLinkedRole(SddpCheckServiceLinkedRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpCheckServiceLinkedRoleWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The caller must have the permissions to create the service-linked role. You can call SddpCheckServiceLinkedRole to check whether the role already exists.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a service-linked role for Sensitive Data Discovery and Protection for the current account to allow the service to access authorized OSS resources.</p>
     * 
     * @param request SddpCreateServiceLinkedRoleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpCreateServiceLinkedRoleResponse
     */
    public SddpCreateServiceLinkedRoleResponse sddpCreateServiceLinkedRoleWithOptions(SddpCreateServiceLinkedRoleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpCreateServiceLinkedRole"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpCreateServiceLinkedRoleResponse());
    }

    /**
     * <b>description</b> :
     * <p>The caller must have the permissions to create the service-linked role. You can call SddpCheckServiceLinkedRole to check whether the role already exists.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a service-linked role for Sensitive Data Discovery and Protection for the current account to allow the service to access authorized OSS resources.</p>
     * 
     * @param request SddpCreateServiceLinkedRoleRequest
     * @return SddpCreateServiceLinkedRoleResponse
     */
    public SddpCreateServiceLinkedRoleResponse sddpCreateServiceLinkedRole(SddpCreateServiceLinkedRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpCreateServiceLinkedRoleWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The scan configuration applies to the bucket specified in the request. If the bucket already has a task of this type, the operation returns the existing task ID. You can call SddpGetTask to query the task or call SddpModifyTask to modify the scan scope and scheduling configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a periodic sensitive data detection task for a specified OSS bucket and returns the task ID.</p>
     * 
     * @param request SddpCreateTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpCreateTaskResponse
     */
    public SddpCreateTaskResponse sddpCreateTaskWithOptions(SddpCreateTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.concurrency)) {
            query.put("Concurrency", request.concurrency);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.incrementScan)) {
            query.put("IncrementScan", request.incrementScan);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instantlyScan)) {
            query.put("InstantlyScan", request.instantlyScan);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanPeriodConfig)) {
            query.put("ScanPeriodConfig", request.scanPeriodConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.unStructIdentifyRange)) {
            query.put("UnStructIdentifyRange", request.unStructIdentifyRange);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpCreateTask"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpCreateTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>The scan configuration applies to the bucket specified in the request. If the bucket already has a task of this type, the operation returns the existing task ID. You can call SddpGetTask to query the task or call SddpModifyTask to modify the scan scope and scheduling configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a periodic sensitive data detection task for a specified OSS bucket and returns the task ID.</p>
     * 
     * @param request SddpCreateTaskRequest
     * @return SddpCreateTaskResponse
     */
    public SddpCreateTaskResponse sddpCreateTask(SddpCreateTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpCreateTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deleting a task also clears associated subtasks and execution records. If the bucket does not have a corresponding task, the API operation still returns a success response. To temporarily suspend scheduling, use SddpUpdateTaskStatus.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes the periodic recognition task for a specified OSS bucket and revokes the data security authorization for the bucket.</p>
     * 
     * @param request SddpDeleteTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpDeleteTaskResponse
     */
    public SddpDeleteTaskResponse sddpDeleteTaskWithOptions(SddpDeleteTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpDeleteTask"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpDeleteTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deleting a task also clears associated subtasks and execution records. If the bucket does not have a corresponding task, the API operation still returns a success response. To temporarily suspend scheduling, use SddpUpdateTaskStatus.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes the periodic recognition task for a specified OSS bucket and revokes the data security authorization for the bucket.</p>
     * 
     * @param request SddpDeleteTaskRequest
     * @return SddpDeleteTaskResponse
     */
    public SddpDeleteTaskResponse sddpDeleteTask(SddpDeleteTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpDeleteTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When submitting a task, specify BucketRegionId, BucketName, and ObjectKey, and omit ResultId. Save the returned ResultId and call this operation to query the results by using the same account, region, bucket, and object name. You can continue to query the results when State is PROCESSING, read Result when State is SUCCESS, and read ErrorMessage when State is FAILED. Result status records are retained for 24 hours.</p>
     * 
     * <b>summary</b> : 
     * <p>Initiates an asynchronous commit for sensitive data recognition on a specified OSS object, or queries the recognition results of a previous commit by result ID.</p>
     * 
     * @param request SddpDetectOssObjectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpDetectOssObjectResponse
     */
    public SddpDetectOssObjectResponse sddpDetectOssObjectWithOptions(SddpDetectOssObjectRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpDetectOssObject"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpDetectOssObjectResponse());
    }

    /**
     * <b>description</b> :
     * <p>When submitting a task, specify BucketRegionId, BucketName, and ObjectKey, and omit ResultId. Save the returned ResultId and call this operation to query the results by using the same account, region, bucket, and object name. You can continue to query the results when State is PROCESSING, read Result when State is SUCCESS, and read ErrorMessage when State is FAILED. Result status records are retained for 24 hours.</p>
     * 
     * <b>summary</b> : 
     * <p>Initiates an asynchronous commit for sensitive data recognition on a specified OSS object, or queries the recognition results of a previous commit by result ID.</p>
     * 
     * @param request SddpDetectOssObjectRequest
     * @return SddpDetectOssObjectResponse
     */
    public SddpDetectOssObjectResponse sddpDetectOssObject(SddpDetectOssObjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpDetectOssObjectWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation queries bucket metadata from OSS by using a service-linked role. Use the returned RegionId to call subsequent recognition tasks or dashboard operations.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the name and actual region of a specified OSS bucket in the current account.</p>
     * 
     * @param request SddpGetBucketInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpGetBucketInfoResponse
     */
    public SddpGetBucketInfoResponse sddpGetBucketInfoWithOptions(SddpGetBucketInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpGetBucketInfo"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpGetBucketInfoResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation queries bucket metadata from OSS by using a service-linked role. Use the returned RegionId to call subsequent recognition tasks or dashboard operations.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the name and actual region of a specified OSS bucket in the current account.</p>
     * 
     * @param request SddpGetBucketInfoRequest
     * @return SddpGetBucketInfoResponse
     */
    public SddpGetBucketInfoResponse sddpGetBucketInfo(SddpGetBucketInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpGetBucketInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calculated based on the OSS recognition results in the specified region, where each object is subject to its latest recognition result. Usage is calculated in UTC+8, comparing the cumulative usage of the current month with that of the previous full calendar month. The unit of textDetectSize is bytes, and the units of aiTextUsed and aiImageUsed are the number of calls. If available is false, the usage data is temporarily unavailable.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the recognition summary of a specified OSS bucket, including the number of objects, sensitive data, rule hits, model tags, and scan usage.</p>
     * 
     * @param request SddpGetBucketStatisticsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpGetBucketStatisticsResponse
     */
    public SddpGetBucketStatisticsResponse sddpGetBucketStatisticsWithOptions(SddpGetBucketStatisticsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.asyncQuery)) {
            query.put("AsyncQuery", request.asyncQuery);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpGetBucketStatistics"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpGetBucketStatisticsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calculated based on the OSS recognition results in the specified region, where each object is subject to its latest recognition result. Usage is calculated in UTC+8, comparing the cumulative usage of the current month with that of the previous full calendar month. The unit of textDetectSize is bytes, and the units of aiTextUsed and aiImageUsed are the number of calls. If available is false, the usage data is temporarily unavailable.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the recognition summary of a specified OSS bucket, including the number of objects, sensitive data, rule hits, model tags, and scan usage.</p>
     * 
     * @param request SddpGetBucketStatisticsRequest
     * @return SddpGetBucketStatisticsResponse
     */
    public SddpGetBucketStatisticsResponse sddpGetBucketStatistics(SddpGetBucketStatisticsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpGetBucketStatisticsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calculates data based on OSS recognition results in the specified region. Each object is evaluated based on its latest recognition result. The aggregation scope is the specified region. Usage is calculated in UTC+8, comparing the cumulative usage of the current month with that of the previous full calendar month. The unit of textDetectSize is bytes. The units of aiTextUsed and aiImageUsed are API calls. If available is false, usage data is temporarily unavailable.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the OSS recognition overview for a specified region of the current account, including asset counts, rule hits, file categorization, trends, and recognition usage.</p>
     * 
     * @param request SddpGetDataDashboardRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpGetDataDashboardResponse
     */
    public SddpGetDataDashboardResponse sddpGetDataDashboardWithOptions(SddpGetDataDashboardRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.asyncQuery)) {
            query.put("AsyncQuery", request.asyncQuery);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpGetDataDashboard"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpGetDataDashboardResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calculates data based on OSS recognition results in the specified region. Each object is evaluated based on its latest recognition result. The aggregation scope is the specified region. Usage is calculated in UTC+8, comparing the cumulative usage of the current month with that of the previous full calendar month. The unit of textDetectSize is bytes. The units of aiTextUsed and aiImageUsed are API calls. If available is false, usage data is temporarily unavailable.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the OSS recognition overview for a specified region of the current account, including asset counts, rule hits, file categorization, trends, and recognition usage.</p>
     * 
     * @param request SddpGetDataDashboardRequest
     * @return SddpGetDataDashboardResponse
     */
    public SddpGetDataDashboardResponse sddpGetDataDashboard(SddpGetDataDashboardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpGetDataDashboardWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can obtain the object name by calling SddpListObjects. This operation reads existing results. To submit a new single-file recognition task, call SddpDetectOssObject.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of rule hits in the latest recognition result of a specified OSS object.</p>
     * 
     * @param request SddpGetObjectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpGetObjectResponse
     */
    public SddpGetObjectResponse sddpGetObjectWithOptions(SddpGetObjectRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.objectName)) {
            query.put("ObjectName", request.objectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpGetObject"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpGetObjectResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can obtain the object name by calling SddpListObjects. This operation reads existing results. To submit a new single-file recognition task, call SddpDetectOssObject.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of rule hits in the latest recognition result of a specified OSS object.</p>
     * 
     * @param request SddpGetObjectRequest
     * @return SddpGetObjectResponse
     */
    public SddpGetObjectResponse sddpGetObject(SddpGetObjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpGetObjectWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Locates a recognition task by region and bucket. If no corresponding task is created, the task details are empty. If an ID is provided, it must match the task of the specified bucket.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the configuration and last run time of a recognition task for a specified OSS bucket.</p>
     * 
     * @param request SddpGetTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpGetTaskResponse
     */
    public SddpGetTaskResponse sddpGetTaskWithOptions(SddpGetTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpGetTask"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpGetTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Locates a recognition task by region and bucket. If no corresponding task is created, the task details are empty. If an ID is provided, it must match the task of the specified bucket.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the configuration and last run time of a recognition task for a specified OSS bucket.</p>
     * 
     * @param request SddpGetTaskRequest
     * @return SddpGetTaskResponse
     */
    public SddpGetTaskResponse sddpGetTask(SddpGetTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpGetTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Returns the categories and recognition models in the fixed OSS template. You can call SddpUpdateTemplateRuleStatus by using a model ID to modify the model switch or the AI recognition switch.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the categories, recognition models, and model switches of the built-in new national standard recognition template for OSS for the current account.</p>
     * 
     * @param request SddpGetTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpGetTemplateResponse
     */
    public SddpGetTemplateResponse sddpGetTemplateWithOptions(SddpGetTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpGetTemplate"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpGetTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <p>Returns the categories and recognition models in the fixed OSS template. You can call SddpUpdateTemplateRuleStatus by using a model ID to modify the model switch or the AI recognition switch.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the categories, recognition models, and model switches of the built-in new national standard recognition template for OSS for the current account.</p>
     * 
     * @param request SddpGetTemplateRequest
     * @return SddpGetTemplateResponse
     */
    public SddpGetTemplateResponse sddpGetTemplate(SddpGetTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpGetTemplateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The authorization status is based on whether an OSS identification task exists for the bucket. Paused tasks still retain authorization. For newly created buckets, you can call SddpSyncAssets to trigger asset synchronization and then query the synchronized records.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query of OSS buckets that have been synchronized in a specified region and filters the results by name and Data Security Center authorization status.</p>
     * 
     * @param request SddpListBucketStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpListBucketStatusResponse
     */
    public SddpListBucketStatusResponse sddpListBucketStatusWithOptions(SddpListBucketStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authStatus)) {
            query.put("AuthStatus", request.authStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpListBucketStatus"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpListBucketStatusResponse());
    }

    /**
     * <b>description</b> :
     * <p>The authorization status is based on whether an OSS identification task exists for the bucket. Paused tasks still retain authorization. For newly created buckets, you can call SddpSyncAssets to trigger asset synchronization and then query the synchronized records.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query of OSS buckets that have been synchronized in a specified region and filters the results by name and Data Security Center authorization status.</p>
     * 
     * @param request SddpListBucketStatusRequest
     * @return SddpListBucketStatusResponse
     */
    public SddpListBucketStatusResponse sddpListBucketStatus(SddpListBucketStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpListBucketStatusWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calculates based on the OSS recognition results in the specified region. Each object is subject to its latest recognition result. Filters are applied after aggregation by bucket. The pagination offset, which is calculated by subtracting 1 from CurrentPage and then multiplying by PageSize, must not exceed 1,000,000.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve OSS buckets that have recognition results in a specified region, including the number of objects, the highest risk level, and the latest scan time.</p>
     * 
     * @param request SddpListDashboardBucketsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpListDashboardBucketsResponse
     */
    public SddpListDashboardBucketsResponse sddpListDashboardBucketsWithOptions(SddpListDashboardBucketsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.asyncQuery)) {
            query.put("AsyncQuery", request.asyncQuery);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevels)) {
            query.put("RiskLevels", request.riskLevels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpListDashboardBuckets"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpListDashboardBucketsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calculates based on the OSS recognition results in the specified region. Each object is subject to its latest recognition result. Filters are applied after aggregation by bucket. The pagination offset, which is calculated by subtracting 1 from CurrentPage and then multiplying by PageSize, must not exceed 1,000,000.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve OSS buckets that have recognition results in a specified region, including the number of objects, the highest risk level, and the latest scan time.</p>
     * 
     * @param request SddpListDashboardBucketsRequest
     * @return SddpListDashboardBucketsResponse
     */
    public SddpListDashboardBucketsResponse sddpListDashboardBuckets(SddpListDashboardBucketsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpListDashboardBucketsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Use the returned Code as the FileCategoryCode for SddpListObjects to filter objects by file category.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the file category codes and names that can be used to filter OSS object recognition results.</p>
     * 
     * @param request SddpListFileCategoriesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpListFileCategoriesResponse
     */
    public SddpListFileCategoriesResponse sddpListFileCategoriesWithOptions(SddpListFileCategoriesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpListFileCategories"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpListFileCategoriesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Use the returned Code as the FileCategoryCode for SddpListObjects to filter objects by file category.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the file category codes and names that can be used to filter OSS object recognition results.</p>
     * 
     * @param request SddpListFileCategoriesRequest
     * @return SddpListFileCategoriesResponse
     */
    public SddpListFileCategoriesResponse sddpListFileCategories(SddpListFileCategoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpListFileCategoriesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The results are calculated based on the OSS recognition results in the specified region. For each object, the latest recognition result prevails. If no sort field is specified, the results are sorted in descending order by scan time. Objects with the same scan time are sorted in ascending order by object name. If Truncated is true, you can add 1 to CurrentPage to query the next page. The pagination offset, which is calculated by subtracting 1 from CurrentPage and then multiplying the result by PageSize, must not exceed 1,000,000.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query on the object recognition results of a specified Object Storage Service (OSS) bucket. Supports paging. You can filter the results by object name, risk level, rule, or file categorization.</p>
     * 
     * @param request SddpListObjectsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpListObjectsResponse
     */
    public SddpListObjectsResponse sddpListObjectsWithOptions(SddpListObjectsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileCategoryCode)) {
            query.put("FileCategoryCode", request.fileCategoryCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskLevels)) {
            query.put("RiskLevels", request.riskLevels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleIds)) {
            query.put("RuleIds", request.ruleIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpListObjects"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpListObjectsResponse());
    }

    /**
     * <b>description</b> :
     * <p>The results are calculated based on the OSS recognition results in the specified region. For each object, the latest recognition result prevails. If no sort field is specified, the results are sorted in descending order by scan time. Objects with the same scan time are sorted in ascending order by object name. If Truncated is true, you can add 1 to CurrentPage to query the next page. The pagination offset, which is calculated by subtracting 1 from CurrentPage and then multiplying the result by PageSize, must not exceed 1,000,000.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query on the object recognition results of a specified Object Storage Service (OSS) bucket. Supports paging. You can filter the results by object name, risk level, rule, or file categorization.</p>
     * 
     * @param request SddpListObjectsRequest
     * @return SddpListObjectsResponse
     */
    public SddpListObjectsResponse sddpListObjects(SddpListObjectsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpListObjectsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Results are sorted in descending order by bucket count. If the bucket count is the same, results are sorted in ascending order by region ID. Regions without synchronized asset records are not included in the results.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the regions where OSS assets of the current account are synchronized, and the number of buckets in each region.</p>
     * 
     * @param request SddpListRegionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpListRegionResponse
     */
    public SddpListRegionResponse sddpListRegionWithOptions(SddpListRegionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpListRegion"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpListRegionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Results are sorted in descending order by bucket count. If the bucket count is the same, results are sorted in ascending order by region ID. Regions without synchronized asset records are not included in the results.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the regions where OSS assets of the current account are synchronized, and the number of buckets in each region.</p>
     * 
     * @param request SddpListRegionRequest
     * @return SddpListRegionResponse
     */
    public SddpListRegionResponse sddpListRegion(SddpListRegionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpListRegionWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries OSS epoch identification nodes in a specified region by paging. You can filter the results by node name.</p>
     * 
     * @param request SddpListTasksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpListTasksResponse
     */
    public SddpListTasksResponse sddpListTasksWithOptions(SddpListTasksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpListTasks"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpListTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries OSS epoch identification nodes in a specified region by paging. You can filter the results by node name.</p>
     * 
     * @param request SddpListTasksRequest
     * @return SddpListTasksResponse
     */
    public SddpListTasksResponse sddpListTasks(SddpListTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpListTasksWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The bucket must have an existing identification task. The request must include the complete periodic configuration and scan scope. To pause or resume the task, call SddpUpdateTaskStatus.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the periodic identification task for a specified OSS bucket, including the scheduling cycle, scan scope, and scan concurrency.</p>
     * 
     * @param request SddpModifyTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpModifyTaskResponse
     */
    public SddpModifyTaskResponse sddpModifyTaskWithOptions(SddpModifyTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.concurrency)) {
            query.put("Concurrency", request.concurrency);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.incrementScan)) {
            query.put("IncrementScan", request.incrementScan);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instantlyScan)) {
            query.put("InstantlyScan", request.instantlyScan);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scanPeriodConfig)) {
            query.put("ScanPeriodConfig", request.scanPeriodConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.unStructIdentifyRange)) {
            query.put("UnStructIdentifyRange", request.unStructIdentifyRange);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpModifyTask"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpModifyTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>The bucket must have an existing identification task. The request must include the complete periodic configuration and scan scope. To pause or resume the task, call SddpUpdateTaskStatus.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the periodic identification task for a specified OSS bucket, including the scheduling cycle, scan scope, and scan concurrency.</p>
     * 
     * @param request SddpModifyTaskRequest
     * @return SddpModifyTaskResponse
     */
    public SddpModifyTaskResponse sddpModifyTask(SddpModifyTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpModifyTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Accepted indicates that the synchronization request is accepted. You can call SddpListRegion to view the regions of existing assets, and then call SddpListBucketStatus to query the buckets in each region.</p>
     * 
     * <b>summary</b> : 
     * <p>Triggers asynchronous OSS bucket asset synchronization for the current account. You can query the synchronized asset records after the request is accepted.</p>
     * 
     * @param request SddpSyncAssetsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpSyncAssetsResponse
     */
    public SddpSyncAssetsResponse sddpSyncAssetsWithOptions(SddpSyncAssetsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpSyncAssets"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpSyncAssetsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Accepted indicates that the synchronization request is accepted. You can call SddpListRegion to view the regions of existing assets, and then call SddpListBucketStatus to query the buckets in each region.</p>
     * 
     * <b>summary</b> : 
     * <p>Triggers asynchronous OSS bucket asset synchronization for the current account. You can query the synchronized asset records after the request is accepted.</p>
     * 
     * @param request SddpSyncAssetsRequest
     * @return SddpSyncAssetsResponse
     */
    public SddpSyncAssetsResponse sddpSyncAssets(SddpSyncAssetsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpSyncAssetsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Pausing prevents subsequent periodic runs and stops subtasks that are still being created or running. After resumption, subsequent tasks continue to be scheduled based on the original cycle.</p>
     * 
     * <b>summary</b> : 
     * <p>Pauses or resumes the periodic recognition task for a specified OSS bucket.</p>
     * 
     * @param request SddpUpdateTaskStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpUpdateTaskStatusResponse
     */
    public SddpUpdateTaskStatusResponse sddpUpdateTaskStatusWithOptions(SddpUpdateTaskStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegionId)) {
            query.put("BucketRegionId", request.bucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpUpdateTaskStatus"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpUpdateTaskStatusResponse());
    }

    /**
     * <b>description</b> :
     * <p>Pausing prevents subsequent periodic runs and stops subtasks that are still being created or running. After resumption, subsequent tasks continue to be scheduled based on the original cycle.</p>
     * 
     * <b>summary</b> : 
     * <p>Pauses or resumes the periodic recognition task for a specified OSS bucket.</p>
     * 
     * @param request SddpUpdateTaskStatusRequest
     * @return SddpUpdateTaskStatusResponse
     */
    public SddpUpdateTaskStatusResponse sddpUpdateTaskStatus(SddpUpdateTaskStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpUpdateTaskStatusWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Call SddpGetTemplate to obtain the model ID whose CategoryType is 1. You must specify at least one of Status and LlmStatus. If you specify only one of them, the other switch retains its existing setting.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the model switch or AI recognition switch for a specified recognition model in the built-in new national standard template for OSS for the current account.</p>
     * 
     * @param request SddpUpdateTemplateRuleStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SddpUpdateTemplateRuleStatusResponse
     */
    public SddpUpdateTemplateRuleStatusResponse sddpUpdateTemplateRuleStatusWithOptions(SddpUpdateTemplateRuleStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lang)) {
            query.put("Lang", request.lang);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.llmStatus)) {
            query.put("LlmStatus", request.llmStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SddpUpdateTemplateRuleStatus"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SddpUpdateTemplateRuleStatusResponse());
    }

    /**
     * <b>description</b> :
     * <p>Call SddpGetTemplate to obtain the model ID whose CategoryType is 1. You must specify at least one of Status and LlmStatus. If you specify only one of them, the other switch retains its existing setting.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the model switch or AI recognition switch for a specified recognition model in the built-in new national standard template for OSS for the current account.</p>
     * 
     * @param request SddpUpdateTemplateRuleStatusRequest
     * @return SddpUpdateTemplateRuleStatusResponse
     */
    public SddpUpdateTemplateRuleStatusResponse sddpUpdateTemplateRuleStatus(SddpUpdateTemplateRuleStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sddpUpdateTemplateRuleStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades the Sensitive Data Protection version.</p>
     * 
     * @param request UpgradeSddpVersionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpgradeSddpVersionResponse
     */
    public UpgradeSddpVersionResponse upgradeSddpVersionWithOptions(UpgradeSddpVersionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossVersion)) {
            query.put("OssVersion", request.ossVersion);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpgradeSddpVersion"),
            new TeaPair("version", "2024-02-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpgradeSddpVersionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades the Sensitive Data Protection version.</p>
     * 
     * @param request UpgradeSddpVersionRequest
     * @return UpgradeSddpVersionResponse
     */
    public UpgradeSddpVersionResponse upgradeSddpVersion(UpgradeSddpVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.upgradeSddpVersionWithOptions(request, runtime);
    }
}
