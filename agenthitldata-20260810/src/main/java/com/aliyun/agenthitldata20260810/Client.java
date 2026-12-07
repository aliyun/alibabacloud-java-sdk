// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agenthitldata20260810;

import com.aliyun.tea.*;
import com.aliyun.agenthitldata20260810.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "AgentHITLData";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("agenthitldata", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Queries the details of an approval ticket by approval ticket ID, including the action plan, risk summary, approval status, assigned approvers, and actual processing records. You can obtain the approval ticket ID by calling ListApprovals.</p>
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
     * <p>Queries the details of an approval ticket by approval ticket ID, including the action plan, risk summary, approval status, assigned approvers, and actual processing records. You can obtain the approval ticket ID by calling ListApprovals.</p>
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
     * <p>Approves, rejects, or recalls a pending approval request and returns the updated status. You can call GetApprovalDetail to view the operation plan, current status, and designated approvers.</p>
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
     * <p>Approves, rejects, or recalls a pending approval request and returns the updated status. You can call GetApprovalDetail to view the operation plan, current status, and designated approvers.</p>
     * 
     * @param request ProcessApprovalRequest
     * @return ProcessApprovalResponse
     */
    public ProcessApprovalResponse processApproval(ProcessApprovalRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.processApprovalWithOptions(request, runtime);
    }
}
