// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930;

import com.aliyun.tea.*;
import com.aliyun.imm20200930.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "imm";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("cn-beijing-gov-1", "imm-vpc.cn-beijing-gov-1.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("imm", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/88317.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Make sure that the specified project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>The operation accepts JPG and PNG images with a maximum side length of 30,000 pixels and a total of up to 250 million pixels.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds mosaics, Gaussian blurs, or solid color shapes to blur one or more areas of an image for privacy protection and saves the output image to the specified path in Object Storage Service (OSS).</p>
     * 
     * @param tmpReq AddImageMosaicRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddImageMosaicResponse
     */
    public AddImageMosaicResponse addImageMosaicWithOptions(AddImageMosaicRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        AddImageMosaicShrinkRequest request = new AddImageMosaicShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.targets)) {
            request.targetsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.targets, "Targets", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.imageFormat)) {
            query.put("ImageFormat", request.imageFormat);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quality)) {
            query.put("Quality", request.quality);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetURI)) {
            query.put("TargetURI", request.targetURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetsShrink)) {
            query.put("Targets", request.targetsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddImageMosaic"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddImageMosaicResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/88317.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Make sure that the specified project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>The operation accepts JPG and PNG images with a maximum side length of 30,000 pixels and a total of up to 250 million pixels.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds mosaics, Gaussian blurs, or solid color shapes to blur one or more areas of an image for privacy protection and saves the output image to the specified path in Object Storage Service (OSS).</p>
     * 
     * @param request AddImageMosaicRequest
     * @return AddImageMosaicResponse
     */
    public AddImageMosaicResponse addImageMosaic(AddImageMosaicRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addImageMosaicWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds files to a story.</p>
     * 
     * @param tmpReq AddStoryFilesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddStoryFilesResponse
     */
    public AddStoryFilesResponse addStoryFilesWithOptions(AddStoryFilesRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        AddStoryFilesShrinkRequest request = new AddStoryFilesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.files)) {
            request.filesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.files, "Files", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            body.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filesShrink)) {
            body.put("Files", request.filesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            body.put("ObjectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddStoryFiles"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddStoryFilesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds files to a story.</p>
     * 
     * @param request AddStoryFilesRequest
     * @return AddStoryFilesResponse
     */
    public AddStoryFilesResponse addStoryFiles(AddStoryFilesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addStoryFilesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>To use data processing capabilities of IMM based on the x-oss-process parameter, you must bind an OSS bucket to an IMM project. For more information, see <a href="https://help.aliyun.com/document_detail/2391270.html">x-oss-process</a>.</li>
     * <li>Make sure that the specified project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Binds an Object Storage Service (OSS) bucket to the specified project. The binding enables you to use IMM features by using the x-oss-process parameter.</p>
     * 
     * @param request AttachOSSBucketRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AttachOSSBucketResponse
     */
    public AttachOSSBucketResponse attachOSSBucketWithOptions(AttachOSSBucketRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.OSSBucket)) {
            query.put("OSSBucket", request.OSSBucket);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AttachOSSBucket"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AttachOSSBucketResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>To use data processing capabilities of IMM based on the x-oss-process parameter, you must bind an OSS bucket to an IMM project. For more information, see <a href="https://help.aliyun.com/document_detail/2391270.html">x-oss-process</a>.</li>
     * <li>Make sure that the specified project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Binds an Object Storage Service (OSS) bucket to the specified project. The binding enables you to use IMM features by using the x-oss-process parameter.</p>
     * 
     * @param request AttachOSSBucketRequest
     * @return AttachOSSBucketResponse
     */
    public AttachOSSBucketResponse attachOSSBucket(AttachOSSBucketRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.attachOSSBucketWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>A successful deletion message is returned regardless of whether the metadata of the file exists in the dataset.<blockquote>
     * </blockquote>
     * </li>
     * <li>If you delete the metadata of a file from a dataset, the file stored in Object Storage Service (OSS) or Photo and Drive Service is <strong>not</strong> deleted. If you want to delete the file, use the operations provided by OSS or Photo and Drive Service.</li>
     * <li>Metadata deletion affects existing face groups and stories but does not affect existing spatiotemporal groups.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes the metadata of multiple files from a dataset.</p>
     * 
     * @param tmpReq BatchDeleteFileMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchDeleteFileMetaResponse
     */
    public BatchDeleteFileMetaResponse batchDeleteFileMetaWithOptions(BatchDeleteFileMetaRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        BatchDeleteFileMetaShrinkRequest request = new BatchDeleteFileMetaShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.URIs)) {
            request.URIsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.URIs, "URIs", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.URIsShrink)) {
            query.put("URIs", request.URIsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchDeleteFileMeta"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchDeleteFileMetaResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>A successful deletion message is returned regardless of whether the metadata of the file exists in the dataset.<blockquote>
     * </blockquote>
     * </li>
     * <li>If you delete the metadata of a file from a dataset, the file stored in Object Storage Service (OSS) or Photo and Drive Service is <strong>not</strong> deleted. If you want to delete the file, use the operations provided by OSS or Photo and Drive Service.</li>
     * <li>Metadata deletion affects existing face groups and stories but does not affect existing spatiotemporal groups.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes the metadata of multiple files from a dataset.</p>
     * 
     * @param request BatchDeleteFileMetaRequest
     * @return BatchDeleteFileMetaResponse
     */
    public BatchDeleteFileMetaResponse batchDeleteFileMeta(BatchDeleteFileMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchDeleteFileMetaWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves multiple figure clusters and their information.</p>
     * 
     * @param tmpReq BatchGetFigureClusterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchGetFigureClusterResponse
     */
    public BatchGetFigureClusterResponse batchGetFigureClusterWithOptions(BatchGetFigureClusterRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        BatchGetFigureClusterShrinkRequest request = new BatchGetFigureClusterShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.objectIds)) {
            request.objectIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.objectIds, "ObjectIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectIdsShrink)) {
            query.put("ObjectIds", request.objectIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchGetFigureCluster"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchGetFigureClusterResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves multiple figure clusters and their information.</p>
     * 
     * @param request BatchGetFigureClusterRequest
     * @return BatchGetFigureClusterResponse
     */
    public BatchGetFigureClusterResponse batchGetFigureCluster(BatchGetFigureClusterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchGetFigureClusterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed the files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The response is only an example. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the retrieved file metadata may differ from the example. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the metadata of multiple indexed files in a dataset.</p>
     * 
     * @param tmpReq BatchGetFileMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchGetFileMetaResponse
     */
    public BatchGetFileMetaResponse batchGetFileMetaWithOptions(BatchGetFileMetaRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        BatchGetFileMetaShrinkRequest request = new BatchGetFileMetaShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.URIs)) {
            request.URIsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.URIs, "URIs", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.withFields)) {
            request.withFieldsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.withFields, "WithFields", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.URIsShrink)) {
            query.put("URIs", request.URIsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withFieldsShrink)) {
            query.put("WithFields", request.withFieldsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchGetFileMeta"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchGetFileMetaResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed the files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The response is only an example. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the retrieved file metadata may differ from the example. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the metadata of multiple indexed files in a dataset.</p>
     * 
     * @param request BatchGetFileMetaRequest
     * @return BatchGetFileMetaResponse
     */
    public BatchGetFileMetaResponse batchGetFileMeta(BatchGetFileMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchGetFileMetaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this API, review the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>For a list of supported data processing tasks, see <a href="https://help.aliyun.com/document_detail/466304.html">Define a workflow</a>.</li>
     * <li>The files to be indexed are subject to limits on their total number and size. For more information about dataset limits, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>. For information about how to create a dataset, see the parameter descriptions.</li>
     * <li>For information about the regions that support file indexing, see the dataset and index information in <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>This operation performs a batch index of object metadata by processing input files for tasks such as label detection, face detection, and location detection. The object metadata is then indexed into a dataset to support various data retrieval methods.</p>
     * 
     * @param tmpReq BatchIndexFileMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchIndexFileMetaResponse
     */
    public BatchIndexFileMetaResponse batchIndexFileMetaWithOptions(BatchIndexFileMetaRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        BatchIndexFileMetaShrinkRequest request = new BatchIndexFileMetaShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.files)) {
            request.filesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.files, "Files", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filesShrink)) {
            query.put("Files", request.filesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchIndexFileMeta"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchIndexFileMetaResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this API, review the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>For a list of supported data processing tasks, see <a href="https://help.aliyun.com/document_detail/466304.html">Define a workflow</a>.</li>
     * <li>The files to be indexed are subject to limits on their total number and size. For more information about dataset limits, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>. For information about how to create a dataset, see the parameter descriptions.</li>
     * <li>For information about the regions that support file indexing, see the dataset and index information in <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>This operation performs a batch index of object metadata by processing input files for tasks such as label detection, face detection, and location detection. The object metadata is then indexed into a dataset to support various data retrieval methods.</p>
     * 
     * @param request BatchIndexFileMetaRequest
     * @return BatchIndexFileMetaResponse
     */
    public BatchIndexFileMetaResponse batchIndexFileMeta(BatchIndexFileMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchIndexFileMetaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>You cannot call this operation to update all metadata. You can update only metadata fields such as CustomLabels, CustomId, and Figures. For more information, see the &quot;Request parameters&quot; section of this topic.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates some metadata items of files indexed into a dataset.</p>
     * 
     * @param tmpReq BatchUpdateFileMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchUpdateFileMetaResponse
     */
    public BatchUpdateFileMetaResponse batchUpdateFileMetaWithOptions(BatchUpdateFileMetaRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        BatchUpdateFileMetaShrinkRequest request = new BatchUpdateFileMetaShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.files)) {
            request.filesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.files, "Files", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filesShrink)) {
            query.put("Files", request.filesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchUpdateFileMeta"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchUpdateFileMetaResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>You cannot call this operation to update all metadata. You can update only metadata fields such as CustomLabels, CustomId, and Figures. For more information, see the &quot;Request parameters&quot; section of this topic.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates some metadata items of files indexed into a dataset.</p>
     * 
     * @param request BatchUpdateFileMetaRequest
     * @return BatchUpdateFileMetaResponse
     */
    public BatchUpdateFileMetaResponse batchUpdateFileMeta(BatchUpdateFileMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchUpdateFileMetaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/88317.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>For the input image, only the face with the largest face frame in the image is used for face comparison. The face frame detection result is consistent with the responses of the <a href="https://help.aliyun.com/document_detail/478213.html">DetectImageFaces</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Compares the similarity of the largest faces in two images. The largest face refers to the largest face frame in an image after face detection.</p>
     * 
     * @param tmpReq CompareImageFacesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CompareImageFacesResponse
     */
    public CompareImageFacesResponse compareImageFacesWithOptions(CompareImageFacesRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CompareImageFacesShrinkRequest request = new CompareImageFacesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.source)) {
            request.sourceShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.source, "Source", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceShrink)) {
            query.put("Source", request.sourceShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CompareImageFaces"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CompareImageFacesResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/88317.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>For the input image, only the face with the largest face frame in the image is used for face comparison. The face frame detection result is consistent with the responses of the <a href="https://help.aliyun.com/document_detail/478213.html">DetectImageFaces</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Compares the similarity of the largest faces in two images. The largest face refers to the largest face frame in an image after face detection.</p>
     * 
     * @param request CompareImageFacesRequest
     * @return CompareImageFacesResponse
     */
    public CompareImageFacesResponse compareImageFaces(CompareImageFacesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.compareImageFacesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/help/en/imm/product-overview/billable-items">pricing</a> of Intelligent Media Management.</li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-createbinding">CreateBinding</a>) or active indexing (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-indexfilemeta">IndexFileMeta</a> or <a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-batchindexfilemeta">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are for reference only. Depending on the <a href="https://www.alibabacloud.com/help/en/imm/user-guide/workflow-templates-and-operators">workflow template configurations</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, search for the DingTalk group ID 21714099 in DingTalk to join the group and provide feedback.</li>
     * </ul>
     * <h3>Limits</h3>
     * <ul>
     * <li>The maximum length of the conversation history is 100 messages, including user and assistant messages.</li>
     * <li>The length of each message cannot exceed 1,000 Chinese characters.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Generates question and answer content in conversations for the AI assistant and provides relevant answers based on context.</p>
     * 
     * @param tmpReq ContextualAnswerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ContextualAnswerResponse
     */
    public ContextualAnswerResponse contextualAnswerWithOptions(ContextualAnswerRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ContextualAnswerShrinkRequest request = new ContextualAnswerShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.files)) {
            request.filesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.files, "Files", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.messages)) {
            request.messagesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.messages, "Messages", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filesShrink)) {
            body.put("Files", request.filesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messagesShrink)) {
            body.put("Messages", request.messagesShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ContextualAnswer"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ContextualAnswerResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/help/en/imm/product-overview/billable-items">pricing</a> of Intelligent Media Management.</li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-createbinding">CreateBinding</a>) or active indexing (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-indexfilemeta">IndexFileMeta</a> or <a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-batchindexfilemeta">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are for reference only. Depending on the <a href="https://www.alibabacloud.com/help/en/imm/user-guide/workflow-templates-and-operators">workflow template configurations</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, search for the DingTalk group ID 21714099 in DingTalk to join the group and provide feedback.</li>
     * </ul>
     * <h3>Limits</h3>
     * <ul>
     * <li>The maximum length of the conversation history is 100 messages, including user and assistant messages.</li>
     * <li>The length of each message cannot exceed 1,000 Chinese characters.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Generates question and answer content in conversations for the AI assistant and provides relevant answers based on context.</p>
     * 
     * @param request ContextualAnswerRequest
     * @return ContextualAnswerResponse
     */
    public ContextualAnswerResponse contextualAnswer(ContextualAnswerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.contextualAnswerWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li>Make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/help/en/imm/product-overview/billable-items">pricing</a> of Intelligent Media Management before you call this operation.</li>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using the binding method (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-createbinding">CreateBinding</a>) or the active indexing method (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-indexfilemeta">IndexFileMeta</a> or <a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-batchindexfilemeta">BatchIndexFileMeta</a>).</li>
     * <li>The return results are for reference only. Depending on the <a href="https://www.alibabacloud.com/help/en/imm/user-guide/workflow-templates-and-operators">workflow template configurations</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, search for the DingTalk group number 21714099 in DingTalk to join the group and provide feedback.</li>
     * </ul>
     * <h3>Limits</h3>
     * <ul>
     * <li>The maximum length of the conversation history is 100, including user messages and assistant messages.</li>
     * <li>The length of each message cannot exceed 1,000 Chinese characters.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves semantically similar documents for multi-turn conversation scenarios by processing message inputs that include conversation history. By deeply analyzing context information, this operation ensures that retrieval results are highly relevant to the current conversation, applies to complex interaction environments, and provides consistent and efficient information retrieval for multi-turn conversations.</p>
     * 
     * @param tmpReq ContextualRetrievalRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ContextualRetrievalResponse
     */
    public ContextualRetrievalResponse contextualRetrievalWithOptions(ContextualRetrievalRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ContextualRetrievalShrinkRequest request = new ContextualRetrievalShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.messages)) {
            request.messagesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.messages, "Messages", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.smartClusterIds)) {
            request.smartClusterIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.smartClusterIds, "SmartClusterIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recallOnly)) {
            query.put("RecallOnly", request.recallOnly);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.messagesShrink)) {
            body.put("Messages", request.messagesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smartClusterIdsShrink)) {
            body.put("SmartClusterIds", request.smartClusterIdsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ContextualRetrieval"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ContextualRetrievalResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li>Make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/help/en/imm/product-overview/billable-items">pricing</a> of Intelligent Media Management before you call this operation.</li>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using the binding method (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-createbinding">CreateBinding</a>) or the active indexing method (<a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-indexfilemeta">IndexFileMeta</a> or <a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-batchindexfilemeta">BatchIndexFileMeta</a>).</li>
     * <li>The return results are for reference only. Depending on the <a href="https://www.alibabacloud.com/help/en/imm/user-guide/workflow-templates-and-operators">workflow template configurations</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, search for the DingTalk group number 21714099 in DingTalk to join the group and provide feedback.</li>
     * </ul>
     * <h3>Limits</h3>
     * <ul>
     * <li>The maximum length of the conversation history is 100, including user messages and assistant messages.</li>
     * <li>The length of each message cannot exceed 1,000 Chinese characters.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves semantically similar documents for multi-turn conversation scenarios by processing message inputs that include conversation history. By deeply analyzing context information, this operation ensures that retrieval results are highly relevant to the current conversation, applies to complex interaction environments, and provides consistent and efficient information retrieval for multi-turn conversations.</p>
     * 
     * @param request ContextualRetrievalRequest
     * @return ContextualRetrievalResponse
     */
    public ContextualRetrievalResponse contextualRetrieval(ContextualRetrievalRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.contextualRetrievalWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API operation is in public preview. If you encounter any issues, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</p>
     * </blockquote>
     * <ul>
     * <li><strong>Before calling this API operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee timeliness.</p>
     * </blockquote>
     * </li>
     * <li>File count limit: An archive can contain up to 80,000 files.</li>
     * <li>File size limit: The maximum size is 200 GB for ZIP and RAR formats, and 50 GB for 7z format.</li>
     * <li>This API operation is asynchronous. After a task starts, the task information is retained for only 7 days and cannot be retrieved after this period. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> API operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an archive preview and parsing task to retrieve the list of files in an archive without decompressing it.</p>
     * 
     * @param tmpReq CreateArchiveFileInspectionTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateArchiveFileInspectionTaskResponse
     */
    public CreateArchiveFileInspectionTaskResponse createArchiveFileInspectionTaskWithOptions(CreateArchiveFileInspectionTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateArchiveFileInspectionTaskShrinkRequest request = new CreateArchiveFileInspectionTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            query.put("Password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateArchiveFileInspectionTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateArchiveFileInspectionTaskResponse());
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API operation is in public preview. If you encounter any issues, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</p>
     * </blockquote>
     * <ul>
     * <li><strong>Before calling this API operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee timeliness.</p>
     * </blockquote>
     * </li>
     * <li>File count limit: An archive can contain up to 80,000 files.</li>
     * <li>File size limit: The maximum size is 200 GB for ZIP and RAR formats, and 50 GB for 7z format.</li>
     * <li>This API operation is asynchronous. After a task starts, the task information is retained for only 7 days and cannot be retrieved after this period. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> API operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an archive preview and parsing task to retrieve the list of files in an archive without decompressing it.</p>
     * 
     * @param request CreateArchiveFileInspectionTaskRequest
     * @return CreateArchiveFileInspectionTaskResponse
     */
    public CreateArchiveFileInspectionTaskResponse createArchiveFileInspectionTask(CreateArchiveFileInspectionTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createArchiveFileInspectionTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a batch task. If you need to process data by using the <a href="https://help.aliyun.com/document_detail/99372.html">OSS data processing method</a>, make sure that you have <a href="https://help.aliyun.com/document_detail/478206.html">bound an OSS bucket</a>.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a batch task to perform specified operations, such as transcoding and format conversion, on multiple existing files in a storage service in batches.</p>
     * 
     * @param tmpReq CreateBatchRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateBatchResponse
     */
    public CreateBatchResponse createBatchWithOptions(CreateBatchRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateBatchShrinkRequest request = new CreateBatchShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.actions)) {
            request.actionsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.actions, "Actions", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.input)) {
            request.inputShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.input, "Input", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.actionsShrink)) {
            body.put("Actions", request.actionsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputShrink)) {
            body.put("Input", request.inputShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            body.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceRole)) {
            body.put("ServiceRole", request.serviceRole);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            body.put("Tags", request.tagsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateBatch"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateBatchResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a batch task. If you need to process data by using the <a href="https://help.aliyun.com/document_detail/99372.html">OSS data processing method</a>, make sure that you have <a href="https://help.aliyun.com/document_detail/478206.html">bound an OSS bucket</a>.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a batch task to perform specified operations, such as transcoding and format conversion, on multiple existing files in a storage service in batches.</p>
     * 
     * @param request CreateBatchRequest
     * @return CreateBatchResponse
     */
    public CreateBatchResponse createBatch(CreateBatchRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createBatchWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/2743997.html">pricing</a> of Intelligent Media Management (IMM) before you call this operation.</em>*</p>
     * <blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate completion.
     * Before you create a binding relationship, make sure that you have created the corresponding project and dataset.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/478160.html">Create a dataset</a><blockquote>
     * <p>Data binding uses the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template</a> specified when the project or dataset is created to process files.
     * After the binding relationship is created, IMM first performs a full scan on the existing data in the OSS bucket and extracts file metadata for indexing. After the full scan is complete, IMM continues to perform near real-time incremental tracking, extraction, and indexing for new files in the OSS bucket. After files are indexed in this way, you can use file query operations such as <a href="https://help.aliyun.com/document_detail/478175.html">SimpleQuery</a> to query, manage, and collect statistics on the files.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Attaches a dataset to an Object Storage Service (OSS) bucket for automatic synchronization and indexing of full and incremental files.</p>
     * 
     * @param request CreateBindingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateBindingResponse
     */
    public CreateBindingResponse createBindingWithOptions(CreateBindingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.URI)) {
            query.put("URI", request.URI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateBinding"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateBindingResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/2743997.html">pricing</a> of Intelligent Media Management (IMM) before you call this operation.</em>*</p>
     * <blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate completion.
     * Before you create a binding relationship, make sure that you have created the corresponding project and dataset.</p>
     * </blockquote>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/478160.html">Create a dataset</a><blockquote>
     * <p>Data binding uses the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template</a> specified when the project or dataset is created to process files.
     * After the binding relationship is created, IMM first performs a full scan on the existing data in the OSS bucket and extracts file metadata for indexing. After the full scan is complete, IMM continues to perform near real-time incremental tracking, extraction, and indexing for new files in the OSS bucket. After files are indexed in this way, you can use file query operations such as <a href="https://help.aliyun.com/document_detail/478175.html">SimpleQuery</a> to query, manage, and collect statistics on the files.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Attaches a dataset to an Object Storage Service (OSS) bucket for automatic synchronization and indexing of full and incremental files.</p>
     * 
     * @param request CreateBindingRequest
     * @return CreateBindingResponse
     */
    public CreateBindingResponse createBinding(CreateBindingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createBindingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><strong>Before you use this operation, make sure that you are familiar with the billing of Intelligent Media Management (IMM). For more information, see <a href="https://help.aliyun.com/document_detail/477042.html">Billing</a>.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></p>
     * <ul>
     * <li>File format limit: Only point cloud files in PCD format are supported.</li>
     * <li>This is an asynchronous operation. After the task starts, task information is retained for only 7 days. After 7 days, the task information can no longer be retrieved. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Compresses point cloud data stored in Object Storage Service (OSS) to reduce network data transmission.</p>
     * 
     * @param tmpReq CreateCompressPointCloudTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCompressPointCloudTaskResponse
     */
    public CreateCompressPointCloudTaskResponse createCompressPointCloudTaskWithOptions(CreateCompressPointCloudTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateCompressPointCloudTaskShrinkRequest request = new CreateCompressPointCloudTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.kdtreeOption)) {
            request.kdtreeOptionShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.kdtreeOption, "KdtreeOption", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.octreeOption)) {
            request.octreeOptionShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.octreeOption, "OctreeOption", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.pointCloudFields)) {
            request.pointCloudFieldsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.pointCloudFields, "PointCloudFields", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.compressMethod)) {
            query.put("CompressMethod", request.compressMethod);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kdtreeOptionShrink)) {
            query.put("KdtreeOption", request.kdtreeOptionShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.octreeOptionShrink)) {
            query.put("OctreeOption", request.octreeOptionShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pointCloudFieldsShrink)) {
            query.put("PointCloudFields", request.pointCloudFieldsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pointCloudFileFormat)) {
            query.put("PointCloudFileFormat", request.pointCloudFileFormat);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetURI)) {
            query.put("TargetURI", request.targetURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCompressPointCloudTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCompressPointCloudTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p><strong>Before you use this operation, make sure that you are familiar with the billing of Intelligent Media Management (IMM). For more information, see <a href="https://help.aliyun.com/document_detail/477042.html">Billing</a>.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></p>
     * <ul>
     * <li>File format limit: Only point cloud files in PCD format are supported.</li>
     * <li>This is an asynchronous operation. After the task starts, task information is retained for only 7 days. After 7 days, the task information can no longer be retrieved. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Compresses point cloud data stored in Object Storage Service (OSS) to reduce network data transmission.</p>
     * 
     * @param request CreateCompressPointCloudTaskRequest
     * @return CreateCompressPointCloudTaskResponse
     */
    public CreateCompressPointCloudTaskResponse createCompressPointCloudTask(CreateCompressPointCloudTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createCompressPointCloudTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by creating a binding (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or actively indexing files (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a story using selected images and videos.</p>
     * 
     * @param tmpReq CreateCustomizedStoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCustomizedStoryResponse
     */
    public CreateCustomizedStoryResponse createCustomizedStoryWithOptions(CreateCustomizedStoryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateCustomizedStoryShrinkRequest request = new CreateCustomizedStoryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.cover)) {
            request.coverShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.cover, "Cover", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.customLabels)) {
            request.customLabelsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.customLabels, "CustomLabels", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.files)) {
            request.filesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.files, "Files", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.coverShrink)) {
            body.put("Cover", request.coverShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customLabelsShrink)) {
            body.put("CustomLabels", request.customLabelsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            body.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filesShrink)) {
            body.put("Files", request.filesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyName)) {
            body.put("StoryName", request.storyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storySubType)) {
            body.put("StorySubType", request.storySubType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyType)) {
            body.put("StoryType", request.storyType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCustomizedStory"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCustomizedStoryResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by creating a binding (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or actively indexing files (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a story using selected images and videos.</p>
     * 
     * @param request CreateCustomizedStoryRequest
     * @return CreateCustomizedStoryResponse
     */
    public CreateCustomizedStoryResponse createCustomizedStory(CreateCustomizedStoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createCustomizedStoryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management</strong>.</li>
     * <li>The dataset name must be unique within a project.</li>
     * <li>The number of datasets that you can create is limited. You can call the <a href="https://help.aliyun.com/document_detail/478155.html">GetProjcet</a> operation to query the limit.</li>
     * <li>After creating a dataset, you can call the <a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> operation to create file metadata indexes for diversified <a href="https://help.aliyun.com/document_detail/478175.html">data retrieval and statistics</a> and intelligent management.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a dataset.</p>
     * 
     * @param tmpReq CreateDatasetRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDatasetResponse
     */
    public CreateDatasetResponse createDatasetWithOptions(CreateDatasetRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateDatasetShrinkRequest request = new CreateDatasetShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.workflowParameters)) {
            request.workflowParametersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.workflowParameters, "WorkflowParameters", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxBindCount)) {
            query.put("DatasetMaxBindCount", request.datasetMaxBindCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxEntityCount)) {
            query.put("DatasetMaxEntityCount", request.datasetMaxEntityCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxFileCount)) {
            query.put("DatasetMaxFileCount", request.datasetMaxFileCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxRelationCount)) {
            query.put("DatasetMaxRelationCount", request.datasetMaxRelationCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxTotalFileSize)) {
            query.put("DatasetMaxTotalFileSize", request.datasetMaxTotalFileSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workflowParametersShrink)) {
            query.put("WorkflowParameters", request.workflowParametersShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataset"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDatasetResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management</strong>.</li>
     * <li>The dataset name must be unique within a project.</li>
     * <li>The number of datasets that you can create is limited. You can call the <a href="https://help.aliyun.com/document_detail/478155.html">GetProjcet</a> operation to query the limit.</li>
     * <li>After creating a dataset, you can call the <a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> operation to create file metadata indexes for diversified <a href="https://help.aliyun.com/document_detail/478175.html">data retrieval and statistics</a> and intelligent management.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a dataset.</p>
     * 
     * @param request CreateDatasetRequest
     * @return CreateDatasetResponse
     */
    public CreateDatasetResponse createDataset(CreateDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDatasetWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you call this operation, make sure that you fully understand the billing methods and pricing of Intelligent Media Management.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee real-time processing.</p>
     * </blockquote>
     * </li>
     * <li>Make sure that you have created a project in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</li>
     * <li>Make sure that the region and project used for extracting the blind watermark are the same as those used for adding the blind watermark (<a href="https://help.aliyun.com/document_detail/2743655.html">EncodeBlindWatermark</a>). Otherwise, the extraction fails.</li>
     * <li>You can still extract the watermark content from an image with a blind watermark even if the image has undergone certain attacks, such as compression, scaling, cropping, and color transformation.</li>
     * <li>This operation is compatible with the legacy blind watermark feature. Some operation parameters are from the legacy DecodeBlindWatermark operation.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot retrieve the information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Extracts a blind watermark.</p>
     * 
     * @param tmpReq CreateDecodeBlindWatermarkTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDecodeBlindWatermarkTaskResponse
     */
    public CreateDecodeBlindWatermarkTaskResponse createDecodeBlindWatermarkTaskWithOptions(CreateDecodeBlindWatermarkTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateDecodeBlindWatermarkTaskShrinkRequest request = new CreateDecodeBlindWatermarkTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.imageQuality)) {
            query.put("ImageQuality", request.imageQuality);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.originalImageURI)) {
            query.put("OriginalImageURI", request.originalImageURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.strengthLevel)) {
            query.put("StrengthLevel", request.strengthLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetURI)) {
            query.put("TargetURI", request.targetURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.watermarkType)) {
            query.put("WatermarkType", request.watermarkType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDecodeBlindWatermarkTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDecodeBlindWatermarkTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you call this operation, make sure that you fully understand the billing methods and pricing of Intelligent Media Management.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee real-time processing.</p>
     * </blockquote>
     * </li>
     * <li>Make sure that you have created a project in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</li>
     * <li>Make sure that the region and project used for extracting the blind watermark are the same as those used for adding the blind watermark (<a href="https://help.aliyun.com/document_detail/2743655.html">EncodeBlindWatermark</a>). Otherwise, the extraction fails.</li>
     * <li>You can still extract the watermark content from an image with a blind watermark even if the image has undergone certain attacks, such as compression, scaling, cropping, and color transformation.</li>
     * <li>This operation is compatible with the legacy blind watermark feature. Some operation parameters are from the legacy DecodeBlindWatermark operation.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot retrieve the information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Extracts a blind watermark.</p>
     * 
     * @param request CreateDecodeBlindWatermarkTaskRequest
     * @return CreateDecodeBlindWatermarkTaskResponse
     */
    public CreateDecodeBlindWatermarkTaskResponse createDecodeBlindWatermarkTask(CreateDecodeBlindWatermarkTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDecodeBlindWatermarkTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate completion.</p>
     * </blockquote>
     * </li>
     * <li>For each input image, only the face with the largest bounding box is selected for the face search.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days and cannot be retrieved after this period. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Searches a media set for the top N images that are most similar to a specified image or face ID, and returns the corresponding face IDs and bounding boxes. The results are sorted in descending order of similarity.</p>
     * 
     * @param tmpReq CreateFacesSearchingTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateFacesSearchingTaskResponse
     */
    public CreateFacesSearchingTaskResponse createFacesSearchingTaskWithOptions(CreateFacesSearchingTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateFacesSearchingTaskShrinkRequest request = new CreateFacesSearchingTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sources)) {
            request.sourcesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sources, "Sources", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResult)) {
            query.put("MaxResult", request.maxResult);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourcesShrink)) {
            query.put("Sources", request.sourcesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateFacesSearchingTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateFacesSearchingTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate completion.</p>
     * </blockquote>
     * </li>
     * <li>For each input image, only the face with the largest bounding box is selected for the face search.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days and cannot be retrieved after this period. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Searches a media set for the top N images that are most similar to a specified image or face ID, and returns the corresponding face IDs and bounding boxes. The results are sorted in descending order of similarity.</p>
     * 
     * @param request CreateFacesSearchingTaskRequest
     * @return CreateFacesSearchingTaskResponse
     */
    public CreateFacesSearchingTaskResponse createFacesSearchingTask(CreateFacesSearchingTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createFacesSearchingTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Notice: The completion time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * </li>
     * <li>Before you call this operation, make sure that you have indexed files to a dataset (<a href="~~CreateDataset~~">CreateDataset</a>) by attaching them (<a href="~~CreateBinding~~">CreateBinding</a>) or by indexing them (<a href="~~IndexFileMeta~~">IndexFileMeta</a> or <a href="~~BatchIndexFileMeta~~">BatchIndexFileMeta</a>).</li>
     * <li>Each time you call this operation, files in the dataset (<a href="~~CreateDataset~~">CreateDataset</a>) are incrementally processed. You can periodically call this operation to process new files.</li>
     * <li>After the clustering is complete, you can call the <a href="~~GetFigureCluster~~">GetFigureCluster</a> or <a href="~~BatchGetFigureCluster~~">BatchGetFigureCluster</a> operation to retrieve information about specific groups. You can also call <a href="~~QueryFigureClusters~~">QueryFigureClusters</a> to query and list the groups in the dataset.</li>
     * <li>Deleting files from a dataset changes the face clustering results. When all images that contain the faces in a cluster are deleted, the cluster is also deleted.</li>
     * <li>This is an asynchronous operation. After a task starts, its information is saved for only 7 days. You cannot retrieve the task information after this period. You can call the <a href="~~GetTask~~">GetTask</a> or <a href="~~ListTasks~~">ListTasks</a> operation to view the task information. Alternatively, you can set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information from asynchronous notification messages.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a figure clustering task. This task uses an intelligent algorithm to group the faces of different people in images that are indexed in a dataset.</p>
     * 
     * @param tmpReq CreateFigureClusteringTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateFigureClusteringTaskResponse
     */
    public CreateFigureClusteringTaskResponse createFigureClusteringTaskWithOptions(CreateFigureClusteringTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateFigureClusteringTaskShrinkRequest request = new CreateFigureClusteringTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateFigureClusteringTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateFigureClusteringTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Notice: The completion time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * </li>
     * <li>Before you call this operation, make sure that you have indexed files to a dataset (<a href="~~CreateDataset~~">CreateDataset</a>) by attaching them (<a href="~~CreateBinding~~">CreateBinding</a>) or by indexing them (<a href="~~IndexFileMeta~~">IndexFileMeta</a> or <a href="~~BatchIndexFileMeta~~">BatchIndexFileMeta</a>).</li>
     * <li>Each time you call this operation, files in the dataset (<a href="~~CreateDataset~~">CreateDataset</a>) are incrementally processed. You can periodically call this operation to process new files.</li>
     * <li>After the clustering is complete, you can call the <a href="~~GetFigureCluster~~">GetFigureCluster</a> or <a href="~~BatchGetFigureCluster~~">BatchGetFigureCluster</a> operation to retrieve information about specific groups. You can also call <a href="~~QueryFigureClusters~~">QueryFigureClusters</a> to query and list the groups in the dataset.</li>
     * <li>Deleting files from a dataset changes the face clustering results. When all images that contain the faces in a cluster are deleted, the cluster is also deleted.</li>
     * <li>This is an asynchronous operation. After a task starts, its information is saved for only 7 days. You cannot retrieve the task information after this period. You can call the <a href="~~GetTask~~">GetTask</a> or <a href="~~ListTasks~~">ListTasks</a> operation to view the task information. Alternatively, you can set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information from asynchronous notification messages.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a figure clustering task. This task uses an intelligent algorithm to group the faces of different people in images that are indexed in a dataset.</p>
     * 
     * @param request CreateFigureClusteringTaskRequest
     * @return CreateFigureClusteringTaskResponse
     */
    public CreateFigureClusteringTaskResponse createFigureClusteringTask(CreateFigureClusteringTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createFigureClusteringTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have clustered all faces in the dataset by calling the <a href="https://help.aliyun.com/document_detail/478180.html">CreateFigureClusteringTask</a> operation.</li>
     * <li>Merging unrelated groups affects the feature values of the destination group. This may cause inaccurate grouping of incremental data when you create a figure clustering task.</li>
     * <li>This operation is asynchronous. Task information is retained for only 7 days. During this period, you can query task information by calling the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation with the returned <code>TaskId</code>. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive asynchronous notification messages about the task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Merges two or more figure clustering groups into a single figure clustering group.</p>
     * 
     * @param tmpReq CreateFigureClustersMergingTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateFigureClustersMergingTaskResponse
     */
    public CreateFigureClustersMergingTaskResponse createFigureClustersMergingTaskWithOptions(CreateFigureClustersMergingTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateFigureClustersMergingTaskShrinkRequest request = new CreateFigureClustersMergingTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.froms)) {
            request.fromsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.froms, "Froms", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            query.put("From", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromsShrink)) {
            query.put("Froms", request.fromsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            query.put("To", request.to);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateFigureClustersMergingTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateFigureClustersMergingTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have clustered all faces in the dataset by calling the <a href="https://help.aliyun.com/document_detail/478180.html">CreateFigureClusteringTask</a> operation.</li>
     * <li>Merging unrelated groups affects the feature values of the destination group. This may cause inaccurate grouping of incremental data when you create a figure clustering task.</li>
     * <li>This operation is asynchronous. Task information is retained for only 7 days. During this period, you can query task information by calling the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation with the returned <code>TaskId</code>. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive asynchronous notification messages about the task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Merges two or more figure clustering groups into a single figure clustering group.</p>
     * 
     * @param request CreateFigureClustersMergingTaskRequest
     * @return CreateFigureClustersMergingTaskResponse
     */
    public CreateFigureClustersMergingTaskResponse createFigureClustersMergingTask(CreateFigureClustersMergingTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createFigureClustersMergingTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API is in public preview. If you have any questions, join our DingTalk group to provide feedback. For the group number, see <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.
     * This API currently supports packaging but not compression. The compression feature will be added later.</p>
     * </blockquote>
     * <ul>
     * <li><strong>Before using this API, make sure you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM)</strong>.<blockquote>
     * <p>Notice: The completion time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * </li>
     * <li>File count limit: You can package up to 80,000 files.</li>
     * <li>File size limit: The total size of all files before packaging must not exceed 200 GB.</li>
     * <li>This feature supports files of the Standard storage class on OSS. To package files of other storage classes, first <a href="https://help.aliyun.com/document_detail/90090.html">convert their storage class</a>.</li>
     * <li>This is an asynchronous API. After a task starts, its information is stored for 7 days. After 7 days, the information can no longer be retrieved. To view task information, call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation with the returned <code>TaskId</code>. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through asynchronous notification messages.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Package Download API</p>
     * 
     * @param tmpReq CreateFileCompressionTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateFileCompressionTaskResponse
     */
    public CreateFileCompressionTaskResponse createFileCompressionTaskWithOptions(CreateFileCompressionTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateFileCompressionTaskShrinkRequest request = new CreateFileCompressionTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sources)) {
            request.sourcesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sources, "Sources", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.compressedFormat)) {
            query.put("CompressedFormat", request.compressedFormat);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceManifestURI)) {
            query.put("SourceManifestURI", request.sourceManifestURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourcesShrink)) {
            query.put("Sources", request.sourcesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetURI)) {
            query.put("TargetURI", request.targetURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateFileCompressionTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateFileCompressionTaskResponse());
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API is in public preview. If you have any questions, join our DingTalk group to provide feedback. For the group number, see <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.
     * This API currently supports packaging but not compression. The compression feature will be added later.</p>
     * </blockquote>
     * <ul>
     * <li><strong>Before using this API, make sure you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM)</strong>.<blockquote>
     * <p>Notice: The completion time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * </li>
     * <li>File count limit: You can package up to 80,000 files.</li>
     * <li>File size limit: The total size of all files before packaging must not exceed 200 GB.</li>
     * <li>This feature supports files of the Standard storage class on OSS. To package files of other storage classes, first <a href="https://help.aliyun.com/document_detail/90090.html">convert their storage class</a>.</li>
     * <li>This is an asynchronous API. After a task starts, its information is stored for 7 days. After 7 days, the information can no longer be retrieved. To view task information, call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation with the returned <code>TaskId</code>. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through asynchronous notification messages.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Package Download API</p>
     * 
     * @param request CreateFileCompressionTaskRequest
     * @return CreateFileCompressionTaskResponse
     */
    public CreateFileCompressionTaskResponse createFileCompressionTask(CreateFileCompressionTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createFileCompressionTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API operation is in public preview. If you encounter any issues, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</p>
     * </blockquote>
     * <ul>
     * <li><strong>Before you call this API operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></li>
     * <li>File count limit: An archive can contain up to 80,000 files.</li>
     * <li>File size limit: ZIP and RAR formats support up to 200 GB, and the 7z format supports up to 50 GB.</li>
     * <li>File extraction tasks use streaming decompression, decompressing and outputting files simultaneously during processing. If file corruption occurs during decompression, causing the decompression operation to abort, the already decompressed files are not deleted.</li>
     * <li>This API operation is asynchronous. After a task starts, task information is retained for only 7 days. You cannot retrieve the information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> API operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a file extraction task to decompress specified files from an archive to a specific location, or decompress the entire archive. Supported compression formats include ZIP, RAR, and 7z.</p>
     * 
     * @param tmpReq CreateFileUncompressionTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateFileUncompressionTaskResponse
     */
    public CreateFileUncompressionTaskResponse createFileUncompressionTaskWithOptions(CreateFileUncompressionTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateFileUncompressionTaskShrinkRequest request = new CreateFileUncompressionTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.selectedFiles)) {
            request.selectedFilesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.selectedFiles, "SelectedFiles", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            query.put("Password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.selectedFilesShrink)) {
            query.put("SelectedFiles", request.selectedFilesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetURI)) {
            query.put("TargetURI", request.targetURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateFileUncompressionTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateFileUncompressionTaskResponse());
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This API operation is in public preview. If you encounter any issues, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</p>
     * </blockquote>
     * <ul>
     * <li><strong>Before you call this API operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></li>
     * <li>File count limit: An archive can contain up to 80,000 files.</li>
     * <li>File size limit: ZIP and RAR formats support up to 200 GB, and the 7z format supports up to 50 GB.</li>
     * <li>File extraction tasks use streaming decompression, decompressing and outputting files simultaneously during processing. If file corruption occurs during decompression, causing the decompression operation to abort, the already decompressed files are not deleted.</li>
     * <li>This API operation is asynchronous. After a task starts, task information is retained for only 7 days. You cannot retrieve the information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> API operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a file extraction task to decompress specified files from an archive to a specific location, or decompress the entire archive. Supported compression formats include ZIP, RAR, and 7z.</p>
     * 
     * @param request CreateFileUncompressionTaskRequest
     * @return CreateFileUncompressionTaskResponse
     */
    public CreateFileUncompressionTaskResponse createFileUncompressionTask(CreateFileUncompressionTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createFileUncompressionTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>**Before you call this operation, make sure that you fully understand the billing methods and <strong><a href="https://www.alibabacloud.com/help/en/imm/product-overview/billing-overview">pricing</a></strong> of Intelligent Media Management. You will be charged for highlight extraction and media processing.</li>
     * <li>Before you call this operation, make sure that an available project exists in the current region. For more information, see <a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-createproject">Project management</a>.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate completion.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a highlight task. This feature is in invitational preview.</p>
     * 
     * @param tmpReq CreateHighlightTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateHighlightTaskResponse
     */
    public CreateHighlightTaskResponse createHighlightTaskWithOptions(CreateHighlightTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateHighlightTaskShrinkRequest request = new CreateHighlightTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.edit)) {
            request.editShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.edit, "Edit", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.highlight)) {
            request.highlightShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.highlight, "Highlight", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.output)) {
            request.outputShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.output, "Output", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sources)) {
            request.sourcesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sources, "Sources", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            body.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.editShrink)) {
            body.put("Edit", request.editShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.highlightShrink)) {
            body.put("Highlight", request.highlightShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mode)) {
            body.put("Mode", request.mode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            body.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outputShrink)) {
            body.put("Output", request.outputShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourcesShrink)) {
            body.put("Sources", request.sourcesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            body.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("Type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            body.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateHighlightTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateHighlightTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>**Before you call this operation, make sure that you fully understand the billing methods and <strong><a href="https://www.alibabacloud.com/help/en/imm/product-overview/billing-overview">pricing</a></strong> of Intelligent Media Management. You will be charged for highlight extraction and media processing.</li>
     * <li>Before you call this operation, make sure that an available project exists in the current region. For more information, see <a href="https://www.alibabacloud.com/help/en/imm/developer-reference/api-imm-2020-09-30-createproject">Project management</a>.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate completion.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a highlight task. This feature is in invitational preview.</p>
     * 
     * @param request CreateHighlightTaskRequest
     * @return CreateHighlightTaskResponse
     */
    public CreateHighlightTaskResponse createHighlightTask(CreateHighlightTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createHighlightTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></p>
     * <ul>
     * <li>Image requirements:<ul>
     * <li>Image URLs support the following protocols: HTTP and HTTPS.</li>
     * <li>Images support the following formats: PNG, JPG, JPEG, BMP, GIF, and WEBP.</li>
     * <li>The image size is limited to 20 MB (applicable to both synchronous and asynchronous calls). The height or width cannot exceed 30,000 pixels (px), and the total number of pixels cannot exceed 250 million (px). For GIF images, the total number of pixels cannot exceed 4,194,304 (px), and the height or width cannot exceed 30,000 pixels (px).</li>
     * <li>The image download time is limited to 3 seconds. If the download time exceeds 3 seconds, a download timeout error is returned.</li>
     * <li>We recommend that the image resolution be no less than 256 × 256 px. A low resolution may affect the recognition effect.</li>
     * <li>The response time of the image detection API operation depends on the image download time. Make sure that the storage service where the detected images are stored is stable and reliable. We recommend that you use Alibaba Cloud OSS or CDN caching.</li>
     * </ul>
     * </li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.<blockquote>
     * <p>Detection results are returned through asynchronous message notifications. Valid values of the Suggestion field in asynchronous message notifications:</p>
     * <ul>
     * <li>pass: The image passes the check. No non-compliant content is detected.</li>
     * <li>block: Non-compliant content is detected. The Categories field indicates the non-compliant categories. For more information, see content moderation results.</li>
     * <li>review: Manual review is required. After the manual review is completed, another asynchronous message notification is sent to inform you of the review result.&gt;</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Checks whether image content is compliant, including detection scenarios such as pornography, terrorism and political content, undesirable scenes, logos, and text and image violations.</p>
     * 
     * @param tmpReq CreateImageModerationTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateImageModerationTaskResponse
     */
    public CreateImageModerationTaskResponse createImageModerationTaskWithOptions(CreateImageModerationTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateImageModerationTaskShrinkRequest request = new CreateImageModerationTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.scenes)) {
            request.scenesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.scenes, "Scenes", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.interval)) {
            query.put("Interval", request.interval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxFrames)) {
            query.put("MaxFrames", request.maxFrames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scenesShrink)) {
            query.put("Scenes", request.scenesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateImageModerationTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateImageModerationTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></p>
     * <ul>
     * <li>Image requirements:<ul>
     * <li>Image URLs support the following protocols: HTTP and HTTPS.</li>
     * <li>Images support the following formats: PNG, JPG, JPEG, BMP, GIF, and WEBP.</li>
     * <li>The image size is limited to 20 MB (applicable to both synchronous and asynchronous calls). The height or width cannot exceed 30,000 pixels (px), and the total number of pixels cannot exceed 250 million (px). For GIF images, the total number of pixels cannot exceed 4,194,304 (px), and the height or width cannot exceed 30,000 pixels (px).</li>
     * <li>The image download time is limited to 3 seconds. If the download time exceeds 3 seconds, a download timeout error is returned.</li>
     * <li>We recommend that the image resolution be no less than 256 × 256 px. A low resolution may affect the recognition effect.</li>
     * <li>The response time of the image detection API operation depends on the image download time. Make sure that the storage service where the detected images are stored is stable and reliable. We recommend that you use Alibaba Cloud OSS or CDN caching.</li>
     * </ul>
     * </li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.<blockquote>
     * <p>Detection results are returned through asynchronous message notifications. Valid values of the Suggestion field in asynchronous message notifications:</p>
     * <ul>
     * <li>pass: The image passes the check. No non-compliant content is detected.</li>
     * <li>block: Non-compliant content is detected. The Categories field indicates the non-compliant categories. For more information, see content moderation results.</li>
     * <li>review: Manual review is required. After the manual review is completed, another asynchronous message notification is sent to inform you of the review result.&gt;</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Checks whether image content is compliant, including detection scenarios such as pornography, terrorism and political content, undesirable scenes, logos, and text and image violations.</p>
     * 
     * @param request CreateImageModerationTaskRequest
     * @return CreateImageModerationTaskResponse
     */
    public CreateImageModerationTaskResponse createImageModerationTask(CreateImageModerationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createImageModerationTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, ensure that an active project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>You can stitch a maximum of 10 images in this operation. The length of a single edge of each image cannot exceed 32,876 pixels. The total number of pixels cannot exceed 1 billion.</li>
     * <li>This is an asynchronous operation. After a task starts, its information is saved for 7 days. After this period, you can no longer query the task information. To query task information, call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation and use the returned <code>TaskId</code>. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive asynchronous notifications about the task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Stitches multiple images into a single image based on specified rules and saves the output to a specified OSS object.</p>
     * 
     * @param tmpReq CreateImageSplicingTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateImageSplicingTaskResponse
     */
    public CreateImageSplicingTaskResponse createImageSplicingTaskWithOptions(CreateImageSplicingTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateImageSplicingTaskShrinkRequest request = new CreateImageSplicingTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sources)) {
            request.sourcesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sources, "Sources", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.align)) {
            query.put("Align", request.align);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.backgroundColor)) {
            query.put("BackgroundColor", request.backgroundColor);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("Direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.imageFormat)) {
            query.put("ImageFormat", request.imageFormat);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.margin)) {
            query.put("Margin", request.margin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.padding)) {
            query.put("Padding", request.padding);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quality)) {
            query.put("Quality", request.quality);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scaleType)) {
            query.put("ScaleType", request.scaleType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourcesShrink)) {
            query.put("Sources", request.sourcesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetURI)) {
            query.put("TargetURI", request.targetURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateImageSplicingTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateImageSplicingTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, ensure that an active project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>You can stitch a maximum of 10 images in this operation. The length of a single edge of each image cannot exceed 32,876 pixels. The total number of pixels cannot exceed 1 billion.</li>
     * <li>This is an asynchronous operation. After a task starts, its information is saved for 7 days. After this period, you can no longer query the task information. To query task information, call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation and use the returned <code>TaskId</code>. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to receive asynchronous notifications about the task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Stitches multiple images into a single image based on specified rules and saves the output to a specified OSS object.</p>
     * 
     * @param request CreateImageSplicingTaskRequest
     * @return CreateImageSplicingTaskResponse
     */
    public CreateImageSplicingTaskResponse createImageSplicingTask(CreateImageSplicingTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createImageSplicingTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this API, make sure you understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this API, make sure that an active project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>This API supports up to 100 input images.</li>
     * <li>This is an asynchronous API. After a task starts, its information is stored for only 7 days and cannot be retrieved after this period. To view task information, call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> API with the returned <code>TaskId</code>. You can also receive task information through asynchronous notification messages by setting the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Converts multiple images into a single PDF file and saves the file as a specified OSS object.</p>
     * 
     * @param tmpReq CreateImageToPDFTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateImageToPDFTaskResponse
     */
    public CreateImageToPDFTaskResponse createImageToPDFTaskWithOptions(CreateImageToPDFTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateImageToPDFTaskShrinkRequest request = new CreateImageToPDFTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sources)) {
            request.sourcesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sources, "Sources", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourcesShrink)) {
            query.put("Sources", request.sourcesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetURI)) {
            query.put("TargetURI", request.targetURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateImageToPDFTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateImageToPDFTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this API, make sure you understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this API, make sure that an active project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>This API supports up to 100 input images.</li>
     * <li>This is an asynchronous API. After a task starts, its information is stored for only 7 days and cannot be retrieved after this period. To view task information, call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> API with the returned <code>TaskId</code>. You can also receive task information through asynchronous notification messages by setting the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Converts multiple images into a single PDF file and saves the file as a specified OSS object.</p>
     * 
     * @param request CreateImageToPDFTaskRequest
     * @return CreateImageToPDFTaskResponse
     */
    public CreateImageToPDFTaskResponse createImageToPDFTask(CreateImageToPDFTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createImageToPDFTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></p>
     * <blockquote>
     * <p>Notice: The completion time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * <ul>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Each time you call this operation, the files in the dataset are processed <strong>incrementally</strong>. You can call this operation on a regular basis to process new files based on the newly added files.</li>
     * <li>After the clustering is complete, you can call the <a href="https://help.aliyun.com/document_detail/478189.html">QueryLocationDateClusters</a> operation to obtain the clustering results.</li>
     * <li>Deleting files from a dataset does not change the spatiotemporal clusters. To delete existing spatiotemporal clusters, call the <a href="https://help.aliyun.com/document_detail/478191.html">DeleteLocationDateCluster</a> operation. </li>
     * <li>This operation is asynchronous. After the task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="~~GetTask~~">GetTask</a> or <a href="~~ListTasks~~">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a spatiotemporal clustering task. It classifies files such as images and videos that are indexed in a dataset and contain capture time and location information based on time and geographic location. These clusters can represent content captured during a trip or at different living and working places. By analyzing the locations and time ranges of these clusters, you can classify and select media files, and generate photo and video stories.</p>
     * 
     * @param tmpReq CreateLocationDateClusteringTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateLocationDateClusteringTaskResponse
     */
    public CreateLocationDateClusteringTaskResponse createLocationDateClusteringTaskWithOptions(CreateLocationDateClusteringTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateLocationDateClusteringTaskShrinkRequest request = new CreateLocationDateClusteringTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.dateOptions)) {
            request.dateOptionsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.dateOptions, "DateOptions", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.locationOptions)) {
            request.locationOptionsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.locationOptions, "LocationOptions", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dateOptionsShrink)) {
            query.put("DateOptions", request.dateOptionsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.locationOptionsShrink)) {
            query.put("LocationOptions", request.locationOptionsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateLocationDateClusteringTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateLocationDateClusteringTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></p>
     * <blockquote>
     * <p>Notice: The completion time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * <ul>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Each time you call this operation, the files in the dataset are processed <strong>incrementally</strong>. You can call this operation on a regular basis to process new files based on the newly added files.</li>
     * <li>After the clustering is complete, you can call the <a href="https://help.aliyun.com/document_detail/478189.html">QueryLocationDateClusters</a> operation to obtain the clustering results.</li>
     * <li>Deleting files from a dataset does not change the spatiotemporal clusters. To delete existing spatiotemporal clusters, call the <a href="https://help.aliyun.com/document_detail/478191.html">DeleteLocationDateCluster</a> operation. </li>
     * <li>This operation is asynchronous. After the task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="~~GetTask~~">GetTask</a> or <a href="~~ListTasks~~">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a spatiotemporal clustering task. It classifies files such as images and videos that are indexed in a dataset and contain capture time and location information based on time and geographic location. These clusters can represent content captured during a trip or at different living and working places. By analyzing the locations and time ranges of these clusters, you can classify and select media files, and generate photo and video stories.</p>
     * 
     * @param request CreateLocationDateClusteringTaskRequest
     * @return CreateLocationDateClusteringTaskResponse
     */
    public CreateLocationDateClusteringTaskResponse createLocationDateClusteringTask(CreateLocationDateClusteringTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createLocationDateClusteringTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that an available project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate execution.</p>
     * </blockquote>
     * </li>
     * <li>When you use this operation for media transcoding, only one video, audio, or subtitle stream is processed by default. You can configure the number of video, audio, or subtitle streams to be processed.</li>
     * <li>When you use this operation for media concatenation, a maximum of 11 media files are supported. The configured parameters such as transcoding and frame extraction apply to the concatenated media data.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days and cannot be retrieved after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an asynchronous media transcoding task. Provides audio and video media file processing capabilities such as media transcoding, media concatenation, video frame extraction, and video-to-animated-image conversion.</p>
     * 
     * @param tmpReq CreateMediaConvertTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMediaConvertTaskResponse
     */
    public CreateMediaConvertTaskResponse createMediaConvertTaskWithOptions(CreateMediaConvertTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateMediaConvertTaskShrinkRequest request = new CreateMediaConvertTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sources)) {
            request.sourcesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sources, "Sources", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.targetGroups)) {
            request.targetGroupsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.targetGroups, "TargetGroups", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.targets)) {
            request.targetsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.targets, "Targets", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alignmentIndex)) {
            query.put("AlignmentIndex", request.alignmentIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourcesShrink)) {
            query.put("Sources", request.sourcesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetGroupsShrink)) {
            query.put("TargetGroups", request.targetGroupsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetsShrink)) {
            query.put("Targets", request.targetsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMediaConvertTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMediaConvertTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that an available project exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee immediate execution.</p>
     * </blockquote>
     * </li>
     * <li>When you use this operation for media transcoding, only one video, audio, or subtitle stream is processed by default. You can configure the number of video, audio, or subtitle streams to be processed.</li>
     * <li>When you use this operation for media concatenation, a maximum of 11 media files are supported. The configured parameters such as transcoding and frame extraction apply to the concatenated media data.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days and cannot be retrieved after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an asynchronous media transcoding task. Provides audio and video media file processing capabilities such as media transcoding, media concatenation, video frame extraction, and video-to-animated-image conversion.</p>
     * 
     * @param request CreateMediaConvertTaskRequest
     * @return CreateMediaConvertTaskResponse
     */
    public CreateMediaConvertTaskResponse createMediaConvertTask(CreateMediaConvertTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createMediaConvertTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM).</strong><blockquote>
     * <p>Notice: The execution time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * </li>
     * <li>Supported input file formats:<ul>
     * <li>Word processor documents (Word): doc, docx, wps, wpss, docm, dotm, dot, and dotx.</li>
     * <li>Presentation documents (PowerPoint): pptx, ppt, pot, potx, pps, ppsx, dps, dpt, pptm, potm, ppsm, and dpss.</li>
     * <li>Spreadsheet documents (Excel): xls, xlt, et, ett, xlsx, xltx, csv, xlsb, xlsm, xltm, and ets.</li>
     * <li>PDF documents: pdf.</li>
     * </ul>
     * </li>
     * <li>Supported output file formats:<ul>
     * <li>Images: png and jpg.</li>
     * <li>Text: txt.</li>
     * <li>PDF: pdf.</li>
     * </ul>
     * </li>
     * <li>The maximum size of a single file is 200 MB. This limit cannot be changed.</li>
     * <li>If a file is large or its content is complex, the conversion may time out.</li>
     * <li>The number of requests per second is limited to 50 for a single user.</li>
     * <li>Task information is stored for only 7 days after a task starts. After this period, the information cannot be retrieved. You can promptly obtain task information using one of the following methods:<ul>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information.</li>
     * <li>You can activate Message Service (MNS) in the same region as IMM and configure a subscription to promptly receive task information notifications. For more information about the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>. For more information about the MNS software development kit (SDK), see <a href="https://help.aliyun.com/document_detail/32449.html">Receive and delete messages</a>.</li>
     * <li>You can activate RocketMQ in the same region as IMM, and create a RocketMQ 4.0 instance, a topic, and a group to promptly receive task information notifications. For more information about the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>. For more information about how to use RocketMQ, see <a href="https://help.aliyun.com/document_detail/169009.html">Use an SDK for HTTP to send and receive normal messages</a>.</li>
     * <li>You can activate and connect to <a href="https://www.aliyun.com/product/aliware/eventbridge">EventBridge</a> in the same region as IMM to promptly receive task information notifications. For more information, see <a href="https://help.aliyun.com/document_detail/205730.html">Intelligent Media Management IMM events</a>.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a document conversion task that converts documents, such as Word, PowerPoint, Excel, and PDF files, stored in Object Storage Service (OSS) into images, text files, or PDF files.</p>
     * 
     * @param tmpReq CreateOfficeConversionTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOfficeConversionTaskResponse
     */
    public CreateOfficeConversionTaskResponse createOfficeConversionTaskWithOptions(CreateOfficeConversionTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateOfficeConversionTaskShrinkRequest request = new CreateOfficeConversionTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sources)) {
            request.sourcesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sources, "Sources", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.trimPolicy)) {
            request.trimPolicyShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.trimPolicy, "TrimPolicy", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endPage)) {
            query.put("EndPage", request.endPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.firstPage)) {
            query.put("FirstPage", request.firstPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fitToHeight)) {
            query.put("FitToHeight", request.fitToHeight);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fitToWidth)) {
            query.put("FitToWidth", request.fitToWidth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.holdLineFeed)) {
            query.put("HoldLineFeed", request.holdLineFeed);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.imageDPI)) {
            query.put("ImageDPI", request.imageDPI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.longPicture)) {
            query.put("LongPicture", request.longPicture);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.longText)) {
            query.put("LongText", request.longText);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxSheetColumn)) {
            query.put("MaxSheetColumn", request.maxSheetColumn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxSheetRow)) {
            query.put("MaxSheetRow", request.maxSheetRow);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pages)) {
            query.put("Pages", request.pages);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paperHorizontal)) {
            query.put("PaperHorizontal", request.paperHorizontal);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paperSize)) {
            query.put("PaperSize", request.paperSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            query.put("Password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quality)) {
            query.put("Quality", request.quality);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scalePercentage)) {
            query.put("ScalePercentage", request.scalePercentage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sheetCount)) {
            query.put("SheetCount", request.sheetCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sheetIndex)) {
            query.put("SheetIndex", request.sheetIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.showComments)) {
            query.put("ShowComments", request.showComments);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceType)) {
            query.put("SourceType", request.sourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startPage)) {
            query.put("StartPage", request.startPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetType)) {
            query.put("TargetType", request.targetType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetURI)) {
            query.put("TargetURI", request.targetURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetURIPrefix)) {
            query.put("TargetURIPrefix", request.targetURIPrefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trimPolicyShrink)) {
            query.put("TrimPolicy", request.trimPolicyShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.sourcesShrink)) {
            body.put("Sources", request.sourcesShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOfficeConversionTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateOfficeConversionTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM).</strong><blockquote>
     * <p>Notice: The execution time of asynchronous tasks is not guaranteed.</p>
     * </blockquote>
     * </li>
     * <li>Supported input file formats:<ul>
     * <li>Word processor documents (Word): doc, docx, wps, wpss, docm, dotm, dot, and dotx.</li>
     * <li>Presentation documents (PowerPoint): pptx, ppt, pot, potx, pps, ppsx, dps, dpt, pptm, potm, ppsm, and dpss.</li>
     * <li>Spreadsheet documents (Excel): xls, xlt, et, ett, xlsx, xltx, csv, xlsb, xlsm, xltm, and ets.</li>
     * <li>PDF documents: pdf.</li>
     * </ul>
     * </li>
     * <li>Supported output file formats:<ul>
     * <li>Images: png and jpg.</li>
     * <li>Text: txt.</li>
     * <li>PDF: pdf.</li>
     * </ul>
     * </li>
     * <li>The maximum size of a single file is 200 MB. This limit cannot be changed.</li>
     * <li>If a file is large or its content is complex, the conversion may time out.</li>
     * <li>The number of requests per second is limited to 50 for a single user.</li>
     * <li>Task information is stored for only 7 days after a task starts. After this period, the information cannot be retrieved. You can promptly obtain task information using one of the following methods:<ul>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information.</li>
     * <li>You can activate Message Service (MNS) in the same region as IMM and configure a subscription to promptly receive task information notifications. For more information about the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>. For more information about the MNS software development kit (SDK), see <a href="https://help.aliyun.com/document_detail/32449.html">Receive and delete messages</a>.</li>
     * <li>You can activate RocketMQ in the same region as IMM, and create a RocketMQ 4.0 instance, a topic, and a group to promptly receive task information notifications. For more information about the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>. For more information about how to use RocketMQ, see <a href="https://help.aliyun.com/document_detail/169009.html">Use an SDK for HTTP to send and receive normal messages</a>.</li>
     * <li>You can activate and connect to <a href="https://www.aliyun.com/product/aliware/eventbridge">EventBridge</a> in the same region as IMM to promptly receive task information notifications. For more information, see <a href="https://help.aliyun.com/document_detail/205730.html">Intelligent Media Management IMM events</a>.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a document conversion task that converts documents, such as Word, PowerPoint, Excel, and PDF files, stored in Object Storage Service (OSS) into images, text files, or PDF files.</p>
     * 
     * @param request CreateOfficeConversionTaskRequest
     * @return CreateOfficeConversionTaskResponse
     */
    public CreateOfficeConversionTaskResponse createOfficeConversionTask(CreateOfficeConversionTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createOfficeConversionTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The project name must be unique within a region.</p>
     * <ul>
     * <li>The number of projects you can create is limited. By default, you can create up to 100 projects. To increase the quota, submit a ticket or search for the DingTalk group number 88490020073 in DingTalk to join the group and apply for an increase.</li>
     * <li>After you create a project, you can continue to create other Intelligent Media Management (IMM) resources:<ul>
     * <li><a href="https://help.aliyun.com/document_detail/478160.html">Create a dataset</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/479912.html">Create a trigger</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/606694.html">Create a batch task</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/478202.html">Create a binding task</a></li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a project.</p>
     * 
     * @param tmpReq CreateProjectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateProjectResponse
     */
    public CreateProjectResponse createProjectWithOptions(CreateProjectRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateProjectShrinkRequest request = new CreateProjectShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "Tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxBindCount)) {
            query.put("DatasetMaxBindCount", request.datasetMaxBindCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxEntityCount)) {
            query.put("DatasetMaxEntityCount", request.datasetMaxEntityCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxFileCount)) {
            query.put("DatasetMaxFileCount", request.datasetMaxFileCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxRelationCount)) {
            query.put("DatasetMaxRelationCount", request.datasetMaxRelationCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxTotalFileSize)) {
            query.put("DatasetMaxTotalFileSize", request.datasetMaxTotalFileSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectMaxDatasetCount)) {
            query.put("ProjectMaxDatasetCount", request.projectMaxDatasetCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceRole)) {
            query.put("ServiceRole", request.serviceRole);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("Tag", request.tagShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateProject"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateProjectResponse());
    }

    /**
     * <b>description</b> :
     * <p>The project name must be unique within a region.</p>
     * <ul>
     * <li>The number of projects you can create is limited. By default, you can create up to 100 projects. To increase the quota, submit a ticket or search for the DingTalk group number 88490020073 in DingTalk to join the group and apply for an increase.</li>
     * <li>After you create a project, you can continue to create other Intelligent Media Management (IMM) resources:<ul>
     * <li><a href="https://help.aliyun.com/document_detail/478160.html">Create a dataset</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/479912.html">Create a trigger</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/606694.html">Create a batch task</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/478202.html">Create a binding task</a></li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a project.</p>
     * 
     * @param request CreateProjectRequest
     * @return CreateProjectResponse
     */
    public CreateProjectResponse createProject(CreateProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createProjectWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></p>
     * <blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee timeliness.</p>
     * </blockquote>
     * <ul>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Each time you call this operation, the files in the <code>Dataset</code> are processed <strong>incrementally</strong>. You can call this operation on a regular basis to process new files as they are added.</li>
     * <li>After the clustering is complete, you can call the <a href="https://help.aliyun.com/document_detail/611304.html">QuerySimilarImageClusters</a> operation to obtain the clustering results.</li>
     * <li>Each similar image cluster must contain at least two images. Deleting files from the dataset causes changes to the similar image clusters. If the number of images in a cluster drops below two after you delete images from the dataset, the cluster is automatically deleted.</li>
     * <li>This operation is asynchronous. After the task starts, the task information is retained for only 7 days and cannot be retrieved after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a similar image clustering task that groups images indexed in a dataset by similarity for scenarios such as image deduplication and selection. For example, you can use this feature to filter burst photos in an album.</p>
     * 
     * @param tmpReq CreateSimilarImageClusteringTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSimilarImageClusteringTaskResponse
     */
    public CreateSimilarImageClusteringTaskResponse createSimilarImageClusteringTaskWithOptions(CreateSimilarImageClusteringTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateSimilarImageClusteringTaskShrinkRequest request = new CreateSimilarImageClusteringTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSimilarImageClusteringTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSimilarImageClusteringTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></p>
     * <blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee timeliness.</p>
     * </blockquote>
     * <ul>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Each time you call this operation, the files in the <code>Dataset</code> are processed <strong>incrementally</strong>. You can call this operation on a regular basis to process new files as they are added.</li>
     * <li>After the clustering is complete, you can call the <a href="https://help.aliyun.com/document_detail/611304.html">QuerySimilarImageClusters</a> operation to obtain the clustering results.</li>
     * <li>Each similar image cluster must contain at least two images. Deleting files from the dataset causes changes to the similar image clusters. If the number of images in a cluster drops below two after you delete images from the dataset, the cluster is automatically deleted.</li>
     * <li>This operation is asynchronous. After the task starts, the task information is retained for only 7 days and cannot be retrieved after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a similar image clustering task that groups images indexed in a dataset by similarity for scenarios such as image deduplication and selection. For example, you can use this feature to filter burst photos in an album.</p>
     * 
     * @param request CreateSimilarImageClusteringTaskRequest
     * @return CreateSimilarImageClusteringTaskResponse
     */
    public CreateSimilarImageClusteringTaskResponse createSimilarImageClusteringTask(CreateSimilarImageClusteringTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSimilarImageClusteringTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM).</strong></li>
     * <li>Before calling this operation, index files to a dataset by calling <a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>, <a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a>, or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>.</li>
     * <li>This is an asynchronous operation. After a task starts, its information is saved for only 7 days. The information cannot be retrieved after this period. Call <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> with the returned TaskId to view task information. Alternatively, set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain task information from notification messages.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a story.</p>
     * 
     * @param tmpReq CreateStoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateStoryResponse
     */
    public CreateStoryResponse createStoryWithOptions(CreateStoryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateStoryShrinkRequest request = new CreateStoryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.address)) {
            request.addressShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.address, "Address", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.customLabels)) {
            request.customLabelsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.customLabels, "CustomLabels", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addressShrink)) {
            body.put("Address", request.addressShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customId)) {
            body.put("CustomId", request.customId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customLabelsShrink)) {
            body.put("CustomLabels", request.customLabelsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            body.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxFileCount)) {
            body.put("MaxFileCount", request.maxFileCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.minFileCount)) {
            body.put("MinFileCount", request.minFileCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notifyTopicName)) {
            body.put("NotifyTopicName", request.notifyTopicName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            body.put("ObjectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyEndTime)) {
            body.put("StoryEndTime", request.storyEndTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyName)) {
            body.put("StoryName", request.storyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyStartTime)) {
            body.put("StoryStartTime", request.storyStartTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storySubType)) {
            body.put("StorySubType", request.storySubType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyType)) {
            body.put("StoryType", request.storyType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateStory"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateStoryResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM).</strong></li>
     * <li>Before calling this operation, index files to a dataset by calling <a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>, <a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a>, or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>.</li>
     * <li>This is an asynchronous operation. After a task starts, its information is saved for only 7 days. The information cannot be retrieved after this period. Call <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> with the returned TaskId to view task information. Alternatively, set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain task information from notification messages.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a story.</p>
     * 
     * @param request CreateStoryRequest
     * @return CreateStoryResponse
     */
    public CreateStoryResponse createStory(CreateStoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createStoryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a trigger task. If you need to process data by using the <a href="https://help.aliyun.com/document_detail/99372.html">OSS data processing method</a>, make sure that you have <a href="https://help.aliyun.com/document_detail/478206.html">bound an OSS bucket</a>.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a trigger task that uses event sources such as OSS to trigger Intelligent Media Management (IMM) data processing, and supports multiple data processing templates to process media files such as images, videos, and documents.</p>
     * 
     * @param tmpReq CreateTriggerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateTriggerResponse
     */
    public CreateTriggerResponse createTriggerWithOptions(CreateTriggerRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateTriggerShrinkRequest request = new CreateTriggerShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.actions)) {
            request.actionsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.actions, "Actions", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.input)) {
            request.inputShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.input, "Input", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.actionsShrink)) {
            body.put("Actions", request.actionsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputShrink)) {
            body.put("Input", request.inputShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            body.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceRole)) {
            body.put("ServiceRole", request.serviceRole);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            body.put("Tags", request.tagsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateTrigger"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateTriggerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a trigger task. If you need to process data by using the <a href="https://help.aliyun.com/document_detail/99372.html">OSS data processing method</a>, make sure that you have <a href="https://help.aliyun.com/document_detail/478206.html">bound an OSS bucket</a>.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a trigger task that uses event sources such as OSS to trigger Intelligent Media Management (IMM) data processing, and supports multiple data processing templates to process media files such as images, videos, and documents.</p>
     * 
     * @param request CreateTriggerRequest
     * @return CreateTriggerResponse
     */
    public CreateTriggerResponse createTrigger(CreateTriggerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createTriggerWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/2747104.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have created a project in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee real-time processing.</p>
     * </blockquote>
     * </li>
     * <li>For more information about the features of this operation, see <a href="https://help.aliyun.com/document_detail/477189.html">Video label detection</a>.</li>
     * <li>This operation supports multiple video formats, such as MP4, MPEG-TS, MKV, MOV, AVI, FLV, and M3U8.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects scene, object, and event label information in video content. Scene information includes major categories such as natural landscapes, daily life scenes, and disaster scenes. Event information includes major categories such as talent shows, office work, performances, and production. Object information includes major categories such as tableware, electronic products, furniture, and vehicles. Video label detection currently supports more than 30 categories and thousands of labels.</p>
     * 
     * @param tmpReq CreateVideoLabelClassificationTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateVideoLabelClassificationTaskResponse
     */
    public CreateVideoLabelClassificationTaskResponse createVideoLabelClassificationTaskWithOptions(CreateVideoLabelClassificationTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateVideoLabelClassificationTaskShrinkRequest request = new CreateVideoLabelClassificationTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateVideoLabelClassificationTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateVideoLabelClassificationTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/2747104.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have created a project in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.<blockquote>
     * <p>Notice: Asynchronous tasks do not guarantee real-time processing.</p>
     * </blockquote>
     * </li>
     * <li>For more information about the features of this operation, see <a href="https://help.aliyun.com/document_detail/477189.html">Video label detection</a>.</li>
     * <li>This operation supports multiple video formats, such as MP4, MPEG-TS, MKV, MOV, AVI, FLV, and M3U8.</li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned <code>TaskId</code> and view the task information. You can also configure the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects scene, object, and event label information in video content. Scene information includes major categories such as natural landscapes, daily life scenes, and disaster scenes. Event information includes major categories such as talent shows, office work, performances, and production. Object information includes major categories such as tableware, electronic products, furniture, and vehicles. Video label detection currently supports more than 30 categories and thousands of labels.</p>
     * 
     * @param request CreateVideoLabelClassificationTaskRequest
     * @return CreateVideoLabelClassificationTaskResponse
     */
    public CreateVideoLabelClassificationTaskResponse createVideoLabelClassificationTask(CreateVideoLabelClassificationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createVideoLabelClassificationTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></li>
     * <li>Detection results are returned through asynchronous message notifications. Valid values of the Suggestion field in the asynchronous message notification:<ul>
     * <li>pass: Approved. No non-compliant content is detected.</li>
     * <li>block: Blocked. Non-compliant content is detected. The Categories field indicates the non-compliant categories. For more information about the categories, see <a href="https://help.aliyun.com/document_detail/2743995.html">Content moderation results</a>.</li>
     * <li>review: Manual review required. After the manual review is completed, another asynchronous message notification is sent to inform you of the manual review result.</li>
     * </ul>
     * </li>
     * <li>Requirements for video frame capture:<ul>
     * <li>Video frame URLs support the following protocols: HTTP and HTTPS.</li>
     * <li>Video frames support the following formats: PNG, JPG, JPEG, BMP, GIF, and WEBP.</li>
     * <li>The size of a video frame cannot exceed 10 MB.</li>
     * <li>The resolution of a video frame should be no less than 256 × 256 pixels. A lower resolution may affect the recognition accuracy.</li>
     * <li>The response time of the video detection API operation depends on the download time of video frames. Make sure that the storage service where the video frames are stored is stable and reliable. We recommend that you use Alibaba Cloud Object Storage Service (OSS) or Content Delivery Network (CDN) caching.</li>
     * </ul>
     * </li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.&gt;</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects risky or non-compliant content in videos, including intelligent pornography detection, terrorism and political content detection, text and image violation detection, undesirable scene detection, and logo detection.</p>
     * 
     * @param tmpReq CreateVideoModerationTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateVideoModerationTaskResponse
     */
    public CreateVideoModerationTaskResponse createVideoModerationTaskWithOptions(CreateVideoModerationTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateVideoModerationTaskShrinkRequest request = new CreateVideoModerationTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.scenes)) {
            request.scenesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.scenes, "Scenes", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.interval)) {
            query.put("Interval", request.interval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxFrames)) {
            query.put("MaxFrames", request.maxFrames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scenesShrink)) {
            query.put("Scenes", request.scenesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateVideoModerationTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateVideoModerationTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong>
     * <notice>Asynchronous tasks do not guarantee timeliness.</notice></li>
     * <li>Detection results are returned through asynchronous message notifications. Valid values of the Suggestion field in the asynchronous message notification:<ul>
     * <li>pass: Approved. No non-compliant content is detected.</li>
     * <li>block: Blocked. Non-compliant content is detected. The Categories field indicates the non-compliant categories. For more information about the categories, see <a href="https://help.aliyun.com/document_detail/2743995.html">Content moderation results</a>.</li>
     * <li>review: Manual review required. After the manual review is completed, another asynchronous message notification is sent to inform you of the manual review result.</li>
     * </ul>
     * </li>
     * <li>Requirements for video frame capture:<ul>
     * <li>Video frame URLs support the following protocols: HTTP and HTTPS.</li>
     * <li>Video frames support the following formats: PNG, JPG, JPEG, BMP, GIF, and WEBP.</li>
     * <li>The size of a video frame cannot exceed 10 MB.</li>
     * <li>The resolution of a video frame should be no less than 256 × 256 pixels. A lower resolution may affect the recognition accuracy.</li>
     * <li>The response time of the video detection API operation depends on the download time of video frames. Make sure that the storage service where the video frames are stored is stable and reliable. We recommend that you use Alibaba Cloud Object Storage Service (OSS) or Content Delivery Network (CDN) caching.</li>
     * </ul>
     * </li>
     * <li>This operation is asynchronous. After a task starts, the task information is retained for only 7 days. You cannot obtain the task information after 7 days. Call the <a href="https://help.aliyun.com/document_detail/478241.html">GetTask</a> or <a href="https://help.aliyun.com/document_detail/478242.html">ListTasks</a> operation to obtain the returned TaskId and view the task information. You can also set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> parameter to obtain the task information through message notifications.&gt;</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects risky or non-compliant content in videos, including intelligent pornography detection, terrorism and political content detection, text and image violation detection, undesirable scene detection, and logo detection.</p>
     * 
     * @param request CreateVideoModerationTaskRequest
     * @return CreateVideoModerationTaskResponse
     */
    public CreateVideoModerationTaskResponse createVideoModerationTask(CreateVideoModerationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createVideoModerationTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can delete a batch task only when it is in the Ready, Failed, Suspended, or Succeeded state. You cannot delete tasks in other running states.</li>
     * <li>Before deleting a batch task, call <a href="https://help.aliyun.com/document_detail/479922.html">GetBatch</a> to query the batch task status and ensure that the task can be successfully deleted.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified batch task.</p>
     * 
     * @param request DeleteBatchRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteBatchResponse
     */
    public DeleteBatchResponse deleteBatchWithOptions(DeleteBatchRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteBatch"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteBatchResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can delete a batch task only when it is in the Ready, Failed, Suspended, or Succeeded state. You cannot delete tasks in other running states.</li>
     * <li>Before deleting a batch task, call <a href="https://help.aliyun.com/document_detail/479922.html">GetBatch</a> to query the batch task status and ensure that the task can be successfully deleted.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified batch task.</p>
     * 
     * @param request DeleteBatchRequest
     * @return DeleteBatchResponse
     */
    public DeleteBatchResponse deleteBatch(DeleteBatchRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteBatchWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).\<em>\</em>\<em>\</em></li>
     * <li>If you delete a binding, new changes in the OSS bucket are not synchronized to the dataset. Exercise caution when you perform this operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes the binding between a dataset and an Object Storage Service (OSS) bucket.</p>
     * 
     * @param request DeleteBindingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteBindingResponse
     */
    public DeleteBindingResponse deleteBindingWithOptions(DeleteBindingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.URI)) {
            query.put("URI", request.URI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteBinding"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteBindingResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).\<em>\</em>\<em>\</em></li>
     * <li>If you delete a binding, new changes in the OSS bucket are not synchronized to the dataset. Exercise caution when you perform this operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes the binding between a dataset and an Object Storage Service (OSS) bucket.</p>
     * 
     * @param request DeleteBindingRequest
     * @return DeleteBindingResponse
     */
    public DeleteBindingResponse deleteBinding(DeleteBindingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteBindingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you delete a dataset, make sure that you have deleted all index files created in the dataset. For more information about how to delete index files, refer to <a href="https://help.aliyun.com/document_detail/478172.html">DeleteFileMeta</a> and <a href="https://help.aliyun.com/document_detail/478173.html">BatchDeleteFileMeta</a>.</li>
     * <li>Before you delete a <a href="https://help.aliyun.com/document_detail/478160.html">dataset</a>, make sure that you have dissociated the dataset from the OSS bucket. For more information about how to dissociate the dataset, refer to <a href="https://help.aliyun.com/document_detail/478205.html">DeleteBinding</a>. Even if you set the <code>Cleanup</code> request parameter of <a href="https://help.aliyun.com/document_detail/478205.html">DeleteBinding</a> to <code>true</code>, manually added index files are not deleted. In this case, you must still use <a href="https://help.aliyun.com/document_detail/478172.html">DeleteFileMeta</a> and <a href="https://help.aliyun.com/document_detail/478173.html">BatchDeleteFileMeta</a> to manually delete the index files. For more information about the differences between automatically and manually created index files, refer to <a href="https://help.aliyun.com/document_detail/478166.html">Create metadata indexes</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a dataset.</p>
     * 
     * @param request DeleteDatasetRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDatasetResponse
     */
    public DeleteDatasetResponse deleteDatasetWithOptions(DeleteDatasetRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataset"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDatasetResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you delete a dataset, make sure that you have deleted all index files created in the dataset. For more information about how to delete index files, refer to <a href="https://help.aliyun.com/document_detail/478172.html">DeleteFileMeta</a> and <a href="https://help.aliyun.com/document_detail/478173.html">BatchDeleteFileMeta</a>.</li>
     * <li>Before you delete a <a href="https://help.aliyun.com/document_detail/478160.html">dataset</a>, make sure that you have dissociated the dataset from the OSS bucket. For more information about how to dissociate the dataset, refer to <a href="https://help.aliyun.com/document_detail/478205.html">DeleteBinding</a>. Even if you set the <code>Cleanup</code> request parameter of <a href="https://help.aliyun.com/document_detail/478205.html">DeleteBinding</a> to <code>true</code>, manually added index files are not deleted. In this case, you must still use <a href="https://help.aliyun.com/document_detail/478172.html">DeleteFileMeta</a> and <a href="https://help.aliyun.com/document_detail/478173.html">BatchDeleteFileMeta</a> to manually delete the index files. For more information about the differences between automatically and manually created index files, refer to <a href="https://help.aliyun.com/document_detail/478166.html">Create metadata indexes</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a dataset.</p>
     * 
     * @param request DeleteDatasetRequest
     * @return DeleteDatasetResponse
     */
    public DeleteDatasetResponse deleteDataset(DeleteDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDatasetWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>A success response is returned regardless of whether the metadata of the file exists in the dataset.<blockquote>
     * <ul>
     * <li>Deleting metadata in a dataset <strong>does not</strong> delete the files stored in OSS or PDS. To delete the files, use the operations provided by OSS or PDS.</li>
     * </ul>
     * </blockquote>
     * </li>
     * <li>When you delete the metadata of a file, the corresponding face clustering group information and stories (if any) are updated accordingly, but the spatiotemporal clustering remains unchanged.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes the metadata of a file from a dataset.</p>
     * 
     * @param request DeleteFileMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteFileMetaResponse
     */
    public DeleteFileMetaResponse deleteFileMetaWithOptions(DeleteFileMetaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.URI)) {
            query.put("URI", request.URI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteFileMeta"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteFileMetaResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>A success response is returned regardless of whether the metadata of the file exists in the dataset.<blockquote>
     * <ul>
     * <li>Deleting metadata in a dataset <strong>does not</strong> delete the files stored in OSS or PDS. To delete the files, use the operations provided by OSS or PDS.</li>
     * </ul>
     * </blockquote>
     * </li>
     * <li>When you delete the metadata of a file, the corresponding face clustering group information and stories (if any) are updated accordingly, but the spatiotemporal clustering remains unchanged.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes the metadata of a file from a dataset.</p>
     * 
     * @param request DeleteFileMetaRequest
     * @return DeleteFileMetaResponse
     */
    public DeleteFileMetaResponse deleteFileMeta(DeleteFileMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteFileMetaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management before you call this operation.</strong></li>
     * <li>Before you call this operation, call the <a href="https://help.aliyun.com/document_detail/478188.html">CreateLocationDateClusteringTask</a> operation to perform spatiotemporal clustering.</li>
     * <li>A success response is returned regardless of whether the specified spatiotemporal clustering group ID exists.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a spatiotemporal clustering group.</p>
     * 
     * @param request DeleteLocationDateClusterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteLocationDateClusterResponse
     */
    public DeleteLocationDateClusterResponse deleteLocationDateClusterWithOptions(DeleteLocationDateClusterRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            body.put("ObjectId", request.objectId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteLocationDateCluster"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteLocationDateClusterResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management before you call this operation.</strong></li>
     * <li>Before you call this operation, call the <a href="https://help.aliyun.com/document_detail/478188.html">CreateLocationDateClusteringTask</a> operation to perform spatiotemporal clustering.</li>
     * <li>A success response is returned regardless of whether the specified spatiotemporal clustering group ID exists.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a spatiotemporal clustering group.</p>
     * 
     * @param request DeleteLocationDateClusterRequest
     * @return DeleteLocationDateClusterResponse
     */
    public DeleteLocationDateClusterResponse deleteLocationDateCluster(DeleteLocationDateClusterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteLocationDateClusterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you delete a project, make sure that all resources in the project, such as datasets, bindings, batch processing tasks, and triggers, are deleted. For more information, see <a href="https://help.aliyun.com/document_detail/478164.html">DeleteDataset</a>, <a href="https://help.aliyun.com/document_detail/479918.html">DeleteBatch</a>, and <a href="https://help.aliyun.com/document_detail/479915.html">DeleteTrigger</a>.</li>
     * <li>After a project is deleted, all resources used by the project are recycled, and all related data is lost and cannot be recovered.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a project.</p>
     * 
     * @param request DeleteProjectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteProjectResponse
     */
    public DeleteProjectResponse deleteProjectWithOptions(DeleteProjectRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteProject"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteProjectResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you delete a project, make sure that all resources in the project, such as datasets, bindings, batch processing tasks, and triggers, are deleted. For more information, see <a href="https://help.aliyun.com/document_detail/478164.html">DeleteDataset</a>, <a href="https://help.aliyun.com/document_detail/479918.html">DeleteBatch</a>, and <a href="https://help.aliyun.com/document_detail/479915.html">DeleteTrigger</a>.</li>
     * <li>After a project is deleted, all resources used by the project are recycled, and all related data is lost and cannot be recovered.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a project.</p>
     * 
     * @param request DeleteProjectRequest
     * @return DeleteProjectResponse
     */
    public DeleteProjectResponse deleteProject(DeleteProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteProjectWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have indexed file metadata into the dataset automatically by calling the <a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a> operation or manually by calling the <a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a> operation.</li>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478193.html">CreateStory</a> or <a href="https://help.aliyun.com/document_detail/478196.html">CreateCustomizedStory</a> operation to create a story.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a story.</p>
     * 
     * @param request DeleteStoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteStoryResponse
     */
    public DeleteStoryResponse deleteStoryWithOptions(DeleteStoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            query.put("ObjectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteStory"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteStoryResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have indexed file metadata into the dataset automatically by calling the <a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a> operation or manually by calling the <a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a> operation.</li>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478193.html">CreateStory</a> or <a href="https://help.aliyun.com/document_detail/478196.html">CreateCustomizedStory</a> operation to create a story.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a story.</p>
     * 
     * @param request DeleteStoryRequest
     * @return DeleteStoryResponse
     */
    public DeleteStoryResponse deleteStory(DeleteStoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteStoryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can delete a trigger when the task is in the Ready, Failed, Suspended, or Succeeded state. You cannot delete a trigger for a task that is in the Running state.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified trigger.</p>
     * 
     * @param request DeleteTriggerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteTriggerResponse
     */
    public DeleteTriggerResponse deleteTriggerWithOptions(DeleteTriggerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteTrigger"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteTriggerResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can delete a trigger when the task is in the Ready, Failed, Suspended, or Succeeded state. You cannot delete a trigger for a task that is in the Running state.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified trigger.</p>
     * 
     * @param request DeleteTriggerRequest
     * @return DeleteTriggerResponse
     */
    public DeleteTriggerResponse deleteTrigger(DeleteTriggerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteTriggerWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/88317.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that the project is bound to a bucket. For more information, see <a href="https://help.aliyun.com/document_detail/478206.html">AttachOSSBucket</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Unbinds an Object Storage Service (OSS) bucket from the corresponding project.</p>
     * 
     * @param request DetachOSSBucketRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetachOSSBucketResponse
     */
    public DetachOSSBucketResponse detachOSSBucketWithOptions(DetachOSSBucketRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.OSSBucket)) {
            query.put("OSSBucket", request.OSSBucket);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetachOSSBucket"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetachOSSBucketResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/88317.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that the project is bound to a bucket. For more information, see <a href="https://help.aliyun.com/document_detail/478206.html">AttachOSSBucket</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Unbinds an Object Storage Service (OSS) bucket from the corresponding project.</p>
     * 
     * @param request DetachOSSBucketRequest
     * @return DetachOSSBucketResponse
     */
    public DetachOSSBucketResponse detachOSSBucket(DetachOSSBucketRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detachOSSBucketWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that an Intelligent Media Management (IMM) project is created. For information about how to create a project, see <a href="https://help.aliyun.com/document_detail/478153.html">CreateProject</a>.</p>
     * <ul>
     * <li>For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits on images</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects human body information, such as the confidence level and body bounding box, in an image.</p>
     * 
     * @param tmpReq DetectImageBodiesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectImageBodiesResponse
     */
    public DetectImageBodiesResponse detectImageBodiesWithOptions(DetectImageBodiesRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DetectImageBodiesShrinkRequest request = new DetectImageBodiesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sensitivity)) {
            query.put("Sensitivity", request.sensitivity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectImageBodies"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectImageBodiesResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that an Intelligent Media Management (IMM) project is created. For information about how to create a project, see <a href="https://help.aliyun.com/document_detail/478153.html">CreateProject</a>.</p>
     * <ul>
     * <li>For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits on images</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects human body information, such as the confidence level and body bounding box, in an image.</p>
     * 
     * @param request DetectImageBodiesRequest
     * @return DetectImageBodiesResponse
     */
    public DetectImageBodiesResponse detectImageBodies(DetectImageBodiesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectImageBodiesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</p>
     * 
     * <b>summary</b> : 
     * <p>Detects the outline data, attributes, and license plate information of vehicles in an image. The vehicle attributes include the vehicle color (CarColor) and vehicle type (CarType). The license plate information includes the recognition content (Content) and plate frame (Boundary).</p>
     * 
     * @param tmpReq DetectImageCarsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectImageCarsResponse
     */
    public DetectImageCarsResponse detectImageCarsWithOptions(DetectImageCarsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DetectImageCarsShrinkRequest request = new DetectImageCarsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectImageCars"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectImageCarsResponse());
    }

    /**
     * <b>description</b> :
     * <p>  For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</p>
     * 
     * <b>summary</b> : 
     * <p>Detects the outline data, attributes, and license plate information of vehicles in an image. The vehicle attributes include the vehicle color (CarColor) and vehicle type (CarType). The license plate information includes the recognition content (Content) and plate frame (Boundary).</p>
     * 
     * @param request DetectImageCarsRequest
     * @return DetectImageCarsResponse
     */
    public DetectImageCarsResponse detectImageCars(DetectImageCarsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectImageCarsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits on images</a>.</p>
     * 
     * <b>summary</b> : 
     * <p>Detects barcodes and QR codes in an image.</p>
     * 
     * @param tmpReq DetectImageCodesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectImageCodesResponse
     */
    public DetectImageCodesResponse detectImageCodesWithOptions(DetectImageCodesRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DetectImageCodesShrinkRequest request = new DetectImageCodesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectImageCodes"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectImageCodesResponse());
    }

    /**
     * <b>description</b> :
     * <p>  For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits on images</a>.</p>
     * 
     * <b>summary</b> : 
     * <p>Detects barcodes and QR codes in an image.</p>
     * 
     * @param request DetectImageCodesRequest
     * @return DetectImageCodesResponse
     */
    public DetectImageCodesResponse detectImageCodes(DetectImageCodesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectImageCodesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Detects visually optimal cropping regions in an image at a specified aspect ratio by using AI model capabilities.</p>
     * 
     * @param tmpReq DetectImageCroppingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectImageCroppingResponse
     */
    public DetectImageCroppingResponse detectImageCroppingWithOptions(DetectImageCroppingRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DetectImageCroppingShrinkRequest request = new DetectImageCroppingShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.inclusionHints)) {
            request.inclusionHintsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.inclusionHints, "InclusionHints", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aspectRatios)) {
            query.put("AspectRatios", request.aspectRatios);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inclusionHintsShrink)) {
            query.put("InclusionHints", request.inclusionHintsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectImageCropping"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectImageCroppingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Detects visually optimal cropping regions in an image at a specified aspect ratio by using AI model capabilities.</p>
     * 
     * @param request DetectImageCroppingRequest
     * @return DetectImageCroppingResponse
     */
    public DetectImageCroppingResponse detectImageCropping(DetectImageCroppingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectImageCroppingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects faces from an image, including face boundary information, attributes, and quality. The boundary information includes the distance from the y-coordinate of the vertex to the top edge (Top), distance from the x-coordinate of the vertex to the left edge (Left), height (Height), and width (Width). Face attributes include the age (Age), age standard deviation (AgeSD), gender (Gender), emotion (Emotion), mouth opening (Mouth), beard (Beard), hat wearing (Hat), mask wearing (Mask), glasses wearing (Glasses), head orientation (HeadPose), attractiveness (Attractive), and confidence levels for preceding attributes. Quality information includes the face quality score (FaceQuality) and face resolution (Sharpness).</p>
     * 
     * @param tmpReq DetectImageFacesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectImageFacesResponse
     */
    public DetectImageFacesResponse detectImageFacesWithOptions(DetectImageFacesRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DetectImageFacesShrinkRequest request = new DetectImageFacesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectImageFaces"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectImageFacesResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>For information about the image encoding formats supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects faces from an image, including face boundary information, attributes, and quality. The boundary information includes the distance from the y-coordinate of the vertex to the top edge (Top), distance from the x-coordinate of the vertex to the left edge (Left), height (Height), and width (Width). Face attributes include the age (Age), age standard deviation (AgeSD), gender (Gender), emotion (Emotion), mouth opening (Mouth), beard (Beard), hat wearing (Hat), mask wearing (Mask), glasses wearing (Glasses), head orientation (HeadPose), attractiveness (Attractive), and confidence levels for preceding attributes. Quality information includes the face quality score (FaceQuality) and face resolution (Sharpness).</p>
     * 
     * @param request DetectImageFacesRequest
     * @return DetectImageFacesResponse
     */
    public DetectImageFacesResponse detectImageFaces(DetectImageFacesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectImageFacesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).\<em>\</em>\<em>\</em></li>
     * <li>Make sure that an IMM <a href="https://help.aliyun.com/document_detail/478273.html">project</a> is created. For information about how to create a project, see <a href="https://help.aliyun.com/document_detail/478153.html">CreateProject</a>.</li>
     * <li>For more information about the features of this operation, see <a href="https://help.aliyun.com/document_detail/477179.html">Image label detection</a>.</li>
     * <li>For more information about the input images supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits on images</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects scene, object, and event information in an image. Scene information includes natural landscapes, daily life, and disasters. Event information includes talent shows, office events, performances, and production events. Object information includes tableware, electronics, furniture, and transportation. The DetectImageLabels operation supports more than 30 different categories and thousands of labels.</p>
     * 
     * @param tmpReq DetectImageLabelsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectImageLabelsResponse
     */
    public DetectImageLabelsResponse detectImageLabelsWithOptions(DetectImageLabelsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DetectImageLabelsShrinkRequest request = new DetectImageLabelsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.threshold)) {
            query.put("Threshold", request.threshold);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectImageLabels"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectImageLabelsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).\<em>\</em>\<em>\</em></li>
     * <li>Make sure that an IMM <a href="https://help.aliyun.com/document_detail/478273.html">project</a> is created. For information about how to create a project, see <a href="https://help.aliyun.com/document_detail/478153.html">CreateProject</a>.</li>
     * <li>For more information about the features of this operation, see <a href="https://help.aliyun.com/document_detail/477179.html">Image label detection</a>.</li>
     * <li>For more information about the input images supported by this operation, see <a href="https://help.aliyun.com/document_detail/475569.html">Limits on images</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects scene, object, and event information in an image. Scene information includes natural landscapes, daily life, and disasters. Event information includes talent shows, office events, performances, and production events. Object information includes tableware, electronics, furniture, and transportation. The DetectImageLabels operation supports more than 30 different categories and thousands of labels.</p>
     * 
     * @param request DetectImageLabelsRequest
     * @return DetectImageLabelsResponse
     */
    public DetectImageLabelsResponse detectImageLabels(DetectImageLabelsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectImageLabelsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that an available project (<a href="https://help.aliyun.com/document_detail/478273.html">Project</a>) exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>For more information about the input images supported by this feature, see <a href="https://help.aliyun.com/document_detail/475569.html">Image limits</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Evaluates the visual quality of an image based on subjective aesthetics, considering factors such as composition, brightness, contrast, color, and clarity. This feature returns an image quality score ranging from 0 to 1, where a higher score indicates better visual quality.</p>
     * 
     * @param tmpReq DetectImageScoreRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectImageScoreResponse
     */
    public DetectImageScoreResponse detectImageScoreWithOptions(DetectImageScoreRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DetectImageScoreShrinkRequest request = new DetectImageScoreShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectImageScore"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectImageScoreResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that an available project (<a href="https://help.aliyun.com/document_detail/478273.html">Project</a>) exists in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>For more information about the input images supported by this feature, see <a href="https://help.aliyun.com/document_detail/475569.html">Image limits</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Evaluates the visual quality of an image based on subjective aesthetics, considering factors such as composition, brightness, contrast, color, and clarity. This feature returns an image quality score ranging from 0 to 1, where a higher score indicates better visual quality.</p>
     * 
     * @param request DetectImageScoreRequest
     * @return DetectImageScoreResponse
     */
    public DetectImageScoreResponse detectImageScore(DetectImageScoreRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectImageScoreWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>The size of the image cannot exceed 20 MB.</li>
     * <li>The shortest side of the image is not less than 20 px, and the longest side is not more than 30,000 px.</li>
     * <li>The aspect ratio of the image is less than 1:2.</li>
     * <li>We recommend that you do not use an image that is smaller than 15 px × 15 px in size. Otherwise, the recognition rate is low.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Recognizes and extracts text content from an image.</p>
     * 
     * @param tmpReq DetectImageTextsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectImageTextsResponse
     */
    public DetectImageTextsResponse detectImageTextsWithOptions(DetectImageTextsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DetectImageTextsShrinkRequest request = new DetectImageTextsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectImageTexts"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectImageTextsResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>The size of the image cannot exceed 20 MB.</li>
     * <li>The shortest side of the image is not less than 20 px, and the longest side is not more than 30,000 px.</li>
     * <li>The aspect ratio of the image is less than 1:2.</li>
     * <li>We recommend that you do not use an image that is smaller than 15 px × 15 px in size. Otherwise, the recognition rate is low.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Recognizes and extracts text content from an image.</p>
     * 
     * @param request DetectImageTextsRequest
     * @return DetectImageTextsResponse
     */
    public DetectImageTextsResponse detectImageTexts(DetectImageTextsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectImageTextsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you are familiar with the billing of Intelligent Media Management (IMM) and its <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a>.</strong></li>
     * <li>Before you call this operation, make sure that a project is available in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the metadata of a media file, including media format information and media stream information.</p>
     * 
     * @param tmpReq DetectMediaMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectMediaMetaResponse
     */
    public DetectMediaMetaResponse detectMediaMetaWithOptions(DetectMediaMetaRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DetectMediaMetaShrinkRequest request = new DetectMediaMetaShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectMediaMeta"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectMediaMetaResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you are familiar with the billing of Intelligent Media Management (IMM) and its <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a>.</strong></li>
     * <li>Before you call this operation, make sure that a project is available in the current region. For more information, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the metadata of a media file, including media format information and media stream information.</p>
     * 
     * @param request DetectMediaMetaRequest
     * @return DetectMediaMetaResponse
     */
    public DetectMediaMetaResponse detectMediaMeta(DetectMediaMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectMediaMetaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this API operation, make sure that you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Text compliance detection supports only Chinese.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects whether the specified text content contains non-compliant content such as pornography, advertising, spam, political content, or abuse.</p>
     * 
     * @param request DetectTextAnomalyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectTextAnomalyResponse
     */
    public DetectTextAnomalyResponse detectTextAnomalyWithOptions(DetectTextAnomalyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            query.put("Content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectTextAnomaly"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectTextAnomalyResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this API operation, make sure that you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong><blockquote>
     * <p>Text compliance detection supports only Chinese.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detects whether the specified text content contains non-compliant content such as pornography, advertising, spam, political content, or abuse.</p>
     * 
     * @param request DetectTextAnomalyRequest
     * @return DetectTextAnomalyResponse
     */
    public DetectTextAnomalyResponse detectTextAnomaly(DetectTextAnomalyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.detectTextAnomalyWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the billing of Intelligent Media Management (IMM).</p>
     * <ul>
     * <li>Make sure that an IMM project is created. For information about how to create a project, see <a href="https://help.aliyun.com/document_detail/478153.html">CreateProject</a>.</li>
     * <li>You can embed only text as blind watermarks to an image.</li>
     * <li>The format of the output image is the same as that of the input image.</li>
     * <li>A blind watermark can still be extracted even if attacks, such as compression, scaling, cropping, and color transformation, are performed on the image.</li>
     * <li>Pure black and white images and images with low resolution (roughly less than 200 px × 200 px,) are not supported.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Embeds specific textual information into an image as watermarks. These watermarks are visually imperceptible and do not affect the aesthetics of the image or the integrity of the original data. The watermarks can be extracted by using the CreateDecodeBlindWatermarkTask operation.</p>
     * 
     * @param request EncodeBlindWatermarkRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return EncodeBlindWatermarkResponse
     */
    public EncodeBlindWatermarkResponse encodeBlindWatermarkWithOptions(EncodeBlindWatermarkRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            query.put("Content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.imageQuality)) {
            query.put("ImageQuality", request.imageQuality);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.strengthLevel)) {
            query.put("StrengthLevel", request.strengthLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetURI)) {
            query.put("TargetURI", request.targetURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EncodeBlindWatermark"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EncodeBlindWatermarkResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the billing of Intelligent Media Management (IMM).</p>
     * <ul>
     * <li>Make sure that an IMM project is created. For information about how to create a project, see <a href="https://help.aliyun.com/document_detail/478153.html">CreateProject</a>.</li>
     * <li>You can embed only text as blind watermarks to an image.</li>
     * <li>The format of the output image is the same as that of the input image.</li>
     * <li>A blind watermark can still be extracted even if attacks, such as compression, scaling, cropping, and color transformation, are performed on the image.</li>
     * <li>Pure black and white images and images with low resolution (roughly less than 200 px × 200 px,) are not supported.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Embeds specific textual information into an image as watermarks. These watermarks are visually imperceptible and do not affect the aesthetics of the image or the integrity of the original data. The watermarks can be extracted by using the CreateDecodeBlindWatermarkTask operation.</p>
     * 
     * @param request EncodeBlindWatermarkRequest
     * @return EncodeBlindWatermarkResponse
     */
    public EncodeBlindWatermarkResponse encodeBlindWatermark(EncodeBlindWatermarkRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.encodeBlindWatermarkWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this interface, please make sure you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of the Intelligent Media Management product.</strong></li>
     * <li>Before calling this interface, ensure that there is an available project (<a href="https://help.aliyun.com/document_detail/478273.html">Project</a>) in the current Region. For more details, see <a href="https://help.aliyun.com/document_detail/478152.html">Project Management</a>.</li>
     * <li>Supports common Word, Excel, PPT, PDF, and TXT documents.</li>
     * <li>The file size must not exceed 200 MB. The extracted plain text file size should not exceed 2 MB (approximately 600,000 Chinese characters).<blockquote>
     * <p>Notice: If the document format is complex or the text volume is too large, a timeout error may occur. In such scenarios, it is recommended to use the <a href="478228">CreateOfficeConversionTask</a> interface and specify the output format as txt to achieve similar functionality.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Extract text from the document</p>
     * 
     * @param tmpReq ExtractDocumentTextRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExtractDocumentTextResponse
     */
    public ExtractDocumentTextResponse extractDocumentTextWithOptions(ExtractDocumentTextRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ExtractDocumentTextShrinkRequest request = new ExtractDocumentTextShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceType)) {
            query.put("SourceType", request.sourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExtractDocumentText"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExtractDocumentTextResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this interface, please make sure you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of the Intelligent Media Management product.</strong></li>
     * <li>Before calling this interface, ensure that there is an available project (<a href="https://help.aliyun.com/document_detail/478273.html">Project</a>) in the current Region. For more details, see <a href="https://help.aliyun.com/document_detail/478152.html">Project Management</a>.</li>
     * <li>Supports common Word, Excel, PPT, PDF, and TXT documents.</li>
     * <li>The file size must not exceed 200 MB. The extracted plain text file size should not exceed 2 MB (approximately 600,000 Chinese characters).<blockquote>
     * <p>Notice: If the document format is complex or the text volume is too large, a timeout error may occur. In such scenarios, it is recommended to use the <a href="478228">CreateOfficeConversionTask</a> interface and specify the output format as txt to achieve similar functionality.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Extract text from the document</p>
     * 
     * @param request ExtractDocumentTextRequest
     * @return ExtractDocumentTextResponse
     */
    public ExtractDocumentTextResponse extractDocumentText(ExtractDocumentTextRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.extractDocumentTextWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are for reference only. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * <li>For the fields that participate in the search, refer to the <a href="https://help.aliyun.com/document_detail/2743991.html">list of supported fields and operators</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the extracted file metadata, including fields such as the file name, tags, path, and custom tags. The metadata of a file is returned if the value of at least one field in the file metadata matches the specified string.</p>
     * 
     * @param tmpReq FuzzyQueryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return FuzzyQueryResponse
     */
    public FuzzyQueryResponse fuzzyQueryWithOptions(FuzzyQueryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        FuzzyQueryShrinkRequest request = new FuzzyQueryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.withFields)) {
            request.withFieldsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.withFields, "WithFields", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withFieldsShrink)) {
            query.put("WithFields", request.withFieldsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FuzzyQuery"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FuzzyQueryResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are for reference only. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * <li>For the fields that participate in the search, refer to the <a href="https://help.aliyun.com/document_detail/2743991.html">list of supported fields and operators</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the extracted file metadata, including fields such as the file name, tags, path, and custom tags. The metadata of a file is returned if the value of at least one field in the file metadata matches the specified string.</p>
     * 
     * @param request FuzzyQueryRequest
     * @return FuzzyQueryResponse
     */
    public FuzzyQueryResponse fuzzyQuery(FuzzyQueryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.fuzzyQueryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this operation, make sure that you fully understand the billing of Intelligent Media Management and its <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a>.</strong></li>
     * <li>Before invoking this operation, make sure that an active project exists in the current region. For details, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>By default, this operation processes only one video, audio, or subtitle stream. You can configure the number of video, audio, and subtitle streams to process.
     * <notice>The Video, Audio, and Subtitle parameters under Targets cannot all be empty. An empty value indicates that the corresponding processing is disabled. For example, if Video is empty, video processing is disabled and the output TS files do not contain a video stream.</notice></li>
     * <li>This operation requires the source video to have a minimum duration of approximately 0.x seconds, which varies depending on the output frame rate.</li>
     * <li>This operation supports generating both Media Playlists and Master Playlists. Pay attention to the metric descriptions in this document.</li>
     * <li>This is a synchronous operation. Synchronous or asynchronous transcoding is triggered only during playback or pre-transcoding. You can set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> message notification parameter to obtain the transcoding task result through message notifications.</li>
     * <li>For more information about this feature, see <a href="https://help.aliyun.com/document_detail/477192.html">Just-in-time transcoding</a>.</li>
     * <li>The data processing capability of OSS also provides a playlist generation feature, but it only supports generating Media Playlists with simplified parameters. For details, see <a href="https://help.aliyun.com/document_detail/2709281.html">Generate a playlist</a> in OSS data processing.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a just-in-time transcoding playlist that generates an M3U8 file from a video file, enables instant playback after playlist generation, and performs on-demand transcoding based on playback progress. Compared with offline transcoding, this significantly reduces transcoding wait time and greatly lowers transcoding and storage costs.</p>
     * 
     * @param tmpReq GenerateVideoPlaylistRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GenerateVideoPlaylistResponse
     */
    public GenerateVideoPlaylistResponse generateVideoPlaylistWithOptions(GenerateVideoPlaylistRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GenerateVideoPlaylistShrinkRequest request = new GenerateVideoPlaylistShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sourceSubtitles)) {
            request.sourceSubtitlesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sourceSubtitles, "SourceSubtitles", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.targets)) {
            request.targetsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.targets, "Targets", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.masterURI)) {
            query.put("MasterURI", request.masterURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.overwritePolicy)) {
            query.put("OverwritePolicy", request.overwritePolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceDuration)) {
            query.put("SourceDuration", request.sourceDuration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceStartTime)) {
            query.put("SourceStartTime", request.sourceStartTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceSubtitlesShrink)) {
            query.put("SourceSubtitles", request.sourceSubtitlesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            query.put("Tags", request.tagsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetsShrink)) {
            query.put("Targets", request.targetsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GenerateVideoPlaylist"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GenerateVideoPlaylistResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before using this operation, make sure that you fully understand the billing of Intelligent Media Management and its <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a>.</strong></li>
     * <li>Before invoking this operation, make sure that an active project exists in the current region. For details, see <a href="https://help.aliyun.com/document_detail/478152.html">Project management</a>.</li>
     * <li>By default, this operation processes only one video, audio, or subtitle stream. You can configure the number of video, audio, and subtitle streams to process.
     * <notice>The Video, Audio, and Subtitle parameters under Targets cannot all be empty. An empty value indicates that the corresponding processing is disabled. For example, if Video is empty, video processing is disabled and the output TS files do not contain a video stream.</notice></li>
     * <li>This operation requires the source video to have a minimum duration of approximately 0.x seconds, which varies depending on the output frame rate.</li>
     * <li>This operation supports generating both Media Playlists and Master Playlists. Pay attention to the metric descriptions in this document.</li>
     * <li>This is a synchronous operation. Synchronous or asynchronous transcoding is triggered only during playback or pre-transcoding. You can set the <a href="https://help.aliyun.com/document_detail/2743997.html">Notification</a> message notification parameter to obtain the transcoding task result through message notifications.</li>
     * <li>For more information about this feature, see <a href="https://help.aliyun.com/document_detail/477192.html">Just-in-time transcoding</a>.</li>
     * <li>The data processing capability of OSS also provides a playlist generation feature, but it only supports generating Media Playlists with simplified parameters. For details, see <a href="https://help.aliyun.com/document_detail/2709281.html">Generate a playlist</a> in OSS data processing.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a just-in-time transcoding playlist that generates an M3U8 file from a video file, enables instant playback after playlist generation, and performs on-demand transcoding based on playback progress. Compared with offline transcoding, this significantly reduces transcoding wait time and greatly lowers transcoding and storage costs.</p>
     * 
     * @param request GenerateVideoPlaylistRequest
     * @return GenerateVideoPlaylistResponse
     */
    public GenerateVideoPlaylistResponse generateVideoPlaylist(GenerateVideoPlaylistRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.generateVideoPlaylistWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you are familiar with the billing of Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/477042.html">Pricing</a></strong>.</li>
     * <li>Do not perform cross-border access on OSS files. For example, if a file is stored in a bucket in the Singapore region, do not initiate preview, read, or download requests from the Chinese mainland. In such scenarios, the network link quality is significantly affected by the cross-border network environment, which may cause increased access latency, preview failures, download interruptions, or unstable connections. Network stability and access experience cannot be guaranteed. Make sure that the access point and the bucket are in the same region to avoid uncertainties caused by cross-border access.</li>
     * <li>The access credential expires in 30 minutes, and the refresh credential expires in 1 day.</li>
     * <li>The returned expiration time is in UTC, which is 8 hours behind UTC+8.</li>
     * <li>Supported input file formats:<ul>
     * <li>Word documents: doc, docx, txt, dot, wps, wpt, dotx, docm, dotm, and rtf.</li>
     * <li>Presentation documents (PPT): ppt, pptx, pptm, ppsx, ppsm, pps, potx, potm, dpt, and dps.</li>
     * <li>Excel documents: et, xls, xlt, xlsx, xlsm, xltx, xltm, and csv.</li>
     * <li>PDF documents: pdf.</li>
     * </ul>
     * </li>
     * <li>The maximum supported file size is 200 MB.</li>
     * <li>The maximum supported number of document pages is 5,000.</li>
     * <li>For projects created before December 1, 2023, billing is based on the number of document opens. Currently, billing is based on the number of API calls. To switch to the new billing mode, create a new project. Note that each API call can be used by only one user. If the call is reused, only the last user can access the document normally, and the access permissions of other users are revoked.</li>
     * <li>Activate Message Service (MNS) in the same region as Intelligent Media Management, create a topic and a queue, and configure a subscription. You can pass in the MNS topic name by using the NotifyTopicName parameter to receive message notifications about file saves. For more information about the MNS SDK, see <a href="https://help.aliyun.com/document_detail/32449.html">Receive and delete messages</a>.
     * For an example of the JSON format of the Message field in file save message notifications, see <a href="https://help.aliyun.com/document_detail/2743999.html">WebOffice message notification format</a>.<blockquote>
     * <p>To use the versioning feature, you must first enable versioning in OSS and then set the History parameter to true.
     * .</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the preview and editing credentials for a document.</p>
     * 
     * @param tmpReq GenerateWebofficeTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GenerateWebofficeTokenResponse
     */
    public GenerateWebofficeTokenResponse generateWebofficeTokenWithOptions(GenerateWebofficeTokenRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GenerateWebofficeTokenShrinkRequest request = new GenerateWebofficeTokenShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.permission)) {
            request.permissionShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.permission, "Permission", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.user)) {
            request.userShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.user, "User", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.watermark)) {
            request.watermarkShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.watermark, "Watermark", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cachePreview)) {
            query.put("CachePreview", request.cachePreview);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.externalUploaded)) {
            query.put("ExternalUploaded", request.externalUploaded);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filename)) {
            query.put("Filename", request.filename);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hidecmb)) {
            query.put("Hidecmb", request.hidecmb);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notifyTopicName)) {
            query.put("NotifyTopicName", request.notifyTopicName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            query.put("Password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.permissionShrink)) {
            query.put("Permission", request.permissionShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.previewPages)) {
            query.put("PreviewPages", request.previewPages);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.referer)) {
            query.put("Referer", request.referer);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userShrink)) {
            query.put("User", request.userShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.watermarkShrink)) {
            query.put("Watermark", request.watermarkShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GenerateWebofficeToken"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GenerateWebofficeTokenResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you are familiar with the billing of Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/477042.html">Pricing</a></strong>.</li>
     * <li>Do not perform cross-border access on OSS files. For example, if a file is stored in a bucket in the Singapore region, do not initiate preview, read, or download requests from the Chinese mainland. In such scenarios, the network link quality is significantly affected by the cross-border network environment, which may cause increased access latency, preview failures, download interruptions, or unstable connections. Network stability and access experience cannot be guaranteed. Make sure that the access point and the bucket are in the same region to avoid uncertainties caused by cross-border access.</li>
     * <li>The access credential expires in 30 minutes, and the refresh credential expires in 1 day.</li>
     * <li>The returned expiration time is in UTC, which is 8 hours behind UTC+8.</li>
     * <li>Supported input file formats:<ul>
     * <li>Word documents: doc, docx, txt, dot, wps, wpt, dotx, docm, dotm, and rtf.</li>
     * <li>Presentation documents (PPT): ppt, pptx, pptm, ppsx, ppsm, pps, potx, potm, dpt, and dps.</li>
     * <li>Excel documents: et, xls, xlt, xlsx, xlsm, xltx, xltm, and csv.</li>
     * <li>PDF documents: pdf.</li>
     * </ul>
     * </li>
     * <li>The maximum supported file size is 200 MB.</li>
     * <li>The maximum supported number of document pages is 5,000.</li>
     * <li>For projects created before December 1, 2023, billing is based on the number of document opens. Currently, billing is based on the number of API calls. To switch to the new billing mode, create a new project. Note that each API call can be used by only one user. If the call is reused, only the last user can access the document normally, and the access permissions of other users are revoked.</li>
     * <li>Activate Message Service (MNS) in the same region as Intelligent Media Management, create a topic and a queue, and configure a subscription. You can pass in the MNS topic name by using the NotifyTopicName parameter to receive message notifications about file saves. For more information about the MNS SDK, see <a href="https://help.aliyun.com/document_detail/32449.html">Receive and delete messages</a>.
     * For an example of the JSON format of the Message field in file save message notifications, see <a href="https://help.aliyun.com/document_detail/2743999.html">WebOffice message notification format</a>.<blockquote>
     * <p>To use the versioning feature, you must first enable versioning in OSS and then set the History parameter to true.
     * .</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the preview and editing credentials for a document.</p>
     * 
     * @param request GenerateWebofficeTokenRequest
     * @return GenerateWebofficeTokenResponse
     */
    public GenerateWebofficeTokenResponse generateWebofficeToken(GenerateWebofficeTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.generateWebofficeTokenWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information about a batch processing task.</p>
     * 
     * @param request GetBatchRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBatchResponse
     */
    public GetBatchResponse getBatchWithOptions(GetBatchRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBatch"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBatchResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information about a batch processing task.</p>
     * 
     * @param request GetBatchRequest
     * @return GetBatchResponse
     */
    public GetBatchResponse getBatch(GetBatchRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getBatchWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Ensure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management before you call this operation.</strong></li>
     * <li>Ensure that you have created the corresponding binding relationship by calling the <a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of the binding relationship between a specified dataset and an Object Storage Service (OSS) bucket.</p>
     * 
     * @param request GetBindingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBindingResponse
     */
    public GetBindingResponse getBindingWithOptions(GetBindingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.URI)) {
            query.put("URI", request.URI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBinding"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBindingResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Ensure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management before you call this operation.</strong></li>
     * <li>Ensure that you have created the corresponding binding relationship by calling the <a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of the binding relationship between a specified dataset and an Object Storage Service (OSS) bucket.</p>
     * 
     * @param request GetBindingRequest
     * @return GetBindingResponse
     */
    public GetBindingResponse getBinding(GetBindingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getBindingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>drmlicense获取</p>
     * 
     * @deprecated OpenAPI GetDRMLicense is deprecated
     * 
     * @param request GetDRMLicenseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDRMLicenseResponse
     */
    @Deprecated
    // Deprecated
    public GetDRMLicenseResponse getDRMLicenseWithOptions(GetDRMLicenseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keyId)) {
            query.put("KeyId", request.keyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notifyEndpoint)) {
            query.put("NotifyEndpoint", request.notifyEndpoint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notifyTopicName)) {
            query.put("NotifyTopicName", request.notifyTopicName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protectionSystem)) {
            query.put("ProtectionSystem", request.protectionSystem);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDRMLicense"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDRMLicenseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>drmlicense获取</p>
     * 
     * @deprecated OpenAPI GetDRMLicense is deprecated
     * 
     * @param request GetDRMLicenseRequest
     * @return GetDRMLicenseResponse
     */
    @Deprecated
    // Deprecated
    public GetDRMLicenseResponse getDRMLicense(GetDRMLicenseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDRMLicenseWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>You can obtain real-time file statistics information when you query dataset information. This feature is enabled through parameter settings. For more details, see the request parameters section.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the information of a dataset.</p>
     * 
     * @param request GetDatasetRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDatasetResponse
     */
    public GetDatasetResponse getDatasetWithOptions(GetDatasetRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withStatistics)) {
            query.put("WithStatistics", request.withStatistics);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataset"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDatasetResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>You can obtain real-time file statistics information when you query dataset information. This feature is enabled through parameter settings. For more details, see the request parameters section.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the information of a dataset.</p>
     * 
     * @param request GetDatasetRequest
     * @return GetDatasetResponse
     */
    public GetDatasetResponse getDataset(GetDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDatasetWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before calling this operation, ensure that you have created a project in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</li>
     * <li>Before calling this operation, ensure that you have created an image blind watermark extraction task and obtained the <code>TaskId</code> of the task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the result of an image blind watermark extraction task.</p>
     * 
     * @param request GetDecodeBlindWatermarkResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDecodeBlindWatermarkResultResponse
     */
    public GetDecodeBlindWatermarkResultResponse getDecodeBlindWatermarkResultWithOptions(GetDecodeBlindWatermarkResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskType)) {
            query.put("TaskType", request.taskType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDecodeBlindWatermarkResult"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDecodeBlindWatermarkResultResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before calling this operation, ensure that you have created a project in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</li>
     * <li>Before calling this operation, ensure that you have created an image blind watermark extraction task and obtained the <code>TaskId</code> of the task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the result of an image blind watermark extraction task.</p>
     * 
     * @param request GetDecodeBlindWatermarkResultRequest
     * @return GetDecodeBlindWatermarkResultResponse
     */
    public GetDecodeBlindWatermarkResultResponse getDecodeBlindWatermarkResult(GetDecodeBlindWatermarkResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDecodeBlindWatermarkResultWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have grouped all faces in the dataset (<a href="~~CreateDataset~~">CreateDataset</a>) by creating a face clustering task (<a href="~~CreateFigureClusteringTask~~">CreateFigureClusteringTask</a>).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the basic information of a face group, including the creation time, number of photos, and group cover.</p>
     * 
     * @param request GetFigureClusterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFigureClusterResponse
     */
    public GetFigureClusterResponse getFigureClusterWithOptions(GetFigureClusterRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            query.put("ObjectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFigureCluster"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFigureClusterResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have grouped all faces in the dataset (<a href="~~CreateDataset~~">CreateDataset</a>) by creating a face clustering task (<a href="~~CreateFigureClusteringTask~~">CreateFigureClusteringTask</a>).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the basic information of a face group, including the creation time, number of photos, and group cover.</p>
     * 
     * @param request GetFigureClusterRequest
     * @return GetFigureClusterResponse
     */
    public GetFigureClusterResponse getFigureCluster(GetFigureClusterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFigureClusterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed the files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The response is only an example. The categories and content of the retrieved file metadata may vary from the example based on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the metadata of indexed files in a dataset.</p>
     * 
     * @param tmpReq GetFileMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFileMetaResponse
     */
    public GetFileMetaResponse getFileMetaWithOptions(GetFileMetaRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetFileMetaShrinkRequest request = new GetFileMetaShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.withFields)) {
            request.withFieldsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.withFields, "WithFields", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.URI)) {
            query.put("URI", request.URI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withFieldsShrink)) {
            query.put("WithFields", request.withFieldsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFileMeta"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFileMetaResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed the files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The response is only an example. The categories and content of the retrieved file metadata may vary from the example based on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the metadata of indexed files in a dataset.</p>
     * 
     * @param request GetFileMetaRequest
     * @return GetFileMetaResponse
     */
    public GetFileMetaResponse getFileMeta(GetFileMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFileMetaWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves an image moderation task.</p>
     * 
     * @param request GetImageModerationResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetImageModerationResultResponse
     */
    public GetImageModerationResultResponse getImageModerationResultWithOptions(GetImageModerationResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskType)) {
            query.put("TaskType", request.taskType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetImageModerationResult"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetImageModerationResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves an image moderation task.</p>
     * 
     * @param request GetImageModerationResultRequest
     * @return GetImageModerationResultResponse
     */
    public GetImageModerationResultResponse getImageModerationResult(GetImageModerationResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getImageModerationResultWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478206.html">Bind an OSS bucket</a> operation to bind the project to an OSS bucket.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the name of the project that is bound to a specified OSS bucket in the same region.</p>
     * 
     * @param request GetOSSBucketAttachmentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOSSBucketAttachmentResponse
     */
    public GetOSSBucketAttachmentResponse getOSSBucketAttachmentWithOptions(GetOSSBucketAttachmentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.OSSBucket)) {
            query.put("OSSBucket", request.OSSBucket);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOSSBucketAttachment"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOSSBucketAttachmentResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478206.html">Bind an OSS bucket</a> operation to bind the project to an OSS bucket.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the name of the project that is bound to a specified OSS bucket in the same region.</p>
     * 
     * @param request GetOSSBucketAttachmentRequest
     * @return GetOSSBucketAttachmentResponse
     */
    public GetOSSBucketAttachmentResponse getOSSBucketAttachment(GetOSSBucketAttachmentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOSSBucketAttachmentWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Querying project information supports obtaining real-time file statistics information, which is enabled through parameter settings. For details, see the request parameters section.</p>
     * <blockquote>
     * <p>Notice: File statistics are supported only for datasets created before December 20, 2025.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the information about a specified project, including basic information, datasets, and file-related statistics information.</p>
     * 
     * @param request GetProjectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetProjectResponse
     */
    public GetProjectResponse getProjectWithOptions(GetProjectRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withStatistics)) {
            query.put("WithStatistics", request.withStatistics);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetProject"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetProjectResponse());
    }

    /**
     * <b>description</b> :
     * <p>Querying project information supports obtaining real-time file statistics information, which is enabled through parameter settings. For details, see the request parameters section.</p>
     * <blockquote>
     * <p>Notice: File statistics are supported only for datasets created before December 20, 2025.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Queries the information about a specified project, including basic information, datasets, and file-related statistics information.</p>
     * 
     * @param request GetProjectRequest
     * @return GetProjectResponse
     */
    public GetProjectResponse getProject(GetProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getProjectWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Before calling this operation, make sure that you have generated album stories by using the <a href="https://help.aliyun.com/document_detail/478193.html">Create a story</a> or <a href="https://help.aliyun.com/document_detail/478196.html">Create a custom story</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the information about a story.</p>
     * 
     * @param request GetStoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetStoryResponse
     */
    public GetStoryResponse getStoryWithOptions(GetStoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            query.put("ObjectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetStory"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetStoryResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Before calling this operation, make sure that you have generated album stories by using the <a href="https://help.aliyun.com/document_detail/478193.html">Create a story</a> or <a href="https://help.aliyun.com/document_detail/478196.html">Create a custom story</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the information about a story.</p>
     * 
     * @param request GetStoryRequest
     * @return GetStoryResponse
     */
    public GetStoryResponse getStory(GetStoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getStoryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>Before you call this API operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</em>*</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified asynchronous task. Intelligent Media Management (IMM) supports various asynchronous data processing capabilities, each with its own task creation API operation, such as CreateFigureClusteringTask for face clustering tasks and CreateFileCompressionTask for file compression tasks. This general-purpose API operation allows you to query the details of an asynchronous task by using the task ID and task type.</p>
     * 
     * @param request GetTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTaskResponse
     */
    public GetTaskResponse getTaskWithOptions(GetTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.requestDefinition)) {
            query.put("RequestDefinition", request.requestDefinition);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskType)) {
            query.put("TaskType", request.taskType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTask"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>Before you call this API operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</em>*</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a specified asynchronous task. Intelligent Media Management (IMM) supports various asynchronous data processing capabilities, each with its own task creation API operation, such as CreateFigureClusteringTask for face clustering tasks and CreateFileCompressionTask for file compression tasks. This general-purpose API operation allows you to query the details of an asynchronous task by using the task ID and task type.</p>
     * 
     * @param request GetTaskRequest
     * @return GetTaskResponse
     */
    public GetTaskResponse getTask(GetTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getTaskWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information about a trigger.</p>
     * 
     * @param request GetTriggerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTriggerResponse
     */
    public GetTriggerResponse getTriggerWithOptions(GetTriggerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTrigger"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTriggerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the information about a trigger.</p>
     * 
     * @param request GetTriggerRequest
     * @return GetTriggerResponse
     */
    public GetTriggerResponse getTrigger(GetTriggerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getTriggerWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before calling this operation, ensure that you have created a project (<a href="https://help.aliyun.com/document_detail/478273.html">Project</a>) in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</li>
     * <li>Before calling this operation, ensure that you have created a <a href="https://help.aliyun.com/document_detail/478223.html">video tagging task</a> and obtained the <code>TaskId</code> of the task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the results of a video tagging task.</p>
     * 
     * @param request GetVideoLabelClassificationResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoLabelClassificationResultResponse
     */
    public GetVideoLabelClassificationResultResponse getVideoLabelClassificationResultWithOptions(GetVideoLabelClassificationResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskType)) {
            query.put("TaskType", request.taskType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoLabelClassificationResult"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoLabelClassificationResultResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before calling this operation, ensure that you have created a project (<a href="https://help.aliyun.com/document_detail/478273.html">Project</a>) in Intelligent Media Management. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</li>
     * <li>Before calling this operation, ensure that you have created a <a href="https://help.aliyun.com/document_detail/478223.html">video tagging task</a> and obtained the <code>TaskId</code> of the task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the results of a video tagging task.</p>
     * 
     * @param request GetVideoLabelClassificationResultRequest
     * @return GetVideoLabelClassificationResultResponse
     */
    public GetVideoLabelClassificationResultResponse getVideoLabelClassificationResult(GetVideoLabelClassificationResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoLabelClassificationResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a video moderation task.</p>
     * 
     * @param request GetVideoModerationResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoModerationResultResponse
     */
    public GetVideoModerationResultResponse getVideoModerationResultWithOptions(GetVideoModerationResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskType)) {
            query.put("TaskType", request.taskType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoModerationResult"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoModerationResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a video moderation task.</p>
     * 
     * @param request GetVideoModerationResultRequest
     * @return GetVideoModerationResultResponse
     */
    public GetVideoModerationResultResponse getVideoModerationResult(GetVideoModerationResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoModerationResultWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Make sure you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management before you use this API.</strong></li>
     * <li>For a list of supported data processing operations for indexing object metadata, see <a href="https://help.aliyun.com/document_detail/466304.html">Workflow templates and operators</a>.</li>
     * <li>The total number and size of files that can be indexed are limited. For more information, see the Dataset limits section in <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>. For information about how to create a dataset, see the parameter descriptions.</li>
     * <li>For a list of regions where you can index object metadata, see the \&quot;Features supported by region, Datasets and indexes\&quot; section in <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</li>
     * <li>After you index object metadata, you can retrieve data using <a href="https://help.aliyun.com/document_detail/478175.html">Simple query</a>. For information about other retrieval features, see <a href="https://help.aliyun.com/document_detail/2402363.html">Query and statistics</a>. You can also create face groups using <a href="https://help.aliyun.com/document_detail/478180.html">Create a face clustering task</a>. For information about other clustering features, see <a href="https://help.aliyun.com/document_detail/2402365.html">Intelligent management</a>.<blockquote>
     * <ul>
     * <li>This is an asynchronous operation. After you submit a request, the file is processed. The processing time can range from several seconds to several minutes or longer, depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template and operators</a> and file content. After the processing is complete, the metadata is stored in the dataset. You can use the <a href="https://help.aliyun.com/document_detail/603317.html">message subscription</a> feature to receive a notification when the task is complete.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs data processing on input files for tasks such as label detection, face detection, and location detection. This operation extracts object metadata and creates an index, which lets you retrieve data from a dataset.</p>
     * 
     * @param tmpReq IndexFileMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return IndexFileMetaResponse
     */
    public IndexFileMetaResponse indexFileMetaWithOptions(IndexFileMetaRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        IndexFileMetaShrinkRequest request = new IndexFileMetaShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.file)) {
            request.fileShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.file, "File", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.notification)) {
            request.notificationShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.notification, "Notification", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileShrink)) {
            query.put("File", request.fileShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notificationShrink)) {
            query.put("Notification", request.notificationShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "IndexFileMeta"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new IndexFileMetaResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Make sure you understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management before you use this API.</strong></li>
     * <li>For a list of supported data processing operations for indexing object metadata, see <a href="https://help.aliyun.com/document_detail/466304.html">Workflow templates and operators</a>.</li>
     * <li>The total number and size of files that can be indexed are limited. For more information, see the Dataset limits section in <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>. For information about how to create a dataset, see the parameter descriptions.</li>
     * <li>For a list of regions where you can index object metadata, see the \&quot;Features supported by region, Datasets and indexes\&quot; section in <a href="https://help.aliyun.com/document_detail/475569.html">Limits</a>.</li>
     * <li>After you index object metadata, you can retrieve data using <a href="https://help.aliyun.com/document_detail/478175.html">Simple query</a>. For information about other retrieval features, see <a href="https://help.aliyun.com/document_detail/2402363.html">Query and statistics</a>. You can also create face groups using <a href="https://help.aliyun.com/document_detail/478180.html">Create a face clustering task</a>. For information about other clustering features, see <a href="https://help.aliyun.com/document_detail/2402365.html">Intelligent management</a>.<blockquote>
     * <ul>
     * <li>This is an asynchronous operation. After you submit a request, the file is processed. The processing time can range from several seconds to several minutes or longer, depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template and operators</a> and file content. After the processing is complete, the metadata is stored in the dataset. You can use the <a href="https://help.aliyun.com/document_detail/603317.html">message subscription</a> feature to receive a notification when the task is complete.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs data processing on input files for tasks such as label detection, face detection, and location detection. This operation extracts object metadata and creates an index, which lets you retrieve data from a dataset.</p>
     * 
     * @param request IndexFileMetaRequest
     * @return IndexFileMetaResponse
     */
    public IndexFileMetaResponse indexFileMeta(IndexFileMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.indexFileMetaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Please ensure that you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of the Intelligent Media Management product before using this interface.</strong></li>
     * <li>Ensure that you have called <a href="%EF%BD%9E%EF%BD%9E478206%EF%BD%9E%EF%BD%9E">Bind Object Storage Bucket</a> to bind the OSS Bucket to the project.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>List bound attachments</p>
     * 
     * @param request ListAttachedOSSBucketsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAttachedOSSBucketsResponse
     */
    public ListAttachedOSSBucketsResponse listAttachedOSSBucketsWithOptions(ListAttachedOSSBucketsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAttachedOSSBuckets"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAttachedOSSBucketsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Please ensure that you fully understand the billing method and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of the Intelligent Media Management product before using this interface.</strong></li>
     * <li>Ensure that you have called <a href="%EF%BD%9E%EF%BD%9E478206%EF%BD%9E%EF%BD%9E">Bind Object Storage Bucket</a> to bind the OSS Bucket to the project.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>List bound attachments</p>
     * 
     * @param request ListAttachedOSSBucketsRequest
     * @return ListAttachedOSSBucketsResponse
     */
    public ListAttachedOSSBucketsResponse listAttachedOSSBuckets(ListAttachedOSSBucketsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAttachedOSSBucketsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of batch nodes. Supports sorting and conditional query based on conditions such as node labels and node status.</p>
     * 
     * @param request ListBatchesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListBatchesResponse
     */
    public ListBatchesResponse listBatchesWithOptions(ListBatchesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.state)) {
            query.put("State", request.state);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagSelector)) {
            query.put("TagSelector", request.tagSelector);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListBatches"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListBatchesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of batch nodes. Supports sorting and conditional query based on conditions such as node labels and node status.</p>
     * 
     * @param request ListBatchesRequest
     * @return ListBatchesResponse
     */
    public ListBatchesResponse listBatches(ListBatchesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listBatchesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</em>*</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of bindings between datasets and Object Storage Service (OSS) buckets.</p>
     * 
     * @param request ListBindingsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListBindingsResponse
     */
    public ListBindingsResponse listBindingsWithOptions(ListBindingsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.URI)) {
            query.put("URI", request.URI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListBindings"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListBindingsResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</em>*</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of bindings between datasets and Object Storage Service (OSS) buckets.</p>
     * 
     * @param request ListBindingsRequest
     * @return ListBindingsResponse
     */
    public ListBindingsResponse listBindings(ListBindingsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listBindingsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of datasets. You can filter the list by specifying a prefix for the dataset name.</p>
     * 
     * @param request ListDatasetsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDatasetsResponse
     */
    public ListDatasetsResponse listDatasetsWithOptions(ListDatasetsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prefix)) {
            query.put("Prefix", request.prefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDatasets"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDatasetsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of datasets. You can filter the list by specifying a prefix for the dataset name.</p>
     * 
     * @param request ListDatasetsRequest
     * @return ListDatasetsResponse
     */
    public ListDatasetsResponse listDatasets(ListDatasetsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDatasetsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Supports paginated data retrieval. Paged query the first page, set MaxResults to limit the number of returned entries. The NextToken value in the response serves as the token for querying subsequent pages. Paged query subsequent pages, set the NextToken parameter to the NextToken value obtained from the previous response, and set MaxResults to limit the number of returned entries.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the information about all projects, including basic information and statistics information related to datasets and files.</p>
     * 
     * @param tmpReq ListProjectsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListProjectsResponse
     */
    public ListProjectsResponse listProjectsWithOptions(ListProjectsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListProjectsShrinkRequest request = new ListProjectsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "Tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prefix)) {
            query.put("Prefix", request.prefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("Tag", request.tagShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListProjects"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListProjectsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Supports paginated data retrieval. Paged query the first page, set MaxResults to limit the number of returned entries. The NextToken value in the response serves as the token for querying subsequent pages. Paged query subsequent pages, set the NextToken parameter to the NextToken value obtained from the previous response, and set MaxResults to limit the number of returned entries.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the information about all projects, including basic information and statistics information related to datasets and files.</p>
     * 
     * @param request ListProjectsRequest
     * @return ListProjectsResponse
     */
    public ListProjectsResponse listProjects(ListProjectsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listProjectsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Get the list of regions</p>
     * 
     * @param request ListRegionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListRegionsResponse
     */
    public ListRegionsResponse listRegionsWithOptions(ListRegionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.acceptLanguage)) {
            query.put("AcceptLanguage", request.acceptLanguage);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListRegions"),
            new TeaPair("version", "2020-09-30"),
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
     * <b>summary</b> : 
     * <p>Get the list of regions</p>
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
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</em>*</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of nodes based on various conditions. You can use this operation to query nodes within a specified time range or search for nodes by using the tags specified during node creation.</p>
     * 
     * @param tmpReq ListTasksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTasksResponse
     */
    public ListTasksResponse listTasksWithOptions(ListTasksRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListTasksShrinkRequest request = new ListTasksShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.endTimeRange)) {
            request.endTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.endTimeRange, "EndTimeRange", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.startTimeRange)) {
            request.startTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.startTimeRange, "StartTimeRange", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.taskTypes)) {
            request.taskTypesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.taskTypes, "TaskTypes", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTimeRangeShrink)) {
            query.put("EndTimeRange", request.endTimeRangeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.requestDefinition)) {
            query.put("RequestDefinition", request.requestDefinition);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTimeRangeShrink)) {
            query.put("StartTimeRange", request.startTimeRangeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagSelector)) {
            query.put("TagSelector", request.tagSelector);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskTypesShrink)) {
            query.put("TaskTypes", request.taskTypesShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTasks"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTasksResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</em>*</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of nodes based on various conditions. You can use this operation to query nodes within a specified time range or search for nodes by using the tags specified during node creation.</p>
     * 
     * @param request ListTasksRequest
     * @return ListTasksResponse
     */
    public ListTasksResponse listTasks(ListTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listTasksWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of trigger nodes, and supports sorting and conditional query based on conditions such as node labels and node status.</p>
     * 
     * @param request ListTriggersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTriggersResponse
     */
    public ListTriggersResponse listTriggersWithOptions(ListTriggersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.state)) {
            query.put("State", request.state);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagSelector)) {
            query.put("TagSelector", request.tagSelector);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTriggers"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTriggersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of trigger nodes, and supports sorting and conditional query based on conditions such as node labels and node status.</p>
     * 
     * @param request ListTriggersRequest
     * @return ListTriggersResponse
     */
    public ListTriggersResponse listTriggers(ListTriggersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listTriggersWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have grouped all faces in the dataset (<a href="~~CreateDataset~~">CreateDataset</a>) by creating a face clustering task (<a href="~~CreateFigureClusteringTask~~">CreateFigureClusteringTask</a>).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries figure clustering and its information based on a conditional query.</p>
     * 
     * @param tmpReq QueryFigureClustersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryFigureClustersResponse
     */
    public QueryFigureClustersResponse queryFigureClustersWithOptions(QueryFigureClustersRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QueryFigureClustersShrinkRequest request = new QueryFigureClustersShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.createTimeRange)) {
            request.createTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.createTimeRange, "CreateTimeRange", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.updateTimeRange)) {
            request.updateTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.updateTimeRange, "UpdateTimeRange", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.createTimeRangeShrink)) {
            query.put("CreateTimeRange", request.createTimeRangeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customLabels)) {
            query.put("CustomLabels", request.customLabels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.updateTimeRangeShrink)) {
            query.put("UpdateTimeRange", request.updateTimeRangeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withTotalCount)) {
            query.put("WithTotalCount", request.withTotalCount);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryFigureClusters"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryFigureClustersResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have grouped all faces in the dataset (<a href="~~CreateDataset~~">CreateDataset</a>) by creating a face clustering task (<a href="~~CreateFigureClusteringTask~~">CreateFigureClusteringTask</a>).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries figure clustering and its information based on a conditional query.</p>
     * 
     * @param request QueryFigureClustersRequest
     * @return QueryFigureClustersResponse
     */
    public QueryFigureClustersResponse queryFigureClusters(QueryFigureClustersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryFigureClustersWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of IMM.****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478188.html">CreateLocationDateClusteringTask</a> operation to create spatiotemporal clusters in the project.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of spatiotemporal clusters based on the specified conditions.</p>
     * 
     * @param tmpReq QueryLocationDateClustersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryLocationDateClustersResponse
     */
    public QueryLocationDateClustersResponse queryLocationDateClustersWithOptions(QueryLocationDateClustersRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QueryLocationDateClustersShrinkRequest request = new QueryLocationDateClustersShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.address)) {
            request.addressShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.address, "Address", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.createTimeRange)) {
            request.createTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.createTimeRange, "CreateTimeRange", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.locationDateClusterEndTimeRange)) {
            request.locationDateClusterEndTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.locationDateClusterEndTimeRange, "LocationDateClusterEndTimeRange", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.locationDateClusterLevels)) {
            request.locationDateClusterLevelsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.locationDateClusterLevels, "LocationDateClusterLevels", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.locationDateClusterStartTimeRange)) {
            request.locationDateClusterStartTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.locationDateClusterStartTimeRange, "LocationDateClusterStartTimeRange", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.updateTimeRange)) {
            request.updateTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.updateTimeRange, "UpdateTimeRange", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addressShrink)) {
            query.put("Address", request.addressShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createTimeRangeShrink)) {
            query.put("CreateTimeRange", request.createTimeRangeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customLabels)) {
            query.put("CustomLabels", request.customLabels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.locationDateClusterEndTimeRangeShrink)) {
            query.put("LocationDateClusterEndTimeRange", request.locationDateClusterEndTimeRangeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.locationDateClusterLevelsShrink)) {
            query.put("LocationDateClusterLevels", request.locationDateClusterLevelsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.locationDateClusterStartTimeRangeShrink)) {
            query.put("LocationDateClusterStartTimeRange", request.locationDateClusterStartTimeRangeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            query.put("ObjectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.updateTimeRangeShrink)) {
            query.put("UpdateTimeRange", request.updateTimeRangeShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryLocationDateClusters"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryLocationDateClustersResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of IMM.****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478188.html">CreateLocationDateClusteringTask</a> operation to create spatiotemporal clusters in the project.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of spatiotemporal clusters based on the specified conditions.</p>
     * 
     * @param request QueryLocationDateClustersRequest
     * @return QueryLocationDateClustersResponse
     */
    public QueryLocationDateClustersResponse queryLocationDateClusters(QueryLocationDateClustersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryLocationDateClustersWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, call the <a href="https://help.aliyun.com/document_detail/611302.html">CreateSimilarImageClusteringTask</a> operation to cluster similar images in the dataset.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of similar image clusters.</p>
     * 
     * @param request QuerySimilarImageClustersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySimilarImageClustersResponse
     */
    public QuerySimilarImageClustersResponse querySimilarImageClustersWithOptions(QuerySimilarImageClustersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customLabels)) {
            query.put("CustomLabels", request.customLabels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySimilarImageClusters"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySimilarImageClustersResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, call the <a href="https://help.aliyun.com/document_detail/611302.html">CreateSimilarImageClusteringTask</a> operation to cluster similar images in the dataset.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of similar image clusters.</p>
     * 
     * @param request QuerySimilarImageClustersRequest
     * @return QuerySimilarImageClustersResponse
     */
    public QuerySimilarImageClustersResponse querySimilarImageClusters(QuerySimilarImageClustersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySimilarImageClustersWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Before calling this operation, make sure that you have generated album stories by using the <a href="https://help.aliyun.com/document_detail/478193.html">Create a story</a> or <a href="https://help.aliyun.com/document_detail/478196.html">Create a custom story</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs a conditional query for stories and their information.</p>
     * 
     * @param tmpReq QueryStoriesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryStoriesResponse
     */
    public QueryStoriesResponse queryStoriesWithOptions(QueryStoriesRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QueryStoriesShrinkRequest request = new QueryStoriesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.createTimeRange)) {
            request.createTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.createTimeRange, "CreateTimeRange", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.figureClusterIds)) {
            request.figureClusterIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.figureClusterIds, "FigureClusterIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.storyEndTimeRange)) {
            request.storyEndTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.storyEndTimeRange, "StoryEndTimeRange", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.storyStartTimeRange)) {
            request.storyStartTimeRangeShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.storyStartTimeRange, "StoryStartTimeRange", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.createTimeRangeShrink)) {
            query.put("CreateTimeRange", request.createTimeRangeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customLabels)) {
            query.put("CustomLabels", request.customLabels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.figureClusterIdsShrink)) {
            query.put("FigureClusterIds", request.figureClusterIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            query.put("ObjectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyEndTimeRangeShrink)) {
            query.put("StoryEndTimeRange", request.storyEndTimeRangeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyName)) {
            query.put("StoryName", request.storyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyStartTimeRangeShrink)) {
            query.put("StoryStartTimeRange", request.storyStartTimeRangeShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storySubType)) {
            query.put("StorySubType", request.storySubType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyType)) {
            query.put("StoryType", request.storyType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withEmptyStories)) {
            query.put("WithEmptyStories", request.withEmptyStories);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryStories"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryStoriesResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using the binding method (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or the active indexing method (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>Before calling this operation, make sure that you have generated album stories by using the <a href="https://help.aliyun.com/document_detail/478193.html">Create a story</a> or <a href="https://help.aliyun.com/document_detail/478196.html">Create a custom story</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs a conditional query for stories and their information.</p>
     * 
     * @param request QueryStoriesRequest
     * @return QueryStoriesResponse
     */
    public QueryStoriesResponse queryStories(QueryStoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryStoriesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>Make sure that you are familiar with the billing method and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM) before you invoke this operation.</em>*</p>
     * <ul>
     * <li>For billing details, refer to <a href="https://help.aliyun.com/document_detail/2639703.html">WebOffice billing</a>.</li>
     * <li>The access token expires in 30 minutes. Open the preview before the access token expires. After the token expires, previewing is no longer available.</li>
     * <li>The refresh token expires in 1 day. Invoke the refresh operation before the refresh token expires. After the token expires, it becomes invalid.</li>
     * <li>The returned expiration time is in UTC, which is 8 hours behind UTC+8.<blockquote>
     * <p>The access token is used for actual preview session access. The refresh token simplifies the parameter settings required for refreshing tokens. You can use the refresh token to directly obtain a new token with the previously configured settings.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Refreshes a Weboffice access token. A Weboffice access token is valid for 30 minutes. After it expires, you can no longer access Weboffice. To continue accessing Weboffice, call this operation to refresh the Weboffice access token and obtain a new token that is also valid for 30 minutes.</p>
     * 
     * @param tmpReq RefreshWebofficeTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RefreshWebofficeTokenResponse
     */
    public RefreshWebofficeTokenResponse refreshWebofficeTokenWithOptions(RefreshWebofficeTokenRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        RefreshWebofficeTokenShrinkRequest request = new RefreshWebofficeTokenShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accessToken)) {
            query.put("AccessToken", request.accessToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.refreshToken)) {
            query.put("RefreshToken", request.refreshToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RefreshWebofficeToken"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RefreshWebofficeTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>Make sure that you are familiar with the billing method and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management (IMM) before you invoke this operation.</em>*</p>
     * <ul>
     * <li>For billing details, refer to <a href="https://help.aliyun.com/document_detail/2639703.html">WebOffice billing</a>.</li>
     * <li>The access token expires in 30 minutes. Open the preview before the access token expires. After the token expires, previewing is no longer available.</li>
     * <li>The refresh token expires in 1 day. Invoke the refresh operation before the refresh token expires. After the token expires, it becomes invalid.</li>
     * <li>The returned expiration time is in UTC, which is 8 hours behind UTC+8.<blockquote>
     * <p>The access token is used for actual preview session access. The refresh token simplifies the parameter settings required for refreshing tokens. You can use the refresh token to directly obtain a new token with the previously configured settings.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Refreshes a Weboffice access token. A Weboffice access token is valid for 30 minutes. After it expires, you can no longer access Weboffice. To continue accessing Weboffice, call this operation to refresh the Weboffice access token and obtain a new token that is also valid for 30 minutes.</p>
     * 
     * @param request RefreshWebofficeTokenRequest
     * @return RefreshWebofficeTokenResponse
     */
    public RefreshWebofficeTokenResponse refreshWebofficeToken(RefreshWebofficeTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.refreshWebofficeTokenWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes files from a story.</p>
     * 
     * @param tmpReq RemoveStoryFilesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveStoryFilesResponse
     */
    public RemoveStoryFilesResponse removeStoryFilesWithOptions(RemoveStoryFilesRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        RemoveStoryFilesShrinkRequest request = new RemoveStoryFilesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.files)) {
            request.filesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.files, "Files", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            body.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filesShrink)) {
            body.put("Files", request.filesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            body.put("ObjectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveStoryFiles"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveStoryFilesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes files from a story.</p>
     * 
     * @param request RemoveStoryFilesRequest
     * @return RemoveStoryFilesResponse
     */
    public RemoveStoryFilesResponse removeStoryFiles(RemoveStoryFilesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeStoryFilesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Only batch tasks in the Suspended or Failed state can be resumed. After a batch task is resumed, it continues to execute unfinished tasks.</p>
     * 
     * <b>summary</b> : 
     * <p>Resumes a suspended or failed batch task.</p>
     * 
     * @param request ResumeBatchRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResumeBatchResponse
     */
    public ResumeBatchResponse resumeBatchWithOptions(ResumeBatchRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResumeBatch"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResumeBatchResponse());
    }

    /**
     * <b>description</b> :
     * <p>Only batch tasks in the Suspended or Failed state can be resumed. After a batch task is resumed, it continues to execute unfinished tasks.</p>
     * 
     * <b>summary</b> : 
     * <p>Resumes a suspended or failed batch task.</p>
     * 
     * @param request ResumeBatchRequest
     * @return ResumeBatchResponse
     */
    public ResumeBatchResponse resumeBatch(ResumeBatchRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.resumeBatchWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Only triggers in the Suspended or Failed state can be resumed. After a trigger is resumed, it continues to execute unfinished tasks.</p>
     * 
     * <b>summary</b> : 
     * <p>Resumes a trigger that is in the Suspended or Failed state.</p>
     * 
     * @param request ResumeTriggerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResumeTriggerResponse
     */
    public ResumeTriggerResponse resumeTriggerWithOptions(ResumeTriggerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResumeTrigger"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResumeTriggerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Only triggers in the Suspended or Failed state can be resumed. After a trigger is resumed, it continues to execute unfinished tasks.</p>
     * 
     * <b>summary</b> : 
     * <p>Resumes a trigger that is in the Suspended or Failed state.</p>
     * 
     * @param request ResumeTriggerRequest
     * @return ResumeTriggerResponse
     */
    public ResumeTriggerResponse resumeTrigger(ResumeTriggerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.resumeTriggerWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have clustered all faces in the dataset by creating a figure clustering task (<a href="https://help.aliyun.com/document_detail/478180.html">CreateFigureClusteringTask</a>).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the figure clusters for all faces in a specified image. Each figure cluster includes information such as the face bounding box and similarity.</p>
     * 
     * @param tmpReq SearchImageFigureClusterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SearchImageFigureClusterResponse
     */
    public SearchImageFigureClusterResponse searchImageFigureClusterWithOptions(SearchImageFigureClusterRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SearchImageFigureClusterShrinkRequest request = new SearchImageFigureClusterShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.credentialConfig)) {
            request.credentialConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.credentialConfig, "CredentialConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.credentialConfigShrink)) {
            query.put("CredentialConfig", request.credentialConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SearchImageFigureCluster"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SearchImageFigureClusterResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you use this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/88317.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before you call this operation, make sure that you have clustered all faces in the dataset by creating a figure clustering task (<a href="https://help.aliyun.com/document_detail/478180.html">CreateFigureClusteringTask</a>).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the figure clusters for all faces in a specified image. Each figure cluster includes information such as the face bounding box and similarity.</p>
     * 
     * @param request SearchImageFigureClusterRequest
     * @return SearchImageFigureClusterResponse
     */
    public SearchImageFigureClusterResponse searchImageFigureCluster(SearchImageFigureClusterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.searchImageFigureClusterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li><strong>Before calling this operation, ensure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong> Each request to this operation incurs one semantic understanding fee and one query fee.</li>
     * <li>Before calling this operation, ensure that you have indexed files into a dataset by binding (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are for reference only. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the retrieved file metadata may differ from the examples. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * </ul>
     * <h3>Limits</h3>
     * <ul>
     * <li>A maximum of 100 file records are returned for each query.</li>
     * <li>Paged queries are not supported.</li>
     * <li>Natural language understanding is not guaranteed to be completely accurate.</li>
     * <li>This feature is not supported in the US (Silicon Valley) and US (Virginia) regions.</li>
     * </ul>
     * <h3>Usage</h3>
     * <p>Use natural language keywords to search for files in a dataset. Currently, the supported key information includes labels (Labels.LabelName), time (ProduceTime), and locations (Address.AddressLine). For example, if you use <code>scenery in Hangzhou in 2023</code> as the query condition, it is intelligently split into the following three conditions to find files that meet all these conditions:</p>
     * <ul>
     * <li>ProduceTime: From 00:00:00 on January 1, 2023 to 23:59:59 on December 31, 2023.</li>
     * <li>Address.AddressLine: Contains the keyword <code>Hangzhou</code>.</li>
     * <li>Labels.LabelName: Contains the <code>scenery</code> label.
     * In combination with the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, when the template includes the <code>ImageEmbeddingExtraction</code> operator, the search request provides content-based image search. This means the <code>Query</code> content you enter is also understood as the content contained in the image, thereby implementing intelligent image retrieval.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs semantic searches on metadata in a dataset by using natural language input.</p>
     * 
     * @param tmpReq SemanticQueryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SemanticQueryResponse
     */
    public SemanticQueryResponse semanticQueryWithOptions(SemanticQueryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SemanticQueryShrinkRequest request = new SemanticQueryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.mediaTypes)) {
            request.mediaTypesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.mediaTypes, "MediaTypes", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.withFields)) {
            request.withFieldsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.withFields, "WithFields", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaTypesShrink)) {
            query.put("MediaTypes", request.mediaTypesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceURI)) {
            query.put("SourceURI", request.sourceURI);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withFieldsShrink)) {
            query.put("WithFields", request.withFieldsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SemanticQuery"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SemanticQueryResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Precautions</h3>
     * <ul>
     * <li><strong>Before calling this operation, ensure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong> Each request to this operation incurs one semantic understanding fee and one query fee.</li>
     * <li>Before calling this operation, ensure that you have indexed files into a dataset by binding (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are for reference only. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the retrieved file metadata may differ from the examples. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.</li>
     * </ul>
     * <h3>Limits</h3>
     * <ul>
     * <li>A maximum of 100 file records are returned for each query.</li>
     * <li>Paged queries are not supported.</li>
     * <li>Natural language understanding is not guaranteed to be completely accurate.</li>
     * <li>This feature is not supported in the US (Silicon Valley) and US (Virginia) regions.</li>
     * </ul>
     * <h3>Usage</h3>
     * <p>Use natural language keywords to search for files in a dataset. Currently, the supported key information includes labels (Labels.LabelName), time (ProduceTime), and locations (Address.AddressLine). For example, if you use <code>scenery in Hangzhou in 2023</code> as the query condition, it is intelligently split into the following three conditions to find files that meet all these conditions:</p>
     * <ul>
     * <li>ProduceTime: From 00:00:00 on January 1, 2023 to 23:59:59 on December 31, 2023.</li>
     * <li>Address.AddressLine: Contains the keyword <code>Hangzhou</code>.</li>
     * <li>Labels.LabelName: Contains the <code>scenery</code> label.
     * In combination with the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, when the template includes the <code>ImageEmbeddingExtraction</code> operator, the search request provides content-based image search. This means the <code>Query</code> content you enter is also understood as the content contained in the image, thereby implementing intelligent image retrieval.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs semantic searches on metadata in a dataset by using natural language input.</p>
     * 
     * @param request SemanticQueryRequest
     * @return SemanticQueryResponse
     */
    public SemanticQueryResponse semanticQuery(SemanticQueryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.semanticQueryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are only examples. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.
     * <strong>Limits</strong></li>
     * <li>Each query returns a maximum of 100 files.</li>
     * <li>Each query returns a maximum of 2,000 pieces of aggregation statistics information.</li>
     * <li>A maximum of 100 subquery conditions are supported.</li>
     * <li>A maximum nesting depth of 5 levels is supported for subqueries.
     * <strong>Query condition examples</strong></li>
     * <li>To search for JPEG images with a size greater than 1,000 pixels, specify the Query parameter as follows:</li>
     * </ul>
     * <pre><code>{
     *   &quot;SubQueries&quot;:[
     *     {
     *       &quot;Field&quot;:&quot;ContentType&quot;,
     *       &quot;Value&quot;: &quot;image/jpeg&quot;,
     *       &quot;Operation&quot;:&quot;eq&quot;
     *     },         
     *     {
     *       &quot;Field&quot;:&quot;ImageWidth&quot;,
     *       &quot;Value&quot;:&quot;1000&quot;,
     *       &quot;Operation&quot;:&quot;gt&quot;
     *     }
     *   ],
     *   &quot;Operation&quot;:&quot;and&quot;
     * }
     * </code></pre>
     * <ul>
     * <li>To search for all files in <code>oss://examplebucket/path/</code> that contain the <code>TV</code> or <code>Speaker</code> tag and are larger than 10 MB, specify the Query parameter as follows:<blockquote>
     * <p>Here, <code>TV</code> and <code>Speaker</code> are different tags of the same file and exist as two independent objects in the <code>Labels</code> field. Note the difference between this and the next example.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <pre><code>{
     *   &quot;SubQueries&quot;: [
     *     {
     *       &quot;Field&quot;: &quot;URI&quot;,
     *       &quot;Value&quot;: &quot;oss://examplebucket/path/&quot;,
     *       &quot;Operation&quot;: &quot;prefix&quot;
     *     },
     *     {
     *       &quot;Field&quot;: &quot;Size&quot;,
     *       &quot;Value&quot;: &quot;1048576&quot;,
     *       &quot;Operation&quot;: &quot;gt&quot;
     *     },
     *     {
     *       &quot;SubQueries&quot;: [
     *         {
     *           &quot;Field&quot;: &quot;Labels.LabelName&quot;,
     *           &quot;Value&quot;: &quot;TV&quot;,
     *           &quot;Operation&quot;: &quot;eq&quot;
     *         },
     *         {
     *           &quot;Field&quot;: &quot;Labels.LabelName&quot;,
     *           &quot;Value&quot;: &quot;Speaker&quot;,
     *           &quot;Operation&quot;: &quot;eq&quot;
     *         }
     *       ],
     *       &quot;Operation&quot;: &quot;or&quot;
     *     }
     *   ],
     *   &quot;Operation&quot;: &quot;and&quot;
     * }
     *         
     * </code></pre>
     * <ul>
     * <li>To exclude files that contain face information of a male older than 36 years, specify the Query parameter as follows:<blockquote>
     * <p>Unlike the previous example, this requires a single face to meet both conditions: older than 36 years and male. This is different from a requirement where an image contains multiple faces, one of which is male and another is older than 36 years. In this request, you must use a <code>nested</code> query to ensure that the conditions are met within the same element.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <pre><code>{
     *     &quot;Operation&quot;: &quot;not&quot;,
     *     &quot;SubQueries&quot;: [{
     *         &quot;Operation&quot;: &quot;nested&quot;,
     *         &quot;SubQueries&quot;: [{
     *             &quot;Operation&quot;: &quot;and&quot;,
     *             &quot;SubQueries&quot;: [{
     *                 &quot;Field&quot;: &quot;Figures.Age&quot;,
     *                 &quot;Operation&quot;: &quot;gt&quot;,
     *                 &quot;Value&quot;: &quot;36&quot;
     *             }, {
     *                 &quot;Field&quot;: &quot;Figures.Gender&quot;,
     *                 &quot;Operation&quot;: &quot;eq&quot;,
     *                 &quot;Value&quot;: &quot;male&quot;
     *             }]
     *         }]
     *     }]
     * }
     * </code></pre>
     * <ul>
     * <li>To search for JPEG images that have both custom tags and system tags, specify the Query parameter as follows:</li>
     * </ul>
     * <pre><code>{
     *   &quot;SubQueries&quot;:[
     *     {
     *       &quot;Field&quot;:&quot;ContentType&quot;,
     *       &quot;Value&quot;: &quot;image/jpeg&quot;,
     *       &quot;Operation&quot;:&quot;eq&quot;
     *     },         
     *     {
     *       &quot;Field&quot;:&quot;CustomLabels.test&quot;,
     *       &quot;Operation&quot;:&quot;exist&quot;
     *     },         
     *     {
     *       &quot;Field&quot;:&quot;Labels.LabelName&quot;,
     *       &quot;Operation&quot;:&quot;exist&quot;
     *     }
     *   ],
     *   &quot;Operation&quot;:&quot;and&quot;
     * }
     * </code></pre>
     * <p>Based on the preceding search conditions, you can also use aggregation operations to collect statistics and analyze different data. For example, you can calculate the total size, count, average, or extreme values of all files that meet the search conditions, or collect statistics on the size distribution of all images that meet the search conditions.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries and aggregates files in a dataset, and supports logical expressions.</p>
     * 
     * @param tmpReq SimpleQueryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SimpleQueryResponse
     */
    public SimpleQueryResponse simpleQueryWithOptions(SimpleQueryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SimpleQueryShrinkRequest request = new SimpleQueryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.aggregations)) {
            request.aggregationsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.aggregations, "Aggregations", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.query)) {
            request.queryShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.query, "Query", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.withFields)) {
            request.withFieldsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.withFields, "WithFields", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aggregationsShrink)) {
            query.put("Aggregations", request.aggregationsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryShrink)) {
            query.put("Query", request.queryShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sort)) {
            query.put("Sort", request.sort);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withFieldsShrink)) {
            query.put("WithFields", request.withFieldsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withoutTotalHits)) {
            query.put("WithoutTotalHits", request.withoutTotalHits);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SimpleQuery"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SimpleQueryResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before calling this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management.</strong></li>
     * <li>Before calling this operation, make sure that you have indexed files into a dataset by using bindings (<a href="https://help.aliyun.com/document_detail/478202.html">CreateBinding</a>) or active indexing (<a href="https://help.aliyun.com/document_detail/478166.html">IndexFileMeta</a> or <a href="https://help.aliyun.com/document_detail/478167.html">BatchIndexFileMeta</a>).</li>
     * <li>The returned results are only examples. Depending on the <a href="https://help.aliyun.com/document_detail/466304.html">workflow template configuration</a>, the categories and content of the obtained file metadata may differ from the examples. If you have any questions, join the DingTalk group for feedback. For the DingTalk group ID, refer to <a href="https://help.aliyun.com/document_detail/84454.html">Contact us</a>.
     * <strong>Limits</strong></li>
     * <li>Each query returns a maximum of 100 files.</li>
     * <li>Each query returns a maximum of 2,000 pieces of aggregation statistics information.</li>
     * <li>A maximum of 100 subquery conditions are supported.</li>
     * <li>A maximum nesting depth of 5 levels is supported for subqueries.
     * <strong>Query condition examples</strong></li>
     * <li>To search for JPEG images with a size greater than 1,000 pixels, specify the Query parameter as follows:</li>
     * </ul>
     * <pre><code>{
     *   &quot;SubQueries&quot;:[
     *     {
     *       &quot;Field&quot;:&quot;ContentType&quot;,
     *       &quot;Value&quot;: &quot;image/jpeg&quot;,
     *       &quot;Operation&quot;:&quot;eq&quot;
     *     },         
     *     {
     *       &quot;Field&quot;:&quot;ImageWidth&quot;,
     *       &quot;Value&quot;:&quot;1000&quot;,
     *       &quot;Operation&quot;:&quot;gt&quot;
     *     }
     *   ],
     *   &quot;Operation&quot;:&quot;and&quot;
     * }
     * </code></pre>
     * <ul>
     * <li>To search for all files in <code>oss://examplebucket/path/</code> that contain the <code>TV</code> or <code>Speaker</code> tag and are larger than 10 MB, specify the Query parameter as follows:<blockquote>
     * <p>Here, <code>TV</code> and <code>Speaker</code> are different tags of the same file and exist as two independent objects in the <code>Labels</code> field. Note the difference between this and the next example.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <pre><code>{
     *   &quot;SubQueries&quot;: [
     *     {
     *       &quot;Field&quot;: &quot;URI&quot;,
     *       &quot;Value&quot;: &quot;oss://examplebucket/path/&quot;,
     *       &quot;Operation&quot;: &quot;prefix&quot;
     *     },
     *     {
     *       &quot;Field&quot;: &quot;Size&quot;,
     *       &quot;Value&quot;: &quot;1048576&quot;,
     *       &quot;Operation&quot;: &quot;gt&quot;
     *     },
     *     {
     *       &quot;SubQueries&quot;: [
     *         {
     *           &quot;Field&quot;: &quot;Labels.LabelName&quot;,
     *           &quot;Value&quot;: &quot;TV&quot;,
     *           &quot;Operation&quot;: &quot;eq&quot;
     *         },
     *         {
     *           &quot;Field&quot;: &quot;Labels.LabelName&quot;,
     *           &quot;Value&quot;: &quot;Speaker&quot;,
     *           &quot;Operation&quot;: &quot;eq&quot;
     *         }
     *       ],
     *       &quot;Operation&quot;: &quot;or&quot;
     *     }
     *   ],
     *   &quot;Operation&quot;: &quot;and&quot;
     * }
     *         
     * </code></pre>
     * <ul>
     * <li>To exclude files that contain face information of a male older than 36 years, specify the Query parameter as follows:<blockquote>
     * <p>Unlike the previous example, this requires a single face to meet both conditions: older than 36 years and male. This is different from a requirement where an image contains multiple faces, one of which is male and another is older than 36 years. In this request, you must use a <code>nested</code> query to ensure that the conditions are met within the same element.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <pre><code>{
     *     &quot;Operation&quot;: &quot;not&quot;,
     *     &quot;SubQueries&quot;: [{
     *         &quot;Operation&quot;: &quot;nested&quot;,
     *         &quot;SubQueries&quot;: [{
     *             &quot;Operation&quot;: &quot;and&quot;,
     *             &quot;SubQueries&quot;: [{
     *                 &quot;Field&quot;: &quot;Figures.Age&quot;,
     *                 &quot;Operation&quot;: &quot;gt&quot;,
     *                 &quot;Value&quot;: &quot;36&quot;
     *             }, {
     *                 &quot;Field&quot;: &quot;Figures.Gender&quot;,
     *                 &quot;Operation&quot;: &quot;eq&quot;,
     *                 &quot;Value&quot;: &quot;male&quot;
     *             }]
     *         }]
     *     }]
     * }
     * </code></pre>
     * <ul>
     * <li>To search for JPEG images that have both custom tags and system tags, specify the Query parameter as follows:</li>
     * </ul>
     * <pre><code>{
     *   &quot;SubQueries&quot;:[
     *     {
     *       &quot;Field&quot;:&quot;ContentType&quot;,
     *       &quot;Value&quot;: &quot;image/jpeg&quot;,
     *       &quot;Operation&quot;:&quot;eq&quot;
     *     },         
     *     {
     *       &quot;Field&quot;:&quot;CustomLabels.test&quot;,
     *       &quot;Operation&quot;:&quot;exist&quot;
     *     },         
     *     {
     *       &quot;Field&quot;:&quot;Labels.LabelName&quot;,
     *       &quot;Operation&quot;:&quot;exist&quot;
     *     }
     *   ],
     *   &quot;Operation&quot;:&quot;and&quot;
     * }
     * </code></pre>
     * <p>Based on the preceding search conditions, you can also use aggregation operations to collect statistics and analyze different data. For example, you can calculate the total size, count, average, or extreme values of all files that meet the search conditions, or collect statistics on the size distribution of all images that meet the search conditions.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries and aggregates files in a dataset, and supports logical expressions.</p>
     * 
     * @param request SimpleQueryRequest
     * @return SimpleQueryResponse
     */
    public SimpleQueryResponse simpleQuery(SimpleQueryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.simpleQueryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can pause a task when it is in the Running state. To resume the task, call the <a href="https://help.aliyun.com/document_detail/479914.html">ResumeBatch</a> operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Pauses a running batch task.</p>
     * 
     * @param request SuspendBatchRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SuspendBatchResponse
     */
    public SuspendBatchResponse suspendBatchWithOptions(SuspendBatchRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SuspendBatch"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SuspendBatchResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can pause a task when it is in the Running state. To resume the task, call the <a href="https://help.aliyun.com/document_detail/479914.html">ResumeBatch</a> operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Pauses a running batch task.</p>
     * 
     * @param request SuspendBatchRequest
     * @return SuspendBatchResponse
     */
    public SuspendBatchResponse suspendBatch(SuspendBatchRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.suspendBatchWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can pause a trigger when it is in the Running state. To resume execution, call the <a href="https://help.aliyun.com/document_detail/479919.html">ResumeTrigger</a> operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Pauses a trigger that is in the Running state.</p>
     * 
     * @param request SuspendTriggerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SuspendTriggerResponse
     */
    public SuspendTriggerResponse suspendTriggerWithOptions(SuspendTriggerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SuspendTrigger"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SuspendTriggerResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can pause a trigger when it is in the Running state. To resume execution, call the <a href="https://help.aliyun.com/document_detail/479919.html">ResumeTrigger</a> operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Pauses a trigger that is in the Running state.</p>
     * 
     * @param request SuspendTriggerRequest
     * @return SuspendTriggerResponse
     */
    public SuspendTriggerResponse suspendTrigger(SuspendTriggerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.suspendTriggerWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>When you update a batch task, the task can be updated only when its status is Ready or Failed. The update does not change the current task status.</li>
     * <li>After the update is complete, the previously unfinished batch task does not automatically resume execution. You can call the <a href="https://help.aliyun.com/document_detail/479914.html">ResumeBatch</a> operation to resume the execution of the batch task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of a batch task, such as the input datasource config, data processing configurations, and batch task tags.</p>
     * 
     * @param tmpReq UpdateBatchRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateBatchResponse
     */
    public UpdateBatchResponse updateBatchWithOptions(UpdateBatchRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateBatchShrinkRequest request = new UpdateBatchShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.actions)) {
            request.actionsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.actions, "Actions", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.input)) {
            request.inputShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.input, "Input", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.actionsShrink)) {
            body.put("Actions", request.actionsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputShrink)) {
            body.put("Input", request.inputShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            body.put("Tags", request.tagsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateBatch"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateBatchResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>When you update a batch task, the task can be updated only when its status is Ready or Failed. The update does not change the current task status.</li>
     * <li>After the update is complete, the previously unfinished batch task does not automatically resume execution. You can call the <a href="https://help.aliyun.com/document_detail/479914.html">ResumeBatch</a> operation to resume the execution of the batch task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of a batch task, such as the input datasource config, data processing configurations, and batch task tags.</p>
     * 
     * @param request UpdateBatchRequest
     * @return UpdateBatchResponse
     */
    public UpdateBatchResponse updateBatch(UpdateBatchRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateBatchWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management</strong>.</li>
     * <li>When you update a dataset, make sure that the dataset is created. For more information about how to create a dataset, see the request parameter description.</li>
     * <li>When you update a dataset, you only need to specify the fields that you want to update. Unspecified fields remain unchanged.</li>
     * <li>The dataset update does not take effect immediately. It takes up to 5 minutes for the update to take effect.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of a dataset.</p>
     * 
     * @param tmpReq UpdateDatasetRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDatasetResponse
     */
    public UpdateDatasetResponse updateDatasetWithOptions(UpdateDatasetRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateDatasetShrinkRequest request = new UpdateDatasetShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.workflowParameters)) {
            request.workflowParametersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.workflowParameters, "WorkflowParameters", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxBindCount)) {
            query.put("DatasetMaxBindCount", request.datasetMaxBindCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxEntityCount)) {
            query.put("DatasetMaxEntityCount", request.datasetMaxEntityCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxFileCount)) {
            query.put("DatasetMaxFileCount", request.datasetMaxFileCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxRelationCount)) {
            query.put("DatasetMaxRelationCount", request.datasetMaxRelationCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxTotalFileSize)) {
            query.put("DatasetMaxTotalFileSize", request.datasetMaxTotalFileSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workflowParametersShrink)) {
            query.put("WorkflowParameters", request.workflowParametersShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDataset"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDatasetResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/477042.html">pricing</a> of Intelligent Media Management</strong>.</li>
     * <li>When you update a dataset, make sure that the dataset is created. For more information about how to create a dataset, see the request parameter description.</li>
     * <li>When you update a dataset, you only need to specify the fields that you want to update. Unspecified fields remain unchanged.</li>
     * <li>The dataset update does not take effect immediately. It takes up to 5 minutes for the update to take effect.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of a dataset.</p>
     * 
     * @param request UpdateDatasetRequest
     * @return UpdateDatasetResponse
     */
    public UpdateDatasetResponse updateDataset(UpdateDatasetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateDatasetWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478180.html">CreateFigureClusteringTask</a> operation to cluster all faces in the dataset.</li>
     * <li>The operation updates only the cover image, cluster name, and tags.</li>
     * <li>After the operation is successful, you can call the <a href="https://help.aliyun.com/document_detail/478182.html">GetFigureCluster</a> or <a href="https://help.aliyun.com/document_detail/2248450.html">BatchGetFigureCluster</a> operation to query the updated cluster.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates information about a face cluster, such as the cluster name and labels.</p>
     * 
     * @param tmpReq UpdateFigureClusterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateFigureClusterResponse
     */
    public UpdateFigureClusterResponse updateFigureClusterWithOptions(UpdateFigureClusterRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateFigureClusterShrinkRequest request = new UpdateFigureClusterShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.figureCluster)) {
            request.figureClusterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.figureCluster, "FigureCluster", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.figureClusterShrink)) {
            query.put("FigureCluster", request.figureClusterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateFigureCluster"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateFigureClusterResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478180.html">CreateFigureClusteringTask</a> operation to cluster all faces in the dataset.</li>
     * <li>The operation updates only the cover image, cluster name, and tags.</li>
     * <li>After the operation is successful, you can call the <a href="https://help.aliyun.com/document_detail/478182.html">GetFigureCluster</a> or <a href="https://help.aliyun.com/document_detail/2248450.html">BatchGetFigureCluster</a> operation to query the updated cluster.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates information about a face cluster, such as the cluster name and labels.</p>
     * 
     * @param request UpdateFigureClusterRequest
     * @return UpdateFigureClusterResponse
     */
    public UpdateFigureClusterResponse updateFigureCluster(UpdateFigureClusterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateFigureClusterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>You cannot call this operation to update all metadata. You can update only metadata specified by CustomLabels, CustomId, and Figures. For more information, see the &quot;Request parameters&quot; section of this topic.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the partial metadata of the indexed files in a dataset.</p>
     * 
     * @param tmpReq UpdateFileMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateFileMetaResponse
     */
    public UpdateFileMetaResponse updateFileMetaWithOptions(UpdateFileMetaRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateFileMetaShrinkRequest request = new UpdateFileMetaShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.file)) {
            request.fileShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.file, "File", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileShrink)) {
            query.put("File", request.fileShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateFileMeta"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateFileMetaResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>You cannot call this operation to update all metadata. You can update only metadata specified by CustomLabels, CustomId, and Figures. For more information, see the &quot;Request parameters&quot; section of this topic.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the partial metadata of the indexed files in a dataset.</p>
     * 
     * @param request UpdateFileMetaRequest
     * @return UpdateFileMetaResponse
     */
    public UpdateFileMetaResponse updateFileMeta(UpdateFileMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateFileMetaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478188.html">CreateLocationDateClusteringTask</a> operation to create spatiotemporal clusters in the project.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates a spatiotemporal cluster.</p>
     * 
     * @param tmpReq UpdateLocationDateClusterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateLocationDateClusterResponse
     */
    public UpdateLocationDateClusterResponse updateLocationDateClusterWithOptions(UpdateLocationDateClusterRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateLocationDateClusterShrinkRequest request = new UpdateLocationDateClusterShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.customLabels)) {
            request.customLabelsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.customLabels, "CustomLabels", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customId)) {
            query.put("CustomId", request.customId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customLabelsShrink)) {
            query.put("CustomLabels", request.customLabelsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            query.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            query.put("ObjectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateLocationDateCluster"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateLocationDateClusterResponse());
    }

    /**
     * <b>description</b> :
     * <p>  Before you call this operation, make sure that you are familiar with the <a href="https://help.aliyun.com/document_detail/477042.html">billing</a> of Intelligent Media Management (IMM).****</p>
     * <ul>
     * <li>Before you call this operation, make sure that you have called the <a href="https://help.aliyun.com/document_detail/478188.html">CreateLocationDateClusteringTask</a> operation to create spatiotemporal clusters in the project.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates a spatiotemporal cluster.</p>
     * 
     * @param request UpdateLocationDateClusterRequest
     * @return UpdateLocationDateClusterResponse
     */
    public UpdateLocationDateClusterResponse updateLocationDateCluster(UpdateLocationDateClusterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateLocationDateClusterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>When updating project information, ensure that the project has been successfully created. For more information about creating a project, refer to the request parameter descriptions.</li>
     * <li>When updating project information, you only need to specify the fields that you want to update. Unspecified fields remain unchanged.</li>
     * <li>Project updates do not take effect immediately. It may take up to 5 minutes for the updates to take effect.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of an existing project.</p>
     * 
     * @param tmpReq UpdateProjectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateProjectResponse
     */
    public UpdateProjectResponse updateProjectWithOptions(UpdateProjectRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateProjectShrinkRequest request = new UpdateProjectShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "Tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxBindCount)) {
            query.put("DatasetMaxBindCount", request.datasetMaxBindCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxEntityCount)) {
            query.put("DatasetMaxEntityCount", request.datasetMaxEntityCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxFileCount)) {
            query.put("DatasetMaxFileCount", request.datasetMaxFileCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxRelationCount)) {
            query.put("DatasetMaxRelationCount", request.datasetMaxRelationCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetMaxTotalFileSize)) {
            query.put("DatasetMaxTotalFileSize", request.datasetMaxTotalFileSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectMaxDatasetCount)) {
            query.put("ProjectMaxDatasetCount", request.projectMaxDatasetCount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            query.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceRole)) {
            query.put("ServiceRole", request.serviceRole);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("Tag", request.tagShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateId)) {
            query.put("TemplateId", request.templateId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProject"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateProjectResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>When updating project information, ensure that the project has been successfully created. For more information about creating a project, refer to the request parameter descriptions.</li>
     * <li>When updating project information, you only need to specify the fields that you want to update. Unspecified fields remain unchanged.</li>
     * <li>Project updates do not take effect immediately. It may take up to 5 minutes for the updates to take effect.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of an existing project.</p>
     * 
     * @param request UpdateProjectRequest
     * @return UpdateProjectResponse
     */
    public UpdateProjectResponse updateProject(UpdateProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateProjectWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates story information, such as the name and cover.</p>
     * 
     * @param tmpReq UpdateStoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateStoryResponse
     */
    public UpdateStoryResponse updateStoryWithOptions(UpdateStoryRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateStoryShrinkRequest request = new UpdateStoryShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.cover)) {
            request.coverShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.cover, "Cover", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.customLabels)) {
            request.customLabelsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.customLabels, "CustomLabels", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.coverShrink)) {
            body.put("Cover", request.coverShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customId)) {
            body.put("CustomId", request.customId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customLabelsShrink)) {
            body.put("CustomLabels", request.customLabelsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasetName)) {
            body.put("DatasetName", request.datasetName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.objectId)) {
            body.put("ObjectId", request.objectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyName)) {
            body.put("StoryName", request.storyName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateStory"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateStoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates story information, such as the name and cover.</p>
     * 
     * @param request UpdateStoryRequest
     * @return UpdateStoryResponse
     */
    public UpdateStoryResponse updateStory(UpdateStoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateStoryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only trigger tasks in the Ready or Failed state can be updated. The update does not change the task status.</li>
     * <li>After the update is complete, previously unfinished trigger tasks are no longer executed. You can call the <a href="https://help.aliyun.com/document_detail/479916.html">ResumeTrigger</a> operation to resume the execution of the trigger task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates trigger information, such as the input datasource config, data processing configurations, and trigger labels.</p>
     * 
     * @param tmpReq UpdateTriggerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateTriggerResponse
     */
    public UpdateTriggerResponse updateTriggerWithOptions(UpdateTriggerRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateTriggerShrinkRequest request = new UpdateTriggerShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.actions)) {
            request.actionsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.actions, "Actions", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.input)) {
            request.inputShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.input, "Input", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tags)) {
            request.tagsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tags, "Tags", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.actionsShrink)) {
            body.put("Actions", request.actionsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputShrink)) {
            body.put("Input", request.inputShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectName)) {
            body.put("ProjectName", request.projectName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagsShrink)) {
            body.put("Tags", request.tagsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateTrigger"),
            new TeaPair("version", "2020-09-30"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateTriggerResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only trigger tasks in the Ready or Failed state can be updated. The update does not change the task status.</li>
     * <li>After the update is complete, previously unfinished trigger tasks are no longer executed. You can call the <a href="https://help.aliyun.com/document_detail/479916.html">ResumeTrigger</a> operation to resume the execution of the trigger task.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates trigger information, such as the input datasource config, data processing configurations, and trigger labels.</p>
     * 
     * @param request UpdateTriggerRequest
     * @return UpdateTriggerResponse
     */
    public UpdateTriggerResponse updateTrigger(UpdateTriggerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateTriggerWithOptions(request, runtime);
    }
}
