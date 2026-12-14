// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801;

import com.aliyun.tea.*;
import com.aliyun.openagent20260801.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "OpenAgent";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("openagent", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Cancels a specified run and returns the run status after the cancellation.</p>
     * 
     * <b>summary</b> : 
     * <p>Cancels a run.</p>
     * 
     * @param request CancelRunRequest
     * @param headers CancelRunHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelRunResponse
     */
    public CancelRunResponse cancelRunWithOptions(String sessionId, String runId, CancelRunRequest request, CancelRunHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.reason)) {
            body.put("reason", request.reason);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xOpenAgentIdempotencyKey)) {
            realHeaders.put("X-OpenAgent-Idempotency-Key", com.aliyun.teautil.Common.toJSONString(headers.xOpenAgentIdempotencyKey));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelRun"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + "/runs/" + com.aliyun.openapiutil.Client.getEncodeParam(runId) + "/cancel"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelRunResponse());
    }

    /**
     * <b>description</b> :
     * <p>Cancels a specified run and returns the run status after the cancellation.</p>
     * 
     * <b>summary</b> : 
     * <p>Cancels a run.</p>
     * 
     * @param request CancelRunRequest
     * @return CancelRunResponse
     */
    public CancelRunResponse cancelRun(String sessionId, String runId, CancelRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CancelRunHeaders headers = new CancelRunHeaders();
        return this.cancelRunWithOptions(sessionId, runId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an upload task for a single attachment in a specified session and returns the OSS direct form-based upload URL and signature parameters. To send a file to a session in a single request, you must sequentially perform OSS direct form-based upload, call FinishAttachmentsUploadTask, and then call SendMessage.</p>
     * <h3>Attachment upload limits</h3>
     * <p>The default configurations for session attachment uploads are as follows (the actual limits enforced by the server prevail):</p>
     * <ul>
     * <li><strong>Supported image formats (lowercase file name extensions without a leading dot)</strong>: <code>jpg</code>, <code>jpeg</code>, <code>png</code>, <code>bmp</code>, and <code>webp</code>.</li>
     * <li><strong>Supported document and compressed archive formats (lowercase file name extensions without a leading dot)</strong>:<ul>
     * <li>Text documents: <code>md</code>, <code>markdown</code>, <code>pdf</code>, <code>doc</code>, <code>docx</code>, <code>dot</code>, <code>dotx</code>, <code>docm</code>, <code>dotm</code>, <code>rtf</code>, and <code>odt</code>.</li>
     * <li>Spreadsheets: <code>xls</code>, <code>xlsx</code>, <code>xlsm</code>, <code>csv</code>, and <code>tsv</code>.</li>
     * <li>Presentations: <code>ppt</code>, <code>pptx</code>, <code>potx</code>, <code>pptm</code>, <code>potm</code>, and <code>ppsm</code>.</li>
     * <li>Compressed archives: <code>zip</code>, <code>tar</code>, <code>gz</code>, <code>tgz</code>, <code>bz2</code>, and <code>xz</code>.</li>
     * </ul>
     * </li>
     * <li><strong>Maximum size of a single file</strong>: <code>100 MB</code> (<code>104,857,600</code> bytes).</li>
     * <li><strong>Maximum number of attachments per session message</strong>: A single message can contain up to <strong>5 images</strong> and <strong>3 documents or compressed archive files</strong>.</li>
     * </ul>
     * <h3>Orchestration flow for session file upload and sending</h3>
     * <p>To send a local file to a session and trigger processing, follow these four steps in order (perform Steps 1 to 3 for each file to be sent; if you want to send multiple files in a single message, you can include them all in the <code>attachments</code> array in Step 4 after all uploads are confirmed):</p>
     * <ol>
     * <li><strong>Create an upload task (<code>CreateAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, the original file name <code>sourceName</code>, and the lowercase file extension without a leading dot <code>fileExtension</code> to obtain the <code>fileId</code>, <code>workspacePath</code>, <code>uploadUrl</code>, <code>formFields</code>, and <code>expiresAt</code>. If the file extension is not allowed, the API directly returns HTTP <code>400</code> (<code>InvalidParameter.FileExtensionNotAllowed</code>).</li>
     * <li><strong>Upload the file directly to OSS (<code>HTTP POST uploadUrl</code>)</strong>: Before <code>expiresAt</code> expires, send a <code>multipart/form-data</code> form upload request to <code>uploadUrl</code>. You must submit all signature key-value pairs in <code>formFields</code> as form fields exactly as they are, and place them before the binary file field <code>file</code>. This request is sent directly to OSS and does not carry Alibaba Cloud OpenAPI signature headers. A successful upload returns HTTP <code>200</code> or <code>204</code>. If the maximum size of a single file is exceeded, OSS returns HTTP <code>400</code>.</li>
     * <li><strong>Confirm upload completion (<code>FinishAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, <code>fileId</code>, and the <code>sourceName</code>, <code>fileExtension</code>, and <code>workspacePath</code> that are consistent with those in Step 1 to confirm that the file has been written to the session workspace. You cannot reference the attachment in a message before completing this step.</li>
     * <li><strong>Send a message with attachments (<code>SendMessage</code>)</strong>: Pass the <code>fileId</code>, <code>sourceName</code>, <code>fileExtension</code>, <code>workspacePath</code>, and message text <code>content</code> in the <code>attachments</code> list, and consume the execution progress and results through the SSE event stream. If the number of attachments in a single message exceeds the limit, HTTP <code>429</code> <code>QuotaExceeded.AttachmentCount</code> is returned.</li>
     * </ol>
     * <pre><code class="language-python">from pathlib import Path
     * import requests
     * def send_file_to_session(openapi_client, session_id: str, local_file_path: str, prompt: str) -&gt; None:
     *     path = Path(local_file_path)
     *     source_name = path.name                        # Example: &quot;report.md&quot;
     *     file_ext = path.suffix.lstrip(&quot;.&quot;).lower()     # Example: &quot;md&quot; (lowercase, without a leading dot)
     *     # 1. Create a session attachment upload task (POST /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks)
     *     create_resp = openapi_client.create_attachments_upload_task(
     *         session_id=session_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *         },
     *     )
     *     upload_task = create_resp[&quot;data&quot;]
     *     file_id = upload_task[&quot;fileId&quot;]
     *     workspace_path = upload_task[&quot;workspacePath&quot;]
     *     # 2. Upload the file directly to OSS via multipart/form-data before expiresAt (no OpenAPI signature headers required)
     *     # Note: All fields in formFields must be submitted as-is and placed before the file field (the default data + files order in requests satisfies this)
     *     with path.open(&quot;rb&quot;) as file_obj:
     *         oss_resp = requests.post(
     *             upload_task[&quot;uploadUrl&quot;],
     *             data=upload_task[&quot;formFields&quot;],
     *             files={&quot;file&quot;: (source_name, file_obj, &quot;application/octet-stream&quot;)},
     *             timeout=60,
     *         )
     *     if oss_resp.status_code not in (200, 204):
     *         raise RuntimeError(f&quot;OSS form upload failed: HTTP {oss_resp.status_code}, {oss_resp.text}&quot;)
     *     # 3. Confirm attachment upload completion and write to the session workspace (PUT /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks/{fileId}/finish)
     *     openapi_client.finish_attachments_upload_task(
     *         session_id=session_id,
     *         file_id=file_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *             &quot;workspacePath&quot;: workspace_path,
     *         },
     *     )
     *     # 4. Send a message with attachments and consume the SSE event stream (POST /openapi/v1/agent/sessions/{sessionId}/messages)
     *     sse_events = openapi_client.send_message(
     *         session_id=session_id,
     *         body={
     *             &quot;type&quot;: &quot;MESSAGE&quot;,
     *             &quot;content&quot;: prompt,
     *             &quot;attachments&quot;: [
     *                 {
     *                     &quot;fileId&quot;: file_id,
     *                     &quot;sourceName&quot;: source_name,
     *                     &quot;fileExtension&quot;: file_ext,
     *                     &quot;workspacePath&quot;: workspace_path,
     *                 }
     *             ],
     *         },
     *     )
     *     for event in sse_events:
     *         if event[&quot;type&quot;] in (&quot;TEXT_MESSAGE_CONTENT&quot;, &quot;TEXT_MESSAGE_CHUNK&quot;):
     *             print(event.get(&quot;delta&quot;, &quot;&quot;), end=&quot;&quot;, flush=True)
     *         elif event[&quot;type&quot;] == &quot;RUN_ERROR&quot;:
     *             raise RuntimeError(f&quot;Run error: {event.get(\\&quot;code\\&quot;)} - {event.get(\\&quot;message\\&quot;)}&quot;)
     *         elif event[&quot;type&quot;] == &quot;RUN_FINISHED&quot;:
     *             # outcome.type being &quot;success&quot; indicates completion; if it is &quot;interrupt&quot;, continue replying according to the interrupt protocol
     *             break
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Creates an attachment upload task for a session.</p>
     * 
     * @param request CreateAttachmentsUploadTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAttachmentsUploadTaskResponse
     */
    public CreateAttachmentsUploadTaskResponse createAttachmentsUploadTaskWithOptions(String sessionId, CreateAttachmentsUploadTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fileExtension)) {
            body.put("fileExtension", request.fileExtension);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceName)) {
            body.put("sourceName", request.sourceName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAttachmentsUploadTask"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + "/attachments/upload-tasks"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAttachmentsUploadTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an upload task for a single attachment in a specified session and returns the OSS direct form-based upload URL and signature parameters. To send a file to a session in a single request, you must sequentially perform OSS direct form-based upload, call FinishAttachmentsUploadTask, and then call SendMessage.</p>
     * <h3>Attachment upload limits</h3>
     * <p>The default configurations for session attachment uploads are as follows (the actual limits enforced by the server prevail):</p>
     * <ul>
     * <li><strong>Supported image formats (lowercase file name extensions without a leading dot)</strong>: <code>jpg</code>, <code>jpeg</code>, <code>png</code>, <code>bmp</code>, and <code>webp</code>.</li>
     * <li><strong>Supported document and compressed archive formats (lowercase file name extensions without a leading dot)</strong>:<ul>
     * <li>Text documents: <code>md</code>, <code>markdown</code>, <code>pdf</code>, <code>doc</code>, <code>docx</code>, <code>dot</code>, <code>dotx</code>, <code>docm</code>, <code>dotm</code>, <code>rtf</code>, and <code>odt</code>.</li>
     * <li>Spreadsheets: <code>xls</code>, <code>xlsx</code>, <code>xlsm</code>, <code>csv</code>, and <code>tsv</code>.</li>
     * <li>Presentations: <code>ppt</code>, <code>pptx</code>, <code>potx</code>, <code>pptm</code>, <code>potm</code>, and <code>ppsm</code>.</li>
     * <li>Compressed archives: <code>zip</code>, <code>tar</code>, <code>gz</code>, <code>tgz</code>, <code>bz2</code>, and <code>xz</code>.</li>
     * </ul>
     * </li>
     * <li><strong>Maximum size of a single file</strong>: <code>100 MB</code> (<code>104,857,600</code> bytes).</li>
     * <li><strong>Maximum number of attachments per session message</strong>: A single message can contain up to <strong>5 images</strong> and <strong>3 documents or compressed archive files</strong>.</li>
     * </ul>
     * <h3>Orchestration flow for session file upload and sending</h3>
     * <p>To send a local file to a session and trigger processing, follow these four steps in order (perform Steps 1 to 3 for each file to be sent; if you want to send multiple files in a single message, you can include them all in the <code>attachments</code> array in Step 4 after all uploads are confirmed):</p>
     * <ol>
     * <li><strong>Create an upload task (<code>CreateAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, the original file name <code>sourceName</code>, and the lowercase file extension without a leading dot <code>fileExtension</code> to obtain the <code>fileId</code>, <code>workspacePath</code>, <code>uploadUrl</code>, <code>formFields</code>, and <code>expiresAt</code>. If the file extension is not allowed, the API directly returns HTTP <code>400</code> (<code>InvalidParameter.FileExtensionNotAllowed</code>).</li>
     * <li><strong>Upload the file directly to OSS (<code>HTTP POST uploadUrl</code>)</strong>: Before <code>expiresAt</code> expires, send a <code>multipart/form-data</code> form upload request to <code>uploadUrl</code>. You must submit all signature key-value pairs in <code>formFields</code> as form fields exactly as they are, and place them before the binary file field <code>file</code>. This request is sent directly to OSS and does not carry Alibaba Cloud OpenAPI signature headers. A successful upload returns HTTP <code>200</code> or <code>204</code>. If the maximum size of a single file is exceeded, OSS returns HTTP <code>400</code>.</li>
     * <li><strong>Confirm upload completion (<code>FinishAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, <code>fileId</code>, and the <code>sourceName</code>, <code>fileExtension</code>, and <code>workspacePath</code> that are consistent with those in Step 1 to confirm that the file has been written to the session workspace. You cannot reference the attachment in a message before completing this step.</li>
     * <li><strong>Send a message with attachments (<code>SendMessage</code>)</strong>: Pass the <code>fileId</code>, <code>sourceName</code>, <code>fileExtension</code>, <code>workspacePath</code>, and message text <code>content</code> in the <code>attachments</code> list, and consume the execution progress and results through the SSE event stream. If the number of attachments in a single message exceeds the limit, HTTP <code>429</code> <code>QuotaExceeded.AttachmentCount</code> is returned.</li>
     * </ol>
     * <pre><code class="language-python">from pathlib import Path
     * import requests
     * def send_file_to_session(openapi_client, session_id: str, local_file_path: str, prompt: str) -&gt; None:
     *     path = Path(local_file_path)
     *     source_name = path.name                        # Example: &quot;report.md&quot;
     *     file_ext = path.suffix.lstrip(&quot;.&quot;).lower()     # Example: &quot;md&quot; (lowercase, without a leading dot)
     *     # 1. Create a session attachment upload task (POST /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks)
     *     create_resp = openapi_client.create_attachments_upload_task(
     *         session_id=session_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *         },
     *     )
     *     upload_task = create_resp[&quot;data&quot;]
     *     file_id = upload_task[&quot;fileId&quot;]
     *     workspace_path = upload_task[&quot;workspacePath&quot;]
     *     # 2. Upload the file directly to OSS via multipart/form-data before expiresAt (no OpenAPI signature headers required)
     *     # Note: All fields in formFields must be submitted as-is and placed before the file field (the default data + files order in requests satisfies this)
     *     with path.open(&quot;rb&quot;) as file_obj:
     *         oss_resp = requests.post(
     *             upload_task[&quot;uploadUrl&quot;],
     *             data=upload_task[&quot;formFields&quot;],
     *             files={&quot;file&quot;: (source_name, file_obj, &quot;application/octet-stream&quot;)},
     *             timeout=60,
     *         )
     *     if oss_resp.status_code not in (200, 204):
     *         raise RuntimeError(f&quot;OSS form upload failed: HTTP {oss_resp.status_code}, {oss_resp.text}&quot;)
     *     # 3. Confirm attachment upload completion and write to the session workspace (PUT /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks/{fileId}/finish)
     *     openapi_client.finish_attachments_upload_task(
     *         session_id=session_id,
     *         file_id=file_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *             &quot;workspacePath&quot;: workspace_path,
     *         },
     *     )
     *     # 4. Send a message with attachments and consume the SSE event stream (POST /openapi/v1/agent/sessions/{sessionId}/messages)
     *     sse_events = openapi_client.send_message(
     *         session_id=session_id,
     *         body={
     *             &quot;type&quot;: &quot;MESSAGE&quot;,
     *             &quot;content&quot;: prompt,
     *             &quot;attachments&quot;: [
     *                 {
     *                     &quot;fileId&quot;: file_id,
     *                     &quot;sourceName&quot;: source_name,
     *                     &quot;fileExtension&quot;: file_ext,
     *                     &quot;workspacePath&quot;: workspace_path,
     *                 }
     *             ],
     *         },
     *     )
     *     for event in sse_events:
     *         if event[&quot;type&quot;] in (&quot;TEXT_MESSAGE_CONTENT&quot;, &quot;TEXT_MESSAGE_CHUNK&quot;):
     *             print(event.get(&quot;delta&quot;, &quot;&quot;), end=&quot;&quot;, flush=True)
     *         elif event[&quot;type&quot;] == &quot;RUN_ERROR&quot;:
     *             raise RuntimeError(f&quot;Run error: {event.get(\\&quot;code\\&quot;)} - {event.get(\\&quot;message\\&quot;)}&quot;)
     *         elif event[&quot;type&quot;] == &quot;RUN_FINISHED&quot;:
     *             # outcome.type being &quot;success&quot; indicates completion; if it is &quot;interrupt&quot;, continue replying according to the interrupt protocol
     *             break
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Creates an attachment upload task for a session.</p>
     * 
     * @param request CreateAttachmentsUploadTaskRequest
     * @return CreateAttachmentsUploadTaskResponse
     */
    public CreateAttachmentsUploadTaskResponse createAttachmentsUploadTask(String sessionId, CreateAttachmentsUploadTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAttachmentsUploadTaskWithOptions(sessionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a session and returns the session information. Use the returned sessionId for subsequent operations such as sending messages, querying records, and updating the session.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a session.</p>
     * 
     * @param request CreateSessionRequest
     * @param headers CreateSessionHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSessionResponse
     */
    public CreateSessionResponse createSessionWithOptions(CreateSessionRequest request, CreateSessionHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            body.put("title", request.title);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xOpenAgentIdempotencyKey)) {
            realHeaders.put("X-OpenAgent-Idempotency-Key", com.aliyun.teautil.Common.toJSONString(headers.xOpenAgentIdempotencyKey));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSession"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSessionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a session and returns the session information. Use the returned sessionId for subsequent operations such as sending messages, querying records, and updating the session.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a session.</p>
     * 
     * @param request CreateSessionRequest
     * @return CreateSessionResponse
     */
    public CreateSessionResponse createSession(CreateSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        CreateSessionHeaders headers = new CreateSessionHeaders();
        return this.createSessionWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified session. Returns a 404 Session.NotFound error if the session does not exist or has been deleted.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a session.</p>
     * 
     * @param request DeleteSessionRequest
     * @param headers DeleteSessionHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSessionResponse
     */
    public DeleteSessionResponse deleteSessionWithOptions(String sessionId, DeleteSessionRequest request, DeleteSessionHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xOpenAgentIdempotencyKey)) {
            realHeaders.put("X-OpenAgent-Idempotency-Key", com.aliyun.teautil.Common.toJSONString(headers.xOpenAgentIdempotencyKey));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSession"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSessionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified session. Returns a 404 Session.NotFound error if the session does not exist or has been deleted.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a session.</p>
     * 
     * @param request DeleteSessionRequest
     * @return DeleteSessionResponse
     */
    public DeleteSessionResponse deleteSession(String sessionId, DeleteSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        DeleteSessionHeaders headers = new DeleteSessionHeaders();
        return this.deleteSessionWithOptions(sessionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Confirms that a single attachment for a specified session has been uploaded to Object Storage Service (OSS) and written to the session workspace. To send a file to a session, you must complete CreateAttachmentsUploadTask, OSS form-based direct upload, and SendMessage in sequence.</p>
     * <h3>Attachment upload limits</h3>
     * <p>The default configurations for session attachment uploads are as follows. The actual limits are subject to the effective server-side configuration.</p>
     * <ul>
     * <li><strong>Supported image formats (lowercase extensions without a leading dot)</strong>: <code>jpg</code>, <code>jpeg</code>, <code>png</code>, <code>bmp</code>, and <code>webp</code>.</li>
     * <li><strong>Supported document and compressed archive formats (lowercase extensions without a leading dot)</strong>:<ul>
     * <li>Text documents: <code>md</code>, <code>markdown</code>, <code>pdf</code>, <code>doc</code>, <code>docx</code>, <code>dot</code>, <code>dotx</code>, <code>docm</code>, <code>dotm</code>, <code>rtf</code>, and <code>odt</code>.</li>
     * <li>Spreadsheet data: <code>xls</code>, <code>xlsx</code>, <code>xlsm</code>, <code>csv</code>, and <code>tsv</code>.</li>
     * <li>Presentations: <code>ppt</code>, <code>pptx</code>, <code>potx</code>, <code>pptm</code>, <code>potm</code>, and <code>ppsm</code>.</li>
     * <li>Compressed archives: <code>zip</code>, <code>tar</code>, <code>gz</code>, <code>tgz</code>, <code>bz2</code>, and <code>xz</code>.</li>
     * </ul>
     * </li>
     * <li><strong>Maximum size of a single file</strong>: <code>100 MB</code> (<code>104,857,600</code> bytes).</li>
     * <li><strong>Maximum number of attachments per session message</strong>: A single message can contain up to <strong>5 images</strong> and <strong>3 documents or compressed archive files</strong>.</li>
     * </ul>
     * <h3>Orchestration flow for session file upload and sending</h3>
     * <p>To send a local file to a session and trigger processing, follow these four steps in order. Perform Steps 1 to 3 for each file to be sent. If you want to send multiple files in a single message, you can include all confirmed files in the <code>attachments</code> array in Step 4.</p>
     * <ol>
     * <li><strong>Create an upload task (<code>CreateAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, the original file name <code>sourceName</code>, and the lowercase file extension without a leading dot <code>fileExtension</code> to obtain the <code>fileId</code>, <code>workspacePath</code>, <code>uploadUrl</code>, <code>formFields</code>, and <code>expiresAt</code>. If the file extension is not allowed, the API operation directly returns HTTP <code>400</code> (<code>InvalidParameter.FileExtensionNotAllowed</code>).</li>
     * <li><strong>Upload the file directly to OSS (<code>HTTP POST uploadUrl</code>)</strong>: Before <code>expiresAt</code> expires, send a <code>multipart/form-data</code> form upload request to <code>uploadUrl</code>. You must submit all signature key-value pairs in <code>formFields</code> as form fields exactly as they are, and place them before the binary file field <code>file</code>. This request is sent directly to OSS and does not carry Alibaba Cloud OpenAPI signature headers. A successful upload returns HTTP <code>200</code> or <code>204</code>. If the maximum size of a single file is exceeded, OSS returns HTTP <code>400</code>.</li>
     * <li><strong>Confirm upload completion (<code>FinishAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, <code>fileId</code>, and the <code>sourceName</code>, <code>fileExtension</code>, and <code>workspacePath</code> that are consistent with those in Step 1 to confirm that the file has been written to the session workspace. You cannot reference the attachment in a message before completing this step.</li>
     * <li><strong>Send a message with attachments (<code>SendMessage</code>)</strong>: Pass the <code>fileId</code>, <code>sourceName</code>, <code>fileExtension</code>, <code>workspacePath</code>, and message text <code>content</code> in the <code>attachments</code> list, and consume the execution progress and results through the Server-Sent Events (SSE) event stream. If the number of attachments in a single message exceeds the limit, HTTP <code>429</code> <code>QuotaExceeded.AttachmentCount</code> is returned.</li>
     * </ol>
     * <pre><code class="language-python">from pathlib import Path
     * import requests
     * def send_file_to_session(openapi_client, session_id: str, local_file_path: str, prompt: str) -&gt; None:
     *     path = Path(local_file_path)
     *     source_name = path.name                        # Example: &quot;report.md&quot;
     *     file_ext = path.suffix.lstrip(&quot;.&quot;).lower()     # Example: &quot;md&quot; (lowercase, without a leading dot)
     *     # 1. Create a session attachment upload task (POST /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks)
     *     create_resp = openapi_client.create_attachments_upload_task(
     *         session_id=session_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *         },
     *     )
     *     upload_task = create_resp[&quot;data&quot;]
     *     file_id = upload_task[&quot;fileId&quot;]
     *     workspace_path = upload_task[&quot;workspacePath&quot;]
     *     # 2. Upload the file directly to OSS via multipart/form-data before expiresAt (no OpenAPI signature headers required)
     *     # Note: All fields in formFields must be submitted exactly as they are and placed before the file field (the default data + files order in requests meets this requirement)
     *     with path.open(&quot;rb&quot;) as file_obj:
     *         oss_resp = requests.post(
     *             upload_task[&quot;uploadUrl&quot;],
     *             data=upload_task[&quot;formFields&quot;],
     *             files={&quot;file&quot;: (source_name, file_obj, &quot;application/octet-stream&quot;)},
     *             timeout=60,
     *         )
     *     if oss_resp.status_code not in (200, 204):
     *         raise RuntimeError(f&quot;OSS form upload failed: HTTP {oss_resp.status_code}, {oss_resp.text}&quot;)
     *     # 3. Confirm that the attachment upload is complete and written to the session workspace (PUT /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks/{fileId}/finish)
     *     openapi_client.finish_attachments_upload_task(
     *         session_id=session_id,
     *         file_id=file_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *             &quot;workspacePath&quot;: workspace_path,
     *         },
     *     )
     *     # 4. Send a message with attachments and consume the SSE event stream (POST /openapi/v1/agent/sessions/{sessionId}/messages)
     *     sse_events = openapi_client.send_message(
     *         session_id=session_id,
     *         body={
     *             &quot;type&quot;: &quot;MESSAGE&quot;,
     *             &quot;content&quot;: prompt,
     *             &quot;attachments&quot;: [
     *                 {
     *                     &quot;fileId&quot;: file_id,
     *                     &quot;sourceName&quot;: source_name,
     *                     &quot;fileExtension&quot;: file_ext,
     *                     &quot;workspacePath&quot;: workspace_path,
     *                 }
     *             ],
     *         },
     *     )
     *     for event in sse_events:
     *         if event[&quot;type&quot;] in (&quot;TEXT_MESSAGE_CONTENT&quot;, &quot;TEXT_MESSAGE_CHUNK&quot;):
     *             print(event.get(&quot;delta&quot;, &quot;&quot;), end=&quot;&quot;, flush=True)
     *         elif event[&quot;type&quot;] == &quot;RUN_ERROR&quot;:
     *             raise RuntimeError(f&quot;Execution error: {event.get(\\&quot;code\\&quot;)} - {event.get(\\&quot;message\\&quot;)}&quot;)
     *         elif event[&quot;type&quot;] == &quot;RUN_FINISHED&quot;:
     *             # If outcome.type is &quot;success&quot;, the execution is complete. If it is &quot;interrupt&quot;, continue replying according to the interrupt protocol.
     *             break
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Completes a session attachment upload task.</p>
     * 
     * @param request FinishAttachmentsUploadTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return FinishAttachmentsUploadTaskResponse
     */
    public FinishAttachmentsUploadTaskResponse finishAttachmentsUploadTaskWithOptions(String sessionId, String fileId, FinishAttachmentsUploadTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fileExtension)) {
            body.put("fileExtension", request.fileExtension);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceName)) {
            body.put("sourceName", request.sourceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspacePath)) {
            body.put("workspacePath", request.workspacePath);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FinishAttachmentsUploadTask"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + "/attachments/upload-tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(fileId) + "/finish"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FinishAttachmentsUploadTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Confirms that a single attachment for a specified session has been uploaded to Object Storage Service (OSS) and written to the session workspace. To send a file to a session, you must complete CreateAttachmentsUploadTask, OSS form-based direct upload, and SendMessage in sequence.</p>
     * <h3>Attachment upload limits</h3>
     * <p>The default configurations for session attachment uploads are as follows. The actual limits are subject to the effective server-side configuration.</p>
     * <ul>
     * <li><strong>Supported image formats (lowercase extensions without a leading dot)</strong>: <code>jpg</code>, <code>jpeg</code>, <code>png</code>, <code>bmp</code>, and <code>webp</code>.</li>
     * <li><strong>Supported document and compressed archive formats (lowercase extensions without a leading dot)</strong>:<ul>
     * <li>Text documents: <code>md</code>, <code>markdown</code>, <code>pdf</code>, <code>doc</code>, <code>docx</code>, <code>dot</code>, <code>dotx</code>, <code>docm</code>, <code>dotm</code>, <code>rtf</code>, and <code>odt</code>.</li>
     * <li>Spreadsheet data: <code>xls</code>, <code>xlsx</code>, <code>xlsm</code>, <code>csv</code>, and <code>tsv</code>.</li>
     * <li>Presentations: <code>ppt</code>, <code>pptx</code>, <code>potx</code>, <code>pptm</code>, <code>potm</code>, and <code>ppsm</code>.</li>
     * <li>Compressed archives: <code>zip</code>, <code>tar</code>, <code>gz</code>, <code>tgz</code>, <code>bz2</code>, and <code>xz</code>.</li>
     * </ul>
     * </li>
     * <li><strong>Maximum size of a single file</strong>: <code>100 MB</code> (<code>104,857,600</code> bytes).</li>
     * <li><strong>Maximum number of attachments per session message</strong>: A single message can contain up to <strong>5 images</strong> and <strong>3 documents or compressed archive files</strong>.</li>
     * </ul>
     * <h3>Orchestration flow for session file upload and sending</h3>
     * <p>To send a local file to a session and trigger processing, follow these four steps in order. Perform Steps 1 to 3 for each file to be sent. If you want to send multiple files in a single message, you can include all confirmed files in the <code>attachments</code> array in Step 4.</p>
     * <ol>
     * <li><strong>Create an upload task (<code>CreateAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, the original file name <code>sourceName</code>, and the lowercase file extension without a leading dot <code>fileExtension</code> to obtain the <code>fileId</code>, <code>workspacePath</code>, <code>uploadUrl</code>, <code>formFields</code>, and <code>expiresAt</code>. If the file extension is not allowed, the API operation directly returns HTTP <code>400</code> (<code>InvalidParameter.FileExtensionNotAllowed</code>).</li>
     * <li><strong>Upload the file directly to OSS (<code>HTTP POST uploadUrl</code>)</strong>: Before <code>expiresAt</code> expires, send a <code>multipart/form-data</code> form upload request to <code>uploadUrl</code>. You must submit all signature key-value pairs in <code>formFields</code> as form fields exactly as they are, and place them before the binary file field <code>file</code>. This request is sent directly to OSS and does not carry Alibaba Cloud OpenAPI signature headers. A successful upload returns HTTP <code>200</code> or <code>204</code>. If the maximum size of a single file is exceeded, OSS returns HTTP <code>400</code>.</li>
     * <li><strong>Confirm upload completion (<code>FinishAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, <code>fileId</code>, and the <code>sourceName</code>, <code>fileExtension</code>, and <code>workspacePath</code> that are consistent with those in Step 1 to confirm that the file has been written to the session workspace. You cannot reference the attachment in a message before completing this step.</li>
     * <li><strong>Send a message with attachments (<code>SendMessage</code>)</strong>: Pass the <code>fileId</code>, <code>sourceName</code>, <code>fileExtension</code>, <code>workspacePath</code>, and message text <code>content</code> in the <code>attachments</code> list, and consume the execution progress and results through the Server-Sent Events (SSE) event stream. If the number of attachments in a single message exceeds the limit, HTTP <code>429</code> <code>QuotaExceeded.AttachmentCount</code> is returned.</li>
     * </ol>
     * <pre><code class="language-python">from pathlib import Path
     * import requests
     * def send_file_to_session(openapi_client, session_id: str, local_file_path: str, prompt: str) -&gt; None:
     *     path = Path(local_file_path)
     *     source_name = path.name                        # Example: &quot;report.md&quot;
     *     file_ext = path.suffix.lstrip(&quot;.&quot;).lower()     # Example: &quot;md&quot; (lowercase, without a leading dot)
     *     # 1. Create a session attachment upload task (POST /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks)
     *     create_resp = openapi_client.create_attachments_upload_task(
     *         session_id=session_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *         },
     *     )
     *     upload_task = create_resp[&quot;data&quot;]
     *     file_id = upload_task[&quot;fileId&quot;]
     *     workspace_path = upload_task[&quot;workspacePath&quot;]
     *     # 2. Upload the file directly to OSS via multipart/form-data before expiresAt (no OpenAPI signature headers required)
     *     # Note: All fields in formFields must be submitted exactly as they are and placed before the file field (the default data + files order in requests meets this requirement)
     *     with path.open(&quot;rb&quot;) as file_obj:
     *         oss_resp = requests.post(
     *             upload_task[&quot;uploadUrl&quot;],
     *             data=upload_task[&quot;formFields&quot;],
     *             files={&quot;file&quot;: (source_name, file_obj, &quot;application/octet-stream&quot;)},
     *             timeout=60,
     *         )
     *     if oss_resp.status_code not in (200, 204):
     *         raise RuntimeError(f&quot;OSS form upload failed: HTTP {oss_resp.status_code}, {oss_resp.text}&quot;)
     *     # 3. Confirm that the attachment upload is complete and written to the session workspace (PUT /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks/{fileId}/finish)
     *     openapi_client.finish_attachments_upload_task(
     *         session_id=session_id,
     *         file_id=file_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *             &quot;workspacePath&quot;: workspace_path,
     *         },
     *     )
     *     # 4. Send a message with attachments and consume the SSE event stream (POST /openapi/v1/agent/sessions/{sessionId}/messages)
     *     sse_events = openapi_client.send_message(
     *         session_id=session_id,
     *         body={
     *             &quot;type&quot;: &quot;MESSAGE&quot;,
     *             &quot;content&quot;: prompt,
     *             &quot;attachments&quot;: [
     *                 {
     *                     &quot;fileId&quot;: file_id,
     *                     &quot;sourceName&quot;: source_name,
     *                     &quot;fileExtension&quot;: file_ext,
     *                     &quot;workspacePath&quot;: workspace_path,
     *                 }
     *             ],
     *         },
     *     )
     *     for event in sse_events:
     *         if event[&quot;type&quot;] in (&quot;TEXT_MESSAGE_CONTENT&quot;, &quot;TEXT_MESSAGE_CHUNK&quot;):
     *             print(event.get(&quot;delta&quot;, &quot;&quot;), end=&quot;&quot;, flush=True)
     *         elif event[&quot;type&quot;] == &quot;RUN_ERROR&quot;:
     *             raise RuntimeError(f&quot;Execution error: {event.get(\\&quot;code\\&quot;)} - {event.get(\\&quot;message\\&quot;)}&quot;)
     *         elif event[&quot;type&quot;] == &quot;RUN_FINISHED&quot;:
     *             # If outcome.type is &quot;success&quot;, the execution is complete. If it is &quot;interrupt&quot;, continue replying according to the interrupt protocol.
     *             break
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Completes a session attachment upload task.</p>
     * 
     * @param request FinishAttachmentsUploadTaskRequest
     * @return FinishAttachmentsUploadTaskResponse
     */
    public FinishAttachmentsUploadTaskResponse finishAttachmentsUploadTask(String sessionId, String fileId, FinishAttachmentsUploadTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.finishAttachmentsUploadTaskWithOptions(sessionId, fileId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a temporary HTTPS download link for a specified scheduled job artifact. You can first query scheduled jobs and their artifact information by calling ListAuthorizedJobSchedules and ListJobScheduleArtifacts, and then call this operation to obtain the temporary download link. The link is valid until the time specified by expiresAt.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the download link for a scheduled job artifact.</p>
     * 
     * @param request GetJobWorkspaceFileUrlRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetJobWorkspaceFileUrlResponse
     */
    public GetJobWorkspaceFileUrlResponse getJobWorkspaceFileUrlWithOptions(String jobScheduleId, String jobExecutionId, GetJobWorkspaceFileUrlRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.path)) {
            query.put("path", request.path);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetJobWorkspaceFileUrl"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/job-schedules/" + com.aliyun.openapiutil.Client.getEncodeParam(jobScheduleId) + "/executions/" + com.aliyun.openapiutil.Client.getEncodeParam(jobExecutionId) + "/workspace/files/download-url"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetJobWorkspaceFileUrlResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a temporary HTTPS download link for a specified scheduled job artifact. You can first query scheduled jobs and their artifact information by calling ListAuthorizedJobSchedules and ListJobScheduleArtifacts, and then call this operation to obtain the temporary download link. The link is valid until the time specified by expiresAt.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the download link for a scheduled job artifact.</p>
     * 
     * @param request GetJobWorkspaceFileUrlRequest
     * @return GetJobWorkspaceFileUrlResponse
     */
    public GetJobWorkspaceFileUrlResponse getJobWorkspaceFileUrl(String jobScheduleId, String jobExecutionId, GetJobWorkspaceFileUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getJobWorkspaceFileUrlWithOptions(jobScheduleId, jobExecutionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the read-only mode switch for the current account. The switch is enabled by default if not configured.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the read-only mode.</p>
     * 
     * @param request GetReadonlyModeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetReadonlyModeResponse
     */
    public GetReadonlyModeResponse getReadonlyModeWithOptions(GetReadonlyModeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetReadonlyMode"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/user/configs/readonly"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetReadonlyModeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the read-only mode switch for the current account. The switch is enabled by default if not configured.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the read-only mode.</p>
     * 
     * @param request GetReadonlyModeRequest
     * @return GetReadonlyModeResponse
     */
    public GetReadonlyModeResponse getReadonlyMode(GetReadonlyModeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getReadonlyModeWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the status and interrupt information of a specified run.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a run.</p>
     * 
     * @param request GetRunRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRunResponse
     */
    public GetRunResponse getRunWithOptions(String sessionId, String runId, GetRunRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRun"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + "/runs/" + com.aliyun.openapiutil.Client.getEncodeParam(runId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRunResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the status and interrupt information of a specified run.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a run.</p>
     * 
     * @param request GetRunRequest
     * @return GetRunResponse
     */
    public GetRunResponse getRun(String sessionId, String runId, GetRunRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRunWithOptions(sessionId, runId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the title, status, pinning information, and the ID and status of the most recent run of a specified session.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a session.</p>
     * 
     * @param request GetSessionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSessionResponse
     */
    public GetSessionResponse getSessionWithOptions(String sessionId, GetSessionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSession"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSessionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the title, status, pinning information, and the ID and status of the most recent run of a specified session.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a session.</p>
     * 
     * @param request GetSessionRequest
     * @return GetSessionResponse
     */
    public GetSessionResponse getSession(String sessionId, GetSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSessionWithOptions(sessionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a temporary HTTPS download link for a specified session workspace file. The path is obtained from the file paths returned by ListWorkspaceFiles, and the link is valid until the time specified by expiresAt.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the download link for a session workspace file.</p>
     * 
     * @param request GetWorkspaceFileUrlRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetWorkspaceFileUrlResponse
     */
    public GetWorkspaceFileUrlResponse getWorkspaceFileUrlWithOptions(String sessionId, GetWorkspaceFileUrlRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.path)) {
            query.put("path", request.path);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetWorkspaceFileUrl"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + "/workspace/files/download-url"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetWorkspaceFileUrlResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a temporary HTTPS download link for a specified session workspace file. The path is obtained from the file paths returned by ListWorkspaceFiles, and the link is valid until the time specified by expiresAt.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the download link for a session workspace file.</p>
     * 
     * @param request GetWorkspaceFileUrlRequest
     * @return GetWorkspaceFileUrlResponse
     */
    public GetWorkspaceFileUrlResponse getWorkspaceFileUrl(String sessionId, GetWorkspaceFileUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getWorkspaceFileUrlWithOptions(sessionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query on the list of artifact files generated in regular sessions associated with the current identity. Supports filtering by file type and file name substring. Results are sorted in descending order by file modification time. After obtaining the sessionId and path of a returned entry, you can call GetWorkspaceFileUrl to obtain a temporary download URL.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists session artifacts.</p>
     * 
     * @param request ListArtifactsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListArtifactsResponse
     */
    public ListArtifactsResponse listArtifactsWithOptions(ListArtifactsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fileTypes)) {
            query.put("fileTypes", request.fileTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListArtifacts"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/artifacts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListArtifactsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query on the list of artifact files generated in regular sessions associated with the current identity. Supports filtering by file type and file name substring. Results are sorted in descending order by file modification time. After obtaining the sessionId and path of a returned entry, you can call GetWorkspaceFileUrl to obtain a temporary download URL.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists session artifacts.</p>
     * 
     * @param request ListArtifactsRequest
     * @return ListArtifactsResponse
     */
    public ListArtifactsResponse listArtifacts(ListArtifactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listArtifactsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query of the scheduled nodes for which the current identity has the artifact viewing permission (openagent:ListJobScheduleArtifacts) and that contain at least one valid artifact record. The list includes both enabled and disabled nodes. After you obtain the jobScheduleId, you can invoke ListJobScheduleArtifacts to query the artifact files of the scheduled node.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the scheduled tasks with artifact permissions.</p>
     * 
     * @param request ListAuthorizedJobSchedulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAuthorizedJobSchedulesResponse
     */
    public ListAuthorizedJobSchedulesResponse listAuthorizedJobSchedulesWithOptions(ListAuthorizedJobSchedulesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAuthorizedJobSchedules"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/authorized-job-schedules"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAuthorizedJobSchedulesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query of the scheduled nodes for which the current identity has the artifact viewing permission (openagent:ListJobScheduleArtifacts) and that contain at least one valid artifact record. The list includes both enabled and disabled nodes. After you obtain the jobScheduleId, you can invoke ListJobScheduleArtifacts to query the artifact files of the scheduled node.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the scheduled tasks with artifact permissions.</p>
     * 
     * @param request ListAuthorizedJobSchedulesRequest
     * @return ListAuthorizedJobSchedulesResponse
     */
    public ListAuthorizedJobSchedulesResponse listAuthorizedJobSchedules(ListAuthorizedJobSchedulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAuthorizedJobSchedulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for the list of artifact files generated across all executions of the specified scheduled task. Supports filtering by file category and literal substring of the file name. The results are sorted in descending order by file modification time. You can call ListAuthorizedJobSchedules to obtain a jobScheduleId with artifact viewing permissions, and then pass it to this operation to query the artifact details under the task.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the artifacts of a scheduled task.</p>
     * 
     * @param request ListJobScheduleArtifactsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListJobScheduleArtifactsResponse
     */
    public ListJobScheduleArtifactsResponse listJobScheduleArtifactsWithOptions(String jobScheduleId, ListJobScheduleArtifactsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fileTypes)) {
            query.put("fileTypes", request.fileTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListJobScheduleArtifacts"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/job-schedules/" + com.aliyun.openapiutil.Client.getEncodeParam(jobScheduleId) + "/artifacts"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListJobScheduleArtifactsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for the list of artifact files generated across all executions of the specified scheduled task. Supports filtering by file category and literal substring of the file name. The results are sorted in descending order by file modification time. You can call ListAuthorizedJobSchedules to obtain a jobScheduleId with artifact viewing permissions, and then pass it to this operation to query the artifact details under the task.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the artifacts of a scheduled task.</p>
     * 
     * @param request ListJobScheduleArtifactsRequest
     * @return ListJobScheduleArtifactsResponse
     */
    public ListJobScheduleArtifactsResponse listJobScheduleArtifacts(String jobScheduleId, ListJobScheduleArtifactsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listJobScheduleArtifactsWithOptions(jobScheduleId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query on the message timeline of a specified session. Use the returned nextToken for paging to retrieve the next page.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists messages.</p>
     * 
     * @param request ListMessagesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMessagesResponse
     */
    public ListMessagesResponse listMessagesWithOptions(String sessionId, ListMessagesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runId)) {
            query.put("runId", request.runId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMessages"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + "/messages"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMessagesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query on the message timeline of a specified session. Use the returned nextToken for paging to retrieve the next page.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists messages.</p>
     * 
     * @param request ListMessagesRequest
     * @return ListMessagesResponse
     */
    public ListMessagesResponse listMessages(String sessionId, ListMessagesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMessagesWithOptions(sessionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for the list of sessions accessible to the identity used to invoke the API. Use the returned nextToken to retrieve the next page.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the sessions.</p>
     * 
     * @param request ListSessionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSessionsResponse
     */
    public ListSessionsResponse listSessionsWithOptions(ListSessionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSessions"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSessionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for the list of sessions accessible to the identity used to invoke the API. Use the returned nextToken to retrieve the next page.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the sessions.</p>
     * 
     * @param request ListSessionsRequest
     * @return ListSessionsResponse
     */
    public ListSessionsResponse listSessions(ListSessionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSessionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists files in a specified session workspace by using a paged query. Supports paging and filtering by path prefix or file type. After obtaining the file path, you can invoke GetWorkspaceFileUrl to obtain a temporary download URL.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists files in a session workspace.</p>
     * 
     * @param request ListWorkspaceFilesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListWorkspaceFilesResponse
     */
    public ListWorkspaceFilesResponse listWorkspaceFilesWithOptions(String sessionId, ListWorkspaceFilesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prefix)) {
            query.put("prefix", request.prefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListWorkspaceFiles"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + "/workspace/files"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListWorkspaceFilesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists files in a specified session workspace by using a paged query. Supports paging and filtering by path prefix or file type. After obtaining the file path, you can invoke GetWorkspaceFileUrl to obtain a temporary download URL.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists files in a session workspace.</p>
     * 
     * @param request ListWorkspaceFilesRequest
     * @return ListWorkspaceFilesResponse
     */
    public ListWorkspaceFilesResponse listWorkspaceFiles(String sessionId, ListWorkspaceFilesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listWorkspaceFilesWithOptions(sessionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Sends a message to a specified session, submits interrupt handling results, or reconnects to a specified run. Returns the run progress and results through a Server-Sent Events (SSE) stream.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends a message.</p>
     * 
     * @param request SendMessageRequest
     * @param headers SendMessageHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendMessageResponse
     */
    public SendMessageResponse sendMessageWithOptions(String sessionId, SendMessageRequest request, SendMessageHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachments)) {
            body.put("attachments", request.attachments);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.commands)) {
            body.put("commands", request.commands);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            body.put("content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelId)) {
            body.put("modelId", request.modelId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resume)) {
            body.put("resume", request.resume);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.runId)) {
            body.put("runId", request.runId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xOpenAgentIdempotencyKey)) {
            realHeaders.put("X-OpenAgent-Idempotency-Key", com.aliyun.teautil.Common.toJSONString(headers.xOpenAgentIdempotencyKey));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendMessage"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + "/messages"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "string")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendMessageResponse());
    }

    /**
     * <b>description</b> :
     * <p>Sends a message to a specified session, submits interrupt handling results, or reconnects to a specified run. Returns the run progress and results through a Server-Sent Events (SSE) stream.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends a message.</p>
     * 
     * @param request SendMessageRequest
     * @return SendMessageResponse
     */
    public SendMessageResponse sendMessage(String sessionId, SendMessageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        SendMessageHeaders headers = new SendMessageHeaders();
        return this.sendMessageWithOptions(sessionId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Enables or disables read-only mode for the current account.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the read-only mode.</p>
     * 
     * @param request UpdateReadonlyModeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateReadonlyModeResponse
     */
    public UpdateReadonlyModeResponse updateReadonlyModeWithOptions(UpdateReadonlyModeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.value)) {
            body.put("value", request.value);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateReadonlyMode"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/user/configs/readonly"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateReadonlyModeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Enables or disables read-only mode for the current account.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the read-only mode.</p>
     * 
     * @param request UpdateReadonlyModeRequest
     * @return UpdateReadonlyModeResponse
     */
    public UpdateReadonlyModeResponse updateReadonlyMode(UpdateReadonlyModeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateReadonlyModeWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the title or pinned status of a specified session. Specify at least one of the title and pinned fields. Fields that are not passed remain unchanged.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a session.</p>
     * 
     * @param request UpdateSessionRequest
     * @param headers UpdateSessionHeaders
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSessionResponse
     */
    public UpdateSessionResponse updateSessionWithOptions(String sessionId, UpdateSessionRequest request, UpdateSessionHeaders headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pinned)) {
            body.put("pinned", request.pinned);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            body.put("title", request.title);
        }

        java.util.Map<String, String> realHeaders = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(headers.commonHeaders)) {
            realHeaders = headers.commonHeaders;
        }

        if (!com.aliyun.teautil.Common.isUnset(headers.xOpenAgentIdempotencyKey)) {
            realHeaders.put("X-OpenAgent-Idempotency-Key", com.aliyun.teautil.Common.toJSONString(headers.xOpenAgentIdempotencyKey));
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", realHeaders),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSession"),
            new TeaPair("version", "2026-08-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/openapi/v1/agent/sessions/" + com.aliyun.openapiutil.Client.getEncodeParam(sessionId) + ""),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSessionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the title or pinned status of a specified session. Specify at least one of the title and pinned fields. Fields that are not passed remain unchanged.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a session.</p>
     * 
     * @param request UpdateSessionRequest
     * @return UpdateSessionResponse
     */
    public UpdateSessionResponse updateSession(String sessionId, UpdateSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        UpdateSessionHeaders headers = new UpdateSessionHeaders();
        return this.updateSessionWithOptions(sessionId, request, headers, runtime);
    }
}
