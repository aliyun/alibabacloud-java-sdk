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
        this._endpointRule = "";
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
     * <p>MediaIds 可为空列表；最多 100 个。不可见、无效或已删除的媒资进入 IgnoredList，不代表整次请求失败。 水印功能启用且有记录时，POP 保留原始媒资/原始 MediaId，并可能附加 Watermark 状态与可用水印信息；无记录或未启用时不出现 Watermark。GetCreativeJob 的 Watermark 仅含状态/媒资 ID/错误，不交付 URL。</p>
     * 
     * <b>summary</b> : 
     * <p>批量查询媒资详情并列出忽略项</p>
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
     * <p>MediaIds 可为空列表；最多 100 个。不可见、无效或已删除的媒资进入 IgnoredList，不代表整次请求失败。 水印功能启用且有记录时，POP 保留原始媒资/原始 MediaId，并可能附加 Watermark 状态与可用水印信息；无记录或未启用时不出现 Watermark。GetCreativeJob 的 Watermark 仅含状态/媒资 ID/错误，不交付 URL。</p>
     * 
     * <b>summary</b> : 
     * <p>批量查询媒资详情并列出忽略项</p>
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
     * <p>必须先完成实际 OSS 上传。服务端验证文件并登记媒资；成功返回不等于所有异步媒资处理已完成。</p>
     * 
     * <b>summary</b> : 
     * <p>确认直传文件并登记上传媒资</p>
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
     * <p>必须先完成实际 OSS 上传。服务端验证文件并登记媒资；成功返回不等于所有异步媒资处理已完成。</p>
     * 
     * <b>summary</b> : 
     * <p>确认直传文件并登记上传媒资</p>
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
     * <p>只返回临时上传凭证及 UploadRecordId，不代表文件已上传。前端/客户端直传完成后调用 ConfirmUpload。响应含临时 AK/SK/STS，沿用旧包 responseLog=false。</p>
     * 
     * <b>summary</b> : 
     * <p>申请文件直传 OSS 的临时凭证</p>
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
     * <p>只返回临时上传凭证及 UploadRecordId，不代表文件已上传。前端/客户端直传完成后调用 ConfirmUpload。响应含临时 AK/SK/STS，沿用旧包 responseLog=false。</p>
     * 
     * <b>summary</b> : 
     * <p>申请文件直传 OSS 的临时凭证</p>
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
     * <p>按 ID 查询详情；不存在或不可访问时 ResourceNotFound。与列表查询不同，不能以列表曾出现推断详情必然存在。 水印功能启用且有记录时，POP 保留原始媒资/原始 MediaId，并可能附加 Watermark 状态与可用水印信息；无记录或未启用时不出现 Watermark。GetCreativeJob 的 Watermark 仅含状态/媒资 ID/错误，不交付 URL。</p>
     * 
     * <b>summary</b> : 
     * <p>查询单个媒资详细信息</p>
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
     * <p>按 ID 查询详情；不存在或不可访问时 ResourceNotFound。与列表查询不同，不能以列表曾出现推断详情必然存在。 水印功能启用且有记录时，POP 保留原始媒资/原始 MediaId，并可能附加 Watermark 状态与可用水印信息；无记录或未启用时不出现 Watermark。GetCreativeJob 的 Watermark 仅含状态/媒资 ID/错误，不交付 URL。</p>
     * 
     * <b>summary</b> : 
     * <p>查询单个媒资详细信息</p>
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
     * <p>查询视频横竖屏转换任务。字段结构以本页契约为准；请求成功与异步业务成功需分别判断。</p>
     * 
     * <b>summary</b> : 
     * <p>查询视频横竖屏转换任务</p>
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
     * <p>查询视频横竖屏转换任务。字段结构以本页契约为准；请求成功与异步业务成功需分别判断。</p>
     * 
     * <b>summary</b> : 
     * <p>查询视频横竖屏转换任务</p>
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
     * <p>分页查询视频横竖屏转换任务。字段结构以本页契约为准；请求成功与异步业务成功需分别判断。</p>
     * 
     * <b>summary</b> : 
     * <p>分页查询视频横竖屏转换任务</p>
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
     * <p>分页查询视频横竖屏转换任务。字段结构以本页契约为准；请求成功与异步业务成功需分别判断。</p>
     * 
     * <b>summary</b> : 
     * <p>分页查询视频横竖屏转换任务</p>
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
     * <p>输入 MediaId，OutputWidth/OutputHeight 为必填正整数。UserData 不支持 NotifyAddress。任务完成后输出媒资仍应按媒资可用状态使用。</p>
     * 
     * <b>summary</b> : 
     * <p>提交视频智能横竖屏转换</p>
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
     * <p>输入 MediaId，OutputWidth/OutputHeight 为必填正整数。UserData 不支持 NotifyAddress。任务完成后输出媒资仍应按媒资可用状态使用。</p>
     * 
     * <b>summary</b> : 
     * <p>提交视频智能横竖屏转换</p>
     * 
     * @param request SubmitVideoAutoFlipJobRequest
     * @return SubmitVideoAutoFlipJobResponse
     */
    public SubmitVideoAutoFlipJobResponse submitVideoAutoFlipJob(SubmitVideoAutoFlipJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitVideoAutoFlipJobWithOptions(request, runtime);
    }
}
