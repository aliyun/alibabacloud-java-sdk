// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agenthitldata20260810;

import com.aliyun.tea.*;
import com.aliyun.agenthitldata20260810.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        final String __userAgentInitialEndpoint = super._endpoint;
        this._productId = "AgentHITLData";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("agenthitldata", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <b>summary</b> : 
     * <p>Queries the details of an approval request based on the approval request ID, including the action plan, risk summary, approval status, assigned approvers, and actual processing records. You can obtain the approval request ID by calling ListApprovals.</p>
     * 
     * @param request GetApprovalRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetApprovalResponse
     */
    public GetApprovalResponse getApprovalWithOptions(GetApprovalRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.approvalReqId)) {
            query.put("ApprovalReqId", request.approvalReqId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetApproval"),
            new TeaPair("version", "2026-08-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetApprovalResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an approval request based on the approval request ID, including the action plan, risk summary, approval status, assigned approvers, and actual processing records. You can obtain the approval request ID by calling ListApprovals.</p>
     * 
     * @param request GetApprovalRequest
     * @return GetApprovalResponse
     */
    public GetApprovalResponse getApproval(GetApprovalRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getApprovalWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries approval summaries by view with paging and supports filtering by approval status. You can invoke GetApprovalDetail with the returned approval ID to view the operation plan and approver information.</p>
     * 
     * @param request ListApprovalsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListApprovalsResponse
     */
    public ListApprovalsResponse listApprovalsWithOptions(ListApprovalsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statusFilter)) {
            query.put("StatusFilter", request.statusFilter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.viewType)) {
            query.put("ViewType", request.viewType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListApprovals"),
            new TeaPair("version", "2026-08-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListApprovalsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries approval summaries by view with paging and supports filtering by approval status. You can invoke GetApprovalDetail with the returned approval ID to view the operation plan and approver information.</p>
     * 
     * @param request ListApprovalsRequest
     * @return ListApprovalsResponse
     */
    public ListApprovalsResponse listApprovals(ListApprovalsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listApprovalsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Approves, rejects, or recalls a pending approval ticket and returns the processed status. You can use GetApprovalDetail to view the operation plan, current status, and designated approvers.</p>
     * 
     * @param request ProcessApprovalRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ProcessApprovalResponse
     */
    public ProcessApprovalResponse processApprovalWithOptions(ProcessApprovalRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.approvalReqId)) {
            query.put("ApprovalReqId", request.approvalReqId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.decision)) {
            query.put("Decision", request.decision);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.postApprovalExecutionMode)) {
            query.put("PostApprovalExecutionMode", request.postApprovalExecutionMode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ProcessApproval"),
            new TeaPair("version", "2026-08-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ProcessApprovalResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Approves, rejects, or recalls a pending approval ticket and returns the processed status. You can use GetApprovalDetail to view the operation plan, current status, and designated approvers.</p>
     * 
     * @param request ProcessApprovalRequest
     * @return ProcessApprovalResponse
     */
    public ProcessApprovalResponse processApproval(ProcessApprovalRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.processApprovalWithOptions(request, runtime);
    }
}
