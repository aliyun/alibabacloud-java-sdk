// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525;

import com.aliyun.tea.*;
import com.aliyun.dypnsapi20170525.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Dypnsapi";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "central";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("dypnsapi", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Verifies an SMS verification code and returns the verification result.</p>
     * 
     * @param request CheckSmsVerifyCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckSmsVerifyCodeResponse
     */
    public CheckSmsVerifyCodeResponse checkSmsVerifyCodeWithOptions(CheckSmsVerifyCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.caseAuthPolicy)) {
            query.put("CaseAuthPolicy", request.caseAuthPolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.countryCode)) {
            query.put("CountryCode", request.countryCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumber)) {
            query.put("PhoneNumber", request.phoneNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemeName)) {
            query.put("SchemeName", request.schemeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.verifyCode)) {
            query.put("VerifyCode", request.verifyCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckSmsVerifyCode"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckSmsVerifyCodeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Verifies an SMS verification code and returns the verification result.</p>
     * 
     * @param request CheckSmsVerifyCodeRequest
     * @return CheckSmsVerifyCodeResponse
     */
    public CheckSmsVerifyCodeResponse checkSmsVerifyCode(CheckSmsVerifyCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkSmsVerifyCodeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a unified authentication scheme and retrieves the scheme code. A unified authentication scheme identifies the authentication scenario for an app. Typically, one scheme corresponds to one app package name and package signature.</p>
     * 
     * @param request CreateSchemeConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSchemeConfigResponse
     */
    public CreateSchemeConfigResponse createSchemeConfigWithOptions(CreateSchemeConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.androidPackageName)) {
            query.put("AndroidPackageName", request.androidPackageName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.androidPackageSign)) {
            query.put("AndroidPackageSign", request.androidPackageSign);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appName)) {
            query.put("AppName", request.appName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.h5Origin)) {
            query.put("H5Origin", request.h5Origin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.h5Url)) {
            query.put("H5Url", request.h5Url);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.iosBundleId)) {
            query.put("IosBundleId", request.iosBundleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platform)) {
            query.put("Platform", request.platform);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemeName)) {
            query.put("SchemeName", request.schemeName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSchemeConfig"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSchemeConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a unified authentication scheme and retrieves the scheme code. A unified authentication scheme identifies the authentication scenario for an app. Typically, one scheme corresponds to one app package name and package signature.</p>
     * 
     * @param request CreateSchemeConfigRequest
     * @return CreateSchemeConfigResponse
     */
    public CreateSchemeConfigResponse createSchemeConfig(CreateSchemeConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSchemeConfigWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an authentication scheme. An authentication scheme identifies the authentication scenario for an app. Typically, one authentication scheme corresponds to information such as the app name, package name, and package signature. The required parameters vary based on the client type.</p>
     * 
     * @param request CreateVerifySchemeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateVerifySchemeResponse
     */
    public CreateVerifySchemeResponse createVerifySchemeWithOptions(CreateVerifySchemeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appName)) {
            query.put("AppName", request.appName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authType)) {
            query.put("AuthType", request.authType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bundleId)) {
            query.put("BundleId", request.bundleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cmApiCode)) {
            query.put("CmApiCode", request.cmApiCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ctApiCode)) {
            query.put("CtApiCode", request.ctApiCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cuApiCode)) {
            query.put("CuApiCode", request.cuApiCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.email)) {
            query.put("Email", request.email);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hmAppIdentifier)) {
            query.put("HmAppIdentifier", request.hmAppIdentifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hmPackageName)) {
            query.put("HmPackageName", request.hmPackageName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hmSignName)) {
            query.put("HmSignName", request.hmSignName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ipWhiteList)) {
            query.put("IpWhiteList", request.ipWhiteList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.origin)) {
            query.put("Origin", request.origin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.osType)) {
            query.put("OsType", request.osType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.packName)) {
            query.put("PackName", request.packName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.packSign)) {
            query.put("PackSign", request.packSign);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneType)) {
            query.put("SceneType", request.sceneType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemeName)) {
            query.put("SchemeName", request.schemeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsSignName)) {
            query.put("SmsSignName", request.smsSignName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.url)) {
            query.put("Url", request.url);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateVerifyScheme"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateVerifySchemeResponse());
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an authentication scheme. An authentication scheme identifies the authentication scenario for an app. Typically, one authentication scheme corresponds to information such as the app name, package name, and package signature. The required parameters vary based on the client type.</p>
     * 
     * @param request CreateVerifySchemeRequest
     * @return CreateVerifySchemeResponse
     */
    public CreateVerifySchemeResponse createVerifyScheme(CreateVerifySchemeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createVerifySchemeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>After the scheme is deleted, authentication can no longer be initiated based on this scheme. Proceed with caution.</li>
     * <li>Newly added authentication schemes cannot be modified. If necessary, call this operation to delete the original scheme, create a new one, and integrate your application based on the parameters of the new scheme.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an authentication scheme. If you no longer use an authentication scheme, call this operation or delete the scheme in the Phone  Number Verification Service console.</p>
     * 
     * @param request DeleteVerifySchemeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteVerifySchemeResponse
     */
    public DeleteVerifySchemeResponse deleteVerifySchemeWithOptions(DeleteVerifySchemeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customerId)) {
            query.put("CustomerId", request.customerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemeCode)) {
            query.put("SchemeCode", request.schemeCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteVerifyScheme"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteVerifySchemeResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>After the scheme is deleted, authentication can no longer be initiated based on this scheme. Proceed with caution.</li>
     * <li>Newly added authentication schemes cannot be modified. If necessary, call this operation to delete the original scheme, create a new one, and integrate your application based on the parameters of the new scheme.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an authentication scheme. If you no longer use an authentication scheme, call this operation or delete the scheme in the Phone  Number Verification Service console.</p>
     * 
     * @param request DeleteVerifySchemeRequest
     * @return DeleteVerifySchemeResponse
     */
    public DeleteVerifySchemeResponse deleteVerifyScheme(DeleteVerifySchemeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteVerifySchemeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this API operation at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the authentication scheme key information required for calling other API operations.</p>
     * 
     * @param request DescribeVerifySchemeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeVerifySchemeResponse
     */
    public DescribeVerifySchemeResponse describeVerifySchemeWithOptions(DescribeVerifySchemeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customerId)) {
            query.put("CustomerId", request.customerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemeCode)) {
            query.put("SchemeCode", request.schemeCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeVerifyScheme"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeVerifySchemeResponse());
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this API operation at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the authentication scheme key information required for calling other API operations.</p>
     * 
     * @param request DescribeVerifySchemeRequest
     * @return DescribeVerifySchemeResponse
     */
    public DescribeVerifySchemeResponse describeVerifyScheme(DescribeVerifySchemeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeVerifySchemeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Before you begin, complete the registration of an Alibaba Cloud account, obtain Alibaba Cloud access credentials, and create an authentication scheme. For more information, see <a href="https://www.alibabacloud.com/help/en/pnvs/getting-started/h5-page-integration">H5 local phone number verification workflow</a>.</p>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user calling this API operation is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves an authorization token for H5 local phone number verification authentication. The response includes an AccessToken and a JwtToken.</p>
     * 
     * @param request GetAuthTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAuthTokenResponse
     */
    public GetAuthTokenResponse getAuthTokenWithOptions(GetAuthTokenRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cmApiCode)) {
            query.put("CmApiCode", request.cmApiCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ctApiCode)) {
            query.put("CtApiCode", request.ctApiCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cuApiCode)) {
            query.put("CuApiCode", request.cuApiCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.origin)) {
            query.put("Origin", request.origin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneCode)) {
            query.put("SceneCode", request.sceneCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.url)) {
            query.put("Url", request.url);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.version)) {
            query.put("Version", request.version);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAuthToken"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAuthTokenResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Before you begin, complete the registration of an Alibaba Cloud account, obtain Alibaba Cloud access credentials, and create an authentication scheme. For more information, see <a href="https://www.alibabacloud.com/help/en/pnvs/getting-started/h5-page-integration">H5 local phone number verification workflow</a>.</p>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user calling this API operation is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves an authorization token for H5 local phone number verification authentication. The response includes an AccessToken and a JwtToken.</p>
     * 
     * @param request GetAuthTokenRequest
     * @return GetAuthTokenResponse
     */
    public GetAuthTokenResponse getAuthToken(GetAuthTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAuthTokenWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Complete the Alibaba Cloud account registration and obtain the Alibaba Cloud access key pair. For more information, see <a href="https://help.aliyun.com/document_detail/196922.html">Procedure for using Communication Authorization Service</a>.</p>
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user is 1,000 queries per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @param request GetAuthorizationUrlRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAuthorizationUrlResponse
     */
    public GetAuthorizationUrlResponse getAuthorizationUrlWithOptions(GetAuthorizationUrlRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNo)) {
            query.put("PhoneNo", request.phoneNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemeId)) {
            query.put("SchemeId", request.schemeId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAuthorizationUrl"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAuthorizationUrlResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Complete the Alibaba Cloud account registration and obtain the Alibaba Cloud access key pair. For more information, see <a href="https://help.aliyun.com/document_detail/196922.html">Procedure for using Communication Authorization Service</a>.</p>
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user is 1,000 queries per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @param request GetAuthorizationUrlRequest
     * @return GetAuthorizationUrlResponse
     */
    public GetAuthorizationUrlResponse getAuthorizationUrl(GetAuthorizationUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAuthorizationUrlWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains an authentication token after the integrated authentication client completes initialization. The developer server calls this operation to obtain the authentication token, which is then passed to the SDK for authentication.</p>
     * 
     * @param request GetFusionAuthTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetFusionAuthTokenResponse
     */
    public GetFusionAuthTokenResponse getFusionAuthTokenWithOptions(GetFusionAuthTokenRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bundleId)) {
            query.put("BundleId", request.bundleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.durationSeconds)) {
            query.put("DurationSeconds", request.durationSeconds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.packageName)) {
            query.put("PackageName", request.packageName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.packageSign)) {
            query.put("PackageSign", request.packageSign);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platform)) {
            query.put("Platform", request.platform);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemeCode)) {
            query.put("SchemeCode", request.schemeCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetFusionAuthToken"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetFusionAuthTokenResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains an authentication token after the integrated authentication client completes initialization. The developer server calls this operation to obtain the authentication token, which is then passed to the SDK for authentication.</p>
     * 
     * @param request GetFusionAuthTokenRequest
     * @return GetFusionAuthTokenResponse
     */
    public GetFusionAuthTokenResponse getFusionAuthToken(GetFusionAuthTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getFusionAuthTokenWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <ul>
     * <li>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of the Phone  Number Verification Service before you invoke this operation.</li>
     * <li>Complete operations such as creating an Alibaba Cloud account, obtaining an Alibaba Cloud AccessKey pair, and creating an authentication scheme. For more information, see <a href="https://help.aliyun.com/document_detail/84541.html">Quick Start</a>.<blockquote>
     * <p>This operation applies only to one-click logon or registration scenarios. It can be invoked only after the end user confirms authorization on the authorization page provided by the one-click logon SDK. Developers must not impersonate or bypass authorization by any means. Otherwise, we reserve the right to terminate the service and pursue corresponding legal liabilities.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user for this operation is 5,000 invocations per second. If the limit is exceeded, API invocations are throttled, which may affect your business. Invoke the API appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the mobile phone number for one-click logon on the server side of the Phone  Number Verification Service and returns the number upon success.</p>
     * 
     * @param request GetMobileRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMobileResponse
     */
    public GetMobileResponse getMobileWithOptions(GetMobileRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accessToken)) {
            query.put("AccessToken", request.accessToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMobile"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMobileResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <ul>
     * <li>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of the Phone  Number Verification Service before you invoke this operation.</li>
     * <li>Complete operations such as creating an Alibaba Cloud account, obtaining an Alibaba Cloud AccessKey pair, and creating an authentication scheme. For more information, see <a href="https://help.aliyun.com/document_detail/84541.html">Quick Start</a>.<blockquote>
     * <p>This operation applies only to one-click logon or registration scenarios. It can be invoked only after the end user confirms authorization on the authorization page provided by the one-click logon SDK. Developers must not impersonate or bypass authorization by any means. Otherwise, we reserve the right to terminate the service and pursue corresponding legal liabilities.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user for this operation is 5,000 invocations per second. If the limit is exceeded, API invocations are throttled, which may affect your business. Invoke the API appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the mobile phone number for one-click logon on the server side of the Phone  Number Verification Service and returns the number upon success.</p>
     * 
     * @param request GetMobileRequest
     * @return GetMobileResponse
     */
    public GetMobileResponse getMobile(GetMobileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getMobileWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Preparations</h3>
     * <p>You must register an Alibaba Cloud account, obtain an Alibaba Cloud AccessKey pair, and create a verification service. For more information, see <a href="https://help.aliyun.com/document_detail/84541.html">Getting Started</a>.</p>
     * <blockquote>
     * <p> This operation is applicable only to one-click logon or registration in HTML5 pages. You can call this operation only after you confirm the authorization on the authorization page provided by the JavaScript SDK. You are prohibited from simulating or bypassing the authorization process. Alibaba Cloud reserves the right to terminate our services and take legal actions against such violations.</p>
     * </blockquote>
     * <h3><a href="#qps"></a>QPS limits</h3>
     * <p>You can call this operation up to 500 times per second per account. If the number of calls per second exceeds the limit, throttling is triggered. As a result, your business may be affected. We recommend that you take note of the limit when you call this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Obtains a phone number for one-click logon. This operation is exclusive to HTML5 pages.</p>
     * 
     * @param request GetPhoneWithTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetPhoneWithTokenResponse
     */
    public GetPhoneWithTokenResponse getPhoneWithTokenWithOptions(GetPhoneWithTokenRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.spToken)) {
            query.put("SpToken", request.spToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetPhoneWithToken"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetPhoneWithTokenResponse());
    }

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Preparations</h3>
     * <p>You must register an Alibaba Cloud account, obtain an Alibaba Cloud AccessKey pair, and create a verification service. For more information, see <a href="https://help.aliyun.com/document_detail/84541.html">Getting Started</a>.</p>
     * <blockquote>
     * <p> This operation is applicable only to one-click logon or registration in HTML5 pages. You can call this operation only after you confirm the authorization on the authorization page provided by the JavaScript SDK. You are prohibited from simulating or bypassing the authorization process. Alibaba Cloud reserves the right to terminate our services and take legal actions against such violations.</p>
     * </blockquote>
     * <h3><a href="#qps"></a>QPS limits</h3>
     * <p>You can call this operation up to 500 times per second per account. If the number of calls per second exceeds the limit, throttling is triggered. As a result, your business may be affected. We recommend that you take note of the limit when you call this operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Obtains a phone number for one-click logon. This operation is exclusive to HTML5 pages.</p>
     * 
     * @param request GetPhoneWithTokenRequest
     * @return GetPhoneWithTokenResponse
     */
    public GetPhoneWithTokenResponse getPhoneWithToken(GetPhoneWithTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getPhoneWithTokenWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Complete Alibaba Cloud account registration, obtain Alibaba Cloud access credentials, and create an authentication scheme. For more information, see <a href="https://help.aliyun.com/document_detail/313209.html">SMS authentication workflow</a>.</p>
     * <h3>QPS limits</h3>
     * <p>The QPS limit for a single user is 5,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @param request GetSmsAuthTokensRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSmsAuthTokensResponse
     */
    public GetSmsAuthTokensResponse getSmsAuthTokensWithOptions(GetSmsAuthTokensRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bundleId)) {
            query.put("BundleId", request.bundleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expire)) {
            query.put("Expire", request.expire);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.osType)) {
            query.put("OsType", request.osType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.packageName)) {
            query.put("PackageName", request.packageName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneCode)) {
            query.put("SceneCode", request.sceneCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsCodeExpire)) {
            query.put("SmsCodeExpire", request.smsCodeExpire);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsTemplateCode)) {
            query.put("SmsTemplateCode", request.smsTemplateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSmsAuthTokens"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSmsAuthTokensResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Complete Alibaba Cloud account registration, obtain Alibaba Cloud access credentials, and create an authentication scheme. For more information, see <a href="https://help.aliyun.com/document_detail/313209.html">SMS authentication workflow</a>.</p>
     * <h3>QPS limits</h3>
     * <p>The QPS limit for a single user is 5,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @param request GetSmsAuthTokensRequest
     * @return GetSmsAuthTokensResponse
     */
    public GetSmsAuthTokensResponse getSmsAuthTokens(GetSmsAuthTokensRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSmsAuthTokensWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>QPS limits</h3>
     * <p>The queries per second (QPS) limit per user is 500. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the monthly billing details for a specific authentication method.</p>
     * 
     * @param request QueryGateVerifyBillingPublicRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryGateVerifyBillingPublicResponse
     */
    public QueryGateVerifyBillingPublicResponse queryGateVerifyBillingPublicWithOptions(QueryGateVerifyBillingPublicRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authenticationType)) {
            query.put("AuthenticationType", request.authenticationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.month)) {
            query.put("Month", request.month);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryGateVerifyBillingPublic"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryGateVerifyBillingPublicResponse());
    }

    /**
     * <b>description</b> :
     * <h3>QPS limits</h3>
     * <p>The queries per second (QPS) limit per user is 500. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the monthly billing details for a specific authentication method.</p>
     * 
     * @param request QueryGateVerifyBillingPublicRequest
     * @return QueryGateVerifyBillingPublicResponse
     */
    public QueryGateVerifyBillingPublicResponse queryGateVerifyBillingPublic(QueryGateVerifyBillingPublicRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryGateVerifyBillingPublicWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user calling this API operation is 500 queries per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this API operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the total call volume, successful calls, failed calls, and unknown calls for a specific authentication method within a specified date range, as well as the daily usage statistics.</p>
     * 
     * @param request QueryGateVerifyStatisticPublicRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryGateVerifyStatisticPublicResponse
     */
    public QueryGateVerifyStatisticPublicResponse queryGateVerifyStatisticPublicWithOptions(QueryGateVerifyStatisticPublicRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authenticationType)) {
            query.put("AuthenticationType", request.authenticationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.osType)) {
            query.put("OsType", request.osType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneCode)) {
            query.put("SceneCode", request.sceneCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryGateVerifyStatisticPublic"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryGateVerifyStatisticPublicResponse());
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user calling this API operation is 500 queries per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this API operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the total call volume, successful calls, failed calls, and unknown calls for a specific authentication method within a specified date range, as well as the daily usage statistics.</p>
     * 
     * @param request QueryGateVerifyStatisticPublicRequest
     * @return QueryGateVerifyStatisticPublicResponse
     */
    public QueryGateVerifyStatisticPublicResponse queryGateVerifyStatisticPublic(QueryGateVerifyStatisticPublicRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryGateVerifyStatisticPublicWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Due to recent stricter control over SMS signatures by carriers, custom signatures may fail to be delivered. Use the complimentary SMS signatures and templates provided in the Phone  Number Verification Service console for SMS verification. Complimentary signatures must be used with complimentary templates.</li>
     * <li>Before using this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of Phone  Number Verification Service. The SMS verification service charges only SMS sending fees (billed based on the carrier receipt status. No fee is charged if the SMS commit succeeds but the carrier receipt failed). The verification service is free of charge.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends an SMS verification code.</p>
     * 
     * @param request SendSmsVerifyCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendSmsVerifyCodeResponse
     */
    public SendSmsVerifyCodeResponse sendSmsVerifyCodeWithOptions(SendSmsVerifyCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoRetry)) {
            query.put("AutoRetry", request.autoRetry);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.codeLength)) {
            query.put("CodeLength", request.codeLength);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.codeType)) {
            query.put("CodeType", request.codeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.countryCode)) {
            query.put("CountryCode", request.countryCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.duplicatePolicy)) {
            query.put("DuplicatePolicy", request.duplicatePolicy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.interval)) {
            query.put("Interval", request.interval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumber)) {
            query.put("PhoneNumber", request.phoneNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.returnVerifyCode)) {
            query.put("ReturnVerifyCode", request.returnVerifyCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schemeName)) {
            query.put("SchemeName", request.schemeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsUpExtendCode)) {
            query.put("SmsUpExtendCode", request.smsUpExtendCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateParam)) {
            query.put("TemplateParam", request.templateParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.validTime)) {
            query.put("ValidTime", request.validTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendSmsVerifyCode"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendSmsVerifyCodeResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Due to recent stricter control over SMS signatures by carriers, custom signatures may fail to be delivered. Use the complimentary SMS signatures and templates provided in the Phone  Number Verification Service console for SMS verification. Complimentary signatures must be used with complimentary templates.</li>
     * <li>Before using this operation, make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of Phone  Number Verification Service. The SMS verification service charges only SMS sending fees (billed based on the carrier receipt status. No fee is charged if the SMS commit succeeds but the carrier receipt failed). The verification service is free of charge.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends an SMS verification code.</p>
     * 
     * @param request SendSmsVerifyCodeRequest
     * @return SendSmsVerifyCodeResponse
     */
    public SendSmsVerifyCodeResponse sendSmsVerifyCode(SendSmsVerifyCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendSmsVerifyCodeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <ul>
     * <li>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of Phone  Number Verification Service before you call this operation.</li>
     * <li>Register an Alibaba Cloud account, obtain an AccessKey pair, and create a verification scheme. For more information, see <a href="https://help.aliyun.com/document_detail/84541.html">Quick Start</a>.<blockquote>
     * <p>This operation applies only to local mobile phone number verification. If you want to use one-click logon, see <a href="https://help.aliyun.com/document_detail/189865.html">GetMobile</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>QPS limits</h3>
     * <p>The QPS limit per user is 5,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Verifies the mobile phone number of the current device and returns the verification result.</p>
     * 
     * @param request VerifyMobileRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return VerifyMobileResponse
     */
    public VerifyMobileResponse verifyMobileWithOptions(VerifyMobileRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accessCode)) {
            query.put("AccessCode", request.accessCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumber)) {
            query.put("PhoneNumber", request.phoneNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VerifyMobile"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VerifyMobileResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <ul>
     * <li>Make sure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of Phone  Number Verification Service before you call this operation.</li>
     * <li>Register an Alibaba Cloud account, obtain an AccessKey pair, and create a verification scheme. For more information, see <a href="https://help.aliyun.com/document_detail/84541.html">Quick Start</a>.<blockquote>
     * <p>This operation applies only to local mobile phone number verification. If you want to use one-click logon, see <a href="https://help.aliyun.com/document_detail/189865.html">GetMobile</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>QPS limits</h3>
     * <p>The QPS limit per user is 5,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Verifies the mobile phone number of the current device and returns the verification result.</p>
     * 
     * @param request VerifyMobileRequest
     * @return VerifyMobileResponse
     */
    public VerifyMobileResponse verifyMobile(VerifyMobileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.verifyMobileWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <ul>
     * <li>Ensure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of Phone  Number Verification Service before you call this operation.</li>
     * <li>Register an Alibaba Cloud account, obtain an Alibaba Cloud AccessKey pair, and create a verification scheme. For more information, see <a href="https://help.aliyun.com/document_detail/169786.html">H5 local phone number verification workflow</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call the operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Verifies a local phone number on an H5 page and returns the verification result.</p>
     * 
     * @param request VerifyPhoneWithTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return VerifyPhoneWithTokenResponse
     */
    public VerifyPhoneWithTokenResponse verifyPhoneWithTokenWithOptions(VerifyPhoneWithTokenRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumber)) {
            query.put("PhoneNumber", request.phoneNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.spToken)) {
            query.put("SpToken", request.spToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VerifyPhoneWithToken"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VerifyPhoneWithTokenResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <ul>
     * <li>Ensure that you fully understand the billing methods and <a href="https://help.aliyun.com/document_detail/85132.html">pricing</a> of Phone  Number Verification Service before you call this operation.</li>
     * <li>Register an Alibaba Cloud account, obtain an Alibaba Cloud AccessKey pair, and create a verification scheme. For more information, see <a href="https://help.aliyun.com/document_detail/169786.html">H5 local phone number verification workflow</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call the operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Verifies a local phone number on an H5 page and returns the verification result.</p>
     * 
     * @param request VerifyPhoneWithTokenRequest
     * @return VerifyPhoneWithTokenResponse
     */
    public VerifyPhoneWithTokenResponse verifyPhoneWithToken(VerifyPhoneWithTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.verifyPhoneWithTokenWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Before you begin, create an Alibaba Cloud account, obtain Alibaba Cloud access credentials, and create an authentication scheme. For more information, see <a href="https://help.aliyun.com/document_detail/313209.html">SMS authentication procedure</a>.</p>
     * <h3>Rate limit</h3>
     * <p>The QPS limit per user is 500 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this API operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @param request VerifySmsCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return VerifySmsCodeResponse
     */
    public VerifySmsCodeResponse verifySmsCodeWithOptions(VerifySmsCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumber)) {
            query.put("PhoneNumber", request.phoneNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsCode)) {
            query.put("SmsCode", request.smsCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsToken)) {
            query.put("SmsToken", request.smsToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VerifySmsCode"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VerifySmsCodeResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Preparations</h3>
     * <p>Before you begin, create an Alibaba Cloud account, obtain Alibaba Cloud access credentials, and create an authentication scheme. For more information, see <a href="https://help.aliyun.com/document_detail/313209.html">SMS authentication procedure</a>.</p>
     * <h3>Rate limit</h3>
     * <p>The QPS limit per user is 500 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this API operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @param request VerifySmsCodeRequest
     * @return VerifySmsCodeResponse
     */
    public VerifySmsCodeResponse verifySmsCode(VerifySmsCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.verifySmsCodeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the authentication result of integrated authentication initiated by the client. The developer server calls this operation by using an authentication token exchanged for an authorization token.</p>
     * 
     * @param request VerifyWithFusionAuthTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return VerifyWithFusionAuthTokenResponse
     */
    public VerifyWithFusionAuthTokenResponse verifyWithFusionAuthTokenWithOptions(VerifyWithFusionAuthTokenRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.verifyToken)) {
            query.put("VerifyToken", request.verifyToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VerifyWithFusionAuthToken"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VerifyWithFusionAuthTokenResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the authentication result of integrated authentication initiated by the client. The developer server calls this operation by using an authentication token exchanged for an authorization token.</p>
     * 
     * @param request VerifyWithFusionAuthTokenRequest
     * @return VerifyWithFusionAuthTokenResponse
     */
    public VerifyWithFusionAuthTokenResponse verifyWithFusionAuthToken(VerifyWithFusionAuthTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.verifyWithFusionAuthTokenWithOptions(request, runtime);
    }
}
