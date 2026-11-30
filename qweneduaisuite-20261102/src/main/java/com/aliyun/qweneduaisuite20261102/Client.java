// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qweneduaisuite20261102;

import com.aliyun.tea.*;
import com.aliyun.qweneduaisuite20261102.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "QwenEduAiSuite";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("qweneduaisuite", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation activates the Qwen Learning AI Suite capability for the current Alibaba Cloud account.</li>
     * <li>You must call this operation first and wait until <code>ACTIVE</code> is returned before you can call business API operations such as problem solving and grading.</li>
     * </ul>
     * <h3>Important notes</h3>
     * <ul>
     * <li>This operation can be called by Alibaba Cloud accounts and RAM users.</li>
     * <li>When a RAM user calls this operation, make sure that the RAM user has the required RAM permissions. The service is activated for the Alibaba Cloud account to which the RAM user belongs.</li>
     * <li>This operation is idempotent based on the Alibaba Cloud account ID. Repeated calls do not result in multiple activations.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Activates the Qwen Learning AI Suite capability for the current Alibaba Cloud account and supports querying the activation status.</p>
     * 
     * @param request ActivateQwenEduApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ActivateQwenEduApiResponse
     */
    public ActivateQwenEduApiResponse activateQwenEduApiWithOptions(ActivateQwenEduApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ActivateQwenEduApi"),
            new TeaPair("version", "2026-11-02"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/service/activate"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ActivateQwenEduApiResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation activates the Qwen Learning AI Suite capability for the current Alibaba Cloud account.</li>
     * <li>You must call this operation first and wait until <code>ACTIVE</code> is returned before you can call business API operations such as problem solving and grading.</li>
     * </ul>
     * <h3>Important notes</h3>
     * <ul>
     * <li>This operation can be called by Alibaba Cloud accounts and RAM users.</li>
     * <li>When a RAM user calls this operation, make sure that the RAM user has the required RAM permissions. The service is activated for the Alibaba Cloud account to which the RAM user belongs.</li>
     * <li>This operation is idempotent based on the Alibaba Cloud account ID. Repeated calls do not result in multiple activations.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Activates the Qwen Learning AI Suite capability for the current Alibaba Cloud account and supports querying the activation status.</p>
     * 
     * @param request ActivateQwenEduApiRequest
     * @return ActivateQwenEduApiResponse
     */
    public ActivateQwenEduApiResponse activateQwenEduApi(ActivateQwenEduApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.activateQwenEduApiWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation is used to submit a homework image to the server for question segmentation, recognition, and grading.</li>
     * <li>You can submit the image by using imageBase64 or imageUrl. imageBase64 takes precedence.</li>
     * <li>The optional parameter dewarp specifies whether to correct the image distortion. Default value: true.</li>
     * <li>Provide requestId to facilitate troubleshooting and reconciliation.</li>
     * <li>Image size limit: The Base64-encoded image cannot exceed 15 MB.</li>
     * <li>All requests and responses use the JSON format.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits a single-page homework image to asynchronously retrieve the grading results.</p>
     * 
     * @param request CreateEduHomeworkCorrectSubmitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEduHomeworkCorrectSubmitResponse
     */
    public CreateEduHomeworkCorrectSubmitResponse createEduHomeworkCorrectSubmitWithOptions(CreateEduHomeworkCorrectSubmitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dewarp)) {
            body.put("dewarp", request.dewarp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.imageBase64)) {
            body.put("imageBase64", request.imageBase64);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.imageUrl)) {
            body.put("imageUrl", request.imageUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.requestId)) {
            body.put("requestId", request.requestId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEduHomeworkCorrectSubmit"),
            new TeaPair("version", "2026-11-02"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/homework/correct/submit"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEduHomeworkCorrectSubmitResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation is used to submit a homework image to the server for question segmentation, recognition, and grading.</li>
     * <li>You can submit the image by using imageBase64 or imageUrl. imageBase64 takes precedence.</li>
     * <li>The optional parameter dewarp specifies whether to correct the image distortion. Default value: true.</li>
     * <li>Provide requestId to facilitate troubleshooting and reconciliation.</li>
     * <li>Image size limit: The Base64-encoded image cannot exceed 15 MB.</li>
     * <li>All requests and responses use the JSON format.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits a single-page homework image to asynchronously retrieve the grading results.</p>
     * 
     * @param request CreateEduHomeworkCorrectSubmitRequest
     * @return CreateEduHomeworkCorrectSubmitResponse
     */
    public CreateEduHomeworkCorrectSubmitResponse createEduHomeworkCorrectSubmit(CreateEduHomeworkCorrectSubmitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createEduHomeworkCorrectSubmitWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request instructions</h2>
     * <ul>
     * <li>This operation retrieves problem-solving results by using the URL or Base64 encoding of a problem image.</li>
     * <li>Only a single image is supported per request, and the image format must be JPG, JPEG, or PNG.</li>
     * <li>The image must be clear and complete. Avoid tilted, obscured, or irrelevant content.</li>
     * <li>Each request can process only one image. Multi-image or plain text requests are not supported.</li>
     * <li>The recommended image size is up to 1 MB, with a maximum limit of 10 MB. The width and height of the image must not exceed 8,000 pixels, and the total number of pixels must not exceed 2.6 million.</li>
     * <li>You must use HTTPS to call the API operation and provide image URLs.</li>
     * <li>The user_id must be an anonymized identifier. Do not pass direct identity information such as names or phone numbers.</li>
     * <li>This operation uses the HTTP POST method combined with Server-Sent Events (SSE) streaming response technology. The client must read the response event by event and must not wait for the connection to close before reading the entire response.</li>
     * <li>A successful response returns the problem-solving process progressively through a series of message events and ends with a complete event. If an error occurs, an error event is sent.</li>
     * <li>For retryable errors such as TOO_MANY_ACTIVE_STREAMS, use an exponential backoff strategy to retry the request.</li>
     * <li>The client must set a reasonable timeout period of at least 3 minutes and ensure that the proxy layer does not cache SSE responses.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Provides problem-solving services by using image URLs or Base64 encoding.</p>
     * 
     * @param request CreateEduProblemSolveRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEduProblemSolveResponse
     */
    public CreateEduProblemSolveResponse createEduProblemSolveWithOptions(CreateEduProblemSolveRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.requestId)) {
            body.put("requestId", request.requestId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEduProblemSolve"),
            new TeaPair("version", "2026-11-02"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/problem/solve/stream"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEduProblemSolveResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request instructions</h2>
     * <ul>
     * <li>This operation retrieves problem-solving results by using the URL or Base64 encoding of a problem image.</li>
     * <li>Only a single image is supported per request, and the image format must be JPG, JPEG, or PNG.</li>
     * <li>The image must be clear and complete. Avoid tilted, obscured, or irrelevant content.</li>
     * <li>Each request can process only one image. Multi-image or plain text requests are not supported.</li>
     * <li>The recommended image size is up to 1 MB, with a maximum limit of 10 MB. The width and height of the image must not exceed 8,000 pixels, and the total number of pixels must not exceed 2.6 million.</li>
     * <li>You must use HTTPS to call the API operation and provide image URLs.</li>
     * <li>The user_id must be an anonymized identifier. Do not pass direct identity information such as names or phone numbers.</li>
     * <li>This operation uses the HTTP POST method combined with Server-Sent Events (SSE) streaming response technology. The client must read the response event by event and must not wait for the connection to close before reading the entire response.</li>
     * <li>A successful response returns the problem-solving process progressively through a series of message events and ends with a complete event. If an error occurs, an error event is sent.</li>
     * <li>For retryable errors such as TOO_MANY_ACTIVE_STREAMS, use an exponential backoff strategy to retry the request.</li>
     * <li>The client must set a reasonable timeout period of at least 3 minutes and ensure that the proxy layer does not cache SSE responses.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Provides problem-solving services by using image URLs or Base64 encoding.</p>
     * 
     * @param request CreateEduProblemSolveRequest
     * @return CreateEduProblemSolveResponse
     */
    public CreateEduProblemSolveResponse createEduProblemSolve(CreateEduProblemSolveRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createEduProblemSolveWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries the status and detailed results of single-page job grading by using the taskId returned when the node is submitted.</li>
     * <li>The caller must poll this operation at an interval of 1 to 2 seconds until the node status changes to success or failed.</li>
     * <li>When the node status is success, the response contains complete grading information, including question recognition, grading conclusions, corrected images, and rendering.</li>
     * <li>If the node fails and the status is failed, check the message field in the response or the specific fault information in data.</li>
     * <li>All requests and responses use the JSON format.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the progress and final results of homework grading based on the task ID.</p>
     * 
     * @param request GetEduHomeworkCorrectionResultRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEduHomeworkCorrectionResultResponse
     */
    public GetEduHomeworkCorrectionResultResponse getEduHomeworkCorrectionResultWithOptions(GetEduHomeworkCorrectionResultRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("taskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEduHomeworkCorrectionResult"),
            new TeaPair("version", "2026-11-02"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/homework/correct/result"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEduHomeworkCorrectionResultResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries the status and detailed results of single-page job grading by using the taskId returned when the node is submitted.</li>
     * <li>The caller must poll this operation at an interval of 1 to 2 seconds until the node status changes to success or failed.</li>
     * <li>When the node status is success, the response contains complete grading information, including question recognition, grading conclusions, corrected images, and rendering.</li>
     * <li>If the node fails and the status is failed, check the message field in the response or the specific fault information in data.</li>
     * <li>All requests and responses use the JSON format.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the progress and final results of homework grading based on the task ID.</p>
     * 
     * @param request GetEduHomeworkCorrectionResultRequest
     * @return GetEduHomeworkCorrectionResultResponse
     */
    public GetEduHomeworkCorrectionResultResponse getEduHomeworkCorrectionResult(GetEduHomeworkCorrectionResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEduHomeworkCorrectionResultWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>This operation queries whether a specified Alibaba Cloud account or RAM user has successfully activated the Qwen Learning AI suite. Before you call any business API operations, you must use this operation to confirm that the service status is <code>ACTIVE</code>. If the service is not activated, perform the corresponding operations based on the returned status information, such as waiting for a period of time and retrying.</p>
     * <h3>Precautions</h3>
     * <ul>
     * <li>This operation supports calls from Alibaba Cloud accounts and RAM users.</li>
     * <li>When a RAM user calls this operation, make sure that the RAM user has the required permissions. The service is activated for the Alibaba Cloud account to which the RAM user belongs.</li>
     * <li>This operation is idempotent based on the Alibaba Cloud account ID. Repeated calls do not result in multiple activations.</li>
     * <li>When the status is <code>ACTIVATING</code>, query again after the time interval recommended by the <code>retry_after_seconds</code> field in the response.</li>
     * <li>If the status is <code>FAILED</code>, refer to the specific error codes and take appropriate measures before retrying.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries whether the current account has activated Qwen education-related services.</p>
     * 
     * @param request GetQwenEduApiActivationStatusRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetQwenEduApiActivationStatusResponse
     */
    public GetQwenEduApiActivationStatusResponse getQwenEduApiActivationStatusWithOptions(GetQwenEduApiActivationStatusRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetQwenEduApiActivationStatus"),
            new TeaPair("version", "2026-11-02"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/service/activation/status"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetQwenEduApiActivationStatusResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <p>This operation queries whether a specified Alibaba Cloud account or RAM user has successfully activated the Qwen Learning AI suite. Before you call any business API operations, you must use this operation to confirm that the service status is <code>ACTIVE</code>. If the service is not activated, perform the corresponding operations based on the returned status information, such as waiting for a period of time and retrying.</p>
     * <h3>Precautions</h3>
     * <ul>
     * <li>This operation supports calls from Alibaba Cloud accounts and RAM users.</li>
     * <li>When a RAM user calls this operation, make sure that the RAM user has the required permissions. The service is activated for the Alibaba Cloud account to which the RAM user belongs.</li>
     * <li>This operation is idempotent based on the Alibaba Cloud account ID. Repeated calls do not result in multiple activations.</li>
     * <li>When the status is <code>ACTIVATING</code>, query again after the time interval recommended by the <code>retry_after_seconds</code> field in the response.</li>
     * <li>If the status is <code>FAILED</code>, refer to the specific error codes and take appropriate measures before retrying.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries whether the current account has activated Qwen education-related services.</p>
     * 
     * @param request GetQwenEduApiActivationStatusRequest
     * @return GetQwenEduApiActivationStatusResponse
     */
    public GetQwenEduApiActivationStatusResponse getQwenEduApiActivationStatus(GetQwenEduApiActivationStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getQwenEduApiActivationStatusWithOptions(request, headers, runtime);
    }
}
