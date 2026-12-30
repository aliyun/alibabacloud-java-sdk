// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327;

import com.aliyun.tea.*;
import com.aliyun.apig20240327.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        final String __userAgentInitialEndpoint = super._endpoint;
        this._productId = "APIG";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("apig", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>This operation adds a quota rule based on consumers or consumer groups for an AI gateway. Note that this operation takes effect only for AI gateways of a version later than 2.1.21.</p>
     * <blockquote>
     * <p> Recommended call logic:</p>
     * <ul>
     * <li><ol>
     * <li>Perform a dry run to check for rule conflicts.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>Set dryRun=true.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>The response returns a conflict preview containing a conflictHash.</li>
     * </ul>
     * </li>
     * <li><ol start="2">
     * <li>Formally submit the request after confirmation.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>If no conflicts exist: Set dryRun=false and overwrite=false.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>If conflicts exist and you confirm to overwrite: Set dryRun=false, overwrite=true, and conflictHash=<the value returned in the previous step>.</li>
     * </ul>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a gateway quota throttling rule.</p>
     * 
     * @param request AddGatewayQuotaRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddGatewayQuotaRuleResponse
     */
    public AddGatewayQuotaRuleResponse addGatewayQuotaRuleWithOptions(String gatewayId, AddGatewayQuotaRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.conflictHash)) {
            body.put("conflictHash", request.conflictHash);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumerGroupIds)) {
            body.put("consumerGroupIds", request.consumerGroupIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumerIds)) {
            body.put("consumerIds", request.consumerIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.overwrite)) {
            body.put("overwrite", request.overwrite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periodMultiplier)) {
            body.put("periodMultiplier", request.periodMultiplier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periodType)) {
            body.put("periodType", request.periodType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaDimension)) {
            body.put("quotaDimension", request.quotaDimension);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaLimit)) {
            body.put("quotaLimit", request.quotaLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleName)) {
            body.put("ruleName", request.ruleName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subjectType)) {
            body.put("subjectType", request.subjectType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timezone)) {
            body.put("timezone", request.timezone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.windowAlignment)) {
            body.put("windowAlignment", request.windowAlignment);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddGatewayQuotaRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddGatewayQuotaRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation adds a quota rule based on consumers or consumer groups for an AI gateway. Note that this operation takes effect only for AI gateways of a version later than 2.1.21.</p>
     * <blockquote>
     * <p> Recommended call logic:</p>
     * <ul>
     * <li><ol>
     * <li>Perform a dry run to check for rule conflicts.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>Set dryRun=true.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>The response returns a conflict preview containing a conflictHash.</li>
     * </ul>
     * </li>
     * <li><ol start="2">
     * <li>Formally submit the request after confirmation.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>If no conflicts exist: Set dryRun=false and overwrite=false.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>If conflicts exist and you confirm to overwrite: Set dryRun=false, overwrite=true, and conflictHash=<the value returned in the previous step>.</li>
     * </ul>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Creates a gateway quota throttling rule.</p>
     * 
     * @param request AddGatewayQuotaRuleRequest
     * @return AddGatewayQuotaRuleResponse
     */
    public AddGatewayQuotaRuleResponse addGatewayQuotaRule(String gatewayId, AddGatewayQuotaRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.addGatewayQuotaRuleWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Authorizes a security group for gateway access to services.</p>
     * 
     * @param request AddGatewaySecurityGroupRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddGatewaySecurityGroupRuleResponse
     */
    public AddGatewaySecurityGroupRuleResponse addGatewaySecurityGroupRuleWithOptions(String gatewayId, AddGatewaySecurityGroupRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.portRanges)) {
            body.put("portRanges", request.portRanges);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityGroupId)) {
            body.put("securityGroupId", request.securityGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddGatewaySecurityGroupRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/security-group-rules"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddGatewaySecurityGroupRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Authorizes a security group for gateway access to services.</p>
     * 
     * @param request AddGatewaySecurityGroupRuleRequest
     * @return AddGatewaySecurityGroupRuleResponse
     */
    public AddGatewaySecurityGroupRuleResponse addGatewaySecurityGroupRule(String gatewayId, AddGatewaySecurityGroupRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.addGatewaySecurityGroupRuleWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Grants model card licenses to consumers.</p>
     * 
     * @param request AuthorizeConsumerModelCardGrantsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AuthorizeConsumerModelCardGrantsResponse
     */
    public AuthorizeConsumerModelCardGrantsResponse authorizeConsumerModelCardGrantsWithOptions(String httpApiId, AuthorizeConsumerModelCardGrantsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.modelCardIds)) {
            body.put("modelCardIds", request.modelCardIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelGroupIds)) {
            body.put("modelGroupIds", request.modelGroupIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.principalId)) {
            body.put("principalId", request.principalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.principalType)) {
            body.put("principalType", request.principalType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AuthorizeConsumerModelCardGrants"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/model-card-grants"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AuthorizeConsumerModelCardGrantsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Grants model card licenses to consumers.</p>
     * 
     * @param request AuthorizeConsumerModelCardGrantsRequest
     * @return AuthorizeConsumerModelCardGrantsResponse
     */
    public AuthorizeConsumerModelCardGrantsResponse authorizeConsumerModelCardGrants(String httpApiId, AuthorizeConsumerModelCardGrantsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.authorizeConsumerModelCardGrantsWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds members to a consumer group in batches.</p>
     * 
     * @param request BatchAddConsumerGroupConsumersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchAddConsumerGroupConsumersResponse
     */
    public BatchAddConsumerGroupConsumersResponse batchAddConsumerGroupConsumersWithOptions(String consumerGroupId, BatchAddConsumerGroupConsumersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerIds)) {
            body.put("consumerIds", request.consumerIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchAddConsumerGroupConsumers"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerGroupId) + "/consumers/batch-add"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchAddConsumerGroupConsumersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds members to a consumer group in batches.</p>
     * 
     * @param request BatchAddConsumerGroupConsumersRequest
     * @return BatchAddConsumerGroupConsumersResponse
     */
    public BatchAddConsumerGroupConsumersResponse batchAddConsumerGroupConsumers(String consumerGroupId, BatchAddConsumerGroupConsumersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchAddConsumerGroupConsumersWithOptions(consumerGroupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes consumer authorization rules in batches.</p>
     * 
     * @param request BatchDeleteConsumerAuthorizationRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchDeleteConsumerAuthorizationRuleResponse
     */
    public BatchDeleteConsumerAuthorizationRuleResponse batchDeleteConsumerAuthorizationRuleWithOptions(BatchDeleteConsumerAuthorizationRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerAuthorizationRuleIds)) {
            query.put("consumerAuthorizationRuleIds", request.consumerAuthorizationRuleIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchDeleteConsumerAuthorizationRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/authorization-rules"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchDeleteConsumerAuthorizationRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes consumer authorization rules in batches.</p>
     * 
     * @param request BatchDeleteConsumerAuthorizationRuleRequest
     * @return BatchDeleteConsumerAuthorizationRuleResponse
     */
    public BatchDeleteConsumerAuthorizationRuleResponse batchDeleteConsumerAuthorizationRule(BatchDeleteConsumerAuthorizationRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchDeleteConsumerAuthorizationRuleWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Built-in routes cannot be deleted. Non-built-in routes can be deleted only when they are unpublished (<code>NotDeployed</code>), failed to publish (<code>DeployFailed</code>), or failed to go offline (<code>UndeployFailed</code>). Published routes must be taken offline first. If a route is being published or taken offline, you must wait until the operation completes. If clearing the route configuration fails, the route is retained. The failure of a single deletion does not affect other routes in the same batch, and deleted routes are not rolled back.</p>
     * 
     * <b>summary</b> : 
     * <p>Synchronously deletes multiple routes under a specified HTTP API and returns the deletion result for each route along with the count of successful and failed deletions.</p>
     * 
     * @param request BatchDeleteHttpApiRoutesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchDeleteHttpApiRoutesResponse
     */
    public BatchDeleteHttpApiRoutesResponse batchDeleteHttpApiRoutesWithOptions(String httpApiId, BatchDeleteHttpApiRoutesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deleteAll)) {
            body.put("deleteAll", request.deleteAll);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routeIds)) {
            body.put("routeIds", request.routeIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchDeleteHttpApiRoutes"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/routes/batch-delete"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchDeleteHttpApiRoutesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Built-in routes cannot be deleted. Non-built-in routes can be deleted only when they are unpublished (<code>NotDeployed</code>), failed to publish (<code>DeployFailed</code>), or failed to go offline (<code>UndeployFailed</code>). Published routes must be taken offline first. If a route is being published or taken offline, you must wait until the operation completes. If clearing the route configuration fails, the route is retained. The failure of a single deletion does not affect other routes in the same batch, and deleted routes are not rolled back.</p>
     * 
     * <b>summary</b> : 
     * <p>Synchronously deletes multiple routes under a specified HTTP API and returns the deletion result for each route along with the count of successful and failed deletions.</p>
     * 
     * @param request BatchDeleteHttpApiRoutesRequest
     * @return BatchDeleteHttpApiRoutesResponse
     */
    public BatchDeleteHttpApiRoutesResponse batchDeleteHttpApiRoutes(String httpApiId, BatchDeleteHttpApiRoutesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchDeleteHttpApiRoutesWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Batch requests are processed individually after passing route ownership validation. If the publishing of some routes fails, other successfully published routes remain valid.</p>
     * 
     * <b>summary</b> : 
     * <p>Publishes the specified routes or all visible routes under the same HTTP API in a batch.</p>
     * 
     * @param request BatchDeployHttpApiRoutesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchDeployHttpApiRoutesResponse
     */
    public BatchDeployHttpApiRoutesResponse batchDeployHttpApiRoutesWithOptions(String httpApiId, BatchDeployHttpApiRoutesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.async)) {
            body.put("async", request.async);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deployAll)) {
            body.put("deployAll", request.deployAll);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routeIds)) {
            body.put("routeIds", request.routeIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchDeployHttpApiRoutes"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/routes/batch-deploy"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchDeployHttpApiRoutesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Batch requests are processed individually after passing route ownership validation. If the publishing of some routes fails, other successfully published routes remain valid.</p>
     * 
     * <b>summary</b> : 
     * <p>Publishes the specified routes or all visible routes under the same HTTP API in a batch.</p>
     * 
     * @param request BatchDeployHttpApiRoutesRequest
     * @return BatchDeployHttpApiRoutesResponse
     */
    public BatchDeployHttpApiRoutesResponse batchDeployHttpApiRoutes(String httpApiId, BatchDeployHttpApiRoutesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchDeployHttpApiRoutesWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a batch export of HTTP APIs.</p>
     * 
     * @param request BatchExportHttpApisRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchExportHttpApisResponse
     */
    public BatchExportHttpApisResponse batchExportHttpApisWithOptions(BatchExportHttpApisRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.apiIds)) {
            body.put("apiIds", request.apiIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apiType)) {
            body.put("apiType", request.apiType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.extensionConfig)) {
            body.put("extensionConfig", request.extensionConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.format)) {
            body.put("format", request.format);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchExportHttpApis"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/batch-export"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchExportHttpApisResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a batch export of HTTP APIs.</p>
     * 
     * @param request BatchExportHttpApisRequest
     * @return BatchExportHttpApisResponse
     */
    public BatchExportHttpApisResponse batchExportHttpApis(BatchExportHttpApisRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchExportHttpApisWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Imports HTTP APIs in batches.</p>
     * 
     * @param request BatchImportHttpApisRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchImportHttpApisResponse
     */
    public BatchImportHttpApisResponse batchImportHttpApisWithOptions(BatchImportHttpApisRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.allowUpdate)) {
            body.put("allowUpdate", request.allowUpdate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apiType)) {
            body.put("apiType", request.apiType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.specContentBase64)) {
            body.put("specContentBase64", request.specContentBase64);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.specFileUrl)) {
            body.put("specFileUrl", request.specFileUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.specOssConfig)) {
            body.put("specOssConfig", request.specOssConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.strategy)) {
            body.put("strategy", request.strategy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withGatewayExtension)) {
            body.put("withGatewayExtension", request.withGatewayExtension);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchImportHttpApis"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/batch-import"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchImportHttpApisResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Imports HTTP APIs in batches.</p>
     * 
     * @param request BatchImportHttpApisRequest
     * @return BatchImportHttpApisResponse
     */
    public BatchImportHttpApisResponse batchImportHttpApis(BatchImportHttpApisRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchImportHttpApisWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes members from a consumer group in batches.</p>
     * 
     * @param request BatchRemoveConsumerGroupConsumersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchRemoveConsumerGroupConsumersResponse
     */
    public BatchRemoveConsumerGroupConsumersResponse batchRemoveConsumerGroupConsumersWithOptions(String consumerGroupId, BatchRemoveConsumerGroupConsumersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerIds)) {
            body.put("consumerIds", request.consumerIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchRemoveConsumerGroupConsumers"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerGroupId) + "/consumers/batch-remove"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchRemoveConsumerGroupConsumersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes members from a consumer group in batches.</p>
     * 
     * @param request BatchRemoveConsumerGroupConsumersRequest
     * @return BatchRemoveConsumerGroupConsumersResponse
     */
    public BatchRemoveConsumerGroupConsumersResponse batchRemoveConsumerGroupConsumers(String consumerGroupId, BatchRemoveConsumerGroupConsumersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchRemoveConsumerGroupConsumersWithOptions(consumerGroupId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Routes that are already in the unpublished state (<code>NotDeployed</code>) are skipped. The undeployment can partially succeed, and the failure of a single route does not affect other routes in the same batch. Asynchronous calls return the acceptance results. For routes that return <code>Pending</code>, you can call <code>GetHttpApiRoute</code> to check the subsequent deployment status. To obtain the final results in the current response, set <code>async=false</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Undeploys routes in batches under a specified HTTP API while retaining route definitions. By default, the request is processed asynchronously, but you can also synchronously wait for the undeployment result of each route.</p>
     * 
     * @param request BatchUndeployHttpApiRoutesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchUndeployHttpApiRoutesResponse
     */
    public BatchUndeployHttpApiRoutesResponse batchUndeployHttpApiRoutesWithOptions(String httpApiId, BatchUndeployHttpApiRoutesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.async)) {
            body.put("async", request.async);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routeIds)) {
            body.put("routeIds", request.routeIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.undeployAll)) {
            body.put("undeployAll", request.undeployAll);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchUndeployHttpApiRoutes"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/routes/batch-undeploy"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchUndeployHttpApiRoutesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Routes that are already in the unpublished state (<code>NotDeployed</code>) are skipped. The undeployment can partially succeed, and the failure of a single route does not affect other routes in the same batch. Asynchronous calls return the acceptance results. For routes that return <code>Pending</code>, you can call <code>GetHttpApiRoute</code> to check the subsequent deployment status. To obtain the final results in the current response, set <code>async=false</code>.</p>
     * 
     * <b>summary</b> : 
     * <p>Undeploys routes in batches under a specified HTTP API while retaining route definitions. By default, the request is processed asynchronously, but you can also synchronously wait for the undeployment result of each route.</p>
     * 
     * @param request BatchUndeployHttpApiRoutesRequest
     * @return BatchUndeployHttpApiRoutesResponse
     */
    public BatchUndeployHttpApiRoutesResponse batchUndeployHttpApiRoutes(String httpApiId, BatchUndeployHttpApiRoutesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchUndeployHttpApiRoutesWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Batch updates HTTP API operations.</p>
     * 
     * @param request BatchUpdateHttpApiOperationRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchUpdateHttpApiOperationResponse
     */
    public BatchUpdateHttpApiOperationResponse batchUpdateHttpApiOperationWithOptions(String httpApiId, BatchUpdateHttpApiOperationRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authConfig)) {
            body.put("authConfig", request.authConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuth)) {
            body.put("enableAuth", request.enableAuth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operationIds)) {
            body.put("operationIds", request.operationIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchUpdateHttpApiOperation"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/operations"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchUpdateHttpApiOperationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Batch updates HTTP API operations.</p>
     * 
     * @param request BatchUpdateHttpApiOperationRequest
     * @return BatchUpdateHttpApiOperationResponse
     */
    public BatchUpdateHttpApiOperationResponse batchUpdateHttpApiOperation(String httpApiId, BatchUpdateHttpApiOperationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchUpdateHttpApiOperationWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Converts a specified pay-as-you-go gateway to a subscription gateway in place. The conversion is fixed for one month and auto-renewal is disabled. A successful response only indicates that the order has been accepted. Payment and fulfillment are completed asynchronously.</p>
     * 
     * <b>summary</b> : 
     * <p>Converts a specified pay-as-you-go gateway to a subscription gateway in place. The subscription is fixed for one month and auto-renewal is disabled. You can view the expiration time by using the ExpireTimestamp parameter in the GetGateway operation. The gateway must belong to the current caller and be in the Running state. Serverless and MultiTenantServerless gateways do not support this conversion. A successful response only indicates that the conversion order has been accepted and submitted. Payment and fulfillment are completed asynchronously. Duplicate orders for the same gateway and target billing method are not placed within the acceptance window. If the order result is unknown, the acceptance lock is retained until the validity period expires before you can retry. If the target billing method is the same as the current billing method, the Conflict.GatewayChargeTypeUnchanged error is returned.</p>
     * 
     * @param request ChangeGatewayChargeTypeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChangeGatewayChargeTypeResponse
     */
    public ChangeGatewayChargeTypeResponse changeGatewayChargeTypeWithOptions(String gatewayId, ChangeGatewayChargeTypeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.chargeType)) {
            body.put("chargeType", request.chargeType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ChangeGatewayChargeType"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/charge-type"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ChangeGatewayChargeTypeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Converts a specified pay-as-you-go gateway to a subscription gateway in place. The conversion is fixed for one month and auto-renewal is disabled. A successful response only indicates that the order has been accepted. Payment and fulfillment are completed asynchronously.</p>
     * 
     * <b>summary</b> : 
     * <p>Converts a specified pay-as-you-go gateway to a subscription gateway in place. The subscription is fixed for one month and auto-renewal is disabled. You can view the expiration time by using the ExpireTimestamp parameter in the GetGateway operation. The gateway must belong to the current caller and be in the Running state. Serverless and MultiTenantServerless gateways do not support this conversion. A successful response only indicates that the conversion order has been accepted and submitted. Payment and fulfillment are completed asynchronously. Duplicate orders for the same gateway and target billing method are not placed within the acceptance window. If the order result is unknown, the acceptance lock is retained until the validity period expires before you can retry. If the target billing method is the same as the current billing method, the Conflict.GatewayChargeTypeUnchanged error is returned.</p>
     * 
     * @param request ChangeGatewayChargeTypeRequest
     * @return ChangeGatewayChargeTypeResponse
     */
    public ChangeGatewayChargeTypeResponse changeGatewayChargeType(String gatewayId, ChangeGatewayChargeTypeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.changeGatewayChargeTypeWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Submits an order to upgrade or downgrade a running dedicated API gateway. Both pay-as-you-go and subscription billing methods are supported. Before you call this operation, make sure that you have the apig:ChangeGatewaySpec permission on the gateway and disable auto-scaling. The system determines whether to upgrade or downgrade based on the capacity difference between the current and target specifications. The order is automatically paid, which may result in additional charges, refunds, or changes to subsequent unit prices.
     * Each call is submitted independently. Disable automatic retries in the SDK. A response of Ok indicates that the transaction has been accepted. You can use data.orderId to query the order in the Order Center. If the order ID is missing, a call timeout occurs, a concurrent conflict occurs, or the acceptance result is unknown, query the order in the Order Center by gateway instance and submission time first, and retry only after confirming that no order was generated. Call GetGateway until the target specification is returned and the gateway status is Running to confirm that the specification change has taken effect.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits an upgrade or downgrade order for a dedicated API gateway.</p>
     * 
     * @param request ChangeGatewaySpecRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChangeGatewaySpecResponse
     */
    public ChangeGatewaySpecResponse changeGatewaySpecWithOptions(String gatewayId, ChangeGatewaySpecRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.spec)) {
            body.put("spec", request.spec);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ChangeGatewaySpec"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/spec-orders"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ChangeGatewaySpecResponse());
    }

    /**
     * <b>description</b> :
     * <p>Submits an order to upgrade or downgrade a running dedicated API gateway. Both pay-as-you-go and subscription billing methods are supported. Before you call this operation, make sure that you have the apig:ChangeGatewaySpec permission on the gateway and disable auto-scaling. The system determines whether to upgrade or downgrade based on the capacity difference between the current and target specifications. The order is automatically paid, which may result in additional charges, refunds, or changes to subsequent unit prices.
     * Each call is submitted independently. Disable automatic retries in the SDK. A response of Ok indicates that the transaction has been accepted. You can use data.orderId to query the order in the Order Center. If the order ID is missing, a call timeout occurs, a concurrent conflict occurs, or the acceptance result is unknown, query the order in the Order Center by gateway instance and submission time first, and retry only after confirming that no order was generated. Call GetGateway until the target specification is returned and the gateway status is Running to confirm that the specification change has taken effect.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits an upgrade or downgrade order for a dedicated API gateway.</p>
     * 
     * @param request ChangeGatewaySpecRequest
     * @return ChangeGatewaySpecResponse
     */
    public ChangeGatewaySpecResponse changeGatewaySpec(String gatewayId, ChangeGatewaySpecRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.changeGatewaySpecWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Moves a resource to a different resource group.</p>
     * 
     * @param request ChangeResourceGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChangeResourceGroupResponse
     */
    public ChangeResourceGroupResponse changeResourceGroupWithOptions(ChangeResourceGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("ResourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.service)) {
            query.put("Service", request.service);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ChangeResourceGroup"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/move-resource-group"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ChangeResourceGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Moves a resource to a different resource group.</p>
     * 
     * @param request ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    public ChangeResourceGroupResponse changeResourceGroup(ChangeResourceGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.changeResourceGroupWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the activation status of the API management service.</p>
     * 
     * @param request CheckCommodityStatusRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckCommodityStatusResponse
     */
    public CheckCommodityStatusResponse checkCommodityStatusWithOptions(CheckCommodityStatusRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckCommodityStatus"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/sales/commodity-status"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckCommodityStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the activation status of the API management service.</p>
     * 
     * @param request CheckCommodityStatusRequest
     * @return CheckCommodityStatusResponse
     */
    public CheckCommodityStatusResponse checkCommodityStatus(CheckCommodityStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.checkCommodityStatusWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a model card for model creation under an existing model provider of a specified AI gateway instance. The target gateway must exist, belong to the current account, and be of the AI gateway type. The modelProvider parameter must reference an existing model provider in the gateway.
     * The modelName must be unique within the same AI gateway instance and model provider. A single gateway instance supports up to 1,000 model cards. The credit parameter currently supports only the fixed type, and the billing unit is Credits per million tokens. If this parameter is not specified, the type defaults to fixed and all costs default to 0. Each item in availablePaths must include both path and type.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an AI model card.</p>
     * 
     * @param request CreateAiModelCardRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAiModelCardResponse
     */
    public CreateAiModelCardResponse createAiModelCardWithOptions(CreateAiModelCardRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.availablePaths)) {
            body.put("availablePaths", request.availablePaths);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credit)) {
            body.put("credit", request.credit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.features)) {
            body.put("features", request.features);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.meta)) {
            body.put("meta", request.meta);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelName)) {
            body.put("modelName", request.modelName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelProvider)) {
            body.put("modelProvider", request.modelProvider);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAiModelCard"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-cards"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAiModelCardResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a model card for model creation under an existing model provider of a specified AI gateway instance. The target gateway must exist, belong to the current account, and be of the AI gateway type. The modelProvider parameter must reference an existing model provider in the gateway.
     * The modelName must be unique within the same AI gateway instance and model provider. A single gateway instance supports up to 1,000 model cards. The credit parameter currently supports only the fixed type, and the billing unit is Credits per million tokens. If this parameter is not specified, the type defaults to fixed and all costs default to 0. Each item in availablePaths must include both path and type.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an AI model card.</p>
     * 
     * @param request CreateAiModelCardRequest
     * @return CreateAiModelCardResponse
     */
    public CreateAiModelCardResponse createAiModelCard(CreateAiModelCardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAiModelCardWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an AI model provider.</p>
     * 
     * @param request CreateAiModelProviderRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAiModelProviderResponse
     */
    public CreateAiModelProviderResponse createAiModelProviderWithOptions(CreateAiModelProviderRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.defaultServiceId)) {
            body.put("defaultServiceId", request.defaultServiceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.provider)) {
            body.put("provider", request.provider);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceIds)) {
            body.put("serviceIds", request.serviceIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAiModelProvider"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-providers"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAiModelProviderResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an AI model provider.</p>
     * 
     * @param request CreateAiModelProviderRequest
     * @return CreateAiModelProviderResponse
     */
    public CreateAiModelProviderResponse createAiModelProvider(CreateAiModelProviderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAiModelProviderWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a standalone AI model source.</p>
     * 
     * @param request CreateAiModelSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAiModelSourceResponse
     */
    public CreateAiModelSourceResponse createAiModelSourceWithOptions(CreateAiModelSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callNamePrefix)) {
            body.put("callNamePrefix", request.callNamePrefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.provider)) {
            body.put("provider", request.provider);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceId)) {
            body.put("serviceId", request.serviceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAiModelSource"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-sources"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAiModelSourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a standalone AI model source.</p>
     * 
     * @param request CreateAiModelSourceRequest
     * @return CreateAiModelSourceResponse
     */
    public CreateAiModelSourceResponse createAiModelSource(CreateAiModelSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAiModelSourceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Confirm the pricing template from ListModelCards by using the provider and model name of the model source. When configuring multimodal unit prices for a dedicated Professional AI gateway, commit itemized unit prices in meta.usageWeights and explicitly set the three token unit prices for credit to 0 to avoid using the default catalog prices. The current DPI engine version must be 2.1.30 or later.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an in-source AI model.</p>
     * 
     * @param request CreateAiModelSourceModelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAiModelSourceModelResponse
     */
    public CreateAiModelSourceModelResponse createAiModelSourceModelWithOptions(CreateAiModelSourceModelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.availablePaths)) {
            body.put("availablePaths", request.availablePaths);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credit)) {
            body.put("credit", request.credit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endpointSchemaVersion)) {
            body.put("endpointSchemaVersion", request.endpointSchemaVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedEndpointBasis)) {
            body.put("expectedEndpointBasis", request.expectedEndpointBasis);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.features)) {
            body.put("features", request.features);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.meta)) {
            body.put("meta", request.meta);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelName)) {
            body.put("modelName", request.modelName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelSourceId)) {
            body.put("modelSourceId", request.modelSourceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAiModelSourceModel"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-source-models"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAiModelSourceModelResponse());
    }

    /**
     * <b>description</b> :
     * <p>Confirm the pricing template from ListModelCards by using the provider and model name of the model source. When configuring multimodal unit prices for a dedicated Professional AI gateway, commit itemized unit prices in meta.usageWeights and explicitly set the three token unit prices for credit to 0 to avoid using the default catalog prices. The current DPI engine version must be 2.1.30 or later.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an in-source AI model.</p>
     * 
     * @param request CreateAiModelSourceModelRequest
     * @return CreateAiModelSourceModelResponse
     */
    public CreateAiModelSourceModelResponse createAiModelSourceModel(CreateAiModelSourceModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAiModelSourceModelWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates and attaches a policy.</p>
     * 
     * @param request CreateAndAttachPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAndAttachPolicyResponse
     */
    public CreateAndAttachPolicyResponse createAndAttachPolicyWithOptions(CreateAndAttachPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceIds)) {
            body.put("attachResourceIds", request.attachResourceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceType)) {
            body.put("attachResourceType", request.attachResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.className)) {
            body.put("className", request.className);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            body.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAndAttachPolicy"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/policies"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAndAttachPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates and attaches a policy.</p>
     * 
     * @param request CreateAndAttachPolicyRequest
     * @return CreateAndAttachPolicyResponse
     */
    public CreateAndAttachPolicyResponse createAndAttachPolicy(CreateAndAttachPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createAndAttachPolicyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a HiMarket chat session with a specified conversation type and associated products, and returns the ID of the newly created session.</p>
     * 
     * @param request CreateChatSessionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateChatSessionResponse
     */
    public CreateChatSessionResponse createChatSessionWithOptions(CreateChatSessionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.products)) {
            body.put("products", request.products);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.talkType)) {
            body.put("talkType", request.talkType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateChatSession"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/sessions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateChatSessionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a HiMarket chat session with a specified conversation type and associated products, and returns the ID of the newly created session.</p>
     * 
     * @param request CreateChatSessionRequest
     * @return CreateChatSessionResponse
     */
    public CreateChatSessionResponse createChatSession(CreateChatSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createChatSessionWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a consumer.</p>
     * 
     * @param request CreateConsumerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateConsumerResponse
     */
    public CreateConsumerResponse createConsumerWithOptions(CreateConsumerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.akSkIdentityConfigs)) {
            body.put("akSkIdentityConfigs", request.akSkIdentityConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apikeyIdentityConfig)) {
            body.put("apikeyIdentityConfig", request.apikeyIdentityConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireAt)) {
            body.put("expireAt", request.expireAt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.extInfo)) {
            body.put("extInfo", request.extInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            body.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jwtIdentityConfig)) {
            body.put("jwtIdentityConfig", request.jwtIdentityConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateConsumer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateConsumerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a consumer.</p>
     * 
     * @param request CreateConsumerRequest
     * @return CreateConsumerResponse
     */
    public CreateConsumerResponse createConsumer(CreateConsumerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createConsumerWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>[Deprecated]</em>* This operation is deprecated. To create consumer authorization rules, use CreateConsumerAuthorizationRules (POST /v1/authorization-rules) instead. Move the consumerId from the original path to the authorizationRules array element in the request body, and specify the resourceType and resourceIdentifier for each authorized resource. Even if you create only one rule, you must pass an array containing a single element. After the rules are created, read the list of authorization rule IDs from data.consumerAuthorizationRuleIds.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a consumer authorization rule.</p>
     * 
     * @deprecated OpenAPI CreateConsumerAuthorizationRule is deprecated
     * 
     * @param request CreateConsumerAuthorizationRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateConsumerAuthorizationRuleResponse
     */
    @Deprecated
    // Deprecated
    public CreateConsumerAuthorizationRuleResponse createConsumerAuthorizationRuleWithOptions(String consumerId, CreateConsumerAuthorizationRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authorizationResourceInfos)) {
            body.put("authorizationResourceInfos", request.authorizationResourceInfos);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireMode)) {
            body.put("expireMode", request.expireMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireTimestamp)) {
            body.put("expireTimestamp", request.expireTimestamp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentResourceType)) {
            body.put("parentResourceType", request.parentResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("resourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateConsumerAuthorizationRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + "/authorization-rules"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateConsumerAuthorizationRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>[Deprecated]</em>* This operation is deprecated. To create consumer authorization rules, use CreateConsumerAuthorizationRules (POST /v1/authorization-rules) instead. Move the consumerId from the original path to the authorizationRules array element in the request body, and specify the resourceType and resourceIdentifier for each authorized resource. Even if you create only one rule, you must pass an array containing a single element. After the rules are created, read the list of authorization rule IDs from data.consumerAuthorizationRuleIds.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a consumer authorization rule.</p>
     * 
     * @deprecated OpenAPI CreateConsumerAuthorizationRule is deprecated
     * 
     * @param request CreateConsumerAuthorizationRuleRequest
     * @return CreateConsumerAuthorizationRuleResponse
     */
    @Deprecated
    // Deprecated
    public CreateConsumerAuthorizationRuleResponse createConsumerAuthorizationRule(String consumerId, CreateConsumerAuthorizationRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createConsumerAuthorizationRuleWithOptions(consumerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Prerequisites: Before creating a consumer authorization rule, you must prepare resources according to the following dependency chain (the parentheses indicate the corresponding creation API and ID passing relationship):
     * Gateway instance (CreateGateway → gatewayId, gw- prefix)
     * Environment (A default environment is automatically created after the gateway is created. You can also call CreateEnvironment → environmentId, env- prefix. The environment must be associated with the gatewayId from Step 1.)
     * HTTP API (CreateHttpApi → httpApiId, api- prefix)
     * Route and publish (CreateHttpApiRoute → routeId, hr- prefix, which belongs to the API from Step 3; then call DeployHttpApi to publish the route to the environment from Step 2. Unpublished routes cannot be authorized.)
     * Consumer (CreateConsumer → consumerId, cs- prefix; or consumer group consumerGroupId, csg- prefix. Specify either consumerId or consumerGroupId.)</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a consumer authorization rule.</p>
     * 
     * @param request CreateConsumerAuthorizationRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateConsumerAuthorizationRulesResponse
     */
    public CreateConsumerAuthorizationRulesResponse createConsumerAuthorizationRulesWithOptions(CreateConsumerAuthorizationRulesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authorizationRules)) {
            body.put("authorizationRules", request.authorizationRules);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateConsumerAuthorizationRules"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/authorization-rules"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateConsumerAuthorizationRulesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Prerequisites: Before creating a consumer authorization rule, you must prepare resources according to the following dependency chain (the parentheses indicate the corresponding creation API and ID passing relationship):
     * Gateway instance (CreateGateway → gatewayId, gw- prefix)
     * Environment (A default environment is automatically created after the gateway is created. You can also call CreateEnvironment → environmentId, env- prefix. The environment must be associated with the gatewayId from Step 1.)
     * HTTP API (CreateHttpApi → httpApiId, api- prefix)
     * Route and publish (CreateHttpApiRoute → routeId, hr- prefix, which belongs to the API from Step 3; then call DeployHttpApi to publish the route to the environment from Step 2. Unpublished routes cannot be authorized.)
     * Consumer (CreateConsumer → consumerId, cs- prefix; or consumer group consumerGroupId, csg- prefix. Specify either consumerId or consumerGroupId.)</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a consumer authorization rule.</p>
     * 
     * @param request CreateConsumerAuthorizationRulesRequest
     * @return CreateConsumerAuthorizationRulesResponse
     */
    public CreateConsumerAuthorizationRulesResponse createConsumerAuthorizationRules(CreateConsumerAuthorizationRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createConsumerAuthorizationRulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a consumer group.</p>
     * 
     * @param request CreateConsumerGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateConsumerGroupResponse
     */
    public CreateConsumerGroupResponse createConsumerGroupWithOptions(CreateConsumerGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerGroupId)) {
            body.put("consumerGroupId", request.consumerGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            body.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateConsumerGroup"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-groups"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateConsumerGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a consumer group.</p>
     * 
     * @param request CreateConsumerGroupRequest
     * @return CreateConsumerGroupResponse
     */
    public CreateConsumerGroupResponse createConsumerGroup(CreateConsumerGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createConsumerGroupWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Registers a HiMarket developer account and returns the ID of the new developer.</p>
     * 
     * @param request CreateDeveloperRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDeveloperResponse
     */
    public CreateDeveloperResponse createDeveloperWithOptions(CreateDeveloperRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            body.put("password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            body.put("username", request.username);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDeveloper"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/developers"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDeveloperResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Registers a HiMarket developer account and returns the ID of the new developer.</p>
     * 
     * @param request CreateDeveloperRequest
     * @return CreateDeveloperResponse
     */
    public CreateDeveloperResponse createDeveloper(CreateDeveloperRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDeveloperWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a domain name.</p>
     * 
     * @param request CreateDomainRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDomainResponse
     */
    public CreateDomainResponse createDomainWithOptions(CreateDomainRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.caCertIdentifier)) {
            body.put("caCertIdentifier", request.caCertIdentifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.certIdentifier)) {
            body.put("certIdentifier", request.certIdentifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientCACert)) {
            body.put("clientCACert", request.clientCACert);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainScope)) {
            body.put("domainScope", request.domainScope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.forceHttps)) {
            body.put("forceHttps", request.forceHttps);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            body.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.http2Option)) {
            body.put("http2Option", request.http2Option);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mTLSEnabled)) {
            body.put("mTLSEnabled", request.mTLSEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocol)) {
            body.put("protocol", request.protocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tlsCipherSuitesConfig)) {
            body.put("tlsCipherSuitesConfig", request.tlsCipherSuitesConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tlsMax)) {
            body.put("tlsMax", request.tlsMax);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tlsMin)) {
            body.put("tlsMin", request.tlsMin);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDomain"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/domains"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDomainResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a domain name.</p>
     * 
     * @param request CreateDomainRequest
     * @return CreateDomainResponse
     */
    public CreateDomainResponse createDomain(CreateDomainRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDomainWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an environment.</p>
     * 
     * @deprecated OpenAPI CreateEnvironment is deprecated
     * 
     * @param request CreateEnvironmentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateEnvironmentResponse
     */
    @Deprecated
    // Deprecated
    public CreateEnvironmentResponse createEnvironmentWithOptions(CreateEnvironmentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alias)) {
            body.put("alias", request.alias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateEnvironment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/environments"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateEnvironmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an environment.</p>
     * 
     * @deprecated OpenAPI CreateEnvironment is deprecated
     * 
     * @param request CreateEnvironmentRequest
     * @return CreateEnvironmentResponse
     */
    @Deprecated
    // Deprecated
    public CreateEnvironmentResponse createEnvironment(CreateEnvironmentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createEnvironmentWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a cloud-native API gateway instance. You can specify the instance edition, gateway type, node specifications, network access configuration, zones, and log configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a cloud-native gateway.</p>
     * 
     * @param request CreateGatewayRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGatewayResponse
     */
    public CreateGatewayResponse createGatewayWithOptions(CreateGatewayRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.chargeType)) {
            body.put("chargeType", request.chargeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayEdition)) {
            body.put("gatewayEdition", request.gatewayEdition);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayMode)) {
            body.put("gatewayMode", request.gatewayMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            body.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.logConfig)) {
            body.put("logConfig", request.logConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.networkAccessConfig)) {
            body.put("networkAccessConfig", request.networkAccessConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.spec)) {
            body.put("spec", request.spec);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            body.put("tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            body.put("vpcId", request.vpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneConfig)) {
            body.put("zoneConfig", request.zoneConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGateway"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateGatewayResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a cloud-native API gateway instance. You can specify the instance edition, gateway type, node specifications, network access configuration, zones, and log configuration.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a cloud-native gateway.</p>
     * 
     * @param request CreateGatewayRequest
     * @return CreateGatewayResponse
     */
    public CreateGatewayResponse createGateway(CreateGatewayRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createGatewayWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Procedure</h2>
     * <p>This operation creates an export task for the consumption details of a consumer or consumer group under a specified gateway quota rule. The exported data is sourced from gateway access logs.</p>
     * <ol>
     * <li>Call this operation to obtain the taskId. A new task returns Pending, which indicates that the task is submitted and the file is not yet generated.</li>
     * <li>Call GetGatewayQuotaRuleSubjectUsageExportTask with the same gatewayId, ruleId, subjectId, and the returned taskId to poll the task status.</li>
     * <li>When the polled status is Success and the file has not expired, download the csv.gz file by using GetGatewayQuotaRuleSubjectUsageExportTask. If the status is Failed, troubleshoot the issue based on the errorMessage and recreate the task.</li>
     * </ol>
     * <h2>Limits</h2>
     * <ul>
     * <li>When you create a task, the quota rule must exist, and the target subject must be bound to the rule. Use a consumer ID for a consumer rule and a consumer group ID for a consumer group rule.</li>
     * <li>The details within the valid export time range depend on the delivery of gateway access logs. Enable log delivery first and ensure that the logs for the required time period are queryable.</li>
     * <li>The time span for a single export cannot exceed one rule period. A single export can contain up to 100,000 details. If the background statistics exceed this limit, the task fails. Narrow the time range and try again.</li>
     * <li>If the same user already has a Pending or Running task for the same gateway, rule, and subject in the current region within the last 10 minutes, repeated creation is rejected. Creation is also rejected if the total number of export tasks created within the last 10 minutes that are still Pending or Running reaches three. Wait for the existing tasks to complete. Idempotent retries with the same clientToken and parameters can reuse existing tasks.</li>
     * <li>The processing timeout for a task is 10 minutes from creation. If the task times out, it is processed as Failed. This is not a guarantee that the task will successfully complete within the time limit.</li>
     * <li>The export time range, metering dimension, and subject name are determined at creation. Subsequent queries do not recalculate these conditions. After a file is successfully generated, you can obtain the download link within 24 hours. The signed link generated for each query is valid for 10 minutes. The exact validity period is subject to the query result.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an asynchronous export task for the consumption details of a single consumer or consumer group under a gateway quota rule.</p>
     * 
     * @param request CreateGatewayQuotaRuleSubjectUsageExportTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGatewayQuotaRuleSubjectUsageExportTaskResponse
     */
    public CreateGatewayQuotaRuleSubjectUsageExportTaskResponse createGatewayQuotaRuleSubjectUsageExportTaskWithOptions(String gatewayId, String ruleId, String subjectId, CreateGatewayQuotaRuleSubjectUsageExportTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            body.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterFailedRequests)) {
            body.put("filterFailedRequests", request.filterFailedRequests);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.format)) {
            body.put("format", request.format);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            body.put("startTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGatewayQuotaRuleSubjectUsageExportTask"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(ruleId) + "/subjects/" + com.aliyun.openapiutil.Client.getEncodeParam(subjectId) + "/usage/export-tasks"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateGatewayQuotaRuleSubjectUsageExportTaskResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Procedure</h2>
     * <p>This operation creates an export task for the consumption details of a consumer or consumer group under a specified gateway quota rule. The exported data is sourced from gateway access logs.</p>
     * <ol>
     * <li>Call this operation to obtain the taskId. A new task returns Pending, which indicates that the task is submitted and the file is not yet generated.</li>
     * <li>Call GetGatewayQuotaRuleSubjectUsageExportTask with the same gatewayId, ruleId, subjectId, and the returned taskId to poll the task status.</li>
     * <li>When the polled status is Success and the file has not expired, download the csv.gz file by using GetGatewayQuotaRuleSubjectUsageExportTask. If the status is Failed, troubleshoot the issue based on the errorMessage and recreate the task.</li>
     * </ol>
     * <h2>Limits</h2>
     * <ul>
     * <li>When you create a task, the quota rule must exist, and the target subject must be bound to the rule. Use a consumer ID for a consumer rule and a consumer group ID for a consumer group rule.</li>
     * <li>The details within the valid export time range depend on the delivery of gateway access logs. Enable log delivery first and ensure that the logs for the required time period are queryable.</li>
     * <li>The time span for a single export cannot exceed one rule period. A single export can contain up to 100,000 details. If the background statistics exceed this limit, the task fails. Narrow the time range and try again.</li>
     * <li>If the same user already has a Pending or Running task for the same gateway, rule, and subject in the current region within the last 10 minutes, repeated creation is rejected. Creation is also rejected if the total number of export tasks created within the last 10 minutes that are still Pending or Running reaches three. Wait for the existing tasks to complete. Idempotent retries with the same clientToken and parameters can reuse existing tasks.</li>
     * <li>The processing timeout for a task is 10 minutes from creation. If the task times out, it is processed as Failed. This is not a guarantee that the task will successfully complete within the time limit.</li>
     * <li>The export time range, metering dimension, and subject name are determined at creation. Subsequent queries do not recalculate these conditions. After a file is successfully generated, you can obtain the download link within 24 hours. The signed link generated for each query is valid for 10 minutes. The exact validity period is subject to the query result.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an asynchronous export task for the consumption details of a single consumer or consumer group under a gateway quota rule.</p>
     * 
     * @param request CreateGatewayQuotaRuleSubjectUsageExportTaskRequest
     * @return CreateGatewayQuotaRuleSubjectUsageExportTaskResponse
     */
    public CreateGatewayQuotaRuleSubjectUsageExportTaskResponse createGatewayQuotaRuleSubjectUsageExportTask(String gatewayId, String ruleId, String subjectId, CreateGatewayQuotaRuleSubjectUsageExportTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createGatewayQuotaRuleSubjectUsageExportTaskWithOptions(gatewayId, ruleId, subjectId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an HTTP API.</p>
     * 
     * @param request CreateHttpApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateHttpApiResponse
     */
    public CreateHttpApiResponse createHttpApiWithOptions(CreateHttpApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentProtocols)) {
            body.put("agentProtocols", request.agentProtocols);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aiProtocols)) {
            body.put("aiProtocols", request.aiProtocols);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authConfig)) {
            body.put("authConfig", request.authConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.basePath)) {
            body.put("basePath", request.basePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.belongGatewayId)) {
            body.put("belongGatewayId", request.belongGatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deployConfigs)) {
            body.put("deployConfigs", request.deployConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuth)) {
            body.put("enableAuth", request.enableAuth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.firstByteTimeout)) {
            body.put("firstByteTimeout", request.firstByteTimeout);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ingressConfig)) {
            body.put("ingressConfig", request.ingressConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelCategory)) {
            body.put("modelCategory", request.modelCategory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocols)) {
            body.put("protocols", request.protocols);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.removeBasePathOnForward)) {
            body.put("removeBasePathOnForward", request.removeBasePathOnForward);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.strategy)) {
            body.put("strategy", request.strategy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.versionConfig)) {
            body.put("versionConfig", request.versionConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateHttpApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateHttpApiResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an HTTP API.</p>
     * 
     * @param request CreateHttpApiRequest
     * @return CreateHttpApiResponse
     */
    public CreateHttpApiResponse createHttpApi(CreateHttpApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createHttpApiWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an API operation for an HTTP API.</p>
     * 
     * @param request CreateHttpApiOperationRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateHttpApiOperationResponse
     */
    public CreateHttpApiOperationResponse createHttpApiOperationWithOptions(String httpApiId, CreateHttpApiOperationRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.operations)) {
            body.put("operations", request.operations);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateHttpApiOperation"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/operations"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateHttpApiOperationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an API operation for an HTTP API.</p>
     * 
     * @param request CreateHttpApiOperationRequest
     * @return CreateHttpApiOperationResponse
     */
    public CreateHttpApiOperationResponse createHttpApiOperation(String httpApiId, CreateHttpApiOperationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createHttpApiOperationWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a route for an HTTP API.</p>
     * 
     * @param request CreateHttpApiRouteRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateHttpApiRouteResponse
     */
    public CreateHttpApiRouteResponse createHttpApiRouteWithOptions(String httpApiId, CreateHttpApiRouteRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.backendConfig)) {
            body.put("backendConfig", request.backendConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deployConfigs)) {
            body.put("deployConfigs", request.deployConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dfpConfig)) {
            body.put("dfpConfig", request.dfpConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainIds)) {
            body.put("domainIds", request.domainIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            body.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.match)) {
            body.put("match", request.match);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpRouteConfig)) {
            body.put("mcpRouteConfig", request.mcpRouteConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyConfigs)) {
            body.put("policyConfigs", request.policyConfigs);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateHttpApiRoute"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/routes"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateHttpApiRouteResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a route for an HTTP API.</p>
     * 
     * @param request CreateHttpApiRouteRequest
     * @return CreateHttpApiRouteResponse
     */
    public CreateHttpApiRouteResponse createHttpApiRoute(String httpApiId, CreateHttpApiRouteRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createHttpApiRouteWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an API version.</p>
     * 
     * @param request CreateHttpApiVersionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateHttpApiVersionResponse
     */
    public CreateHttpApiVersionResponse createHttpApiVersionWithOptions(String httpApiId, CreateHttpApiVersionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.versionConfig)) {
            body.put("versionConfig", request.versionConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateHttpApiVersion"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/versions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateHttpApiVersionResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an API version.</p>
     * 
     * @param request CreateHttpApiVersionRequest
     * @return CreateHttpApiVersionResponse
     */
    public CreateHttpApiVersionResponse createHttpApiVersion(String httpApiId, CreateHttpApiVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createHttpApiVersionWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a logical model.</p>
     * 
     * @param request CreateLogicalModelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateLogicalModelResponse
     */
    public CreateLogicalModelResponse createLogicalModelWithOptions(CreateLogicalModelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billingMode)) {
            body.put("billingMode", request.billingMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.callStrategy)) {
            body.put("callStrategy", request.callStrategy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credit)) {
            body.put("credit", request.credit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fallbackTargets)) {
            body.put("fallbackTargets", request.fallbackTargets);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.responseModel)) {
            body.put("responseModel", request.responseModel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routingPolicy)) {
            body.put("routingPolicy", request.routingPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.slots)) {
            body.put("slots", request.slots);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targets)) {
            body.put("targets", request.targets);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateLogicalModel"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/logical-models"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateLogicalModelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a logical model.</p>
     * 
     * @param request CreateLogicalModelRequest
     * @return CreateLogicalModelResponse
     */
    public CreateLogicalModelResponse createLogicalModel(CreateLogicalModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createLogicalModelWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Only sources of the <strong>Container Service</strong> type are allowed to update Ingress listener configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a Model Context Protocol (MCP) server.</p>
     * 
     * @param request CreateMcpServerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMcpServerResponse
     */
    public CreateMcpServerResponse createMcpServerWithOptions(CreateMcpServerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.assembledSources)) {
            body.put("assembledSources", request.assembledSources);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.backendConfig)) {
            body.put("backendConfig", request.backendConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createFromType)) {
            body.put("createFromType", request.createFromType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainIds)) {
            body.put("domainIds", request.domainIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.exposedUriPath)) {
            body.put("exposedUriPath", request.exposedUriPath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.grayMcpServerConfigs)) {
            body.put("grayMcpServerConfigs", request.grayMcpServerConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instructions)) {
            body.put("instructions", request.instructions);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.match)) {
            body.put("match", request.match);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpServerConfig)) {
            body.put("mcpServerConfig", request.mcpServerConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpStatisticsEnable)) {
            body.put("mcpStatisticsEnable", request.mcpStatisticsEnable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocol)) {
            body.put("protocol", request.protocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMcpServer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/mcp-servers"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMcpServerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Only sources of the <strong>Container Service</strong> type are allowed to update Ingress listener configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a Model Context Protocol (MCP) server.</p>
     * 
     * @param request CreateMcpServerRequest
     * @return CreateMcpServerResponse
     */
    public CreateMcpServerResponse createMcpServer(CreateMcpServerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMcpServerWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a migration task.</p>
     * 
     * @param request CreateMigrationTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateMigrationTaskResponse
     */
    public CreateMigrationTaskResponse createMigrationTaskWithOptions(CreateMigrationTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clusterId)) {
            body.put("clusterId", request.clusterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            body.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.httpApiId)) {
            body.put("httpApiId", request.httpApiId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ingressClass)) {
            body.put("ingressClass", request.ingressClass);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.migrationType)) {
            body.put("migrationType", request.migrationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.watchNamespace)) {
            body.put("watchNamespace", request.watchNamespace);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateMigrationTask"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/migration-tasks"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateMigrationTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a migration task.</p>
     * 
     * @param request CreateMigrationTaskRequest
     * @return CreateMigrationTaskResponse
     */
    public CreateMigrationTaskResponse createMigrationTask(CreateMigrationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createMigrationTaskWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a model creation API.</p>
     * 
     * @param request CreateModelApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateModelApiResponse
     */
    public CreateModelApiResponse createModelApiWithOptions(CreateModelApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.basePath)) {
            body.put("basePath", request.basePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.directSupplyFallbackEnabled)) {
            body.put("directSupplyFallbackEnabled", request.directSupplyFallbackEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainIds)) {
            body.put("domainIds", request.domainIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuth)) {
            body.put("enableAuth", request.enableAuth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.firstByteTimeout)) {
            body.put("firstByteTimeout", request.firstByteTimeout);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.initialConfiguration)) {
            body.put("initialConfiguration", request.initialConfiguration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelSelection)) {
            body.put("modelSelection", request.modelSelection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyConfigs)) {
            body.put("policyConfigs", request.policyConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateModelApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-apis"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateModelApiResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a model creation API.</p>
     * 
     * @param request CreateModelApiRequest
     * @return CreateModelApiResponse
     */
    public CreateModelApiResponse createModelApi(CreateModelApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createModelApiWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a model group for model creation.</p>
     * 
     * @param request CreateModelGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateModelGroupResponse
     */
    public CreateModelGroupResponse createModelGroupWithOptions(CreateModelGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelCardIds)) {
            body.put("modelCardIds", request.modelCardIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateModelGroup"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-groups"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateModelGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a model group for model creation.</p>
     * 
     * @param request CreateModelGroupRequest
     * @return CreateModelGroupResponse
     */
    public CreateModelGroupResponse createModelGroup(CreateModelGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createModelGroupWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Mounts a plugin.</p>
     * 
     * @param request CreatePluginAttachmentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePluginAttachmentResponse
     */
    public CreatePluginAttachmentResponse createPluginAttachmentWithOptions(CreatePluginAttachmentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceIds)) {
            body.put("attachResourceIds", request.attachResourceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceType)) {
            body.put("attachResourceType", request.attachResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            body.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginConfig)) {
            body.put("pluginConfig", request.pluginConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginId)) {
            body.put("pluginId", request.pluginId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePluginAttachment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-attachments"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePluginAttachmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Mounts a plugin.</p>
     * 
     * @param request CreatePluginAttachmentRequest
     * @return CreatePluginAttachmentResponse
     */
    public CreatePluginAttachmentResponse createPluginAttachment(CreatePluginAttachmentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPluginAttachmentWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a custom plug-in class.</p>
     * 
     * @param request CreatePluginClassRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePluginClassResponse
     */
    public CreatePluginClassResponse createPluginClassWithOptions(CreatePluginClassRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alias)) {
            body.put("alias", request.alias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executePriority)) {
            body.put("executePriority", request.executePriority);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executeStage)) {
            body.put("executeStage", request.executeStage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.supportedMinGatewayVersion)) {
            body.put("supportedMinGatewayVersion", request.supportedMinGatewayVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            body.put("version", request.version);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.versionDescription)) {
            body.put("versionDescription", request.versionDescription);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.wasmLanguage)) {
            body.put("wasmLanguage", request.wasmLanguage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.wasmUrl)) {
            body.put("wasmUrl", request.wasmUrl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePluginClass"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-classes"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePluginClassResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a custom plug-in class.</p>
     * 
     * @param request CreatePluginClassRequest
     * @return CreatePluginClassResponse
     */
    public CreatePluginClassResponse createPluginClass(CreatePluginClassRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPluginClassWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a plugin WebIDE workspace.</p>
     * 
     * @param request CreatePluginWorkspaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePluginWorkspaceResponse
     */
    public CreatePluginWorkspaceResponse createPluginWorkspaceWithOptions(CreatePluginWorkspaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            body.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.organizationId)) {
            body.put("organizationId", request.organizationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.repoName)) {
            body.put("repoName", request.repoName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceName)) {
            body.put("workspaceName", request.workspaceName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePluginWorkspace"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-workspaces"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePluginWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a plugin WebIDE workspace.</p>
     * 
     * @param request CreatePluginWorkspaceRequest
     * @return CreatePluginWorkspaceResponse
     */
    public CreatePluginWorkspaceResponse createPluginWorkspace(CreatePluginWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPluginWorkspaceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a policy.</p>
     * 
     * @param request CreatePolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePolicyResponse
     */
    public CreatePolicyResponse createPolicyWithOptions(CreatePolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.className)) {
            body.put("className", request.className);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePolicy"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/policies"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a policy.</p>
     * 
     * @param request CreatePolicyRequest
     * @return CreatePolicyResponse
     */
    public CreatePolicyResponse createPolicy(CreatePolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPolicyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a policy resource attachment.</p>
     * 
     * @param request CreatePolicyAttachmentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePolicyAttachmentResponse
     */
    public CreatePolicyAttachmentResponse createPolicyAttachmentWithOptions(CreatePolicyAttachmentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceId)) {
            body.put("attachResourceId", request.attachResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceType)) {
            body.put("attachResourceType", request.attachResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            body.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyId)) {
            body.put("policyId", request.policyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePolicyAttachment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/policy-attachments"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePolicyAttachmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a policy resource attachment.</p>
     * 
     * @param request CreatePolicyAttachmentRequest
     * @return CreatePolicyAttachmentResponse
     */
    public CreatePolicyAttachmentResponse createPolicyAttachment(CreatePolicyAttachmentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPolicyAttachmentWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a HiMarket developer portal and returns the ID of the newly created portal upon success.</p>
     * 
     * @param request CreatePortalRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreatePortalResponse
     */
    public CreatePortalResponse createPortalWithOptions(CreatePortalRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreatePortal"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/portals"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreatePortalResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a HiMarket developer portal and returns the ID of the newly created portal upon success.</p>
     * 
     * @param request CreatePortalRequest
     * @return CreatePortalResponse
     */
    public CreatePortalResponse createPortal(CreatePortalRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createPortalWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an API product with a specified name and type.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an API product in the product catalog of the HiMarket portal and returns the ID of the new product upon successful creation.</p>
     * 
     * @param request CreateProductRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateProductResponse
     */
    public CreateProductResponse createProductWithOptions(CreateProductRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoApprove)) {
            body.put("autoApprove", request.autoApprove);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.categories)) {
            body.put("categories", request.categories);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.document)) {
            body.put("document", request.document);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.feature)) {
            body.put("feature", request.feature);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.icon)) {
            body.put("icon", request.icon);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateProduct"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateProductResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an API product with a specified name and type.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an API product in the product catalog of the HiMarket portal and returns the ID of the new product upon successful creation.</p>
     * 
     * @param request CreateProductRequest
     * @return CreateProductResponse
     */
    public CreateProductResponse createProduct(CreateProductRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createProductWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a product category for an API product and returns the ID and name of the new category.</p>
     * 
     * @param request CreateProductCategoryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateProductCategoryResponse
     */
    public CreateProductCategoryResponse createProductCategoryWithOptions(CreateProductCategoryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.icon)) {
            body.put("icon", request.icon);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateProductCategory"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/product-categories"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateProductCategoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a product category for an API product and returns the ID and name of the new category.</p>
     * 
     * @param request CreateProductCategoryRequest
     * @return CreateProductCategoryResponse
     */
    public CreateProductCategoryResponse createProductCategory(CreateProductCategoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createProductCategoryWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Associates an API configuration with a specified API product by submitting the gateway ID and API gateway reference configuration to the /himarket/v1/products/{productId}/ref endpoint. The association can be queried by GetProductRef and removed by DeleteProductRef on the same path.</p>
     * 
     * @param request CreateProductRefRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateProductRefResponse
     */
    public CreateProductRefResponse createProductRefWithOptions(String productId, CreateProductRefRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.apigRefConfig)) {
            body.put("apigRefConfig", request.apigRefConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateProductRef"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + "/ref"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateProductRefResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Associates an API configuration with a specified API product by submitting the gateway ID and API gateway reference configuration to the /himarket/v1/products/{productId}/ref endpoint. The association can be queried by GetProductRef and removed by DeleteProductRef on the same path.</p>
     * 
     * @param request CreateProductRefRequest
     * @return CreateProductRefResponse
     */
    public CreateProductRefResponse createProductRef(String productId, CreateProductRefRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createProductRefWithOptions(productId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a risk check task.</p>
     * 
     * @param request CreateRiskCheckTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateRiskCheckTaskResponse
     */
    public CreateRiskCheckTaskResponse createRiskCheckTaskWithOptions(String gatewayId, CreateRiskCheckTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateRiskCheckTask"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/risk-check/tasks"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateRiskCheckTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a risk check task.</p>
     * 
     * @param request CreateRiskCheckTaskRequest
     * @return CreateRiskCheckTaskResponse
     */
    public CreateRiskCheckTaskResponse createRiskCheckTask(String gatewayId, CreateRiskCheckTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createRiskCheckTaskWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Before calling this operation, you must prepare the following resources in Key Management Service (KMS):</p>
     * <ul>
     * <li>KMS instance: Create an instance in KMS and obtain the instance ID. Pass the instance ID as the kmsConfig.kmsInstanceId parameter.</li>
     * <li>KMS key: Create a key in the instance and obtain the key ID. Pass the key ID as the kmsConfig.kmsKeyId parameter.
     * When calling this operation, you must set secretSource to KMS and pass the preceding two identifiers in kmsConfig. After the secret is created, you can call ListSecrets to query the list of secrets under your account.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Generates a secret.</p>
     * 
     * @param request CreateSecretRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSecretResponse
     */
    public CreateSecretResponse createSecretWithOptions(CreateSecretRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            body.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kmsConfig)) {
            body.put("kmsConfig", request.kmsConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secretData)) {
            body.put("secretData", request.secretData);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secretSource)) {
            body.put("secretSource", request.secretSource);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSecret"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/secrets"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSecretResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Before calling this operation, you must prepare the following resources in Key Management Service (KMS):</p>
     * <ul>
     * <li>KMS instance: Create an instance in KMS and obtain the instance ID. Pass the instance ID as the kmsConfig.kmsInstanceId parameter.</li>
     * <li>KMS key: Create a key in the instance and obtain the key ID. Pass the key ID as the kmsConfig.kmsKeyId parameter.
     * When calling this operation, you must set secretSource to KMS and pass the preceding two identifiers in kmsConfig. After the secret is created, you can call ListSecrets to query the list of secrets under your account.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Generates a secret.</p>
     * 
     * @param request CreateSecretRequest
     * @return CreateSecretResponse
     */
    public CreateSecretResponse createSecret(CreateSecretRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createSecretWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates one or more services.</p>
     * 
     * @param request CreateServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateServiceResponse
     */
    public CreateServiceResponse createServiceWithOptions(CreateServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceConfigs)) {
            body.put("serviceConfigs", request.serviceConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceType)) {
            body.put("sourceType", request.sourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateService"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/services"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateServiceResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates one or more services.</p>
     * 
     * @param request CreateServiceRequest
     * @return CreateServiceResponse
     */
    public CreateServiceResponse createService(CreateServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createServiceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a service version.</p>
     * 
     * @param request CreateServiceVersionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateServiceVersionResponse
     */
    public CreateServiceVersionResponse createServiceVersionWithOptions(String serviceId, CreateServiceVersionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.labels)) {
            body.put("labels", request.labels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateServiceVersion"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/services/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/versions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateServiceVersionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a service version.</p>
     * 
     * @param request CreateServiceVersionRequest
     * @return CreateServiceVersionResponse
     */
    public CreateServiceVersionResponse createServiceVersion(String serviceId, CreateServiceVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createServiceVersionWithOptions(serviceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you create a source, prepare the dependent resources for the source. For the K8S type, an existing Container Service for Kubernetes (ACK) cluster is required. You can call ListK8sClusterSources to query available clusters. For the MSE_NACOS type, an existing Microservices Engine (MSE) Nacos instance is required. You can call ListMseNacosSources to query available instances.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a source.</p>
     * 
     * @param request CreateSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSourceResponse
     */
    public CreateSourceResponse createSourceWithOptions(CreateSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.k8sSourceConfig)) {
            body.put("k8sSourceConfig", request.k8sSourceConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nacosSourceConfig)) {
            body.put("nacosSourceConfig", request.nacosSourceConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSource"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/sources"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSourceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you create a source, prepare the dependent resources for the source. For the K8S type, an existing Container Service for Kubernetes (ACK) cluster is required. You can call ListK8sClusterSources to query available clusters. For the MSE_NACOS type, an existing Microservices Engine (MSE) Nacos instance is required. You can call ListMseNacosSources to query available instances.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a source.</p>
     * 
     * @param request CreateSourceRequest
     * @return CreateSourceResponse
     */
    public CreateSourceResponse createSource(CreateSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createSourceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an AI model card.</p>
     * 
     * @param request DeleteAiModelCardRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAiModelCardResponse
     */
    public DeleteAiModelCardResponse deleteAiModelCardWithOptions(String modelCardId, DeleteAiModelCardRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAiModelCard"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-cards/" + com.aliyun.openapiutil.Client.getEncodeParam(modelCardId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAiModelCardResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an AI model card.</p>
     * 
     * @param request DeleteAiModelCardRequest
     * @return DeleteAiModelCardResponse
     */
    public DeleteAiModelCardResponse deleteAiModelCard(String modelCardId, DeleteAiModelCardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAiModelCardWithOptions(modelCardId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an AI model provider.</p>
     * 
     * @param request DeleteAiModelProviderRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAiModelProviderResponse
     */
    public DeleteAiModelProviderResponse deleteAiModelProviderWithOptions(String modelProviderId, DeleteAiModelProviderRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAiModelProvider"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-providers/" + com.aliyun.openapiutil.Client.getEncodeParam(modelProviderId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAiModelProviderResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an AI model provider.</p>
     * 
     * @param request DeleteAiModelProviderRequest
     * @return DeleteAiModelProviderResponse
     */
    public DeleteAiModelProviderResponse deleteAiModelProvider(String modelProviderId, DeleteAiModelProviderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAiModelProviderWithOptions(modelProviderId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a standalone AI model source.</p>
     * 
     * @param request DeleteAiModelSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAiModelSourceResponse
     */
    public DeleteAiModelSourceResponse deleteAiModelSourceWithOptions(String modelSourceId, DeleteAiModelSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expectedVersion)) {
            query.put("expectedVersion", request.expectedVersion);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAiModelSource"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-sources/" + com.aliyun.openapiutil.Client.getEncodeParam(modelSourceId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAiModelSourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a standalone AI model source.</p>
     * 
     * @param request DeleteAiModelSourceRequest
     * @return DeleteAiModelSourceResponse
     */
    public DeleteAiModelSourceResponse deleteAiModelSource(String modelSourceId, DeleteAiModelSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAiModelSourceWithOptions(modelSourceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an AI model in the source.</p>
     * 
     * @param request DeleteAiModelSourceModelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAiModelSourceModelResponse
     */
    public DeleteAiModelSourceModelResponse deleteAiModelSourceModelWithOptions(String modelCardId, DeleteAiModelSourceModelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expectedVersion)) {
            query.put("expectedVersion", request.expectedVersion);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAiModelSourceModel"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-source-models/" + com.aliyun.openapiutil.Client.getEncodeParam(modelCardId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAiModelSourceModelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an AI model in the source.</p>
     * 
     * @param request DeleteAiModelSourceModelRequest
     * @return DeleteAiModelSourceModelResponse
     */
    public DeleteAiModelSourceModelResponse deleteAiModelSourceModel(String modelCardId, DeleteAiModelSourceModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteAiModelSourceModelWithOptions(modelCardId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a consumer.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteConsumerResponse
     */
    public DeleteConsumerResponse deleteConsumerWithOptions(String consumerId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteConsumer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteConsumerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a consumer.</p>
     * @return DeleteConsumerResponse
     */
    public DeleteConsumerResponse deleteConsumer(String consumerId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteConsumerWithOptions(consumerId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>[Deprecated]</em>* This operation is deprecated. The route for this operation is not deployed at the APIG gateway layer. Calls to this operation return a gateway-level 404 error with an empty response body. To delete a consumer authorization rule, use RemoveConsumerAuthorizationRule instead. This alternative operation is reachable and returns a structured JSON response.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a consumer authorization rule.</p>
     * 
     * @deprecated OpenAPI DeleteConsumerAuthorizationRule is deprecated
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteConsumerAuthorizationRuleResponse
     */
    @Deprecated
    // Deprecated
    public DeleteConsumerAuthorizationRuleResponse deleteConsumerAuthorizationRuleWithOptions(String consumerAuthorizationRuleId, String consumerId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteConsumerAuthorizationRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + "/authorization-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerAuthorizationRuleId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteConsumerAuthorizationRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>[Deprecated]</em>* This operation is deprecated. The route for this operation is not deployed at the APIG gateway layer. Calls to this operation return a gateway-level 404 error with an empty response body. To delete a consumer authorization rule, use RemoveConsumerAuthorizationRule instead. This alternative operation is reachable and returns a structured JSON response.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a consumer authorization rule.</p>
     * 
     * @deprecated OpenAPI DeleteConsumerAuthorizationRule is deprecated
     * @return DeleteConsumerAuthorizationRuleResponse
     */
    @Deprecated
    // Deprecated
    public DeleteConsumerAuthorizationRuleResponse deleteConsumerAuthorizationRule(String consumerAuthorizationRuleId, String consumerId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteConsumerAuthorizationRuleWithOptions(consumerAuthorizationRuleId, consumerId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a consumer group.</p>
     * 
     * @param request DeleteConsumerGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteConsumerGroupResponse
     */
    public DeleteConsumerGroupResponse deleteConsumerGroupWithOptions(String consumerGroupId, DeleteConsumerGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteConsumerGroup"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerGroupId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteConsumerGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a consumer group.</p>
     * 
     * @param request DeleteConsumerGroupRequest
     * @return DeleteConsumerGroupResponse
     */
    public DeleteConsumerGroupResponse deleteConsumerGroup(String consumerGroupId, DeleteConsumerGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteConsumerGroupWithOptions(consumerGroupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a domain name.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDomainResponse
     */
    public DeleteDomainResponse deleteDomainWithOptions(String domainId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDomain"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/domains/" + com.aliyun.openapiutil.Client.getEncodeParam(domainId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDomainResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a domain name.</p>
     * @return DeleteDomainResponse
     */
    public DeleteDomainResponse deleteDomain(String domainId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteDomainWithOptions(domainId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an environment.</p>
     * 
     * @deprecated OpenAPI DeleteEnvironment is deprecated
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteEnvironmentResponse
     */
    @Deprecated
    // Deprecated
    public DeleteEnvironmentResponse deleteEnvironmentWithOptions(String environmentId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteEnvironment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/environments/" + com.aliyun.openapiutil.Client.getEncodeParam(environmentId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteEnvironmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an environment.</p>
     * 
     * @deprecated OpenAPI DeleteEnvironment is deprecated
     * @return DeleteEnvironmentResponse
     */
    @Deprecated
    // Deprecated
    public DeleteEnvironmentResponse deleteEnvironment(String environmentId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteEnvironmentWithOptions(environmentId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a gateway.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGatewayResponse
     */
    public DeleteGatewayResponse deleteGatewayWithOptions(String gatewayId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGateway"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteGatewayResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a gateway.</p>
     * @return DeleteGatewayResponse
     */
    public DeleteGatewayResponse deleteGateway(String gatewayId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteGatewayWithOptions(gatewayId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a quota rule based on an API consumer or API consumer group for an AI gateway. Note that this operation applies only to AI gateways of a version later than 2.1.19.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a quota throttling rule for a gateway.</p>
     * 
     * @param request DeleteGatewayQuotaRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGatewayQuotaRuleResponse
     */
    public DeleteGatewayQuotaRuleResponse deleteGatewayQuotaRuleWithOptions(String gatewayId, String ruleId, DeleteGatewayQuotaRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGatewayQuotaRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(ruleId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteGatewayQuotaRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a quota rule based on an API consumer or API consumer group for an AI gateway. Note that this operation applies only to AI gateways of a version later than 2.1.19.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a quota throttling rule for a gateway.</p>
     * 
     * @param request DeleteGatewayQuotaRuleRequest
     * @return DeleteGatewayQuotaRuleResponse
     */
    public DeleteGatewayQuotaRuleResponse deleteGatewayQuotaRule(String gatewayId, String ruleId, DeleteGatewayQuotaRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteGatewayQuotaRuleWithOptions(gatewayId, ruleId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a gateway security group rule.</p>
     * 
     * @param request DeleteGatewaySecurityGroupRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGatewaySecurityGroupRuleResponse
     */
    public DeleteGatewaySecurityGroupRuleResponse deleteGatewaySecurityGroupRuleWithOptions(String gatewayId, String securityGroupRuleId, DeleteGatewaySecurityGroupRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cascadingDelete)) {
            query.put("cascadingDelete", request.cascadingDelete);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGatewaySecurityGroupRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/security-group-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(securityGroupRuleId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteGatewaySecurityGroupRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a gateway security group rule.</p>
     * 
     * @param request DeleteGatewaySecurityGroupRuleRequest
     * @return DeleteGatewaySecurityGroupRuleResponse
     */
    public DeleteGatewaySecurityGroupRuleResponse deleteGatewaySecurityGroupRule(String gatewayId, String securityGroupRuleId, DeleteGatewaySecurityGroupRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteGatewaySecurityGroupRuleWithOptions(gatewayId, securityGroupRuleId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified HTTP API. You can use the dryRun parameter to perform a dry run for deletion admission and use the clientToken parameter to ensure idempotence.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified HTTP API.</p>
     * 
     * @param request DeleteHttpApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteHttpApiResponse
     */
    public DeleteHttpApiResponse deleteHttpApiWithOptions(String httpApiId, DeleteHttpApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteHttpApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteHttpApiResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified HTTP API. You can use the dryRun parameter to perform a dry run for deletion admission and use the clientToken parameter to ensure idempotence.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified HTTP API.</p>
     * 
     * @param request DeleteHttpApiRequest
     * @return DeleteHttpApiResponse
     */
    public DeleteHttpApiResponse deleteHttpApi(String httpApiId, DeleteHttpApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteHttpApiWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified API operation.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteHttpApiOperationResponse
     */
    public DeleteHttpApiOperationResponse deleteHttpApiOperationWithOptions(String httpApiId, String operationId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteHttpApiOperation"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/operations/" + com.aliyun.openapiutil.Client.getEncodeParam(operationId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteHttpApiOperationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified API operation.</p>
     * @return DeleteHttpApiOperationResponse
     */
    public DeleteHttpApiOperationResponse deleteHttpApiOperation(String httpApiId, String operationId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteHttpApiOperationWithOptions(httpApiId, operationId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a route of an HTTP API.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteHttpApiRouteResponse
     */
    public DeleteHttpApiRouteResponse deleteHttpApiRouteWithOptions(String httpApiId, String routeId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteHttpApiRoute"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/routes/" + com.aliyun.openapiutil.Client.getEncodeParam(routeId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteHttpApiRouteResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a route of an HTTP API.</p>
     * @return DeleteHttpApiRouteResponse
     */
    public DeleteHttpApiRouteResponse deleteHttpApiRoute(String httpApiId, String routeId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteHttpApiRouteWithOptions(httpApiId, routeId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified logical model.</p>
     * 
     * @param request DeleteLogicalModelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteLogicalModelResponse
     */
    public DeleteLogicalModelResponse deleteLogicalModelWithOptions(String logicalModelId, DeleteLogicalModelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expectedRevision)) {
            query.put("expectedRevision", request.expectedRevision);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteLogicalModel"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/logical-models/" + com.aliyun.openapiutil.Client.getEncodeParam(logicalModelId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteLogicalModelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified logical model.</p>
     * 
     * @param request DeleteLogicalModelRequest
     * @return DeleteLogicalModelResponse
     */
    public DeleteLogicalModelResponse deleteLogicalModel(String logicalModelId, DeleteLogicalModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteLogicalModelWithOptions(logicalModelId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an MCP server.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMcpServerResponse
     */
    public DeleteMcpServerResponse deleteMcpServerWithOptions(String mcpServerId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMcpServer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/mcp-servers/" + com.aliyun.openapiutil.Client.getEncodeParam(mcpServerId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMcpServerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an MCP server.</p>
     * @return DeleteMcpServerResponse
     */
    public DeleteMcpServerResponse deleteMcpServer(String mcpServerId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMcpServerWithOptions(mcpServerId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a migration task.</p>
     * 
     * @param request DeleteMigrationTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteMigrationTaskResponse
     */
    public DeleteMigrationTaskResponse deleteMigrationTaskWithOptions(String taskId, DeleteMigrationTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteMigrationTask"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/migration-tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteMigrationTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a migration task.</p>
     * 
     * @param request DeleteMigrationTaskRequest
     * @return DeleteMigrationTaskResponse
     */
    public DeleteMigrationTaskResponse deleteMigrationTask(String taskId, DeleteMigrationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteMigrationTaskWithOptions(taskId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you delete a published new-version model API, the system automatically stops the service and cleans up the dedicated resources of the API. A successful response indicates that the request is accepted or is an idempotent replay of a completed deletion, but it does not indicate that all background steps are complete. Monitor the progress by checking the deleteStatus parameter of GetModelApi. Only a NotFound.ModelApi error explicitly indicates that the deletion is fully complete. The object is retained if the deletion is in progress or fails. Shared model sources, model groups, models, services, consumers, and keys are not deleted.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a model API.</p>
     * 
     * @param request DeleteModelApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteModelApiResponse
     */
    public DeleteModelApiResponse deleteModelApiWithOptions(String httpApiId, DeleteModelApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteModelApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteModelApiResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you delete a published new-version model API, the system automatically stops the service and cleans up the dedicated resources of the API. A successful response indicates that the request is accepted or is an idempotent replay of a completed deletion, but it does not indicate that all background steps are complete. Monitor the progress by checking the deleteStatus parameter of GetModelApi. Only a NotFound.ModelApi error explicitly indicates that the deletion is fully complete. The object is retained if the deletion is in progress or fails. Shared model sources, model groups, models, services, consumers, and keys are not deleted.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a model API.</p>
     * 
     * @param request DeleteModelApiRequest
     * @return DeleteModelApiResponse
     */
    public DeleteModelApiResponse deleteModelApi(String httpApiId, DeleteModelApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteModelApiWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a model group.</p>
     * 
     * @param request DeleteModelGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteModelGroupResponse
     */
    public DeleteModelGroupResponse deleteModelGroupWithOptions(String modelGroupId, DeleteModelGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expectedVersion)) {
            query.put("expectedVersion", request.expectedVersion);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteModelGroup"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(modelGroupId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteModelGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a model group.</p>
     * 
     * @param request DeleteModelGroupRequest
     * @return DeleteModelGroupResponse
     */
    public DeleteModelGroupResponse deleteModelGroup(String modelGroupId, DeleteModelGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteModelGroupWithOptions(modelGroupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a plugin mount.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePluginAttachmentResponse
     */
    public DeletePluginAttachmentResponse deletePluginAttachmentWithOptions(String pluginAttachmentId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePluginAttachment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-attachments/" + com.aliyun.openapiutil.Client.getEncodeParam(pluginAttachmentId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePluginAttachmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a plugin mount.</p>
     * @return DeletePluginAttachmentResponse
     */
    public DeletePluginAttachmentResponse deletePluginAttachment(String pluginAttachmentId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePluginAttachmentWithOptions(pluginAttachmentId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a custom plugin class.</p>
     * 
     * @param request DeletePluginClassRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePluginClassResponse
     */
    public DeletePluginClassResponse deletePluginClassWithOptions(String pluginClassId, DeletePluginClassRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePluginClass"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-classes/" + com.aliyun.openapiutil.Client.getEncodeParam(pluginClassId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePluginClassResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a custom plugin class.</p>
     * 
     * @param request DeletePluginClassRequest
     * @return DeletePluginClassResponse
     */
    public DeletePluginClassResponse deletePluginClass(String pluginClassId, DeletePluginClassRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePluginClassWithOptions(pluginClassId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a policy.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePolicyResponse
     */
    public DeletePolicyResponse deletePolicyWithOptions(String policyId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePolicy"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a policy.</p>
     * @return DeletePolicyResponse
     */
    public DeletePolicyResponse deletePolicy(String policyId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePolicyWithOptions(policyId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a policy attachment.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePolicyAttachmentResponse
     */
    public DeletePolicyAttachmentResponse deletePolicyAttachmentWithOptions(String policyAttachmentId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePolicyAttachment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/policy-attachments/" + com.aliyun.openapiutil.Client.getEncodeParam(policyAttachmentId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePolicyAttachmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a policy attachment.</p>
     * @return DeletePolicyAttachmentResponse
     */
    public DeletePolicyAttachmentResponse deletePolicyAttachment(String policyAttachmentId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePolicyAttachmentWithOptions(policyAttachmentId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified HiMarket developer portal by portal ID.</p>
     * 
     * @param request DeletePortalRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeletePortalResponse
     */
    public DeletePortalResponse deletePortalWithOptions(String portalId, DeletePortalRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeletePortal"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/portals/" + com.aliyun.openapiutil.Client.getEncodeParam(portalId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeletePortalResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified HiMarket developer portal by portal ID.</p>
     * 
     * @param request DeletePortalRequest
     * @return DeletePortalResponse
     */
    public DeletePortalResponse deletePortal(String portalId, DeletePortalRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deletePortalWithOptions(portalId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes an API product by product ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified API product by API product ID.</p>
     * 
     * @param request DeleteProductRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteProductResponse
     */
    public DeleteProductResponse deleteProductWithOptions(String productId, DeleteProductRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteProduct"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteProductResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes an API product by product ID.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified API product by API product ID.</p>
     * 
     * @param request DeleteProductRequest
     * @return DeleteProductResponse
     */
    public DeleteProductResponse deleteProduct(String productId, DeleteProductRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteProductWithOptions(productId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified product category by its ID.</p>
     * 
     * @param request DeleteProductCategoryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteProductCategoryResponse
     */
    public DeleteProductCategoryResponse deleteProductCategoryWithOptions(String categoryId, DeleteProductCategoryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteProductCategory"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/product-categories/" + com.aliyun.openapiutil.Client.getEncodeParam(categoryId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteProductCategoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified product category by its ID.</p>
     * 
     * @param request DeleteProductCategoryRequest
     * @return DeleteProductCategoryResponse
     */
    public DeleteProductCategoryResponse deleteProductCategory(String categoryId, DeleteProductCategoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteProductCategoryWithOptions(categoryId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates an API product from an API by API product ID. The association is created by CreateProductRef on the same resource path and can be queried by GetProductRef.</p>
     * 
     * @param request DeleteProductRefRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteProductRefResponse
     */
    public DeleteProductRefResponse deleteProductRefWithOptions(String productId, DeleteProductRefRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteProductRef"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + "/ref"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteProductRefResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates an API product from an API by API product ID. The association is created by CreateProductRef on the same resource path and can be queried by GetProductRef.</p>
     * 
     * @param request DeleteProductRefRequest
     * @return DeleteProductRefResponse
     */
    public DeleteProductRefResponse deleteProductRef(String productId, DeleteProductRefRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteProductRefWithOptions(productId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a secret value.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSecretResponse
     */
    public DeleteSecretResponse deleteSecretWithOptions(String secretId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSecret"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/secrets/" + com.aliyun.openapiutil.Client.getEncodeParam(secretId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSecretResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a secret value.</p>
     * @return DeleteSecretResponse
     */
    public DeleteSecretResponse deleteSecret(String secretId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteSecretWithOptions(secretId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a service.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteServiceResponse
     */
    public DeleteServiceResponse deleteServiceWithOptions(String serviceId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteService"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/services/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a service.</p>
     * @return DeleteServiceResponse
     */
    public DeleteServiceResponse deleteService(String serviceId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteServiceWithOptions(serviceId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a service version.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteServiceVersionResponse
     */
    public DeleteServiceVersionResponse deleteServiceVersionWithOptions(String serviceId, String name, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteServiceVersion"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/services/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/versions/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteServiceVersionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a service version.</p>
     * @return DeleteServiceVersionResponse
     */
    public DeleteServiceVersionResponse deleteServiceVersion(String serviceId, String name) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteServiceVersionWithOptions(serviceId, name, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a service source.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSourceResponse
     */
    public DeleteSourceResponse deleteSourceWithOptions(String sourceId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSource"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/sources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a service source.</p>
     * @return DeleteSourceResponse
     */
    public DeleteSourceResponse deleteSource(String sourceId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteSourceWithOptions(sourceId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before deployment, the following prerequisites must be met in order: (1) A gateway is created. (2) An HTTP API is created and associated with the gateway (belongGatewayId). (3) A route is created and associated with an environment (environmentId). (4) The route is associated with the default subdomain of the environment. Associating only a custom dedicated domain name is not sufficient to trigger deployment. You must first call UpdateHttpApiRoute to add the default subdomain of the environment to the route.</p>
     * 
     * <b>summary</b> : 
     * <p>Publishes an HTTP API, including routes for REST APIs and HTTP APIs.</p>
     * 
     * @param request DeployHttpApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeployHttpApiResponse
     */
    public DeployHttpApiResponse deployHttpApiWithOptions(String httpApiId, DeployHttpApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.httpApiConfig)) {
            body.put("httpApiConfig", request.httpApiConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.restApiConfig)) {
            body.put("restApiConfig", request.restApiConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routeId)) {
            body.put("routeId", request.routeId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeployHttpApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/deploy"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeployHttpApiResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before deployment, the following prerequisites must be met in order: (1) A gateway is created. (2) An HTTP API is created and associated with the gateway (belongGatewayId). (3) A route is created and associated with an environment (environmentId). (4) The route is associated with the default subdomain of the environment. Associating only a custom dedicated domain name is not sufficient to trigger deployment. You must first call UpdateHttpApiRoute to add the default subdomain of the environment to the route.</p>
     * 
     * <b>summary</b> : 
     * <p>Publishes an HTTP API, including routes for REST APIs and HTTP APIs.</p>
     * 
     * @param request DeployHttpApiRequest
     * @return DeployHttpApiResponse
     */
    public DeployHttpApiResponse deployHttpApi(String httpApiId, DeployHttpApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deployHttpApiWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before deployment, the MCP server must have domainIds configured through CreateMcpServer or UpdateMcpServer. Call GetMcpServer to verify the domain binding status.</p>
     * 
     * <b>summary</b> : 
     * <p>Publishes an MCP server.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeployMcpServerResponse
     */
    public DeployMcpServerResponse deployMcpServerWithOptions(String mcpServerId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeployMcpServer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/mcp-servers/" + com.aliyun.openapiutil.Client.getEncodeParam(mcpServerId) + "/deploy"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeployMcpServerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before deployment, the MCP server must have domainIds configured through CreateMcpServer or UpdateMcpServer. Call GetMcpServer to verify the domain binding status.</p>
     * 
     * <b>summary</b> : 
     * <p>Publishes an MCP server.</p>
     * @return DeployMcpServerResponse
     */
    public DeployMcpServerResponse deployMcpServer(String mcpServerId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deployMcpServerWithOptions(mcpServerId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the regions where Cloud-native API Gateway is available for the current account.</p>
     * 
     * @param request DescribeRegionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegionsWithOptions(DescribeRegionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("language", request.language);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeRegions"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/regions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeRegionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the regions where Cloud-native API Gateway is available for the current account.</p>
     * 
     * @param request DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegions(DescribeRegionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.describeRegionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Unmounts and deletes a policy.</p>
     * 
     * @param request DetachAndDeletePolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetachAndDeletePolicyResponse
     */
    public DetachAndDeletePolicyResponse detachAndDeletePolicyWithOptions(String policyId, DetachAndDeletePolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.policyAttachmentId)) {
            query.put("policyAttachmentId", request.policyAttachmentId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetachAndDeletePolicy"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetachAndDeletePolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Unmounts and deletes a policy.</p>
     * 
     * @param request DetachAndDeletePolicyRequest
     * @return DetachAndDeletePolicyResponse
     */
    public DetachAndDeletePolicyResponse detachAndDeletePolicy(String policyId, DetachAndDeletePolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.detachAndDeletePolicyWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The detection is performed by domain name. If a conflict occurs, you can identify the conflicting parties by using the resource IDs, route information, and matching rules in the result. This call only performs a dry run. During actual publishing, the system performs another check based on the gateway configuration at that time.</p>
     * 
     * <b>summary</b> : 
     * <p>Checks whether existing routes on the target gateway conflict with the matching rules before you publish a route entry. You can check an HTTP or WebSocket route, or a REST API.</p>
     * 
     * @param request DetectHttpApiConflictsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DetectHttpApiConflictsResponse
     */
    public DetectHttpApiConflictsResponse detectHttpApiConflictsWithOptions(String httpApiId, DetectHttpApiConflictsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.restApiConfig)) {
            body.put("restApiConfig", request.restApiConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routeId)) {
            body.put("routeId", request.routeId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DetectHttpApiConflicts"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/detect-conflicts"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DetectHttpApiConflictsResponse());
    }

    /**
     * <b>description</b> :
     * <p>The detection is performed by domain name. If a conflict occurs, you can identify the conflicting parties by using the resource IDs, route information, and matching rules in the result. This call only performs a dry run. During actual publishing, the system performs another check based on the gateway configuration at that time.</p>
     * 
     * <b>summary</b> : 
     * <p>Checks whether existing routes on the target gateway conflict with the matching rules before you publish a route entry. You can check an HTTP or WebSocket route, or a REST API.</p>
     * 
     * @param request DetectHttpApiConflictsRequest
     * @return DetectHttpApiConflictsResponse
     */
    public DetectHttpApiConflictsResponse detectHttpApiConflicts(String httpApiId, DetectHttpApiConflictsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.detectHttpApiConflictsWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Exports a specified HTTP API.</p>
     * 
     * @param request ExportHttpApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExportHttpApiResponse
     */
    public ExportHttpApiResponse exportHttpApiWithOptions(String httpApiId, ExportHttpApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.extensionConfig)) {
            body.put("extensionConfig", request.extensionConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operationIds)) {
            body.put("operationIds", request.operationIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExportHttpApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/export"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExportHttpApiResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Exports a specified HTTP API.</p>
     * 
     * @param request ExportHttpApiRequest
     * @return ExportHttpApiResponse
     */
    public ExportHttpApiResponse exportHttpApi(String httpApiId, ExportHttpApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.exportHttpApiWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>First, set dryRun to true to view the affected services, routes, and traffic interruption risks, and then submit the request with the confirmation token. A force delete retains the original gateway services and routes. To invoke this operation, you must have the apig:ForceDeleteSource and apig:DeleteSource permissions on the target source. The preview also verifies the query permissions on the related sources, services, and routes.</p>
     * 
     * <b>summary</b> : 
     * <p>Previews the impact of removing a mounted ACK source on gateway services and routes, and removes the source upon user confirmation.</p>
     * 
     * @param request ForceDeleteSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ForceDeleteSourceResponse
     */
    public ForceDeleteSourceResponse forceDeleteSourceWithOptions(String sourceId, ForceDeleteSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.confirmationToken)) {
            body.put("confirmationToken", request.confirmationToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ForceDeleteSource"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/sources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + "/force-delete"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ForceDeleteSourceResponse());
    }

    /**
     * <b>description</b> :
     * <p>First, set dryRun to true to view the affected services, routes, and traffic interruption risks, and then submit the request with the confirmation token. A force delete retains the original gateway services and routes. To invoke this operation, you must have the apig:ForceDeleteSource and apig:DeleteSource permissions on the target source. The preview also verifies the query permissions on the related sources, services, and routes.</p>
     * 
     * <b>summary</b> : 
     * <p>Previews the impact of removing a mounted ACK source on gateway services and routes, and removes the source upon user confirmation.</p>
     * 
     * @param request ForceDeleteSourceRequest
     * @return ForceDeleteSourceResponse
     */
    public ForceDeleteSourceResponse forceDeleteSource(String sourceId, ForceDeleteSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.forceDeleteSourceWithOptions(sourceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>View the pricing template of the current model from mediaPricing and read the instance unit price from meta.usageWeights. Retain the required meta fields when updating. mediaPricing is for query purposes only.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an AI model card.</p>
     * 
     * @param request GetAiModelCardRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiModelCardResponse
     */
    public GetAiModelCardResponse getAiModelCardWithOptions(String modelCardId, GetAiModelCardRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiModelCard"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-cards/" + com.aliyun.openapiutil.Client.getEncodeParam(modelCardId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiModelCardResponse());
    }

    /**
     * <b>description</b> :
     * <p>View the pricing template of the current model from mediaPricing and read the instance unit price from meta.usageWeights. Retain the required meta fields when updating. mediaPricing is for query purposes only.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of an AI model card.</p>
     * 
     * @param request GetAiModelCardRequest
     * @return GetAiModelCardResponse
     */
    public GetAiModelCardResponse getAiModelCard(String modelCardId, GetAiModelCardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAiModelCardWithOptions(modelCardId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an AI model provider.</p>
     * 
     * @param request GetAiModelProviderRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiModelProviderResponse
     */
    public GetAiModelProviderResponse getAiModelProviderWithOptions(String modelProviderId, GetAiModelProviderRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiModelProvider"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-providers/" + com.aliyun.openapiutil.Client.getEncodeParam(modelProviderId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiModelProviderResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an AI model provider.</p>
     * 
     * @param request GetAiModelProviderRequest
     * @return GetAiModelProviderResponse
     */
    public GetAiModelProviderResponse getAiModelProvider(String modelProviderId, GetAiModelProviderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAiModelProviderWithOptions(modelProviderId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified AI model source, including the associated gateway, model provider, call name prefix, and number of models.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries an independent AI model source.</p>
     * 
     * @param request GetAiModelSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiModelSourceResponse
     */
    public GetAiModelSourceResponse getAiModelSourceWithOptions(String modelSourceId, GetAiModelSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiModelSource"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-sources/" + com.aliyun.openapiutil.Client.getEncodeParam(modelSourceId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiModelSourceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified AI model source, including the associated gateway, model provider, call name prefix, and number of models.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries an independent AI model source.</p>
     * 
     * @param request GetAiModelSourceRequest
     * @return GetAiModelSourceResponse
     */
    public GetAiModelSourceResponse getAiModelSource(String modelSourceId, GetAiModelSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAiModelSourceWithOptions(modelSourceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the impact of editing an AI model source.</p>
     * 
     * @param request GetAiModelSourceEditImpactRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiModelSourceEditImpactResponse
     */
    public GetAiModelSourceEditImpactResponse getAiModelSourceEditImpactWithOptions(String modelSourceId, GetAiModelSourceEditImpactRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiModelSourceEditImpact"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-sources/" + com.aliyun.openapiutil.Client.getEncodeParam(modelSourceId) + "/edit-impact"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiModelSourceEditImpactResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the impact of editing an AI model source.</p>
     * 
     * @param request GetAiModelSourceEditImpactRequest
     * @return GetAiModelSourceEditImpactResponse
     */
    public GetAiModelSourceEditImpactResponse getAiModelSourceEditImpact(String modelSourceId, GetAiModelSourceEditImpactRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAiModelSourceEditImpactWithOptions(modelSourceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Reads the unit price from meta.usageWeights. Queries ListModelCards by using modelProvider and the model name to obtain the standard template. If meta.mediaTemplate is bound, this template name is used. A pricingStatus of Ready indicates that the price of the current version is synchronized.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the AI models within a source.</p>
     * 
     * @param request GetAiModelSourceModelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAiModelSourceModelResponse
     */
    public GetAiModelSourceModelResponse getAiModelSourceModelWithOptions(String modelCardId, GetAiModelSourceModelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAiModelSourceModel"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-source-models/" + com.aliyun.openapiutil.Client.getEncodeParam(modelCardId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAiModelSourceModelResponse());
    }

    /**
     * <b>description</b> :
     * <p>Reads the unit price from meta.usageWeights. Queries ListModelCards by using modelProvider and the model name to obtain the standard template. If meta.mediaTemplate is bound, this template name is used. A pricingStatus of Ready indicates that the price of the current version is synchronized.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the AI models within a source.</p>
     * 
     * @param request GetAiModelSourceModelRequest
     * @return GetAiModelSourceModelResponse
     */
    public GetAiModelSourceModelResponse getAiModelSourceModel(String modelCardId, GetAiModelSourceModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAiModelSourceModelWithOptions(modelCardId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the effective field collection configurations for each URI of the request of an HTTP API under a specified cloud-native API gateway, including the field source, JSONPath, collection status, switch permission, and template origin.</p>
     * 
     * @param request GetApiPathFieldConfigRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetApiPathFieldConfigResponse
     */
    public GetApiPathFieldConfigResponse getApiPathFieldConfigWithOptions(GetApiPathFieldConfigRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.httpApiId)) {
            query.put("httpApiId", request.httpApiId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetApiPathFieldConfig"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api-path-fields/configs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetApiPathFieldConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the effective field collection configurations for each URI of the request of an HTTP API under a specified cloud-native API gateway, including the field source, JSONPath, collection status, switch permission, and template origin.</p>
     * 
     * @param request GetApiPathFieldConfigRequest
     * @return GetApiPathFieldConfigResponse
     */
    public GetApiPathFieldConfigResponse getApiPathFieldConfig(GetApiPathFieldConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getApiPathFieldConfigWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the field template corresponding to the API request path and returns the template name, applicable protocol, template description, and the set of fields defined by the template, including field keys, JSONPaths, value sources, and statistical categories.</p>
     * 
     * @param request GetApiPathFieldTemplateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetApiPathFieldTemplateResponse
     */
    public GetApiPathFieldTemplateResponse getApiPathFieldTemplateWithOptions(GetApiPathFieldTemplateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "GetApiPathFieldTemplate"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api-path-fields/template"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetApiPathFieldTemplateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the field template corresponding to the API request path and returns the template name, applicable protocol, template description, and the set of fields defined by the template, including field keys, JSONPaths, value sources, and statistical categories.</p>
     * 
     * @param request GetApiPathFieldTemplateRequest
     * @return GetApiPathFieldTemplateResponse
     */
    public GetApiPathFieldTemplateResponse getApiPathFieldTemplate(GetApiPathFieldTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getApiPathFieldTemplateWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries batch export tasks.</p>
     * 
     * @param request GetBatchExportTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBatchExportTaskResponse
     */
    public GetBatchExportTaskResponse getBatchExportTaskWithOptions(String taskId, GetBatchExportTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBatchExportTask"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-api-batch-export-tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBatchExportTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries batch export tasks.</p>
     * 
     * @param request GetBatchExportTaskRequest
     * @return GetBatchExportTaskResponse
     */
    public GetBatchExportTaskResponse getBatchExportTask(String taskId, GetBatchExportTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getBatchExportTaskWithOptions(taskId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries batch import tasks. The task ID is returned after a batch import task is created by calling BatchImportHttpApis. Pass an empty string to list all existing batch import tasks.</p>
     * 
     * @param request GetBatchImportTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBatchImportTaskResponse
     */
    public GetBatchImportTaskResponse getBatchImportTaskWithOptions(String taskId, GetBatchImportTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBatchImportTask"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-api-batch-import-tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBatchImportTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries batch import tasks. The task ID is returned after a batch import task is created by calling BatchImportHttpApis. Pass an empty string to list all existing batch import tasks.</p>
     * 
     * @param request GetBatchImportTaskRequest
     * @return GetBatchImportTaskResponse
     */
    public GetBatchImportTaskResponse getBatchImportTask(String taskId, GetBatchImportTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getBatchImportTaskWithOptions(taskId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified consumer, including the name, description, enabled status, validity period, identity authentication configuration, and associated consumer groups.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a consumer.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetConsumerResponse
     */
    public GetConsumerResponse getConsumerWithOptions(String consumerId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetConsumer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetConsumerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified consumer, including the name, description, enabled status, validity period, identity authentication configuration, and associated consumer groups.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a consumer.</p>
     * @return GetConsumerResponse
     */
    public GetConsumerResponse getConsumer(String consumerId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getConsumerWithOptions(consumerId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the access overview of a specified consumer, including access details across dimensions such as gateways, resources, models, and quotas.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the access overview of a consumer.</p>
     * 
     * @param request GetConsumerAccessOverviewRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetConsumerAccessOverviewResponse
     */
    public GetConsumerAccessOverviewResponse getConsumerAccessOverviewWithOptions(String consumerId, GetConsumerAccessOverviewRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeModelConcurrency)) {
            query.put("includeModelConcurrency", request.includeModelConcurrency);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeModelRpm)) {
            query.put("includeModelRpm", request.includeModelRpm);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeModelTpm)) {
            query.put("includeModelTpm", request.includeModelTpm);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetConsumerAccessOverview"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-access/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + "/overview"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetConsumerAccessOverviewResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the access overview of a specified consumer, including access details across dimensions such as gateways, resources, models, and quotas.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the access overview of a consumer.</p>
     * 
     * @param request GetConsumerAccessOverviewRequest
     * @return GetConsumerAccessOverviewResponse
     */
    public GetConsumerAccessOverviewResponse getConsumerAccessOverview(String consumerId, GetConsumerAccessOverviewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getConsumerAccessOverviewWithOptions(consumerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>[Deprecated]</em>* This operation is deprecated. To query a single authorization rule for a specified consumer, use QueryConsumerAuthorizationRules (GET /v1/authorization-rules) instead. Pass the consumerId from the original path as a query parameter and set groupByApi to false. The new operation does not support direct queries by consumerAuthorizationRuleId. Use pageNumber and pageSize for pagination, and match the target rule by consumerAuthorizationRuleId in the data.items array of each page.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a consumer authorization rule.</p>
     * 
     * @deprecated OpenAPI GetConsumerAuthorizationRule is deprecated
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetConsumerAuthorizationRuleResponse
     */
    @Deprecated
    // Deprecated
    public GetConsumerAuthorizationRuleResponse getConsumerAuthorizationRuleWithOptions(String consumerAuthorizationRuleId, String consumerId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetConsumerAuthorizationRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + "/authorization-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerAuthorizationRuleId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetConsumerAuthorizationRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p><em>[Deprecated]</em>* This operation is deprecated. To query a single authorization rule for a specified consumer, use QueryConsumerAuthorizationRules (GET /v1/authorization-rules) instead. Pass the consumerId from the original path as a query parameter and set groupByApi to false. The new operation does not support direct queries by consumerAuthorizationRuleId. Use pageNumber and pageSize for pagination, and match the target rule by consumerAuthorizationRuleId in the data.items array of each page.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a consumer authorization rule.</p>
     * 
     * @deprecated OpenAPI GetConsumerAuthorizationRule is deprecated
     * @return GetConsumerAuthorizationRuleResponse
     */
    @Deprecated
    // Deprecated
    public GetConsumerAuthorizationRuleResponse getConsumerAuthorizationRule(String consumerAuthorizationRuleId, String consumerId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getConsumerAuthorizationRuleWithOptions(consumerAuthorizationRuleId, consumerId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a consumer group.</p>
     * 
     * @param request GetConsumerGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetConsumerGroupResponse
     */
    public GetConsumerGroupResponse getConsumerGroupWithOptions(String consumerGroupId, GetConsumerGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetConsumerGroup"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerGroupId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetConsumerGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a consumer group.</p>
     * 
     * @param request GetConsumerGroupRequest
     * @return GetConsumerGroupResponse
     */
    public GetConsumerGroupResponse getConsumerGroup(String consumerGroupId, GetConsumerGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getConsumerGroupWithOptions(consumerGroupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the monitoring log dashboard.</p>
     * 
     * @param tmpReq GetDashboardRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDashboardResponse
     */
    public GetDashboardResponse getDashboardWithOptions(String gatewayId, GetDashboardRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetDashboardShrinkRequest request = new GetDashboardShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.filter)) {
            request.filterShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.filter, "filter", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.acceptLanguage)) {
            query.put("acceptLanguage", request.acceptLanguage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apiId)) {
            query.put("apiId", request.apiId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterShrink)) {
            query.put("filter", request.filterShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginClassId)) {
            query.put("pluginClassId", request.pluginClassId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginId)) {
            query.put("pluginId", request.pluginId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routeId)) {
            query.put("routeId", request.routeId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            query.put("source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.upstreamCluster)) {
            query.put("upstreamCluster", request.upstreamCluster);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDashboard"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/dashboards"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDashboardResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the monitoring log dashboard.</p>
     * 
     * @param request GetDashboardRequest
     * @return GetDashboardResponse
     */
    public GetDashboardResponse getDashboard(String gatewayId, GetDashboardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDashboardWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin and call sequence</h2>
     * <p>This operation queries the account information of the currently logged-on developer. You must complete the following steps in order:</p>
     * <ol>
     * <li>Call CreatePortal to create a developer portal and obtain the portalId.</li>
     * <li>Call CreateDeveloper to register a developer account under the portal.</li>
     * <li>Call LoginDeveloper to log on to the developer account and obtain the accessToken.</li>
     * <li>Call this operation with the accessToken obtained in the previous step.
     * Related operations: CreatePortal, CreateDeveloper, and LoginDeveloper.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the account information of the currently logged-on developer and returns the developer ID, portal ID, username, and status.</p>
     * 
     * @param request GetDeveloperRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDeveloperResponse
     */
    public GetDeveloperResponse getDeveloperWithOptions(GetDeveloperRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDeveloper"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/developers/profile"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDeveloperResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin and call sequence</h2>
     * <p>This operation queries the account information of the currently logged-on developer. You must complete the following steps in order:</p>
     * <ol>
     * <li>Call CreatePortal to create a developer portal and obtain the portalId.</li>
     * <li>Call CreateDeveloper to register a developer account under the portal.</li>
     * <li>Call LoginDeveloper to log on to the developer account and obtain the accessToken.</li>
     * <li>Call this operation with the accessToken obtained in the previous step.
     * Related operations: CreatePortal, CreateDeveloper, and LoginDeveloper.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the account information of the currently logged-on developer and returns the developer ID, portal ID, username, and status.</p>
     * 
     * @param request GetDeveloperRequest
     * @return GetDeveloperResponse
     */
    public GetDeveloperResponse getDeveloper(GetDeveloperRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDeveloperWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the direct-supply models and candidate models for a specified gateway, including billing, capabilities, and available invocation paths.</p>
     * 
     * @param request GetDirectSupplyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDirectSupplyResponse
     */
    public GetDirectSupplyResponse getDirectSupplyWithOptions(GetDirectSupplyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDirectSupply"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/direct-supply"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDirectSupplyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the direct-supply models and candidate models for a specified gateway, including billing, capabilities, and available invocation paths.</p>
     * 
     * @param request GetDirectSupplyRequest
     * @return GetDirectSupplyResponse
     */
    public GetDirectSupplyResponse getDirectSupply(GetDirectSupplyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDirectSupplyWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a domain name.</p>
     * 
     * @param request GetDomainRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDomainResponse
     */
    public GetDomainResponse getDomainWithOptions(String domainId, GetDomainRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.withStatistics)) {
            query.put("withStatistics", request.withStatistics);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDomain"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/domains/" + com.aliyun.openapiutil.Client.getEncodeParam(domainId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDomainResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a domain name.</p>
     * 
     * @param request GetDomainRequest
     * @return GetDomainResponse
     */
    public GetDomainResponse getDomain(String domainId, GetDomainRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDomainWithOptions(domainId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries an environment.</p>
     * 
     * @deprecated OpenAPI GetEnvironment is deprecated
     * 
     * @param request GetEnvironmentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetEnvironmentResponse
     */
    @Deprecated
    // Deprecated
    public GetEnvironmentResponse getEnvironmentWithOptions(String environmentId, GetEnvironmentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.withStatistics)) {
            query.put("withStatistics", request.withStatistics);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withVpcInfo)) {
            query.put("withVpcInfo", request.withVpcInfo);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetEnvironment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/environments/" + com.aliyun.openapiutil.Client.getEncodeParam(environmentId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetEnvironmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries an environment.</p>
     * 
     * @deprecated OpenAPI GetEnvironment is deprecated
     * 
     * @param request GetEnvironmentRequest
     * @return GetEnvironmentResponse
     */
    @Deprecated
    // Deprecated
    public GetEnvironmentResponse getEnvironment(String environmentId, GetEnvironmentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getEnvironmentWithOptions(environmentId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the basic information of a gateway, such as the associated VPC, vSwitch, and gateway endpoint.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGatewayResponse
     */
    public GetGatewayResponse getGatewayWithOptions(String gatewayId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGateway"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGatewayResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the basic information of a gateway, such as the associated VPC, vSwitch, and gateway endpoint.</p>
     * @return GetGatewayResponse
     */
    public GetGatewayResponse getGateway(String gatewayId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getGatewayWithOptions(gatewayId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the dynamic forwarding ExtProc gRPC service and port currently bound to the specified gateway. Returns bound=false if no service is bound.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the dynamic forwarding ExtProc service bound to the gateway.</p>
     * 
     * @param request GetGatewayDfpExtProcServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGatewayDfpExtProcServiceResponse
     */
    public GetGatewayDfpExtProcServiceResponse getGatewayDfpExtProcServiceWithOptions(String gatewayId, GetGatewayDfpExtProcServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGatewayDfpExtProcService"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/dfp-ext-proc-service"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGatewayDfpExtProcServiceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the dynamic forwarding ExtProc gRPC service and port currently bound to the specified gateway. Returns bound=false if no service is bound.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the dynamic forwarding ExtProc service bound to the gateway.</p>
     * 
     * @param request GetGatewayDfpExtProcServiceRequest
     * @return GetGatewayDfpExtProcServiceResponse
     */
    public GetGatewayDfpExtProcServiceResponse getGatewayDfpExtProcService(String gatewayId, GetGatewayDfpExtProcServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getGatewayDfpExtProcServiceWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the elastic rules of a gateway.</p>
     * 
     * @param request GetGatewayElasticPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGatewayElasticPolicyResponse
     */
    public GetGatewayElasticPolicyResponse getGatewayElasticPolicyWithOptions(String gatewayId, GetGatewayElasticPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGatewayElasticPolicy"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/elastic-policy"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGatewayElasticPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the elastic rules of a gateway.</p>
     * 
     * @param request GetGatewayElasticPolicyRequest
     * @return GetGatewayElasticPolicyResponse
     */
    public GetGatewayElasticPolicyResponse getGatewayElasticPolicy(String gatewayId, GetGatewayElasticPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getGatewayElasticPolicyWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a specific consumer quota rule on an AI gateway.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a gateway quota throttling rule.</p>
     * 
     * @param request GetGatewayQuotaRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGatewayQuotaRuleResponse
     */
    public GetGatewayQuotaRuleResponse getGatewayQuotaRuleWithOptions(String gatewayId, String ruleId, GetGatewayQuotaRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerPageNumber)) {
            query.put("consumerPageNumber", request.consumerPageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumerPageSize)) {
            query.put("consumerPageSize", request.consumerPageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withConsumers)) {
            query.put("withConsumers", request.withConsumers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withSubjects)) {
            query.put("withSubjects", request.withSubjects);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGatewayQuotaRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(ruleId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGatewayQuotaRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a specific consumer quota rule on an AI gateway.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a gateway quota throttling rule.</p>
     * 
     * @param request GetGatewayQuotaRuleRequest
     * @return GetGatewayQuotaRuleResponse
     */
    public GetGatewayQuotaRuleResponse getGatewayQuotaRule(String gatewayId, String ruleId, GetGatewayQuotaRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getGatewayQuotaRuleWithOptions(gatewayId, ruleId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation retrieves the usage details of a specific consumption subject under a quota rule. Note that this operation takes effect only for AI gateways of a version later than 2.1.19. Prerequisites: Before you call this operation, make sure that Simple Log Service (SLS) log delivery is enabled for the target gateway by calling UpdateGatewayFeature(name=log-config, value={&quot;enable&quot;:true}). Otherwise, the CloudProductInactive.LogDeliveryNotEnabled error is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the usage details of a subject under a gateway quota throttling rule, including the used quota, total quota, whether the limit is exceeded, usage details, and consumption records.</p>
     * 
     * @param request GetGatewayQuotaRuleSubjectUsageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGatewayQuotaRuleSubjectUsageResponse
     */
    public GetGatewayQuotaRuleSubjectUsageResponse getGatewayQuotaRuleSubjectUsageWithOptions(String gatewayId, String ruleId, String subjectId, GetGatewayQuotaRuleSubjectUsageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filterFailedRequests)) {
            query.put("filterFailedRequests", request.filterFailedRequests);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGatewayQuotaRuleSubjectUsage"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(ruleId) + "/subjects/" + com.aliyun.openapiutil.Client.getEncodeParam(subjectId) + "/usage"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGatewayQuotaRuleSubjectUsageResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation retrieves the usage details of a specific consumption subject under a quota rule. Note that this operation takes effect only for AI gateways of a version later than 2.1.19. Prerequisites: Before you call this operation, make sure that Simple Log Service (SLS) log delivery is enabled for the target gateway by calling UpdateGatewayFeature(name=log-config, value={&quot;enable&quot;:true}). Otherwise, the CloudProductInactive.LogDeliveryNotEnabled error is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the usage details of a subject under a gateway quota throttling rule, including the used quota, total quota, whether the limit is exceeded, usage details, and consumption records.</p>
     * 
     * @param request GetGatewayQuotaRuleSubjectUsageRequest
     * @return GetGatewayQuotaRuleSubjectUsageResponse
     */
    public GetGatewayQuotaRuleSubjectUsageResponse getGatewayQuotaRuleSubjectUsage(String gatewayId, String ruleId, String subjectId, GetGatewayQuotaRuleSubjectUsageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getGatewayQuotaRuleSubjectUsageWithOptions(gatewayId, ruleId, subjectId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Call flow</h2>
     * <p>First, call CreateGatewayQuotaRuleSubjectUsageExportTask to create a task. Then, use the returned taskId along with the same gatewayId, ruleId, and subjectId to call this operation in the same region.</p>
     * <ul>
     * <li>Pending or Running: The task is not yet complete. You can query again after a period of time.</li>
     * <li>Success: Check result.fileExpired and result.downloadUrl. If the file has not expired and a link is returned, you can download the file.</li>
     * <li>Failed: Troubleshoot the issue based on errorMessage. To re-export, call the create operation with a new clientToken.</li>
     * </ul>
     * <h2>Download link and file validity period</h2>
     * <p>Each successful query for a task whose file has not expired generates a signed link valid for 10 minutes. Download the file promptly based on downloadUrlExpiredAt. If the link expires but the file has not reached fileExpiredAt, you can query again to obtain a new link. Re-querying does not regenerate the file or extend its 24-hour validity period.
     * After the file reaches fileExpiredAt, this operation no longer issues new links. It returns fileExpired=true and omits downloadUrl and downloadUrlExpiredAt. The task status remains Success. To export again, create a new task.</p>
     * <h2>Query scope and task progress</h2>
     * <p>This operation returns only export tasks that match the current user, region, gateway, rule, and subject path. If the path does not match or the task does not exist, a not found error is returned. Existing tasks are queried based on the information recorded at creation. The export conditions are not recalculated due to subsequent rule resets or subject name changes.
     * If a task remains in the Pending or Running state for more than 10 minutes after creation, the query treats it as a timeout failure. Determine completion based on the status field, not just totalCount or processedCount.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status, processing progress, failure cause, and file download information of an export task for quota rule subject usage details.</p>
     * 
     * @param request GetGatewayQuotaRuleSubjectUsageExportTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGatewayQuotaRuleSubjectUsageExportTaskResponse
     */
    public GetGatewayQuotaRuleSubjectUsageExportTaskResponse getGatewayQuotaRuleSubjectUsageExportTaskWithOptions(String gatewayId, String ruleId, String subjectId, String taskId, GetGatewayQuotaRuleSubjectUsageExportTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGatewayQuotaRuleSubjectUsageExportTask"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(ruleId) + "/subjects/" + com.aliyun.openapiutil.Client.getEncodeParam(subjectId) + "/usage/export-tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGatewayQuotaRuleSubjectUsageExportTaskResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Call flow</h2>
     * <p>First, call CreateGatewayQuotaRuleSubjectUsageExportTask to create a task. Then, use the returned taskId along with the same gatewayId, ruleId, and subjectId to call this operation in the same region.</p>
     * <ul>
     * <li>Pending or Running: The task is not yet complete. You can query again after a period of time.</li>
     * <li>Success: Check result.fileExpired and result.downloadUrl. If the file has not expired and a link is returned, you can download the file.</li>
     * <li>Failed: Troubleshoot the issue based on errorMessage. To re-export, call the create operation with a new clientToken.</li>
     * </ul>
     * <h2>Download link and file validity period</h2>
     * <p>Each successful query for a task whose file has not expired generates a signed link valid for 10 minutes. Download the file promptly based on downloadUrlExpiredAt. If the link expires but the file has not reached fileExpiredAt, you can query again to obtain a new link. Re-querying does not regenerate the file or extend its 24-hour validity period.
     * After the file reaches fileExpiredAt, this operation no longer issues new links. It returns fileExpired=true and omits downloadUrl and downloadUrlExpiredAt. The task status remains Success. To export again, create a new task.</p>
     * <h2>Query scope and task progress</h2>
     * <p>This operation returns only export tasks that match the current user, region, gateway, rule, and subject path. If the path does not match or the task does not exist, a not found error is returned. Existing tasks are queried based on the information recorded at creation. The export conditions are not recalculated due to subsequent rule resets or subject name changes.
     * If a task remains in the Pending or Running state for more than 10 minutes after creation, the query treats it as a timeout failure. Determine completion based on the status field, not just totalCount or processedCount.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status, processing progress, failure cause, and file download information of an export task for quota rule subject usage details.</p>
     * 
     * @param request GetGatewayQuotaRuleSubjectUsageExportTaskRequest
     * @return GetGatewayQuotaRuleSubjectUsageExportTaskResponse
     */
    public GetGatewayQuotaRuleSubjectUsageExportTaskResponse getGatewayQuotaRuleSubjectUsageExportTask(String gatewayId, String ruleId, String subjectId, String taskId, GetGatewayQuotaRuleSubjectUsageExportTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getGatewayQuotaRuleSubjectUsageExportTaskWithOptions(gatewayId, ruleId, subjectId, taskId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the usage, effective limits, and statistical scopes of nine resource quotas for a specified API gateway or AI gateway. This operation is read-only, and a successful response includes all nine items. Quota values for custom plug-ins are not displayed. The result is a current observation read independently from various sources and does not guarantee the success of adding new resources.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the resource quotas and usage of a gateway.</p>
     * 
     * @param request GetGatewayResourceQuotaUsageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGatewayResourceQuotaUsageResponse
     */
    public GetGatewayResourceQuotaUsageResponse getGatewayResourceQuotaUsageWithOptions(String gatewayId, GetGatewayResourceQuotaUsageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGatewayResourceQuotaUsage"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/resource-quota-usage"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGatewayResourceQuotaUsageResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the usage, effective limits, and statistical scopes of nine resource quotas for a specified API gateway or AI gateway. This operation is read-only, and a successful response includes all nine items. Quota values for custom plug-ins are not displayed. The result is a current observation read independently from various sources and does not guarantee the success of adding new resources.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the resource quotas and usage of a gateway.</p>
     * 
     * @param request GetGatewayResourceQuotaUsageRequest
     * @return GetGatewayResourceQuotaUsageResponse
     */
    public GetGatewayResourceQuotaUsageResponse getGatewayResourceQuotaUsage(String gatewayId, GetGatewayResourceQuotaUsageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getGatewayResourceQuotaUsageWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the Redis summary for the current half-open period of the configured metering policy for the dedicated Professional AI gateway of the current user. Only the total number of instances is supported. Time ranges, models, connections, or SLS destination filters are not accepted. A value of false for data_present indicates that no period data is available, and the value is not padded with zeros.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the current period usage of the configured metering policy for a dedicated Professional AI gateway. Returns a specific error if periodic metering is not configured, and does not pad with zeros when no period data is available.</p>
     * 
     * @param request GetGatewayWebsocketUsageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetGatewayWebsocketUsageResponse
     */
    public GetGatewayWebsocketUsageResponse getGatewayWebsocketUsageWithOptions(String gatewayId, GetGatewayWebsocketUsageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetGatewayWebsocketUsage"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/websocket-observability/usage"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetGatewayWebsocketUsageResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the Redis summary for the current half-open period of the configured metering policy for the dedicated Professional AI gateway of the current user. Only the total number of instances is supported. Time ranges, models, connections, or SLS destination filters are not accepted. A value of false for data_present indicates that no period data is available, and the value is not padded with zeros.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the current period usage of the configured metering policy for a dedicated Professional AI gateway. Returns a specific error if periodic metering is not configured, and does not pad with zeros when no period data is available.</p>
     * 
     * @param request GetGatewayWebsocketUsageRequest
     * @return GetGatewayWebsocketUsageResponse
     */
    public GetGatewayWebsocketUsageResponse getGatewayWebsocketUsage(String gatewayId, GetGatewayWebsocketUsageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getGatewayWebsocketUsageWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a single HiMarket consumer by consumer ID and returns the consumer ID, name, description, and whether the consumer is a primary consumer.</p>
     * 
     * @param request GetHiMarketConsumerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetHiMarketConsumerResponse
     */
    public GetHiMarketConsumerResponse getHiMarketConsumerWithOptions(String consumerId, GetHiMarketConsumerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetHiMarketConsumer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetHiMarketConsumerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a single HiMarket consumer by consumer ID and returns the consumer ID, name, description, and whether the consumer is a primary consumer.</p>
     * 
     * @param request GetHiMarketConsumerRequest
     * @return GetHiMarketConsumerResponse
     */
    public GetHiMarketConsumerResponse getHiMarketConsumer(String consumerId, GetHiMarketConsumerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getHiMarketConsumerWithOptions(consumerId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the credential information of a HiMarket consumer by consumer ID. The response includes API key and HMAC credential configurations. The credential members are defined by the common data structures HiMarketApiKeyConfig and HiMarketHmacConfig.</p>
     * 
     * @param request GetHiMarketConsumerCredentialRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetHiMarketConsumerCredentialResponse
     */
    public GetHiMarketConsumerCredentialResponse getHiMarketConsumerCredentialWithOptions(String consumerId, GetHiMarketConsumerCredentialRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetHiMarketConsumerCredential"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + "/credentials"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetHiMarketConsumerCredentialResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the credential information of a HiMarket consumer by consumer ID. The response includes API key and HMAC credential configurations. The credential members are defined by the common data structures HiMarketApiKeyConfig and HiMarketHmacConfig.</p>
     * 
     * @param request GetHiMarketConsumerCredentialRequest
     * @return GetHiMarketConsumerCredentialResponse
     */
    public GetHiMarketConsumerCredentialResponse getHiMarketConsumerCredential(String consumerId, GetHiMarketConsumerCredentialRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getHiMarketConsumerCredentialWithOptions(consumerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified HTTP API, including basic information and configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves HTTP API information.</p>
     * 
     * @param request GetHttpApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetHttpApiResponse
     */
    public GetHttpApiResponse getHttpApiWithOptions(String httpApiId, GetHttpApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expandPolicyConfigs)) {
            query.put("expandPolicyConfigs", request.expandPolicyConfigs);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetHttpApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetHttpApiResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified HTTP API, including basic information and configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves HTTP API information.</p>
     * 
     * @param request GetHttpApiRequest
     * @return GetHttpApiResponse
     */
    public GetHttpApiResponse getHttpApi(String httpApiId, GetHttpApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getHttpApiWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves API operation information.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetHttpApiOperationResponse
     */
    public GetHttpApiOperationResponse getHttpApiOperationWithOptions(String httpApiId, String operationId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetHttpApiOperation"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/operations/" + com.aliyun.openapiutil.Client.getEncodeParam(operationId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetHttpApiOperationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves API operation information.</p>
     * @return GetHttpApiOperationResponse
     */
    public GetHttpApiOperationResponse getHttpApiOperation(String httpApiId, String operationId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getHttpApiOperationWithOptions(httpApiId, operationId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the route details of an HTTP API.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetHttpApiRouteResponse
     */
    public GetHttpApiRouteResponse getHttpApiRouteWithOptions(String httpApiId, String routeId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetHttpApiRoute"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/routes/" + com.aliyun.openapiutil.Client.getEncodeParam(routeId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetHttpApiRouteResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the route details of an HTTP API.</p>
     * @return GetHttpApiRouteResponse
     */
    public GetHttpApiRouteResponse getHttpApiRoute(String httpApiId, String routeId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getHttpApiRouteWithOptions(httpApiId, routeId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a logical model.</p>
     * 
     * @param request GetLogicalModelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetLogicalModelResponse
     */
    public GetLogicalModelResponse getLogicalModelWithOptions(String logicalModelId, GetLogicalModelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetLogicalModel"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/logical-models/" + com.aliyun.openapiutil.Client.getEncodeParam(logicalModelId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetLogicalModelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a logical model.</p>
     * 
     * @param request GetLogicalModelRequest
     * @return GetLogicalModelResponse
     */
    public GetLogicalModelResponse getLogicalModel(String logicalModelId, GetLogicalModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getLogicalModelWithOptions(logicalModelId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the logical model configuration delivery.</p>
     * 
     * @param request GetLogicalModelDeploymentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetLogicalModelDeploymentResponse
     */
    public GetLogicalModelDeploymentResponse getLogicalModelDeploymentWithOptions(String operationId, GetLogicalModelDeploymentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetLogicalModelDeployment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/logical-model-deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(operationId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetLogicalModelDeploymentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the logical model configuration delivery.</p>
     * 
     * @param request GetLogicalModelDeploymentRequest
     * @return GetLogicalModelDeploymentResponse
     */
    public GetLogicalModelDeploymentResponse getLogicalModelDeployment(String operationId, GetLogicalModelDeploymentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getLogicalModelDeploymentWithOptions(operationId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves an MCP server.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMcpServerResponse
     */
    public GetMcpServerResponse getMcpServerWithOptions(String mcpServerId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMcpServer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/mcp-servers/" + com.aliyun.openapiutil.Client.getEncodeParam(mcpServerId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMcpServerResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves an MCP server.</p>
     * @return GetMcpServerResponse
     */
    public GetMcpServerResponse getMcpServer(String mcpServerId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMcpServerWithOptions(mcpServerId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the namespaced services for migration.</p>
     * 
     * @param request GetMigrationNamespacedServicesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMigrationNamespacedServicesResponse
     */
    public GetMigrationNamespacedServicesResponse getMigrationNamespacedServicesWithOptions(String taskId, GetMigrationNamespacedServicesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMigrationNamespacedServices"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/migration-tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + "/namespaced-services"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMigrationNamespacedServicesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the namespaced services for migration.</p>
     * 
     * @param request GetMigrationNamespacedServicesRequest
     * @return GetMigrationNamespacedServicesResponse
     */
    public GetMigrationNamespacedServicesResponse getMigrationNamespacedServices(String taskId, GetMigrationNamespacedServicesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMigrationNamespacedServicesWithOptions(taskId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a migration task.</p>
     * 
     * @param request GetMigrationTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMigrationTaskResponse
     */
    public GetMigrationTaskResponse getMigrationTaskWithOptions(String taskId, GetMigrationTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMigrationTask"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/migration-tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMigrationTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a migration task.</p>
     * 
     * @param request GetMigrationTaskRequest
     * @return GetMigrationTaskResponse
     */
    public GetMigrationTaskResponse getMigrationTask(String taskId, GetMigrationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getMigrationTaskWithOptions(taskId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>During deletion, check the deleteStatus for Deleting or DeleteFailed and review the deployErrorMessage. The NotFound.ModelApi error is returned only after the target model API is completely deleted. Missing dependencies, permission errors, or storage errors do not indicate that the deletion is complete.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a model API.</p>
     * 
     * @param request GetModelApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetModelApiResponse
     */
    public GetModelApiResponse getModelApiWithOptions(String httpApiId, GetModelApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetModelApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetModelApiResponse());
    }

    /**
     * <b>description</b> :
     * <p>During deletion, check the deleteStatus for Deleting or DeleteFailed and review the deployErrorMessage. The NotFound.ModelApi error is returned only after the target model API is completely deleted. Missing dependencies, permission errors, or storage errors do not indicate that the deletion is complete.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a model API.</p>
     * 
     * @param request GetModelApiRequest
     * @return GetModelApiResponse
     */
    public GetModelApiResponse getModelApi(String httpApiId, GetModelApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getModelApiWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the concurrency throttling rules for a model.</p>
     * 
     * @param request GetModelConcurrencyLimitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetModelConcurrencyLimitResponse
     */
    public GetModelConcurrencyLimitResponse getModelConcurrencyLimitWithOptions(String gatewayId, String modelId, GetModelConcurrencyLimitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetModelConcurrencyLimit"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/model-concurrency/" + com.aliyun.openapiutil.Client.getEncodeParam(modelId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetModelConcurrencyLimitResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the concurrency throttling rules for a model.</p>
     * 
     * @param request GetModelConcurrencyLimitRequest
     * @return GetModelConcurrencyLimitResponse
     */
    public GetModelConcurrencyLimitResponse getModelConcurrencyLimit(String gatewayId, String modelId, GetModelConcurrencyLimitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getModelConcurrencyLimitWithOptions(gatewayId, modelId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the configuration, entitlement status, and the summary of the latest configuration deployment for a specified model group.</p>
     * 
     * @param request GetModelGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetModelGroupResponse
     */
    public GetModelGroupResponse getModelGroupWithOptions(String modelGroupId, GetModelGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetModelGroup"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(modelGroupId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetModelGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the configuration, entitlement status, and the summary of the latest configuration deployment for a specified model group.</p>
     * 
     * @param request GetModelGroupRequest
     * @return GetModelGroupResponse
     */
    public GetModelGroupResponse getModelGroup(String modelGroupId, GetModelGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getModelGroupWithOptions(modelGroupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the request rate limiting rules for a specified model in a dedicated AI gateway, and returns the global limit, the requests per minute (RPM) limits for each consumer and consumer group, and the current revision.</p>
     * 
     * @param request GetModelRequestRateLimitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetModelRequestRateLimitResponse
     */
    public GetModelRequestRateLimitResponse getModelRequestRateLimitWithOptions(String gatewayId, String modelId, GetModelRequestRateLimitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetModelRequestRateLimit"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/model-rpm/" + com.aliyun.openapiutil.Client.getEncodeParam(modelId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetModelRequestRateLimitResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the request rate limiting rules for a specified model in a dedicated AI gateway, and returns the global limit, the requests per minute (RPM) limits for each consumer and consumer group, and the current revision.</p>
     * 
     * @param request GetModelRequestRateLimitRequest
     * @return GetModelRequestRateLimitResponse
     */
    public GetModelRequestRateLimitResponse getModelRequestRateLimit(String gatewayId, String modelId, GetModelRequestRateLimitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getModelRequestRateLimitWithOptions(gatewayId, modelId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the token throttling rules for a model.</p>
     * 
     * @param request GetModelTokenRateLimitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetModelTokenRateLimitResponse
     */
    public GetModelTokenRateLimitResponse getModelTokenRateLimitWithOptions(String gatewayId, String modelId, GetModelTokenRateLimitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetModelTokenRateLimit"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/model-tpm/" + com.aliyun.openapiutil.Client.getEncodeParam(modelId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetModelTokenRateLimitResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the token throttling rules for a model.</p>
     * 
     * @param request GetModelTokenRateLimitRequest
     * @return GetModelTokenRateLimitResponse
     */
    public GetModelTokenRateLimitResponse getModelTokenRateLimit(String gatewayId, String modelId, GetModelTokenRateLimitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getModelTokenRateLimitWithOptions(gatewayId, modelId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a plug-in attachment.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPluginAttachmentResponse
     */
    public GetPluginAttachmentResponse getPluginAttachmentWithOptions(String pluginAttachmentId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPluginAttachment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-attachments/" + com.aliyun.openapiutil.Client.getEncodeParam(pluginAttachmentId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPluginAttachmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a plug-in attachment.</p>
     * @return GetPluginAttachmentResponse
     */
    public GetPluginAttachmentResponse getPluginAttachment(String pluginAttachmentId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPluginAttachmentWithOptions(pluginAttachmentId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a custom plugin class.</p>
     * 
     * @param request GetPluginClassRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPluginClassResponse
     */
    public GetPluginClassResponse getPluginClassWithOptions(String pluginClassId, GetPluginClassRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPluginClass"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-classes/" + com.aliyun.openapiutil.Client.getEncodeParam(pluginClassId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPluginClassResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a custom plugin class.</p>
     * 
     * @param request GetPluginClassRequest
     * @return GetPluginClassResponse
     */
    public GetPluginClassResponse getPluginClass(String pluginClassId, GetPluginClassRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPluginClassWithOptions(pluginClassId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the plug-in WebIDE workspace.</p>
     * 
     * @param request GetPluginWorkspaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPluginWorkspaceResponse
     */
    public GetPluginWorkspaceResponse getPluginWorkspaceWithOptions(String workspaceId, GetPluginWorkspaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPluginWorkspace"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspaceId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPluginWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the plug-in WebIDE workspace.</p>
     * 
     * @param request GetPluginWorkspaceRequest
     * @return GetPluginWorkspaceResponse
     */
    public GetPluginWorkspaceResponse getPluginWorkspace(String workspaceId, GetPluginWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPluginWorkspaceWithOptions(workspaceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a policy.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPolicyResponse
     */
    public GetPolicyResponse getPolicyWithOptions(String policyId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPolicy"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a policy.</p>
     * @return GetPolicyResponse
     */
    public GetPolicyResponse getPolicy(String policyId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPolicyWithOptions(policyId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries policy resource attachments.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPolicyAttachmentResponse
     */
    public GetPolicyAttachmentResponse getPolicyAttachmentWithOptions(String policyAttachmentId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPolicyAttachment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/policy-attachments/" + com.aliyun.openapiutil.Client.getEncodeParam(policyAttachmentId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPolicyAttachmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries policy resource attachments.</p>
     * @return GetPolicyAttachmentResponse
     */
    public GetPolicyAttachmentResponse getPolicyAttachment(String policyAttachmentId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPolicyAttachmentWithOptions(policyAttachmentId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a single HiMarket developer portal by portal ID, and returns the portal name, description, region ID, portal configuration, and portal domain name configuration.</p>
     * 
     * @param request GetPortalRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPortalResponse
     */
    public GetPortalResponse getPortalWithOptions(String portalId, GetPortalRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPortal"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/portals/" + com.aliyun.openapiutil.Client.getEncodeParam(portalId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPortalResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a single HiMarket developer portal by portal ID, and returns the portal name, description, region ID, portal configuration, and portal domain name configuration.</p>
     * 
     * @param request GetPortalRequest
     * @return GetPortalResponse
     */
    public GetPortalResponse getPortal(String portalId, GetPortalRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getPortalWithOptions(portalId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a single API product by API product ID and returns information such as the name, description, status, type, documentation, icon, automatic subscription approval setting, MCP, agent, and model configurations, product capability configurations, and region.</p>
     * 
     * @param request GetProductRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetProductResponse
     */
    public GetProductResponse getProductWithOptions(String productId, GetProductRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetProduct"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetProductResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a single API product by API product ID and returns information such as the name, description, status, type, documentation, icon, automatic subscription approval setting, MCP, agent, and model configurations, product capability configurations, and region.</p>
     * 
     * @param request GetProductRequest
     * @return GetProductResponse
     */
    public GetProductResponse getProduct(String productId, GetProductRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getProductWithOptions(productId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a single product category by category ID and returns the ID, name, description, and icon of the category.</p>
     * 
     * @param request GetProductCategoryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetProductCategoryResponse
     */
    public GetProductCategoryResponse getProductCategoryWithOptions(String categoryId, GetProductCategoryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetProductCategory"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/product-categories/" + com.aliyun.openapiutil.Client.getEncodeParam(categoryId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetProductCategoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a single product category by category ID and returns the ID, name, description, and icon of the category.</p>
     * 
     * @param request GetProductCategoryRequest
     * @return GetProductCategoryResponse
     */
    public GetProductCategoryResponse getProductCategory(String categoryId, GetProductCategoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getProductCategoryWithOptions(categoryId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the API configurations associated with an API product by product ID, and returns the gateway ID and APIG association configurations.</p>
     * 
     * @param request GetProductRefRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetProductRefResponse
     */
    public GetProductRefResponse getProductRefWithOptions(String productId, GetProductRefRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetProductRef"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + "/ref"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetProductRefResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the API configurations associated with an API product by product ID, and returns the gateway ID and APIG association configurations.</p>
     * 
     * @param request GetProductRefRequest
     * @return GetProductRefResponse
     */
    public GetProductRefResponse getProductRef(String productId, GetProductRefRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getProductRefWithOptions(productId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves resource overview information.</p>
     * 
     * @param request GetResourceOverviewRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetResourceOverviewResponse
     */
    public GetResourceOverviewResponse getResourceOverviewWithOptions(GetResourceOverviewRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetResourceOverview"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/overview/resources"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetResourceOverviewResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves resource overview information.</p>
     * 
     * @param request GetResourceOverviewRequest
     * @return GetResourceOverviewResponse
     */
    public GetResourceOverviewResponse getResourceOverview(GetResourceOverviewRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getResourceOverviewWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the risk item notification configuration.</p>
     * 
     * @param request GetRiskNotificationRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRiskNotificationResponse
     */
    public GetRiskNotificationResponse getRiskNotificationWithOptions(String gatewayId, GetRiskNotificationRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.riskCode)) {
            query.put("riskCode", request.riskCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRiskNotification"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/risk-check/notifications"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRiskNotificationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the risk item notification configuration.</p>
     * 
     * @param request GetRiskNotificationRequest
     * @return GetRiskNotificationResponse
     */
    public GetRiskNotificationResponse getRiskNotification(String gatewayId, GetRiskNotificationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRiskNotificationWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a secret.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSecretResponse
     */
    public GetSecretResponse getSecretWithOptions(String secretId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSecret"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/secrets/" + com.aliyun.openapiutil.Client.getEncodeParam(secretId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSecretResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a secret.</p>
     * @return GetSecretResponse
     */
    public GetSecretResponse getSecret(String secretId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSecretWithOptions(secretId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The API supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the secret value.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSecretValueResponse
     */
    public GetSecretValueResponse getSecretValueWithOptions(String name, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSecretValue"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/secrets/name/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + "/value"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSecretValueResponse());
    }

    /**
     * <b>description</b> :
     * <p>The API supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the secret value.</p>
     * @return GetSecretValueResponse
     */
    public GetSecretValueResponse getSecretValue(String name) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSecretValueWithOptions(name, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a service.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetServiceResponse
     */
    public GetServiceResponse getServiceWithOptions(String serviceId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetService"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/services/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a service.</p>
     * @return GetServiceResponse
     */
    public GetServiceResponse getService(String serviceId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getServiceWithOptions(serviceId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a service source.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSourceResponse
     */
    public GetSourceResponse getSourceWithOptions(String sourceId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSource"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/sources/" + com.aliyun.openapiutil.Client.getEncodeParam(sourceId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a service source.</p>
     * @return GetSourceResponse
     */
    public GetSourceResponse getSource(String sourceId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getSourceWithOptions(sourceId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the Tracing Analysis configuration.</p>
     * 
     * @param request GetTraceConfigRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTraceConfigResponse
     */
    public GetTraceConfigResponse getTraceConfigWithOptions(String gatewayId, GetTraceConfigRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.acceptLanguage)) {
            query.put("acceptLanguage", request.acceptLanguage);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTraceConfig"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/trace"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTraceConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the Tracing Analysis configuration.</p>
     * 
     * @param request GetTraceConfigRequest
     * @return GetTraceConfigResponse
     */
    public GetTraceConfigResponse getTraceConfig(String gatewayId, GetTraceConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTraceConfigWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Executes the callback step in the OIDC logon flow by submitting the code and state query parameters via the GET method. The response data includes the accessToken, tokenType, and expiresIn fields.</p>
     * 
     * @param request HandleOidcCallbackRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return HandleOidcCallbackResponse
     */
    public HandleOidcCallbackResponse handleOidcCallbackWithOptions(HandleOidcCallbackRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.code)) {
            query.put("code", request.code);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.state)) {
            query.put("state", request.state);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "HandleOidcCallback"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/oidc/callback"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new HandleOidcCallbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Executes the callback step in the OIDC logon flow by submitting the code and state query parameters via the GET method. The response data includes the accessToken, tokenType, and expiresIn fields.</p>
     * 
     * @param request HandleOidcCallbackRequest
     * @return HandleOidcCallbackResponse
     */
    public HandleOidcCallbackResponse handleOidcCallback(HandleOidcCallbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.handleOidcCallbackWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Imports an HTTP API. This operation supports importing OpenAPI 2.0 and OpenAPI 3.0.x definition files as REST APIs.</p>
     * 
     * @param request ImportHttpApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ImportHttpApiResponse
     */
    public ImportHttpApiResponse importHttpApiWithOptions(ImportHttpApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.deployConfigs)) {
            body.put("deployConfigs", request.deployConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpRouteId)) {
            body.put("mcpRouteId", request.mcpRouteId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            body.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.specContentBase64)) {
            body.put("specContentBase64", request.specContentBase64);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.specFileUrl)) {
            body.put("specFileUrl", request.specFileUrl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.specOssConfig)) {
            body.put("specOssConfig", request.specOssConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.strategy)) {
            body.put("strategy", request.strategy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetHttpApiId)) {
            body.put("targetHttpApiId", request.targetHttpApiId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.versionConfig)) {
            body.put("versionConfig", request.versionConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withGatewayExtension)) {
            body.put("withGatewayExtension", request.withGatewayExtension);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ImportHttpApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/import"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ImportHttpApiResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Imports an HTTP API. This operation supports importing OpenAPI 2.0 and OpenAPI 3.0.x definition files as REST APIs.</p>
     * 
     * @param request ImportHttpApiRequest
     * @return ImportHttpApiResponse
     */
    public ImportHttpApiResponse importHttpApi(ImportHttpApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.importHttpApiWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Initiates the Authorize step in the OIDC logon process based on the OIDC provider identifier. The response body contains only the requestId, code, and message fields, and does not include the business output parameter data.</p>
     * 
     * @param request InitiateOidcAuthRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return InitiateOidcAuthResponse
     */
    public InitiateOidcAuthResponse initiateOidcAuthWithOptions(InitiateOidcAuthRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.provider)) {
            query.put("provider", request.provider);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InitiateOidcAuth"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/oidc/authorize"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InitiateOidcAuthResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Initiates the Authorize step in the OIDC logon process based on the OIDC provider identifier. The response body contains only the requestId, code, and message fields, and does not include the business output parameter data.</p>
     * 
     * @param request InitiateOidcAuthRequest
     * @return InitiateOidcAuthResponse
     */
    public InitiateOidcAuthResponse initiateOidcAuth(InitiateOidcAuthRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.initiateOidcAuthWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Installs a plug-in.</p>
     * 
     * @param request InstallPluginRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return InstallPluginResponse
     */
    public InstallPluginResponse installPluginWithOptions(InstallPluginRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayIds)) {
            body.put("gatewayIds", request.gatewayIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginClassId)) {
            body.put("pluginClassId", request.pluginClassId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InstallPlugin"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugins/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InstallPluginResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Installs a plug-in.</p>
     * 
     * @param request InstallPluginRequest
     * @return InstallPluginResponse
     */
    public InstallPluginResponse installPlugin(InstallPluginRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.installPluginWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Invokes an AI agent.</p>
     * 
     * @param request InvokeAIAgentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return InvokeAIAgentResponse
     */
    public InvokeAIAgentResponse invokeAIAgentWithOptions(InvokeAIAgentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentName)) {
            body.put("agentName", request.agentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizParams)) {
            body.put("bizParams", request.bizParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.history)) {
            body.put("history", request.history);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outputLanguage)) {
            body.put("outputLanguage", request.outputLanguage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prompt)) {
            body.put("prompt", request.prompt);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InvokeAIAgent"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-agents/invoke"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InvokeAIAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Invokes an AI agent.</p>
     * 
     * @param request InvokeAIAgentRequest
     * @return InvokeAIAgentResponse
     */
    public InvokeAIAgentResponse invokeAIAgent(InvokeAIAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.invokeAIAgentWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>For each card in the list, mediaPricing provides metrics and optional tiers, while meta.usageWeights returns the configured itemized unit prices.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of AI model cards.</p>
     * 
     * @param request ListAiModelCardsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAiModelCardsResponse
     */
    public ListAiModelCardsResponse listAiModelCardsWithOptions(ListAiModelCardsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAiModelCards"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-cards"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAiModelCardsResponse());
    }

    /**
     * <b>description</b> :
     * <p>For each card in the list, mediaPricing provides metrics and optional tiers, while meta.usageWeights returns the configured itemized unit prices.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of AI model cards.</p>
     * 
     * @param request ListAiModelCardsRequest
     * @return ListAiModelCardsResponse
     */
    public ListAiModelCardsResponse listAiModelCards(ListAiModelCardsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAiModelCardsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries AI model providers.</p>
     * 
     * @param request ListAiModelProvidersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAiModelProvidersResponse
     */
    public ListAiModelProvidersResponse listAiModelProvidersWithOptions(ListAiModelProvidersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeTaskScenarioModels)) {
            query.put("includeTaskScenarioModels", request.includeTaskScenarioModels);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.provider)) {
            query.put("provider", request.provider);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAiModelProviders"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-providers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAiModelProvidersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries AI model providers.</p>
     * 
     * @param request ListAiModelProvidersRequest
     * @return ListAiModelProvidersResponse
     */
    public ListAiModelProvidersResponse listAiModelProviders(ListAiModelProvidersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAiModelProvidersWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Reads the configured itemized unit prices from the meta.usageWeights of each model card in the source. When pricingStatus is Pending, the prices are not yet synchronized. Use the version of the card when updating.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the AI models in a model source.</p>
     * 
     * @param request ListAiModelSourceModelsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAiModelSourceModelsResponse
     */
    public ListAiModelSourceModelsResponse listAiModelSourceModelsWithOptions(ListAiModelSourceModelsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelSourceId)) {
            query.put("modelSourceId", request.modelSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAiModelSourceModels"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-source-models"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAiModelSourceModelsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Reads the configured itemized unit prices from the meta.usageWeights of each model card in the source. When pricingStatus is Pending, the prices are not yet synchronized. Use the version of the card when updating.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the AI models in a model source.</p>
     * 
     * @param request ListAiModelSourceModelsRequest
     * @return ListAiModelSourceModelsResponse
     */
    public ListAiModelSourceModelsResponse listAiModelSourceModels(ListAiModelSourceModelsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAiModelSourceModelsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of independent AI model sources.</p>
     * 
     * @param request ListAiModelSourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAiModelSourcesResponse
     */
    public ListAiModelSourcesResponse listAiModelSourcesWithOptions(ListAiModelSourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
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

        if (!com.aliyun.teautil.Common.isUnset(request.provider)) {
            query.put("provider", request.provider);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAiModelSources"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-sources"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAiModelSourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of independent AI model sources.</p>
     * 
     * @param request ListAiModelSourcesRequest
     * @return ListAiModelSourcesResponse
     */
    public ListAiModelSourcesResponse listAiModelSources(ListAiModelSourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listAiModelSourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the field template list and returns the template ID, API request path, and applicable protocol for each template record.</p>
     * 
     * @param request ListApiPathFieldTemplatesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListApiPathFieldTemplatesResponse
     */
    public ListApiPathFieldTemplatesResponse listApiPathFieldTemplatesWithOptions(ListApiPathFieldTemplatesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListApiPathFieldTemplates"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api-path-fields/templates"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListApiPathFieldTemplatesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the field template list and returns the template ID, API request path, and applicable protocol for each template record.</p>
     * 
     * @param request ListApiPathFieldTemplatesRequest
     * @return ListApiPathFieldTemplatesResponse
     */
    public ListApiPathFieldTemplatesResponse listApiPathFieldTemplates(ListApiPathFieldTemplatesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listApiPathFieldTemplatesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of batch export tasks.</p>
     * 
     * @param request ListBatchExportTasksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListBatchExportTasksResponse
     */
    public ListBatchExportTasksResponse listBatchExportTasksWithOptions(ListBatchExportTasksRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statuses)) {
            query.put("statuses", request.statuses);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListBatchExportTasks"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-api-batch-export-tasks"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListBatchExportTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of batch export tasks.</p>
     * 
     * @param request ListBatchExportTasksRequest
     * @return ListBatchExportTasksResponse
     */
    public ListBatchExportTasksResponse listBatchExportTasks(ListBatchExportTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listBatchExportTasksWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of batch import tasks.</p>
     * 
     * @param request ListBatchImportTasksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListBatchImportTasksResponse
     */
    public ListBatchImportTasksResponse listBatchImportTasksWithOptions(ListBatchImportTasksRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.statuses)) {
            query.put("statuses", request.statuses);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListBatchImportTasks"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-api-batch-import-tasks"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListBatchImportTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of batch import tasks.</p>
     * 
     * @param request ListBatchImportTasksRequest
     * @return ListBatchImportTasksResponse
     */
    public ListBatchImportTasksResponse listBatchImportTasks(ListBatchImportTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listBatchImportTasksWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the HiMarket chat session list, returning the session ID, name, conversation type, and associated API products for each session. The response also returns the paging page number, paging size, and total count.</p>
     * 
     * @param request ListChatSessionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListChatSessionsResponse
     */
    public ListChatSessionsResponse listChatSessionsWithOptions(ListChatSessionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListChatSessions"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/sessions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListChatSessionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the HiMarket chat session list, returning the session ID, name, conversation type, and associated API products for each session. The response also returns the paging page number, paging size, and total count.</p>
     * 
     * @param request ListChatSessionsRequest
     * @return ListChatSessionsResponse
     */
    public ListChatSessionsResponse listChatSessions(ListChatSessionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listChatSessionsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation is deprecated. To query the list of consumer authorization rules, use QueryConsumerAuthorizationRules (GET /v1/authorization-rules) instead. Change consumerId in the original path to a query parameter with the same name, and use pageNumber and pageSize for pagination. Read the authorization rules for the current page from data.items, and read the total number of entries from data.totalSize.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of consumer authorization rules.</p>
     * 
     * @deprecated OpenAPI ListConsumerAuthorizationRules is deprecated
     * 
     * @param request ListConsumerAuthorizationRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConsumerAuthorizationRulesResponse
     */
    @Deprecated
    // Deprecated
    public ListConsumerAuthorizationRulesResponse listConsumerAuthorizationRulesWithOptions(String consumerId, ListConsumerAuthorizationRulesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.apiNameLike)) {
            query.put("apiNameLike", request.apiNameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConsumerAuthorizationRules"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + "/authorization-rules"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConsumerAuthorizationRulesResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation is deprecated. To query the list of consumer authorization rules, use QueryConsumerAuthorizationRules (GET /v1/authorization-rules) instead. Change consumerId in the original path to a query parameter with the same name, and use pageNumber and pageSize for pagination. Read the authorization rules for the current page from data.items, and read the total number of entries from data.totalSize.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of consumer authorization rules.</p>
     * 
     * @deprecated OpenAPI ListConsumerAuthorizationRules is deprecated
     * 
     * @param request ListConsumerAuthorizationRulesRequest
     * @return ListConsumerAuthorizationRulesResponse
     */
    @Deprecated
    // Deprecated
    public ListConsumerAuthorizationRulesResponse listConsumerAuthorizationRules(String consumerId, ListConsumerAuthorizationRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listConsumerAuthorizationRulesWithOptions(consumerId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the summary list of consumers in the console.</p>
     * 
     * @param request ListConsumerConsoleSummariesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConsumerConsoleSummariesResponse
     */
    public ListConsumerConsoleSummariesResponse listConsumerConsoleSummariesWithOptions(ListConsumerConsoleSummariesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            query.put("filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConsumerConsoleSummaries"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-access/console-summaries"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConsumerConsoleSummariesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the summary list of consumers in the console.</p>
     * 
     * @param request ListConsumerConsoleSummariesRequest
     * @return ListConsumerConsoleSummariesResponse
     */
    public ListConsumerConsoleSummariesResponse listConsumerConsoleSummaries(ListConsumerConsoleSummariesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listConsumerConsoleSummariesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the members of a consumer group.</p>
     * 
     * @param request ListConsumerGroupConsumersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConsumerGroupConsumersResponse
     */
    public ListConsumerGroupConsumersResponse listConsumerGroupConsumersWithOptions(String consumerGroupId, ListConsumerGroupConsumersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConsumerGroupConsumers"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerGroupId) + "/consumers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConsumerGroupConsumersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the members of a consumer group.</p>
     * 
     * @param request ListConsumerGroupConsumersRequest
     * @return ListConsumerGroupConsumersResponse
     */
    public ListConsumerGroupConsumersResponse listConsumerGroupConsumers(String consumerGroupId, ListConsumerGroupConsumersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listConsumerGroupConsumersWithOptions(consumerGroupId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the quota rules directly bound to a specified consumer group without expanding the rules bound to individual consumers within the group. Returns an empty list if no direct binding exists.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the quota throttling rules for a consumer group.</p>
     * 
     * @param request ListConsumerGroupQuotaRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConsumerGroupQuotaRulesResponse
     */
    public ListConsumerGroupQuotaRulesResponse listConsumerGroupQuotaRulesWithOptions(String consumerGroupId, ListConsumerGroupQuotaRulesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleStatus)) {
            query.put("ruleStatus", request.ruleStatus);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConsumerGroupQuotaRules"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerGroupId) + "/quota-rules"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConsumerGroupQuotaRulesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the quota rules directly bound to a specified consumer group without expanding the rules bound to individual consumers within the group. Returns an empty list if no direct binding exists.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the quota throttling rules for a consumer group.</p>
     * 
     * @param request ListConsumerGroupQuotaRulesRequest
     * @return ListConsumerGroupQuotaRulesResponse
     */
    public ListConsumerGroupQuotaRulesResponse listConsumerGroupQuotaRules(String consumerGroupId, ListConsumerGroupQuotaRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listConsumerGroupQuotaRulesWithOptions(consumerGroupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries consumer groups.</p>
     * 
     * @param request ListConsumerGroupsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConsumerGroupsResponse
     */
    public ListConsumerGroupsResponse listConsumerGroupsWithOptions(ListConsumerGroupsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConsumerGroups"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-groups"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConsumerGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries consumer groups.</p>
     * 
     * @param request ListConsumerGroupsRequest
     * @return ListConsumerGroupsResponse
     */
    public ListConsumerGroupsResponse listConsumerGroups(ListConsumerGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listConsumerGroupsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of consumer model card entitlements.</p>
     * 
     * @param request ListConsumerModelCardGrantsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConsumerModelCardGrantsResponse
     */
    public ListConsumerModelCardGrantsResponse listConsumerModelCardGrantsWithOptions(String httpApiId, ListConsumerModelCardGrantsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.modelCardId)) {
            query.put("modelCardId", request.modelCardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.principalId)) {
            query.put("principalId", request.principalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.principalType)) {
            query.put("principalType", request.principalType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConsumerModelCardGrants"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/model-card-grants"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConsumerModelCardGrantsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of consumer model card entitlements.</p>
     * 
     * @param request ListConsumerModelCardGrantsRequest
     * @return ListConsumerModelCardGrantsResponse
     */
    public ListConsumerModelCardGrantsResponse listConsumerModelCardGrants(String httpApiId, ListConsumerModelCardGrantsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listConsumerModelCardGrantsWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the configured quota rules for a consumer.</p>
     * 
     * @param request ListConsumerQuotaRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConsumerQuotaRulesResponse
     */
    public ListConsumerQuotaRulesResponse listConsumerQuotaRulesWithOptions(String consumerId, ListConsumerQuotaRulesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleStatus)) {
            query.put("ruleStatus", request.ruleStatus);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConsumerQuotaRules"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + "/quota-rules"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConsumerQuotaRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the configured quota rules for a consumer.</p>
     * 
     * @param request ListConsumerQuotaRulesRequest
     * @return ListConsumerQuotaRulesResponse
     */
    public ListConsumerQuotaRulesResponse listConsumerQuotaRules(String consumerId, ListConsumerQuotaRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listConsumerQuotaRulesWithOptions(consumerId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of consumers.</p>
     * 
     * @param request ListConsumersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListConsumersResponse
     */
    public ListConsumersResponse listConsumersWithOptions(ListConsumersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.descriptionLike)) {
            query.put("descriptionLike", request.descriptionLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireStatus)) {
            query.put("expireStatus", request.expireStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeExpirationSummary)) {
            query.put("includeExpirationSummary", request.includeExpirationSummary);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListConsumers"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListConsumersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of consumers.</p>
     * 
     * @param request ListConsumersRequest
     * @return ListConsumersResponse
     */
    public ListConsumersResponse listConsumers(ListConsumersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listConsumersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the HiMarket developer list with paging. You can filter developers by portal ID, username, and developer status. The response includes the developer ID, portal ID, username, and status.</p>
     * 
     * @param request ListDevelopersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDevelopersResponse
     */
    public ListDevelopersResponse listDevelopersWithOptions(ListDevelopersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.portalId)) {
            query.put("portalId", request.portalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            query.put("username", request.username);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDevelopers"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/developers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDevelopersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the HiMarket developer list with paging. You can filter developers by portal ID, username, and developer status. The response includes the developer ID, portal ID, username, and status.</p>
     * 
     * @param request ListDevelopersRequest
     * @return ListDevelopersResponse
     */
    public ListDevelopersResponse listDevelopers(ListDevelopersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDevelopersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of domain names.</p>
     * 
     * @param request ListDomainsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDomainsResponse
     */
    public ListDomainsResponse listDomainsWithOptions(ListDomainsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.domainScope)) {
            query.put("domainScope", request.domainScope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDomains"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/domains"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDomainsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of domain names.</p>
     * 
     * @param request ListDomainsRequest
     * @return ListDomainsResponse
     */
    public ListDomainsResponse listDomains(ListDomainsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDomainsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of environments.</p>
     * 
     * @deprecated OpenAPI ListEnvironments is deprecated
     * 
     * @param request ListEnvironmentsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListEnvironmentsResponse
     */
    @Deprecated
    // Deprecated
    public ListEnvironmentsResponse listEnvironmentsWithOptions(ListEnvironmentsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliasLike)) {
            query.put("aliasLike", request.aliasLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayNameLike)) {
            query.put("gatewayNameLike", request.gatewayNameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListEnvironments"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/environments"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListEnvironmentsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of environments.</p>
     * 
     * @deprecated OpenAPI ListEnvironments is deprecated
     * 
     * @param request ListEnvironmentsRequest
     * @return ListEnvironmentsResponse
     */
    @Deprecated
    // Deprecated
    public ListEnvironmentsResponse listEnvironments(ListEnvironmentsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listEnvironmentsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the external service information of a gateway.</p>
     * 
     * @param request ListExternalServicesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListExternalServicesResponse
     */
    public ListExternalServicesResponse listExternalServicesWithOptions(String gatewayId, ListExternalServicesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.importableOnly)) {
            query.put("importableOnly", request.importableOnly);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.limit)) {
            query.put("limit", request.limit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paiWorkspaceId)) {
            query.put("paiWorkspaceId", request.paiWorkspaceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceType)) {
            query.put("sourceType", request.sourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListExternalServices"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/external-services"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListExternalServicesResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the external service information of a gateway.</p>
     * 
     * @param request ListExternalServicesRequest
     * @return ListExternalServicesResponse
     */
    public ListExternalServicesResponse listExternalServices(String gatewayId, ListExternalServicesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listExternalServicesWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of security groups that can be authorized for a gateway.</p>
     * 
     * @param request ListGatewayAuthorizableSecurityGroupsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGatewayAuthorizableSecurityGroupsResponse
     */
    public ListGatewayAuthorizableSecurityGroupsResponse listGatewayAuthorizableSecurityGroupsWithOptions(String gatewayId, ListGatewayAuthorizableSecurityGroupsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.csClusterId)) {
            query.put("csClusterId", request.csClusterId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGatewayAuthorizableSecurityGroups"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/authorizable-security-groups"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGatewayAuthorizableSecurityGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of security groups that can be authorized for a gateway.</p>
     * 
     * @param request ListGatewayAuthorizableSecurityGroupsRequest
     * @return ListGatewayAuthorizableSecurityGroupsResponse
     */
    public ListGatewayAuthorizableSecurityGroupsResponse listGatewayAuthorizableSecurityGroups(String gatewayId, ListGatewayAuthorizableSecurityGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGatewayAuthorizableSecurityGroupsWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the authorized security group rules for a gateway.</p>
     * 
     * @param request ListGatewayAuthorizedSecurityGroupRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGatewayAuthorizedSecurityGroupRulesResponse
     */
    public ListGatewayAuthorizedSecurityGroupRulesResponse listGatewayAuthorizedSecurityGroupRulesWithOptions(String gatewayId, ListGatewayAuthorizedSecurityGroupRulesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGatewayAuthorizedSecurityGroupRules"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/authorized-security-groups-rules"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGatewayAuthorizedSecurityGroupRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the authorized security group rules for a gateway.</p>
     * 
     * @param request ListGatewayAuthorizedSecurityGroupRulesRequest
     * @return ListGatewayAuthorizedSecurityGroupRulesResponse
     */
    public ListGatewayAuthorizedSecurityGroupRulesResponse listGatewayAuthorizedSecurityGroupRules(String gatewayId, ListGatewayAuthorizedSecurityGroupRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGatewayAuthorizedSecurityGroupRulesWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists gateway error access logs.</p>
     * 
     * @param request ListGatewayErrorAccessLogsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGatewayErrorAccessLogsResponse
     */
    public ListGatewayErrorAccessLogsResponse listGatewayErrorAccessLogsWithOptions(String gatewayId, ListGatewayErrorAccessLogsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authority)) {
            query.put("authority", request.authority);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayRequestId)) {
            query.put("gatewayRequestId", request.gatewayRequestId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.path)) {
            query.put("path", request.path);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.responseCode)) {
            query.put("responseCode", request.responseCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routeName)) {
            query.put("routeName", request.routeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGatewayErrorAccessLogs"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/error-access-logs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGatewayErrorAccessLogsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists gateway error access logs.</p>
     * 
     * @param request ListGatewayErrorAccessLogsRequest
     * @return ListGatewayErrorAccessLogsResponse
     */
    public ListGatewayErrorAccessLogsResponse listGatewayErrorAccessLogs(String gatewayId, ListGatewayErrorAccessLogsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGatewayErrorAccessLogsWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the attribute parameter settings of a specified gateway and returns the configuration information of each parameter, such as the name, type, current value, and value range.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the attribute parameter settings of a gateway.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGatewayFeaturesResponse
     */
    public ListGatewayFeaturesResponse listGatewayFeaturesWithOptions(String gatewayId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGatewayFeatures"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/gateway-features"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGatewayFeaturesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the attribute parameter settings of a specified gateway and returns the configuration information of each parameter, such as the name, type, current value, and value range.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the attribute parameter settings of a gateway.</p>
     * @return ListGatewayFeaturesResponse
     */
    public ListGatewayFeaturesResponse listGatewayFeatures(String gatewayId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGatewayFeaturesWithOptions(gatewayId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of gateway load balancers.</p>
     * 
     * @param request ListGatewayLoadBalancersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGatewayLoadBalancersResponse
     */
    public ListGatewayLoadBalancersResponse listGatewayLoadBalancersWithOptions(String gatewayId, ListGatewayLoadBalancersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.all)) {
            query.put("all", request.all);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.loadBalancerId)) {
            query.put("loadBalancerId", request.loadBalancerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.network)) {
            query.put("network", request.network);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.related)) {
            query.put("related", request.related);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("vpcId", request.vpcId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGatewayLoadBalancers"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/list-load-balancers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGatewayLoadBalancersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of gateway load balancers.</p>
     * 
     * @param request ListGatewayLoadBalancersRequest
     * @return ListGatewayLoadBalancersResponse
     */
    public ListGatewayLoadBalancersResponse listGatewayLoadBalancers(String gatewayId, ListGatewayLoadBalancersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGatewayLoadBalancersWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Paginates results in descending order of operation time and record ID. The current add-on package retains all original operations when the cycle is reset. Original package records are not returned after a natural cycle transition or rebinding. An empty page is returned if no package currently exists.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries all operation records of the current add-on package under a gateway quota rule.</p>
     * 
     * @param request ListGatewayQuotaRuleSubjectPackageOperationsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGatewayQuotaRuleSubjectPackageOperationsResponse
     */
    public ListGatewayQuotaRuleSubjectPackageOperationsResponse listGatewayQuotaRuleSubjectPackageOperationsWithOptions(String gatewayId, String ruleId, String subjectId, ListGatewayQuotaRuleSubjectPackageOperationsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGatewayQuotaRuleSubjectPackageOperations"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(ruleId) + "/subjects/" + com.aliyun.openapiutil.Client.getEncodeParam(subjectId) + "/package-operations"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGatewayQuotaRuleSubjectPackageOperationsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Paginates results in descending order of operation time and record ID. The current add-on package retains all original operations when the cycle is reset. Original package records are not returned after a natural cycle transition or rebinding. An empty page is returned if no package currently exists.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries all operation records of the current add-on package under a gateway quota rule.</p>
     * 
     * @param request ListGatewayQuotaRuleSubjectPackageOperationsRequest
     * @return ListGatewayQuotaRuleSubjectPackageOperationsResponse
     */
    public ListGatewayQuotaRuleSubjectPackageOperationsResponse listGatewayQuotaRuleSubjectPackageOperations(String gatewayId, String ruleId, String subjectId, ListGatewayQuotaRuleSubjectPackageOperationsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGatewayQuotaRuleSubjectPackageOperationsWithOptions(gatewayId, ruleId, subjectId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the FinOps quota rules associated with a gateway.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the FinOps quota rules associated with a gateway.</p>
     * 
     * @param request ListGatewayQuotaRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGatewayQuotaRulesResponse
     */
    public ListGatewayQuotaRulesResponse listGatewayQuotaRulesWithOptions(String gatewayId, ListGatewayQuotaRulesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleStatus)) {
            query.put("ruleStatus", request.ruleStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subjectNameLike)) {
            query.put("subjectNameLike", request.subjectNameLike);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGatewayQuotaRules"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGatewayQuotaRulesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the FinOps quota rules associated with a gateway.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the FinOps quota rules associated with a gateway.</p>
     * 
     * @param request ListGatewayQuotaRulesRequest
     * @return ListGatewayQuotaRulesResponse
     */
    public ListGatewayQuotaRulesResponse listGatewayQuotaRules(String gatewayId, ListGatewayQuotaRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGatewayQuotaRulesWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves historical events delivered by the current user\&quot;s dedicated Professional AI gateway to the user\&quot;s Simple Log Service (SLS). Standard user log delivery and corresponding indexes must be enabled. The query time range is a left-closed and right-open interval that spans no more than 31 days and cannot include future time. Uses maxResults and nextToken for cursor-based pagination. The results do not represent an online connection directory, and missing logs do not indicate that no calls occurred.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries historical WebSocket events delivered by a dedicated Professional AI gateway to the current user\&quot;s Simple Log Service (SLS). Supports a time range of up to 31 days, conditional filtering, and cursor-based pagination. The results do not represent the online connection status.</p>
     * 
     * @param request ListGatewayWebsocketEventsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGatewayWebsocketEventsResponse
     */
    public ListGatewayWebsocketEventsResponse listGatewayWebsocketEventsWithOptions(String gatewayId, ListGatewayWebsocketEventsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.connectionId)) {
            query.put("connectionId", request.connectionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("endTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.model)) {
            query.put("model", request.model);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.provider)) {
            query.put("provider", request.provider);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            query.put("source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("startTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.turnId)) {
            query.put("turnId", request.turnId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGatewayWebsocketEvents"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/websocket-observability/events"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGatewayWebsocketEventsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves historical events delivered by the current user\&quot;s dedicated Professional AI gateway to the user\&quot;s Simple Log Service (SLS). Standard user log delivery and corresponding indexes must be enabled. The query time range is a left-closed and right-open interval that spans no more than 31 days and cannot include future time. Uses maxResults and nextToken for cursor-based pagination. The results do not represent an online connection directory, and missing logs do not indicate that no calls occurred.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries historical WebSocket events delivered by a dedicated Professional AI gateway to the current user\&quot;s Simple Log Service (SLS). Supports a time range of up to 31 days, conditional filtering, and cursor-based pagination. The results do not represent the online connection status.</p>
     * 
     * @param request ListGatewayWebsocketEventsRequest
     * @return ListGatewayWebsocketEventsResponse
     */
    public ListGatewayWebsocketEventsResponse listGatewayWebsocketEvents(String gatewayId, ListGatewayWebsocketEventsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGatewayWebsocketEventsWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of gateways.</p>
     * 
     * @param tmpReq ListGatewaysRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGatewaysResponse
     */
    public ListGatewaysResponse listGatewaysWithOptions(ListGatewaysRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListGatewaysShrinkRequest request = new ListGatewaysShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("tag", request.tagShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("vpcId", request.vpcId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGateways"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGatewaysResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of gateways.</p>
     * 
     * @param request ListGatewaysRequest
     * @return ListGatewaysResponse
     */
    public ListGatewaysResponse listGateways(ListGatewaysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGatewaysWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves global policies.</p>
     * 
     * @param request ListGlobalPoliciesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListGlobalPoliciesResponse
     */
    public ListGlobalPoliciesResponse listGlobalPoliciesWithOptions(ListGlobalPoliciesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceType)) {
            query.put("attachResourceType", request.attachResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.className)) {
            query.put("className", request.className);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            query.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            query.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.globalPolicyType)) {
            query.put("globalPolicyType", request.globalPolicyType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ipAccessControlContent)) {
            query.put("ipAccessControlContent", request.ipAccessControlContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ipAccessControlProtocolLayer)) {
            query.put("ipAccessControlProtocolLayer", request.ipAccessControlProtocolLayer);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ipAccessControlResourceName)) {
            query.put("ipAccessControlResourceName", request.ipAccessControlResourceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ipAccessControlType)) {
            query.put("ipAccessControlType", request.ipAccessControlType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListGlobalPolicies"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/global-policies"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListGlobalPoliciesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves global policies.</p>
     * 
     * @param request ListGlobalPoliciesRequest
     * @return ListGlobalPoliciesResponse
     */
    public ListGlobalPoliciesResponse listGlobalPolicies(ListGlobalPoliciesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listGlobalPoliciesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query to retrieve the API product subscriptions of a specified HiMarket consumer. You can filter the subscriptions by status and use paging to navigate through the results. Each subscription record includes the subscription ID, the ID, name, and type of the subscribed API product, the consumer ID and name, and the subscription status.</p>
     * 
     * @param request ListHiMarketConsumerSubscriptionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListHiMarketConsumerSubscriptionsResponse
     */
    public ListHiMarketConsumerSubscriptionsResponse listHiMarketConsumerSubscriptionsWithOptions(String consumerId, ListHiMarketConsumerSubscriptionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListHiMarketConsumerSubscriptions"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + "/subscriptions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListHiMarketConsumerSubscriptionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query to retrieve the API product subscriptions of a specified HiMarket consumer. You can filter the subscriptions by status and use paging to navigate through the results. Each subscription record includes the subscription ID, the ID, name, and type of the subscribed API product, the consumer ID and name, and the subscription status.</p>
     * 
     * @param request ListHiMarketConsumerSubscriptionsRequest
     * @return ListHiMarketConsumerSubscriptionsResponse
     */
    public ListHiMarketConsumerSubscriptionsResponse listHiMarketConsumerSubscriptions(String consumerId, ListHiMarketConsumerSubscriptionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listHiMarketConsumerSubscriptionsWithOptions(consumerId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the HiMarket consumer list. You can filter the results by consumer name keyword, portal ID, or developer ID. For each consumer, the response returns the consumer ID, name, description, and whether the consumer is a primary consumer.</p>
     * 
     * @param request ListHiMarketConsumersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListHiMarketConsumersResponse
     */
    public ListHiMarketConsumersResponse listHiMarketConsumersWithOptions(ListHiMarketConsumersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.developerId)) {
            query.put("developerId", request.developerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.portalId)) {
            query.put("portalId", request.portalId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListHiMarketConsumers"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/consumers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListHiMarketConsumersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the HiMarket consumer list. You can filter the results by consumer name keyword, portal ID, or developer ID. For each consumer, the response returns the consumer ID, name, description, and whether the consumer is a primary consumer.</p>
     * 
     * @param request ListHiMarketConsumersRequest
     * @return ListHiMarketConsumersResponse
     */
    public ListHiMarketConsumersResponse listHiMarketConsumers(ListHiMarketConsumersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listHiMarketConsumersWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the API operations of a specified HTTP API. Supports filtering by request method, path prefix, and API operation name, and returns pagination information.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of API operations.</p>
     * 
     * @param request ListHttpApiOperationsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListHttpApiOperationsResponse
     */
    public ListHttpApiOperationsResponse listHttpApiOperationsWithOptions(String httpApiId, ListHttpApiOperationsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerAuthorizationRuleId)) {
            query.put("consumerAuthorizationRuleId", request.consumerAuthorizationRuleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuth)) {
            query.put("enableAuth", request.enableAuth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.forDeploy)) {
            query.put("forDeploy", request.forDeploy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.method)) {
            query.put("method", request.method);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pathLike)) {
            query.put("pathLike", request.pathLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withConsumerInEnvironmentId)) {
            query.put("withConsumerInEnvironmentId", request.withConsumerInEnvironmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withConsumerInfoById)) {
            query.put("withConsumerInfoById", request.withConsumerInfoById);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withPluginAttachmentByPluginId)) {
            query.put("withPluginAttachmentByPluginId", request.withPluginAttachmentByPluginId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListHttpApiOperations"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/operations"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListHttpApiOperationsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the API operations of a specified HTTP API. Supports filtering by request method, path prefix, and API operation name, and returns pagination information.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of API operations.</p>
     * 
     * @param request ListHttpApiOperationsRequest
     * @return ListHttpApiOperationsResponse
     */
    public ListHttpApiOperationsResponse listHttpApiOperations(String httpApiId, ListHttpApiOperationsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listHttpApiOperationsWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the routes of an HTTP API.</p>
     * 
     * @param request ListHttpApiRoutesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListHttpApiRoutesResponse
     */
    public ListHttpApiRoutesResponse listHttpApiRoutesWithOptions(String httpApiId, ListHttpApiRoutesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.backendServiceName)) {
            query.put("backendServiceName", request.backendServiceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumerAuthorizationRuleId)) {
            query.put("consumerAuthorizationRuleId", request.consumerAuthorizationRuleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deployStatuses)) {
            query.put("deployStatuses", request.deployStatuses);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainId)) {
            query.put("domainId", request.domainId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            query.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.forDeploy)) {
            query.put("forDeploy", request.forDeploy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pathLike)) {
            query.put("pathLike", request.pathLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withAuthPolicyInfo)) {
            query.put("withAuthPolicyInfo", request.withAuthPolicyInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withConsumerInfoById)) {
            query.put("withConsumerInfoById", request.withConsumerInfoById);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withPluginAttachmentByPluginId)) {
            query.put("withPluginAttachmentByPluginId", request.withPluginAttachmentByPluginId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListHttpApiRoutes"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/routes"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListHttpApiRoutesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the routes of an HTTP API.</p>
     * 
     * @param request ListHttpApiRoutesRequest
     * @return ListHttpApiRoutesResponse
     */
    public ListHttpApiRoutesResponse listHttpApiRoutes(String httpApiId, ListHttpApiRoutesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listHttpApiRoutesWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of HTTP APIs.</p>
     * 
     * @param request ListHttpApisRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListHttpApisResponse
     */
    public ListHttpApisResponse listHttpApisWithOptions(ListHttpApisRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.types)) {
            query.put("types", request.types);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withAPIsPublishedToEnvironment)) {
            query.put("withAPIsPublishedToEnvironment", request.withAPIsPublishedToEnvironment);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withAuthPolicyInEnvironmentId)) {
            query.put("withAuthPolicyInEnvironmentId", request.withAuthPolicyInEnvironmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withAuthPolicyList)) {
            query.put("withAuthPolicyList", request.withAuthPolicyList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withConsumerInfoById)) {
            query.put("withConsumerInfoById", request.withConsumerInfoById);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withEnvironmentInfo)) {
            query.put("withEnvironmentInfo", request.withEnvironmentInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withEnvironmentInfoById)) {
            query.put("withEnvironmentInfoById", request.withEnvironmentInfoById);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withIngressInfo)) {
            query.put("withIngressInfo", request.withIngressInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withPluginAttachmentByPluginId)) {
            query.put("withPluginAttachmentByPluginId", request.withPluginAttachmentByPluginId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withPolicyConfigs)) {
            query.put("withPolicyConfigs", request.withPolicyConfigs);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListHttpApis"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListHttpApisResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of HTTP APIs.</p>
     * 
     * @param request ListHttpApisRequest
     * @return ListHttpApisResponse
     */
    public ListHttpApisResponse listHttpApis(ListHttpApisRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listHttpApisWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves installable gateways.</p>
     * 
     * @param request ListInstallableGatewaysRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListInstallableGatewaysResponse
     */
    public ListInstallableGatewaysResponse listInstallableGatewaysWithOptions(String pluginClassId, ListInstallableGatewaysRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListInstallableGateways"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-classes/" + com.aliyun.openapiutil.Client.getEncodeParam(pluginClassId) + "/installable-gateways"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListInstallableGatewaysResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves installable gateways.</p>
     * 
     * @param request ListInstallableGatewaysRequest
     * @return ListInstallableGatewaysResponse
     */
    public ListInstallableGatewaysResponse listInstallableGateways(String pluginClassId, ListInstallableGatewaysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listInstallableGatewaysWithOptions(pluginClassId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of clusters that can be added as Kubernetes sources.</p>
     * 
     * @param request ListK8sClusterSourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListK8sClusterSourcesResponse
     */
    public ListK8sClusterSourcesResponse listK8sClusterSourcesWithOptions(String gatewayId, ListK8sClusterSourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("vpcId", request.vpcId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListK8sClusterSources"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/service-sources/k8s-clusters"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListK8sClusterSourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of clusters that can be added as Kubernetes sources.</p>
     * 
     * @param request ListK8sClusterSourcesRequest
     * @return ListK8sClusterSourcesResponse
     */
    public ListK8sClusterSourcesResponse listK8sClusterSources(String gatewayId, ListK8sClusterSourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listK8sClusterSourcesWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the logical models under a specified gateway. Supports keyword filtering and token-based pagination with maxResults and nextToken.</p>
     * 
     * @param request ListLogicalModelsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListLogicalModelsResponse
     */
    public ListLogicalModelsResponse listLogicalModelsWithOptions(ListLogicalModelsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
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
            new TeaPair("action", "ListLogicalModels"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/logical-models"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListLogicalModelsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the logical models under a specified gateway. Supports keyword filtering and token-based pagination with maxResults and nextToken.</p>
     * 
     * @param request ListLogicalModelsRequest
     * @return ListLogicalModelsResponse
     */
    public ListLogicalModelsResponse listLogicalModels(ListLogicalModelsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listLogicalModelsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of Model Context Protocol (MCP) tools in an MCP Server-type API product and returns a list of tools. Each tool contains three text fields (name, title, and description) and four map fields (inputSchema, outputSchema, annotations, and meta).</p>
     * 
     * @param request ListMcpProductToolsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMcpProductToolsResponse
     */
    public ListMcpProductToolsResponse listMcpProductToolsWithOptions(String productId, ListMcpProductToolsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMcpProductTools"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + "/tools"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMcpProductToolsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of Model Context Protocol (MCP) tools in an MCP Server-type API product and returns a list of tools. Each tool contains three text fields (name, title, and description) and four map fields (inputSchema, outputSchema, annotations, and meta).</p>
     * 
     * @param request ListMcpProductToolsRequest
     * @return ListMcpProductToolsResponse
     */
    public ListMcpProductToolsResponse listMcpProductTools(String productId, ListMcpProductToolsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMcpProductToolsWithOptions(productId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of MCP servers.</p>
     * 
     * @param request ListMcpServersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMcpServersResponse
     */
    public ListMcpServersResponse listMcpServersWithOptions(ListMcpServersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.createFromTypes)) {
            query.put("createFromTypes", request.createFromTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deployStatuses)) {
            query.put("deployStatuses", request.deployStatuses);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMcpServers"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/mcp-servers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMcpServersResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves a list of MCP servers.</p>
     * 
     * @param request ListMcpServersRequest
     * @return ListMcpServersResponse
     */
    public ListMcpServersResponse listMcpServers(ListMcpServersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMcpServersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists migration tasks.</p>
     * 
     * @param request ListMigrationTasksRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMigrationTasksResponse
     */
    public ListMigrationTasksResponse listMigrationTasksWithOptions(ListMigrationTasksRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMigrationTasks"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/migration-tasks"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMigrationTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists migration tasks.</p>
     * 
     * @param request ListMigrationTasksRequest
     * @return ListMigrationTasksResponse
     */
    public ListMigrationTasksResponse listMigrationTasks(ListMigrationTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMigrationTasksWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of model APIs.</p>
     * 
     * @param request ListModelApisRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListModelApisResponse
     */
    public ListModelApisResponse listModelApisWithOptions(ListModelApisRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeLegacy)) {
            query.put("includeLegacy", request.includeLegacy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListModelApis"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-apis"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListModelApisResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of model APIs.</p>
     * 
     * @param request ListModelApisRequest
     * @return ListModelApisResponse
     */
    public ListModelApisResponse listModelApis(ListModelApisRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listModelApisWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a list of model cards and returns the model name, provider identifier, source identifier, feature configuration, pricing information, available paths, and snapshots for each card. Supports filtering by model provider and gateway.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of model cards and returns the model name, provider identifier, and source identifier for each card, along with the features, pricing, meta, availablePaths, and snapshots structures. The only business request parameter is the provider identifier.</p>
     * 
     * @param request ListModelCardsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListModelCardsResponse
     */
    public ListModelCardsResponse listModelCardsWithOptions(ListModelCardsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.provider)) {
            query.put("provider", request.provider);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListModelCards"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-cards"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListModelCardsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a list of model cards and returns the model name, provider identifier, source identifier, feature configuration, pricing information, available paths, and snapshots for each card. Supports filtering by model provider and gateway.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of model cards and returns the model name, provider identifier, and source identifier for each card, along with the features, pricing, meta, availablePaths, and snapshots structures. The only business request parameter is the provider identifier.</p>
     * 
     * @param request ListModelCardsRequest
     * @return ListModelCardsResponse
     */
    public ListModelCardsResponse listModelCards(ListModelCardsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listModelCardsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of model groups.</p>
     * 
     * @param request ListModelGroupsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListModelGroupsResponse
     */
    public ListModelGroupsResponse listModelGroupsWithOptions(ListModelGroupsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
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
            new TeaPair("action", "ListModelGroups"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-groups"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListModelGroupsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of model groups.</p>
     * 
     * @param request ListModelGroupsRequest
     * @return ListModelGroupsResponse
     */
    public ListModelGroupsResponse listModelGroups(ListModelGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listModelGroupsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of instances that can be added as Nacos sources.</p>
     * 
     * @param request ListMseNacosSourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMseNacosSourcesResponse
     */
    public ListMseNacosSourcesResponse listMseNacosSourcesWithOptions(String gatewayId, ListMseNacosSourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMseNacosSources"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/service-sources/mse-nacos-instances"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMseNacosSourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of instances that can be added as Nacos sources.</p>
     * 
     * @param request ListMseNacosSourcesRequest
     * @return ListMseNacosSourcesResponse
     */
    public ListMseNacosSourcesResponse listMseNacosSources(String gatewayId, ListMseNacosSourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listMseNacosSourcesWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the plugin mount list.</p>
     * 
     * @param request ListPluginAttachmentsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPluginAttachmentsResponse
     */
    public ListPluginAttachmentsResponse listPluginAttachmentsWithOptions(ListPluginAttachmentsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceId)) {
            query.put("attachResourceId", request.attachResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceType)) {
            query.put("attachResourceType", request.attachResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceTypes)) {
            query.put("attachResourceTypes", request.attachResourceTypes);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            query.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginId)) {
            query.put("pluginId", request.pluginId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withParentResource)) {
            query.put("withParentResource", request.withParentResource);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPluginAttachments"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-attachments"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPluginAttachmentsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the plugin mount list.</p>
     * 
     * @param request ListPluginAttachmentsRequest
     * @return ListPluginAttachmentsResponse
     */
    public ListPluginAttachmentsResponse listPluginAttachments(ListPluginAttachmentsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPluginAttachmentsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves plugins.</p>
     * 
     * @param request ListPluginClassesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPluginClassesResponse
     */
    public ListPluginClassesResponse listPluginClassesWithOptions(ListPluginClassesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.aliasLike)) {
            query.put("aliasLike", request.aliasLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.excludeBuiltinAiProxy)) {
            query.put("excludeBuiltinAiProxy", request.excludeBuiltinAiProxy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.installed)) {
            query.put("installed", request.installed);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            query.put("source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPluginClasses"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-classes"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPluginClassesResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves plugins.</p>
     * 
     * @param request ListPluginClassesRequest
     * @return ListPluginClassesResponse
     */
    public ListPluginClassesResponse listPluginClasses(ListPluginClassesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPluginClassesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of Codeup organizations and the repositories under each organization for the current user, allowing custom plug-ins to select a hosted repository.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the repositories and organization information hosted on Yunxiao for custom plug-ins. Before calling this operation, you must enable code hosting on Yunxiao (Codeup), create an organization and a repository, and authorize APIG to access the Codeup account.</p>
     * 
     * @param request ListPluginRepositoriesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPluginRepositoriesResponse
     */
    public ListPluginRepositoriesResponse listPluginRepositoriesWithOptions(ListPluginRepositoriesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPluginRepositories"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-repositories"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPluginRepositoriesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of Codeup organizations and the repositories under each organization for the current user, allowing custom plug-ins to select a hosted repository.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the repositories and organization information hosted on Yunxiao for custom plug-ins. Before calling this operation, you must enable code hosting on Yunxiao (Codeup), create an organization and a repository, and authorize APIG to access the Codeup account.</p>
     * 
     * @param request ListPluginRepositoriesRequest
     * @return ListPluginRepositoriesResponse
     */
    public ListPluginRepositoriesResponse listPluginRepositories(ListPluginRepositoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPluginRepositoriesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of WebIDE workspaces for user plugins.</p>
     * 
     * @param request ListPluginWorkspaceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPluginWorkspaceResponse
     */
    public ListPluginWorkspaceResponse listPluginWorkspaceWithOptions(ListPluginWorkspaceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPluginWorkspace"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-workspaces"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPluginWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of WebIDE workspaces for user plugins.</p>
     * 
     * @param request ListPluginWorkspaceRequest
     * @return ListPluginWorkspaceResponse
     */
    public ListPluginWorkspaceResponse listPluginWorkspace(ListPluginWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPluginWorkspaceWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of plugins.</p>
     * 
     * @param request ListPluginsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPluginsResponse
     */
    public ListPluginsResponse listPluginsWithOptions(ListPluginsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceId)) {
            query.put("attachResourceId", request.attachResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceType)) {
            query.put("attachResourceType", request.attachResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeBuiltinAiGateway)) {
            query.put("includeBuiltinAiGateway", request.includeBuiltinAiGateway);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginClassId)) {
            query.put("pluginClassId", request.pluginClassId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginClassName)) {
            query.put("pluginClassName", request.pluginClassName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withAttachmentInfo)) {
            query.put("withAttachmentInfo", request.withAttachmentInfo);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPlugins"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugins"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPluginsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of plugins.</p>
     * 
     * @param request ListPluginsRequest
     * @return ListPluginsResponse
     */
    public ListPluginsResponse listPlugins(ListPluginsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPluginsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries a list of policies. You can filter policies by mount point, environment, gateway, and system policy. Pagination information is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of policies.</p>
     * 
     * @param request ListPoliciesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPoliciesResponse
     */
    public ListPoliciesResponse listPoliciesWithOptions(ListPoliciesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceId)) {
            query.put("attachResourceId", request.attachResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceType)) {
            query.put("attachResourceType", request.attachResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            query.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withAttachments)) {
            query.put("withAttachments", request.withAttachments);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.withSystemPolicy)) {
            query.put("withSystemPolicy", request.withSystemPolicy);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPolicies"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/policies"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPoliciesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries a list of policies. You can filter policies by mount point, environment, gateway, and system policy. Pagination information is returned.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries a list of policies.</p>
     * 
     * @param request ListPoliciesRequest
     * @return ListPoliciesResponse
     */
    public ListPoliciesResponse listPolicies(ListPoliciesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPoliciesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves policy templates.</p>
     * 
     * @param request ListPolicyClassesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPolicyClassesResponse
     */
    public ListPolicyClassesResponse listPolicyClassesWithOptions(ListPolicyClassesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceId)) {
            query.put("attachResourceId", request.attachResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceType)) {
            query.put("attachResourceType", request.attachResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.direction)) {
            query.put("direction", request.direction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPolicyClasses"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/policy-classes"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPolicyClassesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves policy templates.</p>
     * 
     * @param request ListPolicyClassesRequest
     * @return ListPolicyClassesResponse
     */
    public ListPolicyClassesResponse listPolicyClasses(ListPolicyClassesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPolicyClassesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query for the list of published API products on a specified HiMarket developer portal. Each list item returns the publication record ID, API product ID, API product name, and API product type.</p>
     * 
     * @param request ListPortalPublicationsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPortalPublicationsResponse
     */
    public ListPortalPublicationsResponse listPortalPublicationsWithOptions(String portalId, ListPortalPublicationsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productName)) {
            query.put("productName", request.productName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPortalPublications"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/portals/" + com.aliyun.openapiutil.Client.getEncodeParam(portalId) + "/publications"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPortalPublicationsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query for the list of published API products on a specified HiMarket developer portal. Each list item returns the publication record ID, API product ID, API product name, and API product type.</p>
     * 
     * @param request ListPortalPublicationsRequest
     * @return ListPortalPublicationsResponse
     */
    public ListPortalPublicationsResponse listPortalPublications(String portalId, ListPortalPublicationsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPortalPublicationsWithOptions(portalId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve the list of HiMarket developer portals under the current tenant. Each list item returns the portal ID, portal name, portal description, region ID, portal configuration, and portal domain name configuration.</p>
     * 
     * @param request ListPortalsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPortalsResponse
     */
    public ListPortalsResponse listPortalsWithOptions(ListPortalsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPortals"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/portals"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPortalsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve the list of HiMarket developer portals under the current tenant. Each list item returns the portal ID, portal name, portal description, region ID, portal configuration, and portal domain name configuration.</p>
     * 
     * @param request ListPortalsRequest
     * @return ListPortalsResponse
     */
    public ListPortalsResponse listPortals(ListPortalsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPortalsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The API supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the unmanaged security groups available for private endpoints.</p>
     * 
     * @param request ListPrivateLinkSecurityGroupsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPrivateLinkSecurityGroupsResponse
     */
    public ListPrivateLinkSecurityGroupsResponse listPrivateLinkSecurityGroupsWithOptions(ListPrivateLinkSecurityGroupsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("vpcId", request.vpcId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPrivateLinkSecurityGroups"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/private-link-security-groups"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPrivateLinkSecurityGroupsResponse());
    }

    /**
     * <b>description</b> :
     * <p>The API supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the unmanaged security groups available for private endpoints.</p>
     * 
     * @param request ListPrivateLinkSecurityGroupsRequest
     * @return ListPrivateLinkSecurityGroupsResponse
     */
    public ListPrivateLinkSecurityGroupsResponse listPrivateLinkSecurityGroups(ListPrivateLinkSecurityGroupsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPrivateLinkSecurityGroupsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the list of product categories under the current tenant. The paging request supports searching by category name keywords. Each list item returns the category ID, name, description, and icon.</p>
     * 
     * @param request ListProductCategoriesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListProductCategoriesResponse
     */
    public ListProductCategoriesResponse listProductCategoriesWithOptions(ListProductCategoriesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListProductCategories"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/product-categories"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListProductCategoriesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the list of product categories under the current tenant. The paging request supports searching by category name keywords. Each list item returns the category ID, name, description, and icon.</p>
     * 
     * @param request ListProductCategoriesRequest
     * @return ListProductCategoriesResponse
     */
    public ListProductCategoriesResponse listProductCategories(ListProductCategoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listProductCategoriesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the publication information of a specified API product, which is the list of portal records to which the product has been published. The list items include the publication record ID, portal ID, portal name, API product ID, API product name, and API product type. You can also perform a parameter query by portal name and paging parameters.</p>
     * 
     * @param request ListProductPublicationsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListProductPublicationsResponse
     */
    public ListProductPublicationsResponse listProductPublicationsWithOptions(String productId, ListProductPublicationsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.portalName)) {
            query.put("portalName", request.portalName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListProductPublications"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + "/publications"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListProductPublicationsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the publication information of a specified API product, which is the list of portal records to which the product has been published. The list items include the publication record ID, portal ID, portal name, API product ID, API product name, and API product type. You can also perform a parameter query by portal name and paging parameters.</p>
     * 
     * @param request ListProductPublicationsRequest
     * @return ListProductPublicationsResponse
     */
    public ListProductPublicationsResponse listProductPublications(String productId, ListProductPublicationsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listProductPublicationsWithOptions(productId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of subscription records for a specified API product with paging. You can filter the records by subscription status or search by consumer name keywords. Each record includes the subscription ID, API product ID and name, API product type, consumer ID and name, and subscription status.</p>
     * 
     * @param request ListProductSubscriptionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListProductSubscriptionsResponse
     */
    public ListProductSubscriptionsResponse listProductSubscriptionsWithOptions(String productId, ListProductSubscriptionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerName)) {
            query.put("consumerName", request.consumerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListProductSubscriptions"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + "/subscriptions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListProductSubscriptionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of subscription records for a specified API product with paging. You can filter the records by subscription status or search by consumer name keywords. Each record includes the subscription ID, API product ID and name, API product type, consumer ID and name, and subscription status.</p>
     * 
     * @param request ListProductSubscriptionsRequest
     * @return ListProductSubscriptionsResponse
     */
    public ListProductSubscriptionsResponse listProductSubscriptions(String productId, ListProductSubscriptionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listProductSubscriptionsWithOptions(productId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query for the list of API products under the current tenant. Request parameters can specify the product name, product type, product status, product categories, and the portal where the product is published. Each list item returns the product ID, name, description, status, type, documentation, icon, product category, automatic subscription approval status, and MCP, agent, model, and capability configurations.</p>
     * 
     * @param request ListProductsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListProductsResponse
     */
    public ListProductsResponse listProductsWithOptions(ListProductsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.categoryIds)) {
            query.put("categoryIds", request.categoryIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.portalId)) {
            query.put("portalId", request.portalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListProducts"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListProductsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query for the list of API products under the current tenant. Request parameters can specify the product name, product type, product status, product categories, and the portal where the product is published. Each list item returns the product ID, name, description, status, type, documentation, icon, product category, automatic subscription approval status, and MCP, agent, model, and capability configurations.</p>
     * 
     * @param request ListProductsRequest
     * @return ListProductsResponse
     */
    public ListProductsResponse listProducts(ListProductsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listProductsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the list of API products that can be published to a specified HiMarket developer portal. You can specify the portal ID, API product name, and paging parameters in the request. The list items return the API product ID, API product name, and API product description.</p>
     * 
     * @param request ListPublishableProductsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPublishableProductsResponse
     */
    public ListPublishableProductsResponse listPublishableProductsWithOptions(String portalId, ListPublishableProductsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPublishableProducts"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/portals/" + com.aliyun.openapiutil.Client.getEncodeParam(portalId) + "/publishable-products"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPublishableProductsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the list of API products that can be published to a specified HiMarket developer portal. You can specify the portal ID, API product name, and paging parameters in the request. The list items return the API product ID, API product name, and API product description.</p>
     * 
     * @param request ListPublishableProductsRequest
     * @return ListPublishableProductsResponse
     */
    public ListPublishableProductsResponse listPublishableProducts(String portalId, ListPublishableProductsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPublishableProductsWithOptions(portalId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the risk detection results.</p>
     * 
     * @param request ListRiskCheckResultsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListRiskCheckResultsResponse
     */
    public ListRiskCheckResultsResponse listRiskCheckResultsWithOptions(String gatewayId, ListRiskCheckResultsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("nextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListRiskCheckResults"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/risk-check/results"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListRiskCheckResultsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the risk detection results.</p>
     * 
     * @param request ListRiskCheckResultsRequest
     * @return ListRiskCheckResultsResponse
     */
    public ListRiskCheckResultsResponse listRiskCheckResults(String gatewayId, ListRiskCheckResultsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listRiskCheckResultsWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists secret references.</p>
     * 
     * @param request ListSecretReferencesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSecretReferencesResponse
     */
    public ListSecretReferencesResponse listSecretReferencesWithOptions(String secretId, ListSecretReferencesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSecretReferences"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/secrets/" + com.aliyun.openapiutil.Client.getEncodeParam(secretId) + "/references"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSecretReferencesResponse());
    }

    /**
     * <b>description</b> :
     * <p>The operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists secret references.</p>
     * 
     * @param request ListSecretReferencesRequest
     * @return ListSecretReferencesResponse
     */
    public ListSecretReferencesResponse listSecretReferences(String secretId, ListSecretReferencesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSecretReferencesWithOptions(secretId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The API operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists secrets.</p>
     * 
     * @param request ListSecretsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSecretsResponse
     */
    public ListSecretsResponse listSecretsWithOptions(ListSecretsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayType)) {
            query.put("gatewayType", request.gatewayType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nameLike)) {
            query.put("nameLike", request.nameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSecrets"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/secrets"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSecretsResponse());
    }

    /**
     * <b>description</b> :
     * <p>The API operation supports creating multiple services.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists secrets.</p>
     * 
     * @param request ListSecretsRequest
     * @return ListSecretsResponse
     */
    public ListSecretsResponse listSecrets(ListSecretsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSecretsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of services.</p>
     * 
     * @param request ListServicesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListServicesResponse
     */
    public ListServicesResponse listServicesWithOptions(ListServicesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceType)) {
            query.put("sourceType", request.sourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceTypes)) {
            query.put("sourceTypes", request.sourceTypes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListServices"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/services"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListServicesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of services.</p>
     * 
     * @param request ListServicesRequest
     * @return ListServicesResponse
     */
    public ListServicesResponse listServices(ListServicesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listServicesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of sources under a specified gateway. Supports filtering by source type and resource group, and returns pagination information and the association status of the sources.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the list of sources.</p>
     * 
     * @param request ListSourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSourcesResponse
     */
    public ListSourcesResponse listSourcesWithOptions(ListSourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceGroupId)) {
            query.put("resourceGroupId", request.resourceGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSources"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/sources"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSourcesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of sources under a specified gateway. Supports filtering by source type and resource group, and returns pagination information and the association status of the sources.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the list of sources.</p>
     * 
     * @param request ListSourcesRequest
     * @return ListSourcesResponse
     */
    public ListSourcesResponse listSources(ListSourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of certificates.</p>
     * 
     * @param request ListSslCertsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSslCertsResponse
     */
    public ListSslCertsResponse listSslCertsWithOptions(ListSslCertsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.certNameLike)) {
            query.put("certNameLike", request.certNameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainName)) {
            query.put("domainName", request.domainName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSslCerts"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ssl/certs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSslCertsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of certificates.</p>
     * 
     * @param request ListSslCertsRequest
     * @return ListSslCertsResponse
     */
    public ListSslCertsResponse listSslCerts(ListSslCertsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSslCertsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the MCP servers to be synchronized.</p>
     * 
     * @param request ListSyncMCPServerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSyncMCPServerResponse
     */
    public ListSyncMCPServerResponse listSyncMCPServerWithOptions(ListSyncMCPServerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            query.put("namespace", request.namespace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceId)) {
            query.put("sourceId", request.sourceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSyncMCPServer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/mcp-servers/sync-mcp-server/list"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSyncMCPServerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the MCP servers to be synchronized.</p>
     * 
     * @param request ListSyncMCPServerRequest
     * @return ListSyncMCPServerResponse
     */
    public ListSyncMCPServerResponse listSyncMCPServer(ListSyncMCPServerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSyncMCPServerWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of resource tags.</p>
     * 
     * @param tmpReq ListTagResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResourcesWithOptions(ListTagResourcesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListTagResourcesShrinkRequest request = new ListTagResourcesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resourceId)) {
            request.resourceIdShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resourceId, "ResourceId", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tag)) {
            request.tagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tag, "Tag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceIdShrink)) {
            query.put("ResourceId", request.resourceIdShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagShrink)) {
            query.put("Tag", request.tagShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTagResources"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/tags"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of resource tags.</p>
     * 
     * @param request ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResources(ListTagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listTagResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the zones available for a cloud-native API gateway in a specified region.</p>
     * 
     * @param request ListZonesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListZonesResponse
     */
    public ListZonesResponse listZonesWithOptions(ListZonesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayEdition)) {
            query.put("gatewayEdition", request.gatewayEdition);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListZones"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/zones"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListZonesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the zones available for a cloud-native API gateway in a specified region.</p>
     * 
     * @param request ListZonesRequest
     * @return ListZonesResponse
     */
    public ListZonesResponse listZones(ListZonesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listZonesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Logs in to a HiMarket developer account by using a developer username and password, and returns the accessToken and expiresIn fields in the data object of a successful response.</p>
     * 
     * @param request LoginDeveloperRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return LoginDeveloperResponse
     */
    public LoginDeveloperResponse loginDeveloperWithOptions(LoginDeveloperRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            body.put("password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            body.put("username", request.username);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LoginDeveloper"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/developers/login"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LoginDeveloperResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Logs in to a HiMarket developer account by using a developer username and password, and returns the accessToken and expiresIn fields in the data object of a successful response.</p>
     * 
     * @param request LoginDeveloperRequest
     * @return LoginDeveloperResponse
     */
    public LoginDeveloperResponse loginDeveloper(LoginDeveloperRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.loginDeveloperWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Logs out a developer from a HiMarket developer account. This operation does not require business request parameters. A successful response returns only the requestId, code, and message fields.</p>
     * 
     * @param request LogoutDeveloperRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return LogoutDeveloperResponse
     */
    public LogoutDeveloperResponse logoutDeveloperWithOptions(LogoutDeveloperRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LogoutDeveloper"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/developers/logout"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LogoutDeveloperResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Logs out a developer from a HiMarket developer account. This operation does not require business request parameters. A successful response returns only the requestId, code, and message fields.</p>
     * 
     * @param request LogoutDeveloperRequest
     * @return LogoutDeveloperResponse
     */
    public LogoutDeveloperResponse logoutDeveloper(LogoutDeveloperRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.logoutDeveloperWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Previews the available endpoints and invocation methods for models in a model source.</p>
     * 
     * @param request PreviewAiModelSourceModelEndpointsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PreviewAiModelSourceModelEndpointsResponse
     */
    public PreviewAiModelSourceModelEndpointsResponse previewAiModelSourceModelEndpointsWithOptions(PreviewAiModelSourceModelEndpointsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.address)) {
            body.put("address", request.address);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelCardIds)) {
            body.put("modelCardIds", request.modelCardIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelNames)) {
            body.put("modelNames", request.modelNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelSourceId)) {
            body.put("modelSourceId", request.modelSourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.provider)) {
            body.put("provider", request.provider);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceId)) {
            body.put("serviceId", request.serviceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PreviewAiModelSourceModelEndpoints"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-source-models/preview-endpoints"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PreviewAiModelSourceModelEndpointsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Previews the available endpoints and invocation methods for models in a model source.</p>
     * 
     * @param request PreviewAiModelSourceModelEndpointsRequest
     * @return PreviewAiModelSourceModelEndpointsResponse
     */
    public PreviewAiModelSourceModelEndpointsResponse previewAiModelSourceModelEndpoints(PreviewAiModelSourceModelEndpointsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.previewAiModelSourceModelEndpointsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Simulates the impact of modifying a logical model.</p>
     * 
     * @param request PreviewLogicalModelUpdateRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PreviewLogicalModelUpdateResponse
     */
    public PreviewLogicalModelUpdateResponse previewLogicalModelUpdateWithOptions(String logicalModelId, PreviewLogicalModelUpdateRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billingMode)) {
            body.put("billingMode", request.billingMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.callStrategy)) {
            body.put("callStrategy", request.callStrategy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credit)) {
            body.put("credit", request.credit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fallbackTargets)) {
            body.put("fallbackTargets", request.fallbackTargets);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.responseModel)) {
            body.put("responseModel", request.responseModel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routingPolicy)) {
            body.put("routingPolicy", request.routingPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.slots)) {
            body.put("slots", request.slots);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targets)) {
            body.put("targets", request.targets);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PreviewLogicalModelUpdate"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/logical-models/" + com.aliyun.openapiutil.Client.getEncodeParam(logicalModelId) + "/preview"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PreviewLogicalModelUpdateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Simulates the impact of modifying a logical model.</p>
     * 
     * @param request PreviewLogicalModelUpdateRequest
     * @return PreviewLogicalModelUpdateResponse
     */
    public PreviewLogicalModelUpdateResponse previewLogicalModelUpdate(String logicalModelId, PreviewLogicalModelUpdateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.previewLogicalModelUpdateWithOptions(logicalModelId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Publishes a specified API product to a specified HiMarket portal. The path parameter specifies the API product ID, and the request body specifies the target portal ID. This operation returns the publication record ID for the publication. You can query the publication record by calling ListProductPublications and unpublish the product by calling UnpublishProduct at /himarket/v1/products/{productId}/publications/{publicationId}.</p>
     * 
     * @param request PublishProductRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return PublishProductResponse
     */
    public PublishProductResponse publishProductWithOptions(String productId, PublishProductRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.portalId)) {
            body.put("portalId", request.portalId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PublishProduct"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + "/publications"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PublishProductResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Publishes a specified API product to a specified HiMarket portal. The path parameter specifies the API product ID, and the request body specifies the target portal ID. This operation returns the publication record ID for the publication. You can query the publication record by calling ListProductPublications and unpublish the product by calling UnpublishProduct at /himarket/v1/products/{productId}/publications/{publicationId}.</p>
     * 
     * @param request PublishProductRequest
     * @return PublishProductResponse
     */
    public PublishProductResponse publishProduct(String productId, PublishProductRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.publishProductWithOptions(productId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the consumer authorization rules.</p>
     * 
     * @param request QueryConsumerAuthorizationRulesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryConsumerAuthorizationRulesResponse
     */
    public QueryConsumerAuthorizationRulesResponse queryConsumerAuthorizationRulesWithOptions(QueryConsumerAuthorizationRulesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.apiNameLike)) {
            query.put("apiNameLike", request.apiNameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumerGroupId)) {
            query.put("consumerGroupId", request.consumerGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumerGroupNameLike)) {
            query.put("consumerGroupNameLike", request.consumerGroupNameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumerId)) {
            query.put("consumerId", request.consumerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumerNameLike)) {
            query.put("consumerNameLike", request.consumerNameLike);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            query.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupByApi)) {
            query.put("groupByApi", request.groupByApi);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("pageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("pageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentResourceId)) {
            query.put("parentResourceId", request.parentResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.principalType)) {
            query.put("principalType", request.principalType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("resourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceTypes)) {
            query.put("resourceTypes", request.resourceTypes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryConsumerAuthorizationRules"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/authorization-rules"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryConsumerAuthorizationRulesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the consumer authorization rules.</p>
     * 
     * @param request QueryConsumerAuthorizationRulesRequest
     * @return QueryConsumerAuthorizationRulesResponse
     */
    public QueryConsumerAuthorizationRulesResponse queryConsumerAuthorizationRules(QueryConsumerAuthorizationRulesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.queryConsumerAuthorizationRulesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Adds quota only to the currently valid credit binding. Direct recharge example: {&quot;amount&quot;:&quot;20&quot;,&quot;clientToken&quot;:&quot;recharge-uuid-001&quot;}. Example for binding and period restriction during query: {&quot;amount&quot;:&quot;20&quot;,&quot;clientToken&quot;:&quot;recharge-uuid-002&quot;,&quot;rechargeContext&quot;:&quot;opaque-window-context&quot;}. Replace the example validation values with actual query values. If no validation value is provided and the period has expired or the binding has changed upon initial acceptance, the quota is added to the valid target at the time of acceptance. If a timeout occurs, retry with the original parameters and the original clientToken. A single accepted recharge increases the quota only once.</p>
     * 
     * <b>summary</b> : 
     * <p>Recharges a supplemental package for a consumer or consumer group under a gateway quota rule.</p>
     * 
     * @param request RechargeGatewayQuotaRuleSubjectPackageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RechargeGatewayQuotaRuleSubjectPackageResponse
     */
    public RechargeGatewayQuotaRuleSubjectPackageResponse rechargeGatewayQuotaRuleSubjectPackageWithOptions(String gatewayId, String ruleId, String subjectId, RechargeGatewayQuotaRuleSubjectPackageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.amount)) {
            body.put("amount", request.amount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            body.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rechargeContext)) {
            body.put("rechargeContext", request.rechargeContext);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            body.put("remark", request.remark);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RechargeGatewayQuotaRuleSubjectPackage"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(ruleId) + "/subjects/" + com.aliyun.openapiutil.Client.getEncodeParam(subjectId) + "/package-recharges"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RechargeGatewayQuotaRuleSubjectPackageResponse());
    }

    /**
     * <b>description</b> :
     * <p>Adds quota only to the currently valid credit binding. Direct recharge example: {&quot;amount&quot;:&quot;20&quot;,&quot;clientToken&quot;:&quot;recharge-uuid-001&quot;}. Example for binding and period restriction during query: {&quot;amount&quot;:&quot;20&quot;,&quot;clientToken&quot;:&quot;recharge-uuid-002&quot;,&quot;rechargeContext&quot;:&quot;opaque-window-context&quot;}. Replace the example validation values with actual query values. If no validation value is provided and the period has expired or the binding has changed upon initial acceptance, the quota is added to the valid target at the time of acceptance. If a timeout occurs, retry with the original parameters and the original clientToken. A single accepted recharge increases the quota only once.</p>
     * 
     * <b>summary</b> : 
     * <p>Recharges a supplemental package for a consumer or consumer group under a gateway quota rule.</p>
     * 
     * @param request RechargeGatewayQuotaRuleSubjectPackageRequest
     * @return RechargeGatewayQuotaRuleSubjectPackageResponse
     */
    public RechargeGatewayQuotaRuleSubjectPackageResponse rechargeGatewayQuotaRuleSubjectPackage(String gatewayId, String ruleId, String subjectId, RechargeGatewayQuotaRuleSubjectPackageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.rechargeGatewayQuotaRuleSubjectPackageWithOptions(gatewayId, ruleId, subjectId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Refreshes the OAuth code for the plugin hosted repository.</p>
     * 
     * @param request RefreshPluginOAuthCodeRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RefreshPluginOAuthCodeResponse
     */
    public RefreshPluginOAuthCodeResponse refreshPluginOAuthCodeWithOptions(RefreshPluginOAuthCodeRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.code)) {
            body.put("code", request.code);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RefreshPluginOAuthCode"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-oauth-codes"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RefreshPluginOAuthCodeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Refreshes the OAuth code for the plugin hosted repository.</p>
     * 
     * @param request RefreshPluginOAuthCodeRequest
     * @return RefreshPluginOAuthCodeResponse
     */
    public RefreshPluginOAuthCodeResponse refreshPluginOAuthCode(RefreshPluginOAuthCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.refreshPluginOAuthCodeWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a consumer authorization rule.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveConsumerAuthorizationRuleResponse
     */
    public RemoveConsumerAuthorizationRuleResponse removeConsumerAuthorizationRuleWithOptions(String consumerAuthorizationRuleId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveConsumerAuthorizationRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/authorization-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerAuthorizationRuleId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveConsumerAuthorizationRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a consumer authorization rule.</p>
     * @return RemoveConsumerAuthorizationRuleResponse
     */
    public RemoveConsumerAuthorizationRuleResponse removeConsumerAuthorizationRule(String consumerAuthorizationRuleId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.removeConsumerAuthorizationRuleWithOptions(consumerAuthorizationRuleId, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation resets a quota throttling rule on a gateway. Note that this operation takes effect only on AI gateways of a version later than 2.1.21. The reset clears the historical usage of the consumption subjects associated with the rule.</p>
     * <blockquote>
     * <p>Recommended call logic:</p>
     * <ul>
     * <li><ol>
     * <li>Perform a dry run to check for rule conflicts.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>Set dryRun=true.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>The response returns a conflict preview that contains a conflictHash.</li>
     * </ul>
     * </li>
     * <li><ol start="2">
     * <li>Formally submit the request after confirmation.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>If no conflicts exist: Set dryRun=false and overwrite=false.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>If conflicts exist and you confirm to overwrite: Set dryRun=false, overwrite=true, and conflictHash=<the value returned in the previous step>.</li>
     * </ul>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Resets a quota throttling rule on a gateway.</p>
     * 
     * @param request ResetGatewayQuotaRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResetGatewayQuotaRuleResponse
     */
    public ResetGatewayQuotaRuleResponse resetGatewayQuotaRuleWithOptions(String gatewayId, String ruleId, ResetGatewayQuotaRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.conflictHash)) {
            body.put("conflictHash", request.conflictHash);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.overwrite)) {
            body.put("overwrite", request.overwrite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periodMultiplier)) {
            body.put("periodMultiplier", request.periodMultiplier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.periodType)) {
            body.put("periodType", request.periodType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaLimit)) {
            body.put("quotaLimit", request.quotaLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.timezone)) {
            body.put("timezone", request.timezone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.windowAlignment)) {
            body.put("windowAlignment", request.windowAlignment);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResetGatewayQuotaRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(ruleId) + "/reset"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResetGatewayQuotaRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation resets a quota throttling rule on a gateway. Note that this operation takes effect only on AI gateways of a version later than 2.1.21. The reset clears the historical usage of the consumption subjects associated with the rule.</p>
     * <blockquote>
     * <p>Recommended call logic:</p>
     * <ul>
     * <li><ol>
     * <li>Perform a dry run to check for rule conflicts.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>Set dryRun=true.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>The response returns a conflict preview that contains a conflictHash.</li>
     * </ul>
     * </li>
     * <li><ol start="2">
     * <li>Formally submit the request after confirmation.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>If no conflicts exist: Set dryRun=false and overwrite=false.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>If conflicts exist and you confirm to overwrite: Set dryRun=false, overwrite=true, and conflictHash=<the value returned in the previous step>.</li>
     * </ul>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Resets a quota throttling rule on a gateway.</p>
     * 
     * @param request ResetGatewayQuotaRuleRequest
     * @return ResetGatewayQuotaRuleResponse
     */
    public ResetGatewayQuotaRuleResponse resetGatewayQuotaRule(String gatewayId, String ruleId, ResetGatewayQuotaRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.resetGatewayQuotaRuleWithOptions(gatewayId, ruleId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Restarts a gateway.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RestartGatewayResponse
     */
    public RestartGatewayResponse restartGatewayWithOptions(String gatewayId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RestartGateway"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/restart"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RestartGatewayResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Restarts a gateway.</p>
     * @return RestartGatewayResponse
     */
    public RestartGatewayResponse restartGateway(String gatewayId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.restartGatewayWithOptions(gatewayId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retries the delivery of logical model configurations.</p>
     * 
     * @param request RetryLogicalModelDeploymentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RetryLogicalModelDeploymentResponse
     */
    public RetryLogicalModelDeploymentResponse retryLogicalModelDeploymentWithOptions(String operationId, RetryLogicalModelDeploymentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedRevision)) {
            query.put("expectedRevision", request.expectedRevision);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RetryLogicalModelDeployment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/logical-model-deployments/" + com.aliyun.openapiutil.Client.getEncodeParam(operationId) + "/retry"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RetryLogicalModelDeploymentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retries the delivery of logical model configurations.</p>
     * 
     * @param request RetryLogicalModelDeploymentRequest
     * @return RetryLogicalModelDeploymentResponse
     */
    public RetryLogicalModelDeploymentResponse retryLogicalModelDeployment(String operationId, RetryLogicalModelDeploymentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.retryLogicalModelDeploymentWithOptions(operationId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the currently active credentials for an AI service.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the currently active credentials for an AI service.</p>
     * 
     * @param request RevealServiceCredentialRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RevealServiceCredentialResponse
     */
    public RevealServiceCredentialResponse revealServiceCredentialWithOptions(String serviceId, RevealServiceCredentialRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RevealServiceCredential"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/services/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/reveal-credential"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RevealServiceCredentialResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the currently active credentials for an AI service.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the currently active credentials for an AI service.</p>
     * 
     * @param request RevealServiceCredentialRequest
     * @return RevealServiceCredentialResponse
     */
    public RevealServiceCredentialResponse revealServiceCredential(String serviceId, RevealServiceCredentialRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.revealServiceCredentialWithOptions(serviceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes model card permissions for a consumer.</p>
     * 
     * @param request RevokeConsumerModelCardGrantsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RevokeConsumerModelCardGrantsResponse
     */
    public RevokeConsumerModelCardGrantsResponse revokeConsumerModelCardGrantsWithOptions(String httpApiId, RevokeConsumerModelCardGrantsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.modelCardIds)) {
            body.put("modelCardIds", request.modelCardIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelGroupIds)) {
            body.put("modelGroupIds", request.modelGroupIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.principalId)) {
            body.put("principalId", request.principalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.principalType)) {
            body.put("principalType", request.principalType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RevokeConsumerModelCardGrants"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/model-card-grants/revoke"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RevokeConsumerModelCardGrantsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes model card permissions for a consumer.</p>
     * 
     * @param request RevokeConsumerModelCardGrantsRequest
     * @return RevokeConsumerModelCardGrantsResponse
     */
    public RevokeConsumerModelCardGrantsResponse revokeConsumerModelCardGrants(String httpApiId, RevokeConsumerModelCardGrantsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.revokeConsumerModelCardGrantsWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Runs a pipeline in a plug-in workspace.</p>
     * 
     * @param request RunPluginPipelineRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RunPluginPipelineResponse
     */
    public RunPluginPipelineResponse runPluginPipelineWithOptions(String workspaceId, RunPluginPipelineRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RunPluginPipeline"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-workspaces/" + com.aliyun.openapiutil.Client.getEncodeParam(workspaceId) + "/pipeline-run"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RunPluginPipelineResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Runs a pipeline in a plug-in workspace.</p>
     * 
     * @param request RunPluginPipelineRequest
     * @return RunPluginPipelineResponse
     */
    public RunPluginPipelineResponse runPluginPipeline(String workspaceId, RunPluginPipelineRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.runPluginPipelineWithOptions(workspaceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Subscribes to an API product for a specified HiMarket consumer. The path parameter specifies the consumer ID, and the request body specifies the ID of the API product to subscribe to. The response includes the subscription ID, API product ID and name, API product type, consumer ID and name, and subscription status of the subscription record.</p>
     * 
     * @param request SubscribeProductRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubscribeProductResponse
     */
    public SubscribeProductResponse subscribeProductWithOptions(String consumerId, SubscribeProductRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.productId)) {
            body.put("productId", request.productId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubscribeProduct"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + "/subscriptions"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubscribeProductResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Subscribes to an API product for a specified HiMarket consumer. The path parameter specifies the consumer ID, and the request body specifies the ID of the API product to subscribe to. The response includes the subscription ID, API product ID and name, API product type, consumer ID and name, and subscription status of the subscription record.</p>
     * 
     * @param request SubscribeProductRequest
     * @return SubscribeProductResponse
     */
    public SubscribeProductResponse subscribeProduct(String consumerId, SubscribeProductRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.subscribeProductWithOptions(consumerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Before you call this operation, complete the following preparations:</p>
     * <ol>
     * <li>Create a Nacos instance in Microservices Engine (MSE) and register an MCP server in the instance.</li>
     * <li>Call CreateSource to register a service source for the target gateway. Set the type parameter to MSE_NACOS and point it to the Nacos instance.</li>
     * <li>Call ListGateways to obtain the system default domain name ID (subDomainInfos[].domainId) of the gateway for the domainIds parameter.
     * After you complete the preceding steps, pass the gatewayId, domainIds, and namespace parameters to call this operation. This syncs the MCP servers in the specified namespace to the gateway.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Syncs MCP servers from an external Nacos registry to a gateway.</p>
     * 
     * @param request SyncMCPServersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SyncMCPServersResponse
     */
    public SyncMCPServersResponse syncMCPServersWithOptions(SyncMCPServersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.domainIds)) {
            body.put("domainIds", request.domainIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nacosMcpServers)) {
            body.put("nacosMcpServers", request.nacosMcpServers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namespace)) {
            body.put("namespace", request.namespace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceId)) {
            body.put("sourceId", request.sourceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SyncMCPServers"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/mcp-servers/sync-mcp-server"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SyncMCPServersResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Before you call this operation, complete the following preparations:</p>
     * <ol>
     * <li>Create a Nacos instance in Microservices Engine (MSE) and register an MCP server in the instance.</li>
     * <li>Call CreateSource to register a service source for the target gateway. Set the type parameter to MSE_NACOS and point it to the Nacos instance.</li>
     * <li>Call ListGateways to obtain the system default domain name ID (subDomainInfos[].domainId) of the gateway for the domainIds parameter.
     * After you complete the preceding steps, pass the gatewayId, domainIds, and namespace parameters to call this operation. This syncs the MCP servers in the specified namespace to the gateway.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Syncs MCP servers from an external Nacos registry to a gateway.</p>
     * 
     * @param request SyncMCPServersRequest
     * @return SyncMCPServersResponse
     */
    public SyncMCPServersResponse syncMCPServers(SyncMCPServersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.syncMCPServersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds tags to resources.</p>
     * 
     * @param request TagResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResourcesWithOptions(TagResourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            body.put("resourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            body.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            body.put("tag", request.tag);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TagResources"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/tags"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds tags to resources.</p>
     * 
     * @param request TagResourcesRequest
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResources(TagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.tagResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels the publication of an MCP server.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnDeployMcpServerResponse
     */
    public UnDeployMcpServerResponse unDeployMcpServerWithOptions(String mcpServerId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnDeployMcpServer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/mcp-servers/" + com.aliyun.openapiutil.Client.getEncodeParam(mcpServerId) + "/undeploy"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnDeployMcpServerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels the publication of an MCP server.</p>
     * @return UnDeployMcpServerResponse
     */
    public UnDeployMcpServerResponse unDeployMcpServer(String mcpServerId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.unDeployMcpServerWithOptions(mcpServerId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels the deployment of an HTTP API.</p>
     * 
     * @param request UndeployHttpApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UndeployHttpApiResponse
     */
    public UndeployHttpApiResponse undeployHttpApiWithOptions(String httpApiId, UndeployHttpApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            body.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operationId)) {
            body.put("operationId", request.operationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routeId)) {
            body.put("routeId", request.routeId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UndeployHttpApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/undeploy"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UndeployHttpApiResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Cancels the deployment of an HTTP API.</p>
     * 
     * @param request UndeployHttpApiRequest
     * @return UndeployHttpApiResponse
     */
    public UndeployHttpApiResponse undeployHttpApi(String httpApiId, UndeployHttpApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.undeployHttpApiWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Uninstalls a plugin.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UninstallPluginResponse
     */
    public UninstallPluginResponse uninstallPluginWithOptions(String pluginId, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UninstallPlugin"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugins/" + com.aliyun.openapiutil.Client.getEncodeParam(pluginId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UninstallPluginResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Uninstalls a plugin.</p>
     * @return UninstallPluginResponse
     */
    public UninstallPluginResponse uninstallPlugin(String pluginId) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.uninstallPluginWithOptions(pluginId, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Unpublishes a publication record of an API product based on the API product ID and publication record ID. Both identifiers are parameters in the /himarket/v1/products/{productId}/publications/{publicationId} path. The publication record is generated by PublishProduct and can be queried by ListProductPublications. This operation only affects the publication record and does not delete the API product itself. To delete a product, use DeleteProduct. The response returns only the requestId, code, and message.</p>
     * 
     * @param request UnpublishProductRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnpublishProductResponse
     */
    public UnpublishProductResponse unpublishProductWithOptions(String productId, String publicationId, UnpublishProductRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnpublishProduct"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + "/publications/" + com.aliyun.openapiutil.Client.getEncodeParam(publicationId) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnpublishProductResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Unpublishes a publication record of an API product based on the API product ID and publication record ID. Both identifiers are parameters in the /himarket/v1/products/{productId}/publications/{publicationId} path. The publication record is generated by PublishProduct and can be queried by ListProductPublications. This operation only affects the publication record and does not delete the API product itself. To delete a product, use DeleteProduct. The response returns only the requestId, code, and message.</p>
     * 
     * @param request UnpublishProductRequest
     * @return UnpublishProductResponse
     */
    public UnpublishProductResponse unpublishProduct(String productId, String publicationId, UnpublishProductRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.unpublishProductWithOptions(productId, publicationId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes resource tags.</p>
     * 
     * @param tmpReq UntagResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResourcesWithOptions(UntagResourcesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UntagResourcesShrinkRequest request = new UntagResourcesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resourceId)) {
            request.resourceIdShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resourceId, "ResourceId", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tagKey)) {
            request.tagKeyShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tagKey, "TagKey", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.all)) {
            query.put("All", request.all);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceIdShrink)) {
            query.put("ResourceId", request.resourceIdShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagKeyShrink)) {
            query.put("TagKey", request.tagKeyShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UntagResources"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/tags"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UntagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes resource tags.</p>
     * 
     * @param request UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResources(UntagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.untagResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation completely replaces the model card configuration. Before updating, call GetAiModelCard to retain the meta, features, and availablePaths that are still in use. Omitting meta clears the original multimodal unit prices and custom rules. When using meta.usageWeights, set the three token unit prices in credit to 0.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an AI model card.</p>
     * 
     * @param request UpdateAiModelCardRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAiModelCardResponse
     */
    public UpdateAiModelCardResponse updateAiModelCardWithOptions(String modelCardId, UpdateAiModelCardRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.availablePaths)) {
            body.put("availablePaths", request.availablePaths);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credit)) {
            body.put("credit", request.credit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.features)) {
            body.put("features", request.features);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.meta)) {
            body.put("meta", request.meta);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelName)) {
            body.put("modelName", request.modelName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelProvider)) {
            body.put("modelProvider", request.modelProvider);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAiModelCard"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-cards/" + com.aliyun.openapiutil.Client.getEncodeParam(modelCardId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAiModelCardResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation completely replaces the model card configuration. Before updating, call GetAiModelCard to retain the meta, features, and availablePaths that are still in use. Omitting meta clears the original multimodal unit prices and custom rules. When using meta.usageWeights, set the three token unit prices in credit to 0.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an AI model card.</p>
     * 
     * @param request UpdateAiModelCardRequest
     * @return UpdateAiModelCardResponse
     */
    public UpdateAiModelCardResponse updateAiModelCard(String modelCardId, UpdateAiModelCardRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAiModelCardWithOptions(modelCardId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an AI model provider.</p>
     * 
     * @param request UpdateAiModelProviderRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAiModelProviderResponse
     */
    public UpdateAiModelProviderResponse updateAiModelProviderWithOptions(String modelProviderId, UpdateAiModelProviderRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.defaultServiceId)) {
            body.put("defaultServiceId", request.defaultServiceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceIds)) {
            body.put("serviceIds", request.serviceIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAiModelProvider"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-providers/" + com.aliyun.openapiutil.Client.getEncodeParam(modelProviderId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAiModelProviderResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an AI model provider.</p>
     * 
     * @param request UpdateAiModelProviderRequest
     * @return UpdateAiModelProviderResponse
     */
    public UpdateAiModelProviderResponse updateAiModelProvider(String modelProviderId, UpdateAiModelProviderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAiModelProviderWithOptions(modelProviderId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a standalone AI model source.</p>
     * 
     * @param request UpdateAiModelSourceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAiModelSourceResponse
     */
    public UpdateAiModelSourceResponse updateAiModelSourceWithOptions(String modelSourceId, UpdateAiModelSourceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedVersion)) {
            body.put("expectedVersion", request.expectedVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceId)) {
            body.put("serviceId", request.serviceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAiModelSource"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-sources/" + com.aliyun.openapiutil.Client.getEncodeParam(modelSourceId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAiModelSourceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a standalone AI model source.</p>
     * 
     * @param request UpdateAiModelSourceRequest
     * @return UpdateAiModelSourceResponse
     */
    public UpdateAiModelSourceResponse updateAiModelSource(String modelSourceId, UpdateAiModelSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAiModelSourceWithOptions(modelSourceId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Use the version returned by GetAiModelSourceModel as expectedVersion. If meta is omitted, the original value is retained. If meta is submitted, it is replaced entirely. When adjusting prices, retain other metadata and custom rules, and confirm the synchronization status through pricingStatus.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an AI model in a source.</p>
     * 
     * @param request UpdateAiModelSourceModelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAiModelSourceModelResponse
     */
    public UpdateAiModelSourceModelResponse updateAiModelSourceModelWithOptions(String modelCardId, UpdateAiModelSourceModelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.availablePaths)) {
            body.put("availablePaths", request.availablePaths);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credit)) {
            body.put("credit", request.credit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endpointSchemaVersion)) {
            body.put("endpointSchemaVersion", request.endpointSchemaVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedEndpointBasis)) {
            body.put("expectedEndpointBasis", request.expectedEndpointBasis);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedVersion)) {
            body.put("expectedVersion", request.expectedVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.features)) {
            body.put("features", request.features);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.meta)) {
            body.put("meta", request.meta);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelName)) {
            body.put("modelName", request.modelName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAiModelSourceModel"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/ai-model-source-models/" + com.aliyun.openapiutil.Client.getEncodeParam(modelCardId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAiModelSourceModelResponse());
    }

    /**
     * <b>description</b> :
     * <p>Use the version returned by GetAiModelSourceModel as expectedVersion. If meta is omitted, the original value is retained. If meta is submitted, it is replaced entirely. When adjusting prices, retain other metadata and custom rules, and confirm the synchronization status through pricingStatus.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an AI model in a source.</p>
     * 
     * @param request UpdateAiModelSourceModelRequest
     * @return UpdateAiModelSourceModelResponse
     */
    public UpdateAiModelSourceModelResponse updateAiModelSourceModel(String modelCardId, UpdateAiModelSourceModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAiModelSourceModelWithOptions(modelCardId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the name, description, and configuration of a specified policy, and mounts the policy to specified resources.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates and mounts a policy.</p>
     * 
     * @param request UpdateAndAttachPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAndAttachPolicyResponse
     */
    public UpdateAndAttachPolicyResponse updateAndAttachPolicyWithOptions(String policyId, UpdateAndAttachPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceIds)) {
            body.put("attachResourceIds", request.attachResourceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceType)) {
            body.put("attachResourceType", request.attachResourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            body.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAndAttachPolicy"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAndAttachPolicyResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the name, description, and configuration of a specified policy, and mounts the policy to specified resources.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates and mounts a policy.</p>
     * 
     * @param request UpdateAndAttachPolicyRequest
     * @return UpdateAndAttachPolicyResponse
     */
    public UpdateAndAttachPolicyResponse updateAndAttachPolicy(String policyId, UpdateAndAttachPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAndAttachPolicyWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an authorization rule.</p>
     * 
     * @param request UpdateAuthorizationRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAuthorizationRuleResponse
     */
    public UpdateAuthorizationRuleResponse updateAuthorizationRuleWithOptions(String consumerAuthorizationRuleId, UpdateAuthorizationRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.resources)) {
            body.put("resources", request.resources);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAuthorizationRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/authorization-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerAuthorizationRuleId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAuthorizationRuleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an authorization rule.</p>
     * 
     * @param request UpdateAuthorizationRuleRequest
     * @return UpdateAuthorizationRuleResponse
     */
    public UpdateAuthorizationRuleResponse updateAuthorizationRule(String consumerAuthorizationRuleId, UpdateAuthorizationRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAuthorizationRuleWithOptions(consumerAuthorizationRuleId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds or removes API products in batches under a specified product category. The path parameter specifies the category ID, the action in the request body specifies the operation direction, and productIds specifies the list of API product IDs to process. The response returns only the requestId, code, and message, without item-level processing results.</p>
     * 
     * @param request UpdateCategoryProductsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateCategoryProductsResponse
     */
    public UpdateCategoryProductsResponse updateCategoryProductsWithOptions(String categoryId, UpdateCategoryProductsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.action)) {
            body.put("action", request.action);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productIds)) {
            body.put("productIds", request.productIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateCategoryProducts"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/product-categories/" + com.aliyun.openapiutil.Client.getEncodeParam(categoryId) + "/products"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateCategoryProductsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds or removes API products in batches under a specified product category. The path parameter specifies the category ID, the action in the request body specifies the operation direction, and productIds specifies the list of API product IDs to process. The response returns only the requestId, code, and message, without item-level processing results.</p>
     * 
     * @param request UpdateCategoryProductsRequest
     * @return UpdateCategoryProductsResponse
     */
    public UpdateCategoryProductsResponse updateCategoryProducts(String categoryId, UpdateCategoryProductsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateCategoryProductsWithOptions(categoryId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a consumer.</p>
     * 
     * @param request UpdateConsumerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateConsumerResponse
     */
    public UpdateConsumerResponse updateConsumerWithOptions(String consumerId, UpdateConsumerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.akSkIdentityConfigs)) {
            body.put("akSkIdentityConfigs", request.akSkIdentityConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apikeyIdentityConfig)) {
            body.put("apikeyIdentityConfig", request.apikeyIdentityConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clearExpireAt)) {
            body.put("clearExpireAt", request.clearExpireAt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAfterRenewal)) {
            body.put("enableAfterRenewal", request.enableAfterRenewal);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireAt)) {
            body.put("expireAt", request.expireAt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.extInfo)) {
            body.put("extInfo", request.extInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.jwtIdentityConfig)) {
            body.put("jwtIdentityConfig", request.jwtIdentityConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.renew)) {
            body.put("renew", request.renew);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateConsumer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateConsumerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a consumer.</p>
     * 
     * @param request UpdateConsumerRequest
     * @return UpdateConsumerResponse
     */
    public UpdateConsumerResponse updateConsumer(String consumerId, UpdateConsumerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateConsumerWithOptions(consumerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This API operation has been replaced by UpdateAuthorizationRule. The new API path is /v1/authorization-rules/{consumerAuthorizationRuleId}. When you call the new API operation, you only need to provide consumerAuthorizationRuleId in the path and the resources array in the request body. The consumerId parameter is no longer required.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a consumer authorization rule.</p>
     * 
     * @deprecated OpenAPI UpdateConsumerAuthorizationRule is deprecated
     * 
     * @param request UpdateConsumerAuthorizationRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateConsumerAuthorizationRuleResponse
     */
    @Deprecated
    // Deprecated
    public UpdateConsumerAuthorizationRuleResponse updateConsumerAuthorizationRuleWithOptions(String consumerId, String consumerAuthorizationRuleId, UpdateConsumerAuthorizationRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authorizationResourceInfos)) {
            body.put("authorizationResourceInfos", request.authorizationResourceInfos);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireMode)) {
            body.put("expireMode", request.expireMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireTimestamp)) {
            body.put("expireTimestamp", request.expireTimestamp);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateConsumerAuthorizationRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumers/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerId) + "/authorization-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerAuthorizationRuleId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateConsumerAuthorizationRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>This API operation has been replaced by UpdateAuthorizationRule. The new API path is /v1/authorization-rules/{consumerAuthorizationRuleId}. When you call the new API operation, you only need to provide consumerAuthorizationRuleId in the path and the resources array in the request body. The consumerId parameter is no longer required.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a consumer authorization rule.</p>
     * 
     * @deprecated OpenAPI UpdateConsumerAuthorizationRule is deprecated
     * 
     * @param request UpdateConsumerAuthorizationRuleRequest
     * @return UpdateConsumerAuthorizationRuleResponse
     */
    @Deprecated
    // Deprecated
    public UpdateConsumerAuthorizationRuleResponse updateConsumerAuthorizationRule(String consumerId, String consumerAuthorizationRuleId, UpdateConsumerAuthorizationRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateConsumerAuthorizationRuleWithOptions(consumerId, consumerAuthorizationRuleId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a consumer group.</p>
     * 
     * @param request UpdateConsumerGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateConsumerGroupResponse
     */
    public UpdateConsumerGroupResponse updateConsumerGroupWithOptions(String consumerGroupId, UpdateConsumerGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateConsumerGroup"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/consumer-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(consumerGroupId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateConsumerGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a consumer group.</p>
     * 
     * @param request UpdateConsumerGroupRequest
     * @return UpdateConsumerGroupResponse
     */
    public UpdateConsumerGroupResponse updateConsumerGroup(String consumerGroupId, UpdateConsumerGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateConsumerGroupWithOptions(consumerGroupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the status of a HiMarket developer by developer ID. The request body specifies the target status and portal ID. A successful response returns only the requestId, code, and message, and does not return the updated developer information.</p>
     * 
     * @param request UpdateDeveloperStatusRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDeveloperStatusResponse
     */
    public UpdateDeveloperStatusResponse updateDeveloperStatusWithOptions(String developerId, UpdateDeveloperStatusRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.portalId)) {
            body.put("portalId", request.portalId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDeveloperStatus"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/developers/" + com.aliyun.openapiutil.Client.getEncodeParam(developerId) + "/status"),
            new TeaPair("method", "PATCH"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDeveloperStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the status of a HiMarket developer by developer ID. The request body specifies the target status and portal ID. A successful response returns only the requestId, code, and message, and does not return the updated developer information.</p>
     * 
     * @param request UpdateDeveloperStatusRequest
     * @return UpdateDeveloperStatusResponse
     */
    public UpdateDeveloperStatusResponse updateDeveloperStatus(String developerId, UpdateDeveloperStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateDeveloperStatusWithOptions(developerId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Only sources of the <strong>container service</strong> type are allowed to update the listener Ingress configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a domain name.</p>
     * 
     * @param request UpdateDomainRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDomainResponse
     */
    public UpdateDomainResponse updateDomainWithOptions(String domainId, UpdateDomainRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.caCertIdentifier)) {
            body.put("caCertIdentifier", request.caCertIdentifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.certIdentifier)) {
            body.put("certIdentifier", request.certIdentifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientCACert)) {
            body.put("clientCACert", request.clientCACert);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainScope)) {
            body.put("domainScope", request.domainScope);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.forceHttps)) {
            body.put("forceHttps", request.forceHttps);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.http2Option)) {
            body.put("http2Option", request.http2Option);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mTLSEnabled)) {
            body.put("mTLSEnabled", request.mTLSEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocol)) {
            body.put("protocol", request.protocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tlsCipherSuitesConfig)) {
            body.put("tlsCipherSuitesConfig", request.tlsCipherSuitesConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tlsMax)) {
            body.put("tlsMax", request.tlsMax);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tlsMin)) {
            body.put("tlsMin", request.tlsMin);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDomain"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/domains/" + com.aliyun.openapiutil.Client.getEncodeParam(domainId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDomainResponse());
    }

    /**
     * <b>description</b> :
     * <p>Only sources of the <strong>container service</strong> type are allowed to update the listener Ingress configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a domain name.</p>
     * 
     * @param request UpdateDomainRequest
     * @return UpdateDomainResponse
     */
    public UpdateDomainResponse updateDomain(String domainId, UpdateDomainRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateDomainWithOptions(domainId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an environment.</p>
     * 
     * @deprecated OpenAPI UpdateEnvironment is deprecated
     * 
     * @param request UpdateEnvironmentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateEnvironmentResponse
     */
    @Deprecated
    // Deprecated
    public UpdateEnvironmentResponse updateEnvironmentWithOptions(String environmentId, UpdateEnvironmentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.alias)) {
            body.put("alias", request.alias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateEnvironment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/environments/" + com.aliyun.openapiutil.Client.getEncodeParam(environmentId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateEnvironmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an environment.</p>
     * 
     * @deprecated OpenAPI UpdateEnvironment is deprecated
     * 
     * @param request UpdateEnvironmentRequest
     * @return UpdateEnvironmentResponse
     */
    @Deprecated
    // Deprecated
    public UpdateEnvironmentResponse updateEnvironment(String environmentId, UpdateEnvironmentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateEnvironmentWithOptions(environmentId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the elastic policy of a gateway.</p>
     * 
     * @param request UpdateGatewayElasticPolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateGatewayElasticPolicyResponse
     */
    public UpdateGatewayElasticPolicyResponse updateGatewayElasticPolicyWithOptions(String gatewayId, UpdateGatewayElasticPolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.elasticPolicy)) {
            body.put("elasticPolicy", request.elasticPolicy);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateGatewayElasticPolicy"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/elastic-policy"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateGatewayElasticPolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the elastic policy of a gateway.</p>
     * 
     * @param request UpdateGatewayElasticPolicyRequest
     * @return UpdateGatewayElasticPolicyResponse
     */
    public UpdateGatewayElasticPolicyResponse updateGatewayElasticPolicy(String gatewayId, UpdateGatewayElasticPolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateGatewayElasticPolicyWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the feature parameters of a specified gateway. You can specify the feature parameter to modify by its name and set its value.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the feature parameters of a gateway.</p>
     * 
     * @param request UpdateGatewayFeatureRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateGatewayFeatureResponse
     */
    public UpdateGatewayFeatureResponse updateGatewayFeatureWithOptions(String gatewayId, String name, UpdateGatewayFeatureRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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
            new TeaPair("action", "UpdateGatewayFeature"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/gateway-features/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateGatewayFeatureResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the feature parameters of a specified gateway. You can specify the feature parameter to modify by its name and set its value.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the feature parameters of a gateway.</p>
     * 
     * @param request UpdateGatewayFeatureRequest
     * @return UpdateGatewayFeatureResponse
     */
    public UpdateGatewayFeatureResponse updateGatewayFeature(String gatewayId, String name, UpdateGatewayFeatureRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateGatewayFeatureWithOptions(gatewayId, name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a gateway load balancer.</p>
     * 
     * @param request UpdateGatewayLoadBalancerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateGatewayLoadBalancerResponse
     */
    public UpdateGatewayLoadBalancerResponse updateGatewayLoadBalancerWithOptions(String gatewayId, UpdateGatewayLoadBalancerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.loadBalancerDTO)) {
            body.put("loadBalancerDTO", request.loadBalancerDTO);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.option)) {
            body.put("option", request.option);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ports)) {
            body.put("ports", request.ports);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateGatewayLoadBalancer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/update-load-balancer"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateGatewayLoadBalancerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a gateway load balancer.</p>
     * 
     * @param request UpdateGatewayLoadBalancerRequest
     * @return UpdateGatewayLoadBalancerResponse
     */
    public UpdateGatewayLoadBalancerResponse updateGatewayLoadBalancer(String gatewayId, UpdateGatewayLoadBalancerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateGatewayLoadBalancerWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the O&amp;M time window of a gateway. This feature is supported only by specific gateway types. If the current gateway does not support modifying the O&amp;M time window, the API returns 409 Conflict.GatewayNotSupportAutoMaintenance.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the O&amp;M window of a gateway.</p>
     * 
     * @param request UpdateGatewayMaintenancePeriodRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateGatewayMaintenancePeriodResponse
     */
    public UpdateGatewayMaintenancePeriodResponse updateGatewayMaintenancePeriodWithOptions(String gatewayId, UpdateGatewayMaintenancePeriodRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maintenancePeriod)) {
            body.put("maintenancePeriod", request.maintenancePeriod);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateGatewayMaintenancePeriod"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/maintenance-period"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateGatewayMaintenancePeriodResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the O&amp;M time window of a gateway. This feature is supported only by specific gateway types. If the current gateway does not support modifying the O&amp;M time window, the API returns 409 Conflict.GatewayNotSupportAutoMaintenance.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the O&amp;M window of a gateway.</p>
     * 
     * @param request UpdateGatewayMaintenancePeriodRequest
     * @return UpdateGatewayMaintenancePeriodResponse
     */
    public UpdateGatewayMaintenancePeriodResponse updateGatewayMaintenancePeriod(String gatewayId, UpdateGatewayMaintenancePeriodRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateGatewayMaintenancePeriodWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the name of a gateway.</p>
     * 
     * @deprecated OpenAPI UpdateGatewayName is deprecated
     * 
     * @param request UpdateGatewayNameRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateGatewayNameResponse
     */
    @Deprecated
    // Deprecated
    public UpdateGatewayNameResponse updateGatewayNameWithOptions(String gatewayId, UpdateGatewayNameRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateGatewayName"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/name"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateGatewayNameResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the name of a gateway.</p>
     * 
     * @deprecated OpenAPI UpdateGatewayName is deprecated
     * 
     * @param request UpdateGatewayNameRequest
     * @return UpdateGatewayNameResponse
     */
    @Deprecated
    // Deprecated
    public UpdateGatewayNameResponse updateGatewayName(String gatewayId, UpdateGatewayNameRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateGatewayNameWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation updates a quota rule on a gateway. Note that this operation takes effect only on AI gateways of versions later than 2.1.21. The update retains the historical usage of the consumers associated with the rule.</p>
     * <blockquote>
     * <p>Recommended call logic:</p>
     * <ul>
     * <li><ol>
     * <li>Perform a dry run to check for rule conflicts.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>Set dryRun=true.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>The response returns a conflict preview containing a conflictHash.</li>
     * </ul>
     * </li>
     * <li><ol start="2">
     * <li>Formally submit the request after confirmation.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>No conflicts: Set dryRun=false and overwrite=false.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>Conflicts exist and you confirm to overwrite: Set dryRun=false, overwrite=true, and conflictHash=<the value returned in the previous step>.</li>
     * </ul>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates a quota throttling rule on a gateway.</p>
     * 
     * @param request UpdateGatewayQuotaRuleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateGatewayQuotaRuleResponse
     */
    public UpdateGatewayQuotaRuleResponse updateGatewayQuotaRuleWithOptions(String gatewayId, String ruleId, UpdateGatewayQuotaRuleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addIds)) {
            body.put("addIds", request.addIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.conflictHash)) {
            body.put("conflictHash", request.conflictHash);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumerGroupIds)) {
            body.put("consumerGroupIds", request.consumerGroupIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            body.put("dryRun", request.dryRun);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.overwrite)) {
            body.put("overwrite", request.overwrite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotaLimit)) {
            body.put("quotaLimit", request.quotaLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.removeIds)) {
            body.put("removeIds", request.removeIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ruleName)) {
            body.put("ruleName", request.ruleName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateGatewayQuotaRule"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(ruleId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateGatewayQuotaRuleResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation updates a quota rule on a gateway. Note that this operation takes effect only on AI gateways of versions later than 2.1.21. The update retains the historical usage of the consumers associated with the rule.</p>
     * <blockquote>
     * <p>Recommended call logic:</p>
     * <ul>
     * <li><ol>
     * <li>Perform a dry run to check for rule conflicts.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>Set dryRun=true.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>The response returns a conflict preview containing a conflictHash.</li>
     * </ul>
     * </li>
     * <li><ol start="2">
     * <li>Formally submit the request after confirmation.</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>No conflicts: Set dryRun=false and overwrite=false.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>Conflicts exist and you confirm to overwrite: Set dryRun=false, overwrite=true, and conflictHash=<the value returned in the previous step>.</li>
     * </ul>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Updates a quota throttling rule on a gateway.</p>
     * 
     * @param request UpdateGatewayQuotaRuleRequest
     * @return UpdateGatewayQuotaRuleResponse
     */
    public UpdateGatewayQuotaRuleResponse updateGatewayQuotaRule(String gatewayId, String ruleId, UpdateGatewayQuotaRuleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateGatewayQuotaRuleWithOptions(gatewayId, ruleId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation enables or disables a quota rule on a gateway. Note that this operation takes effect only for AI gateways of a version later than 2.1.21.</p>
     * 
     * <b>summary</b> : 
     * <p>Enables or disables a quota throttling rule for a gateway.</p>
     * 
     * @param request UpdateGatewayQuotaRuleStatusRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateGatewayQuotaRuleStatusResponse
     */
    public UpdateGatewayQuotaRuleStatusResponse updateGatewayQuotaRuleStatusWithOptions(String gatewayId, String ruleId, UpdateGatewayQuotaRuleStatusRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clearHistory)) {
            body.put("clearHistory", request.clearHistory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateGatewayQuotaRuleStatus"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/quota-rules/" + com.aliyun.openapiutil.Client.getEncodeParam(ruleId) + "/status"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateGatewayQuotaRuleStatusResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation enables or disables a quota rule on a gateway. Note that this operation takes effect only for AI gateways of a version later than 2.1.21.</p>
     * 
     * <b>summary</b> : 
     * <p>Enables or disables a quota throttling rule for a gateway.</p>
     * 
     * @param request UpdateGatewayQuotaRuleStatusRequest
     * @return UpdateGatewayQuotaRuleStatusResponse
     */
    public UpdateGatewayQuotaRuleStatusResponse updateGatewayQuotaRuleStatus(String gatewayId, String ruleId, UpdateGatewayQuotaRuleStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateGatewayQuotaRuleStatusWithOptions(gatewayId, ruleId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an HTTP API.</p>
     * 
     * @param request UpdateHttpApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateHttpApiResponse
     */
    public UpdateHttpApiResponse updateHttpApiWithOptions(String httpApiId, UpdateHttpApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dryRun)) {
            query.put("dryRun", request.dryRun);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentProtocols)) {
            body.put("agentProtocols", request.agentProtocols);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aiProtocols)) {
            body.put("aiProtocols", request.aiProtocols);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authConfig)) {
            body.put("authConfig", request.authConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.basePath)) {
            body.put("basePath", request.basePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deployConfigs)) {
            body.put("deployConfigs", request.deployConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuth)) {
            body.put("enableAuth", request.enableAuth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.firstByteTimeout)) {
            body.put("firstByteTimeout", request.firstByteTimeout);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ingressConfig)) {
            body.put("ingressConfig", request.ingressConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.onlyChangeConfig)) {
            body.put("onlyChangeConfig", request.onlyChangeConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocols)) {
            body.put("protocols", request.protocols);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.removeBasePathOnForward)) {
            body.put("removeBasePathOnForward", request.removeBasePathOnForward);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.versionConfig)) {
            body.put("versionConfig", request.versionConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateHttpApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateHttpApiResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an HTTP API.</p>
     * 
     * @param request UpdateHttpApiRequest
     * @return UpdateHttpApiResponse
     */
    public UpdateHttpApiResponse updateHttpApi(String httpApiId, UpdateHttpApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateHttpApiWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an API operation.</p>
     * 
     * @param request UpdateHttpApiOperationRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateHttpApiOperationResponse
     */
    public UpdateHttpApiOperationResponse updateHttpApiOperationWithOptions(String httpApiId, String operationId, UpdateHttpApiOperationRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.operation)) {
            body.put("operation", request.operation);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateHttpApiOperation"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/operations/" + com.aliyun.openapiutil.Client.getEncodeParam(operationId) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateHttpApiOperationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an API operation.</p>
     * 
     * @param request UpdateHttpApiOperationRequest
     * @return UpdateHttpApiOperationResponse
     */
    public UpdateHttpApiOperationResponse updateHttpApiOperation(String httpApiId, String operationId, UpdateHttpApiOperationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateHttpApiOperationWithOptions(httpApiId, operationId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the configurations of a specified HTTP API route, such as matching rules, backend services, domain names, and route-level policies.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the route of an HTTP API.</p>
     * 
     * @param request UpdateHttpApiRouteRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateHttpApiRouteResponse
     */
    public UpdateHttpApiRouteResponse updateHttpApiRouteWithOptions(String httpApiId, String routeId, UpdateHttpApiRouteRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.backendConfig)) {
            body.put("backendConfig", request.backendConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dfpConfig)) {
            body.put("dfpConfig", request.dfpConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainIds)) {
            body.put("domainIds", request.domainIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.environmentId)) {
            body.put("environmentId", request.environmentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedPolicyRevision)) {
            body.put("expectedPolicyRevision", request.expectedPolicyRevision);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            body.put("gatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.match)) {
            body.put("match", request.match);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpRouteConfig)) {
            body.put("mcpRouteConfig", request.mcpRouteConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyConfigs)) {
            body.put("policyConfigs", request.policyConfigs);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateHttpApiRoute"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/http-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + "/routes/" + com.aliyun.openapiutil.Client.getEncodeParam(routeId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateHttpApiRouteResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the configurations of a specified HTTP API route, such as matching rules, backend services, domain names, and route-level policies.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the route of an HTTP API.</p>
     * 
     * @param request UpdateHttpApiRouteRequest
     * @return UpdateHttpApiRouteResponse
     */
    public UpdateHttpApiRouteResponse updateHttpApiRoute(String httpApiId, String routeId, UpdateHttpApiRouteRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateHttpApiRouteWithOptions(httpApiId, routeId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies a logical model.</p>
     * 
     * @param request UpdateLogicalModelRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateLogicalModelResponse
     */
    public UpdateLogicalModelResponse updateLogicalModelWithOptions(String logicalModelId, UpdateLogicalModelRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.confirmationToken)) {
            query.put("confirmationToken", request.confirmationToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedRevision)) {
            query.put("expectedRevision", request.expectedRevision);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billingMode)) {
            body.put("billingMode", request.billingMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.callStrategy)) {
            body.put("callStrategy", request.callStrategy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.credit)) {
            body.put("credit", request.credit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fallbackTargets)) {
            body.put("fallbackTargets", request.fallbackTargets);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.responseModel)) {
            body.put("responseModel", request.responseModel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.routingPolicy)) {
            body.put("routingPolicy", request.routingPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.slots)) {
            body.put("slots", request.slots);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targets)) {
            body.put("targets", request.targets);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateLogicalModel"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/logical-models/" + com.aliyun.openapiutil.Client.getEncodeParam(logicalModelId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateLogicalModelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies a logical model.</p>
     * 
     * @param request UpdateLogicalModelRequest
     * @return UpdateLogicalModelResponse
     */
    public UpdateLogicalModelResponse updateLogicalModel(String logicalModelId, UpdateLogicalModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateLogicalModelWithOptions(logicalModelId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Only sources of the <strong>container service</strong> type are allowed to update the configurations of Ingress listeners.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an MCP server.</p>
     * 
     * @param request UpdateMcpServerRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMcpServerResponse
     */
    public UpdateMcpServerResponse updateMcpServerWithOptions(String mcpServerId, UpdateMcpServerRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.assembledSources)) {
            body.put("assembledSources", request.assembledSources);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.backendConfig)) {
            body.put("backendConfig", request.backendConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createFromType)) {
            body.put("createFromType", request.createFromType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainIds)) {
            body.put("domainIds", request.domainIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.exposedUriPath)) {
            body.put("exposedUriPath", request.exposedUriPath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.grayMcpServerConfigs)) {
            body.put("grayMcpServerConfigs", request.grayMcpServerConfigs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instructions)) {
            body.put("instructions", request.instructions);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.match)) {
            body.put("match", request.match);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpServerConfig)) {
            body.put("mcpServerConfig", request.mcpServerConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpStatisticsEnable)) {
            body.put("mcpStatisticsEnable", request.mcpStatisticsEnable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocol)) {
            body.put("protocol", request.protocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMcpServer"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/mcp-servers/" + com.aliyun.openapiutil.Client.getEncodeParam(mcpServerId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMcpServerResponse());
    }

    /**
     * <b>description</b> :
     * <p>Only sources of the <strong>container service</strong> type are allowed to update the configurations of Ingress listeners.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates an MCP server.</p>
     * 
     * @param request UpdateMcpServerRequest
     * @return UpdateMcpServerResponse
     */
    public UpdateMcpServerResponse updateMcpServer(String mcpServerId, UpdateMcpServerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMcpServerWithOptions(mcpServerId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a migration task.</p>
     * 
     * @param request UpdateMigrationTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMigrationTaskResponse
     */
    public UpdateMigrationTaskResponse updateMigrationTaskWithOptions(String taskId, UpdateMigrationTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clusterNamespace)) {
            body.put("clusterNamespace", request.clusterNamespace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceName)) {
            body.put("serviceName", request.serviceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.slbId)) {
            body.put("slbId", request.slbId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.switchType)) {
            body.put("switchType", request.switchType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.target)) {
            body.put("target", request.target);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.virtualServices)) {
            body.put("virtualServices", request.virtualServices);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.weight)) {
            body.put("weight", request.weight);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMigrationTask"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/migration-tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMigrationTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a migration task.</p>
     * 
     * @param request UpdateMigrationTaskRequest
     * @return UpdateMigrationTaskResponse
     */
    public UpdateMigrationTaskResponse updateMigrationTask(String taskId, UpdateMigrationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateMigrationTaskWithOptions(taskId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a specified model API, including the name, description, access prefix, domain names, inline policies, and model selection.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a model API.</p>
     * 
     * @param request UpdateModelApiRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateModelApiResponse
     */
    public UpdateModelApiResponse updateModelApiWithOptions(String httpApiId, UpdateModelApiRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.basePath)) {
            body.put("basePath", request.basePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.directSupplyFallbackEnabled)) {
            body.put("directSupplyFallbackEnabled", request.directSupplyFallbackEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domainIds)) {
            body.put("domainIds", request.domainIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableAuth)) {
            body.put("enableAuth", request.enableAuth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.firstByteTimeout)) {
            body.put("firstByteTimeout", request.firstByteTimeout);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelSelection)) {
            body.put("modelSelection", request.modelSelection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelSelectionDelta)) {
            body.put("modelSelectionDelta", request.modelSelectionDelta);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyConfigs)) {
            body.put("policyConfigs", request.policyConfigs);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateModelApi"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-apis/" + com.aliyun.openapiutil.Client.getEncodeParam(httpApiId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateModelApiResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a specified model API, including the name, description, access prefix, domain names, inline policies, and model selection.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a model API.</p>
     * 
     * @param request UpdateModelApiRequest
     * @return UpdateModelApiResponse
     */
    public UpdateModelApiResponse updateModelApi(String httpApiId, UpdateModelApiRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateModelApiWithOptions(httpApiId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the concurrency throttling rules for a model.</p>
     * 
     * @param request UpdateModelConcurrencyLimitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateModelConcurrencyLimitResponse
     */
    public UpdateModelConcurrencyLimitResponse updateModelConcurrencyLimitWithOptions(String gatewayId, String modelId, UpdateModelConcurrencyLimitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerGroups)) {
            body.put("consumerGroups", request.consumerGroups);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumers)) {
            body.put("consumers", request.consumers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedRevision)) {
            body.put("expectedRevision", request.expectedRevision);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.globalConcurrency)) {
            body.put("globalConcurrency", request.globalConcurrency);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateModelConcurrencyLimit"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/model-concurrency/" + com.aliyun.openapiutil.Client.getEncodeParam(modelId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateModelConcurrencyLimitResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the concurrency throttling rules for a model.</p>
     * 
     * @param request UpdateModelConcurrencyLimitRequest
     * @return UpdateModelConcurrencyLimitResponse
     */
    public UpdateModelConcurrencyLimitResponse updateModelConcurrencyLimit(String gatewayId, String modelId, UpdateModelConcurrencyLimitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateModelConcurrencyLimitWithOptions(gatewayId, modelId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a model group.</p>
     * 
     * @param request UpdateModelGroupRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateModelGroupResponse
     */
    public UpdateModelGroupResponse updateModelGroupWithOptions(String modelGroupId, UpdateModelGroupRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedVersion)) {
            body.put("expectedVersion", request.expectedVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelCardIds)) {
            body.put("modelCardIds", request.modelCardIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateModelGroup"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/model-groups/" + com.aliyun.openapiutil.Client.getEncodeParam(modelGroupId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateModelGroupResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a model group.</p>
     * 
     * @param request UpdateModelGroupRequest
     * @return UpdateModelGroupResponse
     */
    public UpdateModelGroupResponse updateModelGroup(String modelGroupId, UpdateModelGroupRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateModelGroupWithOptions(modelGroupId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Saves the request rate limiting rules for a specified model in a dedicated AI gateway. Performs optimistic concurrency control based on the provided revision. Set the revision to 0 for the initial configuration. Omitting the global model limit disables the global quota.</p>
     * 
     * @param request UpdateModelRequestRateLimitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateModelRequestRateLimitResponse
     */
    public UpdateModelRequestRateLimitResponse updateModelRequestRateLimitWithOptions(String gatewayId, String modelId, UpdateModelRequestRateLimitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerGroups)) {
            body.put("consumerGroups", request.consumerGroups);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumers)) {
            body.put("consumers", request.consumers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedRevision)) {
            body.put("expectedRevision", request.expectedRevision);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.globalRpm)) {
            body.put("globalRpm", request.globalRpm);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateModelRequestRateLimit"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/model-rpm/" + com.aliyun.openapiutil.Client.getEncodeParam(modelId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateModelRequestRateLimitResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Saves the request rate limiting rules for a specified model in a dedicated AI gateway. Performs optimistic concurrency control based on the provided revision. Set the revision to 0 for the initial configuration. Omitting the global model limit disables the global quota.</p>
     * 
     * @param request UpdateModelRequestRateLimitRequest
     * @return UpdateModelRequestRateLimitResponse
     */
    public UpdateModelRequestRateLimitResponse updateModelRequestRateLimit(String gatewayId, String modelId, UpdateModelRequestRateLimitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateModelRequestRateLimitWithOptions(gatewayId, modelId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the token throttling rules for a model.</p>
     * 
     * @param request UpdateModelTokenRateLimitRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateModelTokenRateLimitResponse
     */
    public UpdateModelTokenRateLimitResponse updateModelTokenRateLimitWithOptions(String gatewayId, String modelId, UpdateModelTokenRateLimitRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.consumerGroups)) {
            body.put("consumerGroups", request.consumerGroups);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.consumers)) {
            body.put("consumers", request.consumers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedRevision)) {
            body.put("expectedRevision", request.expectedRevision);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.globalTpm)) {
            body.put("globalTpm", request.globalTpm);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateModelTokenRateLimit"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/model-tpm/" + com.aliyun.openapiutil.Client.getEncodeParam(modelId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateModelTokenRateLimitResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the token throttling rules for a model.</p>
     * 
     * @param request UpdateModelTokenRateLimitRequest
     * @return UpdateModelTokenRateLimitResponse
     */
    public UpdateModelTokenRateLimitResponse updateModelTokenRateLimit(String gatewayId, String modelId, UpdateModelTokenRateLimitRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateModelTokenRateLimitWithOptions(gatewayId, modelId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Changes the network access type of a gateway.</p>
     * 
     * @param request UpdateNetworkAccessRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateNetworkAccessResponse
     */
    public UpdateNetworkAccessResponse updateNetworkAccessWithOptions(String gatewayId, UpdateNetworkAccessRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endpointSecurityGroupId)) {
            query.put("endpointSecurityGroupId", request.endpointSecurityGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedOperationId)) {
            query.put("expectedOperationId", request.expectedOperationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.networkAccessType)) {
            query.put("networkAccessType", request.networkAccessType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateNetworkAccess"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/network-type"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateNetworkAccessResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Changes the network access type of a gateway.</p>
     * 
     * @param request UpdateNetworkAccessRequest
     * @return UpdateNetworkAccessResponse
     */
    public UpdateNetworkAccessResponse updateNetworkAccess(String gatewayId, UpdateNetworkAccessRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateNetworkAccessWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a plugin mount.</p>
     * 
     * @param request UpdatePluginAttachmentRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePluginAttachmentResponse
     */
    public UpdatePluginAttachmentResponse updatePluginAttachmentWithOptions(String pluginAttachmentId, UpdatePluginAttachmentRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.attachResourceIds)) {
            body.put("attachResourceIds", request.attachResourceIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            body.put("enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginConfig)) {
            body.put("pluginConfig", request.pluginConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdatePluginAttachment"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/plugin-attachments/" + com.aliyun.openapiutil.Client.getEncodeParam(pluginAttachmentId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePluginAttachmentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a plugin mount.</p>
     * 
     * @param request UpdatePluginAttachmentRequest
     * @return UpdatePluginAttachmentResponse
     */
    public UpdatePluginAttachmentResponse updatePluginAttachment(String pluginAttachmentId, UpdatePluginAttachmentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updatePluginAttachmentWithOptions(pluginAttachmentId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a policy.</p>
     * 
     * @param request UpdatePolicyRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePolicyResponse
     */
    public UpdatePolicyResponse updatePolicyWithOptions(String policyId, UpdatePolicyRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdatePolicy"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v2/policies/" + com.aliyun.openapiutil.Client.getEncodeParam(policyId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePolicyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a policy.</p>
     * 
     * @param request UpdatePolicyRequest
     * @return UpdatePolicyResponse
     */
    public UpdatePolicyResponse updatePolicy(String policyId, UpdatePolicyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updatePolicyWithOptions(policyId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the name, description, and portal configurations of a HiMarket developer portal by portal ID. The request body is in JSON format. A successful response returns the ID of the updated portal.</p>
     * 
     * @param request UpdatePortalRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdatePortalResponse
     */
    public UpdatePortalResponse updatePortalWithOptions(String portalId, UpdatePortalRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.portalSettingConfig)) {
            body.put("portalSettingConfig", request.portalSettingConfig);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdatePortal"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/portals/" + com.aliyun.openapiutil.Client.getEncodeParam(portalId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdatePortalResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the name, description, and portal configurations of a HiMarket developer portal by portal ID. The request body is in JSON format. A successful response returns the ID of the updated portal.</p>
     * 
     * @param request UpdatePortalRequest
     * @return UpdatePortalResponse
     */
    public UpdatePortalResponse updatePortal(String portalId, UpdatePortalRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updatePortalWithOptions(portalId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the name, description, type, documentation, icon, automatic subscription approval, product category, and product capabilities of an API product by API product ID. The request body is in JSON format. A successful response returns only the requestId, code, and message, and does not return the updated product information.</p>
     * 
     * @param request UpdateProductRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateProductResponse
     */
    public UpdateProductResponse updateProductWithOptions(String productId, UpdateProductRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("clientToken", request.clientToken);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoApprove)) {
            body.put("autoApprove", request.autoApprove);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.categories)) {
            body.put("categories", request.categories);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.document)) {
            body.put("document", request.document);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.feature)) {
            body.put("feature", request.feature);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.icon)) {
            body.put("icon", request.icon);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProduct"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/products/" + com.aliyun.openapiutil.Client.getEncodeParam(productId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateProductResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the name, description, type, documentation, icon, automatic subscription approval, product category, and product capabilities of an API product by API product ID. The request body is in JSON format. A successful response returns only the requestId, code, and message, and does not return the updated product information.</p>
     * 
     * @param request UpdateProductRequest
     * @return UpdateProductResponse
     */
    public UpdateProductResponse updateProduct(String productId, UpdateProductRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateProductWithOptions(productId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the name, description, and icon of a product category by its ID. The request body is in JSON format, and the response returns only the request ID, response status code, and response message.</p>
     * 
     * @param request UpdateProductCategoryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateProductCategoryResponse
     */
    public UpdateProductCategoryResponse updateProductCategoryWithOptions(String categoryId, UpdateProductCategoryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.icon)) {
            body.put("icon", request.icon);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateProductCategory"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/himarket/v1/product-categories/" + com.aliyun.openapiutil.Client.getEncodeParam(categoryId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateProductCategoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the name, description, and icon of a product category by its ID. The request body is in JSON format, and the response returns only the request ID, response status code, and response message.</p>
     * 
     * @param request UpdateProductCategoryRequest
     * @return UpdateProductCategoryResponse
     */
    public UpdateProductCategoryResponse updateProductCategory(String categoryId, UpdateProductCategoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateProductCategoryWithOptions(categoryId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the notification configuration for risk items.</p>
     * 
     * @param request UpdateRiskNotificationRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateRiskNotificationResponse
     */
    public UpdateRiskNotificationResponse updateRiskNotificationWithOptions(String gatewayId, UpdateRiskNotificationRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.isMute)) {
            body.put("isMute", request.isMute);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.riskCode)) {
            body.put("riskCode", request.riskCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateRiskNotification"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/risk-check/notifications"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateRiskNotificationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the notification configuration for risk items.</p>
     * 
     * @param request UpdateRiskNotificationRequest
     * @return UpdateRiskNotificationResponse
     */
    public UpdateRiskNotificationResponse updateRiskNotification(String gatewayId, UpdateRiskNotificationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateRiskNotificationWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates a secret. Only sources of the <strong>Container Service</strong> type are allowed to update Ingress listener configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a secret.</p>
     * 
     * @param request UpdateSecretRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSecretResponse
     */
    public UpdateSecretResponse updateSecretWithOptions(String secretId, UpdateSecretRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.secretData)) {
            body.put("secretData", request.secretData);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSecret"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/secrets/" + com.aliyun.openapiutil.Client.getEncodeParam(secretId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSecretResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates a secret. Only sources of the <strong>Container Service</strong> type are allowed to update Ingress listener configurations.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a secret.</p>
     * 
     * @param request UpdateSecretRequest
     * @return UpdateSecretResponse
     */
    public UpdateSecretResponse updateSecret(String secretId, UpdateSecretRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateSecretWithOptions(secretId, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a specified service. Supports updating the service protocol, ports, health check configuration, AI service configuration, and upstream addresses.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a service. Supports updating the health check configuration, DNS domain names, and static address configurations of the service.</p>
     * 
     * @param request UpdateServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateServiceResponse
     */
    public UpdateServiceResponse updateServiceWithOptions(String serviceId, UpdateServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addresses)) {
            body.put("addresses", request.addresses);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentServiceConfig)) {
            body.put("agentServiceConfig", request.agentServiceConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.aiServiceConfig)) {
            body.put("aiServiceConfig", request.aiServiceConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apiKeyIndexToRemove)) {
            body.put("apiKeyIndexToRemove", request.apiKeyIndexToRemove);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apiKeyReferencesToAdd)) {
            body.put("apiKeyReferencesToAdd", request.apiKeyReferencesToAdd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.apiKeysToAdd)) {
            body.put("apiKeysToAdd", request.apiKeysToAdd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dnsServers)) {
            body.put("dnsServers", request.dnsServers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expectedConfigRevision)) {
            body.put("expectedConfigRevision", request.expectedConfigRevision);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.healthCheckConfig)) {
            body.put("healthCheckConfig", request.healthCheckConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.healthyPanicThreshold)) {
            body.put("healthyPanicThreshold", request.healthyPanicThreshold);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.modelProviderId)) {
            body.put("modelProviderId", request.modelProviderId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outlierDetectionConfig)) {
            body.put("outlierDetectionConfig", request.outlierDetectionConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ports)) {
            body.put("ports", request.ports);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protocol)) {
            body.put("protocol", request.protocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useSocks5Proxy)) {
            body.put("useSocks5Proxy", request.useSocks5Proxy);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateService"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/services/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateServiceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a specified service. Supports updating the service protocol, ports, health check configuration, AI service configuration, and upstream addresses.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates a service. Supports updating the health check configuration, DNS domain names, and static address configurations of the service.</p>
     * 
     * @param request UpdateServiceRequest
     * @return UpdateServiceResponse
     */
    public UpdateServiceResponse updateService(String serviceId, UpdateServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateServiceWithOptions(serviceId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a service version.</p>
     * 
     * @param request UpdateServiceVersionRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateServiceVersionResponse
     */
    public UpdateServiceVersionResponse updateServiceVersionWithOptions(String serviceId, String name, UpdateServiceVersionRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.labels)) {
            body.put("labels", request.labels);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateServiceVersion"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/services/" + com.aliyun.openapiutil.Client.getEncodeParam(serviceId) + "/versions/" + com.aliyun.openapiutil.Client.getEncodeParam(name) + ""),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateServiceVersionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a service version.</p>
     * 
     * @param request UpdateServiceVersionRequest
     * @return UpdateServiceVersionResponse
     */
    public UpdateServiceVersionResponse updateServiceVersion(String serviceId, String name, UpdateServiceVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateServiceVersionWithOptions(serviceId, name, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades the gateway version.</p>
     * 
     * @param request UpgradeGatewayRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpgradeGatewayResponse
     */
    public UpgradeGatewayResponse upgradeGatewayWithOptions(String gatewayId, UpgradeGatewayRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpgradeGateway"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/gateways/" + com.aliyun.openapiutil.Client.getEncodeParam(gatewayId) + "/upgrade"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpgradeGatewayResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Upgrades the gateway version.</p>
     * 
     * @param request UpgradeGatewayRequest
     * @return UpgradeGatewayResponse
     */
    public UpgradeGatewayResponse upgradeGateway(String gatewayId, UpgradeGatewayRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.upgradeGatewayWithOptions(gatewayId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Validates a migration task.</p>
     * 
     * @param request VerifyMigrationTaskRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return VerifyMigrationTaskResponse
     */
    public VerifyMigrationTaskResponse verifyMigrationTaskWithOptions(String taskId, VerifyMigrationTaskRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VerifyMigrationTask"),
            new TeaPair("version", "2024-03-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/migration-tasks/" + com.aliyun.openapiutil.Client.getEncodeParam(taskId) + "/verify"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VerifyMigrationTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Validates a migration task.</p>
     * 
     * @param request VerifyMigrationTaskRequest
     * @return VerifyMigrationTaskResponse
     */
    public VerifyMigrationTaskResponse verifyMigrationTask(String taskId, VerifyMigrationTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.verifyMigrationTaskWithOptions(taskId, request, headers, runtime);
    }
}
