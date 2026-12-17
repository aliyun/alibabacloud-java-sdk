// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022;

import com.aliyun.tea.*;
import com.aliyun.aiad20261022.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Aiad";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("cn-shanghai", "aiadinner-pre.cn-shanghai.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("aiad", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Queries up to 100 items at a time. If an empty array is passed, both MediaInfos and IgnoredList are empty. If some media assets are not found, deleted, inaccessible, or temporarily unavailable, their IDs may appear in IgnoredList, and the remaining visible results are returned as usual.
     * When the original asset is available and watermark processing information exists, the outer MediaId identifies the original asset, and Watermark.Status indicates whether the watermark is being processed, available, or failed. Read the file URL of the watermarked version only when the status is SUCCESS. File and cover URLs are temporary. Query them again after they expire.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of up to 100 media assets in a batch and lists the ignored items.</p>
     * 
     * @param tmpReq BatchGetMediaInfosRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchGetMediaInfosResponse
     */
    public BatchGetMediaInfosResponse batchGetMediaInfosWithOptions(BatchGetMediaInfosRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        BatchGetMediaInfosShrinkRequest request = new BatchGetMediaInfosShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.mediaIds)) {
            request.mediaIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.mediaIds, "MediaIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mediaIdsShrink)) {
            query.put("MediaIds", request.mediaIdsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchGetMediaInfos"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchGetMediaInfosResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries up to 100 items at a time. If an empty array is passed, both MediaInfos and IgnoredList are empty. If some media assets are not found, deleted, inaccessible, or temporarily unavailable, their IDs may appear in IgnoredList, and the remaining visible results are returned as usual.
     * When the original asset is available and watermark processing information exists, the outer MediaId identifies the original asset, and Watermark.Status indicates whether the watermark is being processed, available, or failed. Read the file URL of the watermarked version only when the status is SUCCESS. File and cover URLs are temporary. Query them again after they expire.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of up to 100 media assets in a batch and lists the ignored items.</p>
     * 
     * @param request BatchGetMediaInfosRequest
     * @return BatchGetMediaInfosResponse
     */
    public BatchGetMediaInfosResponse batchGetMediaInfos(BatchGetMediaInfosRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchGetMediaInfosWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>After you upload a file to OSS, confirm the upload by using the <code>UploadRecordId</code>. The media asset is available for use once it is ready.</p>
     * 
     * <b>summary</b> : 
     * <p>Confirms a directly uploaded file and registers the uploaded media asset.</p>
     * 
     * @param request ConfirmUploadRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ConfirmUploadResponse
     */
    public ConfirmUploadResponse confirmUploadWithOptions(ConfirmUploadRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.uploadRecordId)) {
            query.put("UploadRecordId", request.uploadRecordId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ConfirmUpload"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ConfirmUploadResponse());
    }

    /**
     * <b>description</b> :
     * <p>After you upload a file to OSS, confirm the upload by using the <code>UploadRecordId</code>. The media asset is available for use once it is ready.</p>
     * 
     * <b>summary</b> : 
     * <p>Confirms a directly uploaded file and registers the uploaded media asset.</p>
     * 
     * @param request ConfirmUploadRequest
     * @return ConfirmUploadResponse
     */
    public ConfirmUploadResponse confirmUpload(ConfirmUploadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.confirmUploadWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Use the temporary credentials provided by this operation to upload a file to OSS, and then call ConfirmUpload to confirm the upload.</p>
     * 
     * <b>summary</b> : 
     * <p>Obtains temporary credentials for uploading files directly to OSS.</p>
     * 
     * @param request CreateOssUploadRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOssUploadResponse
     */
    public CreateOssUploadResponse createOssUploadWithOptions(CreateOssUploadRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileExt)) {
            query.put("FileExt", request.fileExt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileName)) {
            query.put("FileName", request.fileName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileType)) {
            query.put("FileType", request.fileType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOssUpload"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateOssUploadResponse());
    }

    /**
     * <b>description</b> :
     * <p>Use the temporary credentials provided by this operation to upload a file to OSS, and then call ConfirmUpload to confirm the upload.</p>
     * 
     * <b>summary</b> : 
     * <p>Obtains temporary credentials for uploading files directly to OSS.</p>
     * 
     * @param request CreateOssUploadRequest
     * @return CreateOssUploadResponse
     */
    public CreateOssUploadResponse createOssUpload(CreateOssUploadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createOssUploadWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a task submitted by calling SubmitAiGenerationWithSuperResolutionJob.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the video generation parameters, super-resolution configurations, task status, and final video by task ID.</p>
     * 
     * @param request GetAiGenerationWithSuperResolutionJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiGenerationWithSuperResolutionJobResponse
     */
    public GetAiGenerationWithSuperResolutionJobResponse getAiGenerationWithSuperResolutionJobWithOptions(GetAiGenerationWithSuperResolutionJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.teamId)) {
            query.put("TeamId", request.teamId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.yikeLang)) {
            query.put("YikeLang", request.yikeLang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiGenerationWithSuperResolutionJob"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiGenerationWithSuperResolutionJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a task submitted by calling SubmitAiGenerationWithSuperResolutionJob.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the video generation parameters, super-resolution configurations, task status, and final video by task ID.</p>
     * 
     * @param request GetAiGenerationWithSuperResolutionJobRequest
     * @return GetAiGenerationWithSuperResolutionJobResponse
     */
    public GetAiGenerationWithSuperResolutionJobResponse getAiGenerationWithSuperResolutionJob(GetAiGenerationWithSuperResolutionJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAiGenerationWithSuperResolutionJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a specified media asset. Returns <code>ResourceNotFound</code> if the media asset does not exist or you do not have permission to access it.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a single media asset.</p>
     * 
     * @param request GetMediaInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMediaInfoResponse
     */
    public GetMediaInfoResponse getMediaInfoWithOptions(GetMediaInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mediaId)) {
            query.put("MediaId", request.mediaId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMediaInfo"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMediaInfoResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a specified media asset. Returns <code>ResourceNotFound</code> if the media asset does not exist or you do not have permission to access it.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a single media asset.</p>
     * 
     * @param request GetMediaInfoRequest
     * @return GetMediaInfoResponse
     */
    public GetMediaInfoResponse getMediaInfo(GetMediaInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getMediaInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the progress and output video of a video orientation conversion task by job ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries video orientation conversion tasks.</p>
     * 
     * @param request GetVideoAutoFlipJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoAutoFlipJobResponse
     */
    public GetVideoAutoFlipJobResponse getVideoAutoFlipJobWithOptions(GetVideoAutoFlipJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.yikeLang)) {
            query.put("YikeLang", request.yikeLang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoAutoFlipJob"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoAutoFlipJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the progress and output video of a video orientation conversion task by job ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries video orientation conversion tasks.</p>
     * 
     * @param request GetVideoAutoFlipJobRequest
     * @return GetVideoAutoFlipJobResponse
     */
    public GetVideoAutoFlipJobResponse getVideoAutoFlipJob(GetVideoAutoFlipJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoAutoFlipJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the video super-resolution processing progress and output video by job ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the super-resolution progress, processing parameters, and output video of an existing video by job ID.</p>
     * 
     * @param request GetVideoSuperResolutionJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoSuperResolutionJobResponse
     */
    public GetVideoSuperResolutionJobResponse getVideoSuperResolutionJobWithOptions(GetVideoSuperResolutionJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.teamId)) {
            query.put("TeamId", request.teamId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.yikeLang)) {
            query.put("YikeLang", request.yikeLang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoSuperResolutionJob"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoSuperResolutionJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the video super-resolution processing progress and output video by job ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the super-resolution progress, processing parameters, and output video of an existing video by job ID.</p>
     * 
     * @param request GetVideoSuperResolutionJobRequest
     * @return GetVideoSuperResolutionJobResponse
     */
    public GetVideoSuperResolutionJobResponse getVideoSuperResolutionJob(GetVideoSuperResolutionJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoSuperResolutionJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can filter tasks by multiple statuses simultaneously. To query only completed tasks, set Statuses to [&quot;Finished&quot;].</p>
     * 
     * <b>summary</b> : 
     * <p>Queries video generation and super-resolution tasks filtered by status and creation time, and returns the results in descending order of creation time.</p>
     * 
     * @param tmpReq ListAiGenerationWithSuperResolutionJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAiGenerationWithSuperResolutionJobResponse
     */
    public ListAiGenerationWithSuperResolutionJobResponse listAiGenerationWithSuperResolutionJobWithOptions(ListAiGenerationWithSuperResolutionJobRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListAiGenerationWithSuperResolutionJobShrinkRequest request = new ListAiGenerationWithSuperResolutionJobShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.statuses)) {
            request.statusesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.statuses, "Statuses", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statusesShrink)) {
            query.put("Statuses", request.statusesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.teamId)) {
            query.put("TeamId", request.teamId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.yikeLang)) {
            query.put("YikeLang", request.yikeLang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAiGenerationWithSuperResolutionJob"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAiGenerationWithSuperResolutionJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can filter tasks by multiple statuses simultaneously. To query only completed tasks, set Statuses to [&quot;Finished&quot;].</p>
     * 
     * <b>summary</b> : 
     * <p>Queries video generation and super-resolution tasks filtered by status and creation time, and returns the results in descending order of creation time.</p>
     * 
     * @param request ListAiGenerationWithSuperResolutionJobRequest
     * @return ListAiGenerationWithSuperResolutionJobResponse
     */
    public ListAiGenerationWithSuperResolutionJobResponse listAiGenerationWithSuperResolutionJob(ListAiGenerationWithSuperResolutionJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAiGenerationWithSuperResolutionJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Filters video landscape-to-portrait conversion tasks by status and returns the results by page.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query on video landscape-to-portrait transform nodes and returns the results with paging.</p>
     * 
     * @param request ListVideoAutoFlipJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListVideoAutoFlipJobResponse
     */
    public ListVideoAutoFlipJobResponse listVideoAutoFlipJobWithOptions(ListVideoAutoFlipJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.yikeLang)) {
            query.put("YikeLang", request.yikeLang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListVideoAutoFlipJob"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListVideoAutoFlipJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Filters video landscape-to-portrait conversion tasks by status and returns the results by page.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query on video landscape-to-portrait transform nodes and returns the results with paging.</p>
     * 
     * @param request ListVideoAutoFlipJobRequest
     * @return ListVideoAutoFlipJobResponse
     */
    public ListVideoAutoFlipJobResponse listVideoAutoFlipJob(ListVideoAutoFlipJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listVideoAutoFlipJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Filters video super resolution jobs by status and returns the results by paging.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries existing super resolution jobs by status with paging and returns them in descending order of creation time.</p>
     * 
     * @param request ListVideoSuperResolutionJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListVideoSuperResolutionJobResponse
     */
    public ListVideoSuperResolutionJobResponse listVideoSuperResolutionJobWithOptions(ListVideoSuperResolutionJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.teamId)) {
            query.put("TeamId", request.teamId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.yikeLang)) {
            query.put("YikeLang", request.yikeLang);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListVideoSuperResolutionJob"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListVideoSuperResolutionJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Filters video super resolution jobs by status and returns the results by paging.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries existing super resolution jobs by status with paging and returns them in descending order of creation time.</p>
     * 
     * @param request ListVideoSuperResolutionJobRequest
     * @return ListVideoSuperResolutionJobResponse
     */
    public ListVideoSuperResolutionJobResponse listVideoSuperResolutionJob(ListVideoSuperResolutionJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listVideoSuperResolutionJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Select a HappyWan or Wan 3.0 series model to generate the original video. Use Resolution to specify the resolution of the original video, and use SuperResolution.TargetResolution to specify the number of pixels for the short side of the final video.</p>
     * 
     * <b>summary</b> : 
     * <p>Generates a video based on a prompt and optional materials, and then applies Video Ultra HD super resolution to the video to a specified short-side resolution.</p>
     * 
     * @param tmpReq SubmitAiGenerationWithSuperResolutionJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitAiGenerationWithSuperResolutionJobResponse
     */
    public SubmitAiGenerationWithSuperResolutionJobResponse submitAiGenerationWithSuperResolutionJobWithOptions(SubmitAiGenerationWithSuperResolutionJobRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SubmitAiGenerationWithSuperResolutionJobShrinkRequest request = new SubmitAiGenerationWithSuperResolutionJobShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.inputAssets)) {
            request.inputAssetsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.inputAssets, "InputAssets", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.jobParams)) {
            request.jobParamsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.jobParams, "JobParams", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.superResolution)) {
            request.superResolutionShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.superResolution, "SuperResolution", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aspectRatio)) {
            query.put("AspectRatio", request.aspectRatio);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.duration)) {
            query.put("Duration", request.duration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputAssetsShrink)) {
            query.put("InputAssets", request.inputAssetsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobParamsShrink)) {
            query.put("JobParams", request.jobParamsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobType)) {
            query.put("JobType", request.jobType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            query.put("Prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resolution)) {
            query.put("Resolution", request.resolution);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.superResolutionShrink)) {
            query.put("SuperResolution", request.superResolutionShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitAiGenerationWithSuperResolutionJob"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitAiGenerationWithSuperResolutionJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Select a HappyWan or Wan 3.0 series model to generate the original video. Use Resolution to specify the resolution of the original video, and use SuperResolution.TargetResolution to specify the number of pixels for the short side of the final video.</p>
     * 
     * <b>summary</b> : 
     * <p>Generates a video based on a prompt and optional materials, and then applies Video Ultra HD super resolution to the video to a specified short-side resolution.</p>
     * 
     * @param request SubmitAiGenerationWithSuperResolutionJobRequest
     * @return SubmitAiGenerationWithSuperResolutionJobResponse
     */
    public SubmitAiGenerationWithSuperResolutionJobResponse submitAiGenerationWithSuperResolutionJob(SubmitAiGenerationWithSuperResolutionJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitAiGenerationWithSuperResolutionJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Specifies the source video and output dimensions. After the job is completed, you can use the returned media asset ID to query the video.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits an intelligent landscape-to-portrait video conversion job.</p>
     * 
     * @param request SubmitVideoAutoFlipJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitVideoAutoFlipJobResponse
     */
    public SubmitVideoAutoFlipJobResponse submitVideoAutoFlipJobWithOptions(SubmitVideoAutoFlipJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaId)) {
            query.put("MediaId", request.mediaId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outputHeight)) {
            query.put("OutputHeight", request.outputHeight);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outputWidth)) {
            query.put("OutputWidth", request.outputWidth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitVideoAutoFlipJob"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitVideoAutoFlipJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Specifies the source video and output dimensions. After the job is completed, you can use the returned media asset ID to query the video.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits an intelligent landscape-to-portrait video conversion job.</p>
     * 
     * @param request SubmitVideoAutoFlipJobRequest
     * @return SubmitVideoAutoFlipJobResponse
     */
    public SubmitVideoAutoFlipJobResponse submitVideoAutoFlipJob(SubmitVideoAutoFlipJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitVideoAutoFlipJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>By default, the short side of the output video is 1080 pixels and the algorithm is standard. If you select pro, you can specify the enhancement strength, which defaults to mid. If you select standard, omit Strength.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits a super-resolution task for a registered video and returns a task ID for querying the processing progress and the output video.</p>
     * 
     * @param request SubmitVideoSuperResolutionJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitVideoSuperResolutionJobResponse
     */
    public SubmitVideoSuperResolutionJobResponse submitVideoSuperResolutionJobWithOptions(SubmitVideoSuperResolutionJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.algoType)) {
            query.put("AlgoType", request.algoType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaId)) {
            query.put("MediaId", request.mediaId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.strength)) {
            query.put("Strength", request.strength);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetResolution)) {
            query.put("TargetResolution", request.targetResolution);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitVideoSuperResolutionJob"),
            new TeaPair("version", "2026-10-22"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitVideoSuperResolutionJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>By default, the short side of the output video is 1080 pixels and the algorithm is standard. If you select pro, you can specify the enhancement strength, which defaults to mid. If you select standard, omit Strength.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits a super-resolution task for a registered video and returns a task ID for querying the processing progress and the output video.</p>
     * 
     * @param request SubmitVideoSuperResolutionJobRequest
     * @return SubmitVideoSuperResolutionJobResponse
     */
    public SubmitVideoSuperResolutionJobResponse submitVideoSuperResolutionJob(SubmitVideoSuperResolutionJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitVideoSuperResolutionJobWithOptions(request, runtime);
    }
}
