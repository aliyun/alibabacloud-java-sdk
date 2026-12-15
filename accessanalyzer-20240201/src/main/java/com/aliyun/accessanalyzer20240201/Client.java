// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201;

import com.aliyun.tea.*;
import com.aliyun.accessanalyzer20240201.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "AccessAnalyzer";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("accessanalyzer", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Archives findings that match the specified archive rule.</p>
     * 
     * @param request ApplyArchiveRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ApplyArchiveRuleResponse
     */
    public ApplyArchiveRuleResponse applyArchiveRuleWithOptions(ApplyArchiveRuleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            query.put("AnalyzerName", request.analyzerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleName)) {
            query.put("RuleName", request.ruleName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ApplyArchiveRule"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ApplyArchiveRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Archives findings that match the specified archive rule.</p>
     * 
     * @param request ApplyArchiveRuleRequest
     * @return ApplyArchiveRuleResponse
     */
    public ApplyArchiveRuleResponse applyArchiveRule(ApplyArchiveRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.applyArchiveRuleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a new Analyzer to analyze over-privileged access or external access for an account or resource directory.</p>
     * 
     * @param request CreateAnalyzerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAnalyzerResponse
     */
    public CreateAnalyzerResponse createAnalyzerWithOptions(CreateAnalyzerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            body.put("AnalyzerName", request.analyzerName);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.configuration)) {
            bodyFlat.put("Configuration", request.configuration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scope)) {
            body.put("Scope", request.scope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("Type", request.type);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAnalyzer"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAnalyzerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a new Analyzer to analyze over-privileged access or external access for an account or resource directory.</p>
     * 
     * @param request CreateAnalyzerRequest
     * @return CreateAnalyzerResponse
     */
    public CreateAnalyzerResponse createAnalyzer(CreateAnalyzerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAnalyzerWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Note: The Filter field does not support Status as a filter key. You can create a maximum of 100 archive rules for each analyzer.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an archive rule for an analyzer to automatically archive findings that meet the specified conditions.</p>
     * 
     * @param request CreateArchiveRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateArchiveRuleResponse
     */
    public CreateArchiveRuleResponse createArchiveRuleWithOptions(CreateArchiveRuleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            body.put("AnalyzerName", request.analyzerName);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            bodyFlat.put("Filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleName)) {
            body.put("RuleName", request.ruleName);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateArchiveRule"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateArchiveRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Note: The Filter field does not support Status as a filter key. You can create a maximum of 100 archive rules for each analyzer.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an archive rule for an analyzer to automatically archive findings that meet the specified conditions.</p>
     * 
     * @param request CreateArchiveRuleRequest
     * @return CreateArchiveRuleResponse
     */
    public CreateArchiveRuleResponse createArchiveRule(CreateArchiveRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createArchiveRuleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an Analyzer with the specified name.</p>
     * 
     * @param request DeleteAnalyzerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAnalyzerResponse
     */
    public DeleteAnalyzerResponse deleteAnalyzerWithOptions(DeleteAnalyzerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            body.put("AnalyzerName", request.analyzerName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAnalyzer"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAnalyzerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an Analyzer with the specified name.</p>
     * 
     * @param request DeleteAnalyzerRequest
     * @return DeleteAnalyzerResponse
     */
    public DeleteAnalyzerResponse deleteAnalyzer(DeleteAnalyzerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAnalyzerWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an archive rule under a specified Analyzer.</p>
     * 
     * @param request DeleteArchiveRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteArchiveRuleResponse
     */
    public DeleteArchiveRuleResponse deleteArchiveRuleWithOptions(DeleteArchiveRuleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            body.put("AnalyzerName", request.analyzerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleName)) {
            body.put("RuleName", request.ruleName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteArchiveRule"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteArchiveRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an archive rule under a specified Analyzer.</p>
     * 
     * @param request DeleteArchiveRuleRequest
     * @return DeleteArchiveRuleResponse
     */
    public DeleteArchiveRuleResponse deleteArchiveRule(DeleteArchiveRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteArchiveRuleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Generates governance recommendations based on the specified analyzer and finding.</p>
     * 
     * @param request GenerateFindingRecommendationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GenerateFindingRecommendationResponse
     */
    public GenerateFindingRecommendationResponse generateFindingRecommendationWithOptions(GenerateFindingRecommendationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            query.put("AnalyzerName", request.analyzerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.findingId)) {
            query.put("FindingId", request.findingId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GenerateFindingRecommendation"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GenerateFindingRecommendationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Generates governance recommendations based on the specified analyzer and finding.</p>
     * 
     * @param request GenerateFindingRecommendationRequest
     * @return GenerateFindingRecommendationResponse
     */
    public GenerateFindingRecommendationResponse generateFindingRecommendation(GenerateFindingRecommendationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.generateFindingRecommendationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the analysis details of a specified resource in Analyzer.</p>
     * 
     * @param request GetAnalyzedResourceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAnalyzedResourceResponse
     */
    public GetAnalyzedResourceResponse getAnalyzedResourceWithOptions(GetAnalyzedResourceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> query = com.aliyun.openapiutil.Client.query(com.aliyun.teautil.Common.toMap(request));
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAnalyzedResource"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAnalyzedResourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the analysis details of a specified resource in Analyzer.</p>
     * 
     * @param request GetAnalyzedResourceRequest
     * @return GetAnalyzedResourceResponse
     */
    public GetAnalyzedResourceResponse getAnalyzedResource(GetAnalyzedResourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAnalyzedResourceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an Analyzer with the specified name.</p>
     * 
     * @param request GetAnalyzerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAnalyzerResponse
     */
    public GetAnalyzerResponse getAnalyzerWithOptions(GetAnalyzerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> query = com.aliyun.openapiutil.Client.query(com.aliyun.teautil.Common.toMap(request));
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAnalyzer"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAnalyzerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an Analyzer with the specified name.</p>
     * 
     * @param request GetAnalyzerRequest
     * @return GetAnalyzerResponse
     */
    public GetAnalyzerResponse getAnalyzer(GetAnalyzerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAnalyzerWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an archive rule under a specified analyzer.</p>
     * 
     * @param request GetArchiveRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetArchiveRuleResponse
     */
    public GetArchiveRuleResponse getArchiveRuleWithOptions(GetArchiveRuleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> query = com.aliyun.openapiutil.Client.query(com.aliyun.teautil.Common.toMap(request));
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetArchiveRule"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetArchiveRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an archive rule under a specified analyzer.</p>
     * 
     * @param request GetArchiveRuleRequest
     * @return GetArchiveRuleResponse
     */
    public GetArchiveRuleResponse getArchiveRule(GetArchiveRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getArchiveRuleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified finding.</p>
     * 
     * @param request GetFindingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFindingResponse
     */
    public GetFindingResponse getFindingWithOptions(GetFindingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            query.put("AnalyzerName", request.analyzerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.findingId)) {
            query.put("FindingId", request.findingId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFinding"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFindingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified finding.</p>
     * 
     * @param request GetFindingRequest
     * @return GetFindingResponse
     */
    public GetFindingResponse getFinding(GetFindingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFindingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the governance recommendations generated for a specified finding.</p>
     * 
     * @param request GetFindingRecommendationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFindingRecommendationResponse
     */
    public GetFindingRecommendationResponse getFindingRecommendationWithOptions(GetFindingRecommendationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            query.put("AnalyzerName", request.analyzerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.findingId)) {
            query.put("FindingId", request.findingId);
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
            new TeaPair("action", "GetFindingRecommendation"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFindingRecommendationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the governance recommendations generated for a specified finding.</p>
     * 
     * @param request GetFindingRecommendationRequest
     * @return GetFindingRecommendationResponse
     */
    public GetFindingRecommendationResponse getFindingRecommendation(GetFindingRecommendationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFindingRecommendationWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the statistics information of analysis results for a specified analyzer.</p>
     * 
     * @param request GetFindingsStatisticsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFindingsStatisticsResponse
     */
    public GetFindingsStatisticsResponse getFindingsStatisticsWithOptions(GetFindingsStatisticsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            query.put("AnalyzerName", request.analyzerName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFindingsStatistics"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFindingsStatisticsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the statistics information of analysis results for a specified analyzer.</p>
     * 
     * @param request GetFindingsStatisticsRequest
     * @return GetFindingsStatisticsResponse
     */
    public GetFindingsStatisticsResponse getFindingsStatistics(GetFindingsStatisticsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFindingsStatisticsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the analyzed resources.</p>
     * 
     * @param request ListAnalyzedResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAnalyzedResourcesResponse
     */
    public ListAnalyzedResourcesResponse listAnalyzedResourcesWithOptions(ListAnalyzedResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> query = com.aliyun.openapiutil.Client.query(com.aliyun.teautil.Common.toMap(request));
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAnalyzedResources"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAnalyzedResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the analyzed resources.</p>
     * 
     * @param request ListAnalyzedResourcesRequest
     * @return ListAnalyzedResourcesResponse
     */
    public ListAnalyzedResourcesResponse listAnalyzedResources(ListAnalyzedResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAnalyzedResourcesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists all analyzers and supports filtering results based on specified conditions.</p>
     * 
     * @param request ListAnalyzersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAnalyzersResponse
     */
    public ListAnalyzersResponse listAnalyzersWithOptions(ListAnalyzersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> query = com.aliyun.openapiutil.Client.query(com.aliyun.teautil.Common.toMap(request));
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAnalyzers"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAnalyzersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists all analyzers and supports filtering results based on specified conditions.</p>
     * 
     * @param request ListAnalyzersRequest
     * @return ListAnalyzersResponse
     */
    public ListAnalyzersResponse listAnalyzers(ListAnalyzersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAnalyzersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries all archive rules under a specified analyzer.</p>
     * 
     * @param request ListArchiveRulesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListArchiveRulesResponse
     */
    public ListArchiveRulesResponse listArchiveRulesWithOptions(ListArchiveRulesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> query = com.aliyun.openapiutil.Client.query(com.aliyun.teautil.Common.toMap(request));
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListArchiveRules"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListArchiveRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries all archive rules under a specified analyzer.</p>
     * 
     * @param request ListArchiveRulesRequest
     * @return ListArchiveRulesResponse
     */
    public ListArchiveRulesResponse listArchiveRules(ListArchiveRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listArchiveRulesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists all findings under a specified analyzer. You can filter results by specifying filter conditions.</p>
     * 
     * @param request ListFindingsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListFindingsResponse
     */
    public ListFindingsResponse listFindingsWithOptions(ListFindingsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, String> query = com.aliyun.openapiutil.Client.query(com.aliyun.teautil.Common.toMap(request));
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListFindings"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListFindingsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists all findings under a specified analyzer. You can filter results by specifying filter conditions.</p>
     * 
     * @param request ListFindingsRequest
     * @return ListFindingsResponse
     */
    public ListFindingsResponse listFindings(ListFindingsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listFindingsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Initiates an analysis scan for a specified resource.</p>
     * 
     * @param request StartResourceScanRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return StartResourceScanResponse
     */
    public StartResourceScanResponse startResourceScanWithOptions(StartResourceScanRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            query.put("AnalyzerName", request.analyzerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceArn)) {
            query.put("ResourceArn", request.resourceArn);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StartResourceScan"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StartResourceScanResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Initiates an analysis scan for a specified resource.</p>
     * 
     * @param request StartResourceScanRequest
     * @return StartResourceScanResponse
     */
    public StartResourceScanResponse startResourceScan(StartResourceScanRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.startResourceScanWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an existing archive rule.</p>
     * 
     * @param request UpdateArchiveRuleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateArchiveRuleResponse
     */
    public UpdateArchiveRuleResponse updateArchiveRuleWithOptions(UpdateArchiveRuleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            body.put("AnalyzerName", request.analyzerName);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            bodyFlat.put("Filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleName)) {
            body.put("RuleName", request.ruleName);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateArchiveRule"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateArchiveRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an existing archive rule.</p>
     * 
     * @param request UpdateArchiveRuleRequest
     * @return UpdateArchiveRuleResponse
     */
    public UpdateArchiveRuleResponse updateArchiveRule(UpdateArchiveRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateArchiveRuleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the status of one or more specified findings. Findings with a resolved status cannot be modified.</p>
     * 
     * @param request UpdateFindingsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateFindingsResponse
     */
    public UpdateFindingsResponse updateFindingsWithOptions(UpdateFindingsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.analyzerName)) {
            body.put("AnalyzerName", request.analyzerName);
        }

        java.util.Map<String, Object> bodyFlat = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.findingIds)) {
            bodyFlat.put("FindingIds", request.findingIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceArn)) {
            body.put("ResourceArn", request.resourceArn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("Status", request.status);
        }

        body = TeaConverter.merge(Object.class,
            body,
            com.aliyun.openapiutil.Client.query(bodyFlat)
        );
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateFindings"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateFindingsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the status of one or more specified findings. Findings with a resolved status cannot be modified.</p>
     * 
     * @param request UpdateFindingsRequest
     * @return UpdateFindingsResponse
     */
    public UpdateFindingsResponse updateFindings(UpdateFindingsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateFindingsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Validates an access policy and returns a list of analysis results.</p>
     * 
     * @param request ValidatePolicyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ValidatePolicyResponse
     */
    public ValidatePolicyResponse validatePolicyWithOptions(ValidatePolicyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyDocument)) {
            body.put("PolicyDocument", request.policyDocument);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyType)) {
            body.put("PolicyType", request.policyType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.validatePolicyResourceType)) {
            body.put("ValidatePolicyResourceType", request.validatePolicyResourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ValidatePolicy"),
            new TeaPair("version", "2024-02-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ValidatePolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Validates an access policy and returns a list of analysis results.</p>
     * 
     * @param request ValidatePolicyRequest
     * @return ValidatePolicyResponse
     */
    public ValidatePolicyResponse validatePolicy(ValidatePolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.validatePolicyWithOptions(request, runtime);
    }
}
