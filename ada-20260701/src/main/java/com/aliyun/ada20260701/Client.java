// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701;

import com.aliyun.tea.*;
import com.aliyun.ada20260701.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        final String __userAgentInitialEndpoint = super._endpoint;
        this._productId = "Ada";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("ada", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <b>description</b> :
     * <ul>
     * <li>Saves or clears the business system user ID mappings for members under a specified data source permission integration in batches (used to bind execution RAM roles in MaxCompute or DLF scenarios), and automatically synchronizes the mappings incrementally to the managed identity mapping table of the target database.</li>
     * <li>The request must provide either <code>IntegrationId</code> or <code>ConnectorId</code>. If <code>UserSourceId</code> is omitted, the mappings are written to the default business identity system of the current database by default.</li>
     * <li><code>Bindings</code> supports 1 to 500 records per request. Each record must provide exactly one of <code>EmployeeId</code>, <code>Email</code>, or <code>PrincipalId</code> (none or multiple are not allowed). Different entries in the same batch can use different identification methods.</li>
     * <li>When using <code>EmployeeId</code> or <code>Email</code> for identification, <code>PrincipalType</code> can be omitted (defaults to <code>User</code>). When using <code>RamRole</code>, it can only be used with <code>PrincipalId</code> for identification.</li>
     * <li>The server performs identification and uniqueness checks on the entire batch of records before writing. If any entry fails identification or is ambiguous, the entire batch is rejected, and no partial writes occur.</li>
     * <li>Omitting <code>CustomerUserId</code> or passing an empty string for a record clears the binding relationship of the member in the target business identity system.</li>
     * </ul>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *   &quot;Bindings&quot;: [
     *     {
     *       &quot;EmployeeId&quot;: &quot;084102&quot;,
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;
     *     },
     *     {
     *       &quot;Email&quot;: &quot;lisi@example.com&quot;,
     *       &quot;CustomerUserId&quot;: &quot;emp_002&quot;
     *     },
     *     {
     *       &quot;PrincipalType&quot;: &quot;User&quot;,
     *       &quot;PrincipalId&quot;: &quot;ada-1000000000000003&quot;,
     *       &quot;CustomerUserId&quot;: &quot;&quot;
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Normal response example</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;UpdatedCount&quot;: 2,
     *   &quot;ClearedCount&quot;: 1,
     *   &quot;UnchangedCount&quot;: 0,
     *   &quot;SyncResult&quot;: {
     *     &quot;Synced&quot;: true,
     *     &quot;EngineUser&quot;: &quot;&quot;,
     *     &quot;Error&quot;: &quot;&quot;
     *   },
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Saves the business identity mappings for employees in batches.</p>
     * 
     * @param tmpReq BatchSaveDataPermissionCustomerIdentitiesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchSaveDataPermissionCustomerIdentitiesResponse
     */
    public BatchSaveDataPermissionCustomerIdentitiesResponse batchSaveDataPermissionCustomerIdentitiesWithOptions(BatchSaveDataPermissionCustomerIdentitiesRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        BatchSaveDataPermissionCustomerIdentitiesShrinkRequest request = new BatchSaveDataPermissionCustomerIdentitiesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.bindings)) {
            request.bindingsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.bindings, "Bindings", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bindingsShrink)) {
            body.put("Bindings", request.bindingsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.connectorId)) {
            body.put("ConnectorId", request.connectorId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.integrationId)) {
            body.put("IntegrationId", request.integrationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userSourceId)) {
            body.put("UserSourceId", request.userSourceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchSaveDataPermissionCustomerIdentities"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchSaveDataPermissionCustomerIdentitiesResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Saves or clears the business system user ID mappings for members under a specified data source permission integration in batches (used to bind execution RAM roles in MaxCompute or DLF scenarios), and automatically synchronizes the mappings incrementally to the managed identity mapping table of the target database.</li>
     * <li>The request must provide either <code>IntegrationId</code> or <code>ConnectorId</code>. If <code>UserSourceId</code> is omitted, the mappings are written to the default business identity system of the current database by default.</li>
     * <li><code>Bindings</code> supports 1 to 500 records per request. Each record must provide exactly one of <code>EmployeeId</code>, <code>Email</code>, or <code>PrincipalId</code> (none or multiple are not allowed). Different entries in the same batch can use different identification methods.</li>
     * <li>When using <code>EmployeeId</code> or <code>Email</code> for identification, <code>PrincipalType</code> can be omitted (defaults to <code>User</code>). When using <code>RamRole</code>, it can only be used with <code>PrincipalId</code> for identification.</li>
     * <li>The server performs identification and uniqueness checks on the entire batch of records before writing. If any entry fails identification or is ambiguous, the entire batch is rejected, and no partial writes occur.</li>
     * <li>Omitting <code>CustomerUserId</code> or passing an empty string for a record clears the binding relationship of the member in the target business identity system.</li>
     * </ul>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *   &quot;Bindings&quot;: [
     *     {
     *       &quot;EmployeeId&quot;: &quot;084102&quot;,
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;
     *     },
     *     {
     *       &quot;Email&quot;: &quot;lisi@example.com&quot;,
     *       &quot;CustomerUserId&quot;: &quot;emp_002&quot;
     *     },
     *     {
     *       &quot;PrincipalType&quot;: &quot;User&quot;,
     *       &quot;PrincipalId&quot;: &quot;ada-1000000000000003&quot;,
     *       &quot;CustomerUserId&quot;: &quot;&quot;
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Normal response example</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;UpdatedCount&quot;: 2,
     *   &quot;ClearedCount&quot;: 1,
     *   &quot;UnchangedCount&quot;: 0,
     *   &quot;SyncResult&quot;: {
     *     &quot;Synced&quot;: true,
     *     &quot;EngineUser&quot;: &quot;&quot;,
     *     &quot;Error&quot;: &quot;&quot;
     *   },
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Saves the business identity mappings for employees in batches.</p>
     * 
     * @param request BatchSaveDataPermissionCustomerIdentitiesRequest
     * @return BatchSaveDataPermissionCustomerIdentitiesResponse
     */
    public BatchSaveDataPermissionCustomerIdentitiesResponse batchSaveDataPermissionCustomerIdentities(BatchSaveDataPermissionCustomerIdentitiesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchSaveDataPermissionCustomerIdentitiesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>If <code>Params._meta.promptId</code> is provided, only that turn is canceled. If omitted, the current execution of the session is canceled. To avoid affecting other turns, use the actual <code>promptId</code> obtained from the response stream instead of the request <code>Id</code>. A cancellation receipt does not mean the turn has ended, nor does it revoke external operations that have already occurred. After calling this operation, continue reading the original response stream or resume reading through <code>LoadAgentSession</code> to confirm the desired state of the target turn. Disconnecting the stream connection cannot replace a cancellation request.</p>
     * 
     * <b>summary</b> : 
     * <p>Stops a session execution or cancels a specified turn.</p>
     * 
     * @param tmpReq CancelAgentSessionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelAgentSessionResponse
     */
    public CancelAgentSessionResponse cancelAgentSessionWithOptions(CancelAgentSessionRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CancelAgentSessionShrinkRequest request = new CancelAgentSessionShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.params)) {
            request.paramsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.params, "Params", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jsonrpc)) {
            body.put("Jsonrpc", request.jsonrpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramsShrink)) {
            body.put("Params", request.paramsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelAgentSession"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelAgentSessionResponse());
    }

    /**
     * <b>description</b> :
     * <p>If <code>Params._meta.promptId</code> is provided, only that turn is canceled. If omitted, the current execution of the session is canceled. To avoid affecting other turns, use the actual <code>promptId</code> obtained from the response stream instead of the request <code>Id</code>. A cancellation receipt does not mean the turn has ended, nor does it revoke external operations that have already occurred. After calling this operation, continue reading the original response stream or resume reading through <code>LoadAgentSession</code> to confirm the desired state of the target turn. Disconnecting the stream connection cannot replace a cancellation request.</p>
     * 
     * <b>summary</b> : 
     * <p>Stops a session execution or cancels a specified turn.</p>
     * 
     * @param request CancelAgentSessionRequest
     * @return CancelAgentSessionResponse
     */
    public CancelAgentSessionResponse cancelAgentSession(CancelAgentSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.cancelAgentSessionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Permission rules:<ul>
     * <li>Users who invoke this operation with <code>OWNER</code> or <code>EDIT</code> permissions can cancel the query execute for this dashboard.</li>
     * <li>Users who invoke this operation with only <code>READ</code> permissions can only cancel the query execute that they initiated in the current published version (<code>PublishedVersion</code>). Querying or canceling the execute records of other users or non-published versions returns <code>404 Execution.NotFound</code>.</li>
     * <li>Returns <code>403 Forbidden.Dashboard</code> if the user has no access permissions to the dashboard.</li>
     * </ul>
     * </li>
     * <li>Cancellation results:<ul>
     * <li>Returns <code>Status: &quot;CANCELLED&quot;</code> if the job is still in the queue and has been directly marked as canceled locally.</li>
     * <li>Returns <code>Status: &quot;CANCELLING&quot;</code> if the cancellation request is accepted but the stop is not yet confirmed. This includes cases where a cancellation instruction has been sent to the upstream data source, the job has entered the result writing phase, or the queue status is undergoing concurrent transitions. You can use <code>GetDashboardExecution</code> to check the final status.</li>
     * <li>Returns <code>Status: &quot;ALREADY_FINISHED&quot;</code> if the job reached a desired state (succeeded or failed) before cancellation.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Cancels a running dashboard query job.</p>
     * 
     * @param request CancelDashboardExecutionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelDashboardExecutionResponse
     */
    public CancelDashboardExecutionResponse cancelDashboardExecutionWithOptions(CancelDashboardExecutionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dashboardId)) {
            body.put("DashboardId", request.dashboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executionId)) {
            body.put("ExecutionId", request.executionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelDashboardExecution"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelDashboardExecutionResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Permission rules:<ul>
     * <li>Users who invoke this operation with <code>OWNER</code> or <code>EDIT</code> permissions can cancel the query execute for this dashboard.</li>
     * <li>Users who invoke this operation with only <code>READ</code> permissions can only cancel the query execute that they initiated in the current published version (<code>PublishedVersion</code>). Querying or canceling the execute records of other users or non-published versions returns <code>404 Execution.NotFound</code>.</li>
     * <li>Returns <code>403 Forbidden.Dashboard</code> if the user has no access permissions to the dashboard.</li>
     * </ul>
     * </li>
     * <li>Cancellation results:<ul>
     * <li>Returns <code>Status: &quot;CANCELLED&quot;</code> if the job is still in the queue and has been directly marked as canceled locally.</li>
     * <li>Returns <code>Status: &quot;CANCELLING&quot;</code> if the cancellation request is accepted but the stop is not yet confirmed. This includes cases where a cancellation instruction has been sent to the upstream data source, the job has entered the result writing phase, or the queue status is undergoing concurrent transitions. You can use <code>GetDashboardExecution</code> to check the final status.</li>
     * <li>Returns <code>Status: &quot;ALREADY_FINISHED&quot;</code> if the job reached a desired state (succeeded or failed) before cancellation.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Cancels a running dashboard query job.</p>
     * 
     * @param request CancelDashboardExecutionRequest
     * @return CancelDashboardExecutionResponse
     */
    public CancelDashboardExecutionResponse cancelDashboardExecution(CancelDashboardExecutionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.cancelDashboardExecutionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Cancels fully managed embodied operator tasks that have not reached the desired state for the current tenant.</li>
     * <li>Strictly enforces tenant isolation. Returns <code>404 ResourceNotFound</code> if the task does not exist or does not belong to the current Alibaba Cloud account.</li>
     * <li>Tasks in the desired state (<code>succeeded</code>, <code>failed</code>, or <code>cancelled</code>) cannot be canceled. The API returns <code>409 EmbodiedOperator.OperationConflict</code>.</li>
     * <li>When a cancellation is initiated for an active task, the API returns <code>CancelRequested: true</code>. The <code>State</code> typically changes to <code>cancelling</code>, which only indicates that the cancellation request is accepted and does not mean that the remote execution has stopped immediately. Poll <code>GetEmbodiedOperatorTask</code> to confirm the desired state.</li>
     * <li>Repeated cancellation calls for a task already in the <code>cancelling</code> state are idempotent and return the current state.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Cancels an operator task.</p>
     * 
     * @param request CancelEmbodiedOperatorTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelEmbodiedOperatorTaskResponse
     */
    public CancelEmbodiedOperatorTaskResponse cancelEmbodiedOperatorTaskWithOptions(CancelEmbodiedOperatorTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            body.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelEmbodiedOperatorTask"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelEmbodiedOperatorTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Cancels fully managed embodied operator tasks that have not reached the desired state for the current tenant.</li>
     * <li>Strictly enforces tenant isolation. Returns <code>404 ResourceNotFound</code> if the task does not exist or does not belong to the current Alibaba Cloud account.</li>
     * <li>Tasks in the desired state (<code>succeeded</code>, <code>failed</code>, or <code>cancelled</code>) cannot be canceled. The API returns <code>409 EmbodiedOperator.OperationConflict</code>.</li>
     * <li>When a cancellation is initiated for an active task, the API returns <code>CancelRequested: true</code>. The <code>State</code> typically changes to <code>cancelling</code>, which only indicates that the cancellation request is accepted and does not mean that the remote execution has stopped immediately. Poll <code>GetEmbodiedOperatorTask</code> to confirm the desired state.</li>
     * <li>Repeated cancellation calls for a task already in the <code>cancelling</code> state are idempotent and return the current state.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Cancels an operator task.</p>
     * 
     * @param request CancelEmbodiedOperatorTaskRequest
     * @return CancelEmbodiedOperatorTaskResponse
     */
    public CancelEmbodiedOperatorTaskResponse cancelEmbodiedOperatorTask(CancelEmbodiedOperatorTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.cancelEmbodiedOperatorTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><code>Name</code> is the unique identifier of the agent within the current tenant. It can only contain English letters, digits, underscores, and hyphens, and must be 1 to 128 characters in length. It cannot be modified after creation.</li>
     * <li>Each agent can be bound to only one knowledge base.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an agent.</p>
     * 
     * @param request CreateAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAgentResponse
     */
    public CreateAgentResponse createAgentWithOptions(CreateAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("DisplayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeBases)) {
            body.put("KnowledgeBases", request.knowledgeBases);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skills)) {
            body.put("Skills", request.skills);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.systemPrompt)) {
            body.put("SystemPrompt", request.systemPrompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tools)) {
            body.put("Tools", request.tools);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.visibility)) {
            body.put("Visibility", request.visibility);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAgent"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAgentResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><code>Name</code> is the unique identifier of the agent within the current tenant. It can only contain English letters, digits, underscores, and hyphens, and must be 1 to 128 characters in length. It cannot be modified after creation.</li>
     * <li>Each agent can be bound to only one knowledge base.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an agent.</p>
     * 
     * @param request CreateAgentRequest
     * @return CreateAgentResponse
     */
    public CreateAgentResponse createAgent(CreateAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAgentWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, obtain the name of an agent accessible to the current identity. After the session is created, save <code>JsonRpcResponse.result.sessionId</code> and use it as <code>Params.sessionId</code> for subsequent operations such as <code>PromptAgentSession</code> and <code>LoadAgentSession</code>.
     * You can set the approval mode during creation. If omitted, the mode defaults to <code>default</code>. The availability of <code>yolo</code> depends on the target agent. An error is returned if it is not supported. This mode does not change the caller\&quot;s permissions or replace business Q&amp;A. To retry the same creation request, reuse the same <code>clientToken</code> and the same business parameters.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a text session for a specified agent and obtains the session ID required for subsequent calls.</p>
     * 
     * @param tmpReq CreateAgentSessionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAgentSessionResponse
     */
    public CreateAgentSessionResponse createAgentSessionWithOptions(CreateAgentSessionRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateAgentSessionShrinkRequest request = new CreateAgentSessionShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.params)) {
            request.paramsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.params, "Params", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jsonrpc)) {
            body.put("Jsonrpc", request.jsonrpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramsShrink)) {
            body.put("Params", request.paramsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAgentSession"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAgentSessionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, obtain the name of an agent accessible to the current identity. After the session is created, save <code>JsonRpcResponse.result.sessionId</code> and use it as <code>Params.sessionId</code> for subsequent operations such as <code>PromptAgentSession</code> and <code>LoadAgentSession</code>.
     * You can set the approval mode during creation. If omitted, the mode defaults to <code>default</code>. The availability of <code>yolo</code> depends on the target agent. An error is returned if it is not supported. This mode does not change the caller\&quot;s permissions or replace business Q&amp;A. To retry the same creation request, reuse the same <code>clientToken</code> and the same business parameters.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a text session for a specified agent and obtains the session ID required for subsequent calls.</p>
     * 
     * @param request CreateAgentSessionRequest
     * @return CreateAgentSessionResponse
     */
    public CreateAgentSessionResponse createAgentSession(CreateAgentSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAgentSessionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You must specify either Source or SourceUploadId, but not both. To use the upload method, first call CreateDashboardSourceUpload to obtain a ticket and upload the envelope JSON (<code>{&quot;source&quot;: {...}, &quot;filterValues&quot;?: {...}}</code>), and then pass SourceUploadId.</li>
     * <li>If the uploaded envelope already contains filterValues, do not pass FilterValues again in the request. If FilterValues is omitted, the server automatically populates it with the default filter values from the descriptor object.</li>
     * <li>Title and Description are persisted in the dashboard body and overwrite the fields with the same names in Source.descriptor.metadata. CommitMessage similarly overwrites descriptor.commitMessage. To modify metadata later, call UpdateDashboard.</li>
     * <li>Name must be unique within the current tenant. If Name is not provided, the server uses the generated DashboardId by default.</li>
     * <li>Repeated calls using the same SourceUploadId are idempotent and return the same dashboard and initial version.</li>
     * <li>Creation does not automatically publish the dashboard or execute queries. To publish the dashboard, first execute and automatically pin the required query results (ExecuteDashboardQueries(AutoPin=true) → poll GetDashboardExecution until Status=SUCCEEDED and AutoPinStatus=PINNED), and then call PublishDashboardVersion.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a dashboard and saves the initial version.</p>
     * 
     * @param request CreateDashboardRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDashboardResponse
     */
    public CreateDashboardResponse createDashboardWithOptions(CreateDashboardRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commitMessage)) {
            body.put("CommitMessage", request.commitMessage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterValues)) {
            body.put("FilterValues", request.filterValues);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("Source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceUploadId)) {
            body.put("SourceUploadId", request.sourceUploadId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            body.put("Title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDashboard"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDashboardResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You must specify either Source or SourceUploadId, but not both. To use the upload method, first call CreateDashboardSourceUpload to obtain a ticket and upload the envelope JSON (<code>{&quot;source&quot;: {...}, &quot;filterValues&quot;?: {...}}</code>), and then pass SourceUploadId.</li>
     * <li>If the uploaded envelope already contains filterValues, do not pass FilterValues again in the request. If FilterValues is omitted, the server automatically populates it with the default filter values from the descriptor object.</li>
     * <li>Title and Description are persisted in the dashboard body and overwrite the fields with the same names in Source.descriptor.metadata. CommitMessage similarly overwrites descriptor.commitMessage. To modify metadata later, call UpdateDashboard.</li>
     * <li>Name must be unique within the current tenant. If Name is not provided, the server uses the generated DashboardId by default.</li>
     * <li>Repeated calls using the same SourceUploadId are idempotent and return the same dashboard and initial version.</li>
     * <li>Creation does not automatically publish the dashboard or execute queries. To publish the dashboard, first execute and automatically pin the required query results (ExecuteDashboardQueries(AutoPin=true) → poll GetDashboardExecution until Status=SUCCEEDED and AutoPinStatus=PINNED), and then call PublishDashboardVersion.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a dashboard and saves the initial version.</p>
     * 
     * @param request CreateDashboardRequest
     * @return CreateDashboardResponse
     */
    public CreateDashboardResponse createDashboard(CreateDashboardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDashboardWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>If the dashboard authoring source is large or needs to be uploaded through Object Storage Service (OSS) as an intermediary, call this operation first to obtain an upload ticket (valid for 15 minutes). Then, use an HTTP POST request with multipart/form-data to upload the envelope JSON file according to the returned FormFields and UploadUrl. Finally, pass the UploadId to the SourceUploadId parameter of CreateDashboard or UpdateDashboard.</li>
     * <li>The uploaded file content must be a UTF-8 encoded JSON object envelope: <code>{&quot;source&quot;: {...}, &quot;filterValues&quot;?: {...}}</code>. The actual byte length must strictly match the SizeBytes value passed in the request (1 byte to 2 MiB).</li>
     * <li>UploadUrl, FormFields, and UploadId contain temporary authorization credentials and can only be used by the current caller within the validity period. Keep them secure, do not log them, and do not disclose them to third parties.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a temporary upload ticket for dashboard authoring source.</p>
     * 
     * @param request CreateDashboardSourceUploadRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDashboardSourceUploadResponse
     */
    public CreateDashboardSourceUploadResponse createDashboardSourceUploadWithOptions(CreateDashboardSourceUploadRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endpoint)) {
            body.put("Endpoint", request.endpoint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.purpose)) {
            body.put("Purpose", request.purpose);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sizeBytes)) {
            body.put("SizeBytes", request.sizeBytes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDashboardSourceUpload"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDashboardSourceUploadResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>If the dashboard authoring source is large or needs to be uploaded through Object Storage Service (OSS) as an intermediary, call this operation first to obtain an upload ticket (valid for 15 minutes). Then, use an HTTP POST request with multipart/form-data to upload the envelope JSON file according to the returned FormFields and UploadUrl. Finally, pass the UploadId to the SourceUploadId parameter of CreateDashboard or UpdateDashboard.</li>
     * <li>The uploaded file content must be a UTF-8 encoded JSON object envelope: <code>{&quot;source&quot;: {...}, &quot;filterValues&quot;?: {...}}</code>. The actual byte length must strictly match the SizeBytes value passed in the request (1 byte to 2 MiB).</li>
     * <li>UploadUrl, FormFields, and UploadId contain temporary authorization credentials and can only be used by the current caller within the validity period. Keep them secure, do not log them, and do not disclose them to third parties.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a temporary upload ticket for dashboard authoring source.</p>
     * 
     * @param request CreateDashboardSourceUploadRequest
     * @return CreateDashboardSourceUploadResponse
     */
    public CreateDashboardSourceUploadResponse createDashboardSourceUpload(CreateDashboardSourceUploadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDashboardSourceUploadWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Creation rules:<ul>
     * <li><code>Name</code> must be unique within the current tenant and cannot be the same as an official skill.</li>
     * <li><code>Description</code> and <code>Metadata</code> are required. <code>Metadata</code> must contain one and only one valid content source. Different sources cannot be mixed.</li>
     * <li>After the skill is created, you can modify it by calling <code>UpdateSkill</code>.</li>
     * </ul>
     * </li>
     * <li>Content sources:<ul>
     * <li><code>skillMd</code>: Directly enter the Markdown body. No YAML front matter is required. Use <code>Name</code> and <code>Description</code> for the name and description respectively.</li>
     * <li><code>transitId</code>: Upload and confirm a ZIP file through Transit. The call sequence is as follows:<ol>
     * <li>Call <code>CreateTransitUploadPolicy</code> and pass in <code>FileShowName</code> to obtain <code>TransitId</code>, <code>FilePath</code>, and <code>PolicyInfo</code>.</li>
     * <li>Use <code>PolicyInfo</code> and <code>FilePath</code> to upload the ZIP file to Object Storage Service (OSS).</li>
     * <li>Call <code>ConfirmTransitUpload</code> and pass in <code>TransitId</code>. Proceed with creation only if <code>Confirmed=true</code> is returned.</li>
     * <li>Call <code>CreateSkill</code> and pass the confirmed <code>TransitId</code> in <code>Metadata.transitId</code>.</li>
     * </ol>
     * </li>
     * <li><code>bundleUrl</code>: Pass in a public HTTPS ZIP direct link. The platform downloads and saves it as an artifact. The original URL is not saved or echoed.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a skill.</p>
     * 
     * @param request CreateSkillRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSkillResponse
     */
    public CreateSkillResponse createSkillWithOptions(CreateSkillRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("DisplayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metadata)) {
            body.put("Metadata", request.metadata);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.visibility)) {
            body.put("Visibility", request.visibility);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSkill"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSkillResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Creation rules:<ul>
     * <li><code>Name</code> must be unique within the current tenant and cannot be the same as an official skill.</li>
     * <li><code>Description</code> and <code>Metadata</code> are required. <code>Metadata</code> must contain one and only one valid content source. Different sources cannot be mixed.</li>
     * <li>After the skill is created, you can modify it by calling <code>UpdateSkill</code>.</li>
     * </ul>
     * </li>
     * <li>Content sources:<ul>
     * <li><code>skillMd</code>: Directly enter the Markdown body. No YAML front matter is required. Use <code>Name</code> and <code>Description</code> for the name and description respectively.</li>
     * <li><code>transitId</code>: Upload and confirm a ZIP file through Transit. The call sequence is as follows:<ol>
     * <li>Call <code>CreateTransitUploadPolicy</code> and pass in <code>FileShowName</code> to obtain <code>TransitId</code>, <code>FilePath</code>, and <code>PolicyInfo</code>.</li>
     * <li>Use <code>PolicyInfo</code> and <code>FilePath</code> to upload the ZIP file to Object Storage Service (OSS).</li>
     * <li>Call <code>ConfirmTransitUpload</code> and pass in <code>TransitId</code>. Proceed with creation only if <code>Confirmed=true</code> is returned.</li>
     * <li>Call <code>CreateSkill</code> and pass the confirmed <code>TransitId</code> in <code>Metadata.transitId</code>.</li>
     * </ol>
     * </li>
     * <li><code>bundleUrl</code>: Pass in a public HTTPS ZIP direct link. The platform downloads and saves it as an artifact. The original URL is not saved or echoed.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a skill.</p>
     * 
     * @param request CreateSkillRequest
     * @return CreateSkillResponse
     */
    public CreateSkillResponse createSkill(CreateSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSkillWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>The Network parameter can be set to public or internal to generate a public network or same-region internal network upload address, respectively. The default value is public.</li>
     * <li>The maximum size of a single file is 50 MiB.</li>
     * <li>PolicyInfo contains short-term upload authorization information and is only used for the current file upload. Do not log, permanently store, or forward it to other users.</li>
     * <li>ExpireMs specifies the validity period of the upload policy and the transit record in milliseconds, not an absolute timestamp. The default and maximum values are both 604800000 (7 days), and the minimum value is 1000 (1 second). The validity period is rounded down to the nearest whole second. For example, 1500 milliseconds takes effect as 1 second.</li>
     * <li>You can call GetTransitMeta to read ExpireAt and obtain the expiration time of the transit record. Confirming the upload and querying the record do not extend its validity period.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Generates credentials for direct file upload. Callers can use the returned upload policy to upload files directly to object storage.</p>
     * 
     * @param request CreateTransitUploadPolicyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateTransitUploadPolicyResponse
     */
    public CreateTransitUploadPolicyResponse createTransitUploadPolicyWithOptions(CreateTransitUploadPolicyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expireMs)) {
            body.put("ExpireMs", request.expireMs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileShowName)) {
            body.put("FileShowName", request.fileShowName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.network)) {
            body.put("Network", request.network);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pathPrefix)) {
            body.put("PathPrefix", request.pathPrefix);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateTransitUploadPolicy"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateTransitUploadPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>The Network parameter can be set to public or internal to generate a public network or same-region internal network upload address, respectively. The default value is public.</li>
     * <li>The maximum size of a single file is 50 MiB.</li>
     * <li>PolicyInfo contains short-term upload authorization information and is only used for the current file upload. Do not log, permanently store, or forward it to other users.</li>
     * <li>ExpireMs specifies the validity period of the upload policy and the transit record in milliseconds, not an absolute timestamp. The default and maximum values are both 604800000 (7 days), and the minimum value is 1000 (1 second). The validity period is rounded down to the nearest whole second. For example, 1500 milliseconds takes effect as 1 second.</li>
     * <li>You can call GetTransitMeta to read ExpireAt and obtain the expiration time of the transit record. Confirming the upload and querying the record do not extend its validity period.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Generates credentials for direct file upload. Callers can use the returned upload policy to upload files directly to object storage.</p>
     * 
     * @param request CreateTransitUploadPolicyRequest
     * @return CreateTransitUploadPolicyResponse
     */
    public CreateTransitUploadPolicyResponse createTransitUploadPolicy(CreateTransitUploadPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createTransitUploadPolicyWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Creators can delete the agents they created.</li>
     * <li>After deletion, the agent can no longer be queried, updated, or run.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified agent.</p>
     * 
     * @param request DeleteAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAgentResponse
     */
    public DeleteAgentResponse deleteAgentWithOptions(DeleteAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAgent"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAgentResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Creators can delete the agents they created.</li>
     * <li>After deletion, the agent can no longer be queried, updated, or run.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified agent.</p>
     * 
     * @param request DeleteAgentRequest
     * @return DeleteAgentResponse
     */
    public DeleteAgentResponse deleteAgent(DeleteAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAgentWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>A session cannot be directly deleted while it is being executed or waiting for interaction. You must first call <code>CancelAgentSession</code> and continue reading the original response stream, or resume reading through <code>LoadAgentSession</code>. Delete the session only after confirming that the target turn has ended.
     * A successful deletion indicates that the session deletion operation is complete, but it does not mean that external operations that have already occurred are rolled back. Deleting a session does not delete the associated agent or assistant.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an idle session that is no longer needed.</p>
     * 
     * @param tmpReq DeleteAgentSessionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAgentSessionResponse
     */
    public DeleteAgentSessionResponse deleteAgentSessionWithOptions(DeleteAgentSessionRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteAgentSessionShrinkRequest request = new DeleteAgentSessionShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.params)) {
            request.paramsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.params, "Params", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jsonrpc)) {
            body.put("Jsonrpc", request.jsonrpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramsShrink)) {
            body.put("Params", request.paramsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAgentSession"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAgentSessionResponse());
    }

    /**
     * <b>description</b> :
     * <p>A session cannot be directly deleted while it is being executed or waiting for interaction. You must first call <code>CancelAgentSession</code> and continue reading the original response stream, or resume reading through <code>LoadAgentSession</code>. Delete the session only after confirming that the target turn has ended.
     * A successful deletion indicates that the session deletion operation is complete, but it does not mean that external operations that have already occurred are rolled back. Deleting a session does not delete the associated agent or assistant.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an idle session that is no longer needed.</p>
     * 
     * @param request DeleteAgentSessionRequest
     * @return DeleteAgentSessionResponse
     */
    public DeleteAgentSessionResponse deleteAgentSession(DeleteAgentSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAgentSessionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only the dashboard owner (<code>OWNER</code>) can delete the dashboard. Callers with <code>EDIT</code> or <code>READ</code> permissions, or those without permissions, receive a <code>403 Forbidden.Dashboard</code> error.</li>
     * <li>After deletion, the dashboard and its versions can no longer be accessed or recovered through the API. The original URL name can be reused for new dashboards.</li>
     * <li>Uses <code>ExpectedRevision</code> for optimistic concurrency control. If the dashboard has been modified by another request, a <code>409 Conflict.ResourceVersion</code> error is returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified dashboard.</p>
     * 
     * @param request DeleteDashboardRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDashboardResponse
     */
    public DeleteDashboardResponse deleteDashboardWithOptions(DeleteDashboardRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dashboardId)) {
            body.put("DashboardId", request.dashboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedRevision)) {
            body.put("ExpectedRevision", request.expectedRevision);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDashboard"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDashboardResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only the dashboard owner (<code>OWNER</code>) can delete the dashboard. Callers with <code>EDIT</code> or <code>READ</code> permissions, or those without permissions, receive a <code>403 Forbidden.Dashboard</code> error.</li>
     * <li>After deletion, the dashboard and its versions can no longer be accessed or recovered through the API. The original URL name can be reused for new dashboards.</li>
     * <li>Uses <code>ExpectedRevision</code> for optimistic concurrency control. If the dashboard has been modified by another request, a <code>409 Conflict.ResourceVersion</code> error is returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified dashboard.</p>
     * 
     * @param request DeleteDashboardRequest
     * @return DeleteDashboardResponse
     */
    public DeleteDashboardResponse deleteDashboard(DeleteDashboardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDashboardWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Deletes authorization data from the managed authorization table of a specified permission granularity. You can clear all authorization rows for specific users by specifying CustomerUserIds, or delete rows individually by specifying the exact composite key (CustomerUserId, Dimensions) in Rows.</li>
     * <li>You must provide at least one of CustomerUserIds and Rows, and you can provide both. A single request supports up to 1,000 user IDs and 1,000 exact deletion rows.</li>
     * <li>The delete operation is idempotent. If the records to be deleted do not exist, the operation returns a success response and the records are not counted in DeletedCount.</li>
     * <li>If the optional parameter IntegrationId is provided, the server additionally verifies the ownership relationship between GranularityId and the permission integration.</li>
     * </ul>
     * <h2>Additional request parameter descriptions.</h2>
     * <h3>Rows[].Dimensions</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>Required. The key must correspond one-to-one with Slots[].Key in the permission granularity definition, and the value must match the target authorization row.</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Sample request</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserIds&quot;: [
     *     &quot;emp_002&quot;
     *   ],
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       }
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Sample success response</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;DeletedCount&quot;: 2,
     *   &quot;TotalCount&quot;: 23,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Deletes authorization data for a permission granularity.</p>
     * 
     * @param tmpReq DeleteDataPermissionGranularityRowsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDataPermissionGranularityRowsResponse
     */
    public DeleteDataPermissionGranularityRowsResponse deleteDataPermissionGranularityRowsWithOptions(DeleteDataPermissionGranularityRowsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteDataPermissionGranularityRowsShrinkRequest request = new DeleteDataPermissionGranularityRowsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.customerUserIds)) {
            request.customerUserIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.customerUserIds, "CustomerUserIds", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.rows)) {
            request.rowsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.rows, "Rows", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customerUserIdsShrink)) {
            body.put("CustomerUserIds", request.customerUserIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.granularityId)) {
            body.put("GranularityId", request.granularityId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.integrationId)) {
            body.put("IntegrationId", request.integrationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rowsShrink)) {
            body.put("Rows", request.rowsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataPermissionGranularityRows"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDataPermissionGranularityRowsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Deletes authorization data from the managed authorization table of a specified permission granularity. You can clear all authorization rows for specific users by specifying CustomerUserIds, or delete rows individually by specifying the exact composite key (CustomerUserId, Dimensions) in Rows.</li>
     * <li>You must provide at least one of CustomerUserIds and Rows, and you can provide both. A single request supports up to 1,000 user IDs and 1,000 exact deletion rows.</li>
     * <li>The delete operation is idempotent. If the records to be deleted do not exist, the operation returns a success response and the records are not counted in DeletedCount.</li>
     * <li>If the optional parameter IntegrationId is provided, the server additionally verifies the ownership relationship between GranularityId and the permission integration.</li>
     * </ul>
     * <h2>Additional request parameter descriptions.</h2>
     * <h3>Rows[].Dimensions</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>Required. The key must correspond one-to-one with Slots[].Key in the permission granularity definition, and the value must match the target authorization row.</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Sample request</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserIds&quot;: [
     *     &quot;emp_002&quot;
     *   ],
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       }
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Sample success response</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;DeletedCount&quot;: 2,
     *   &quot;TotalCount&quot;: 23,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Deletes authorization data for a permission granularity.</p>
     * 
     * @param request DeleteDataPermissionGranularityRowsRequest
     * @return DeleteDataPermissionGranularityRowsResponse
     */
    public DeleteDataPermissionGranularityRowsResponse deleteDataPermissionGranularityRows(DeleteDataPermissionGranularityRowsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDataPermissionGranularityRowsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Deletion permissions:<ul>
     * <li>You can delete only custom skills that you have permission to modify.</li>
     * <li>You must be the creator of the skill or the root account of the tenant that has permission to manage the tenant-level skill. Official skills cannot be deleted.</li>
     * </ul>
     * </li>
     * <li>Deletion results:<ul>
     * <li>This operation performs a soft delete. After the skill is deleted, the <code>GetSkill</code> and <code>ListSkills</code> operations no longer return the skill, and you can create a new skill with the same name.</li>
     * <li>Recovery is not supported. You cannot delete a skill multiple times or delete a non-existent skill.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Soft-deletes a skill that the current caller has permission to modify.</p>
     * 
     * @param request DeleteSkillRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSkillResponse
     */
    public DeleteSkillResponse deleteSkillWithOptions(DeleteSkillRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSkill"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSkillResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Deletion permissions:<ul>
     * <li>You can delete only custom skills that you have permission to modify.</li>
     * <li>You must be the creator of the skill or the root account of the tenant that has permission to manage the tenant-level skill. Official skills cannot be deleted.</li>
     * </ul>
     * </li>
     * <li>Deletion results:<ul>
     * <li>This operation performs a soft delete. After the skill is deleted, the <code>GetSkill</code> and <code>ListSkills</code> operations no longer return the skill, and you can create a new skill with the same name.</li>
     * <li>Recovery is not supported. You cannot delete a skill multiple times or delete a non-existent skill.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Soft-deletes a skill that the current caller has permission to modify.</p>
     * 
     * @param request DeleteSkillRequest
     * @return DeleteSkillResponse
     */
    public DeleteSkillResponse deleteSkill(DeleteSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteSkillWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Permissions:<ul>
     * <li>Users with the OWNER or EDIT role can execute queries on any saved version and set AutoPin=true.</li>
     * <li>Users with the READ role can only trigger query execution on the PublishedVersion for real-time queries or filter switching. They are strictly prohibited from setting AutoPin=true and cannot reuse author results. This role is subject to per-user concurrency and per-minute rate limits. Exceeding these limits returns a 429 Throttling.Dashboard error.</li>
     * </ul>
     * </li>
     * <li>Write operations and AutoPin semantics (RAM authorization is required for write operations):<ul>
     * <li>AutoPin=true indicates that after all queries in the current batch succeed, the results are automatically and atomically pinned to the target version without incrementing the Revision. It also confirms the current FilterValues as the default filter values for the version. If the target version is published, the data visible to readers is updated immediately. AutoPin=true is only allowed for the current latest version or the published version. Calls to other historical versions return a 409 Conflict.VersionNotPinnable error.</li>
     * <li>If AutoPin=true and FilterValues change, QueryIds must cover all queries affected by the changed filters. Otherwise, a 400 InvalidParameter error is returned during the submission phase.</li>
     * <li>ReuseSucceededResults=true only reuses valid, pinned results from the current version with identical inputs. It does not reuse unpinned executions. If a previous AutoPin=true operation failed to complete pinning due to a lost background callback, resubmission may re-execute the queries.</li>
     * <li>When AutoPin=true and all queries in the batch hit REUSED, the server synchronously completes pinning with a new batch and returns the original ExecutionId. Because the original execution belongs to the old batch, subsequent polling of GetDashboardExecution may show AutoPinStatus: &quot;SUPERSEDED&quot;. In this case, call GetDashboard with IncludeContent=true to verify the version binding results.</li>
     * </ul>
     * </li>
     * <li>If QueryIds is omitted, all queries declared in the target version are executed. If QueryIds is provided, only the specified queries are executed. You can specify 1 to 50 unique query IDs.</li>
     * <li>This operation asynchronously returns an execution receipt containing the ExecutionId. Poll GetDashboardExecution, which is strictly read-only and includes AutoPinStatus, until the status changes to SUCCEEDED. Then, call GetDashboardExecutionResult to read the data.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Asynchronously triggers the execution of one or more queries for a specified version of a dashboard.</p>
     * 
     * @param tmpReq ExecuteDashboardQueriesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExecuteDashboardQueriesResponse
     */
    public ExecuteDashboardQueriesResponse executeDashboardQueriesWithOptions(ExecuteDashboardQueriesRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ExecuteDashboardQueriesShrinkRequest request = new ExecuteDashboardQueriesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.queryIds)) {
            request.queryIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.queryIds, "QueryIds", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoPin)) {
            body.put("AutoPin", request.autoPin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dashboardId)) {
            body.put("DashboardId", request.dashboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dashboardVersion)) {
            body.put("DashboardVersion", request.dashboardVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterValues)) {
            body.put("FilterValues", request.filterValues);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryIdsShrink)) {
            body.put("QueryIds", request.queryIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reuseSucceededResults)) {
            body.put("ReuseSucceededResults", request.reuseSucceededResults);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExecuteDashboardQueries"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExecuteDashboardQueriesResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Permissions:<ul>
     * <li>Users with the OWNER or EDIT role can execute queries on any saved version and set AutoPin=true.</li>
     * <li>Users with the READ role can only trigger query execution on the PublishedVersion for real-time queries or filter switching. They are strictly prohibited from setting AutoPin=true and cannot reuse author results. This role is subject to per-user concurrency and per-minute rate limits. Exceeding these limits returns a 429 Throttling.Dashboard error.</li>
     * </ul>
     * </li>
     * <li>Write operations and AutoPin semantics (RAM authorization is required for write operations):<ul>
     * <li>AutoPin=true indicates that after all queries in the current batch succeed, the results are automatically and atomically pinned to the target version without incrementing the Revision. It also confirms the current FilterValues as the default filter values for the version. If the target version is published, the data visible to readers is updated immediately. AutoPin=true is only allowed for the current latest version or the published version. Calls to other historical versions return a 409 Conflict.VersionNotPinnable error.</li>
     * <li>If AutoPin=true and FilterValues change, QueryIds must cover all queries affected by the changed filters. Otherwise, a 400 InvalidParameter error is returned during the submission phase.</li>
     * <li>ReuseSucceededResults=true only reuses valid, pinned results from the current version with identical inputs. It does not reuse unpinned executions. If a previous AutoPin=true operation failed to complete pinning due to a lost background callback, resubmission may re-execute the queries.</li>
     * <li>When AutoPin=true and all queries in the batch hit REUSED, the server synchronously completes pinning with a new batch and returns the original ExecutionId. Because the original execution belongs to the old batch, subsequent polling of GetDashboardExecution may show AutoPinStatus: &quot;SUPERSEDED&quot;. In this case, call GetDashboard with IncludeContent=true to verify the version binding results.</li>
     * </ul>
     * </li>
     * <li>If QueryIds is omitted, all queries declared in the target version are executed. If QueryIds is provided, only the specified queries are executed. You can specify 1 to 50 unique query IDs.</li>
     * <li>This operation asynchronously returns an execution receipt containing the ExecutionId. Poll GetDashboardExecution, which is strictly read-only and includes AutoPinStatus, until the status changes to SUCCEEDED. Then, call GetDashboardExecutionResult to read the data.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Asynchronously triggers the execution of one or more queries for a specified version of a dashboard.</p>
     * 
     * @param request ExecuteDashboardQueriesRequest
     * @return ExecuteDashboardQueriesResponse
     */
    public ExecuteDashboardQueriesResponse executeDashboardQueries(ExecuteDashboardQueriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.executeDashboardQueriesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can retrieve agents created by yourself, agents visible within the current tenant, and official agents provided by the platform.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the agents visible to the current identity by name.</p>
     * 
     * @param request GetAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgentResponse
     */
    public GetAgentResponse getAgentWithOptions(GetAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgent"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgentResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can retrieve agents created by yourself, agents visible within the current tenant, and official agents provided by the platform.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the agents visible to the current identity by name.</p>
     * 
     * @param request GetAgentRequest
     * @return GetAgentResponse
     */
    public GetAgentResponse getAgent(GetAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAgentWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>For <code>Params.sessionId</code>, use the session ID returned by <code>CreateAgentSession</code> or <code>ListAgentSessions</code>. The business result is located in <code>JsonRpcResponse.result</code>, which is of type <code>any</code>. The fields within the object retain their actual casing.
     * This operation provides a session summary and does not return the complete message history, pending interactions, or the final state of real-time turns. For history and disconnection recovery, use <code>LoadAgentSession</code>. For approvals and Q&amp;A, read from the streaming notifications of <code>PromptAgentSession</code> or <code>LoadAgentSession</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries session details such as the title, associated agent, and core timestamps based on the session ID.</p>
     * 
     * @param tmpReq GetAgentSessionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgentSessionResponse
     */
    public GetAgentSessionResponse getAgentSessionWithOptions(GetAgentSessionRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetAgentSessionShrinkRequest request = new GetAgentSessionShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.params)) {
            request.paramsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.params, "Params", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jsonrpc)) {
            query.put("Jsonrpc", request.jsonrpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramsShrink)) {
            query.put("Params", request.paramsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgentSession"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgentSessionResponse());
    }

    /**
     * <b>description</b> :
     * <p>For <code>Params.sessionId</code>, use the session ID returned by <code>CreateAgentSession</code> or <code>ListAgentSessions</code>. The business result is located in <code>JsonRpcResponse.result</code>, which is of type <code>any</code>. The fields within the object retain their actual casing.
     * This operation provides a session summary and does not return the complete message history, pending interactions, or the final state of real-time turns. For history and disconnection recovery, use <code>LoadAgentSession</code>. For approvals and Q&amp;A, read from the streaming notifications of <code>PromptAgentSession</code> or <code>LoadAgentSession</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries session details such as the title, associated agent, and core timestamps based on the session ID.</p>
     * 
     * @param request GetAgentSessionRequest
     * @return GetAgentSessionResponse
     */
    public GetAgentSessionResponse getAgentSession(GetAgentSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAgentSessionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Use the <code>sessionId</code> returned by CreateAgentSession to query the configurations. This operation does not send messages or replay session history.</li>
     * <li>Read the current model from <code>JsonRpcResponse.result.modelId</code>. To modify it, call SetAgentSessionModel.</li>
     * <li>The thinking level is an optional advanced configuration. The supported levels and current values are subject to the actual response of this operation, which may vary across different agents, models, and sessions.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the model and thinking level configurations currently used by the session.</p>
     * 
     * @param tmpReq GetAgentSessionModelRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgentSessionModelResponse
     */
    public GetAgentSessionModelResponse getAgentSessionModelWithOptions(GetAgentSessionModelRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetAgentSessionModelShrinkRequest request = new GetAgentSessionModelShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.params)) {
            request.paramsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.params, "Params", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jsonrpc)) {
            query.put("Jsonrpc", request.jsonrpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramsShrink)) {
            query.put("Params", request.paramsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgentSessionModel"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgentSessionModelResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Use the <code>sessionId</code> returned by CreateAgentSession to query the configurations. This operation does not send messages or replay session history.</li>
     * <li>Read the current model from <code>JsonRpcResponse.result.modelId</code>. To modify it, call SetAgentSessionModel.</li>
     * <li>The thinking level is an optional advanced configuration. The supported levels and current values are subject to the actual response of this operation, which may vary across different agents, models, and sessions.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the model and thinking level configurations currently used by the session.</p>
     * 
     * @param request GetAgentSessionModelRequest
     * @return GetAgentSessionModelResponse
     */
    public GetAgentSessionModelResponse getAgentSessionModel(GetAgentSessionModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAgentSessionModelWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can query by <code>DashboardId</code> or <code>Name</code> (mutually exclusive; do not specify both). If <code>IncludeContent</code> is not specified or is set to <code>false</code>, only the lightweight <code>Dashboard</code> metadata is returned.</li>
     * <li>When <code>IncludeContent</code> is set to <code>true</code>, the response parameters are filtered based on the permissions of the caller:<ul>
     * <li>All authorized roles (<code>READ</code>, <code>EDIT</code>, and <code>OWNER</code>) return the server-compiled secure runtime content <code>Content</code>, host configurations (<code>ViewMode</code>, <code>RefreshPolicy</code>, <code>RefreshIntervalSeconds</code>, <code>TimeZone</code>, <code>Filters</code>, <code>InsightSlots</code>, <code>HasUnpublishedChanges</code>, <code>PublishedVersion</code>, and <code>DataUpdateTime</code>), and the binding and pinned result references for each query.</li>
     * <li>Only the <code>EDIT</code> and <code>OWNER</code> roles return edit-mode fields (<code>Source</code>, <code>FilterValues</code>, <code>CommitMessage</code>, <code>ChangeOrigin</code>, <code>RestoredFromVersion</code>, <code>GmtCreate</code>, and <code>ConnectorId</code>, <code>Sql</code>, <code>Dialect</code>, and <code>ExecutionConfig</code> for each query). These fields are strictly excluded for the <code>READ</code> role, and <code>HasUnpublishedChanges</code> is always <code>false</code>.</li>
     * </ul>
     * </li>
     * <li>Callers with only <code>READ</code> permissions can only read <code>PublishedVersion</code>. A <code>403 Forbidden.Dashboard</code> error is returned for unpublished versions, unauthorized access, non-existent <code>Name</code> values, or when a non-published <code>DashboardVersion</code> is specified.</li>
     * <li>Data reading loop: When <code>ViewMode</code> is <code>SNAPSHOT</code>, the system preferentially calls <code>GetDashboardExecutionResult</code> by using <code>Queries[].PinnedExecutionId</code> to read pinned data in pages. When <code>ViewMode</code> is <code>LIVE</code>, the reader switches filters, or the pinned results have expired, the system calls <code>ExecuteDashboardQueries</code> for asynchronous execution, polls <code>GetDashboardExecution</code> until the status is <code>SUCCEEDED</code>, and then calls <code>GetDashboardExecutionResult</code> to read the data.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the metadata or unified version content of a single dashboard.</p>
     * 
     * @param request GetDashboardRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDashboardResponse
     */
    public GetDashboardResponse getDashboardWithOptions(GetDashboardRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dashboardId)) {
            body.put("DashboardId", request.dashboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dashboardVersion)) {
            body.put("DashboardVersion", request.dashboardVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeContent)) {
            body.put("IncludeContent", request.includeContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDashboard"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDashboardResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can query by <code>DashboardId</code> or <code>Name</code> (mutually exclusive; do not specify both). If <code>IncludeContent</code> is not specified or is set to <code>false</code>, only the lightweight <code>Dashboard</code> metadata is returned.</li>
     * <li>When <code>IncludeContent</code> is set to <code>true</code>, the response parameters are filtered based on the permissions of the caller:<ul>
     * <li>All authorized roles (<code>READ</code>, <code>EDIT</code>, and <code>OWNER</code>) return the server-compiled secure runtime content <code>Content</code>, host configurations (<code>ViewMode</code>, <code>RefreshPolicy</code>, <code>RefreshIntervalSeconds</code>, <code>TimeZone</code>, <code>Filters</code>, <code>InsightSlots</code>, <code>HasUnpublishedChanges</code>, <code>PublishedVersion</code>, and <code>DataUpdateTime</code>), and the binding and pinned result references for each query.</li>
     * <li>Only the <code>EDIT</code> and <code>OWNER</code> roles return edit-mode fields (<code>Source</code>, <code>FilterValues</code>, <code>CommitMessage</code>, <code>ChangeOrigin</code>, <code>RestoredFromVersion</code>, <code>GmtCreate</code>, and <code>ConnectorId</code>, <code>Sql</code>, <code>Dialect</code>, and <code>ExecutionConfig</code> for each query). These fields are strictly excluded for the <code>READ</code> role, and <code>HasUnpublishedChanges</code> is always <code>false</code>.</li>
     * </ul>
     * </li>
     * <li>Callers with only <code>READ</code> permissions can only read <code>PublishedVersion</code>. A <code>403 Forbidden.Dashboard</code> error is returned for unpublished versions, unauthorized access, non-existent <code>Name</code> values, or when a non-published <code>DashboardVersion</code> is specified.</li>
     * <li>Data reading loop: When <code>ViewMode</code> is <code>SNAPSHOT</code>, the system preferentially calls <code>GetDashboardExecutionResult</code> by using <code>Queries[].PinnedExecutionId</code> to read pinned data in pages. When <code>ViewMode</code> is <code>LIVE</code>, the reader switches filters, or the pinned results have expired, the system calls <code>ExecuteDashboardQueries</code> for asynchronous execution, polls <code>GetDashboardExecution</code> until the status is <code>SUCCEEDED</code>, and then calls <code>GetDashboardExecutionResult</code> to read the data.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the metadata or unified version content of a single dashboard.</p>
     * 
     * @param request GetDashboardRequest
     * @return GetDashboardResponse
     */
    public GetDashboardResponse getDashboard(GetDashboardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDashboardWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This is a strictly read-only API operation and does not trigger any write or retroactive pinning operations.</li>
     * <li>Users with the <code>OWNER</code> or <code>EDIT</code> role can query the execution records of queries in the dashboard. Users with the <code>READ</code> role can only query the execution records that they initiated in the current <code>PublishedVersion</code>.</li>
     * <li><code>Status</code> state machine description:<ul>
     * <li>Non-terminal states: <code>QUEUED</code> (queued) and <code>RUNNING</code> (executing or writing results). The caller can continue to poll.</li>
     * <li>Terminal states: <code>SUCCEEDED</code> (execution succeeded, and you can call <code>GetDashboardExecutionResult</code> to read the results), <code>FAILED</code> (execution failed, see <code>Error</code> for details), <code>CANCELLED</code> (canceled), and <code>EXPIRED</code> (the execution deadline <code>DeadlineAt</code> is exceeded, and you must call <code>ExecuteDashboardQueries</code> again).</li>
     * </ul>
     * </li>
     * <li>If the execution is initiated by <code>ExecuteDashboardQueries(AutoPin=true)</code>, the <code>AutoPinStatus</code> parameter is additionally returned. Valid values: <code>PENDING</code> (waiting for the entire batch to complete pinning), <code>PINNED</code> (the current batch is pinned), <code>SUPERSEDED</code> (overwritten by a newer batch), and <code>FAILED</code> (a failure or timeout occurred in the batch, or the pinning validation failed).</li>
     * <li>The <code>Error</code> object is returned only when the execution reaches a non-success terminal state or fails. You can use <code>Error.Retryable</code> to determine whether a retry is recommended.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the latest status and diagnostic information of a single dashboard query execution.</p>
     * 
     * @param request GetDashboardExecutionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDashboardExecutionResponse
     */
    public GetDashboardExecutionResponse getDashboardExecutionWithOptions(GetDashboardExecutionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dashboardId)) {
            body.put("DashboardId", request.dashboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executionId)) {
            body.put("ExecutionId", request.executionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDashboardExecution"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDashboardExecutionResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This is a strictly read-only API operation and does not trigger any write or retroactive pinning operations.</li>
     * <li>Users with the <code>OWNER</code> or <code>EDIT</code> role can query the execution records of queries in the dashboard. Users with the <code>READ</code> role can only query the execution records that they initiated in the current <code>PublishedVersion</code>.</li>
     * <li><code>Status</code> state machine description:<ul>
     * <li>Non-terminal states: <code>QUEUED</code> (queued) and <code>RUNNING</code> (executing or writing results). The caller can continue to poll.</li>
     * <li>Terminal states: <code>SUCCEEDED</code> (execution succeeded, and you can call <code>GetDashboardExecutionResult</code> to read the results), <code>FAILED</code> (execution failed, see <code>Error</code> for details), <code>CANCELLED</code> (canceled), and <code>EXPIRED</code> (the execution deadline <code>DeadlineAt</code> is exceeded, and you must call <code>ExecuteDashboardQueries</code> again).</li>
     * </ul>
     * </li>
     * <li>If the execution is initiated by <code>ExecuteDashboardQueries(AutoPin=true)</code>, the <code>AutoPinStatus</code> parameter is additionally returned. Valid values: <code>PENDING</code> (waiting for the entire batch to complete pinning), <code>PINNED</code> (the current batch is pinned), <code>SUPERSEDED</code> (overwritten by a newer batch), and <code>FAILED</code> (a failure or timeout occurred in the batch, or the pinning validation failed).</li>
     * <li>The <code>Error</code> object is returned only when the execution reaches a non-success terminal state or fails. You can use <code>Error.Retryable</code> to determine whether a retry is recommended.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the latest status and diagnostic information of a single dashboard query execution.</p>
     * 
     * @param request GetDashboardExecutionRequest
     * @return GetDashboardExecutionResponse
     */
    public GetDashboardExecutionResponse getDashboardExecution(GetDashboardExecutionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDashboardExecutionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Permission rules:<ul>
     * <li>Callers with only <code>READ</code> permissions can read the execution results pinned to the current published version (<code>PinnedExecutionId</code>), as well as the real-time or filter-switching query results they initiated in the current published version. Querying other execution IDs returns <code>404 Execution.NotFound</code>.</li>
     * <li>Callers with <code>OWNER</code> or <code>EDIT</code> permissions can read published results and successful trial run results that are not yet pinned.</li>
     * </ul>
     * </li>
     * <li>Only execution results with the <code>SUCCEEDED</code> status are readable. If the execution is not finished, <code>409 Execution.NotFinished</code> is returned. If the result has expired, <code>409 Execution.ResultExpired</code> is returned.</li>
     * <li><code>Rows</code> is a JSON string of a two-dimensional array. The elements in each row correspond one-to-one with the column order in <code>Columns</code>. Cell types can be string, number, Boolean, or <code>null</code>. <code>DECIMAL</code> values are uniformly output as strings, and <code>DATETIME</code> values are uniformly output in ISO 8601 UTC format.</li>
     * <li>Use <code>NextToken</code> (an opaque pagination token returned by the server) and <code>MaxResults</code> (1 to 500 rows per page, default 100) for pagination. Do not pass <code>NextToken</code> when querying the first page. <code>NextToken</code> is empty or not returned when there are no more rows.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the paginated tabular result data of a dashboard query execution.</p>
     * 
     * @param request GetDashboardExecutionResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDashboardExecutionResultResponse
     */
    public GetDashboardExecutionResultResponse getDashboardExecutionResultWithOptions(GetDashboardExecutionResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dashboardId)) {
            body.put("DashboardId", request.dashboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executionId)) {
            body.put("ExecutionId", request.executionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDashboardExecutionResult"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDashboardExecutionResultResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Permission rules:<ul>
     * <li>Callers with only <code>READ</code> permissions can read the execution results pinned to the current published version (<code>PinnedExecutionId</code>), as well as the real-time or filter-switching query results they initiated in the current published version. Querying other execution IDs returns <code>404 Execution.NotFound</code>.</li>
     * <li>Callers with <code>OWNER</code> or <code>EDIT</code> permissions can read published results and successful trial run results that are not yet pinned.</li>
     * </ul>
     * </li>
     * <li>Only execution results with the <code>SUCCEEDED</code> status are readable. If the execution is not finished, <code>409 Execution.NotFinished</code> is returned. If the result has expired, <code>409 Execution.ResultExpired</code> is returned.</li>
     * <li><code>Rows</code> is a JSON string of a two-dimensional array. The elements in each row correspond one-to-one with the column order in <code>Columns</code>. Cell types can be string, number, Boolean, or <code>null</code>. <code>DECIMAL</code> values are uniformly output as strings, and <code>DATETIME</code> values are uniformly output in ISO 8601 UTC format.</li>
     * <li>Use <code>NextToken</code> (an opaque pagination token returned by the server) and <code>MaxResults</code> (1 to 500 rows per page, default 100) for pagination. Do not pass <code>NextToken</code> when querying the first page. <code>NextToken</code> is empty or not returned when there are no more rows.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the paginated tabular result data of a dashboard query execution.</p>
     * 
     * @param request GetDashboardExecutionResultRequest
     * @return GetDashboardExecutionResultResponse
     */
    public GetDashboardExecutionResultResponse getDashboardExecutionResult(GetDashboardExecutionResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDashboardExecutionResultWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Queries the details of a fully managed embodied operator node under the current tenant by TaskId, including the execute status, normalized freeze input, effective business parameters, progress counts, error message, and the customer-accessible result folder.</li>
     * <li>Enforces strict tenant isolation: returns 404 ResourceNotFound if the node does not exist or does not belong to the current primary account.</li>
     * <li>When OutputUri is explicitly specified for a single-video quality inspection node, the report is written to this folder with the file name <TaskId>.json. When querying node details, OutputUri returns the folder where the report is located. If no folder is specified or batch input is used, refer to the actual result folder returned. This field is not returned for nodes that use platform-managed storage.</li>
     * <li>Signed query parameters and platform-managed paths in Input are desensitized or omitted. If VersionId is omitted when committing in DATASET_VERSION pattern, the actual freeze version identity during the acceptance phase is echoed here.</li>
     * <li>Progress is returned only for embodied_precheck_mc after the logical detailed list is freeze and verified. It is omitted for other operators or when the checklist is not ready.</li>
     * <li>ResultStatus and ResultErrorCode independently reflect the artifact archiving status and do not override the node execute status State and the node failed code ErrorCode. If Name is not specified during creation, TaskId is returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an operator task.</p>
     * 
     * @param request GetEmbodiedOperatorTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEmbodiedOperatorTaskResponse
     */
    public GetEmbodiedOperatorTaskResponse getEmbodiedOperatorTaskWithOptions(GetEmbodiedOperatorTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEmbodiedOperatorTask"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEmbodiedOperatorTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Queries the details of a fully managed embodied operator node under the current tenant by TaskId, including the execute status, normalized freeze input, effective business parameters, progress counts, error message, and the customer-accessible result folder.</li>
     * <li>Enforces strict tenant isolation: returns 404 ResourceNotFound if the node does not exist or does not belong to the current primary account.</li>
     * <li>When OutputUri is explicitly specified for a single-video quality inspection node, the report is written to this folder with the file name <TaskId>.json. When querying node details, OutputUri returns the folder where the report is located. If no folder is specified or batch input is used, refer to the actual result folder returned. This field is not returned for nodes that use platform-managed storage.</li>
     * <li>Signed query parameters and platform-managed paths in Input are desensitized or omitted. If VersionId is omitted when committing in DATASET_VERSION pattern, the actual freeze version identity during the acceptance phase is echoed here.</li>
     * <li>Progress is returned only for embodied_precheck_mc after the logical detailed list is freeze and verified. It is omitted for other operators or when the checklist is not ready.</li>
     * <li>ResultStatus and ResultErrorCode independently reflect the artifact archiving status and do not override the node execute status State and the node failed code ErrorCode. If Name is not specified during creation, TaskId is returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an operator task.</p>
     * 
     * @param request GetEmbodiedOperatorTaskRequest
     * @return GetEmbodiedOperatorTaskResponse
     */
    public GetEmbodiedOperatorTaskResponse getEmbodiedOperatorTask(GetEmbodiedOperatorTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getEmbodiedOperatorTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Query target:<ul>
     * <li>Queries by <code>Name</code>. Querying by <code>SkillId</code> is not supported.</li>
     * <li>Preferentially returns the skill with the same name that is visible to the caller in the current tenant. If no visible record is found, queries the official skill with the same name.</li>
     * <li>Returns the current skill if <code>SkillVersion</code> is omitted. This parameter is omitted by default.</li>
     * </ul>
     * </li>
     * <li>Download URL:<ul>
     * <li><code>Network</code> supports <code>public</code> and <code>internal</code>. If omitted, no download URL is generated.</li>
     * <li>If the skill has an accessible artifact, returns a temporary <code>DownloadUrl</code> and the corresponding <code>DownloadUrlNetwork</code>.</li>
     * <li>If the artifact does not exist, is inaccessible, or the URL generation fails, the skill query can still succeed, but the download URL-related fields may not be returned.</li>
     * <li>The original <code>bundleUrl</code> used during creation is not saved and is not returned by this operation.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the skills visible to the current caller by name.</p>
     * 
     * @param request GetSkillRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSkillResponse
     */
    public GetSkillResponse getSkillWithOptions(GetSkillRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.network)) {
            query.put("Network", request.network);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillVersion)) {
            query.put("SkillVersion", request.skillVersion);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSkill"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSkillResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Query target:<ul>
     * <li>Queries by <code>Name</code>. Querying by <code>SkillId</code> is not supported.</li>
     * <li>Preferentially returns the skill with the same name that is visible to the caller in the current tenant. If no visible record is found, queries the official skill with the same name.</li>
     * <li>Returns the current skill if <code>SkillVersion</code> is omitted. This parameter is omitted by default.</li>
     * </ul>
     * </li>
     * <li>Download URL:<ul>
     * <li><code>Network</code> supports <code>public</code> and <code>internal</code>. If omitted, no download URL is generated.</li>
     * <li>If the skill has an accessible artifact, returns a temporary <code>DownloadUrl</code> and the corresponding <code>DownloadUrlNetwork</code>.</li>
     * <li>If the artifact does not exist, is inaccessible, or the URL generation fails, the skill query can still succeed, but the download URL-related fields may not be returned.</li>
     * <li>The original <code>bundleUrl</code> used during creation is not saved and is not returned by this operation.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the skills visible to the current caller by name.</p>
     * 
     * @param request GetSkillRequest
     * @return GetSkillResponse
     */
    public GetSkillResponse getSkill(GetSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSkillWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Specify at least one of TransitId and FilePath. If both are provided, TransitId takes precedence.</li>
     * <li>Use the TransitId returned by CreateTransitUploadPolicy. TransitId is a temporary capability identifier in the file upload process. Do not forward it to unrelated users.</li>
     * <li>FilePath is the opaque object path returned by CreateTransitUploadPolicy. Callers must use it as is. Do not parse, modify, or concatenate it.</li>
     * <li>When you query by FilePath, an error is returned if the record does not exist or is inaccessible to the current caller.</li>
     * <li>ExpireMs specifies the validity period of the download URL in milliseconds. The default value is 900000, which indicates 15 minutes. The validity period is rounded down to the nearest second. For example, 1500 milliseconds takes effect as 1 second.</li>
     * <li>ExpireAt is the expiration time of the transit record, not the expiration time of the download URL. Querying, generating a download URL, and confirming the upload do not extend the validity period of the record.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the metadata of a transit file, such as the upload status, file size, and expiration time, and retrieves a temporary download URL on demand.</p>
     * 
     * @param request GetTransitMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTransitMetaResponse
     */
    public GetTransitMetaResponse getTransitMetaWithOptions(GetTransitMetaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expireMs)) {
            query.put("ExpireMs", request.expireMs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filePath)) {
            query.put("FilePath", request.filePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.network)) {
            query.put("Network", request.network);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transitId)) {
            query.put("TransitId", request.transitId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTransitMeta"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTransitMetaResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Specify at least one of TransitId and FilePath. If both are provided, TransitId takes precedence.</li>
     * <li>Use the TransitId returned by CreateTransitUploadPolicy. TransitId is a temporary capability identifier in the file upload process. Do not forward it to unrelated users.</li>
     * <li>FilePath is the opaque object path returned by CreateTransitUploadPolicy. Callers must use it as is. Do not parse, modify, or concatenate it.</li>
     * <li>When you query by FilePath, an error is returned if the record does not exist or is inaccessible to the current caller.</li>
     * <li>ExpireMs specifies the validity period of the download URL in milliseconds. The default value is 900000, which indicates 15 minutes. The validity period is rounded down to the nearest second. For example, 1500 milliseconds takes effect as 1 second.</li>
     * <li>ExpireAt is the expiration time of the transit record, not the expiration time of the download URL. Querying, generating a download URL, and confirming the upload do not extend the validity period of the record.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the metadata of a transit file, such as the upload status, file size, and expiration time, and retrieves a temporary download URL on demand.</p>
     * 
     * @param request GetTransitMetaRequest
     * @return GetTransitMetaResponse
     */
    public GetTransitMetaResponse getTransitMeta(GetTransitMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getTransitMetaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the global workflow configuration for a tenant and region. The content is sensitive information. In addition to the permissions required for this operation, the ada:DownloadFile permission is also required.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the global workflow configuration.</p>
     * 
     * @param request GetWorkflowGlobalEnvRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetWorkflowGlobalEnvResponse
     */
    public GetWorkflowGlobalEnvResponse getWorkflowGlobalEnvWithOptions(GetWorkflowGlobalEnvRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetWorkflowGlobalEnv"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetWorkflowGlobalEnvResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the global workflow configuration for a tenant and region. The content is sensitive information. In addition to the permissions required for this operation, the ada:DownloadFile permission is also required.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the global workflow configuration.</p>
     * 
     * @param request GetWorkflowGlobalEnvRequest
     * @return GetWorkflowGlobalEnvResponse
     */
    public GetWorkflowGlobalEnvResponse getWorkflowGlobalEnv(GetWorkflowGlobalEnvRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getWorkflowGlobalEnvWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can filter sessions by agent name. Omit <code>Params.NextToken</code> for the first page. To continue querying, keep the filter conditions and page size unchanged, and pass the <code>JsonRpcResponse.Result.NextToken</code> returned from the previous page as is to <code>Params.NextToken</code>. Pagination ends when it is not returned or is empty.
     * The list returns session summaries such as session ID, title, and time, but does not provide the final state of turn execution. After selecting a session, you can use <code>GetAgentSession</code> to query details or <code>LoadAgentSession</code> to load history.
     * <code>Params</code> in the request, and <code>JsonRpcResponse</code> and <code>Result</code> in the response are explicit objects. The pagination field <code>MaxResults</code> is of the <code>integer&lt;int32&gt;</code> type, and <code>NextToken</code> is of the <code>string</code> type. <code>SessionList</code> retains the <code>any</code> type. For session summary fields, see the supplementary description.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query for session summaries, which the caller can invoke to select or resume existing sessions.</p>
     * 
     * @param tmpReq ListAgentSessionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAgentSessionsResponse
     */
    public ListAgentSessionsResponse listAgentSessionsWithOptions(ListAgentSessionsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListAgentSessionsShrinkRequest request = new ListAgentSessionsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.params)) {
            request.paramsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.params, "Params", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jsonrpc)) {
            body.put("Jsonrpc", request.jsonrpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramsShrink)) {
            body.put("Params", request.paramsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAgentSessions"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAgentSessionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can filter sessions by agent name. Omit <code>Params.NextToken</code> for the first page. To continue querying, keep the filter conditions and page size unchanged, and pass the <code>JsonRpcResponse.Result.NextToken</code> returned from the previous page as is to <code>Params.NextToken</code>. Pagination ends when it is not returned or is empty.
     * The list returns session summaries such as session ID, title, and time, but does not provide the final state of turn execution. After selecting a session, you can use <code>GetAgentSession</code> to query details or <code>LoadAgentSession</code> to load history.
     * <code>Params</code> in the request, and <code>JsonRpcResponse</code> and <code>Result</code> in the response are explicit objects. The pagination field <code>MaxResults</code> is of the <code>integer&lt;int32&gt;</code> type, and <code>NextToken</code> is of the <code>string</code> type. <code>SessionList</code> retains the <code>any</code> type. For session summary fields, see the supplementary description.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query for session summaries, which the caller can invoke to select or resume existing sessions.</p>
     * 
     * @param request ListAgentSessionsRequest
     * @return ListAgentSessionsResponse
     */
    public ListAgentSessionsResponse listAgentSessions(ListAgentSessionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAgentSessionsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>By default, returns official agents provided by the platform and tenant agents visible to the current identity.</li>
     * <li>If <code>Scope=SYSTEM</code>, only official agents are queried. If <code>Scope=CUSTOM</code>, only custom agents are queried.</li>
     * <li>Supports both cursor-based pagination and page number-based pagination. When using cursor-based pagination, pass the <code>NextToken</code> value exactly as returned in the next request, and keep the calling identity, filter conditions, and <code>MaxResults</code> unchanged.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query for agents visible to the current identity by using paging.</p>
     * 
     * @param request ListAgentsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAgentsResponse
     */
    public ListAgentsResponse listAgentsWithOptions(ListAgentsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.creatorId)) {
            query.put("CreatorId", request.creatorId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.q)) {
            query.put("Q", request.q);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.requiredRuntime)) {
            query.put("RequiredRuntime", request.requiredRuntime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            query.put("Scope", request.scope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.visibility)) {
            query.put("Visibility", request.visibility);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAgents"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAgentsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>By default, returns official agents provided by the platform and tenant agents visible to the current identity.</li>
     * <li>If <code>Scope=SYSTEM</code>, only official agents are queried. If <code>Scope=CUSTOM</code>, only custom agents are queried.</li>
     * <li>Supports both cursor-based pagination and page number-based pagination. When using cursor-based pagination, pass the <code>NextToken</code> value exactly as returned in the next request, and keep the calling identity, filter conditions, and <code>MaxResults</code> unchanged.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query for agents visible to the current identity by using paging.</p>
     * 
     * @param request ListAgentsRequest
     * @return ListAgentsResponse
     */
    public ListAgentsResponse listAgents(ListAgentsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAgentsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only callers with <code>OWNER</code> or <code>EDIT</code> permissions can query the version history. Callers with <code>READ</code> or no permissions will receive a <code>403 Forbidden.Dashboard</code> error.</li>
     * <li>Versions are returned in descending order of version number, with the latest version first.</li>
     * <li>Cursor-based pagination is used. If the response returns a non-empty <code>NextToken</code>, use it as the <code>NextToken</code> for the next request to retrieve more results. If no more results are available, <code>NextToken</code> is empty or not returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of historical versions of a dashboard by using paging.</p>
     * 
     * @param request ListDashboardVersionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDashboardVersionsResponse
     */
    public ListDashboardVersionsResponse listDashboardVersionsWithOptions(ListDashboardVersionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dashboardId)) {
            body.put("DashboardId", request.dashboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDashboardVersions"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDashboardVersionsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only callers with <code>OWNER</code> or <code>EDIT</code> permissions can query the version history. Callers with <code>READ</code> or no permissions will receive a <code>403 Forbidden.Dashboard</code> error.</li>
     * <li>Versions are returned in descending order of version number, with the latest version first.</li>
     * <li>Cursor-based pagination is used. If the response returns a non-empty <code>NextToken</code>, use it as the <code>NextToken</code> for the next request to retrieve more results. If no more results are available, <code>NextToken</code> is empty or not returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of historical versions of a dashboard by using paging.</p>
     * 
     * @param request ListDashboardVersionsRequest
     * @return ListDashboardVersionsResponse
     */
    public ListDashboardVersionsResponse listDashboardVersions(ListDashboardVersionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDashboardVersionsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Returns only dashboards that the current caller has permissions to access: dashboards with <code>OWNER</code> or <code>EDIT</code> permissions are visible, while dashboards with only <code>READ</code> permission are visible only if at least one version has been published.</li>
     * <li>Supports exact match by <code>Name</code>, substring match by <code>Keyword</code> on the display title (or URL name if no title is set), and sorting by update time or creation time.</li>
     * <li>Uses cursor-based pagination: when the response returns a non-empty <code>NextToken</code>, pass it as the <code>NextToken</code> in the next request to fetch the next page. When there are no more results, <code>NextToken</code> is empty or not returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of dashboards accessible to the current caller by using paging.</p>
     * 
     * @param request ListDashboardsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDashboardsResponse
     */
    public ListDashboardsResponse listDashboardsWithOptions(ListDashboardsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            body.put("Keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortBy)) {
            body.put("SortBy", request.sortBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            body.put("SortOrder", request.sortOrder);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDashboards"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDashboardsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Returns only dashboards that the current caller has permissions to access: dashboards with <code>OWNER</code> or <code>EDIT</code> permissions are visible, while dashboards with only <code>READ</code> permission are visible only if at least one version has been published.</li>
     * <li>Supports exact match by <code>Name</code>, substring match by <code>Keyword</code> on the display title (or URL name if no title is set), and sorting by update time or creation time.</li>
     * <li>Uses cursor-based pagination: when the response returns a non-empty <code>NextToken</code>, pass it as the <code>NextToken</code> in the next request to fetch the next page. When there are no more results, <code>NextToken</code> is empty or not returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of dashboards accessible to the current caller by using paging.</p>
     * 
     * @param request ListDashboardsRequest
     * @return ListDashboardsResponse
     */
    public ListDashboardsResponse listDashboards(ListDashboardsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDashboardsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Performs a paged query to retrieve the mapping records and statistical summary of members (including platform users and RAM roles) and business system user IDs under a specified data source permission integration.</li>
     * <li>You must specify either IntegrationId or ConnectorId in the request. If UserSourceId is omitted, the default business identity system of the current database is queried.</li>
     * <li>Supports combined filtering by organization group (GroupId), attach status (MappingStatus), and keyword (Keyword). The results also expose the associated employee ID (EmployeeId) and corporate mailbox (Email) of the members through synchronization to facilitate automated reconciliation.</li>
     * <li>When paging, pass the NextToken returned from the previous page and keep the other filter conditions unchanged. An empty character string for the returned NextToken indicates the last page.</li>
     * </ul>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *   &quot;MappingStatus&quot;: &quot;mapped&quot;,
     *   &quot;MaxResults&quot;: 20
     * }
     * </code></pre>
     * <h2>Successful response example</h2>
     * <pre><code class="language-json">{
     *   &quot;Items&quot;: [
     *     {
     *       &quot;PrincipalType&quot;: &quot;User&quot;,
     *       &quot;PrincipalId&quot;: &quot;ada-1000000000000001&quot;,
     *       &quot;DisplayName&quot;: &quot;Zhang San&quot;,
     *       &quot;EmployeeId&quot;: &quot;084102&quot;,
     *       &quot;Email&quot;: &quot;zhangsan@example.com&quot;,
     *       &quot;DepartmentNames&quot;: [
     *         &quot;East China Sales Department&quot;,
     *         &quot;Retail Operations Group&quot;
     *       ],
     *       &quot;EngineUser&quot;: &quot;ada_u_01j8example001&quot;,
     *       &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;UserSourceBindings&quot;: [
     *         {
     *           &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *           &quot;UserSourceName&quot;: &quot;Retail ERP Account System&quot;,
     *           &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *           &quot;Revision&quot;: 3
     *         }
     *       ],
     *       &quot;AuthorizedTableCount&quot;: 5,
     *       &quot;Revision&quot;: 3
     *     }
     *   ],
     *   &quot;Summary&quot;: {
     *     &quot;TotalCount&quot;: 120,
     *     &quot;MappedCount&quot;: 98,
     *     &quot;UnmappedCount&quot;: 22
     *   },
     *   &quot;MaxResults&quot;: 20,
     *   &quot;NextToken&quot;: &quot;&quot;,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Queries the employee business identity mapping list.</p>
     * 
     * @param request ListDataPermissionCustomerIdentitiesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataPermissionCustomerIdentitiesResponse
     */
    public ListDataPermissionCustomerIdentitiesResponse listDataPermissionCustomerIdentitiesWithOptions(ListDataPermissionCustomerIdentitiesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.connectorId)) {
            query.put("ConnectorId", request.connectorId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            query.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.integrationId)) {
            query.put("IntegrationId", request.integrationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("Keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mappingStatus)) {
            query.put("MappingStatus", request.mappingStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userSourceId)) {
            query.put("UserSourceId", request.userSourceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataPermissionCustomerIdentities"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataPermissionCustomerIdentitiesResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Performs a paged query to retrieve the mapping records and statistical summary of members (including platform users and RAM roles) and business system user IDs under a specified data source permission integration.</li>
     * <li>You must specify either IntegrationId or ConnectorId in the request. If UserSourceId is omitted, the default business identity system of the current database is queried.</li>
     * <li>Supports combined filtering by organization group (GroupId), attach status (MappingStatus), and keyword (Keyword). The results also expose the associated employee ID (EmployeeId) and corporate mailbox (Email) of the members through synchronization to facilitate automated reconciliation.</li>
     * <li>When paging, pass the NextToken returned from the previous page and keep the other filter conditions unchanged. An empty character string for the returned NextToken indicates the last page.</li>
     * </ul>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *   &quot;MappingStatus&quot;: &quot;mapped&quot;,
     *   &quot;MaxResults&quot;: 20
     * }
     * </code></pre>
     * <h2>Successful response example</h2>
     * <pre><code class="language-json">{
     *   &quot;Items&quot;: [
     *     {
     *       &quot;PrincipalType&quot;: &quot;User&quot;,
     *       &quot;PrincipalId&quot;: &quot;ada-1000000000000001&quot;,
     *       &quot;DisplayName&quot;: &quot;Zhang San&quot;,
     *       &quot;EmployeeId&quot;: &quot;084102&quot;,
     *       &quot;Email&quot;: &quot;zhangsan@example.com&quot;,
     *       &quot;DepartmentNames&quot;: [
     *         &quot;East China Sales Department&quot;,
     *         &quot;Retail Operations Group&quot;
     *       ],
     *       &quot;EngineUser&quot;: &quot;ada_u_01j8example001&quot;,
     *       &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;UserSourceBindings&quot;: [
     *         {
     *           &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *           &quot;UserSourceName&quot;: &quot;Retail ERP Account System&quot;,
     *           &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *           &quot;Revision&quot;: 3
     *         }
     *       ],
     *       &quot;AuthorizedTableCount&quot;: 5,
     *       &quot;Revision&quot;: 3
     *     }
     *   ],
     *   &quot;Summary&quot;: {
     *     &quot;TotalCount&quot;: 120,
     *     &quot;MappedCount&quot;: 98,
     *     &quot;UnmappedCount&quot;: 22
     *   },
     *   &quot;MaxResults&quot;: 20,
     *   &quot;NextToken&quot;: &quot;&quot;,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Queries the employee business identity mapping list.</p>
     * 
     * @param request ListDataPermissionCustomerIdentitiesRequest
     * @return ListDataPermissionCustomerIdentitiesResponse
     */
    public ListDataPermissionCustomerIdentitiesResponse listDataPermissionCustomerIdentities(ListDataPermissionCustomerIdentitiesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataPermissionCustomerIdentitiesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Performs a paged query to retrieve the authorization data details for a specified permission granularity in the managed authorization table of the destination database, and returns the permission dimension definitions (<code>Slots</code>), managed table name (<code>ManagedTableName</code>), and total row count (<code>TotalCount</code>) for the granularity.</li>
     * <li>Supports exact filtering by <code>CustomerUserId</code> or fuzzy search by <code>Keyword</code> across business system user IDs, dimension values, and remarks.</li>
     * <li>When paginating, pass the <code>NextToken</code> returned from the previous page and keep the filter conditions unchanged. An empty string for <code>NextToken</code> indicates that the last page is reached.</li>
     * </ul>
     * <h2>Additional response parameter descriptions</h2>
     * <h3><code>Rows[].Dimensions</code></h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>The key corresponds one-to-one with <code>Slots[].Key</code> of the current granularity. The value is text (<code>DataType=text</code>, which can be <code>*</code> when <code>AllowWildcard=true</code> is enabled) or a 64-bit integer (<code>DataType=bigint</code>).</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *   &quot;MaxResults&quot;: 20
     * }
     * </code></pre>
     * <h2>Sample success response</h2>
     * <pre><code class="language-json">{
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;ManagedTableName&quot;: &quot;ada_security.perm_dpgran_01j8example001&quot;,
     *   &quot;Slots&quot;: [
     *     {
     *       &quot;Key&quot;: &quot;region_code&quot;,
     *       &quot;Label&quot;: &quot;Sales region&quot;,
     *       &quot;DataType&quot;: &quot;text&quot;,
     *       &quot;AllowWildcard&quot;: true
     *     },
     *     {
     *       &quot;Key&quot;: &quot;brand_id&quot;,
     *       &quot;Label&quot;: &quot;Brand ID&quot;,
     *       &quot;DataType&quot;: &quot;bigint&quot;,
     *       &quot;AllowWildcard&quot;: false
     *     }
     *   ],
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;MatchedPrincipals&quot;: [
     *         {
     *           &quot;PrincipalType&quot;: &quot;User&quot;,
     *           &quot;PrincipalId&quot;: &quot;ada-1000000000000001&quot;,
     *           &quot;DisplayName&quot;: &quot;Zhang San&quot;
     *         }
     *       ],
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       },
     *       &quot;Remark&quot;: &quot;Store authorization for the East China region&quot;,
     *       &quot;LastRequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;,
     *       &quot;UpdatedAtMs&quot;: 1788332400000
     *     }
     *   ],
     *   &quot;TotalCount&quot;: 1,
     *   &quot;MaxResults&quot;: 20,
     *   &quot;NextToken&quot;: &quot;&quot;,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Queries the authorization data list for a permission granularity.</p>
     * 
     * @param request ListDataPermissionGranularityRowsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataPermissionGranularityRowsResponse
     */
    public ListDataPermissionGranularityRowsResponse listDataPermissionGranularityRowsWithOptions(ListDataPermissionGranularityRowsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customerUserId)) {
            query.put("CustomerUserId", request.customerUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.granularityId)) {
            query.put("GranularityId", request.granularityId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("Keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataPermissionGranularityRows"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataPermissionGranularityRowsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Performs a paged query to retrieve the authorization data details for a specified permission granularity in the managed authorization table of the destination database, and returns the permission dimension definitions (<code>Slots</code>), managed table name (<code>ManagedTableName</code>), and total row count (<code>TotalCount</code>) for the granularity.</li>
     * <li>Supports exact filtering by <code>CustomerUserId</code> or fuzzy search by <code>Keyword</code> across business system user IDs, dimension values, and remarks.</li>
     * <li>When paginating, pass the <code>NextToken</code> returned from the previous page and keep the filter conditions unchanged. An empty string for <code>NextToken</code> indicates that the last page is reached.</li>
     * </ul>
     * <h2>Additional response parameter descriptions</h2>
     * <h3><code>Rows[].Dimensions</code></h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>The key corresponds one-to-one with <code>Slots[].Key</code> of the current granularity. The value is text (<code>DataType=text</code>, which can be <code>*</code> when <code>AllowWildcard=true</code> is enabled) or a 64-bit integer (<code>DataType=bigint</code>).</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *   &quot;MaxResults&quot;: 20
     * }
     * </code></pre>
     * <h2>Sample success response</h2>
     * <pre><code class="language-json">{
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;ManagedTableName&quot;: &quot;ada_security.perm_dpgran_01j8example001&quot;,
     *   &quot;Slots&quot;: [
     *     {
     *       &quot;Key&quot;: &quot;region_code&quot;,
     *       &quot;Label&quot;: &quot;Sales region&quot;,
     *       &quot;DataType&quot;: &quot;text&quot;,
     *       &quot;AllowWildcard&quot;: true
     *     },
     *     {
     *       &quot;Key&quot;: &quot;brand_id&quot;,
     *       &quot;Label&quot;: &quot;Brand ID&quot;,
     *       &quot;DataType&quot;: &quot;bigint&quot;,
     *       &quot;AllowWildcard&quot;: false
     *     }
     *   ],
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;MatchedPrincipals&quot;: [
     *         {
     *           &quot;PrincipalType&quot;: &quot;User&quot;,
     *           &quot;PrincipalId&quot;: &quot;ada-1000000000000001&quot;,
     *           &quot;DisplayName&quot;: &quot;Zhang San&quot;
     *         }
     *       ],
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       },
     *       &quot;Remark&quot;: &quot;Store authorization for the East China region&quot;,
     *       &quot;LastRequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;,
     *       &quot;UpdatedAtMs&quot;: 1788332400000
     *     }
     *   ],
     *   &quot;TotalCount&quot;: 1,
     *   &quot;MaxResults&quot;: 20,
     *   &quot;NextToken&quot;: &quot;&quot;,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Queries the authorization data list for a permission granularity.</p>
     * 
     * @param request ListDataPermissionGranularityRowsRequest
     * @return ListDataPermissionGranularityRowsResponse
     */
    public ListDataPermissionGranularityRowsResponse listDataPermissionGranularityRows(ListDataPermissionGranularityRowsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataPermissionGranularityRowsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Performs a paged query for the summary of embodied operator nodes under the current tenant. The results are sorted in descending order by acceptance time.</li>
     * <li>Supports combined filtering by <code>OperatorId</code>, <code>Keyword</code>, and <code>Statuses</code>. All filters are applied before paging. Omit the corresponding parameters if filtering is not required.</li>
     * <li>The <code>NextToken</code> is attached to the current invoke operation and the set of filter conditions. You can adjust <code>MaxResults</code> when fetching the next page, but changing any filter condition invalidates the original token and returns a <code>400 InvalidNextToken</code> error.</li>
     * <li>The default value of <code>MaxResults</code> is <code>20</code>. If you pass <code>0</code>, the default value is used. If you pass a value greater than <code>100</code>, it is processed as <code>100</code>.</li>
     * <li>If undeclared or duplicate query parameters are passed, a <code>400 InvalidParameter</code> error is returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of operator tasks.</p>
     * 
     * @param request ListEmbodiedOperatorTasksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEmbodiedOperatorTasksResponse
     */
    public ListEmbodiedOperatorTasksResponse listEmbodiedOperatorTasksWithOptions(ListEmbodiedOperatorTasksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("Keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operatorId)) {
            query.put("OperatorId", request.operatorId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statuses)) {
            query.put("Statuses", request.statuses);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEmbodiedOperatorTasks"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEmbodiedOperatorTasksResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Performs a paged query for the summary of embodied operator nodes under the current tenant. The results are sorted in descending order by acceptance time.</li>
     * <li>Supports combined filtering by <code>OperatorId</code>, <code>Keyword</code>, and <code>Statuses</code>. All filters are applied before paging. Omit the corresponding parameters if filtering is not required.</li>
     * <li>The <code>NextToken</code> is attached to the current invoke operation and the set of filter conditions. You can adjust <code>MaxResults</code> when fetching the next page, but changing any filter condition invalidates the original token and returns a <code>400 InvalidNextToken</code> error.</li>
     * <li>The default value of <code>MaxResults</code> is <code>20</code>. If you pass <code>0</code>, the default value is used. If you pass a value greater than <code>100</code>, it is processed as <code>100</code>.</li>
     * <li>If undeclared or duplicate query parameters are passed, a <code>400 InvalidParameter</code> error is returned.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of operator tasks.</p>
     * 
     * @param request ListEmbodiedOperatorTasksRequest
     * @return ListEmbodiedOperatorTasksResponse
     */
    public ListEmbodiedOperatorTasksResponse listEmbodiedOperatorTasks(ListEmbodiedOperatorTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listEmbodiedOperatorTasksWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For text sessions, pass <code>ModelType=text</code> and use <code>MaxResults</code> and <code>NextToken</code> for paging. Obtain the model identifier from <code>Models[].Id</code> and pass it as <code>Params.modelId</code> to SetAgentSessionModel.</li>
     * <li>Visibility in the model catalog does not mean the target session supports the model. After setting the model, refer to the return value of SetAgentSessionModel or the query result of GetAgentSessionModel.</li>
     * <li><code>ThinkingLevels</code> and <code>ThinkingLevel</code> are used for optional thinking level configurations and do not affect the integration flow for selecting a model only.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the text models visible to the current caller for selection when setting a session model.</p>
     * 
     * @param request ListModelsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListModelsResponse
     */
    public ListModelsResponse listModelsWithOptions(ListModelsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelType)) {
            query.put("ModelType", request.modelType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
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
            new TeaPair("action", "ListModels"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListModelsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For text sessions, pass <code>ModelType=text</code> and use <code>MaxResults</code> and <code>NextToken</code> for paging. Obtain the model identifier from <code>Models[].Id</code> and pass it as <code>Params.modelId</code> to SetAgentSessionModel.</li>
     * <li>Visibility in the model catalog does not mean the target session supports the model. After setting the model, refer to the return value of SetAgentSessionModel or the query result of GetAgentSessionModel.</li>
     * <li><code>ThinkingLevels</code> and <code>ThinkingLevel</code> are used for optional thinking level configurations and do not affect the integration flow for selecting a model only.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the text models visible to the current caller for selection when setting a session model.</p>
     * 
     * @param request ListModelsRequest
     * @return ListModelsResponse
     */
    public ListModelsResponse listModels(ListModelsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listModelsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Query and filter: <ul>
     * <li><code>Scope=SYSTEM</code> queries only official skills, and <code>Scope=CUSTOM</code> queries only custom skills. If omitted, both are queried.</li>
     * <li>Custom skills with <code>user</code> visibility are visible only to the creator, while skills with <code>tenant</code> visibility are visible to the current tenant.</li>
     * <li>Supports filtering by <code>CreatorId</code>, <code>Q</code>, and <code>Visibility</code>. <code>Q</code> performs a fuzzy match on the skill name or description.</li>
     * <li>Results are sorted by update time in descending order by default.</li>
     * </ul>
     * </li>
     * <li>Pagination: <ul>
     * <li>Cursor-based pagination uses <code>MaxResults</code> and <code>NextToken</code>. Do not pass <code>NextToken</code> for the first query. For subsequent pages, use the token from the previous response. When using <code>NextToken</code> for subsequent pages, <code>CreatorId</code>, <code>Q</code>, <code>Visibility</code>, <code>Scope</code>, and <code>MaxResults</code> must remain the same as the previous page. If you modify the query conditions, you must restart the query from the first page.</li>
     * <li>Page number-based pagination uses <code>PageNumber</code> and <code>PageSize</code>. If <code>MaxResults</code> is explicitly passed, cursor-based pagination takes precedence. If <code>NextToken</code> is passed, <code>PageNumber</code> is ignored.</li>
     * </ul>
     * </li>
     * <li>Returned content: <ul>
     * <li>This operation returns only skill summaries and does not generate bundle download URLs. To obtain a download URL, call <code>GetSkill</code> and specify <code>Network</code>.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query for skills visible to the current invoker.</p>
     * 
     * @param request ListSkillsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSkillsResponse
     */
    public ListSkillsResponse listSkillsWithOptions(ListSkillsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.creatorId)) {
            query.put("CreatorId", request.creatorId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.q)) {
            query.put("Q", request.q);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            query.put("Scope", request.scope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.visibility)) {
            query.put("Visibility", request.visibility);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSkills"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSkillsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Query and filter: <ul>
     * <li><code>Scope=SYSTEM</code> queries only official skills, and <code>Scope=CUSTOM</code> queries only custom skills. If omitted, both are queried.</li>
     * <li>Custom skills with <code>user</code> visibility are visible only to the creator, while skills with <code>tenant</code> visibility are visible to the current tenant.</li>
     * <li>Supports filtering by <code>CreatorId</code>, <code>Q</code>, and <code>Visibility</code>. <code>Q</code> performs a fuzzy match on the skill name or description.</li>
     * <li>Results are sorted by update time in descending order by default.</li>
     * </ul>
     * </li>
     * <li>Pagination: <ul>
     * <li>Cursor-based pagination uses <code>MaxResults</code> and <code>NextToken</code>. Do not pass <code>NextToken</code> for the first query. For subsequent pages, use the token from the previous response. When using <code>NextToken</code> for subsequent pages, <code>CreatorId</code>, <code>Q</code>, <code>Visibility</code>, <code>Scope</code>, and <code>MaxResults</code> must remain the same as the previous page. If you modify the query conditions, you must restart the query from the first page.</li>
     * <li>Page number-based pagination uses <code>PageNumber</code> and <code>PageSize</code>. If <code>MaxResults</code> is explicitly passed, cursor-based pagination takes precedence. If <code>NextToken</code> is passed, <code>PageNumber</code> is ignored.</li>
     * </ul>
     * </li>
     * <li>Returned content: <ul>
     * <li>This operation returns only skill summaries and does not generate bundle download URLs. To obtain a download URL, call <code>GetSkill</code> and specify <code>Network</code>.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Performs a paging query for skills visible to the current invoker.</p>
     * 
     * @param request ListSkillsRequest
     * @return ListSkillsResponse
     */
    public ListSkillsResponse listSkills(ListSkillsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listSkillsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>A standard load requires only the session ID. It returns the configuration, history, and output to be continuously received. The response is SSE, not a standard JSON message list.</li>
     * <li>When resuming from a disconnection, pass back the actually received cursor, event epoch, and turn ID. History and increments may be returned simultaneously. Existing pages should be rebuilt or deduplicated based on the confirmed cursor. Do not directly append all returned data.</li>
     * <li>During the load process, you may receive pending approvals or questions again. Use the interaction notification that is still valid for this session to call ReplyAgentSession.</li>
     * <li>For an idle session, <code>stopReason=end_turn</code> may only indicate the end of the current load. It cannot be used to determine the success of a previously interrupted turn. You must associate it with the actual desired state of the target turn. If it cannot be determined, keep the result for verification.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Loads session history, receives subsequent output, or resumes Server-Sent Events (SSE) from a saved read position.</p>
     * 
     * @param tmpReq LoadAgentSessionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return LoadAgentSessionResponse
     */
    public LoadAgentSessionResponse loadAgentSessionWithOptions(LoadAgentSessionRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        LoadAgentSessionShrinkRequest request = new LoadAgentSessionShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.params)) {
            request.paramsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.params, "Params", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jsonrpc)) {
            body.put("Jsonrpc", request.jsonrpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramsShrink)) {
            body.put("Params", request.paramsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LoadAgentSession"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LoadAgentSessionResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>A standard load requires only the session ID. It returns the configuration, history, and output to be continuously received. The response is SSE, not a standard JSON message list.</li>
     * <li>When resuming from a disconnection, pass back the actually received cursor, event epoch, and turn ID. History and increments may be returned simultaneously. Existing pages should be rebuilt or deduplicated based on the confirmed cursor. Do not directly append all returned data.</li>
     * <li>During the load process, you may receive pending approvals or questions again. Use the interaction notification that is still valid for this session to call ReplyAgentSession.</li>
     * <li>For an idle session, <code>stopReason=end_turn</code> may only indicate the end of the current load. It cannot be used to determine the success of a previously interrupted turn. You must associate it with the actual desired state of the target turn. If it cannot be determined, keep the result for verification.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Loads session history, receives subsequent output, or resumes Server-Sent Events (SSE) from a saved read position.</p>
     * 
     * @param request LoadAgentSessionRequest
     * @return LoadAgentSessionResponse
     */
    public LoadAgentSessionResponse loadAgentSession(LoadAgentSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.loadAgentSessionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Pass the session ID returned by CreateAgentSession to Params.sessionId and place the user text in Params.prompt.</li>
     * <li>If an execution or pending interaction is already in progress, the default call path rejects new prompts. After receiving an approval or Q&amp;A notification, submit the selection or answer through ReplyAgentSession before you continue reading the original stream.</li>
     * <li>A connection interruption does not cancel the execution. If the result is unknown, call LoadAgentSession to resume reading. Submitting a prompt repeatedly may generate new messages. Duplicate Id values are not deduplicated.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends text to an existing session and continuously receives agent output over Server-Sent Events (SSE).</p>
     * 
     * @param tmpReq PromptAgentSessionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return PromptAgentSessionResponse
     */
    public PromptAgentSessionResponse promptAgentSessionWithOptions(PromptAgentSessionRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        PromptAgentSessionShrinkRequest request = new PromptAgentSessionShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.params)) {
            request.paramsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.params, "Params", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jsonrpc)) {
            body.put("Jsonrpc", request.jsonrpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramsShrink)) {
            body.put("Params", request.paramsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PromptAgentSession"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PromptAgentSessionResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Pass the session ID returned by CreateAgentSession to Params.sessionId and place the user text in Params.prompt.</li>
     * <li>If an execution or pending interaction is already in progress, the default call path rejects new prompts. After receiving an approval or Q&amp;A notification, submit the selection or answer through ReplyAgentSession before you continue reading the original stream.</li>
     * <li>A connection interruption does not cancel the execution. If the result is unknown, call LoadAgentSession to resume reading. Submitting a prompt repeatedly may generate new messages. Duplicate Id values are not deduplicated.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends text to an existing session and continuously receives agent output over Server-Sent Events (SSE).</p>
     * 
     * @param request PromptAgentSessionRequest
     * @return PromptAgentSessionResponse
     */
    public PromptAgentSessionResponse promptAgentSession(PromptAgentSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.promptAgentSessionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Requires OWNER or EDIT permissions. Returns 403 Forbidden.Dashboard if you lack the required permissions.</li>
     * <li>When the target version is in snapshot pattern (viewMode: &quot;snapshot&quot;), all queries in the version must have been executed by using ExecuteDashboardQueries (Settings: AutoPin=true) and their valid results must be automatically pinned. The results must also meet the output contract and budget limits. Returns 409 Dashboard.ResultsNotPinned if any query lacks pinned valid results, and returns 400 InvalidParameter if the pinned results do not meet the output contract or budget limits. In real-time mode (viewMode: &quot;live&quot;), query results do not need to be pinned in advance.</li>
     * <li>Blank HTML dashboards (with no valid display content and no query definitions) cannot be published. The invoke returns 409 Conflict.</li>
     * <li>Uses ExpectedRevision for optimistic concurrent control. Returns 409 Conflict.ResourceVersion if the dashboard has been modified by another request.</li>
     * <li>After a successful publish, invokers with only READ permissions can read the published version and its compiled runtime content by using GetDashboard (Settings: IncludeContent=true).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Publishes a specified version of a dashboard as a publicly visible version.</p>
     * 
     * @param request PublishDashboardVersionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return PublishDashboardVersionResponse
     */
    public PublishDashboardVersionResponse publishDashboardVersionWithOptions(PublishDashboardVersionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dashboardId)) {
            body.put("DashboardId", request.dashboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dashboardVersion)) {
            body.put("DashboardVersion", request.dashboardVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedRevision)) {
            body.put("ExpectedRevision", request.expectedRevision);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PublishDashboardVersion"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PublishDashboardVersionResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Requires OWNER or EDIT permissions. Returns 403 Forbidden.Dashboard if you lack the required permissions.</li>
     * <li>When the target version is in snapshot pattern (viewMode: &quot;snapshot&quot;), all queries in the version must have been executed by using ExecuteDashboardQueries (Settings: AutoPin=true) and their valid results must be automatically pinned. The results must also meet the output contract and budget limits. Returns 409 Dashboard.ResultsNotPinned if any query lacks pinned valid results, and returns 400 InvalidParameter if the pinned results do not meet the output contract or budget limits. In real-time mode (viewMode: &quot;live&quot;), query results do not need to be pinned in advance.</li>
     * <li>Blank HTML dashboards (with no valid display content and no query definitions) cannot be published. The invoke returns 409 Conflict.</li>
     * <li>Uses ExpectedRevision for optimistic concurrent control. Returns 409 Conflict.ResourceVersion if the dashboard has been modified by another request.</li>
     * <li>After a successful publish, invokers with only READ permissions can read the published version and its compiled runtime content by using GetDashboard (Settings: IncludeContent=true).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Publishes a specified version of a dashboard as a publicly visible version.</p>
     * 
     * @param request PublishDashboardVersionRequest
     * @return PublishDashboardVersionResponse
     */
    public PublishDashboardVersionResponse publishDashboardVersion(PublishDashboardVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.publishDashboardVersionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Overwrites all authorization data for a specified business system user ID (<code>CustomerUserId</code>) at the permission granularity with the target full set. This is applicable to scenarios such as employee transfers, permission changes, or permission revocation upon resignation.</li>
     * <li><code>Rows</code> supports 0 to 2,000 rows per request. Passing an empty array <code>[]</code> clears all authorization data for the user at this permission granularity.</li>
     * <li>The <code>Dimensions</code> of each row must contain all dimension codes defined for the permission granularity, and the value types and wildcard configurations must meet the granularity definition. If any row fails validation, the entire overwrite operation is rejected, and the original authorization data remains unchanged.</li>
     * <li>If the optional parameter <code>IntegrationId</code> is provided, the server additionally verifies the ownership relationship between <code>GranularityId</code> and the permission integration.</li>
     * </ul>
     * <h2>Additional request parameter descriptions.</h2>
     * <h3><code>Rows[].Dimensions</code></h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>Required. The key must correspond one-to-one with <code>Slots[].Key</code> in the permission granularity definition. For <code>text</code> dimensions, pass a non-empty string (pass <code>*</code> when wildcards are enabled). For <code>bigint</code> dimensions, pass a 64-bit integer.</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Sample request</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       },
     *       &quot;Remark&quot;: &quot;All brands in East China region&quot;
     *     },
     *     {
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;South China&quot;,
     *         &quot;brand_id&quot;: 1002
     *       },
     *       &quot;Remark&quot;: &quot;South China region collaboration&quot;
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Sample success response</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *   &quot;PreviousRowCount&quot;: 1,
     *   &quot;CurrentRowCount&quot;: 2,
     *   &quot;AddedCount&quot;: 1,
     *   &quot;RemovedCount&quot;: 0,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Overwrites the authorization data for a user at a specified permission granularity.</p>
     * 
     * @param tmpReq ReplaceDataPermissionUserGranularityRowsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ReplaceDataPermissionUserGranularityRowsResponse
     */
    public ReplaceDataPermissionUserGranularityRowsResponse replaceDataPermissionUserGranularityRowsWithOptions(ReplaceDataPermissionUserGranularityRowsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ReplaceDataPermissionUserGranularityRowsShrinkRequest request = new ReplaceDataPermissionUserGranularityRowsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.rows)) {
            request.rowsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.rows, "Rows", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customerUserId)) {
            body.put("CustomerUserId", request.customerUserId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.granularityId)) {
            body.put("GranularityId", request.granularityId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.integrationId)) {
            body.put("IntegrationId", request.integrationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rowsShrink)) {
            body.put("Rows", request.rowsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ReplaceDataPermissionUserGranularityRows"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ReplaceDataPermissionUserGranularityRowsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Overwrites all authorization data for a specified business system user ID (<code>CustomerUserId</code>) at the permission granularity with the target full set. This is applicable to scenarios such as employee transfers, permission changes, or permission revocation upon resignation.</li>
     * <li><code>Rows</code> supports 0 to 2,000 rows per request. Passing an empty array <code>[]</code> clears all authorization data for the user at this permission granularity.</li>
     * <li>The <code>Dimensions</code> of each row must contain all dimension codes defined for the permission granularity, and the value types and wildcard configurations must meet the granularity definition. If any row fails validation, the entire overwrite operation is rejected, and the original authorization data remains unchanged.</li>
     * <li>If the optional parameter <code>IntegrationId</code> is provided, the server additionally verifies the ownership relationship between <code>GranularityId</code> and the permission integration.</li>
     * </ul>
     * <h2>Additional request parameter descriptions.</h2>
     * <h3><code>Rows[].Dimensions</code></h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>Required. The key must correspond one-to-one with <code>Slots[].Key</code> in the permission granularity definition. For <code>text</code> dimensions, pass a non-empty string (pass <code>*</code> when wildcards are enabled). For <code>bigint</code> dimensions, pass a 64-bit integer.</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Sample request</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       },
     *       &quot;Remark&quot;: &quot;All brands in East China region&quot;
     *     },
     *     {
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;South China&quot;,
     *         &quot;brand_id&quot;: 1002
     *       },
     *       &quot;Remark&quot;: &quot;South China region collaboration&quot;
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Sample success response</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *   &quot;PreviousRowCount&quot;: 1,
     *   &quot;CurrentRowCount&quot;: 2,
     *   &quot;AddedCount&quot;: 1,
     *   &quot;RemovedCount&quot;: 0,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Overwrites the authorization data for a user at a specified permission granularity.</p>
     * 
     * @param request ReplaceDataPermissionUserGranularityRowsRequest
     * @return ReplaceDataPermissionUserGranularityRowsResponse
     */
    public ReplaceDataPermissionUserGranularityRowsResponse replaceDataPermissionUserGranularityRows(ReplaceDataPermissionUserGranularityRowsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.replaceDataPermissionUserGranularityRowsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Read <code>data.sessionId</code>, <code>data.requestId</code>, and <code>data.options</code> from the <code>permission_request</code> notification of PromptAgentSession or LoadAgentSession. This operation uses the interaction ID, not the tool invocation ID or the server-side RequestId.</li>
     * <li>When selecting an action, use the <code>optionId</code> actually provided in the notification. For Q&amp;A scenarios, you must also write the question key and answer text into <code>answers</code>. Do not pass this field for regular tool approvals.</li>
     * <li><code>accepted=true</code> only indicates that the reply has been accepted. Subsequent output is still read through Prompt/Load. <code>false</code> indicates that the reply is not adopted this time. You should reload the current interaction and not automatically change to approve other requests.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits the approval choice or question answer for the current pending interaction.</p>
     * 
     * @param tmpReq ReplyAgentSessionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ReplyAgentSessionResponse
     */
    public ReplyAgentSessionResponse replyAgentSessionWithOptions(ReplyAgentSessionRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ReplyAgentSessionShrinkRequest request = new ReplyAgentSessionShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.params)) {
            request.paramsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.params, "Params", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jsonrpc)) {
            body.put("Jsonrpc", request.jsonrpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramsShrink)) {
            body.put("Params", request.paramsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ReplyAgentSession"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ReplyAgentSessionResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Read <code>data.sessionId</code>, <code>data.requestId</code>, and <code>data.options</code> from the <code>permission_request</code> notification of PromptAgentSession or LoadAgentSession. This operation uses the interaction ID, not the tool invocation ID or the server-side RequestId.</li>
     * <li>When selecting an action, use the <code>optionId</code> actually provided in the notification. For Q&amp;A scenarios, you must also write the question key and answer text into <code>answers</code>. Do not pass this field for regular tool approvals.</li>
     * <li><code>accepted=true</code> only indicates that the reply has been accepted. Subsequent output is still read through Prompt/Load. <code>false</code> indicates that the reply is not adopted this time. You should reload the current interaction and not automatically change to approve other requests.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits the approval choice or question answer for the current pending interaction.</p>
     * 
     * @param request ReplyAgentSessionRequest
     * @return ReplyAgentSessionResponse
     */
    public ReplyAgentSessionResponse replyAgentSession(ReplyAgentSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.replyAgentSessionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>The restoration does not overwrite or delete historical versions. Instead, it creates a new incremented version based on the author source, filter values, and valid query bindings of the target historical version. The <code>ChangeOrigin</code> of the new version is recorded as <code>MANUAL</code>, and the <code>RestoredFromVersion</code> is recorded as the source version number.</li>
     * <li>You must have <code>OWNER</code> or <code>EDIT</code> permissions. If you do not have the required permissions, a <code>403 Forbidden.Dashboard</code> error is returned.</li>
     * <li>Optimistic concurrency control is implemented by using <code>ExpectedRevision</code>. If the dashboard has been modified by another request, a <code>409 Conflict.ResourceVersion</code> error is returned.</li>
     * <li>The new version generated by the restoration is not automatically published. To make it take effect, call <code>PublishDashboardVersion</code>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Restores a dashboard to a specified historical version and generates a new version.</p>
     * 
     * @param request RestoreDashboardVersionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RestoreDashboardVersionResponse
     */
    public RestoreDashboardVersionResponse restoreDashboardVersionWithOptions(RestoreDashboardVersionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dashboardId)) {
            body.put("DashboardId", request.dashboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dashboardVersion)) {
            body.put("DashboardVersion", request.dashboardVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedRevision)) {
            body.put("ExpectedRevision", request.expectedRevision);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RestoreDashboardVersion"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RestoreDashboardVersionResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>The restoration does not overwrite or delete historical versions. Instead, it creates a new incremented version based on the author source, filter values, and valid query bindings of the target historical version. The <code>ChangeOrigin</code> of the new version is recorded as <code>MANUAL</code>, and the <code>RestoredFromVersion</code> is recorded as the source version number.</li>
     * <li>You must have <code>OWNER</code> or <code>EDIT</code> permissions. If you do not have the required permissions, a <code>403 Forbidden.Dashboard</code> error is returned.</li>
     * <li>Optimistic concurrency control is implemented by using <code>ExpectedRevision</code>. If the dashboard has been modified by another request, a <code>409 Conflict.ResourceVersion</code> error is returned.</li>
     * <li>The new version generated by the restoration is not automatically published. To make it take effect, call <code>PublishDashboardVersion</code>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Restores a dashboard to a specified historical version and generates a new version.</p>
     * 
     * @param request RestoreDashboardVersionRequest
     * @return RestoreDashboardVersionResponse
     */
    public RestoreDashboardVersionResponse restoreDashboardVersion(RestoreDashboardVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.restoreDashboardVersionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Saves or queries the global workflow configuration by tenant and region. The content is sensitive information.</p>
     * 
     * <b>summary</b> : 
     * <p>Saves the global workflow configuration.</p>
     * 
     * @param request SaveWorkflowGlobalEnvRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SaveWorkflowGlobalEnvResponse
     */
    public SaveWorkflowGlobalEnvResponse saveWorkflowGlobalEnvWithOptions(SaveWorkflowGlobalEnvRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            body.put("Content", request.content);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SaveWorkflowGlobalEnv"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SaveWorkflowGlobalEnvResponse());
    }

    /**
     * <b>description</b> :
     * <p>Saves or queries the global workflow configuration by tenant and region. The content is sensitive information.</p>
     * 
     * <b>summary</b> : 
     * <p>Saves the global workflow configuration.</p>
     * 
     * @param request SaveWorkflowGlobalEnvRequest
     * @return SaveWorkflowGlobalEnvResponse
     */
    public SaveWorkflowGlobalEnvResponse saveWorkflowGlobalEnv(SaveWorkflowGlobalEnvRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.saveWorkflowGlobalEnvWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Pass the <code>sessionId</code> returned by CreateAgentSession and the <code>Models[].Id</code> returned by ListModels as <code>Params.sessionId</code> and <code>Params.modelId</code>, respectively. The visibility of a model in the model catalog does not mean that the target session supports the model. The final validation is performed by the target session.</li>
     * <li><code>modelId</code> is required. When you only modify the model, you can omit <code>thinkingLevel</code>. For more information about how to configure the thinking level, see the supplementary description of request parameters.</li>
     * <li>This operation only modifies the target session and does not modify the global default model of the agent or account. The session may deny configuration modifications during execution, and switching during runtime is not guaranteed to be supported.</li>
     * <li>The model and thinking level settings are applied step by step. If the call fails, the model may have already been changed, and an overall rollback is not guaranteed. You should call GetAgentSessionModel to query the current configuration before deciding on subsequent operations. After a successful call, you can read the actual effective values from the returned result.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sets the model used by a session and optionally configures the thinking level.</p>
     * 
     * @param tmpReq SetAgentSessionModelRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetAgentSessionModelResponse
     */
    public SetAgentSessionModelResponse setAgentSessionModelWithOptions(SetAgentSessionModelRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SetAgentSessionModelShrinkRequest request = new SetAgentSessionModelShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.params)) {
            request.paramsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.params, "Params", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            body.put("Id", request.id);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jsonrpc)) {
            body.put("Jsonrpc", request.jsonrpc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paramsShrink)) {
            body.put("Params", request.paramsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetAgentSessionModel"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetAgentSessionModelResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Pass the <code>sessionId</code> returned by CreateAgentSession and the <code>Models[].Id</code> returned by ListModels as <code>Params.sessionId</code> and <code>Params.modelId</code>, respectively. The visibility of a model in the model catalog does not mean that the target session supports the model. The final validation is performed by the target session.</li>
     * <li><code>modelId</code> is required. When you only modify the model, you can omit <code>thinkingLevel</code>. For more information about how to configure the thinking level, see the supplementary description of request parameters.</li>
     * <li>This operation only modifies the target session and does not modify the global default model of the agent or account. The session may deny configuration modifications during execution, and switching during runtime is not guaranteed to be supported.</li>
     * <li>The model and thinking level settings are applied step by step. If the call fails, the model may have already been changed, and an overall rollback is not guaranteed. You should call GetAgentSessionModel to query the current configuration before deciding on subsequent operations. After a successful call, you can read the actual effective values from the returned result.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sets the model used by a session and optionally configures the thinking level.</p>
     * 
     * @param request SetAgentSessionModelRequest
     * @return SetAgentSessionModelResponse
     */
    public SetAgentSessionModelResponse setAgentSessionModel(SetAgentSessionModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setAgentSessionModelWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Submits a fully managed embodied operator task. Currently, <code>embodied_precheck_mc</code> (post-collection video quality check, default version <code>v1.0.0</code>) is publicly available.</li>
     * <li>A successful acceptance only indicates that the task has been created and a <code>TaskId</code> and an initial <code>State</code> (typically <code>accepted</code>) are returned. It does not mean that the remote execution is complete. Use <code>GetEmbodiedOperatorTask</code> to query the execution status, progress, and actual result directory.</li>
     * <li><code>ClientToken</code> provides idempotency protection at the main account and caller dimension. Replaying a request with the same business parameters returns the original task. Reusing the same token with different business parameters returns <code>409 EmbodiedOperator.IdempotencyConflict</code>.</li>
     * <li>The task creation operation verifies the operator access permissions for the main account. If the account is not in the whitelist, <code>403 EmbodiedOperator.AccessDenied</code> is returned. The system also verifies the commercial activation and readiness status of the MaxCompute operator in the current region. If the operator is not activated, suspended, or not ready, <code>409 McOperatorProductNotOpened</code>, <code>McOperatorProductInactive</code>, or <code>EmbodiedOperator.McProductNotReady</code> is returned, respectively.</li>
     * <li><code>TargetSourceId</code> is only allowed for native OSS HTTPS signed videos (<code>OSS_VIDEO</code> without <code>SourceId</code>) or read-only public datasets (<code>DATASET_VERSION</code>) of <code>embodied_precheck_mc</code>. It is used to write outputs to a writable OSS data source owned by the customer. Passing this parameter for other input patterns returns <code>400 InvalidParameter</code>. For the preceding two input types, if only the customer <code>OutputUri</code> is specified without <code>TargetSourceId</code>, <code>403 Forbidden</code> is returned. After <code>TargetSourceId</code> is specified, the platform also stages the input video to the target customer OSS. Evaluate the storage usage and write permissions accordingly.</li>
     * <li>For a single-video quality check task (<code>OSS_VIDEO</code>), if <code>OutputUri</code> is explicitly specified, the report is written to this directory with the file name <code>&lt;TaskId&gt;.json</code>. If no directory is specified or batch input (<code>OSS_PATH</code> or <code>DATASET_VERSION</code>) is used, refer to the actual result directory returned by <code>GetEmbodiedOperatorTask</code>. <code>OutputUri</code> must be within the scope of an authorized writable data source and must not overlap with the input path or a registered dataset directory.</li>
     * <li>In <code>DATASET_VERSION</code> mode, if <code>VersionId</code> is omitted or an empty string is passed, the system automatically parses and freezes the latest published version during the acceptance phase. Subsequent retries with the same <code>ClientToken</code> will not drift due to the release of a new version.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits an operator task.</p>
     * 
     * @param tmpReq SubmitEmbodiedOperatorTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitEmbodiedOperatorTaskResponse
     */
    public SubmitEmbodiedOperatorTaskResponse submitEmbodiedOperatorTaskWithOptions(SubmitEmbodiedOperatorTaskRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SubmitEmbodiedOperatorTaskShrinkRequest request = new SubmitEmbodiedOperatorTaskShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.input)) {
            request.inputShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.input, "Input", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.parameters)) {
            request.parametersShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.parameters, "Parameters", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inputShrink)) {
            body.put("Input", request.inputShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operatorId)) {
            body.put("OperatorId", request.operatorId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operatorVersion)) {
            body.put("OperatorVersion", request.operatorVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outputUri)) {
            body.put("OutputUri", request.outputUri);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parametersShrink)) {
            body.put("Parameters", request.parametersShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetSourceId)) {
            body.put("TargetSourceId", request.targetSourceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitEmbodiedOperatorTask"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitEmbodiedOperatorTaskResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Submits a fully managed embodied operator task. Currently, <code>embodied_precheck_mc</code> (post-collection video quality check, default version <code>v1.0.0</code>) is publicly available.</li>
     * <li>A successful acceptance only indicates that the task has been created and a <code>TaskId</code> and an initial <code>State</code> (typically <code>accepted</code>) are returned. It does not mean that the remote execution is complete. Use <code>GetEmbodiedOperatorTask</code> to query the execution status, progress, and actual result directory.</li>
     * <li><code>ClientToken</code> provides idempotency protection at the main account and caller dimension. Replaying a request with the same business parameters returns the original task. Reusing the same token with different business parameters returns <code>409 EmbodiedOperator.IdempotencyConflict</code>.</li>
     * <li>The task creation operation verifies the operator access permissions for the main account. If the account is not in the whitelist, <code>403 EmbodiedOperator.AccessDenied</code> is returned. The system also verifies the commercial activation and readiness status of the MaxCompute operator in the current region. If the operator is not activated, suspended, or not ready, <code>409 McOperatorProductNotOpened</code>, <code>McOperatorProductInactive</code>, or <code>EmbodiedOperator.McProductNotReady</code> is returned, respectively.</li>
     * <li><code>TargetSourceId</code> is only allowed for native OSS HTTPS signed videos (<code>OSS_VIDEO</code> without <code>SourceId</code>) or read-only public datasets (<code>DATASET_VERSION</code>) of <code>embodied_precheck_mc</code>. It is used to write outputs to a writable OSS data source owned by the customer. Passing this parameter for other input patterns returns <code>400 InvalidParameter</code>. For the preceding two input types, if only the customer <code>OutputUri</code> is specified without <code>TargetSourceId</code>, <code>403 Forbidden</code> is returned. After <code>TargetSourceId</code> is specified, the platform also stages the input video to the target customer OSS. Evaluate the storage usage and write permissions accordingly.</li>
     * <li>For a single-video quality check task (<code>OSS_VIDEO</code>), if <code>OutputUri</code> is explicitly specified, the report is written to this directory with the file name <code>&lt;TaskId&gt;.json</code>. If no directory is specified or batch input (<code>OSS_PATH</code> or <code>DATASET_VERSION</code>) is used, refer to the actual result directory returned by <code>GetEmbodiedOperatorTask</code>. <code>OutputUri</code> must be within the scope of an authorized writable data source and must not overlap with the input path or a registered dataset directory.</li>
     * <li>In <code>DATASET_VERSION</code> mode, if <code>VersionId</code> is omitted or an empty string is passed, the system automatically parses and freezes the latest published version during the acceptance phase. Subsequent retries with the same <code>ClientToken</code> will not drift due to the release of a new version.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits an operator task.</p>
     * 
     * @param request SubmitEmbodiedOperatorTaskRequest
     * @return SubmitEmbodiedOperatorTaskResponse
     */
    public SubmitEmbodiedOperatorTaskResponse submitEmbodiedOperatorTask(SubmitEmbodiedOperatorTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitEmbodiedOperatorTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><code>Name</code> is used only to locate the agent and cannot be modified after creation.</li>
     * <li>Each agent can be bound to only one knowledge base.</li>
     * <li><code>Tools</code> is updated according to the rules below. If <code>Skills</code> or <code>KnowledgeBases</code> is not passed, the original value is retained. If a non-empty array is passed, it replaces the original value entirely. If an empty array is passed, the corresponding binding is removed. Other optional fields retain their original values if not passed.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the configuration of an agent.</p>
     * 
     * @param request UpdateAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAgentResponse
     */
    public UpdateAgentResponse updateAgentWithOptions(UpdateAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("DisplayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedVersion)) {
            body.put("ExpectedVersion", request.expectedVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeBases)) {
            body.put("KnowledgeBases", request.knowledgeBases);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skills)) {
            body.put("Skills", request.skills);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.systemPrompt)) {
            body.put("SystemPrompt", request.systemPrompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tools)) {
            body.put("Tools", request.tools);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.visibility)) {
            body.put("Visibility", request.visibility);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAgent"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAgentResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><code>Name</code> is used only to locate the agent and cannot be modified after creation.</li>
     * <li>Each agent can be bound to only one knowledge base.</li>
     * <li><code>Tools</code> is updated according to the rules below. If <code>Skills</code> or <code>KnowledgeBases</code> is not passed, the original value is retained. If a non-empty array is passed, it replaces the original value entirely. If an empty array is passed, the corresponding binding is removed. Other optional fields retain their original values if not passed.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the configuration of an agent.</p>
     * 
     * @param request UpdateAgentRequest
     * @return UpdateAgentResponse
     */
    public UpdateAgentResponse updateAgent(UpdateAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateAgentWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supports two types of updates (both protected by the <code>ExpectedRevision</code> optimistic concurrency lock):<ul>
     * <li><strong>Metadata-only update</strong>: Pass only <code>Name</code>, <code>Title</code>, or <code>Description</code> (at least one is required). This does not create a new version or change the currently published version number. <code>FilterValues</code> or <code>CommitMessage</code> cannot be passed alone.</li>
     * <li><strong>Content version update</strong>: Pass <code>Source</code>, <code>SourceUploadId</code>, or <code>Patch</code> (choose one; can be combined with <code>Name</code>, <code>Title</code>, <code>Description</code>, <code>FilterValues</code>, or <code>CommitMessage</code>). The server performs static compilation and security validation, creates a new version, and returns the <code>Version</code> and the latest <code>Revision</code>. The <code>Patch</code> size is limited to 64 KiB and only allows partial merging of <code>meta</code>, <code>filters</code>, and <code>queries</code> (direct modification of HTML is not supported).</li>
     * </ul>
     * </li>
     * <li>Requires <code>OWNER</code> or <code>EDIT</code> permissions for the dashboard. Returns <code>403 Forbidden.Dashboard</code> if you do not have the required permissions.</li>
     * <li>Returns <code>409 Conflict.ResourceVersion</code> on optimistic concurrency conflicts. The caller should call <code>GetDashboard</code> to obtain the latest <code>Revision</code> and then retry.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates dashboard metadata or creates a new version based on source code or a partial patch.</p>
     * 
     * @param request UpdateDashboardRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDashboardResponse
     */
    public UpdateDashboardResponse updateDashboardWithOptions(UpdateDashboardRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.commitMessage)) {
            body.put("CommitMessage", request.commitMessage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dashboardId)) {
            body.put("DashboardId", request.dashboardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedRevision)) {
            body.put("ExpectedRevision", request.expectedRevision);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterValues)) {
            body.put("FilterValues", request.filterValues);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.patch)) {
            body.put("Patch", request.patch);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            body.put("Source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceUploadId)) {
            body.put("SourceUploadId", request.sourceUploadId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.thumbnailUploadId)) {
            body.put("ThumbnailUploadId", request.thumbnailUploadId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.thumbnailVersion)) {
            body.put("ThumbnailVersion", request.thumbnailVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            body.put("Title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDashboard"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDashboardResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supports two types of updates (both protected by the <code>ExpectedRevision</code> optimistic concurrency lock):<ul>
     * <li><strong>Metadata-only update</strong>: Pass only <code>Name</code>, <code>Title</code>, or <code>Description</code> (at least one is required). This does not create a new version or change the currently published version number. <code>FilterValues</code> or <code>CommitMessage</code> cannot be passed alone.</li>
     * <li><strong>Content version update</strong>: Pass <code>Source</code>, <code>SourceUploadId</code>, or <code>Patch</code> (choose one; can be combined with <code>Name</code>, <code>Title</code>, <code>Description</code>, <code>FilterValues</code>, or <code>CommitMessage</code>). The server performs static compilation and security validation, creates a new version, and returns the <code>Version</code> and the latest <code>Revision</code>. The <code>Patch</code> size is limited to 64 KiB and only allows partial merging of <code>meta</code>, <code>filters</code>, and <code>queries</code> (direct modification of HTML is not supported).</li>
     * </ul>
     * </li>
     * <li>Requires <code>OWNER</code> or <code>EDIT</code> permissions for the dashboard. Returns <code>403 Forbidden.Dashboard</code> if you do not have the required permissions.</li>
     * <li>Returns <code>409 Conflict.ResourceVersion</code> on optimistic concurrency conflicts. The caller should call <code>GetDashboard</code> to obtain the latest <code>Revision</code> and then retry.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates dashboard metadata or creates a new version based on source code or a partial patch.</p>
     * 
     * @param request UpdateDashboardRequest
     * @return UpdateDashboardResponse
     */
    public UpdateDashboardResponse updateDashboard(UpdateDashboardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateDashboardWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Update rules:<ul>
     * <li><code>Name</code> is used only to locate the skill and cannot be modified.</li>
     * <li>The caller must be the creator of the skill or the root account of the tenant that has permissions to manage the tenant-level skill.</li>
     * </ul>
     * </li>
     * <li>Replacement rules:<ul>
     * <li>If <code>Description</code> and <code>Visibility</code> are omitted, their original values are retained. Passing <code>null</code> is treated as omission and cannot be used to clear the original values.</li>
     * <li><code>Metadata</code> is replaced as a whole, not merged incrementally. If <code>Metadata</code> is omitted, the original content is retained. If it is passed, old fields not included in the new object are deleted.</li>
     * <li>When modifying only <code>Description</code> or <code>Visibility</code>, do not pass <code>Metadata</code> or an empty object <code>{}</code>. An empty object replaces the original metadata with an empty object.</li>
     * </ul>
     * </li>
     * <li>Content sources:<ul>
     * <li>When replacing the body or bundle, you must choose exactly one of <code>skillMd</code>, <code>transitId</code>, or <code>bundleUrl</code>.</li>
     * <li>For the field formats of the three sources, the Transit upload confirmation process, and the <code>bundleUrl</code> restrictions, refer to CreateSkill. Pass the selected source in <code>UpdateSkill.Metadata</code>.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates a skill.</p>
     * 
     * @param request UpdateSkillRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSkillResponse
     */
    public UpdateSkillResponse updateSkillWithOptions(UpdateSkillRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("DisplayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedVersion)) {
            body.put("ExpectedVersion", request.expectedVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metadata)) {
            body.put("Metadata", request.metadata);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.visibility)) {
            body.put("Visibility", request.visibility);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSkill"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSkillResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Update rules:<ul>
     * <li><code>Name</code> is used only to locate the skill and cannot be modified.</li>
     * <li>The caller must be the creator of the skill or the root account of the tenant that has permissions to manage the tenant-level skill.</li>
     * </ul>
     * </li>
     * <li>Replacement rules:<ul>
     * <li>If <code>Description</code> and <code>Visibility</code> are omitted, their original values are retained. Passing <code>null</code> is treated as omission and cannot be used to clear the original values.</li>
     * <li><code>Metadata</code> is replaced as a whole, not merged incrementally. If <code>Metadata</code> is omitted, the original content is retained. If it is passed, old fields not included in the new object are deleted.</li>
     * <li>When modifying only <code>Description</code> or <code>Visibility</code>, do not pass <code>Metadata</code> or an empty object <code>{}</code>. An empty object replaces the original metadata with an empty object.</li>
     * </ul>
     * </li>
     * <li>Content sources:<ul>
     * <li>When replacing the body or bundle, you must choose exactly one of <code>skillMd</code>, <code>transitId</code>, or <code>bundleUrl</code>.</li>
     * <li>For the field formats of the three sources, the Transit upload confirmation process, and the <code>bundleUrl</code> restrictions, refer to CreateSkill. Pass the selected source in <code>UpdateSkill.Metadata</code>.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates a skill.</p>
     * 
     * @param request UpdateSkillRequest
     * @return UpdateSkillResponse
     */
    public UpdateSkillResponse updateSkill(UpdateSkillRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateSkillWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Incrementally inserts or updates authorization data rows in the managed authorization table for a specified permission granularity. The write operation is idempotent based on the composite key of <code>CustomerUserId</code> and all permission dimension values.</li>
     * <li>The <code>Rows</code> parameter supports 1 to 1,000 rows per request. The <code>Dimensions</code> field in each row must contain all dimension codes defined for the permission granularity, and the value types must match the dimension definitions. Pass a string for <code>text</code> dimensions and a 64-bit integer for <code>bigint</code> dimensions. You can pass <code>*</code> only for <code>text</code> dimensions where <code>AllowWildcard</code> is set to <code>true</code>.</li>
     * <li>If the optional <code>IntegrationId</code> parameter is provided, the server additionally verifies the ownership relationship between the <code>GranularityId</code> and the permission integration.</li>
     * <li>If any row has a missing dimension, a type mismatch, or a <code>*</code> value for a dimension where wildcards are not enabled, the entire batch request returns a parameter error and no data is written to the database.</li>
     * </ul>
     * <h2>Additional request parameter descriptions.</h2>
     * <h3><code>Rows[].Dimensions</code></h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>Required. The key must correspond one-to-one with <code>Slots[].Key</code> in the permission granularity definition. Pass a non-empty string for <code>text</code> dimensions (you can pass <code>*</code> if wildcards are enabled) and a 64-bit integer for <code>bigint</code> dimensions.</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       },
     *       &quot;Remark&quot;: &quot;Store authorization for the East China region&quot;
     *     },
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_002&quot;,
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;*&quot;,
     *         &quot;brand_id&quot;: 1002
     *       },
     *       &quot;Remark&quot;: &quot;Brand manager for all regions&quot;
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Success response example</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;UpsertedCount&quot;: 2,
     *   &quot;TotalCount&quot;: 25,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Incrementally writes authorization data for a permission granularity.</p>
     * 
     * @param tmpReq UpsertDataPermissionGranularityRowsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpsertDataPermissionGranularityRowsResponse
     */
    public UpsertDataPermissionGranularityRowsResponse upsertDataPermissionGranularityRowsWithOptions(UpsertDataPermissionGranularityRowsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpsertDataPermissionGranularityRowsShrinkRequest request = new UpsertDataPermissionGranularityRowsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.rows)) {
            request.rowsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.rows, "Rows", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.granularityId)) {
            body.put("GranularityId", request.granularityId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.integrationId)) {
            body.put("IntegrationId", request.integrationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rowsShrink)) {
            body.put("Rows", request.rowsShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpsertDataPermissionGranularityRows"),
            new TeaPair("version", "2026-07-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpsertDataPermissionGranularityRowsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Incrementally inserts or updates authorization data rows in the managed authorization table for a specified permission granularity. The write operation is idempotent based on the composite key of <code>CustomerUserId</code> and all permission dimension values.</li>
     * <li>The <code>Rows</code> parameter supports 1 to 1,000 rows per request. The <code>Dimensions</code> field in each row must contain all dimension codes defined for the permission granularity, and the value types must match the dimension definitions. Pass a string for <code>text</code> dimensions and a 64-bit integer for <code>bigint</code> dimensions. You can pass <code>*</code> only for <code>text</code> dimensions where <code>AllowWildcard</code> is set to <code>true</code>.</li>
     * <li>If the optional <code>IntegrationId</code> parameter is provided, the server additionally verifies the ownership relationship between the <code>GranularityId</code> and the permission integration.</li>
     * <li>If any row has a missing dimension, a type mismatch, or a <code>*</code> value for a dimension where wildcards are not enabled, the entire batch request returns a parameter error and no data is written to the database.</li>
     * </ul>
     * <h2>Additional request parameter descriptions.</h2>
     * <h3><code>Rows[].Dimensions</code></h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>Required. The key must correspond one-to-one with <code>Slots[].Key</code> in the permission granularity definition. Pass a non-empty string for <code>text</code> dimensions (you can pass <code>*</code> if wildcards are enabled) and a 64-bit integer for <code>bigint</code> dimensions.</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       },
     *       &quot;Remark&quot;: &quot;Store authorization for the East China region&quot;
     *     },
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_002&quot;,
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;*&quot;,
     *         &quot;brand_id&quot;: 1002
     *       },
     *       &quot;Remark&quot;: &quot;Brand manager for all regions&quot;
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Success response example</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;UpsertedCount&quot;: 2,
     *   &quot;TotalCount&quot;: 25,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * <b>summary</b> : 
     * <p>Incrementally writes authorization data for a permission granularity.</p>
     * 
     * @param request UpsertDataPermissionGranularityRowsRequest
     * @return UpsertDataPermissionGranularityRowsResponse
     */
    public UpsertDataPermissionGranularityRowsResponse upsertDataPermissionGranularityRows(UpsertDataPermissionGranularityRowsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.upsertDataPermissionGranularityRowsWithOptions(request, runtime);
    }
}
