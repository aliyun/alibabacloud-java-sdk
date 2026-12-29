// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707;

import com.aliyun.tea.*;
import com.aliyun.yike20260707.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Yike";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("yike", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Adds users under the same Alibaba Cloud account to a specified project in the default workspace of the Alibaba Cloud account, and grants the Edit permission by default. ProjectId specifies the project ID. YikeUserIds specifies a comma-separated list of Yike user IDs, which are not Alibaba Cloud UIDs. Currently, only the default workspace of the Alibaba Cloud account is supported, and projects in newly created workspaces are not supported. This operation follows the behavior of the original member API operation: adding an existing member resets the project permissions. Regular members are assigned the Edit permission, and SuperAdmins of the default workspace retain the Manage permission. Only Alibaba Cloud accounts that have activated ProductionOpenAPI are supported. Default Alibaba Cloud account projects (pd_Alibaba Cloud account ID) are not supported.</p>
     * 
     * <b>summary</b> : 
     * <p>Adds members to a project.</p>
     * 
     * @param request AddProjectMembersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddProjectMembersResponse
     */
    public AddProjectMembersResponse addProjectMembersWithOptions(AddProjectMembersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.yikeUserIds)) {
            query.put("YikeUserIds", request.yikeUserIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddProjectMembers"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddProjectMembersResponse());
    }

    /**
     * <b>description</b> :
     * <p>Adds users under the same Alibaba Cloud account to a specified project in the default workspace of the Alibaba Cloud account, and grants the Edit permission by default. ProjectId specifies the project ID. YikeUserIds specifies a comma-separated list of Yike user IDs, which are not Alibaba Cloud UIDs. Currently, only the default workspace of the Alibaba Cloud account is supported, and projects in newly created workspaces are not supported. This operation follows the behavior of the original member API operation: adding an existing member resets the project permissions. Regular members are assigned the Edit permission, and SuperAdmins of the default workspace retain the Manage permission. Only Alibaba Cloud accounts that have activated ProductionOpenAPI are supported. Default Alibaba Cloud account projects (pd_Alibaba Cloud account ID) are not supported.</p>
     * 
     * <b>summary</b> : 
     * <p>Adds members to a project.</p>
     * 
     * @param request AddProjectMembersRequest
     * @return AddProjectMembersResponse
     */
    public AddProjectMembersResponse addProjectMembers(AddProjectMembersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addProjectMembersWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the information of multiple media assets.</p>
     * 
     * @param request BatchGetMediasRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchGetMediasResponse
     */
    public BatchGetMediasResponse batchGetMediasWithOptions(BatchGetMediasRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authTimeout)) {
            query.put("AuthTimeout", request.authTimeout);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizConfig)) {
            query.put("BizConfig", request.bizConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isPublicAsset)) {
            query.put("IsPublicAsset", request.isPublicAsset);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaIds)) {
            query.put("MediaIds", request.mediaIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.referenceIds)) {
            query.put("ReferenceIds", request.referenceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.returnDynamicMeta)) {
            query.put("ReturnDynamicMeta", request.returnDynamicMeta);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchGetMedias"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchGetMediasResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the information of multiple media assets.</p>
     * 
     * @param request BatchGetMediasRequest
     * @return BatchGetMediasResponse
     */
    public BatchGetMediasResponse batchGetMedias(BatchGetMediasRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchGetMediasWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the status and results of multiple video character replacement jobs. JobIds is a comma-separated string of job IDs. The response includes a JobList. The input parameters for each job are located in the AppInputConfig field. For the single query operation GetVideoCharacterReplaceJob, the corresponding field is AppParams. When the Status is Finished, you can retrieve the output media assets from the Result field.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries multiple video character replacement jobs.</p>
     * 
     * @param request BatchGetVideoCharacterReplaceJobsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchGetVideoCharacterReplaceJobsResponse
     */
    public BatchGetVideoCharacterReplaceJobsResponse batchGetVideoCharacterReplaceJobsWithOptions(BatchGetVideoCharacterReplaceJobsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobIds)) {
            query.put("JobIds", request.jobIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchGetVideoCharacterReplaceJobs"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchGetVideoCharacterReplaceJobsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the status and results of multiple video character replacement jobs. JobIds is a comma-separated string of job IDs. The response includes a JobList. The input parameters for each job are located in the AppInputConfig field. For the single query operation GetVideoCharacterReplaceJob, the corresponding field is AppParams. When the Status is Finished, you can retrieve the output media assets from the Result field.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries multiple video character replacement jobs.</p>
     * 
     * @param request BatchGetVideoCharacterReplaceJobsRequest
     * @return BatchGetVideoCharacterReplaceJobsResponse
     */
    public BatchGetVideoCharacterReplaceJobsResponse batchGetVideoCharacterReplaceJobs(BatchGetVideoCharacterReplaceJobsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchGetVideoCharacterReplaceJobsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels a generation task.</p>
     * 
     * @param request CancelGenerationJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelGenerationJobResponse
     */
    public CancelGenerationJobResponse cancelGenerationJobWithOptions(CancelGenerationJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelGenerationJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelGenerationJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels a generation task.</p>
     * 
     * @param request CancelGenerationJobRequest
     * @return CancelGenerationJobResponse
     */
    public CancelGenerationJobResponse cancelGenerationJob(CancelGenerationJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.cancelGenerationJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Categories support up to three levels of hierarchy, and each level supports up to 100 subcategories.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a media asset category.</p>
     * 
     * @param request CreateAssetCategoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAssetCategoryResponse
     */
    public CreateAssetCategoryResponse createAssetCategoryWithOptions(CreateAssetCategoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.categoryName)) {
            query.put("CategoryName", request.categoryName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentId)) {
            query.put("ParentId", request.parentId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAssetCategory"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAssetCategoryResponse());
    }

    /**
     * <b>description</b> :
     * <p>Categories support up to three levels of hierarchy, and each level supports up to 100 subcategories.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a media asset category.</p>
     * 
     * @param request CreateAssetCategoryRequest
     * @return CreateAssetCategoryResponse
     */
    public CreateAssetCategoryResponse createAssetCategory(CreateAssetCategoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAssetCategoryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an infinite canvas.</p>
     * 
     * @param request CreateInfiniteCanvasRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateInfiniteCanvasResponse
     */
    public CreateInfiniteCanvasResponse createInfiniteCanvasWithOptions(CreateInfiniteCanvasRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.coverUrl)) {
            query.put("CoverUrl", request.coverUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productionId)) {
            query.put("ProductionId", request.productionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateInfiniteCanvas"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateInfiniteCanvasResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an infinite canvas.</p>
     * 
     * @param request CreateInfiniteCanvasRequest
     * @return CreateInfiniteCanvasResponse
     */
    public CreateInfiniteCanvasResponse createInfiniteCanvas(CreateInfiniteCanvasRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createInfiniteCanvasWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation generates temporary OSS upload credentials to allow clients to upload files directly to a specified OSS bucket.</li>
     * <li>The FileExt parameter is required. It specifies the extension of the file to upload, such as mp4 or wav. Do not include a period.</li>
     * <li>The FileType parameter is optional. The default value is Media. It affects the path segment in the returned ObjectKey.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Generates Object Storage Service (OSS) upload credentials for client-side direct upload without registering media assets or creating media asset records.</p>
     * 
     * @param request CreateOssUploadRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOssUploadResponse
     */
    public CreateOssUploadResponse createOssUploadWithOptions(CreateOssUploadRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizConfig)) {
            query.put("BizConfig", request.bizConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialType)) {
            query.put("CredentialType", request.credentialType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileExt)) {
            query.put("FileExt", request.fileExt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileType)) {
            query.put("FileType", request.fileType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetBucket)) {
            query.put("TargetBucket", request.targetBucket);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOssUpload"),
            new TeaPair("version", "2026-07-07"),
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
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation generates temporary OSS upload credentials to allow clients to upload files directly to a specified OSS bucket.</li>
     * <li>The FileExt parameter is required. It specifies the extension of the file to upload, such as mp4 or wav. Do not include a period.</li>
     * <li>The FileType parameter is optional. The default value is Media. It affects the path segment in the returned ObjectKey.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Generates Object Storage Service (OSS) upload credentials for client-side direct upload without registering media assets or creating media asset records.</p>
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
     * <p>Creates a project in a specified workspace and returns the project ID. If WorkspaceId is not specified, the default workspace of the current account is used. After the project is created, you can call GetProject to query the details or call ListProjects to list projects.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a project.</p>
     * 
     * @param request CreateProjectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateProjectResponse
     */
    public CreateProjectResponse createProjectWithOptions(CreateProjectRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateProject"),
            new TeaPair("version", "2026-07-07"),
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
     * <p>Creates a project in a specified workspace and returns the project ID. If WorkspaceId is not specified, the default workspace of the current account is used. After the project is created, you can call GetProject to query the details or call ListProjects to list projects.</p>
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
     * <b>summary</b> : 
     * <p>Creates a storyboard and saves it to the database. A storyboard serves as a container for the entire video production workflow, storing basic information such as the type, name, resolution, aspect ratio, style, and description, along with material lists, shot lists, and status nodes for script generation and final video synthesis. Upon successful creation, a storyboard ID is returned as the unique credential for all subsequent operations, including script generation, shot generation, synthesis, and querying.</p>
     * 
     * @param request CreateStoryboardRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateStoryboardResponse
     */
    public CreateStoryboardResponse createStoryboardWithOptions(CreateStoryboardRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aspectRatio)) {
            query.put("AspectRatio", request.aspectRatio);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customParams)) {
            query.put("CustomParams", request.customParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("Language", request.language);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resolution)) {
            query.put("Resolution", request.resolution);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scriptType)) {
            query.put("ScriptType", request.scriptType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scriptUrl)) {
            query.put("ScriptUrl", request.scriptUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyboardType)) {
            query.put("StoryboardType", request.storyboardType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.style)) {
            query.put("Style", request.style);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.videoModel)) {
            query.put("VideoModel", request.videoModel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateStoryboard"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateStoryboardResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a storyboard and saves it to the database. A storyboard serves as a container for the entire video production workflow, storing basic information such as the type, name, resolution, aspect ratio, style, and description, along with material lists, shot lists, and status nodes for script generation and final video synthesis. Upon successful creation, a storyboard ID is returned as the unique credential for all subsequent operations, including script generation, shot generation, synthesis, and querying.</p>
     * 
     * @param request CreateStoryboardRequest
     * @return CreateStoryboardResponse
     */
    public CreateStoryboardResponse createStoryboard(CreateStoryboardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createStoryboardWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports two modes: creating a new media asset and overwriting an existing one.</li>
     * <li>When creating a new media asset, the FileInfo and MediaMetaData parameters are required.</li>
     * <li>When overwriting an existing media asset, set Overwrite to true and provide MediaId.</li>
     * <li>You can specify the credential type by using CredentialType. The default value is STS_TOKEN.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates or overwrites a media asset for upload and retrieves upload credentials.</p>
     * 
     * @param request CreateUploadMediaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateUploadMediaResponse
     */
    public CreateUploadMediaResponse createUploadMediaWithOptions(CreateUploadMediaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizConfig)) {
            query.put("BizConfig", request.bizConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credentialType)) {
            query.put("CredentialType", request.credentialType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.entityId)) {
            query.put("EntityId", request.entityId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileInfo)) {
            query.put("FileInfo", request.fileInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaId)) {
            query.put("MediaId", request.mediaId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaMetaData)) {
            query.put("MediaMetaData", request.mediaMetaData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.overwrite)) {
            query.put("Overwrite", request.overwrite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageLocation)) {
            query.put("StorageLocation", request.storageLocation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateUploadMedia"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateUploadMediaResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports two modes: creating a new media asset and overwriting an existing one.</li>
     * <li>When creating a new media asset, the FileInfo and MediaMetaData parameters are required.</li>
     * <li>When overwriting an existing media asset, set Overwrite to true and provide MediaId.</li>
     * <li>You can specify the credential type by using CredentialType. The default value is STS_TOKEN.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates or overwrites a media asset for upload and retrieves upload credentials.</p>
     * 
     * @param request CreateUploadMediaRequest
     * @return CreateUploadMediaResponse
     */
    public CreateUploadMediaResponse createUploadMedia(CreateUploadMediaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createUploadMediaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a studio and triggers the automatic creation of a default project for the studio. Returns the WorkspaceId and the ProjectId of the default project. You can use the ProjectId directly without creating the default project again.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a studio.</p>
     * 
     * @param request CreateWorkspaceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateWorkspaceResponse
     */
    public CreateWorkspaceResponse createWorkspaceWithOptions(CreateWorkspaceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userCountLimit)) {
            query.put("UserCountLimit", request.userCountLimit);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateWorkspace"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateWorkspaceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a studio and triggers the automatic creation of a default project for the studio. Returns the WorkspaceId and the ProjectId of the default project. You can use the ProjectId directly without creating the default project again.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a studio.</p>
     * 
     * @param request CreateWorkspaceRequest
     * @return CreateWorkspaceResponse
     */
    public CreateWorkspaceResponse createWorkspace(CreateWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createWorkspaceWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation also deletes its subcategories, including level-2 and level-3 subcategories. Proceed with caution.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a media asset category.</p>
     * 
     * @param request DeleteAssetCategoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAssetCategoryResponse
     */
    public DeleteAssetCategoryResponse deleteAssetCategoryWithOptions(DeleteAssetCategoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.categoryId)) {
            query.put("CategoryId", request.categoryId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAssetCategory"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAssetCategoryResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation also deletes its subcategories, including level-2 and level-3 subcategories. Proceed with caution.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a media asset category.</p>
     * 
     * @param request DeleteAssetCategoryRequest
     * @return DeleteAssetCategoryResponse
     */
    public DeleteAssetCategoryResponse deleteAssetCategory(DeleteAssetCategoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAssetCategoryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an infinite canvas.</p>
     * 
     * @param request DeleteInfiniteCanvasRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteInfiniteCanvasResponse
     */
    public DeleteInfiniteCanvasResponse deleteInfiniteCanvasWithOptions(DeleteInfiniteCanvasRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.canvasId)) {
            query.put("CanvasId", request.canvasId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteInfiniteCanvas"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteInfiniteCanvasResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an infinite canvas.</p>
     * 
     * @param request DeleteInfiniteCanvasRequest
     * @return DeleteInfiniteCanvasResponse
     */
    public DeleteInfiniteCanvasResponse deleteInfiniteCanvas(DeleteInfiniteCanvasRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteInfiniteCanvasWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes media asset information.</p>
     * 
     * @param request DeleteMediasRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMediasResponse
     */
    public DeleteMediasResponse deleteMediasWithOptions(DeleteMediasRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizConfig)) {
            query.put("BizConfig", request.bizConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deletePhysicalFiles)) {
            query.put("DeletePhysicalFiles", request.deletePhysicalFiles);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputURLs)) {
            query.put("InputURLs", request.inputURLs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaIds)) {
            query.put("MediaIds", request.mediaIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMedias"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMediasResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes media asset information.</p>
     * 
     * @param request DeleteMediasRequest
     * @return DeleteMediasResponse
     */
    public DeleteMediasResponse deleteMedias(DeleteMediasRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteMediasWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a project by ProjectId. The caller must have project management permissions.
     * Default projects cannot be deleted. If you attempt to delete a default project, DefaultProductionNotSupported is returned. This operation marks the project as deleted and does not physically delete all assets in the project.</p>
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
        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteProject"),
            new TeaPair("version", "2026-07-07"),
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
     * <p>Deletes a project by ProjectId. The caller must have project management permissions.
     * Default projects cannot be deleted. If you attempt to delete a default project, DefaultProductionNotSupported is returned. This operation marks the project as deleted and does not physically delete all assets in the project.</p>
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
     * <blockquote>
     * <p>Notice:  The AI generation-related API operations in the current 2026-03-19 API version will be retired soon. Upgrade to the 2026-07-07 API version.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the logon token for an enterprise account.</p>
     * 
     * @param request GenerateYikeLoginTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GenerateYikeLoginTokenResponse
     */
    public GenerateYikeLoginTokenResponse generateYikeLoginTokenWithOptions(GenerateYikeLoginTokenRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoCreateProduction)) {
            query.put("AutoCreateProduction", request.autoCreateProduction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expires)) {
            query.put("Expires", request.expires);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nickName)) {
            query.put("NickName", request.nickName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productionAuth)) {
            query.put("ProductionAuth", request.productionAuth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subUserCredit)) {
            query.put("SubUserCredit", request.subUserCredit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tenant)) {
            query.put("Tenant", request.tenant);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userName)) {
            query.put("UserName", request.userName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GenerateYikeLoginToken"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GenerateYikeLoginTokenResponse());
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice:  The AI generation-related API operations in the current 2026-03-19 API version will be retired soon. Upgrade to the 2026-07-07 API version.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the logon token for an enterprise account.</p>
     * 
     * @param request GenerateYikeLoginTokenRequest
     * @return GenerateYikeLoginTokenResponse
     */
    public GenerateYikeLoginTokenResponse generateYikeLoginToken(GenerateYikeLoginTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.generateYikeLoginTokenWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves an intelligent workflow task.</p>
     * 
     * @param request GetAIAppJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAIAppJobResponse
     */
    public GetAIAppJobResponse getAIAppJobWithOptions(GetAIAppJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.onlyOutputs)) {
            query.put("OnlyOutputs", request.onlyOutputs);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAIAppJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAIAppJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves an intelligent workflow task.</p>
     * 
     * @param request GetAIAppJobRequest
     * @return GetAIAppJobResponse
     */
    public GetAIAppJobResponse getAIAppJob(GetAIAppJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAIAppJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries an asynchronous task of the agent node.</p>
     * 
     * @param request GetAgentJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgentJobResponse
     */
    public GetAgentJobResponse getAgentJobWithOptions(GetAgentJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgentJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgentJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries an asynchronous task of the agent node.</p>
     * 
     * @param request GetAgentJobRequest
     * @return GetAgentJobResponse
     */
    public GetAgentJobResponse getAgentJob(GetAgentJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAgentJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a specified category and a list of its subcategories.</p>
     * 
     * @param request GetAssetCategoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAssetCategoryResponse
     */
    public GetAssetCategoryResponse getAssetCategoryWithOptions(GetAssetCategoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.categoryId)) {
            query.put("CategoryId", request.categoryId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAssetCategory"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAssetCategoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a specified category and a list of its subcategories.</p>
     * 
     * @param request GetAssetCategoryRequest
     * @return GetAssetCategoryResponse
     */
    public GetAssetCategoryResponse getAssetCategory(GetAssetCategoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAssetCategoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries an image generation task.</p>
     * 
     * @param request GetImageGenerationJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetImageGenerationJobResponse
     */
    public GetImageGenerationJobResponse getImageGenerationJobWithOptions(GetImageGenerationJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetImageGenerationJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetImageGenerationJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries an image generation task.</p>
     * 
     * @param request GetImageGenerationJobRequest
     * @return GetImageGenerationJobResponse
     */
    public GetImageGenerationJobResponse getImageGenerationJob(GetImageGenerationJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getImageGenerationJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries an infinite canvas.</p>
     * 
     * @param request GetInfiniteCanvasRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetInfiniteCanvasResponse
     */
    public GetInfiniteCanvasResponse getInfiniteCanvasWithOptions(GetInfiniteCanvasRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.canvasId)) {
            query.put("CanvasId", request.canvasId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetInfiniteCanvas"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetInfiniteCanvasResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries an infinite canvas.</p>
     * 
     * @param request GetInfiniteCanvasRequest
     * @return GetInfiniteCanvasResponse
     */
    public GetInfiniteCanvasResponse getInfiniteCanvas(GetInfiniteCanvasRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getInfiniteCanvasWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries media assets.</p>
     * 
     * @param request GetMediaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMediaResponse
     */
    public GetMediaResponse getMediaWithOptions(GetMediaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authTimeout)) {
            query.put("AuthTimeout", request.authTimeout);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizConfig)) {
            query.put("BizConfig", request.bizConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputURL)) {
            query.put("InputURL", request.inputURL);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isPublicAsset)) {
            query.put("IsPublicAsset", request.isPublicAsset);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaId)) {
            query.put("MediaId", request.mediaId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.referenceId)) {
            query.put("ReferenceId", request.referenceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMedia"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMediaResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries media assets.</p>
     * 
     * @param request GetMediaRequest
     * @return GetMediaResponse
     */
    public GetMediaResponse getMedia(GetMediaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getMediaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries media content comprehension jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries media content comprehension jobs.</p>
     * 
     * @param request GetMediaComprehensionJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMediaComprehensionJobResponse
     */
    public GetMediaComprehensionJobResponse getMediaComprehensionJobWithOptions(GetMediaComprehensionJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMediaComprehensionJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMediaComprehensionJobResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries media content comprehension jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries media content comprehension jobs.</p>
     * 
     * @param request GetMediaComprehensionJobRequest
     * @return GetMediaComprehensionJobResponse
     */
    public GetMediaComprehensionJobResponse getMediaComprehensionJob(GetMediaComprehensionJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getMediaComprehensionJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The IDs in the examples are masked. When querying, use the complete JobId returned when the task is submitted. Do not pass example values that contain <code>****</code>. Pass the JobId returned by SubmitMontageJob to query the task progress and delivery results. Query the task every 5 to 10 seconds until the task succeeds or fails.</p>
     * <h3>Determine task status</h3>
     * <ul>
     * <li>When MontageJob.Status is Queued or Running, the task is queued or running. You can check the current stage through MontageJob.Stage. ShotsScript indicates generating the shot script, MaterialSupplement indicates supplementing materials, EditAssemble indicates assembling the timeline and rendering based on the configuration, and Completed indicates completion.</li>
     * <li>When Status is Succeeded, you can obtain the results. When Status is Failed, stop polling. When troubleshooting a failed task, keep the JobId, RequestId, and Stage.</li>
     * </ul>
     * <h3>Obtain results</h3>
     * <p>The following fields show examples of two delivery modes. The actual return depends on the configuration during submission.</p>
     * <ul>
     * <li>By default, a final video is generated. Parse MontageJob.ResultUrls from a JSON string into an array, and read the Url of each item to obtain the final video. MediaId indicates the media asset ID of the final video, and Duration indicates the duration of the final video in seconds.</li>
     * <li>If you set Config.Assemble.RenderEnabled to false during submission, only the timeline is output. Parse MontageJob.Timelines from a JSON string into an array, and read TimelineId and DownloadURL.
     * If the download URL expires, you can use the same JobId to query again.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries an intelligent video montage task.</p>
     * 
     * @param request GetMontageJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMontageJobResponse
     */
    public GetMontageJobResponse getMontageJobWithOptions(GetMontageJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMontageJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMontageJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>The IDs in the examples are masked. When querying, use the complete JobId returned when the task is submitted. Do not pass example values that contain <code>****</code>. Pass the JobId returned by SubmitMontageJob to query the task progress and delivery results. Query the task every 5 to 10 seconds until the task succeeds or fails.</p>
     * <h3>Determine task status</h3>
     * <ul>
     * <li>When MontageJob.Status is Queued or Running, the task is queued or running. You can check the current stage through MontageJob.Stage. ShotsScript indicates generating the shot script, MaterialSupplement indicates supplementing materials, EditAssemble indicates assembling the timeline and rendering based on the configuration, and Completed indicates completion.</li>
     * <li>When Status is Succeeded, you can obtain the results. When Status is Failed, stop polling. When troubleshooting a failed task, keep the JobId, RequestId, and Stage.</li>
     * </ul>
     * <h3>Obtain results</h3>
     * <p>The following fields show examples of two delivery modes. The actual return depends on the configuration during submission.</p>
     * <ul>
     * <li>By default, a final video is generated. Parse MontageJob.ResultUrls from a JSON string into an array, and read the Url of each item to obtain the final video. MediaId indicates the media asset ID of the final video, and Duration indicates the duration of the final video in seconds.</li>
     * <li>If you set Config.Assemble.RenderEnabled to false during submission, only the timeline is output. Parse MontageJob.Timelines from a JSON string into an array, and read TimelineId and DownloadURL.
     * If the download URL expires, you can use the same JobId to query again.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries an intelligent video montage task.</p>
     * 
     * @param request GetMontageJobRequest
     * @return GetMontageJobResponse
     */
    public GetMontageJobResponse getMontageJob(GetMontageJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getMontageJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the basic information of a project and the permissions of the current caller on the project based on the ProjectId. The project information is contained in the Project object of the response and does not include the list of project assets.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a project.</p>
     * 
     * @param request GetProjectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetProjectResponse
     */
    public GetProjectResponse getProjectWithOptions(GetProjectRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetProject"),
            new TeaPair("version", "2026-07-07"),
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
     * <p>Queries the basic information of a project and the permissions of the current caller on the project based on the ProjectId. The project information is contained in the Project object of the response and does not include the list of project assets.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a project.</p>
     * 
     * @param request GetProjectRequest
     * @return GetProjectResponse
     */
    public GetProjectResponse getProject(GetProjectRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getProjectWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the complete JSON of a storyboard, including the latest generation status (init, generating, completed, or failed) of each node such as materials, shots, final video composition, and script generation, as well as the exact echo of the UserData provided during creation.</p>
     * 
     * @param request GetStoryboardRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetStoryboardResponse
     */
    public GetStoryboardResponse getStoryboardWithOptions(GetStoryboardRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.storyboardId)) {
            query.put("StoryboardId", request.storyboardId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetStoryboard"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetStoryboardResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the complete JSON of a storyboard, including the latest generation status (init, generating, completed, or failed) of each node such as materials, shots, final video composition, and script generation, as well as the exact echo of the UserData provided during creation.</p>
     * 
     * @param request GetStoryboardRequest
     * @return GetStoryboardResponse
     */
    public GetStoryboardResponse getStoryboard(GetStoryboardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getStoryboardWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the status of storyboard generation tasks.</p>
     * 
     * @param request GetStoryboardTaskStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetStoryboardTaskStatusResponse
     */
    public GetStoryboardTaskStatusResponse getStoryboardTaskStatusWithOptions(GetStoryboardTaskStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetStoryboardTaskStatus"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetStoryboardTaskStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the status of storyboard generation tasks.</p>
     * 
     * @param request GetStoryboardTaskStatusRequest
     * @return GetStoryboardTaskStatusResponse
     */
    public GetStoryboardTaskStatusResponse getStoryboardTaskStatus(GetStoryboardTaskStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getStoryboardTaskStatusWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the status and result of a single task by using the JobId returned by the submit operation. When the Status is Finished, you can read the output media assets in Result. Executing indicates that the task is still running.
     * This operation uses AppParams to return the task input parameters. The corresponding field name in the batch query operation is AppInputConfig. The output results are categorized into ImageResult, VideoResult, and AudioResult. Each category contains MediaId and OutputUrl.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a video character replacement task.</p>
     * 
     * @param request GetVideoCharacterReplaceJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoCharacterReplaceJobResponse
     */
    public GetVideoCharacterReplaceJobResponse getVideoCharacterReplaceJobWithOptions(GetVideoCharacterReplaceJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoCharacterReplaceJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoCharacterReplaceJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the status and result of a single task by using the JobId returned by the submit operation. When the Status is Finished, you can read the output media assets in Result. Executing indicates that the task is still running.
     * This operation uses AppParams to return the task input parameters. The corresponding field name in the batch query operation is AppInputConfig. The output results are categorized into ImageResult, VideoResult, and AudioResult. Each category contains MediaId and OutputUrl.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a video character replacement task.</p>
     * 
     * @param request GetVideoCharacterReplaceJobRequest
     * @return GetVideoCharacterReplaceJobResponse
     */
    public GetVideoCharacterReplaceJobResponse getVideoCharacterReplaceJob(GetVideoCharacterReplaceJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoCharacterReplaceJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a video creative generation job.</p>
     * 
     * @param request GetVideoCreativeGenerationJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoCreativeGenerationJobResponse
     */
    public GetVideoCreativeGenerationJobResponse getVideoCreativeGenerationJobWithOptions(GetVideoCreativeGenerationJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoCreativeGenerationJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoCreativeGenerationJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a video creative generation job.</p>
     * 
     * @param request GetVideoCreativeGenerationJobRequest
     * @return GetVideoCreativeGenerationJobResponse
     */
    public GetVideoCreativeGenerationJobResponse getVideoCreativeGenerationJob(GetVideoCreativeGenerationJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoCreativeGenerationJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the status, input, parameters, and final results of a video text removal job based on the <code>JobId</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status, input parameters, and video results of a video text removal job.</p>
     * 
     * @param request GetVideoDetextJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoDetextJobResponse
     */
    public GetVideoDetextJobResponse getVideoDetextJobWithOptions(GetVideoDetextJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            body.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoDetextJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoDetextJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the status, input, parameters, and final results of a video text removal job based on the <code>JobId</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status, input parameters, and video results of a video text removal job.</p>
     * 
     * @param request GetVideoDetextJobRequest
     * @return GetVideoDetextJobResponse
     */
    public GetVideoDetextJobResponse getVideoDetextJob(GetVideoDetextJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoDetextJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a video enhancement task.</p>
     * 
     * @param request GetVideoEnhanceJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoEnhanceJobResponse
     */
    public GetVideoEnhanceJobResponse getVideoEnhanceJobWithOptions(GetVideoEnhanceJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoEnhanceJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoEnhanceJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a video enhancement task.</p>
     * 
     * @param request GetVideoEnhanceJobRequest
     * @return GetVideoEnhanceJobResponse
     */
    public GetVideoEnhanceJobResponse getVideoEnhanceJob(GetVideoEnhanceJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoEnhanceJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a video generation job.</p>
     * 
     * @param request GetVideoGenerationJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoGenerationJobResponse
     */
    public GetVideoGenerationJobResponse getVideoGenerationJobWithOptions(GetVideoGenerationJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoGenerationJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoGenerationJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a video generation job.</p>
     * 
     * @param request GetVideoGenerationJobRequest
     * @return GetVideoGenerationJobResponse
     */
    public GetVideoGenerationJobResponse getVideoGenerationJob(GetVideoGenerationJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoGenerationJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a viral video remake job by using the job ID returned by SubmitVideoRemakeRenderJob, and returns the job status, current stage, content comprehension result, creative script, and rendered video.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a viral video remake job by using the job ID returned by SubmitVideoRemakeRenderJob, and returns the job status, current stage, content comprehension result, creative script, and rendered video.</p>
     * 
     * @param request GetVideoRemakeRenderJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoRemakeRenderJobResponse
     */
    public GetVideoRemakeRenderJobResponse getVideoRemakeRenderJobWithOptions(GetVideoRemakeRenderJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            query.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoRemakeRenderJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoRemakeRenderJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a viral video remake job by using the job ID returned by SubmitVideoRemakeRenderJob, and returns the job status, current stage, content comprehension result, creative script, and rendered video.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a viral video remake job by using the job ID returned by SubmitVideoRemakeRenderJob, and returns the job status, current stage, content comprehension result, creative script, and rendered video.</p>
     * 
     * @param request GetVideoRemakeRenderJobRequest
     * @return GetVideoRemakeRenderJobResponse
     */
    public GetVideoRemakeRenderJobResponse getVideoRemakeRenderJob(GetVideoRemakeRenderJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoRemakeRenderJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the status, input, parameters, and final results of a video translation job based on JobId.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status, input parameters, and multilingual outputs of a video translation job.</p>
     * 
     * @param request GetVideoTranslationJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVideoTranslationJobResponse
     */
    public GetVideoTranslationJobResponse getVideoTranslationJobWithOptions(GetVideoTranslationJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            body.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVideoTranslationJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVideoTranslationJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the status, input, parameters, and final results of a video translation job based on JobId.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status, input parameters, and multilingual outputs of a video translation job.</p>
     * 
     * @param request GetVideoTranslationJobRequest
     * @return GetVideoTranslationJobResponse
     */
    public GetVideoTranslationJobResponse getVideoTranslationJob(GetVideoTranslationJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getVideoTranslationJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the membership plan and credit information of the Yike main account.</p>
     * 
     * @param request GetYikeAccountCreditRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetYikeAccountCreditResponse
     */
    public GetYikeAccountCreditResponse getYikeAccountCreditWithOptions(GetYikeAccountCreditRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetYikeAccountCredit"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetYikeAccountCreditResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the membership plan and credit information of the Yike main account.</p>
     * 
     * @param request GetYikeAccountCreditRequest
     * @return GetYikeAccountCreditResponse
     */
    public GetYikeAccountCreditResponse getYikeAccountCredit(GetYikeAccountCreditRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getYikeAccountCreditWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the actual credits consumed by a task.</p>
     * 
     * @param request GetYikeJobCreditRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetYikeJobCreditResponse
     */
    public GetYikeJobCreditResponse getYikeJobCreditWithOptions(GetYikeJobCreditRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.jobId)) {
            body.put("JobId", request.jobId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetYikeJobCredit"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetYikeJobCreditResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the actual credits consumed by a task.</p>
     * 
     * @param request GetYikeJobCreditRequest
     * @return GetYikeJobCreditResponse
     */
    public GetYikeJobCreditResponse getYikeJobCredit(GetYikeJobCreditRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getYikeJobCreditWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries media content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Imports media assets.</p>
     * 
     * @param request ImportMediaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ImportMediaResponse
     */
    public ImportMediaResponse importMediaWithOptions(ImportMediaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizConfig)) {
            query.put("BizConfig", request.bizConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.categoryId)) {
            query.put("CategoryId", request.categoryId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.coverURL)) {
            query.put("CoverURL", request.coverURL);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dynamicMetaData)) {
            query.put("DynamicMetaData", request.dynamicMetaData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.entityId)) {
            query.put("EntityId", request.entityId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.importSource)) {
            query.put("ImportSource", request.importSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputURL)) {
            query.put("InputURL", request.inputURL);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaTags)) {
            query.put("MediaTags", request.mediaTags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaType)) {
            query.put("MediaType", request.mediaType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.overwrite)) {
            query.put("Overwrite", request.overwrite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.referenceId)) {
            query.put("ReferenceId", request.referenceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.registerConfig)) {
            query.put("RegisterConfig", request.registerConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.yikeAssetConfig)) {
            query.put("YikeAssetConfig", request.yikeAssetConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ImportMedia"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ImportMediaResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries media content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Imports media assets.</p>
     * 
     * @param request ImportMediaRequest
     * @return ImportMediaResponse
     */
    public ImportMediaResponse importMedia(ImportMediaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.importMediaWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a paginated list of categories.</p>
     * 
     * @param request ListAssetCategoriesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAssetCategoriesResponse
     */
    public ListAssetCategoriesResponse listAssetCategoriesWithOptions(ListAssetCategoriesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAssetCategories"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAssetCategoriesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a paginated list of categories.</p>
     * 
     * @param request ListAssetCategoriesRequest
     * @return ListAssetCategoriesResponse
     */
    public ListAssetCategoriesResponse listAssetCategories(ListAssetCategoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAssetCategoriesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of infinite canvases.</p>
     * 
     * @param request ListInfiniteCanvasesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListInfiniteCanvasesResponse
     */
    public ListInfiniteCanvasesResponse listInfiniteCanvasesWithOptions(ListInfiniteCanvasesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("Keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productionId)) {
            query.put("ProductionId", request.productionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortBy)) {
            query.put("SortBy", request.sortBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            query.put("SortOrder", request.sortOrder);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListInfiniteCanvases"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListInfiniteCanvasesResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of infinite canvases.</p>
     * 
     * @param request ListInfiniteCanvasesRequest
     * @return ListInfiniteCanvasesResponse
     */
    public ListInfiniteCanvasesResponse listInfiniteCanvases(ListInfiniteCanvasesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listInfiniteCanvasesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation retrieves all media folders in a specified project (<code>ProductionId</code>). Pagination is supported by using the <code>PageNo</code> and <code>PageSize</code> parameters.</li>
     * <li>If <code>ProductionId</code> is not provided, the default project of the current account is used.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the media folders in a specified project. Pagination is supported.</p>
     * 
     * @param request ListMediaFoldersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMediaFoldersResponse
     */
    public ListMediaFoldersResponse listMediaFoldersWithOptions(ListMediaFoldersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productionId)) {
            query.put("ProductionId", request.productionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMediaFolders"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMediaFoldersResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation retrieves all media folders in a specified project (<code>ProductionId</code>). Pagination is supported by using the <code>PageNo</code> and <code>PageSize</code> parameters.</li>
     * <li>If <code>ProductionId</code> is not provided, the default project of the current account is used.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the media folders in a specified project. Pagination is supported.</p>
     * 
     * @param request ListMediaFoldersRequest
     * @return ListMediaFoldersResponse
     */
    public ListMediaFoldersResponse listMediaFolders(ListMediaFoldersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listMediaFoldersWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of projects accessible to the current caller. You can use WorkspaceId to filter projects by workspace. For pagination, specify both PageNo and PageSize as positive integers starting from 1. If valid values are not provided for both parameters, the query defaults to page 1 with 10 entries per page. The response includes ProjectList but does not include TotalCount. MaxResults and NextToken are retained for backward compatibility and are not used for pagination.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of projects.</p>
     * 
     * @param request ListProjectsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListProjectsResponse
     */
    public ListProjectsResponse listProjectsWithOptions(ListProjectsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListProjects"),
            new TeaPair("version", "2026-07-07"),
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
     * <p>Queries the list of projects accessible to the current caller. You can use WorkspaceId to filter projects by workspace. For pagination, specify both PageNo and PageSize as positive integers starting from 1. If valid values are not provided for both parameters, the query defaults to page 1 with 10 entries per page. The response includes ProjectList but does not include TotalCount. MaxResults and NextToken are retained for backward compatibility and are not used for pagination.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of projects.</p>
     * 
     * @param request ListProjectsRequest
     * @return ListProjectsResponse
     */
    public ListProjectsResponse listProjects(ListProjectsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listProjectsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of workspaces accessible to the current caller. You can use PageNo and PageSize to paginate the results. The default page number is 1, and the default page size is 10. The response includes WorkspaceList and TotalCount. The ID of the default project for a workspace is returned in the DefaultProjectId field.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of workspaces.</p>
     * 
     * @param request ListWorkspacesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListWorkspacesResponse
     */
    public ListWorkspacesResponse listWorkspacesWithOptions(ListWorkspacesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListWorkspaces"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListWorkspacesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of workspaces accessible to the current caller. You can use PageNo and PageSize to paginate the results. The default page number is 1, and the default page size is 10. The response includes WorkspaceList and TotalCount. The ID of the default project for a workspace is returned in the DefaultProjectId field.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of workspaces.</p>
     * 
     * @param request ListWorkspacesRequest
     * @return ListWorkspacesResponse
     */
    public ListWorkspacesResponse listWorkspaces(ListWorkspacesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listWorkspacesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before submitting a task, validates the input materials for a specified application. AppParams is a JSON-serialized string. The field names must match the input definition of the application corresponding to the AppId. Image, audio, and video materials must match the input types and be accessible.
     * If Status is Success, the validation passes and Result is an empty array. If Status is Failed, Result returns the failed parameter keys and error codes for each item. This operation does not create a task. After the validation passes, call SubmitVideoCharacterReplaceJob to submit the task.</p>
     * 
     * <b>summary</b> : 
     * <p>Pre-validates a video character replacement task.</p>
     * 
     * @param request PrecheckVideoCharacterReplaceJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return PrecheckVideoCharacterReplaceJobResponse
     */
    public PrecheckVideoCharacterReplaceJobResponse precheckVideoCharacterReplaceJobWithOptions(PrecheckVideoCharacterReplaceJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appParams)) {
            query.put("AppParams", request.appParams);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PrecheckVideoCharacterReplaceJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PrecheckVideoCharacterReplaceJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before submitting a task, validates the input materials for a specified application. AppParams is a JSON-serialized string. The field names must match the input definition of the application corresponding to the AppId. Image, audio, and video materials must match the input types and be accessible.
     * If Status is Success, the validation passes and Result is an empty array. If Status is Failed, Result returns the failed parameter keys and error codes for each item. This operation does not create a task. After the validation passes, call SubmitVideoCharacterReplaceJob to submit the task.</p>
     * 
     * <b>summary</b> : 
     * <p>Pre-validates a video character replacement task.</p>
     * 
     * @param request PrecheckVideoCharacterReplaceJobRequest
     * @return PrecheckVideoCharacterReplaceJobResponse
     */
    public PrecheckVideoCharacterReplaceJobResponse precheckVideoCharacterReplaceJob(PrecheckVideoCharacterReplaceJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.precheckVideoCharacterReplaceJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves media asset information that matches the specified parameters.</p>
     * 
     * @param request SearchMediaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SearchMediaResponse
     */
    public SearchMediaResponse searchMediaWithOptions(SearchMediaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizConfig)) {
            query.put("BizConfig", request.bizConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.categoryId)) {
            query.put("CategoryId", request.categoryId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isPublicAsset)) {
            query.put("IsPublicAsset", request.isPublicAsset);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.match)) {
            query.put("Match", request.match);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scrollToken)) {
            query.put("ScrollToken", request.scrollToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortBy)) {
            query.put("SortBy", request.sortBy);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SearchMedia"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SearchMediaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves media asset information that matches the specified parameters.</p>
     * 
     * @param request SearchMediaRequest
     * @return SearchMediaResponse
     */
    public SearchMediaResponse searchMedia(SearchMediaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.searchMediaWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Starts an AI application task.</p>
     * 
     * @param request SubmitAIAppJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitAIAppJobResponse
     */
    public SubmitAIAppJobResponse submitAIAppJobWithOptions(SubmitAIAppJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            query.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appVersion)) {
            query.put("AppVersion", request.appVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inputs)) {
            body.put("Inputs", request.inputs);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitAIAppJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitAIAppJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Starts an AI application task.</p>
     * 
     * @param request SubmitAIAppJobRequest
     * @return SubmitAIAppJobResponse
     */
    public SubmitAIAppJobResponse submitAIAppJob(SubmitAIAppJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitAIAppJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits an asynchronous task for an agent node.</p>
     * 
     * @param request SubmitAgentJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitAgentJobResponse
     */
    public SubmitAgentJobResponse submitAgentJobWithOptions(SubmitAgentJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.notifyUrl)) {
            query.put("NotifyUrl", request.notifyUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            query.put("Prompt", request.prompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skill)) {
            query.put("Skill", request.skill);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitAgentJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitAgentJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits an asynchronous task for an agent node.</p>
     * 
     * @param request SubmitAgentJobRequest
     * @return SubmitAgentJobResponse
     */
    public SubmitAgentJobResponse submitAgentJob(SubmitAgentJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitAgentJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits an image generation task.</p>
     * 
     * @param request SubmitImageGenerationJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitImageGenerationJobResponse
     */
    public SubmitImageGenerationJobResponse submitImageGenerationJobWithOptions(SubmitImageGenerationJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aspectRatio)) {
            query.put("AspectRatio", request.aspectRatio);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            query.put("Input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobParameters)) {
            query.put("JobParameters", request.jobParameters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobType)) {
            query.put("JobType", request.jobType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.n)) {
            query.put("N", request.n);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resolution)) {
            query.put("Resolution", request.resolution);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scene)) {
            query.put("Scene", request.scene);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitImageGenerationJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitImageGenerationJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits an image generation task.</p>
     * 
     * @param request SubmitImageGenerationJobRequest
     * @return SubmitImageGenerationJobResponse
     */
    public SubmitImageGenerationJobResponse submitImageGenerationJob(SubmitImageGenerationJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitImageGenerationJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation performs content understanding based on provided media files, such as video URLs. Additionally, you can pass custom parameters through the <code>UserData</code> field, which are returned as-is in the callback.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits a media content understanding job.</p>
     * 
     * @param request SubmitMediaComprehensionJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitMediaComprehensionJobResponse
     */
    public SubmitMediaComprehensionJobResponse submitMediaComprehensionJobWithOptions(SubmitMediaComprehensionJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            query.put("Input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobParams)) {
            query.put("JobParams", request.jobParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobType)) {
            query.put("JobType", request.jobType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitMediaComprehensionJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitMediaComprehensionJobResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation performs content understanding based on provided media files, such as video URLs. Additionally, you can pass custom parameters through the <code>UserData</code> field, which are returned as-is in the callback.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits a media content understanding job.</p>
     * 
     * @param request SubmitMediaComprehensionJobRequest
     * @return SubmitMediaComprehensionJobResponse
     */
    public SubmitMediaComprehensionJobResponse submitMediaComprehensionJob(SubmitMediaComprehensionJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitMediaComprehensionJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Submit a single request to generate storyboards, supplement media, and complete editing. The job runs asynchronously and generates a vertical video with voiceover and no automatic subtitles by default.
     * <strong>The IDs in the examples are masked.</strong> When making a call, replace values containing **** with actual IDs that you have permission to use. When using the default voice, omit VoiceId.
     * <strong>Quick configuration guide</strong></p>
     * <ul>
     * <li>To provide only media and requirements, fill in Input.Media and Input.Prompt, and set Config to {}.</li>
     * <li>To fix the voiceover script and duration, fill in Input.CreativeScript and Config.DurationTarget. For deduplication across multiple plans, refer to Config.Shots.</li>
     * <li>To select a voice or adjust the synthesis speed, refer to Config.Voiceover and Config.Supplement.Voiceover respectively.</li>
     * <li>To retrieve only the timeline, adjust the pacing, or add background music, refer to Config.Assemble. To borrow the style of a reference video, refer to the reference editing section at the end.</li>
     * </ul>
     * <h3>First invocation</h3>
     * <ol>
     * <li>Prepare 1 to 50 videos or images that you have permission to use. Replace the media IDs and URLs in the examples with your own values.</li>
     * <li>Paste the corresponding JSON into the <strong>Input</strong> and <strong>Config</strong> input boxes in the OpenAPI Explorer. You can leave ProjectId empty for the first creation. When using an SDK, convert each object into a sequence once and pass them to the string parameters with the same names.</li>
     * <li>After a successful commit, save the returned JobId and ProjectId. Use the JobId to invoke <a href="https://api.aliyun.com/api/Yike/2026-07-07/GetMontageJob">GetMontageJob</a>. Query the status every 5 to 10 seconds. Queued and Running indicate that the job is still being processed. When the status is Succeeded, parse the JSON array string in MontageJob.ResultUrls to obtain the final video. When the status is Failed, stop polling. For troubleshooting, keep the RequestId, JobId, and MontageJob.Stage.
     * <strong>Simplest request</strong>
     * Fill in the media and editing requirements in Input.</li>
     * </ol>
     * <pre><code class="language-json">{
     *   &quot;Media&quot;: [
     *     {
     *       &quot;MediaId&quot;: &quot;4a5f****e297&quot;
     *     }
     *   ],
     *   &quot;Prompt&quot;: &quot;Edit a hoodie showcase video, highlight fabric details, and add a Chinese voiceover.&quot;
     * }
     * </code></pre>
     * <p>Config is required. To use the default configurations, set it to {}.</p>
     * <h3>Example 1: Generate a 10-second vertical video with voiceover based on the original script</h3>
     * <p><strong>Input</strong>: The following example uses a mix of media IDs and video URLs. Place the original voiceover script in CreativeScript and the shot requirements in Prompt.</p>
     * <pre><code class="language-json">{
     *   &quot;Media&quot;: [
     *     {
     *       &quot;MediaId&quot;: &quot;4a5f****e297&quot;,
     *       &quot;Type&quot;: &quot;video&quot;,
     *       &quot;Description&quot;: &quot;Full-body shot of the hoodie&quot;
     *     },
     *     {
     *       &quot;MediaUrl&quot;: &quot;https://example-bucket.oss-cn-shanghai.aliyuncs.com/sleeve.mp4&quot;,
     *       &quot;Type&quot;: &quot;video&quot;,
     *       &quot;Description&quot;: &quot;Close-up of cuffs and fabric&quot;
     *     }
     *   ],
     *   &quot;Prompt&quot;: &quot;Edit according to the original voiceover script. First show the full-body effect, then cut to close-ups of the fabric and cuffs. Use only the provided footage.&quot;,
     *   &quot;CreativeScript&quot;: &quot;This hoodie has a loose fit, allowing you to raise your arms freely. The fabric is soft and skin-friendly, and the cuffs are gently gathered, making it simple and comfortable for daily wear.&quot;
     * }
     * </code></pre>
     * <p><strong>Config</strong>: Outputs a 1080 × 1920 video at 30 frames per second. Disabling automatic subtitles preserves the existing text in the original media.</p>
     * <pre><code class="language-json">{
     *   &quot;DurationTarget&quot;: 10,
     *   &quot;AspectRatio&quot;: &quot;9:16&quot;,
     *   &quot;Voiceover&quot;: {
     *     &quot;VoiceId&quot;: &quot;long****yue&quot;
     *   },
     *   &quot;SubtitleEnabled&quot;: false,
     *   &quot;OutputMediaConfig&quot;: {
     *     &quot;Width&quot;: 1080,
     *     &quot;Height&quot;: 1920,
     *     &quot;Fps&quot;: 30
     *   }
     * }
     * </code></pre>
     * <h3>Example 2: Preserve the original audio and retrieve only the editing timeline</h3>
     * <p>Provide videos with audio in Input.Media, set Input.Prompt to &quot;Preserve the original on-site audio and edit the complete operation process&quot;, and omit CreativeScript. Fill the following object into Config. After the job succeeds, parse MontageJob.Timelines. You do not need to wait for the final video URL.</p>
     * <pre><code class="language-json">{
     *   &quot;Voiceover&quot;: {
     *     &quot;Enabled&quot;: false
     *   },
     *   &quot;PreserveOriginalAudio&quot;: true,
     *   &quot;Assemble&quot;: {
     *     &quot;RenderEnabled&quot;: false
     *   }
     * }
     * </code></pre>
     * <h3>Request parameter quick reference</h3>
     * <p>The following tables list subfields by object. A dot indicates a nested level. For example, Voiceover.Enabled is written as {&quot;Voiceover&quot;:{&quot;Enabled&quot;:false}}. Field names and enum values are case-sensitive. Omit optional fields that are not used, and do not pass null. Write Boolean values as true or false, and do not enclose numbers in quotes.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and method</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Input</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>The JSON string for media and creation requirements. It must include Media and Prompt.</td>
     * </tr>
     * <tr>
     * <td>Config</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>The JSON string for editing configuration. Set it to {} for the default configurations. Do not leave it empty.</td>
     * </tr>
     * <tr>
     * <td>ProjectId</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The ID of an existing editing project. It must be 1 to 64 characters in length. If omitted, automatic creation is performed. Use JobId to query the node.</td>
     * </tr>
     * </tbody></table>
     * <h3>Input: Media and creation requirements</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Media</td>
     * <td>Object[]</td>
     * <td>Yes</td>
     * <td>1 to 50 videos or images. You can use a mix of both. Do not pass the same media repeatedly.</td>
     * </tr>
     * <tr>
     * <td>Media[].MediaId</td>
     * <td>String</td>
     * <td>Mutually exclusive with MediaUrl</td>
     * <td>The registered media ID that you have permission to use. It must be 1 to 128 characters in length.</td>
     * </tr>
     * <tr>
     * <td>Media[].MediaUrl</td>
     * <td>String</td>
     * <td>Mutually exclusive with MediaId</td>
     * <td>A readable HTTP or HTTPS direct link to the media. It can be up to 4,096 characters in length. MediaURL is also supported, but the two spellings cannot be used at the same time. HTTPS is recommended. The service imports the media before editing.</td>
     * </tr>
     * <tr>
     * <td>Media[].Type</td>
     * <td>String</td>
     * <td>Required when MediaUrl is passed</td>
     * <td>Set to video for videos and image for images. It can be omitted when MediaId is used.</td>
     * </tr>
     * <tr>
     * <td>Media[].Description</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Describes the footage. It can be up to 2,000 characters in length. For example, &quot;Model raises arm, close-up of cuffs&quot;.</td>
     * </tr>
     * <tr>
     * <td>Prompt</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>1 to 20,000 characters. Specifies the purpose, shot sequence, and pacing. The storyboard, media supplementation, and editing stages all receive this requirement.</td>
     * </tr>
     * <tr>
     * <td>CreativeScript</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Specifies the original voiceover script. It must be 1 to 20,000 characters in length. If omitted, the voiceover can be planned based on the Prompt. When a script is provided, Prompt is still required, and ScriptCount can only be 1.</td>
     * </tr>
     * <tr>
     * <td>StructureDescription</td>
     * <td>String</td>
     * <td>No</td>
     * <td>1 to 20,000 characters. For example, &quot;First demonstrate the pain point, then show the operation, and finally summarize the effect&quot;.</td>
     * </tr>
     * <tr>
     * <td>Products</td>
     * <td>Object[]</td>
     * <td>No</td>
     * <td>Product information. Up to 1 item. For example, [{&quot;Title&quot;:&quot;Hooded sweatshirt&quot;,&quot;SellingPoints&quot;:[&quot;Soft&quot;,&quot;Loose fit&quot;]}].</td>
     * </tr>
     * <tr>
     * <td>Products[].Title</td>
     * <td>String</td>
     * <td>Required when product is provided</td>
     * <td>The product name. It must be 1 to 100 characters in length.</td>
     * </tr>
     * <tr>
     * <td>Products[].SellingPoints</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>A list of selling points. Up to 20 items, each 1 to 200 characters in length.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>The reference video and sampling range. For details, see the &quot;Reference editing&quot; section below.</td>
     * </tr>
     * <tr>
     * <td><strong>When using media URLs</strong>, make sure that the URL import capability is enabled in the current region. Use direct links that include the domain name and file path, without ports, fragment identifiers, or encoded path separators. Private media must have read permissions, and temporary URLs must remain valid during the import period. Use registered MediaIds whenever possible.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Config: Duration, audio, and output specifications</h3>
     * <p>Default values are used when the fields in the following table are not specified. Advanced configurations for storyboards, media supplementation, and editing are placed in the Shots, Supplement, and Assemble objects respectively.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>DurationTarget</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The target duration in seconds. Valid values: 1.5 to 600. Decimals are supported. When set, the system plans for a fixed duration by default. If omitted, the duration is planned based on the Prompt and media.</td>
     * </tr>
     * <tr>
     * <td>AspectRatio</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The aspect ratio of the final video. Valid values: 9:16 for vertical (default), 16:9 for horizontal, and 1:1 for square.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to arrange a voiceover. Default value: true. Set to false if no voiceover is needed, and omit VoiceId at the same time.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.VoiceId</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The ID of an available voice. It must be 1 to 160 characters in length. During automatic voiceover, if no voice, model, or intelligent voice selection is specified, the system uses the default voice.</td>
     * </tr>
     * <tr>
     * <td>SubtitleEnabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to add voiceover subtitles. Default value: false. Set to true if subtitles are needed.</td>
     * </tr>
     * <tr>
     * <td>PreserveOriginalAudio</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to preserve the original audio of the media. Default value: false. When using only the original audio, disable Voiceover.Enabled at the same time.</td>
     * </tr>
     * <tr>
     * <td>OutputMediaConfig.Width</td>
     * <td>Integer</td>
     * <td>Required when Height is specified</td>
     * <td>The output width in pixels. It must be an even number from 2 to 4,096.</td>
     * </tr>
     * <tr>
     * <td>OutputMediaConfig.Height</td>
     * <td>Integer</td>
     * <td>Required when Width is specified</td>
     * <td>The output height in pixels. It must be an even number from 2 to 4,096. The aspect ratio must match AspectRatio.</td>
     * </tr>
     * <tr>
     * <td>OutputMediaConfig.Fps</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The frames per second. Valid values: 1 to 60. Default value: 30.</td>
     * </tr>
     * <tr>
     * <td>When width and height are not specified, the resolution is 720 × 1280 for vertical, 1280 × 720 for horizontal, and 720 × 720 for square.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Config.AutoRepair: Automatic repair</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to attempt to repair recoverable issues. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>MaxRounds</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of repair rounds. Valid values: 0 to 5. Default value: 2.</td>
     * </tr>
     * <tr>
     * <td>AllowReplaceVisual</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow reselecting footage. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>AllowRewriteNarration</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow rewriting the voiceover. Default value: false. Keep it disabled when the original script must be preserved.</td>
     * </tr>
     * <tr>
     * <td>AllowRegenerateVoiceover</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow regenerating the voiceover. Default value: false. When explicitly specifying a synthesis model and enabling regeneration, you must specify a matching VoiceId.</td>
     * </tr>
     * <tr>
     * <td><strong>When specifying both duration and original script</strong>, keep the default repair strategy and provide more available shots than the target duration requires. The job may still fail if the voiceover is too long, the footage is insufficient, or the speed adjustment exceeds the allowed range.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Config.Shots: Storyboard planning</h3>
     * <p>You can omit the entire Shots object when you only need to specify the duration, aspect ratio, and voice. The availability of the following advanced configurations depends on the current region and enabled capabilities.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ScriptCount</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of storyboard plans to generate. Valid values: 1 to 10. Default value: 1. It can only be 1 when CreativeScript is provided.</td>
     * </tr>
     * <tr>
     * <td>OutputLanguage</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The output language. Valid values: zh for Chinese (default) and en for English.</td>
     * </tr>
     * <tr>
     * <td>Industry</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The industry name. Default value: &quot;General&quot;. For example, &quot;Apparel&quot;.</td>
     * </tr>
     * <tr>
     * <td>CustomPrompt</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Supplementary requirements used only for the storyboard. It must be 1 to 20,000 characters in length. Place full-process requirements in Input.Prompt.</td>
     * </tr>
     * <tr>
     * <td>Structure</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Lists content segments in order. At least 1 item is required, and no duplicates are allowed. For example, [&quot;Show finished product&quot;,&quot;Operation process&quot;,&quot;Effect comparison&quot;].</td>
     * </tr>
     * <tr>
     * <td>DurationPolicy.Mode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>fixed sets a fixed target. Do not fill in Min or Max. flexible allows adjustment within a range. Fill in DurationTarget at the same time.</td>
     * </tr>
     * <tr>
     * <td>DurationPolicy.Min</td>
     * <td>Number</td>
     * <td>Required when flexible is used</td>
     * <td>The minimum duration in seconds. When setting a range, ensure 1.5 ≤ Min ≤ DurationTarget ≤ Max ≤ 600.</td>
     * </tr>
     * <tr>
     * <td>DurationPolicy.Max</td>
     * <td>Number</td>
     * <td>Required when flexible is used</td>
     * <td>The maximum duration in seconds. For example, if the target is 30 seconds, allow 28 to 32 seconds.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.Speed</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The estimated voiceover speed for the storyboard. Valid values: Slow, Normal (default), and Fast.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.SpeechRate</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The estimated speech rate multiplier. Valid values: 0.5 to 2. It takes precedence over Speed. To adjust the actual synthesis speed, use Supplement.Voiceover.Speed.</td>
     * </tr>
     * <tr>
     * <td>PlanningStrategy</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Valid values: auto (default), material_first, creative_first, and hybrid.</td>
     * </tr>
     * <tr>
     * <td>CreativeFreedom</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The degree of creative freedom. Valid values: conservative, balanced (default), and exploratory.</td>
     * </tr>
     * <tr>
     * <td>MaterialPolicy.AllowSupplement</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow the storyboard to request additional footage. Default value: false. Voiceovers can still be generated when this is disabled.</td>
     * </tr>
     * <tr>
     * <td>MaterialPolicy.AllowedSources</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Must include provided for your own media. You can add search for retrieval and generate for generation. By default, only your own media is used. When supplementation is enabled, retrieval is allowed by default. You must also configure the corresponding Supplement strategy.</td>
     * </tr>
     * <tr>
     * <td>Background.MediaId</td>
     * <td>String</td>
     * <td>Required when Background is set</td>
     * <td>The media ID of the full-video background image. It cannot be used together with Assemble.BackgroundTemplate.</td>
     * </tr>
     * <tr>
     * <td>Background.Scope</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The scope of the background application. Only FullTimeline is supported.</td>
     * </tr>
     * <tr>
     * <td>Background.FitMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Valid values: Contain to display fully (default) and Cover to fill and crop.</td>
     * </tr>
     * <tr>
     * <td>EditorialPreset</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Set to Promo to use the promotional preset. If omitted, no preset is specified. EditorialPreset is set separately for each stage.</td>
     * </tr>
     * <tr>
     * <td><strong>Deduplication rules for batch generation</strong> are placed in Config.Shots.DiversityPolicy. It measures the overlap within the same job based on the time intervals of the source media.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Field</td>
     * <td>Type</td>
     * <td>Required</td>
     * <td>Purpose and usage</td>
     * </tr>
     * <tr>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * </tr>
     * <tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to enable deduplication. Default value: false.</td>
     * </tr>
     * <tr>
     * <td>Scope</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The effective scope. Only job is supported.</td>
     * </tr>
     * <tr>
     * <td>MaxPairwiseOverlapRatio</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The maximum allowed overlap ratio between any two plans. Valid values: 0 to 1. Default value: 0.2.</td>
     * </tr>
     * <tr>
     * <td>MaxSourceIntervalUses</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of times the same source interval can be used. Valid values: 1 to 10. Default value: 2.</td>
     * </tr>
     * <tr>
     * <td>ExemptRequiredSegments</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to exempt required segments. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>OnInsufficient</td>
     * <td>String</td>
     * <td>No</td>
     * <td>When media is insufficient, partial_failure allows some plans to fail (default), and best_effort tries to minimize overlap.</td>
     * </tr>
     * <tr>
     * <td><strong>Candidate shot evaluation</strong> is placed in Config.Shots.EditorialPolicy. All quantities and durations are integers.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Field</td>
     * <td>Type</td>
     * <td>Required</td>
     * <td>Purpose and usage</td>
     * </tr>
     * <tr>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * </tr>
     * <tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to evaluate the editing suitability of candidate clips. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>MaxCandidates</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of candidates to evaluate. Valid values: 1 to 32. Default value: 12.</td>
     * </tr>
     * <tr>
     * <td>InitialCandidates</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of candidates to evaluate in the first round. Valid values: 1 to 16. Default value: 6. It cannot exceed MaxCandidates.</td>
     * </tr>
     * <tr>
     * <td>MaxReviewSeconds</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum total duration of media to evaluate. Valid values: 1 to 600 seconds. Default value: 180.</td>
     * </tr>
     * <tr>
     * <td>MaxClipSeconds</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum evaluation duration for a single candidate. Valid values: 1 to 60 seconds. Default value: 30.</td>
     * </tr>
     * <tr>
     * <td>SamplingFps</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of frames extracted per second during evaluation. Valid values: 2 to 10. Default value: 4.</td>
     * </tr>
     * </tbody></table>
     * <h3>Config.Supplement: Media supplementation and synthesized voiceover</h3>
     * <p>By default, the system retrieves footage from the input media, reuses existing image overlays and music, and does not automatically generate new videos or images. To use a specified voice for the voiceover, simply fill in Config.Voiceover.VoiceId.</p>
     * <h4>Voiceover: Actual voiceover</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Mode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Auto synthesizes on demand (default). ReuseOnly only reuses existing voiceovers. When reusing, pass only Mode and omit Config.Voiceover.VoiceId. You can omit the entire Supplement.Voiceover when voiceover is disabled.</td>
     * </tr>
     * <tr>
     * <td>Preset</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Adaptive automatically selects a voiceover scheme. It is only used for Auto. You cannot specify VoiceId, Model, Speed, Volume, or SampleRate at the same time.</td>
     * </tr>
     * <tr>
     * <td>Model</td>
     * <td>String</td>
     * <td>Required when manually adjusting synthesis parameters</td>
     * <td>Select Wonder-TTS-2.0 or Wonder-TTS-3.0. It is only used for Auto. If a voice is specified, it must match the model.</td>
     * </tr>
     * <tr>
     * <td>Speed</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The synthesis speed multiplier. Valid values: 0.5 to 2. Default value: 1 when a model is specified. A value greater than 1 speeds up the voiceover.</td>
     * </tr>
     * <tr>
     * <td>Volume</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The synthesis volume multiplier. Valid values: 0.5 to 2. Default value: 1 when a model is specified.</td>
     * </tr>
     * <tr>
     * <td>SampleRate</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The sampling rate in Hz. Valid values: 8000, 16000, 22050, 24000, 32000, 44100, or 48000. Default value: 24000 when a model is specified.</td>
     * </tr>
     * <tr>
     * <td>For example, the following Config estimates the voiceover duration at a 1.1× speech rate and synthesizes the voiceover. The first parameter is used for shot selection, and the second parameter affects the synthesized audio. The final video will also be adapted to the duration according to DurationFit.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;Shots&quot;: {
     *     &quot;Voiceover&quot;: {
     *       &quot;SpeechRate&quot;: 1.1
     *     }
     *   },
     *   &quot;Supplement&quot;: {
     *     &quot;Voiceover&quot;: {
     *       &quot;Mode&quot;: &quot;Auto&quot;,
     *       &quot;Model&quot;: &quot;Wonder-TTS-3.0&quot;,
     *       &quot;Speed&quot;: 1.1
     *     }
     *   }
     * }
     * </code></pre>
     * <h4>Visual, ImageOverlay, and Music: Media supplementation strategies</h4>
     * <p>Visual controls the main footage. The default is SearchOnly, with 3 candidates. ImageOverlay controls image overlays, and Music controls the background music in the storyboard. The default for both is ReuseOnly, with 1 candidate. The fields in the following table are written into the corresponding objects, such as Config.Supplement.Visual.Strategy.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Strategy</td>
     * <td>String</td>
     * <td>No</td>
     * <td>ReuseOnly reuses only, SearchOnly searches only, SearchThenGenerate searches first and then generates, and GenerateOnly generates only. Music only supports the first two.</td>
     * </tr>
     * <tr>
     * <td>CandidateCount</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of candidates. Valid values: 1 to 10.</td>
     * </tr>
     * <tr>
     * <td>Search.Sources</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Can be filled for search-only strategies. InputMedia uses input media (default), and SearchLibrary uses the media library. Both can be specified at the same time, but no duplicates are allowed.</td>
     * </tr>
     * <tr>
     * <td>Search.SearchLibraryIds</td>
     * <td>String[]</td>
     * <td>Required when SearchLibrary is selected</td>
     * <td>1 to 20 media library IDs that you have permission to search. No duplicates are allowed. Omit if no media library is selected.</td>
     * </tr>
     * <tr>
     * <td>Generation.AllowedMediaTypes</td>
     * <td>String[]</td>
     * <td>Required for generation strategies</td>
     * <td>Specifies the types that can be generated. For Visual, you can fill in [&quot;video&quot;,&quot;image&quot;] or one of them. For ImageOverlay, you can only fill in [&quot;image&quot;].</td>
     * </tr>
     * <tr>
     * <td>Generation.ReferenceMediaIds</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Can be filled for generation-only strategies. Up to 20 unique generation reference media IDs. Do not use the IDs from Input.ReferenceMedia.</td>
     * </tr>
     * </tbody></table>
     * <h4>GenerationBudget: Generation quota</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>MaxVideoSeconds</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The total number of seconds of video that can be generated. Must be non-negative. Default value: 0.</td>
     * </tr>
     * <tr>
     * <td>MaxImages</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The total number of images that can be generated. Must be non-negative. Default value: 0.</td>
     * </tr>
     * <tr>
     * <td>MaxAttemptsPerSlot</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of attempts per media slot. Valid values: 1 to 3. Default value: 2.</td>
     * </tr>
     * <tr>
     * <td>When using a generation strategy, set a positive quota for at least one allowed media type. When no generation strategy is used, the video and image quotas must be 0 or omitted. Generation quotas do not apply to repair rounds.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>For example, the following Config allows searching the input media when your own media is insufficient, and generates up to two images if footage is still lacking. If only original footage is allowed, omit this configuration.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;Shots&quot;: {
     *     &quot;MaterialPolicy&quot;: {
     *       &quot;AllowSupplement&quot;: true,
     *       &quot;AllowedSources&quot;: [
     *         &quot;provided&quot;,
     *         &quot;search&quot;,
     *         &quot;generate&quot;
     *       ]
     *     }
     *   },
     *   &quot;Supplement&quot;: {
     *     &quot;Visual&quot;: {
     *       &quot;Strategy&quot;: &quot;SearchThenGenerate&quot;,
     *       &quot;Search&quot;: {
     *         &quot;Sources&quot;: [
     *           &quot;InputMedia&quot;
     *         ]
     *       },
     *       &quot;Generation&quot;: {
     *         &quot;AllowedMediaTypes&quot;: [
     *           &quot;image&quot;
     *         ]
     *       }
     *     },
     *     &quot;GenerationBudget&quot;: {
     *       &quot;MaxImages&quot;: 2
     *     }
     *   }
     * }
     * </code></pre>
     * <h3>Config.Assemble: Editing and output</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>SelectionMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>QualityFirst prioritizes candidates with better quality (default). PreferDiversity prioritizes diversity.</td>
     * </tr>
     * <tr>
     * <td>DurationFit</td>
     * <td>String</td>
     * <td>No</td>
     * <td>GlobalSpeed assembles first and then adjusts the overall time (default). Speed allows clip speed changes to fit the duration. Constraints edits according to existing duration constraints. When using a fixed duration and preserving the original script, use the default value first.</td>
     * </tr>
     * <tr>
     * <td>RenderEnabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Default value: true, which renders the final video. Set to false to generate only the timeline. This field is placed in Assemble, while the subtitle switch is placed under Config.</td>
     * </tr>
     * <tr>
     * <td>QualityFailurePolicy</td>
     * <td>String</td>
     * <td>No</td>
     * <td>When quality does not meet the standards, DeliverPreview returns a preview if deliverable (default), and Fail marks the job as failed. Errors such as the inability to assemble a timeline may still cause failure.</td>
     * </tr>
     * <tr>
     * <td>PacingPolicy.Style</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The editing pacing. Natural (default) or Fast, which allows denser shot transitions.</td>
     * </tr>
     * <tr>
     * <td>KenBurnsEnabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to apply slow zoom or pan effects to static images.</td>
     * </tr>
     * <tr>
     * <td>BackgroundTemplate</td>
     * <td>String</td>
     * <td>No</td>
     * <td>wanjingyike-v1 is a built-in background. It only supports horizontal and vertical formats. It cannot be used together with the full-video background in the storyboard.</td>
     * </tr>
     * <tr>
     * <td>SourceFraming</td>
     * <td>Object[]</td>
     * <td>No</td>
     * <td>Specifies the framing range for original video intervals. Up to 100 items. Each item must fill in all fields listed below.</td>
     * </tr>
     * <tr>
     * <td>CreativeEditing</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Configures visual packaging such as titles and transitions, as well as sound effects.</td>
     * </tr>
     * <tr>
     * <td>BackgroundMusic</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Specifies or generates background music for the entire video. Do not set this repeatedly if the storyboard has already arranged background music.</td>
     * </tr>
     * <tr>
     * <td>SoundEffects</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Generates foley sounds for on-screen actions.</td>
     * </tr>
     * <tr>
     * <td>EditingKnowledge</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Retrieves editing methods based on specified conditions.</td>
     * </tr>
     * <tr>
     * <td><strong>Framing example</strong>: In SourceFraming, each item uses MediaId to specify the original video. Start and End are the start and end seconds of the source video, satisfying 0 ≤ Start &lt; End. Intervals for the same media cannot overlap. X and Y are the coordinates of the upper-left corner, ranging from 0 to 1. Width and Height are the width and height ratios, ranging from 0.01 to 1. The rectangle must not exceed the frame. The following object crops the middle 80% width from the 2nd to the 6th second.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{&quot;MediaId&quot;:&quot;4a5f****e297&quot;,&quot;Start&quot;:2,&quot;End&quot;:6,&quot;X&quot;:0.1,&quot;Y&quot;:0,&quot;Width&quot;:0.8,&quot;Height&quot;:1}
     * </code></pre>
     * <h4>CreativeEditing: Creative packaging</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Set to true to enable autonomous packaging. If this object is passed but Enabled is omitted in non-reference editing, the default is false. Reference editing enables this by default.</td>
     * </tr>
     * <tr>
     * <td>Brief</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Packaging requirements. Up to 2,000 characters. For example, &quot;Display a concise title only at the beginning&quot;.</td>
     * </tr>
     * <tr>
     * <td>AllowedEffects</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Allowed effect categories. No duplicates. Select from the list below when only some effects are needed.</td>
     * </tr>
     * <tr>
     * <td>RequiredEffects</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Required categories. Default is empty. Packaging must be enabled, and the selected items must be within the allowed range.</td>
     * </tr>
     * <tr>
     * <td>AllowVisualTransitions</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow visual transitions. Default is false for normal packaging. It must be enabled when Transition or GraphicTransition is required.</td>
     * </tr>
     * <tr>
     * <td>RequireApplied</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to require the actual application of effects. Default value: false. When enabled, packaging must be enabled and at least one category of effects must be allowed.</td>
     * </tr>
     * <tr>
     * <td>PreferredEffectIds</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Preferred effect IDs. Up to 20 unique valid catalog IDs.</td>
     * </tr>
     * <tr>
     * <td>Supported effect categories include Title, Motion, Music, SoundEffect, Transition, Sticker, TextMotion, Inset, GraphicTransition, Accent, Layout, LayerComposition, VFX, Filter, and Bubble.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>BackgroundMusic and SoundEffects: Background music and foley</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Mode</td>
     * <td>String</td>
     * <td>Required when this object is specified</td>
     * <td>Background music supports Reuse or Generate. Foley only supports Generate.</td>
     * </tr>
     * <tr>
     * <td>MediaId</td>
     * <td>String</td>
     * <td>Required when reusing music</td>
     * <td>The media ID of the music you have permission to use. When reusing, omit Model, Brief, and MaxGenerationJobs.</td>
     * </tr>
     * <tr>
     * <td>Model</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Used only for generation. Supports Wonder-Audio-1.5. If omitted, this model is used.</td>
     * </tr>
     * <tr>
     * <td>MaxGenerationJobs</td>
     * <td>Integer</td>
     * <td>Required for generation</td>
     * <td>The maximum number of jobs for each audio type. The minimum is Shots.ScriptCount, and the maximum is 10. RenderEnabled must be enabled during generation, and MediaId cannot be passed.</td>
     * </tr>
     * <tr>
     * <td>Required</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether this type of audio must be delivered. Default value: true for background music and false for foley.</td>
     * </tr>
     * <tr>
     * <td>Brief</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Can be filled only when generating background music. Up to 1,000 characters. Describes the style of the background music.</td>
     * </tr>
     * <tr>
     * <td>AllowLoop</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Can be filled only for background music. Specifies whether to allow looping. Default value: false.</td>
     * </tr>
     * <tr>
     * <td>DuckUnderSpeech</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Can be filled only for background music. Specifies whether to automatically lower the music volume during voiceovers. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>When autonomous packaging is enabled at the same time, the allowed effects must include the corresponding Music or SoundEffect. Use Required to control whether it is mandatory, and do not repeat the requirement in RequiredEffects.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>EditingKnowledge: Editing method retrieval</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to enable this feature. Default value: false.</td>
     * </tr>
     * <tr>
     * <td>Query</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The search query. Up to 2,000 characters.</td>
     * </tr>
     * <tr>
     * <td>MethodIds</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Limits the editing methods. Up to 20 unique method IDs.</td>
     * </tr>
     * <tr>
     * <td>Limit</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of returned items. Valid values: 1 to 10. Default value: 5.</td>
     * </tr>
     * </tbody></table>
     * <h3>Shared options for media supplementation and editing</h3>
     * <p>The following fields are filled into Config.Supplement or Config.Assemble respectively, and only take effect in the respective stage.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ValidationMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Deferred defers some checks (default). Strict performs strict validation.</td>
     * </tr>
     * <tr>
     * <td>ReviewMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Draft performs draft-level evaluation (default). Full performs full evaluation. It does not exempt media authorization and necessary format validation.</td>
     * </tr>
     * <tr>
     * <td>EditorialPreset</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Promo for the promotional preset. The storyboard also supports specifying it separately under Config.Shots.</td>
     * </tr>
     * </tbody></table>
     * <h3>Reference editing</h3>
     * <p>When you need to borrow the style of another video, specify the reference video in Input.ReferenceMedia. Do not use the reference video as production media, background, background music, or generation reference image. Keep creative packaging enabled, and do not enable AllowRewriteNarration.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ReferenceMedia.MediaId</td>
     * <td>String</td>
     * <td>Required when a reference video is provided</td>
     * <td>The ID of an independent reference video. It must be 1 to 128 characters in length and contain only letters, numbers, underscores, or hyphens. URLs are not supported.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia.StartTime</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The sampling start time in seconds. Must be non-negative. Default value: 0.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia.EndTime</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The sampling end time in seconds. Must be greater than StartTime.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia.Crop</td>
     * <td>Number[]</td>
     * <td>No</td>
     * <td>Fill in the relative frame ratios as [x,y,width,height]. Each value ranges from 0 to 1. Width and height must be greater than 0, and the area must not exceed the boundaries.</td>
     * </tr>
     * <tr>
     * <td>Config.ReferenceEditing is only available when a reference video is provided. When this object is omitted, the system adaptively references all dimensions.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Field</td>
     * <td>Type</td>
     * <td>Required</td>
     * <td>Purpose and usage</td>
     * </tr>
     * <tr>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * </tr>
     * <tr>
     * <td>Mode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Only Adaptive is supported for adaptive referencing.</td>
     * </tr>
     * <tr>
     * <td>PreserveNarration</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Preserves the original voiceover script. Only true is supported.</td>
     * </tr>
     * <tr>
     * <td>Dimensions</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Controls each dimension with a Boolean value. When the entire object is omitted, all dimensions are enabled. After filling it in, only dimensions explicitly set to true are enabled. At least 1 item must be selected.</td>
     * </tr>
     * <tr>
     * <td>Priority</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>The dimensions to prioritize. You can only fill in enabled names, and no duplicates are allowed.</td>
     * </tr>
     * <tr>
     * <td>Optional dimensions include Typography, VisualEffects, Transitions, Layout, ColorStyle, ShotRhythm, and CameraMotion.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>For example, to borrow only the pacing and transitions, add {&quot;ReferenceMedia&quot;:{&quot;MediaId&quot;:&quot;reference_video_ID&quot;}} to Input, and add the following fields to Config.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;ReferenceEditing&quot;: {
     *     &quot;Dimensions&quot;: {
     *       &quot;ShotRhythm&quot;: true,
     *       &quot;Transitions&quot;: true
     *     },
     *     &quot;Priority&quot;: [
     *       &quot;ShotRhythm&quot;
     *     ]
     *   }
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Submits an intelligent video montage job.</p>
     * 
     * @param request SubmitMontageJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitMontageJobResponse
     */
    public SubmitMontageJobResponse submitMontageJobWithOptions(SubmitMontageJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            query.put("Config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            query.put("Input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitMontageJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitMontageJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Submit a single request to generate storyboards, supplement media, and complete editing. The job runs asynchronously and generates a vertical video with voiceover and no automatic subtitles by default.
     * <strong>The IDs in the examples are masked.</strong> When making a call, replace values containing **** with actual IDs that you have permission to use. When using the default voice, omit VoiceId.
     * <strong>Quick configuration guide</strong></p>
     * <ul>
     * <li>To provide only media and requirements, fill in Input.Media and Input.Prompt, and set Config to {}.</li>
     * <li>To fix the voiceover script and duration, fill in Input.CreativeScript and Config.DurationTarget. For deduplication across multiple plans, refer to Config.Shots.</li>
     * <li>To select a voice or adjust the synthesis speed, refer to Config.Voiceover and Config.Supplement.Voiceover respectively.</li>
     * <li>To retrieve only the timeline, adjust the pacing, or add background music, refer to Config.Assemble. To borrow the style of a reference video, refer to the reference editing section at the end.</li>
     * </ul>
     * <h3>First invocation</h3>
     * <ol>
     * <li>Prepare 1 to 50 videos or images that you have permission to use. Replace the media IDs and URLs in the examples with your own values.</li>
     * <li>Paste the corresponding JSON into the <strong>Input</strong> and <strong>Config</strong> input boxes in the OpenAPI Explorer. You can leave ProjectId empty for the first creation. When using an SDK, convert each object into a sequence once and pass them to the string parameters with the same names.</li>
     * <li>After a successful commit, save the returned JobId and ProjectId. Use the JobId to invoke <a href="https://api.aliyun.com/api/Yike/2026-07-07/GetMontageJob">GetMontageJob</a>. Query the status every 5 to 10 seconds. Queued and Running indicate that the job is still being processed. When the status is Succeeded, parse the JSON array string in MontageJob.ResultUrls to obtain the final video. When the status is Failed, stop polling. For troubleshooting, keep the RequestId, JobId, and MontageJob.Stage.
     * <strong>Simplest request</strong>
     * Fill in the media and editing requirements in Input.</li>
     * </ol>
     * <pre><code class="language-json">{
     *   &quot;Media&quot;: [
     *     {
     *       &quot;MediaId&quot;: &quot;4a5f****e297&quot;
     *     }
     *   ],
     *   &quot;Prompt&quot;: &quot;Edit a hoodie showcase video, highlight fabric details, and add a Chinese voiceover.&quot;
     * }
     * </code></pre>
     * <p>Config is required. To use the default configurations, set it to {}.</p>
     * <h3>Example 1: Generate a 10-second vertical video with voiceover based on the original script</h3>
     * <p><strong>Input</strong>: The following example uses a mix of media IDs and video URLs. Place the original voiceover script in CreativeScript and the shot requirements in Prompt.</p>
     * <pre><code class="language-json">{
     *   &quot;Media&quot;: [
     *     {
     *       &quot;MediaId&quot;: &quot;4a5f****e297&quot;,
     *       &quot;Type&quot;: &quot;video&quot;,
     *       &quot;Description&quot;: &quot;Full-body shot of the hoodie&quot;
     *     },
     *     {
     *       &quot;MediaUrl&quot;: &quot;https://example-bucket.oss-cn-shanghai.aliyuncs.com/sleeve.mp4&quot;,
     *       &quot;Type&quot;: &quot;video&quot;,
     *       &quot;Description&quot;: &quot;Close-up of cuffs and fabric&quot;
     *     }
     *   ],
     *   &quot;Prompt&quot;: &quot;Edit according to the original voiceover script. First show the full-body effect, then cut to close-ups of the fabric and cuffs. Use only the provided footage.&quot;,
     *   &quot;CreativeScript&quot;: &quot;This hoodie has a loose fit, allowing you to raise your arms freely. The fabric is soft and skin-friendly, and the cuffs are gently gathered, making it simple and comfortable for daily wear.&quot;
     * }
     * </code></pre>
     * <p><strong>Config</strong>: Outputs a 1080 × 1920 video at 30 frames per second. Disabling automatic subtitles preserves the existing text in the original media.</p>
     * <pre><code class="language-json">{
     *   &quot;DurationTarget&quot;: 10,
     *   &quot;AspectRatio&quot;: &quot;9:16&quot;,
     *   &quot;Voiceover&quot;: {
     *     &quot;VoiceId&quot;: &quot;long****yue&quot;
     *   },
     *   &quot;SubtitleEnabled&quot;: false,
     *   &quot;OutputMediaConfig&quot;: {
     *     &quot;Width&quot;: 1080,
     *     &quot;Height&quot;: 1920,
     *     &quot;Fps&quot;: 30
     *   }
     * }
     * </code></pre>
     * <h3>Example 2: Preserve the original audio and retrieve only the editing timeline</h3>
     * <p>Provide videos with audio in Input.Media, set Input.Prompt to &quot;Preserve the original on-site audio and edit the complete operation process&quot;, and omit CreativeScript. Fill the following object into Config. After the job succeeds, parse MontageJob.Timelines. You do not need to wait for the final video URL.</p>
     * <pre><code class="language-json">{
     *   &quot;Voiceover&quot;: {
     *     &quot;Enabled&quot;: false
     *   },
     *   &quot;PreserveOriginalAudio&quot;: true,
     *   &quot;Assemble&quot;: {
     *     &quot;RenderEnabled&quot;: false
     *   }
     * }
     * </code></pre>
     * <h3>Request parameter quick reference</h3>
     * <p>The following tables list subfields by object. A dot indicates a nested level. For example, Voiceover.Enabled is written as {&quot;Voiceover&quot;:{&quot;Enabled&quot;:false}}. Field names and enum values are case-sensitive. Omit optional fields that are not used, and do not pass null. Write Boolean values as true or false, and do not enclose numbers in quotes.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and method</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Input</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>The JSON string for media and creation requirements. It must include Media and Prompt.</td>
     * </tr>
     * <tr>
     * <td>Config</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>The JSON string for editing configuration. Set it to {} for the default configurations. Do not leave it empty.</td>
     * </tr>
     * <tr>
     * <td>ProjectId</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The ID of an existing editing project. It must be 1 to 64 characters in length. If omitted, automatic creation is performed. Use JobId to query the node.</td>
     * </tr>
     * </tbody></table>
     * <h3>Input: Media and creation requirements</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Media</td>
     * <td>Object[]</td>
     * <td>Yes</td>
     * <td>1 to 50 videos or images. You can use a mix of both. Do not pass the same media repeatedly.</td>
     * </tr>
     * <tr>
     * <td>Media[].MediaId</td>
     * <td>String</td>
     * <td>Mutually exclusive with MediaUrl</td>
     * <td>The registered media ID that you have permission to use. It must be 1 to 128 characters in length.</td>
     * </tr>
     * <tr>
     * <td>Media[].MediaUrl</td>
     * <td>String</td>
     * <td>Mutually exclusive with MediaId</td>
     * <td>A readable HTTP or HTTPS direct link to the media. It can be up to 4,096 characters in length. MediaURL is also supported, but the two spellings cannot be used at the same time. HTTPS is recommended. The service imports the media before editing.</td>
     * </tr>
     * <tr>
     * <td>Media[].Type</td>
     * <td>String</td>
     * <td>Required when MediaUrl is passed</td>
     * <td>Set to video for videos and image for images. It can be omitted when MediaId is used.</td>
     * </tr>
     * <tr>
     * <td>Media[].Description</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Describes the footage. It can be up to 2,000 characters in length. For example, &quot;Model raises arm, close-up of cuffs&quot;.</td>
     * </tr>
     * <tr>
     * <td>Prompt</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>1 to 20,000 characters. Specifies the purpose, shot sequence, and pacing. The storyboard, media supplementation, and editing stages all receive this requirement.</td>
     * </tr>
     * <tr>
     * <td>CreativeScript</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Specifies the original voiceover script. It must be 1 to 20,000 characters in length. If omitted, the voiceover can be planned based on the Prompt. When a script is provided, Prompt is still required, and ScriptCount can only be 1.</td>
     * </tr>
     * <tr>
     * <td>StructureDescription</td>
     * <td>String</td>
     * <td>No</td>
     * <td>1 to 20,000 characters. For example, &quot;First demonstrate the pain point, then show the operation, and finally summarize the effect&quot;.</td>
     * </tr>
     * <tr>
     * <td>Products</td>
     * <td>Object[]</td>
     * <td>No</td>
     * <td>Product information. Up to 1 item. For example, [{&quot;Title&quot;:&quot;Hooded sweatshirt&quot;,&quot;SellingPoints&quot;:[&quot;Soft&quot;,&quot;Loose fit&quot;]}].</td>
     * </tr>
     * <tr>
     * <td>Products[].Title</td>
     * <td>String</td>
     * <td>Required when product is provided</td>
     * <td>The product name. It must be 1 to 100 characters in length.</td>
     * </tr>
     * <tr>
     * <td>Products[].SellingPoints</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>A list of selling points. Up to 20 items, each 1 to 200 characters in length.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>The reference video and sampling range. For details, see the &quot;Reference editing&quot; section below.</td>
     * </tr>
     * <tr>
     * <td><strong>When using media URLs</strong>, make sure that the URL import capability is enabled in the current region. Use direct links that include the domain name and file path, without ports, fragment identifiers, or encoded path separators. Private media must have read permissions, and temporary URLs must remain valid during the import period. Use registered MediaIds whenever possible.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Config: Duration, audio, and output specifications</h3>
     * <p>Default values are used when the fields in the following table are not specified. Advanced configurations for storyboards, media supplementation, and editing are placed in the Shots, Supplement, and Assemble objects respectively.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>DurationTarget</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The target duration in seconds. Valid values: 1.5 to 600. Decimals are supported. When set, the system plans for a fixed duration by default. If omitted, the duration is planned based on the Prompt and media.</td>
     * </tr>
     * <tr>
     * <td>AspectRatio</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The aspect ratio of the final video. Valid values: 9:16 for vertical (default), 16:9 for horizontal, and 1:1 for square.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to arrange a voiceover. Default value: true. Set to false if no voiceover is needed, and omit VoiceId at the same time.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.VoiceId</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The ID of an available voice. It must be 1 to 160 characters in length. During automatic voiceover, if no voice, model, or intelligent voice selection is specified, the system uses the default voice.</td>
     * </tr>
     * <tr>
     * <td>SubtitleEnabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to add voiceover subtitles. Default value: false. Set to true if subtitles are needed.</td>
     * </tr>
     * <tr>
     * <td>PreserveOriginalAudio</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to preserve the original audio of the media. Default value: false. When using only the original audio, disable Voiceover.Enabled at the same time.</td>
     * </tr>
     * <tr>
     * <td>OutputMediaConfig.Width</td>
     * <td>Integer</td>
     * <td>Required when Height is specified</td>
     * <td>The output width in pixels. It must be an even number from 2 to 4,096.</td>
     * </tr>
     * <tr>
     * <td>OutputMediaConfig.Height</td>
     * <td>Integer</td>
     * <td>Required when Width is specified</td>
     * <td>The output height in pixels. It must be an even number from 2 to 4,096. The aspect ratio must match AspectRatio.</td>
     * </tr>
     * <tr>
     * <td>OutputMediaConfig.Fps</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The frames per second. Valid values: 1 to 60. Default value: 30.</td>
     * </tr>
     * <tr>
     * <td>When width and height are not specified, the resolution is 720 × 1280 for vertical, 1280 × 720 for horizontal, and 720 × 720 for square.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Config.AutoRepair: Automatic repair</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to attempt to repair recoverable issues. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>MaxRounds</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of repair rounds. Valid values: 0 to 5. Default value: 2.</td>
     * </tr>
     * <tr>
     * <td>AllowReplaceVisual</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow reselecting footage. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>AllowRewriteNarration</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow rewriting the voiceover. Default value: false. Keep it disabled when the original script must be preserved.</td>
     * </tr>
     * <tr>
     * <td>AllowRegenerateVoiceover</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow regenerating the voiceover. Default value: false. When explicitly specifying a synthesis model and enabling regeneration, you must specify a matching VoiceId.</td>
     * </tr>
     * <tr>
     * <td><strong>When specifying both duration and original script</strong>, keep the default repair strategy and provide more available shots than the target duration requires. The job may still fail if the voiceover is too long, the footage is insufficient, or the speed adjustment exceeds the allowed range.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Config.Shots: Storyboard planning</h3>
     * <p>You can omit the entire Shots object when you only need to specify the duration, aspect ratio, and voice. The availability of the following advanced configurations depends on the current region and enabled capabilities.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ScriptCount</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of storyboard plans to generate. Valid values: 1 to 10. Default value: 1. It can only be 1 when CreativeScript is provided.</td>
     * </tr>
     * <tr>
     * <td>OutputLanguage</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The output language. Valid values: zh for Chinese (default) and en for English.</td>
     * </tr>
     * <tr>
     * <td>Industry</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The industry name. Default value: &quot;General&quot;. For example, &quot;Apparel&quot;.</td>
     * </tr>
     * <tr>
     * <td>CustomPrompt</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Supplementary requirements used only for the storyboard. It must be 1 to 20,000 characters in length. Place full-process requirements in Input.Prompt.</td>
     * </tr>
     * <tr>
     * <td>Structure</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Lists content segments in order. At least 1 item is required, and no duplicates are allowed. For example, [&quot;Show finished product&quot;,&quot;Operation process&quot;,&quot;Effect comparison&quot;].</td>
     * </tr>
     * <tr>
     * <td>DurationPolicy.Mode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>fixed sets a fixed target. Do not fill in Min or Max. flexible allows adjustment within a range. Fill in DurationTarget at the same time.</td>
     * </tr>
     * <tr>
     * <td>DurationPolicy.Min</td>
     * <td>Number</td>
     * <td>Required when flexible is used</td>
     * <td>The minimum duration in seconds. When setting a range, ensure 1.5 ≤ Min ≤ DurationTarget ≤ Max ≤ 600.</td>
     * </tr>
     * <tr>
     * <td>DurationPolicy.Max</td>
     * <td>Number</td>
     * <td>Required when flexible is used</td>
     * <td>The maximum duration in seconds. For example, if the target is 30 seconds, allow 28 to 32 seconds.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.Speed</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The estimated voiceover speed for the storyboard. Valid values: Slow, Normal (default), and Fast.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.SpeechRate</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The estimated speech rate multiplier. Valid values: 0.5 to 2. It takes precedence over Speed. To adjust the actual synthesis speed, use Supplement.Voiceover.Speed.</td>
     * </tr>
     * <tr>
     * <td>PlanningStrategy</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Valid values: auto (default), material_first, creative_first, and hybrid.</td>
     * </tr>
     * <tr>
     * <td>CreativeFreedom</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The degree of creative freedom. Valid values: conservative, balanced (default), and exploratory.</td>
     * </tr>
     * <tr>
     * <td>MaterialPolicy.AllowSupplement</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow the storyboard to request additional footage. Default value: false. Voiceovers can still be generated when this is disabled.</td>
     * </tr>
     * <tr>
     * <td>MaterialPolicy.AllowedSources</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Must include provided for your own media. You can add search for retrieval and generate for generation. By default, only your own media is used. When supplementation is enabled, retrieval is allowed by default. You must also configure the corresponding Supplement strategy.</td>
     * </tr>
     * <tr>
     * <td>Background.MediaId</td>
     * <td>String</td>
     * <td>Required when Background is set</td>
     * <td>The media ID of the full-video background image. It cannot be used together with Assemble.BackgroundTemplate.</td>
     * </tr>
     * <tr>
     * <td>Background.Scope</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The scope of the background application. Only FullTimeline is supported.</td>
     * </tr>
     * <tr>
     * <td>Background.FitMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Valid values: Contain to display fully (default) and Cover to fill and crop.</td>
     * </tr>
     * <tr>
     * <td>EditorialPreset</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Set to Promo to use the promotional preset. If omitted, no preset is specified. EditorialPreset is set separately for each stage.</td>
     * </tr>
     * <tr>
     * <td><strong>Deduplication rules for batch generation</strong> are placed in Config.Shots.DiversityPolicy. It measures the overlap within the same job based on the time intervals of the source media.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Field</td>
     * <td>Type</td>
     * <td>Required</td>
     * <td>Purpose and usage</td>
     * </tr>
     * <tr>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * </tr>
     * <tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to enable deduplication. Default value: false.</td>
     * </tr>
     * <tr>
     * <td>Scope</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The effective scope. Only job is supported.</td>
     * </tr>
     * <tr>
     * <td>MaxPairwiseOverlapRatio</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The maximum allowed overlap ratio between any two plans. Valid values: 0 to 1. Default value: 0.2.</td>
     * </tr>
     * <tr>
     * <td>MaxSourceIntervalUses</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of times the same source interval can be used. Valid values: 1 to 10. Default value: 2.</td>
     * </tr>
     * <tr>
     * <td>ExemptRequiredSegments</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to exempt required segments. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>OnInsufficient</td>
     * <td>String</td>
     * <td>No</td>
     * <td>When media is insufficient, partial_failure allows some plans to fail (default), and best_effort tries to minimize overlap.</td>
     * </tr>
     * <tr>
     * <td><strong>Candidate shot evaluation</strong> is placed in Config.Shots.EditorialPolicy. All quantities and durations are integers.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Field</td>
     * <td>Type</td>
     * <td>Required</td>
     * <td>Purpose and usage</td>
     * </tr>
     * <tr>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * </tr>
     * <tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to evaluate the editing suitability of candidate clips. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>MaxCandidates</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of candidates to evaluate. Valid values: 1 to 32. Default value: 12.</td>
     * </tr>
     * <tr>
     * <td>InitialCandidates</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of candidates to evaluate in the first round. Valid values: 1 to 16. Default value: 6. It cannot exceed MaxCandidates.</td>
     * </tr>
     * <tr>
     * <td>MaxReviewSeconds</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum total duration of media to evaluate. Valid values: 1 to 600 seconds. Default value: 180.</td>
     * </tr>
     * <tr>
     * <td>MaxClipSeconds</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum evaluation duration for a single candidate. Valid values: 1 to 60 seconds. Default value: 30.</td>
     * </tr>
     * <tr>
     * <td>SamplingFps</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of frames extracted per second during evaluation. Valid values: 2 to 10. Default value: 4.</td>
     * </tr>
     * </tbody></table>
     * <h3>Config.Supplement: Media supplementation and synthesized voiceover</h3>
     * <p>By default, the system retrieves footage from the input media, reuses existing image overlays and music, and does not automatically generate new videos or images. To use a specified voice for the voiceover, simply fill in Config.Voiceover.VoiceId.</p>
     * <h4>Voiceover: Actual voiceover</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Mode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Auto synthesizes on demand (default). ReuseOnly only reuses existing voiceovers. When reusing, pass only Mode and omit Config.Voiceover.VoiceId. You can omit the entire Supplement.Voiceover when voiceover is disabled.</td>
     * </tr>
     * <tr>
     * <td>Preset</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Adaptive automatically selects a voiceover scheme. It is only used for Auto. You cannot specify VoiceId, Model, Speed, Volume, or SampleRate at the same time.</td>
     * </tr>
     * <tr>
     * <td>Model</td>
     * <td>String</td>
     * <td>Required when manually adjusting synthesis parameters</td>
     * <td>Select Wonder-TTS-2.0 or Wonder-TTS-3.0. It is only used for Auto. If a voice is specified, it must match the model.</td>
     * </tr>
     * <tr>
     * <td>Speed</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The synthesis speed multiplier. Valid values: 0.5 to 2. Default value: 1 when a model is specified. A value greater than 1 speeds up the voiceover.</td>
     * </tr>
     * <tr>
     * <td>Volume</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The synthesis volume multiplier. Valid values: 0.5 to 2. Default value: 1 when a model is specified.</td>
     * </tr>
     * <tr>
     * <td>SampleRate</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The sampling rate in Hz. Valid values: 8000, 16000, 22050, 24000, 32000, 44100, or 48000. Default value: 24000 when a model is specified.</td>
     * </tr>
     * <tr>
     * <td>For example, the following Config estimates the voiceover duration at a 1.1× speech rate and synthesizes the voiceover. The first parameter is used for shot selection, and the second parameter affects the synthesized audio. The final video will also be adapted to the duration according to DurationFit.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;Shots&quot;: {
     *     &quot;Voiceover&quot;: {
     *       &quot;SpeechRate&quot;: 1.1
     *     }
     *   },
     *   &quot;Supplement&quot;: {
     *     &quot;Voiceover&quot;: {
     *       &quot;Mode&quot;: &quot;Auto&quot;,
     *       &quot;Model&quot;: &quot;Wonder-TTS-3.0&quot;,
     *       &quot;Speed&quot;: 1.1
     *     }
     *   }
     * }
     * </code></pre>
     * <h4>Visual, ImageOverlay, and Music: Media supplementation strategies</h4>
     * <p>Visual controls the main footage. The default is SearchOnly, with 3 candidates. ImageOverlay controls image overlays, and Music controls the background music in the storyboard. The default for both is ReuseOnly, with 1 candidate. The fields in the following table are written into the corresponding objects, such as Config.Supplement.Visual.Strategy.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Strategy</td>
     * <td>String</td>
     * <td>No</td>
     * <td>ReuseOnly reuses only, SearchOnly searches only, SearchThenGenerate searches first and then generates, and GenerateOnly generates only. Music only supports the first two.</td>
     * </tr>
     * <tr>
     * <td>CandidateCount</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of candidates. Valid values: 1 to 10.</td>
     * </tr>
     * <tr>
     * <td>Search.Sources</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Can be filled for search-only strategies. InputMedia uses input media (default), and SearchLibrary uses the media library. Both can be specified at the same time, but no duplicates are allowed.</td>
     * </tr>
     * <tr>
     * <td>Search.SearchLibraryIds</td>
     * <td>String[]</td>
     * <td>Required when SearchLibrary is selected</td>
     * <td>1 to 20 media library IDs that you have permission to search. No duplicates are allowed. Omit if no media library is selected.</td>
     * </tr>
     * <tr>
     * <td>Generation.AllowedMediaTypes</td>
     * <td>String[]</td>
     * <td>Required for generation strategies</td>
     * <td>Specifies the types that can be generated. For Visual, you can fill in [&quot;video&quot;,&quot;image&quot;] or one of them. For ImageOverlay, you can only fill in [&quot;image&quot;].</td>
     * </tr>
     * <tr>
     * <td>Generation.ReferenceMediaIds</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Can be filled for generation-only strategies. Up to 20 unique generation reference media IDs. Do not use the IDs from Input.ReferenceMedia.</td>
     * </tr>
     * </tbody></table>
     * <h4>GenerationBudget: Generation quota</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>MaxVideoSeconds</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The total number of seconds of video that can be generated. Must be non-negative. Default value: 0.</td>
     * </tr>
     * <tr>
     * <td>MaxImages</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The total number of images that can be generated. Must be non-negative. Default value: 0.</td>
     * </tr>
     * <tr>
     * <td>MaxAttemptsPerSlot</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of attempts per media slot. Valid values: 1 to 3. Default value: 2.</td>
     * </tr>
     * <tr>
     * <td>When using a generation strategy, set a positive quota for at least one allowed media type. When no generation strategy is used, the video and image quotas must be 0 or omitted. Generation quotas do not apply to repair rounds.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>For example, the following Config allows searching the input media when your own media is insufficient, and generates up to two images if footage is still lacking. If only original footage is allowed, omit this configuration.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;Shots&quot;: {
     *     &quot;MaterialPolicy&quot;: {
     *       &quot;AllowSupplement&quot;: true,
     *       &quot;AllowedSources&quot;: [
     *         &quot;provided&quot;,
     *         &quot;search&quot;,
     *         &quot;generate&quot;
     *       ]
     *     }
     *   },
     *   &quot;Supplement&quot;: {
     *     &quot;Visual&quot;: {
     *       &quot;Strategy&quot;: &quot;SearchThenGenerate&quot;,
     *       &quot;Search&quot;: {
     *         &quot;Sources&quot;: [
     *           &quot;InputMedia&quot;
     *         ]
     *       },
     *       &quot;Generation&quot;: {
     *         &quot;AllowedMediaTypes&quot;: [
     *           &quot;image&quot;
     *         ]
     *       }
     *     },
     *     &quot;GenerationBudget&quot;: {
     *       &quot;MaxImages&quot;: 2
     *     }
     *   }
     * }
     * </code></pre>
     * <h3>Config.Assemble: Editing and output</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>SelectionMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>QualityFirst prioritizes candidates with better quality (default). PreferDiversity prioritizes diversity.</td>
     * </tr>
     * <tr>
     * <td>DurationFit</td>
     * <td>String</td>
     * <td>No</td>
     * <td>GlobalSpeed assembles first and then adjusts the overall time (default). Speed allows clip speed changes to fit the duration. Constraints edits according to existing duration constraints. When using a fixed duration and preserving the original script, use the default value first.</td>
     * </tr>
     * <tr>
     * <td>RenderEnabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Default value: true, which renders the final video. Set to false to generate only the timeline. This field is placed in Assemble, while the subtitle switch is placed under Config.</td>
     * </tr>
     * <tr>
     * <td>QualityFailurePolicy</td>
     * <td>String</td>
     * <td>No</td>
     * <td>When quality does not meet the standards, DeliverPreview returns a preview if deliverable (default), and Fail marks the job as failed. Errors such as the inability to assemble a timeline may still cause failure.</td>
     * </tr>
     * <tr>
     * <td>PacingPolicy.Style</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The editing pacing. Natural (default) or Fast, which allows denser shot transitions.</td>
     * </tr>
     * <tr>
     * <td>KenBurnsEnabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to apply slow zoom or pan effects to static images.</td>
     * </tr>
     * <tr>
     * <td>BackgroundTemplate</td>
     * <td>String</td>
     * <td>No</td>
     * <td>wanjingyike-v1 is a built-in background. It only supports horizontal and vertical formats. It cannot be used together with the full-video background in the storyboard.</td>
     * </tr>
     * <tr>
     * <td>SourceFraming</td>
     * <td>Object[]</td>
     * <td>No</td>
     * <td>Specifies the framing range for original video intervals. Up to 100 items. Each item must fill in all fields listed below.</td>
     * </tr>
     * <tr>
     * <td>CreativeEditing</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Configures visual packaging such as titles and transitions, as well as sound effects.</td>
     * </tr>
     * <tr>
     * <td>BackgroundMusic</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Specifies or generates background music for the entire video. Do not set this repeatedly if the storyboard has already arranged background music.</td>
     * </tr>
     * <tr>
     * <td>SoundEffects</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Generates foley sounds for on-screen actions.</td>
     * </tr>
     * <tr>
     * <td>EditingKnowledge</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Retrieves editing methods based on specified conditions.</td>
     * </tr>
     * <tr>
     * <td><strong>Framing example</strong>: In SourceFraming, each item uses MediaId to specify the original video. Start and End are the start and end seconds of the source video, satisfying 0 ≤ Start &lt; End. Intervals for the same media cannot overlap. X and Y are the coordinates of the upper-left corner, ranging from 0 to 1. Width and Height are the width and height ratios, ranging from 0.01 to 1. The rectangle must not exceed the frame. The following object crops the middle 80% width from the 2nd to the 6th second.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{&quot;MediaId&quot;:&quot;4a5f****e297&quot;,&quot;Start&quot;:2,&quot;End&quot;:6,&quot;X&quot;:0.1,&quot;Y&quot;:0,&quot;Width&quot;:0.8,&quot;Height&quot;:1}
     * </code></pre>
     * <h4>CreativeEditing: Creative packaging</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Set to true to enable autonomous packaging. If this object is passed but Enabled is omitted in non-reference editing, the default is false. Reference editing enables this by default.</td>
     * </tr>
     * <tr>
     * <td>Brief</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Packaging requirements. Up to 2,000 characters. For example, &quot;Display a concise title only at the beginning&quot;.</td>
     * </tr>
     * <tr>
     * <td>AllowedEffects</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Allowed effect categories. No duplicates. Select from the list below when only some effects are needed.</td>
     * </tr>
     * <tr>
     * <td>RequiredEffects</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Required categories. Default is empty. Packaging must be enabled, and the selected items must be within the allowed range.</td>
     * </tr>
     * <tr>
     * <td>AllowVisualTransitions</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow visual transitions. Default is false for normal packaging. It must be enabled when Transition or GraphicTransition is required.</td>
     * </tr>
     * <tr>
     * <td>RequireApplied</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to require the actual application of effects. Default value: false. When enabled, packaging must be enabled and at least one category of effects must be allowed.</td>
     * </tr>
     * <tr>
     * <td>PreferredEffectIds</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Preferred effect IDs. Up to 20 unique valid catalog IDs.</td>
     * </tr>
     * <tr>
     * <td>Supported effect categories include Title, Motion, Music, SoundEffect, Transition, Sticker, TextMotion, Inset, GraphicTransition, Accent, Layout, LayerComposition, VFX, Filter, and Bubble.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>BackgroundMusic and SoundEffects: Background music and foley</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Mode</td>
     * <td>String</td>
     * <td>Required when this object is specified</td>
     * <td>Background music supports Reuse or Generate. Foley only supports Generate.</td>
     * </tr>
     * <tr>
     * <td>MediaId</td>
     * <td>String</td>
     * <td>Required when reusing music</td>
     * <td>The media ID of the music you have permission to use. When reusing, omit Model, Brief, and MaxGenerationJobs.</td>
     * </tr>
     * <tr>
     * <td>Model</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Used only for generation. Supports Wonder-Audio-1.5. If omitted, this model is used.</td>
     * </tr>
     * <tr>
     * <td>MaxGenerationJobs</td>
     * <td>Integer</td>
     * <td>Required for generation</td>
     * <td>The maximum number of jobs for each audio type. The minimum is Shots.ScriptCount, and the maximum is 10. RenderEnabled must be enabled during generation, and MediaId cannot be passed.</td>
     * </tr>
     * <tr>
     * <td>Required</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether this type of audio must be delivered. Default value: true for background music and false for foley.</td>
     * </tr>
     * <tr>
     * <td>Brief</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Can be filled only when generating background music. Up to 1,000 characters. Describes the style of the background music.</td>
     * </tr>
     * <tr>
     * <td>AllowLoop</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Can be filled only for background music. Specifies whether to allow looping. Default value: false.</td>
     * </tr>
     * <tr>
     * <td>DuckUnderSpeech</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Can be filled only for background music. Specifies whether to automatically lower the music volume during voiceovers. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>When autonomous packaging is enabled at the same time, the allowed effects must include the corresponding Music or SoundEffect. Use Required to control whether it is mandatory, and do not repeat the requirement in RequiredEffects.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>EditingKnowledge: Editing method retrieval</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to enable this feature. Default value: false.</td>
     * </tr>
     * <tr>
     * <td>Query</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The search query. Up to 2,000 characters.</td>
     * </tr>
     * <tr>
     * <td>MethodIds</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Limits the editing methods. Up to 20 unique method IDs.</td>
     * </tr>
     * <tr>
     * <td>Limit</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of returned items. Valid values: 1 to 10. Default value: 5.</td>
     * </tr>
     * </tbody></table>
     * <h3>Shared options for media supplementation and editing</h3>
     * <p>The following fields are filled into Config.Supplement or Config.Assemble respectively, and only take effect in the respective stage.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ValidationMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Deferred defers some checks (default). Strict performs strict validation.</td>
     * </tr>
     * <tr>
     * <td>ReviewMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Draft performs draft-level evaluation (default). Full performs full evaluation. It does not exempt media authorization and necessary format validation.</td>
     * </tr>
     * <tr>
     * <td>EditorialPreset</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Promo for the promotional preset. The storyboard also supports specifying it separately under Config.Shots.</td>
     * </tr>
     * </tbody></table>
     * <h3>Reference editing</h3>
     * <p>When you need to borrow the style of another video, specify the reference video in Input.ReferenceMedia. Do not use the reference video as production media, background, background music, or generation reference image. Keep creative packaging enabled, and do not enable AllowRewriteNarration.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ReferenceMedia.MediaId</td>
     * <td>String</td>
     * <td>Required when a reference video is provided</td>
     * <td>The ID of an independent reference video. It must be 1 to 128 characters in length and contain only letters, numbers, underscores, or hyphens. URLs are not supported.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia.StartTime</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The sampling start time in seconds. Must be non-negative. Default value: 0.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia.EndTime</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The sampling end time in seconds. Must be greater than StartTime.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia.Crop</td>
     * <td>Number[]</td>
     * <td>No</td>
     * <td>Fill in the relative frame ratios as [x,y,width,height]. Each value ranges from 0 to 1. Width and height must be greater than 0, and the area must not exceed the boundaries.</td>
     * </tr>
     * <tr>
     * <td>Config.ReferenceEditing is only available when a reference video is provided. When this object is omitted, the system adaptively references all dimensions.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Field</td>
     * <td>Type</td>
     * <td>Required</td>
     * <td>Purpose and usage</td>
     * </tr>
     * <tr>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * </tr>
     * <tr>
     * <td>Mode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Only Adaptive is supported for adaptive referencing.</td>
     * </tr>
     * <tr>
     * <td>PreserveNarration</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Preserves the original voiceover script. Only true is supported.</td>
     * </tr>
     * <tr>
     * <td>Dimensions</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Controls each dimension with a Boolean value. When the entire object is omitted, all dimensions are enabled. After filling it in, only dimensions explicitly set to true are enabled. At least 1 item must be selected.</td>
     * </tr>
     * <tr>
     * <td>Priority</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>The dimensions to prioritize. You can only fill in enabled names, and no duplicates are allowed.</td>
     * </tr>
     * <tr>
     * <td>Optional dimensions include Typography, VisualEffects, Transitions, Layout, ColorStyle, ShotRhythm, and CameraMotion.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>For example, to borrow only the pacing and transitions, add {&quot;ReferenceMedia&quot;:{&quot;MediaId&quot;:&quot;reference_video_ID&quot;}} to Input, and add the following fields to Config.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;ReferenceEditing&quot;: {
     *     &quot;Dimensions&quot;: {
     *       &quot;ShotRhythm&quot;: true,
     *       &quot;Transitions&quot;: true
     *     },
     *     &quot;Priority&quot;: [
     *       &quot;ShotRhythm&quot;
     *     ]
     *   }
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Submits an intelligent video montage job.</p>
     * 
     * @param request SubmitMontageJobRequest
     * @return SubmitMontageJobResponse
     */
    public SubmitMontageJobResponse submitMontageJob(SubmitMontageJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitMontageJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a final video composition task.</p>
     * 
     * @param request SubmitStoryboardComposeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitStoryboardComposeResponse
     */
    public SubmitStoryboardComposeResponse submitStoryboardComposeWithOptions(SubmitStoryboardComposeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.composeParams)) {
            query.put("ComposeParams", request.composeParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyboardId)) {
            query.put("StoryboardId", request.storyboardId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitStoryboardCompose"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitStoryboardComposeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a final video composition task.</p>
     * 
     * @param request SubmitStoryboardComposeRequest
     * @return SubmitStoryboardComposeResponse
     */
    public SubmitStoryboardComposeResponse submitStoryboardCompose(SubmitStoryboardComposeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitStoryboardComposeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits materials for batch generation.</p>
     * 
     * @param request SubmitStoryboardMaterialGenerateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitStoryboardMaterialGenerateResponse
     */
    public SubmitStoryboardMaterialGenerateResponse submitStoryboardMaterialGenerateWithOptions(SubmitStoryboardMaterialGenerateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.generateType)) {
            query.put("GenerateType", request.generateType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.materialIds)) {
            query.put("MaterialIds", request.materialIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyboardId)) {
            query.put("StoryboardId", request.storyboardId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitStoryboardMaterialGenerate"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitStoryboardMaterialGenerateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits materials for batch generation.</p>
     * 
     * @param request SubmitStoryboardMaterialGenerateRequest
     * @return SubmitStoryboardMaterialGenerateResponse
     */
    public SubmitStoryboardMaterialGenerateResponse submitStoryboardMaterialGenerate(SubmitStoryboardMaterialGenerateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitStoryboardMaterialGenerateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a storyboard shot script generation task.</p>
     * 
     * @param request SubmitStoryboardScriptGenerateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitStoryboardScriptGenerateResponse
     */
    public SubmitStoryboardScriptGenerateResponse submitStoryboardScriptGenerateWithOptions(SubmitStoryboardScriptGenerateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.avatarPortrait)) {
            query.put("AvatarPortrait", request.avatarPortrait);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.durationTargetSeconds)) {
            query.put("DurationTargetSeconds", request.durationTargetSeconds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAvatar)) {
            query.put("EnableAvatar", request.enableAvatar);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.overwriteShots)) {
            query.put("OverwriteShots", request.overwriteShots);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scriptParams)) {
            query.put("ScriptParams", request.scriptParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scriptType)) {
            query.put("ScriptType", request.scriptType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyboardId)) {
            query.put("StoryboardId", request.storyboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.textContent)) {
            query.put("TextContent", request.textContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.textType)) {
            query.put("TextType", request.textType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userMaterials)) {
            query.put("UserMaterials", request.userMaterials);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitStoryboardScriptGenerate"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitStoryboardScriptGenerateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a storyboard shot script generation task.</p>
     * 
     * @param request SubmitStoryboardScriptGenerateRequest
     * @return SubmitStoryboardScriptGenerateResponse
     */
    public SubmitStoryboardScriptGenerateResponse submitStoryboardScriptGenerate(SubmitStoryboardScriptGenerateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitStoryboardScriptGenerateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits batch shot generation.</p>
     * 
     * @param request SubmitStoryboardShotGenerateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitStoryboardShotGenerateResponse
     */
    public SubmitStoryboardShotGenerateResponse submitStoryboardShotGenerateWithOptions(SubmitStoryboardShotGenerateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mode)) {
            query.put("Mode", request.mode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.params)) {
            query.put("Params", request.params);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shotIds)) {
            query.put("ShotIds", request.shotIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyboardId)) {
            query.put("StoryboardId", request.storyboardId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitStoryboardShotGenerate"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitStoryboardShotGenerateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits batch shot generation.</p>
     * 
     * @param request SubmitStoryboardShotGenerateRequest
     * @return SubmitStoryboardShotGenerateResponse
     */
    public SubmitStoryboardShotGenerateResponse submitStoryboardShotGenerate(SubmitStoryboardShotGenerateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitStoryboardShotGenerateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs an asynchronous commit for a video character replacement node. First, call PrecheckVideoCharacterReplaceJob with the same AppId and AppParams to check the input materials.
     * A returned JobId only indicates that the node has been submitted, not that it has been completed. Use GetVideoCharacterReplaceJob or BatchGetVideoCharacterReplaceJobs to query the status and output results. ProjectId is used to specify a project, and FolderId is used to specify a file folder.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits a video character replacement job.</p>
     * 
     * @param request SubmitVideoCharacterReplaceJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitVideoCharacterReplaceJobResponse
     */
    public SubmitVideoCharacterReplaceJobResponse submitVideoCharacterReplaceJobWithOptions(SubmitVideoCharacterReplaceJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appId)) {
            body.put("AppId", request.appId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appParams)) {
            body.put("AppParams", request.appParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.folderId)) {
            body.put("FolderId", request.folderId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            body.put("ProjectId", request.projectId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitVideoCharacterReplaceJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitVideoCharacterReplaceJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs an asynchronous commit for a video character replacement node. First, call PrecheckVideoCharacterReplaceJob with the same AppId and AppParams to check the input materials.
     * A returned JobId only indicates that the node has been submitted, not that it has been completed. Use GetVideoCharacterReplaceJob or BatchGetVideoCharacterReplaceJobs to query the status and output results. ProjectId is used to specify a project, and FolderId is used to specify a file folder.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits a video character replacement job.</p>
     * 
     * @param request SubmitVideoCharacterReplaceJobRequest
     * @return SubmitVideoCharacterReplaceJobResponse
     */
    public SubmitVideoCharacterReplaceJobResponse submitVideoCharacterReplaceJob(SubmitVideoCharacterReplaceJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitVideoCharacterReplaceJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a video creative generation job.</p>
     * 
     * @param request SubmitVideoCreativeGenerationJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitVideoCreativeGenerationJobResponse
     */
    public SubmitVideoCreativeGenerationJobResponse submitVideoCreativeGenerationJobWithOptions(SubmitVideoCreativeGenerationJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aspectRatio)) {
            query.put("AspectRatio", request.aspectRatio);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.avatarData)) {
            query.put("AvatarData", request.avatarData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobParams)) {
            query.put("JobParams", request.jobParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outputLanguages)) {
            query.put("OutputLanguages", request.outputLanguages);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resolution)) {
            query.put("Resolution", request.resolution);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneType)) {
            query.put("SceneType", request.sceneType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userMaterials)) {
            query.put("UserMaterials", request.userMaterials);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withSubtitles)) {
            query.put("WithSubtitles", request.withSubtitles);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitVideoCreativeGenerationJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitVideoCreativeGenerationJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a video creative generation job.</p>
     * 
     * @param request SubmitVideoCreativeGenerationJobRequest
     * @return SubmitVideoCreativeGenerationJobResponse
     */
    public SubmitVideoCreativeGenerationJobResponse submitVideoCreativeGenerationJob(SubmitVideoCreativeGenerationJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitVideoCreativeGenerationJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous video text erasure task. The input can be an accessible video URL or a Yike video media asset ID. You can configure the erasure time range and text region.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits an asynchronous video text erasure task that supports full-area erasure, time ranges, and specified regions.</p>
     * 
     * @param request SubmitVideoDetextJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitVideoDetextJobResponse
     */
    public SubmitVideoDetextJobResponse submitVideoDetextJobWithOptions(SubmitVideoDetextJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            body.put("Input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobParameters)) {
            body.put("JobParameters", request.jobParameters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.output)) {
            body.put("Output", request.output);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            body.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitVideoDetextJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitVideoDetextJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous video text erasure task. The input can be an accessible video URL or a Yike video media asset ID. You can configure the erasure time range and text region.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits an asynchronous video text erasure task that supports full-area erasure, time ranges, and specified regions.</p>
     * 
     * @param request SubmitVideoDetextJobRequest
     * @return SubmitVideoDetextJobResponse
     */
    public SubmitVideoDetextJobResponse submitVideoDetextJob(SubmitVideoDetextJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitVideoDetextJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a video enhancement task.</p>
     * 
     * @param request SubmitVideoEnhanceJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitVideoEnhanceJobResponse
     */
    public SubmitVideoEnhanceJobResponse submitVideoEnhanceJobWithOptions(SubmitVideoEnhanceJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.height)) {
            query.put("Height", request.height);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            query.put("Input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobParams)) {
            query.put("JobParams", request.jobParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.output)) {
            query.put("Output", request.output);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetShortEdge)) {
            query.put("TargetShortEdge", request.targetShortEdge);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.width)) {
            query.put("Width", request.width);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitVideoEnhanceJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitVideoEnhanceJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a video enhancement task.</p>
     * 
     * @param request SubmitVideoEnhanceJobRequest
     * @return SubmitVideoEnhanceJobResponse
     */
    public SubmitVideoEnhanceJobResponse submitVideoEnhanceJob(SubmitVideoEnhanceJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitVideoEnhanceJobWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a video generation task.</p>
     * 
     * @param request SubmitVideoGenerationJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitVideoGenerationJobResponse
     */
    public SubmitVideoGenerationJobResponse submitVideoGenerationJobWithOptions(SubmitVideoGenerationJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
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

        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            query.put("Input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobParameters)) {
            query.put("JobParameters", request.jobParameters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobType)) {
            query.put("JobType", request.jobType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaProcessing)) {
            query.put("MediaProcessing", request.mediaProcessing);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("Model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.n)) {
            query.put("N", request.n);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.output)) {
            query.put("Output", request.output);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resolution)) {
            query.put("Resolution", request.resolution);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scene)) {
            query.put("Scene", request.scene);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitVideoGenerationJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitVideoGenerationJobResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a video generation task.</p>
     * 
     * @param request SubmitVideoGenerationJobRequest
     * @return SubmitVideoGenerationJobResponse
     */
    public SubmitVideoGenerationJobResponse submitVideoGenerationJob(SubmitVideoGenerationJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitVideoGenerationJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Submits the original video, product information, optional avatar materials, and rendering parameters in a single request to asynchronously perform content understanding, creative script generation, and video rendering, and uses the returned JobId to call GetVideoRemakeRenderJob to query the progress and the final video.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits the original video, product information, optional avatar materials, and rendering parameters in a single request to asynchronously perform content understanding, creative script generation, and video rendering, and uses the returned JobId to call GetVideoRemakeRenderJob to query the progress and the final video.</p>
     * 
     * @param request SubmitVideoRemakeRenderJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitVideoRemakeRenderJobResponse
     */
    public SubmitVideoRemakeRenderJobResponse submitVideoRemakeRenderJobWithOptions(SubmitVideoRemakeRenderJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            query.put("Input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remakeParams)) {
            query.put("RemakeParams", request.remakeParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remakeType)) {
            query.put("RemakeType", request.remakeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.renderParams)) {
            query.put("RenderParams", request.renderParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitVideoRemakeRenderJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitVideoRemakeRenderJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Submits the original video, product information, optional avatar materials, and rendering parameters in a single request to asynchronously perform content understanding, creative script generation, and video rendering, and uses the returned JobId to call GetVideoRemakeRenderJob to query the progress and the final video.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits the original video, product information, optional avatar materials, and rendering parameters in a single request to asynchronously perform content understanding, creative script generation, and video rendering, and uses the returned JobId to call GetVideoRemakeRenderJob to query the progress and the final video.</p>
     * 
     * @param request SubmitVideoRemakeRenderJobRequest
     * @return SubmitVideoRemakeRenderJobResponse
     */
    public SubmitVideoRemakeRenderJobResponse submitVideoRemakeRenderJob(SubmitVideoRemakeRenderJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitVideoRemakeRenderJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous video translation task. The input supports a media URL or a Yike media asset ID. The task parameters are used to select the source language, target language, and the translation capabilities to enable.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits an asynchronous video translation task that supports subtitle translation, voice translation, primary subtitle erasure, and on-screen text translation.</p>
     * 
     * @param request SubmitVideoTranslationJobRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitVideoTranslationJobResponse
     */
    public SubmitVideoTranslationJobResponse submitVideoTranslationJobWithOptions(SubmitVideoTranslationJobRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.input)) {
            body.put("Input", request.input);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobParameters)) {
            body.put("JobParameters", request.jobParameters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jobType)) {
            body.put("JobType", request.jobType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.output)) {
            body.put("Output", request.output);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            body.put("Title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            body.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitVideoTranslationJob"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitVideoTranslationJobResponse());
    }

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous video translation task. The input supports a media URL or a Yike media asset ID. The task parameters are used to select the source language, target language, and the translation capabilities to enable.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits an asynchronous video translation task that supports subtitle translation, voice translation, primary subtitle erasure, and on-screen text translation.</p>
     * 
     * @param request SubmitVideoTranslationJobRequest
     * @return SubmitVideoTranslationJobResponse
     */
    public SubmitVideoTranslationJobResponse submitVideoTranslationJob(SubmitVideoTranslationJobRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitVideoTranslationJobWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>After you create a media asset category, you can call this operation to update the name of the category by specifying its ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a media asset category.</p>
     * 
     * @param request UpdateAssetCategoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAssetCategoryResponse
     */
    public UpdateAssetCategoryResponse updateAssetCategoryWithOptions(UpdateAssetCategoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.categoryId)) {
            query.put("CategoryId", request.categoryId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.categoryName)) {
            query.put("CategoryName", request.categoryName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAssetCategory"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAssetCategoryResponse());
    }

    /**
     * <b>description</b> :
     * <p>After you create a media asset category, you can call this operation to update the name of the category by specifying its ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a media asset category.</p>
     * 
     * @param request UpdateAssetCategoryRequest
     * @return UpdateAssetCategoryResponse
     */
    public UpdateAssetCategoryResponse updateAssetCategory(UpdateAssetCategoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateAssetCategoryWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of an infinite canvas.</p>
     * 
     * @param request UpdateInfiniteCanvasRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateInfiniteCanvasResponse
     */
    public UpdateInfiniteCanvasResponse updateInfiniteCanvasWithOptions(UpdateInfiniteCanvasRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.canvasId)) {
            query.put("CanvasId", request.canvasId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.coverUrl)) {
            query.put("CoverUrl", request.coverUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateInfiniteCanvas"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateInfiniteCanvasResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of an infinite canvas.</p>
     * 
     * @param request UpdateInfiniteCanvasRequest
     * @return UpdateInfiniteCanvasResponse
     */
    public UpdateInfiniteCanvasResponse updateInfiniteCanvas(UpdateInfiniteCanvasRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateInfiniteCanvasWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates media asset information.</p>
     * 
     * @param request UpdateMediaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMediaResponse
     */
    public UpdateMediaResponse updateMediaWithOptions(UpdateMediaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appendTags)) {
            query.put("AppendTags", request.appendTags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizConfig)) {
            query.put("BizConfig", request.bizConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.categoryId)) {
            query.put("CategoryId", request.categoryId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.coverURL)) {
            query.put("CoverURL", request.coverURL);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dynamicMetaData)) {
            query.put("DynamicMetaData", request.dynamicMetaData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputURL)) {
            query.put("InputURL", request.inputURL);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaId)) {
            query.put("MediaId", request.mediaId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mediaTags)) {
            query.put("MediaTags", request.mediaTags);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userData)) {
            query.put("UserData", request.userData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMedia"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMediaResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates media asset information.</p>
     * 
     * @param request UpdateMediaRequest
     * @return UpdateMediaResponse
     */
    public UpdateMediaResponse updateMedia(UpdateMediaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMediaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the name of a project based on the ProjectId and uses Title to specify the new name. This operation only supports modifying the name and does not support modifying the description or cover image. The caller must have edit permissions for the project.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the name of a project.</p>
     * 
     * @param request UpdateProjectRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateProjectResponse
     */
    public UpdateProjectResponse updateProjectWithOptions(UpdateProjectRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProject"),
            new TeaPair("version", "2026-07-07"),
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
     * <p>Updates the name of a project based on the ProjectId and uses Title to specify the new name. This operation only supports modifying the name and does not support modifying the description or cover image. The caller must have edit permissions for the project.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the name of a project.</p>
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
     * <p>Updates the material.</p>
     * 
     * @param request UpdateStoryboardMaterialRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateStoryboardMaterialResponse
     */
    public UpdateStoryboardMaterialResponse updateStoryboardMaterialWithOptions(UpdateStoryboardMaterialRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.materials)) {
            query.put("Materials", request.materials);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyboardId)) {
            query.put("StoryboardId", request.storyboardId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateStoryboardMaterial"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateStoryboardMaterialResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the material.</p>
     * 
     * @param request UpdateStoryboardMaterialRequest
     * @return UpdateStoryboardMaterialResponse
     */
    public UpdateStoryboardMaterialResponse updateStoryboardMaterial(UpdateStoryboardMaterialRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateStoryboardMaterialWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a shot.</p>
     * 
     * @param request UpdateStoryboardShotRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateStoryboardShotResponse
     */
    public UpdateStoryboardShotResponse updateStoryboardShotWithOptions(UpdateStoryboardShotRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.durationSeconds)) {
            query.put("DurationSeconds", request.durationSeconds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shotDesc)) {
            query.put("ShotDesc", request.shotDesc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shotId)) {
            query.put("ShotId", request.shotId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storyboardId)) {
            query.put("StoryboardId", request.storyboardId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateStoryboardShot"),
            new TeaPair("version", "2026-07-07"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateStoryboardShotResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a shot.</p>
     * 
     * @param request UpdateStoryboardShotRequest
     * @return UpdateStoryboardShotResponse
     */
    public UpdateStoryboardShotResponse updateStoryboardShot(UpdateStoryboardShotRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateStoryboardShotWithOptions(request, runtime);
    }
}
