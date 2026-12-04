// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525;

import com.aliyun.tea.*;
import com.aliyun.dysmsapi20170525.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Dysmsapi";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "central";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("ap-southeast-1", "dysmsapi.ap-southeast-1.aliyuncs.com"),
            new TeaPair("ap-southeast-5", "dysmsapi.ap-southeast-5.aliyuncs.com"),
            new TeaPair("cn-beijing", "dysmsapi-proxy.cn-beijing.aliyuncs.com"),
            new TeaPair("cn-hongkong", "dysmsapi-xman.cn-hongkong.aliyuncs.com"),
            new TeaPair("eu-central-1", "dysmsapi.eu-central-1.aliyuncs.com"),
            new TeaPair("us-east-1", "dysmsapi.us-east-1.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("dysmsapi", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>添加验证码签名信息</p>
     * 
     * @param request AddExtCodeSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddExtCodeSignResponse
     */
    public AddExtCodeSignResponse addExtCodeSignWithOptions(AddExtCodeSignRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.extCode)) {
            query.put("ExtCode", request.extCode);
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

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddExtCodeSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddExtCodeSignResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>添加验证码签名信息</p>
     * 
     * @param request AddExtCodeSignRequest
     * @return AddExtCodeSignResponse
     */
    public AddExtCodeSignResponse addExtCodeSign(AddExtCodeSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addExtCodeSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G messaging signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</p>
     * <h2>Usage notes</h2>
     * <ul>
     * <li>Only one fixed menu is supported under the same signature. Repeated calls overwrite the existing menu content.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit per user for this operation is 50. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates or modifies a fixed menu for 5G messaging.</p>
     * 
     * @param request AddRcsSignMenuRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddRcsSignMenuResponse
     */
    public AddRcsSignMenuResponse addRcsSignMenuWithOptions(AddRcsSignMenuRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.menuContent)) {
            query.put("MenuContent", request.menuContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddRcsSignMenu"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddRcsSignMenuResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G messaging signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</p>
     * <h2>Usage notes</h2>
     * <ul>
     * <li>Only one fixed menu is supported under the same signature. Repeated calls overwrite the existing menu content.</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit per user for this operation is 50. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates or modifies a fixed menu for 5G messaging.</p>
     * 
     * @param request AddRcsSignMenuRequest
     * @return AddRcsSignMenuResponse
     */
    public AddRcsSignMenuResponse addRcsSignMenu(AddRcsSignMenuRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addRcsSignMenuWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Short Message Service (SMS) does not currently support this operation.</p>
     * </blockquote>
     * <ul>
     * <li>You can create up to 3,000 short URLs per calendar year day.</li>
     * <li>After a short URL is generated, it must undergo a security review. The review typically takes 10 minutes to 2 hours. The short URL cannot be accessed until the security review is passed.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a short URL.</p>
     * 
     * @param request AddShortUrlRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddShortUrlResponse
     */
    public AddShortUrlResponse addShortUrlWithOptions(AddShortUrlRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.effectiveDays)) {
            body.put("EffectiveDays", request.effectiveDays);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shortUrlName)) {
            body.put("ShortUrlName", request.shortUrlName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceUrl)) {
            body.put("SourceUrl", request.sourceUrl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddShortUrl"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddShortUrlResponse());
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Short Message Service (SMS) does not currently support this operation.</p>
     * </blockquote>
     * <ul>
     * <li>You can create up to 3,000 short URLs per calendar year day.</li>
     * <li>After a short URL is generated, it must undergo a security review. The review typically takes 10 minutes to 2 hours. The short URL cannot be accessed until the security review is passed.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a short URL.</p>
     * 
     * @param request AddShortUrlRequest
     * @return AddShortUrlResponse
     */
    public AddShortUrlResponse addShortUrl(AddShortUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addShortUrlWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and <a href="https://help.aliyun.com/document_detail/2806975.html">carrier requirements</a>, Alibaba Cloud has upgraded the signature-related API feature. To improve the review efficiency and approval rate of your signatures, use the new operation <a href="https://help.aliyun.com/document_detail/2807427.html">CreateSmsSign</a>.</li>
     * <li>Individual users can apply for one signature per calendar day per Alibaba Cloud account. Enterprise users have no limit on the number of applications. For more information about the differences between individual and enterprise user privileges, see <a href="https://help.aliyun.com/document_detail/55324.html">Before you begin</a>.</li>
     * <li>Signatures applied for through this operation are synchronized to the Short Message Service console. For information about how to manage signatures in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * <li>After you submit a signature application, you can call the <a href="https://help.aliyun.com/document_detail/419283.html">QuerySmsSign</a> operation to query the review status and details of the signature. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> and call the <a href="https://help.aliyun.com/document_detail/120998.html">SignSmsReport</a> operation to obtain the review status of the signature.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1 call per second. If this limit is exceeded, throttling is triggered, which may affect your business. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>This operation is deprecated.</p>
     * 
     * @param request AddSmsSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddSmsSignResponse
     */
    public AddSmsSignResponse addSmsSignWithOptions(AddSmsSignRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signSource)) {
            query.put("SignSource", request.signSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signType)) {
            query.put("SignType", request.signType);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.signFileList)) {
            body.put("SignFileList", request.signFileList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddSmsSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddSmsSignResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and <a href="https://help.aliyun.com/document_detail/2806975.html">carrier requirements</a>, Alibaba Cloud has upgraded the signature-related API feature. To improve the review efficiency and approval rate of your signatures, use the new operation <a href="https://help.aliyun.com/document_detail/2807427.html">CreateSmsSign</a>.</li>
     * <li>Individual users can apply for one signature per calendar day per Alibaba Cloud account. Enterprise users have no limit on the number of applications. For more information about the differences between individual and enterprise user privileges, see <a href="https://help.aliyun.com/document_detail/55324.html">Before you begin</a>.</li>
     * <li>Signatures applied for through this operation are synchronized to the Short Message Service console. For information about how to manage signatures in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * <li>After you submit a signature application, you can call the <a href="https://help.aliyun.com/document_detail/419283.html">QuerySmsSign</a> operation to query the review status and details of the signature. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> and call the <a href="https://help.aliyun.com/document_detail/120998.html">SignSmsReport</a> operation to obtain the review status of the signature.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1 call per second. If this limit is exceeded, throttling is triggered, which may affect your business. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>This operation is deprecated.</p>
     * 
     * @param request AddSmsSignRequest
     * @return AddSmsSignResponse
     */
    public AddSmsSignResponse addSmsSign(AddSmsSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addSmsSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology and <a href="https://help.aliyun.com/document_detail/2806975.html">carrier requirements</a>, Alibaba Cloud has upgraded the template-related API features. To improve the review efficiency and approval rate of your templates, use the new operation <a href="https://help.aliyun.com/document_detail/2807431.html">CreateSmsTemplate</a>.</li>
     * <li>You can commit up to 100 SMS template applications per calendar day through the API. Wait at least 30 seconds between submissions. If you apply for SMS templates through the <a href="https://dysms.console.aliyun.com/domestic/text/template">console</a>, there is no limit on the number of submissions.</li>
     * <li>Template information submitted through the API is synchronized with the China Short Message Service (China SMS) console. For related operations on templates in the console, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * <li>After you commit a template application, you can call the <a href="https://help.aliyun.com/document_detail/419289.html">QuerySmsTemplate</a> operation to query the template review status and details. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> and obtain the template review status through <a href="https://help.aliyun.com/document_detail/120999.html">TemplateSmsReport</a>.</li>
     * <li>China SMS templates and international/Hong Kong, Macao, and Taiwan SMS templates are not interchangeable. Apply for templates based on your business scenarios.</li>
     * <li>Only users who verify your identity - Enterprise account can apply for promotional SMS messages and international/Hong Kong, Macao, and Taiwan messages. For more information about the differences between individual and enterprise user privileges, see <a href="https://help.aliyun.com/document_detail/55324.html">Before you begin</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>This operation has been discontinued.</p>
     * 
     * @deprecated OpenAPI AddSmsTemplate is deprecated, please use Dysmsapi::2017-05-25::CreateSmsTemplate instead.
     * 
     * @param request AddSmsTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddSmsTemplateResponse
     */
    @Deprecated
    // Deprecated
    public AddSmsTemplateResponse addSmsTemplateWithOptions(AddSmsTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateContent)) {
            query.put("TemplateContent", request.templateContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateName)) {
            query.put("TemplateName", request.templateName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateType)) {
            query.put("TemplateType", request.templateType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddSmsTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddSmsTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology and <a href="https://help.aliyun.com/document_detail/2806975.html">carrier requirements</a>, Alibaba Cloud has upgraded the template-related API features. To improve the review efficiency and approval rate of your templates, use the new operation <a href="https://help.aliyun.com/document_detail/2807431.html">CreateSmsTemplate</a>.</li>
     * <li>You can commit up to 100 SMS template applications per calendar day through the API. Wait at least 30 seconds between submissions. If you apply for SMS templates through the <a href="https://dysms.console.aliyun.com/domestic/text/template">console</a>, there is no limit on the number of submissions.</li>
     * <li>Template information submitted through the API is synchronized with the China Short Message Service (China SMS) console. For related operations on templates in the console, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * <li>After you commit a template application, you can call the <a href="https://help.aliyun.com/document_detail/419289.html">QuerySmsTemplate</a> operation to query the template review status and details. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> and obtain the template review status through <a href="https://help.aliyun.com/document_detail/120999.html">TemplateSmsReport</a>.</li>
     * <li>China SMS templates and international/Hong Kong, Macao, and Taiwan SMS templates are not interchangeable. Apply for templates based on your business scenarios.</li>
     * <li>Only users who verify your identity - Enterprise account can apply for promotional SMS messages and international/Hong Kong, Macao, and Taiwan messages. For more information about the differences between individual and enterprise user privileges, see <a href="https://help.aliyun.com/document_detail/55324.html">Before you begin</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>This operation has been discontinued.</p>
     * 
     * @deprecated OpenAPI AddSmsTemplate is deprecated, please use Dysmsapi::2017-05-25::CreateSmsTemplate instead.
     * 
     * @param request AddSmsTemplateRequest
     * @return AddSmsTemplateResponse
     */
    @Deprecated
    // Deprecated
    public AddSmsTemplateResponse addSmsTemplate(AddSmsTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addSmsTemplateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Associates signatures with a template. When you use this template to send messages, the SMS service specifications corresponding to the template are applied to the associated signatures.</p>
     * 
     * @param request AddTemplateSignRelRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddTemplateSignRelResponse
     */
    public AddTemplateSignRelResponse addTemplateSignRelWithOptions(AddTemplateSignRelRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.signNames)) {
            query.put("SignNames", request.signNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddTemplateSignRel"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddTemplateSignRelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Associates signatures with a template. When you use this template to send messages, the SMS service specifications corresponding to the template are applied to the associated signatures.</p>
     * 
     * @param request AddTemplateSignRelRequest
     * @return AddTemplateSignRelResponse
     */
    public AddTemplateSignRelResponse addTemplateSignRel(AddTemplateSignRelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addTemplateSignRelWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Replaces the qualification and authorization letter for a signature.</p>
     * 
     * @param request ChangeSignatureQualificationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ChangeSignatureQualificationResponse
     */
    public ChangeSignatureQualificationResponse changeSignatureQualificationWithOptions(ChangeSignatureQualificationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authorizationLetterId)) {
            query.put("AuthorizationLetterId", request.authorizationLetterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualificationId)) {
            query.put("QualificationId", request.qualificationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signatureName)) {
            query.put("SignatureName", request.signatureName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ChangeSignatureQualification"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ChangeSignatureQualificationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Replaces the qualification and authorization letter for a signature.</p>
     * 
     * @param request ChangeSignatureQualificationRequest
     * @return ChangeSignatureQualificationResponse
     */
    public ChangeSignatureQualificationResponse changeSignatureQualification(ChangeSignatureQualificationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.changeSignatureQualificationWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Alibaba Cloud accounts that have not activated the card message service cannot call this API.</li>
     * <li>Card messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or <a href="https://help.aliyun.com/document_detail/464625.html">contact Alibaba Cloud pre-sales consulting</a>.</li>
     * <li>Use the new operation <a href="~~QueryMobilesCardSupport~~">QueryMobilesCardSupport</a> to query whether a phone number supports card messages.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 2,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Checks whether a phone number supports card messages.</p>
     * 
     * @param request CheckMobilesCardSupportRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckMobilesCardSupportResponse
     */
    public CheckMobilesCardSupportResponse checkMobilesCardSupportWithOptions(CheckMobilesCardSupportRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mobiles)) {
            query.put("Mobiles", request.mobiles);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckMobilesCardSupport"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckMobilesCardSupportResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Alibaba Cloud accounts that have not activated the card message service cannot call this API.</li>
     * <li>Card messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or <a href="https://help.aliyun.com/document_detail/464625.html">contact Alibaba Cloud pre-sales consulting</a>.</li>
     * <li>Use the new operation <a href="~~QueryMobilesCardSupport~~">QueryMobilesCardSupport</a> to query whether a phone number supports card messages.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 2,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Checks whether a phone number supports card messages.</p>
     * 
     * @param request CheckMobilesCardSupportRequest
     * @return CheckMobilesCardSupportResponse
     */
    public CheckMobilesCardSupportResponse checkMobilesCardSupport(CheckMobilesCardSupportRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkMobilesCardSupportWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Metric description: Conversion rate = OTP conversions / OTP sends.</p>
     * <ul>
     * <li>OTP sends: The number of verification codes sent.</li>
     * <li>OTP conversions: The number of verification codes converted (the user successfully obtains the verification code and reports it back).<blockquote>
     * <p>The conversion rate feedback feature is somewhat intrusive to your business system. To prevent jitter from calling the conversion rate API from affecting your business logic, consider the following: </p>
     * <ul>
     * <li>Use an asynchronous mode (such as a queue or event-driven approach) to call the API. </li>
     * <li>Add a degradable solution to protect your business logic (such as manual degradation or automatic degradation using a circuit breaker).</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Reports SMS conversion rate statistics to the Alibaba Cloud SMS platform.</p>
     * 
     * @param request ConversionDataIntlRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ConversionDataIntlResponse
     */
    public ConversionDataIntlResponse conversionDataIntlWithOptions(ConversionDataIntlRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.conversionRate)) {
            query.put("ConversionRate", request.conversionRate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportTime)) {
            query.put("ReportTime", request.reportTime);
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
            new TeaPair("action", "ConversionDataIntl"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ConversionDataIntlResponse());
    }

    /**
     * <b>description</b> :
     * <p>Metric description: Conversion rate = OTP conversions / OTP sends.</p>
     * <ul>
     * <li>OTP sends: The number of verification codes sent.</li>
     * <li>OTP conversions: The number of verification codes converted (the user successfully obtains the verification code and reports it back).<blockquote>
     * <p>The conversion rate feedback feature is somewhat intrusive to your business system. To prevent jitter from calling the conversion rate API from affecting your business logic, consider the following: </p>
     * <ul>
     * <li>Use an asynchronous mode (such as a queue or event-driven approach) to call the API. </li>
     * <li>Add a degradable solution to protect your business logic (such as manual degradation or automatic degradation using a circuit breaker).</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Reports SMS conversion rate statistics to the Alibaba Cloud SMS platform.</p>
     * 
     * @param request ConversionDataIntlRequest
     * @return ConversionDataIntlResponse
     */
    public ConversionDataIntlResponse conversionDataIntl(ConversionDataIntlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.conversionDataIntlWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Card SMS is currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation, or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213273d4Xe6UEu#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Saves the card SMS template information, submits it to mobile phone manufacturers for review, and returns the template code.</li>
     * <li>When you use CreateCardSmsTemplate to create a card SMS template, if the template contains templatetypes or events that are not supported by a manufacturer, the template is not committed to that manufacturer for review. For more information, see <a href="https://help.aliyun.com/document_detail/434611.html">Template types supported by manufacturers</a>.</li>
     * <li>For more card SMS template examples, see <a href="https://help.aliyun.com/document_detail/435361.html">Card SMS template examples</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 300 calls per second. If this limit is exceeded, the API invocations are throttled, which may affect your business. Invoke this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a card SMS template.</p>
     * 
     * @param tmpReq CreateCardSmsTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCardSmsTemplateResponse
     */
    public CreateCardSmsTemplateResponse createCardSmsTemplateWithOptions(CreateCardSmsTemplateRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateCardSmsTemplateShrinkRequest request = new CreateCardSmsTemplateShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.template)) {
            request.templateShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.template, "Template", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.factorys)) {
            query.put("Factorys", request.factorys);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memo)) {
            query.put("Memo", request.memo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateShrink)) {
            query.put("Template", request.templateShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateName)) {
            query.put("TemplateName", request.templateName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCardSmsTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCardSmsTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Card SMS is currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation, or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213273d4Xe6UEu#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Saves the card SMS template information, submits it to mobile phone manufacturers for review, and returns the template code.</li>
     * <li>When you use CreateCardSmsTemplate to create a card SMS template, if the template contains templatetypes or events that are not supported by a manufacturer, the template is not committed to that manufacturer for review. For more information, see <a href="https://help.aliyun.com/document_detail/434611.html">Template types supported by manufacturers</a>.</li>
     * <li>For more card SMS template examples, see <a href="https://help.aliyun.com/document_detail/435361.html">Card SMS template examples</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 300 calls per second. If this limit is exceeded, the API invocations are throttled, which may affect your business. Invoke this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a card SMS template.</p>
     * 
     * @param request CreateCardSmsTemplateRequest
     * @return CreateCardSmsTemplateResponse
     */
    public CreateCardSmsTemplateResponse createCardSmsTemplate(CreateCardSmsTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createCardSmsTemplateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates, updates, or deletes a signature.</p>
     * 
     * <b>summary</b> : 
     * <p>Manages operation orders for digital SMS signatures.</p>
     * 
     * @param tmpReq CreateDigitalSignOrderRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDigitalSignOrderResponse
     */
    public CreateDigitalSignOrderResponse createDigitalSignOrderWithOptions(CreateDigitalSignOrderRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateDigitalSignOrderShrinkRequest request = new CreateDigitalSignOrderShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.orderContext)) {
            request.orderContextShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.orderContext, "OrderContext", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.extendMessage)) {
            query.put("ExtendMessage", request.extendMessage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderContextShrink)) {
            query.put("OrderContext", request.orderContextShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderType)) {
            query.put("OrderType", request.orderType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualificationId)) {
            query.put("QualificationId", request.qualificationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualificationVersion)) {
            query.put("QualificationVersion", request.qualificationVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signId)) {
            query.put("SignId", request.signId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signIndustry)) {
            query.put("SignIndustry", request.signIndustry);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signSource)) {
            query.put("SignSource", request.signSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.submitter)) {
            query.put("Submitter", request.submitter);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDigitalSignOrder"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDigitalSignOrderResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates, updates, or deletes a signature.</p>
     * 
     * <b>summary</b> : 
     * <p>Manages operation orders for digital SMS signatures.</p>
     * 
     * @param request CreateDigitalSignOrderRequest
     * @return CreateDigitalSignOrderResponse
     */
    public CreateDigitalSignOrderResponse createDigitalSignOrder(CreateDigitalSignOrderRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDigitalSignOrderWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates a digital SMS template.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a digital SMS template.</p>
     * 
     * @param request CreateDigitalSmsTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDigitalSmsTemplateResponse
     */
    public CreateDigitalSmsTemplateResponse createDigitalSmsTemplateWithOptions(CreateDigitalSmsTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateContents)) {
            query.put("TemplateContents", request.templateContents);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateName)) {
            query.put("TemplateName", request.templateName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDigitalSmsTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDigitalSmsTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates a digital SMS template.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a digital SMS template.</p>
     * 
     * @param request CreateDigitalSmsTemplateRequest
     * @return CreateDigitalSmsTemplateResponse
     */
    public CreateDigitalSmsTemplateResponse createDigitalSmsTemplate(CreateDigitalSmsTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDigitalSmsTemplateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G messaging signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have obtained the OSS upload information by calling the <a href="~~GetOSSInfoForUploadFile~~">GetOSSInfoForUploadFile</a> operation with the BusinessType parameter set to fcMediaSms, and uploaded the file directly to OSS. For more information, see <a href="https://help.aliyun.com/document_detail/2833114.html">How to upload files to OSS</a>.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>After you pass in the OSS key, an asset record is synchronously created and the asset code (assetCode) is returned. The format is ASSET_ followed by a timestamp and a random suffix. The review task is triggered asynchronously.</li>
     * <li>The maximum size of an image is 20 MB. Supported formats include JPG, JPEG, PNG, BMP, and GIF. The maximum size of an audio file is 20 MB. Supported formats include AMR, MP3, M4A, and AAC. The maximum size of a video file is 20 MB. Supported formats include 3GP, MP4, and WEBM. The maximum size of a thumbnail is 10 KB. Supported formats include JPG, JPEG, PNG, and BMP.</li>
     * <li>Thumbnails are optional for images, but required for audio and video files.</li>
     * </ul>
     * <h3>Asset validity period and limits</h3>
     * <ul>
     * <li>If an asset is not used for more than one month, it expires. Expired assets do not count towards the asset quantity and storage capacity quotas.</li>
     * <li>Assets under a single signature are subject to the following limits:<ul>
     * <li>The total number of assets cannot exceed 100.</li>
     * <li>The total size of assets cannot exceed 450 MB.</li>
     * </ul>
     * </li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the call fails, the Success parameter returns false and the Code parameter returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter verification failed. The Message parameter returns the specific verification error message.</li>
     * <li><strong>SIGN_NOT_FOUND</strong>: The signature does not exist.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system error occurred.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user for this operation is 50. If the limit is exceeded, API calls are throttled, which may affect your services. Call the operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a 5G messaging asset.</p>
     * 
     * @param request CreateRCSAssetRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateRCSAssetResponse
     */
    public CreateRCSAssetResponse createRCSAssetWithOptions(CreateRCSAssetRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.assetFileOssKey)) {
            query.put("AssetFileOssKey", request.assetFileOssKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.assetFileType)) {
            query.put("AssetFileType", request.assetFileType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.thumbnailFileOssKey)) {
            query.put("ThumbnailFileOssKey", request.thumbnailFileOssKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateRCSAsset"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateRCSAssetResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G messaging signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have obtained the OSS upload information by calling the <a href="~~GetOSSInfoForUploadFile~~">GetOSSInfoForUploadFile</a> operation with the BusinessType parameter set to fcMediaSms, and uploaded the file directly to OSS. For more information, see <a href="https://help.aliyun.com/document_detail/2833114.html">How to upload files to OSS</a>.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>After you pass in the OSS key, an asset record is synchronously created and the asset code (assetCode) is returned. The format is ASSET_ followed by a timestamp and a random suffix. The review task is triggered asynchronously.</li>
     * <li>The maximum size of an image is 20 MB. Supported formats include JPG, JPEG, PNG, BMP, and GIF. The maximum size of an audio file is 20 MB. Supported formats include AMR, MP3, M4A, and AAC. The maximum size of a video file is 20 MB. Supported formats include 3GP, MP4, and WEBM. The maximum size of a thumbnail is 10 KB. Supported formats include JPG, JPEG, PNG, and BMP.</li>
     * <li>Thumbnails are optional for images, but required for audio and video files.</li>
     * </ul>
     * <h3>Asset validity period and limits</h3>
     * <ul>
     * <li>If an asset is not used for more than one month, it expires. Expired assets do not count towards the asset quantity and storage capacity quotas.</li>
     * <li>Assets under a single signature are subject to the following limits:<ul>
     * <li>The total number of assets cannot exceed 100.</li>
     * <li>The total size of assets cannot exceed 450 MB.</li>
     * </ul>
     * </li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the call fails, the Success parameter returns false and the Code parameter returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter verification failed. The Message parameter returns the specific verification error message.</li>
     * <li><strong>SIGN_NOT_FOUND</strong>: The signature does not exist.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system error occurred.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user for this operation is 50. If the limit is exceeded, API calls are throttled, which may affect your services. Call the operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a 5G messaging asset.</p>
     * 
     * @param request CreateRCSAssetRequest
     * @return CreateRCSAssetResponse
     */
    public CreateRCSAssetResponse createRCSAsset(CreateRCSAssetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createRCSAssetWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Calls the CreateRCSMobileCapableTask operation to create a task that queries the 5G compatibility of terminals.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>The maximum QPS for the task submission operation is 5, and up to 100,000 mobile phone numbers can be submitted in a single request.</li>
     * <li>After submission, you must asynchronously poll the results by calling the QueryRCSMobileCapableTaskResult operation.</li>
     * <li>The task completes the query within a maximum of 1 hour.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an asynchronous task to query the 5G compatibility of terminals.</p>
     * 
     * @param request CreateRCSMobileCapableTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateRCSMobileCapableTaskResponse
     */
    public CreateRCSMobileCapableTaskResponse createRCSMobileCapableTaskWithOptions(CreateRCSMobileCapableTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumbersFile)) {
            query.put("PhoneNumbersFile", request.phoneNumbersFile);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateRCSMobileCapableTask"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateRCSMobileCapableTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Calls the CreateRCSMobileCapableTask operation to create a task that queries the 5G compatibility of terminals.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>The maximum QPS for the task submission operation is 5, and up to 100,000 mobile phone numbers can be submitted in a single request.</li>
     * <li>After submission, you must asynchronously poll the results by calling the QueryRCSMobileCapableTaskResult operation.</li>
     * <li>The task completes the query within a maximum of 1 hour.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an asynchronous task to query the 5G compatibility of terminals.</p>
     * 
     * @param request CreateRCSMobileCapableTaskRequest
     * @return CreateRCSMobileCapableTaskResponse
     */
    public CreateRCSMobileCapableTaskResponse createRCSMobileCapableTask(CreateRCSMobileCapableTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createRCSMobileCapableTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</p>
     * <h2>Usage notes</h2>
     * <p>After a template is created and submitted, it must be reviewed. You can use the template to send messages only after it passes the review. The TemplateCode returned after a successful creation can be used as an input parameter for the <a href="~~SendRCS~~">SendRCS</a> and <a href="~~SendRCSReply~~">SendRCSReply</a> operations to send messages. The template variable rules specified in TemplateRule must correspond one-to-one with the variables in the template content.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a 5G message template.</p>
     * 
     * @param request CreateRCSTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateRCSTemplateResponse
     */
    public CreateRCSTemplateResponse createRCSTemplateWithOptions(CreateRCSTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.relatedSignNames)) {
            query.put("RelatedSignNames", request.relatedSignNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateContent)) {
            query.put("TemplateContent", request.templateContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateFormat)) {
            query.put("TemplateFormat", request.templateFormat);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateMenu)) {
            query.put("TemplateMenu", request.templateMenu);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateName)) {
            query.put("TemplateName", request.templateName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateRule)) {
            query.put("TemplateRule", request.templateRule);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateType)) {
            query.put("TemplateType", request.templateType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateRCSTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateRCSTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</p>
     * <h2>Usage notes</h2>
     * <p>After a template is created and submitted, it must be reviewed. You can use the template to send messages only after it passes the review. The TemplateCode returned after a successful creation can be used as an input parameter for the <a href="~~SendRCS~~">SendRCS</a> and <a href="~~SendRCSReply~~">SendRCSReply</a> operations to send messages. The template variable rules specified in TemplateRule must correspond one-to-one with the variables in the template content.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a 5G message template.</p>
     * 
     * @param request CreateRCSTemplateRequest
     * @return CreateRCSTemplateResponse
     */
    public CreateRCSTemplateResponse createRCSTemplate(CreateRCSTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createRCSTemplateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>创建短链</p>
     * 
     * @param request CreateSmartShortUrlRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSmartShortUrlResponse
     */
    public CreateSmartShortUrlResponse createSmartShortUrlWithOptions(CreateSmartShortUrlRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumbers)) {
            query.put("PhoneNumbers", request.phoneNumbers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sourceUrl)) {
            query.put("SourceUrl", request.sourceUrl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSmartShortUrl"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSmartShortUrlResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>创建短链</p>
     * 
     * @param request CreateSmartShortUrlRequest
     * @return CreateSmartShortUrlResponse
     */
    public CreateSmartShortUrlResponse createSmartShortUrl(CreateSmartShortUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSmartShortUrlWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><notice>The signature source <strong>Released APP</strong> is no longer supported.</notice>
     * If you select Released APP as the signature source, you must upload an ICP filing screenshot.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an APP-ICP filing entity. Scenarios: ICP filing information must be uploaded when the signature source is APP. The signature source online APP is no longer supported.</p>
     * 
     * @param request CreateSmsAppIcpRecordRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSmsAppIcpRecordResponse
     */
    public CreateSmsAppIcpRecordResponse createSmsAppIcpRecordWithOptions(CreateSmsAppIcpRecordRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appApprovalDate)) {
            query.put("AppApprovalDate", request.appApprovalDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appIcpLicenseNumber)) {
            query.put("AppIcpLicenseNumber", request.appIcpLicenseNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appIcpRecordPic)) {
            query.put("AppIcpRecordPic", request.appIcpRecordPic);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appPrincipalUnitName)) {
            query.put("AppPrincipalUnitName", request.appPrincipalUnitName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appRuntimePic)) {
            query.put("AppRuntimePic", request.appRuntimePic);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appServiceName)) {
            query.put("AppServiceName", request.appServiceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appStoreDownloadPic)) {
            query.put("AppStoreDownloadPic", request.appStoreDownloadPic);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domain)) {
            query.put("Domain", request.domain);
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
            new TeaPair("action", "CreateSmsAppIcpRecord"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSmsAppIcpRecordResponse());
    }

    /**
     * <b>description</b> :
     * <p><notice>The signature source <strong>Released APP</strong> is no longer supported.</notice>
     * If you select Released APP as the signature source, you must upload an ICP filing screenshot.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an APP-ICP filing entity. Scenarios: ICP filing information must be uploaded when the signature source is APP. The signature source online APP is no longer supported.</p>
     * 
     * @param request CreateSmsAppIcpRecordRequest
     * @return CreateSmsAppIcpRecordResponse
     */
    public CreateSmsAppIcpRecordResponse createSmsAppIcpRecord(CreateSmsAppIcpRecordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSmsAppIcpRecordWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you begin, read the <a href="https://help.aliyun.com/document_detail/56741.html">Authorization letter specifications</a>, download the <a href="https://help-static-aliyun-doc.aliyuncs.com/file-manage-files/zh-CN/20250414/bvpcmo/%E6%8E%88%E6%9D%83%E5%A7%94%E6%89%98%E4%B9%A6%E6%A8%A1%E7%89%88.doc">authorization letter template</a>, fill in the template according to the specifications, stamp it, and upload it.</li>
     * <li>The authorization letter you create can be used when you apply for SMS qualifications or SMS signatures. If your qualification or signature involves third-party use, you must create and submit an authorization letter.</li>
     * <li>After creating an authorization letter, you can call <a href="~~QuerySmsAuthorizationLetter~~">QuerySmsAuthorizationLetter</a> to query the details of the created authorization letter. Authorization letter information created through the API is synchronized to the Short Message Service console.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an authorization letter. If the qualification is applied for third-party use or the signature involves third-party rights, you must obtain third-party authorization and create an authorization letter before submitting the application.</p>
     * 
     * @param tmpReq CreateSmsAuthorizationLetterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSmsAuthorizationLetterResponse
     */
    public CreateSmsAuthorizationLetterResponse createSmsAuthorizationLetterWithOptions(CreateSmsAuthorizationLetterRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateSmsAuthorizationLetterShrinkRequest request = new CreateSmsAuthorizationLetterShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.signList)) {
            request.signListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.signList, "SignList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authorization)) {
            query.put("Authorization", request.authorization);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authorizationLetterExpDate)) {
            query.put("AuthorizationLetterExpDate", request.authorizationLetterExpDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authorizationLetterName)) {
            query.put("AuthorizationLetterName", request.authorizationLetterName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authorizationLetterPic)) {
            query.put("AuthorizationLetterPic", request.authorizationLetterPic);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.organizationCode)) {
            query.put("OrganizationCode", request.organizationCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.proxyAuthorization)) {
            query.put("ProxyAuthorization", request.proxyAuthorization);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signListShrink)) {
            query.put("SignList", request.signListShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSmsAuthorizationLetter"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSmsAuthorizationLetterResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you begin, read the <a href="https://help.aliyun.com/document_detail/56741.html">Authorization letter specifications</a>, download the <a href="https://help-static-aliyun-doc.aliyuncs.com/file-manage-files/zh-CN/20250414/bvpcmo/%E6%8E%88%E6%9D%83%E5%A7%94%E6%89%98%E4%B9%A6%E6%A8%A1%E7%89%88.doc">authorization letter template</a>, fill in the template according to the specifications, stamp it, and upload it.</li>
     * <li>The authorization letter you create can be used when you apply for SMS qualifications or SMS signatures. If your qualification or signature involves third-party use, you must create and submit an authorization letter.</li>
     * <li>After creating an authorization letter, you can call <a href="~~QuerySmsAuthorizationLetter~~">QuerySmsAuthorizationLetter</a> to query the details of the created authorization letter. Authorization letter information created through the API is synchronized to the Short Message Service console.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an authorization letter. If the qualification is applied for third-party use or the signature involves third-party rights, you must obtain third-party authorization and create an authorization letter before submitting the application.</p>
     * 
     * @param request CreateSmsAuthorizationLetterRequest
     * @return CreateSmsAuthorizationLetterResponse
     */
    public CreateSmsAuthorizationLetterResponse createSmsAuthorizationLetter(CreateSmsAuthorizationLetterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSmsAuthorizationLetterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original API operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating the signature and template API operations of Short Message Service</a>.</li>
     * <li>Users who verify your identity - Individual account can apply for one formal signature per natural day under the same Alibaba Cloud account. Users who verify your identity - Enterprise account currently have no limits. For details about the differences in benefits between individual and enterprise users, see <a href="https://help.aliyun.com/document_detail/55324.html">Usage notes</a>.</li>
     * <li>Read the <a href="https://help.aliyun.com/document_detail/108076.html">Signature specifications</a> to understand the specific review specifications for text message signatures.</li>
     * <li>Signature information applied through the API operation undergoes synchronization in the Short Message Service console. For console Related operations, see <a href="https://help.aliyun.com/document_detail/108073.html">Text message signatures</a>.</li>
     * <li>After committing a signature application, you can call the <a href="https://help.aliyun.com/document_detail/2807429.html">GetSmsSign</a> API operation to query the review status and details of the signature. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> to obtain the review status messages of the signature through <a href="https://help.aliyun.com/document_detail/120998.html">SignSmsReport</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a text message signature. A text message signature identifies the sender of a text message. Before you send text messages, you must apply for a signature and a template. The system adds the approved signature to the beginning of the message content and sends it to the recipient along with the content.</p>
     * 
     * @param tmpReq CreateSmsSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSmsSignResponse
     */
    public CreateSmsSignResponse createSmsSignWithOptions(CreateSmsSignRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateSmsSignShrinkRequest request = new CreateSmsSignShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.moreData)) {
            request.moreDataShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.moreData, "MoreData", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appIcpRecordId)) {
            query.put("AppIcpRecordId", request.appIcpRecordId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.applySceneContent)) {
            query.put("ApplySceneContent", request.applySceneContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authorizationLetterId)) {
            query.put("AuthorizationLetterId", request.authorizationLetterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.moreDataShrink)) {
            query.put("MoreData", request.moreDataShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualificationId)) {
            query.put("QualificationId", request.qualificationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signSource)) {
            query.put("SignSource", request.signSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signType)) {
            query.put("SignType", request.signType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.thirdParty)) {
            query.put("ThirdParty", request.thirdParty);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trademarkId)) {
            query.put("TrademarkId", request.trademarkId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSmsSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSmsSignResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original API operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating the signature and template API operations of Short Message Service</a>.</li>
     * <li>Users who verify your identity - Individual account can apply for one formal signature per natural day under the same Alibaba Cloud account. Users who verify your identity - Enterprise account currently have no limits. For details about the differences in benefits between individual and enterprise users, see <a href="https://help.aliyun.com/document_detail/55324.html">Usage notes</a>.</li>
     * <li>Read the <a href="https://help.aliyun.com/document_detail/108076.html">Signature specifications</a> to understand the specific review specifications for text message signatures.</li>
     * <li>Signature information applied through the API operation undergoes synchronization in the Short Message Service console. For console Related operations, see <a href="https://help.aliyun.com/document_detail/108073.html">Text message signatures</a>.</li>
     * <li>After committing a signature application, you can call the <a href="https://help.aliyun.com/document_detail/2807429.html">GetSmsSign</a> API operation to query the review status and details of the signature. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> to obtain the review status messages of the signature through <a href="https://help.aliyun.com/document_detail/120998.html">SignSmsReport</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a text message signature. A text message signature identifies the sender of a text message. Before you send text messages, you must apply for a signature and a template. The system adds the approved signature to the beginning of the message content and sends it to the recipient along with the content.</p>
     * 
     * @param request CreateSmsSignRequest
     * @return CreateSmsSignResponse
     */
    public CreateSmsSignResponse createSmsSign(CreateSmsSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSmsSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating signature and template operations for Short Message Service</a>.</li>
     * <li>When applying for SMS templates through the API, allow at least 30 seconds between consecutive requests.</li>
     * <li>Templates applied through the API are synchronized to the Short Message Service console in synchronization. For console-based operations on templates, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>. For related operations on templates in the console, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * <li>After you submit a template application, you can call the <a href="https://help.aliyun.com/document_detail/2807433.html">GetSmsTemplate</a> operation to query the template review status and details. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> and use <a href="https://help.aliyun.com/document_detail/120999.html">TemplateSmsReport</a> to obtain the template review status.</li>
     * <li>China mainland SMS templates and international/Hong Kong (China), Macao (China), and Taiwan (China) SMS templates are not interchangeable. Apply for templates based on your business scenarios.</li>
     * <li>Only users that have completed verify your identity - Enterprise account can apply for promotional SMS and international/Hong Kong (China), Macao (China), and Taiwan (China) messages. For differences between individual and enterprise user privileges, see <a href="https://help.aliyun.com/document_detail/55324.html">Usage notes</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>An SMS template defines the content that recipients receive, including variables and template body. You can apply for verification code, notification, or promotional SMS templates based on your business needs. SMS messages can be sent only after the template is approved.</p>
     * 
     * @param tmpReq CreateSmsTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSmsTemplateResponse
     */
    public CreateSmsTemplateResponse createSmsTemplateWithOptions(CreateSmsTemplateRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateSmsTemplateShrinkRequest request = new CreateSmsTemplateShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.moreData)) {
            request.moreDataShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.moreData, "MoreData", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.applySceneContent)) {
            query.put("ApplySceneContent", request.applySceneContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.intlType)) {
            query.put("IntlType", request.intlType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.moreDataShrink)) {
            query.put("MoreData", request.moreDataShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.relatedSignName)) {
            query.put("RelatedSignName", request.relatedSignName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.saleSkuCode)) {
            query.put("SaleSkuCode", request.saleSkuCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateContent)) {
            query.put("TemplateContent", request.templateContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateName)) {
            query.put("TemplateName", request.templateName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateRule)) {
            query.put("TemplateRule", request.templateRule);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateType)) {
            query.put("TemplateType", request.templateType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trafficDriving)) {
            query.put("TrafficDriving", request.trafficDriving);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSmsTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSmsTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating signature and template operations for Short Message Service</a>.</li>
     * <li>When applying for SMS templates through the API, allow at least 30 seconds between consecutive requests.</li>
     * <li>Templates applied through the API are synchronized to the Short Message Service console in synchronization. For console-based operations on templates, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>. For related operations on templates in the console, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * <li>After you submit a template application, you can call the <a href="https://help.aliyun.com/document_detail/2807433.html">GetSmsTemplate</a> operation to query the template review status and details. You can also <a href="https://help.aliyun.com/document_detail/101508.html">configure receipt messages</a> and use <a href="https://help.aliyun.com/document_detail/120999.html">TemplateSmsReport</a> to obtain the template review status.</li>
     * <li>China mainland SMS templates and international/Hong Kong (China), Macao (China), and Taiwan (China) SMS templates are not interchangeable. Apply for templates based on your business scenarios.</li>
     * <li>Only users that have completed verify your identity - Enterprise account can apply for promotional SMS and international/Hong Kong (China), Macao (China), and Taiwan (China) messages. For differences between individual and enterprise user privileges, see <a href="https://help.aliyun.com/document_detail/55324.html">Usage notes</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>An SMS template defines the content that recipients receive, including variables and template body. You can apply for verification code, notification, or promotional SMS templates based on your business needs. SMS messages can be sent only after the template is approved.</p>
     * 
     * @param request CreateSmsTemplateRequest
     * @return CreateSmsTemplateResponse
     */
    public CreateSmsTemplateResponse createSmsTemplate(CreateSmsTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSmsTemplateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The trademark must be searchable on the China Trademark Office website of the National Intellectual Property Administration, and the trademark owner must match the enterprise name.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a trademark entity. Scenarios: Upload trademark information when the signature source is set to trademark.</p>
     * 
     * @param request CreateSmsTrademarkRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateSmsTrademarkResponse
     */
    public CreateSmsTrademarkResponse createSmsTrademarkWithOptions(CreateSmsTrademarkRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.trademarkApplicantName)) {
            query.put("TrademarkApplicantName", request.trademarkApplicantName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trademarkEffExpDate)) {
            query.put("TrademarkEffExpDate", request.trademarkEffExpDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trademarkName)) {
            query.put("TrademarkName", request.trademarkName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trademarkPic)) {
            query.put("TrademarkPic", request.trademarkPic);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trademarkRegistrationNumber)) {
            query.put("TrademarkRegistrationNumber", request.trademarkRegistrationNumber);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateSmsTrademark"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateSmsTrademarkResponse());
    }

    /**
     * <b>description</b> :
     * <p>The trademark must be searchable on the China Trademark Office website of the National Intellectual Property Administration, and the trademark owner must match the enterprise name.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a trademark entity. Scenarios: Upload trademark information when the signature source is set to trademark.</p>
     * 
     * @param request CreateSmsTrademarkRequest
     * @return CreateSmsTrademarkResponse
     */
    public CreateSmsTrademarkResponse createSmsTrademark(CreateSmsTrademarkRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createSmsTrademarkWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>删除验证码签名</p>
     * 
     * @param request DeleteExtCodeSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteExtCodeSignResponse
     */
    public DeleteExtCodeSignResponse deleteExtCodeSignWithOptions(DeleteExtCodeSignRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.extCode)) {
            query.put("ExtCode", request.extCode);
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

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteExtCodeSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteExtCodeSignResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>删除验证码签名</p>
     * 
     * @param request DeleteExtCodeSignRequest
     * @return DeleteExtCodeSignResponse
     */
    public DeleteExtCodeSignResponse deleteExtCodeSign(DeleteExtCodeSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteExtCodeSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>You have uploaded a 5G message asset by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Synchronously marks the asset as deleted and asynchronously triggers the vendor to clean up files.</li>
     * <li>Deleted assets cannot be recovered. If you attempt to delete an already deleted asset, an error is returned.</li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the call fails, Success returns false and Code returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter verification failed. The specific error message is returned in Message.</li>
     * <li><strong>ASSET_NOT_FOUND</strong>: The asset does not exist.</li>
     * <li><strong>ASSET_ALREADY_DELETED</strong>: The asset is already deleted.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system error occurred.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The queries per second (QPS) limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls within the limit.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a 5G message asset.</p>
     * 
     * @param request DeleteRCSAssetRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteRCSAssetResponse
     */
    public DeleteRCSAssetResponse deleteRCSAssetWithOptions(DeleteRCSAssetRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.assetCode)) {
            query.put("AssetCode", request.assetCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteRCSAsset"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteRCSAssetResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>You have uploaded a 5G message asset by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Synchronously marks the asset as deleted and asynchronously triggers the vendor to clean up files.</li>
     * <li>Deleted assets cannot be recovered. If you attempt to delete an already deleted asset, an error is returned.</li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the call fails, Success returns false and Code returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter verification failed. The specific error message is returned in Message.</li>
     * <li><strong>ASSET_NOT_FOUND</strong>: The asset does not exist.</li>
     * <li><strong>ASSET_ALREADY_DELETED</strong>: The asset is already deleted.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system error occurred.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The queries per second (QPS) limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls within the limit.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a 5G message asset.</p>
     * 
     * @param request DeleteRCSAssetRequest
     * @return DeleteRCSAssetResponse
     */
    public DeleteRCSAssetResponse deleteRCSAsset(DeleteRCSAssetRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteRCSAssetWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Short Message Service (SMS) does not currently support this operation.</p>
     * </blockquote>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 100 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a short URL. After deletion, the short URL becomes unusable and cannot be restored to the original URL.</p>
     * 
     * @param request DeleteShortUrlRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteShortUrlResponse
     */
    public DeleteShortUrlResponse deleteShortUrlWithOptions(DeleteShortUrlRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.sourceUrl)) {
            body.put("SourceUrl", request.sourceUrl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteShortUrl"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteShortUrlResponse());
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Short Message Service (SMS) does not currently support this operation.</p>
     * </blockquote>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 100 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a short URL. After deletion, the short URL becomes unusable and cannot be restored to the original URL.</p>
     * 
     * @param request DeleteShortUrlRequest
     * @return DeleteShortUrlResponse
     */
    public DeleteShortUrlResponse deleteShortUrl(DeleteShortUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteShortUrlWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Warning: A deleted qualification cannot be recovered and cannot be selected when you apply for signatures later. Proceed with caution.</p>
     * </blockquote>
     * <ul>
     * <li>Qualifications under review cannot be modified or deleted. You can withdraw the application on the Short Message Service <a href="https://dysms.console.aliyun.com/domestic/text/qualification">console</a> before performing the operation.</li>
     * <li>An approved qualification that is already bound to a signature cannot be deleted.</li>
     * <li>A rejected qualification can be resubmitted for review after you <a href="~~UpdateSmsQualification~~">update the qualification information</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes an SMS qualification that is no longer needed.</p>
     * 
     * @param request DeleteSmsQualificationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSmsQualificationResponse
     */
    public DeleteSmsQualificationResponse deleteSmsQualificationWithOptions(DeleteSmsQualificationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.orderId)) {
            query.put("OrderId", request.orderId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualificationGroupId)) {
            query.put("QualificationGroupId", request.qualificationGroupId);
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
            new TeaPair("action", "DeleteSmsQualification"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSmsQualificationResponse());
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Warning: A deleted qualification cannot be recovered and cannot be selected when you apply for signatures later. Proceed with caution.</p>
     * </blockquote>
     * <ul>
     * <li>Qualifications under review cannot be modified or deleted. You can withdraw the application on the Short Message Service <a href="https://dysms.console.aliyun.com/domestic/text/qualification">console</a> before performing the operation.</li>
     * <li>An approved qualification that is already bound to a signature cannot be deleted.</li>
     * <li>A rejected qualification can be resubmitted for review after you <a href="~~UpdateSmsQualification~~">update the qualification information</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes an SMS qualification that is no longer needed.</p>
     * 
     * @param request DeleteSmsQualificationRequest
     * @return DeleteSmsQualificationResponse
     */
    public DeleteSmsQualificationResponse deleteSmsQualification(DeleteSmsQualificationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteSmsQualificationWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can delete signatures that have been withdrawn, failed the review, or passed the review. Signatures that are under review cannot be deleted.</li>
     * <li>Deleted SMS signatures cannot be recovered, and the deleted signature can no longer be used to send messages. Proceed with caution.</li>
     * <li>Signature deletions performed through this API are subject to synchronization with the China Short Message Service console. For related operations on templates in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes an SMS signature that is no longer needed.</p>
     * 
     * @param request DeleteSmsSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSmsSignResponse
     */
    public DeleteSmsSignResponse deleteSmsSignWithOptions(DeleteSmsSignRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSmsSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSmsSignResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can delete signatures that have been withdrawn, failed the review, or passed the review. Signatures that are under review cannot be deleted.</li>
     * <li>Deleted SMS signatures cannot be recovered, and the deleted signature can no longer be used to send messages. Proceed with caution.</li>
     * <li>Signature deletions performed through this API are subject to synchronization with the China Short Message Service console. For related operations on templates in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes an SMS signature that is no longer needed.</p>
     * 
     * @param request DeleteSmsSignRequest
     * @return DeleteSmsSignResponse
     */
    public DeleteSmsSignResponse deleteSmsSign(DeleteSmsSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteSmsSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can delete templates that are withdrawn, rejected, or approved. Templates that are under review cannot be deleted.</li>
     * <li>Deleted SMS templates cannot be recovered, and the deleted template can no longer be used to send messages. Proceed with caution.</li>
     * <li>Deleting a template through this API operation is synchronized to the Short Message Service (SMS) console. For information about template-related operations in the console, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this API is 1,000 calls per second. If this limit is exceeded, throttling is triggered, which may affect your business. Call this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an SMS template that is no longer needed.</p>
     * 
     * @param request DeleteSmsTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteSmsTemplateResponse
     */
    public DeleteSmsTemplateResponse deleteSmsTemplateWithOptions(DeleteSmsTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteSmsTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteSmsTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can delete templates that are withdrawn, rejected, or approved. Templates that are under review cannot be deleted.</li>
     * <li>Deleted SMS templates cannot be recovered, and the deleted template can no longer be used to send messages. Proceed with caution.</li>
     * <li>Deleting a template through this API operation is synchronized to the Short Message Service (SMS) console. For information about template-related operations in the console, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this API is 1,000 calls per second. If this limit is exceeded, throttling is triggered, which may affect your business. Call this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an SMS template that is no longer needed.</p>
     * 
     * @param request DeleteSmsTemplateRequest
     * @return DeleteSmsTemplateResponse
     */
    public DeleteSmsTemplateResponse deleteSmsTemplate(DeleteSmsTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteSmsTemplateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates signatures from a template. After the dissociation, the SMS service specifications associated with the signatures no longer apply when the template is used to send messages.</p>
     * 
     * @param request DeleteTemplateSignRelRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteTemplateSignRelResponse
     */
    public DeleteTemplateSignRelResponse deleteTemplateSignRelWithOptions(DeleteTemplateSignRelRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.signNames)) {
            query.put("SignNames", request.signNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteTemplateSignRel"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteTemplateSignRelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Dissociates signatures from a template. After the dissociation, the SMS service specifications associated with the signatures no longer apply when the template is used to send messages.</p>
     * 
     * @param request DeleteTemplateSignRelRequest
     * @return DeleteTemplateSignRelResponse
     */
    public DeleteTemplateSignRelResponse deleteTemplateSignRel(DeleteTemplateSignRelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteTemplateSignRelWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the sending records and sending status of card SMS messages for a single phone number.</p>
     * 
     * @param request GetCardSmsDetailsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCardSmsDetailsResponse
     */
    public GetCardSmsDetailsResponse getCardSmsDetailsWithOptions(GetCardSmsDetailsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizCardId)) {
            query.put("BizCardId", request.bizCardId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizDigitId)) {
            query.put("BizDigitId", request.bizDigitId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bizSmsId)) {
            query.put("BizSmsId", request.bizSmsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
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

        if (!com.aliyun.teautil.Common.isUnset(request.sendDate)) {
            query.put("SendDate", request.sendDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCardSmsDetails"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCardSmsDetailsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the sending records and sending status of card SMS messages for a single phone number.</p>
     * 
     * @param request GetCardSmsDetailsRequest
     * @return GetCardSmsDetailsResponse
     */
    public GetCardSmsDetailsResponse getCardSmsDetails(GetCardSmsDetailsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getCardSmsDetailsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Card messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213273d4Xe6UEu#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <ul>
     * <li>The QPS limit for a single user calling this API operation is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this API operation at a reasonable frequency.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the short link for a card message.</p>
     * 
     * @param request GetCardSmsLinkRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCardSmsLinkResponse
     */
    public GetCardSmsLinkResponse getCardSmsLinkWithOptions(GetCardSmsLinkRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cardCodeType)) {
            query.put("CardCodeType", request.cardCodeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cardLinkType)) {
            query.put("CardLinkType", request.cardLinkType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cardTemplateCode)) {
            query.put("CardTemplateCode", request.cardTemplateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cardTemplateParamJson)) {
            query.put("CardTemplateParamJson", request.cardTemplateParamJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customShortCodeJson)) {
            query.put("CustomShortCodeJson", request.customShortCodeJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.domain)) {
            query.put("Domain", request.domain);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumberJson)) {
            query.put("PhoneNumberJson", request.phoneNumberJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signNameJson)) {
            query.put("SignNameJson", request.signNameJson);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCardSmsLink"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCardSmsLinkResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Card messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213273d4Xe6UEu#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <ul>
     * <li>The QPS limit for a single user calling this API operation is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this API operation at a reasonable frequency.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the short link for a card message.</p>
     * 
     * @param request GetCardSmsLinkRequest
     * @return GetCardSmsLinkResponse
     */
    public GetCardSmsLinkResponse getCardSmsLink(GetCardSmsLinkRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getCardSmsLinkWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 300 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>Converts images and videos uploaded by users to the card message OSS storage into resource data for unified management, and returns resource IDs that users can manage on their own.</p>
     * 
     * @param request GetMediaResourceIdRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMediaResourceIdResponse
     */
    public GetMediaResourceIdResponse getMediaResourceIdWithOptions(GetMediaResourceIdRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.extendInfo)) {
            query.put("ExtendInfo", request.extendInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileSize)) {
            query.put("FileSize", request.fileSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memo)) {
            query.put("Memo", request.memo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossKey)) {
            query.put("OssKey", request.ossKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMediaResourceId"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMediaResourceIdResponse());
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 300 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>Converts images and videos uploaded by users to the card message OSS storage into resource data for unified management, and returns resource IDs that users can manage on their own.</p>
     * 
     * @param request GetMediaResourceIdRequest
     * @return GetMediaResourceIdResponse
     */
    public GetMediaResourceIdResponse getMediaResourceId(GetMediaResourceIdRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getMediaResourceIdWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you invoke API operations related to card text messages, you must activate the card text message feature. Currently, the card text message feature is in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Media assets such as images and videos used in card text message templates can be uploaded to the OSS file system for storage. For file upload operations, refer to <a href="https://help.aliyun.com/document_detail/437303.html">OSS file upload</a>.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <p>The queries per second (QPS) limit for a single user invoking this API operation is 300. If the limit is exceeded, API invocations are throttled, which may affect your services. Invoke the API operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the Object Storage Service (OSS) resource configuration information for card text messages. This configuration information is used for subsequent OSS file upload operations.</p>
     * 
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOSSInfoForCardTemplateResponse
     */
    public GetOSSInfoForCardTemplateResponse getOSSInfoForCardTemplateWithOptions(com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOSSInfoForCardTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOSSInfoForCardTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you invoke API operations related to card text messages, you must activate the card text message feature. Currently, the card text message feature is in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Media assets such as images and videos used in card text message templates can be uploaded to the OSS file system for storage. For file upload operations, refer to <a href="https://help.aliyun.com/document_detail/437303.html">OSS file upload</a>.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <p>The queries per second (QPS) limit for a single user invoking this API operation is 300. If the limit is exceeded, API invocations are throttled, which may affect your services. Invoke the API operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the Object Storage Service (OSS) resource configuration information for card text messages. This configuration information is used for subsequent OSS file upload operations.</p>
     * @return GetOSSInfoForCardTemplateResponse
     */
    public GetOSSInfoForCardTemplateResponse getOSSInfoForCardTemplate() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOSSInfoForCardTemplateWithOptions(runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>When you create a signature or template, you can upload materials such as login page screenshots with links, backend page screenshots, software copyright certificates, and supplementary agreements. These materials help reviewers understand your business details. If you have multiple materials, you can combine them into a single file. Supported formats include png, jpg, jpeg, doc, docx, and pdf.</li>
     * <li>Additional materials required for creating a signature or template can be uploaded to the OSS file system for storage. For file upload operations, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload files to OSS</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the OSS resource configuration information that is used for subsequent OSS file upload operations.</p>
     * 
     * @param request GetOSSInfoForUploadFileRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOSSInfoForUploadFileResponse
     */
    public GetOSSInfoForUploadFileResponse getOSSInfoForUploadFileWithOptions(GetOSSInfoForUploadFileRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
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
            new TeaPair("action", "GetOSSInfoForUploadFile"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOSSInfoForUploadFileResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>When you create a signature or template, you can upload materials such as login page screenshots with links, backend page screenshots, software copyright certificates, and supplementary agreements. These materials help reviewers understand your business details. If you have multiple materials, you can combine them into a single file. Supported formats include png, jpg, jpeg, doc, docx, and pdf.</li>
     * <li>Additional materials required for creating a signature or template can be uploaded to the OSS file system for storage. For file upload operations, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload files to OSS</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the OSS resource configuration information that is used for subsequent OSS file upload operations.</p>
     * 
     * @param request GetOSSInfoForUploadFileRequest
     * @return GetOSSInfoForUploadFileResponse
     */
    public GetOSSInfoForUploadFileResponse getOSSInfoForUploadFile(GetOSSInfoForUploadFileRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOSSInfoForUploadFileWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>When you apply for a qualification or signature, if the purpose is for other use or involves a third party, you must provide an <a href="https://help.aliyun.com/document_detail/56741.html">authorization letter</a>.</li>
     * <li>After you use this API to obtain the OSS resource configuration information, upload the related qualification materials through OSS. For more information, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload files through OSS</a>.</li>
     * <li>The names of files to be uploaded cannot contain Chinese characters or special symbols.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Obtains the OSS resource configuration information for qualification materials. This configuration information will be used for subsequent uploads of qualification files such as authorization letters and enterprise certificates.</p>
     * 
     * @param request GetQualificationOssInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetQualificationOssInfoResponse
     */
    public GetQualificationOssInfoResponse getQualificationOssInfoWithOptions(GetQualificationOssInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizType)) {
            query.put("BizType", request.bizType);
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
            new TeaPair("action", "GetQualificationOssInfo"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetQualificationOssInfoResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>When you apply for a qualification or signature, if the purpose is for other use or involves a third party, you must provide an <a href="https://help.aliyun.com/document_detail/56741.html">authorization letter</a>.</li>
     * <li>After you use this API to obtain the OSS resource configuration information, upload the related qualification materials through OSS. For more information, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload files through OSS</a>.</li>
     * <li>The names of files to be uploaded cannot contain Chinese characters or special symbols.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Obtains the OSS resource configuration information for qualification materials. This configuration information will be used for subsequent uploads of qualification files such as authorization letters and enterprise certificates.</p>
     * 
     * @param request GetQualificationOssInfoRequest
     * @return GetQualificationOssInfoResponse
     */
    public GetQualificationOssInfoResponse getQualificationOssInfo(GetQualificationOssInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getQualificationOssInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</p>
     * <h2>Operation description</h2>
     * <p>Queries the complete information of a signature by signature name, including Chatbot information, service information, registration results, and listing results.</p>
     * <h2>Rate limit</h2>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a 5G message signature.</p>
     * 
     * @param request GetRCSSignatureRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRCSSignatureResponse
     */
    public GetRCSSignatureResponse getRCSSignatureWithOptions(GetRCSSignatureRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRCSSignature"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRCSSignatureResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</p>
     * <h2>Operation description</h2>
     * <p>Queries the complete information of a signature by signature name, including Chatbot information, service information, registration results, and listing results.</p>
     * <h2>Rate limit</h2>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a 5G message signature.</p>
     * 
     * @param request GetRCSSignatureRequest
     * @return GetRCSSignatureResponse
     */
    public GetRCSSignatureResponse getRCSSignature(GetRCSSignatureRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getRCSSignatureWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the OSS information for OCR.</p>
     * 
     * @param request GetSmsOcrOssInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSmsOcrOssInfoResponse
     */
    public GetSmsOcrOssInfoResponse getSmsOcrOssInfoWithOptions(GetSmsOcrOssInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.taskType)) {
            query.put("TaskType", request.taskType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSmsOcrOssInfo"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSmsOcrOssInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the OSS information for OCR.</p>
     * 
     * @param request GetSmsOcrOssInfoRequest
     * @return GetSmsOcrOssInfoResponse
     */
    public GetSmsOcrOssInfoResponse getSmsOcrOssInfo(GetSmsOcrOssInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSmsOcrOssInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can query only the information of signatures that are <strong>created for the first time</strong> or <strong>most recently approved</strong>.</li>
     * <li>For more information about the changes to the new and original API operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating the signature and template API operations of Short Message Service</a>.</li>
     * <li>Review duration: In most cases, Alibaba Cloud completes the review within 2 hours after a signature is submitted. Review working hours are 09:00 to 19:00 from Monday to Sunday. The review time is extended for statutory holidays.</li>
     * <li>If a signature fails the review, the reason for the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling text message review failures</a>, call the <a href="https://help.aliyun.com/document_detail/2807428.html">UpdateSmsSign</a> operation, or modify the unapproved text message signature on the <a href="https://dysms.console.aliyun.com/domestic/text/sign">Signature Management</a> page.</li>
     * <li>You can call the <a href="~~QuerySmsSignList~~">QuerySmsSignList</a> operation to query all signatures under your account, including the signature review status, signature type, and signature name.</li>
     * <li>The queries per second (QPS) limit for a single user on this operation is 150. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable frequency.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the review details of a text message signature after the application is submitted.</p>
     * 
     * @param request GetSmsSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSmsSignResponse
     */
    public GetSmsSignResponse getSmsSignWithOptions(GetSmsSignRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSmsSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSmsSignResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can query only the information of signatures that are <strong>created for the first time</strong> or <strong>most recently approved</strong>.</li>
     * <li>For more information about the changes to the new and original API operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating the signature and template API operations of Short Message Service</a>.</li>
     * <li>Review duration: In most cases, Alibaba Cloud completes the review within 2 hours after a signature is submitted. Review working hours are 09:00 to 19:00 from Monday to Sunday. The review time is extended for statutory holidays.</li>
     * <li>If a signature fails the review, the reason for the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling text message review failures</a>, call the <a href="https://help.aliyun.com/document_detail/2807428.html">UpdateSmsSign</a> operation, or modify the unapproved text message signature on the <a href="https://dysms.console.aliyun.com/domestic/text/sign">Signature Management</a> page.</li>
     * <li>You can call the <a href="~~QuerySmsSignList~~">QuerySmsSignList</a> operation to query all signatures under your account, including the signature review status, signature type, and signature name.</li>
     * <li>The queries per second (QPS) limit for a single user on this operation is 150. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable frequency.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the review details of a text message signature after the application is submitted.</p>
     * 
     * @param request GetSmsSignRequest
     * @return GetSmsSignResponse
     */
    public GetSmsSignResponse getSmsSign(GetSmsSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSmsSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating signature and template operations for Short Message Service</a>.</li>
     * <li>Review time: In most cases, Alibaba Cloud completes the review within 2 hours after the template is submitted. The review working hours are 09:00 to 19:00 from Monday to Sunday, and the review time is extended for statutory holidays.</li>
     * <li>If the template fails the review, the reason for the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, call the <a href="~~UpdateSmsTemplate~~">UpdateSmsTemplate</a> operation, or modify the message template on the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page.</li>
     * <li>This operation queries the review details of a single template by template code. You can call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsTemplateList</a> operation to query the details of all templates under your current account.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the review details of a message template to check the review status after the template is submitted.</p>
     * 
     * @param request GetSmsTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSmsTemplateResponse
     */
    public GetSmsTemplateResponse getSmsTemplateWithOptions(GetSmsTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSmsTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSmsTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating signature and template operations for Short Message Service</a>.</li>
     * <li>Review time: In most cases, Alibaba Cloud completes the review within 2 hours after the template is submitted. The review working hours are 09:00 to 19:00 from Monday to Sunday, and the review time is extended for statutory holidays.</li>
     * <li>If the template fails the review, the reason for the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, call the <a href="~~UpdateSmsTemplate~~">UpdateSmsTemplate</a> operation, or modify the message template on the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page.</li>
     * <li>This operation queries the review details of a single template by template code. You can call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsTemplateList</a> operation to query the details of all templates under your current account.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the review details of a message template to check the review status after the template is submitted.</p>
     * 
     * @param request GetSmsTemplateRequest
     * @return GetSmsTemplateResponse
     */
    public GetSmsTemplateResponse getSmsTemplate(GetSmsTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSmsTemplateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a template list (new operation).</p>
     * 
     * @param tmpReq GetSmsTemplateListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSmsTemplateListResponse
     */
    public GetSmsTemplateListResponse getSmsTemplateListWithOptions(GetSmsTemplateListRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetSmsTemplateListShrinkRequest request = new GetSmsTemplateListShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.usableStateList)) {
            request.usableStateListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.usableStateList, "UsableStateList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.auditStatus)) {
            query.put("AuditStatus", request.auditStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("PageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateName)) {
            query.put("TemplateName", request.templateName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateTag)) {
            query.put("TemplateTag", request.templateTag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateType)) {
            query.put("TemplateType", request.templateType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.usableStateListShrink)) {
            query.put("UsableStateList", request.usableStateListShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSmsTemplateList"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSmsTemplateListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a template list (new operation).</p>
     * 
     * @param request GetSmsTemplateListRequest
     * @return GetSmsTemplateListResponse
     */
    public GetSmsTemplateListResponse getSmsTemplateList(GetSmsTemplateListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSmsTemplateListWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can log on to the Short Message Service (SMS) console and go to the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page to filter SMS templates that are bound to tag key-value pairs, or click <strong>Details</strong> in the Actions column to view the tags that are bound to the current template.</p>
     * <h3>QPS limit</h3>
     * <p>The per-user QPS limit of this operation is 50 calls per second. If the limit is exceeded, API calls will be throttled, which may affect your business. Call this operation properly.</p>
     * 
     * <b>summary</b> : 
     * <p>Tags are markers that you add to templates. Each tag consists of a key-value pair (Key-Value). You can query the template codes bound to a tag key-value pair, or query all tags bound to a specific template.</p>
     * 
     * @param request ListTagResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResourcesWithOptions(ListTagResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prodCode)) {
            query.put("ProdCode", request.prodCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTagResources"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTagResourcesResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can log on to the Short Message Service (SMS) console and go to the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page to filter SMS templates that are bound to tag key-value pairs, or click <strong>Details</strong> in the Actions column to view the tags that are bound to the current template.</p>
     * <h3>QPS limit</h3>
     * <p>The per-user QPS limit of this operation is 50 calls per second. If the limit is exceeded, API calls will be throttled, which may affect your business. Call this operation properly.</p>
     * 
     * <b>summary</b> : 
     * <p>Tags are markers that you add to templates. Each tag consists of a key-value pair (Key-Value). You can query the template codes bound to a tag key-value pair, or query all tags bound to a specific template.</p>
     * 
     * @param request ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResources(ListTagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listTagResourcesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and the <a href="https://help.aliyun.com/document_detail/2806975.html">relevant requirements</a> of carriers, Alibaba Cloud has upgraded the features of signature-related API operations. To improve the review efficiency and approval rate of your signatures, use the new <a href="https://help.aliyun.com/document_detail/2807428.html">UpdateSmsSign - Update SMS signature</a> API operation.</li>
     * <li>You can only modify signatures that have failed the review. For more information, see <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>. After you invoke this API operation to modify a signature, an autocommit is triggered to commit the signature for review, and the signature enters the pending review state.</li>
     * <li>Signature modifications made by invoking this API operation undergo synchronization to the Short Message Service console. For related operations on signatures in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @param request ModifySmsSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifySmsSignResponse
     */
    public ModifySmsSignResponse modifySmsSignWithOptions(ModifySmsSignRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signSource)) {
            query.put("SignSource", request.signSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signType)) {
            query.put("SignType", request.signType);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.signFileList)) {
            body.put("SignFileList", request.signFileList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifySmsSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifySmsSignResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and the <a href="https://help.aliyun.com/document_detail/2806975.html">relevant requirements</a> of carriers, Alibaba Cloud has upgraded the features of signature-related API operations. To improve the review efficiency and approval rate of your signatures, use the new <a href="https://help.aliyun.com/document_detail/2807428.html">UpdateSmsSign - Update SMS signature</a> API operation.</li>
     * <li>You can only modify signatures that have failed the review. For more information, see <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>. After you invoke this API operation to modify a signature, an autocommit is triggered to commit the signature for review, and the signature enters the pending review state.</li>
     * <li>Signature modifications made by invoking this API operation undergo synchronization to the Short Message Service console. For related operations on signatures in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @param request ModifySmsSignRequest
     * @return ModifySmsSignResponse
     */
    public ModifySmsSignResponse modifySmsSign(ModifySmsSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifySmsSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and the <a href="https://help.aliyun.com/document_detail/2806975.html">relevant requirements</a> of telecom carriers, Alibaba Cloud has upgraded the features of template-related API operations. To improve the review efficiency and approval rate of your templates, use the new <a href="https://help.aliyun.com/document_detail/2807432.html">UpdateSmsTemplate - Modify SMS templates</a> API operation.</li>
     * <li>You can only modify templates that failed the review. For more information, see <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>. After modifying the template by calling this API operation, resubmit it for review.</li>
     * <li>Template modifications made through API operations are synchronized to the Short Message Service console. For related operations on templates in the console, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @deprecated OpenAPI ModifySmsTemplate is deprecated, please use Dysmsapi::2017-05-25::UpdateSmsTemplate instead.
     * 
     * @param request ModifySmsTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifySmsTemplateResponse
     */
    @Deprecated
    // Deprecated
    public ModifySmsTemplateResponse modifySmsTemplateWithOptions(ModifySmsTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateContent)) {
            query.put("TemplateContent", request.templateContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateName)) {
            query.put("TemplateName", request.templateName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateType)) {
            query.put("TemplateType", request.templateType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifySmsTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifySmsTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and the <a href="https://help.aliyun.com/document_detail/2806975.html">relevant requirements</a> of telecom carriers, Alibaba Cloud has upgraded the features of template-related API operations. To improve the review efficiency and approval rate of your templates, use the new <a href="https://help.aliyun.com/document_detail/2807432.html">UpdateSmsTemplate - Modify SMS templates</a> API operation.</li>
     * <li>You can only modify templates that failed the review. For more information, see <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>. After modifying the template by calling this API operation, resubmit it for review.</li>
     * <li>Template modifications made through API operations are synchronized to the Short Message Service console. For related operations on templates in the console, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 1,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @deprecated OpenAPI ModifySmsTemplate is deprecated, please use Dysmsapi::2017-05-25::UpdateSmsTemplate instead.
     * 
     * @param request ModifySmsTemplateRequest
     * @return ModifySmsTemplateResponse
     */
    @Deprecated
    // Deprecated
    public ModifySmsTemplateResponse modifySmsTemplate(ModifySmsTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifySmsTemplateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Alibaba Cloud accounts that have not activated the card message service cannot call this API.</li>
     * <li>The card message service is currently in an internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or <a href="https://help.aliyun.com/document_detail/464625.html">contact Alibaba Cloud pre-sales consulting</a>.</li>
     * <li>You can also log on to the console and go to the <a href="https://dysms.console.aliyun.com/domestic/card">China Card Messages</a> page to view the review status of card message templates on the Template Management tab.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this API is 300 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this API appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the review status of a card message template and returns review information from mobile phone manufacturers.</p>
     * 
     * @param request QueryCardSmsTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryCardSmsTemplateResponse
     */
    public QueryCardSmsTemplateResponse queryCardSmsTemplateWithOptions(QueryCardSmsTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryCardSmsTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryCardSmsTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Alibaba Cloud accounts that have not activated the card message service cannot call this API.</li>
     * <li>The card message service is currently in an internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or <a href="https://help.aliyun.com/document_detail/464625.html">contact Alibaba Cloud pre-sales consulting</a>.</li>
     * <li>You can also log on to the console and go to the <a href="https://dysms.console.aliyun.com/domestic/card">China Card Messages</a> page to view the review status of card message templates on the Template Management tab.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this API is 300 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this API appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the review status of a card message template and returns review information from mobile phone manufacturers.</p>
     * 
     * @param request QueryCardSmsTemplateRequest
     * @return QueryCardSmsTemplateResponse
     */
    public QueryCardSmsTemplateResponse queryCardSmsTemplate(QueryCardSmsTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryCardSmsTemplateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit on this operation is 300 calls per second per user. If the number of calls per second exceeds the limit, throttling is triggered. This may affect your business. Call this operation at a reasonable pace.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the parsing data of a specified card SMS template. The parsing data includes the number of successful SMS parsing receipts, the number of message exposures, and the number of message clicks.</p>
     * 
     * @param request QueryCardSmsTemplateReportRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryCardSmsTemplateReportResponse
     */
    public QueryCardSmsTemplateReportResponse queryCardSmsTemplateReportWithOptions(QueryCardSmsTemplateReportRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCodes)) {
            query.put("TemplateCodes", request.templateCodes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryCardSmsTemplateReport"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryCardSmsTemplateReportResponse());
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit on this operation is 300 calls per second per user. If the number of calls per second exceeds the limit, throttling is triggered. This may affect your business. Call this operation at a reasonable pace.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the parsing data of a specified card SMS template. The parsing data includes the number of successful SMS parsing receipts, the number of message exposures, and the number of message clicks.</p>
     * 
     * @param request QueryCardSmsTemplateReportRequest
     * @return QueryCardSmsTemplateReportResponse
     */
    public QueryCardSmsTemplateReportResponse queryCardSmsTemplateReport(QueryCardSmsTemplateReportRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryCardSmsTemplateReportWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Query scope: Only digital SMS signatures applied for under the current Alibaba Cloud account can be queried.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the name of an approved digital SMS signature.</p>
     * 
     * @param request QueryDigitalSignByNameRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryDigitalSignByNameResponse
     */
    public QueryDigitalSignByNameResponse queryDigitalSignByNameWithOptions(QueryDigitalSignByNameRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryDigitalSignByName"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryDigitalSignByNameResponse());
    }

    /**
     * <b>description</b> :
     * <p>Query scope: Only digital SMS signatures applied for under the current Alibaba Cloud account can be queried.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the name of an approved digital SMS signature.</p>
     * 
     * @param request QueryDigitalSignByNameRequest
     * @return QueryDigitalSignByNameResponse
     */
    public QueryDigitalSignByNameResponse queryDigitalSignByName(QueryDigitalSignByNameRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryDigitalSignByNameWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>查询验证码签名</p>
     * 
     * @param request QueryExtCodeSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryExtCodeSignResponse
     */
    public QueryExtCodeSignResponse queryExtCodeSignWithOptions(QueryExtCodeSignRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.extCode)) {
            query.put("ExtCode", request.extCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryExtCodeSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryExtCodeSignResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>查询验证码签名</p>
     * 
     * @param request QueryExtCodeSignRequest
     * @return QueryExtCodeSignResponse
     */
    public QueryExtCodeSignResponse queryExtCodeSign(QueryExtCodeSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryExtCodeSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Alibaba Cloud accounts that have not activated the card SMS service cannot call this API operation.</li>
     * <li>Card SMS is currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or <a href="https://help.aliyun.com/document_detail/464625.html">contact Alibaba Cloud pre-sales consulting</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries whether phone numbers support card SMS.</p>
     * 
     * @param tmpReq QueryMobilesCardSupportRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryMobilesCardSupportResponse
     */
    public QueryMobilesCardSupportResponse queryMobilesCardSupportWithOptions(QueryMobilesCardSupportRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QueryMobilesCardSupportShrinkRequest request = new QueryMobilesCardSupportShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.mobiles)) {
            request.mobilesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.mobiles, "Mobiles", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.encryptType)) {
            query.put("EncryptType", request.encryptType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mobilesShrink)) {
            query.put("Mobiles", request.mobilesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryMobilesCardSupport"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryMobilesCardSupportResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Alibaba Cloud accounts that have not activated the card SMS service cannot call this API operation.</li>
     * <li>Card SMS is currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or <a href="https://help.aliyun.com/document_detail/464625.html">contact Alibaba Cloud pre-sales consulting</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries whether phone numbers support card SMS.</p>
     * 
     * @param request QueryMobilesCardSupportRequest
     * @return QueryMobilesCardSupportResponse
     */
    public QueryMobilesCardSupportResponse queryMobilesCardSupport(QueryMobilesCardSupportRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryMobilesCardSupportWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>点击明细查询</p>
     * 
     * @param request QueryPageSmartShortUrlLogRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryPageSmartShortUrlLogResponse
     */
    public QueryPageSmartShortUrlLogResponse queryPageSmartShortUrlLogWithOptions(QueryPageSmartShortUrlLogRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.createDateEnd)) {
            query.put("CreateDateEnd", request.createDateEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createDateStart)) {
            query.put("CreateDateStart", request.createDateStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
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

        if (!com.aliyun.teautil.Common.isUnset(request.shortUrl)) {
            query.put("ShortUrl", request.shortUrl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryPageSmartShortUrlLog"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryPageSmartShortUrlLogResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>点击明细查询</p>
     * 
     * @param request QueryPageSmartShortUrlLogRequest
     * @return QueryPageSmartShortUrlLogResponse
     */
    public QueryPageSmartShortUrlLogResponse queryPageSmartShortUrlLog(QueryPageSmartShortUrlLogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryPageSmartShortUrlLogWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>You have uploaded a 5G message asset by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
     * <h3>Operation description</h3>
     * <ul>
     * <li>Returns basic asset information, including the file type, file size, download URL, and expiration status. The file size is in kB.</li>
     * <li>Returns a list of review statuses aggregated by carrier and product type. Review failure information is returned only when the review fails.</li>
     * <li>The download URLs for asset files and thumbnails include signatures and expiration times. Use them promptly.</li>
     * </ul>
     * <h3>Asset validity period and limits</h3>
     * <ul>
     * <li>If an asset is not used for more than one month, it changes to the expired status. Expired assets do not count toward the asset quantity or storage capacity quota.</li>
     * <li>Assets under a single signature are subject to the following limits:<ul>
     * <li>The total number of assets cannot exceed 100.</li>
     * <li>The total size of assets cannot exceed 450 MB.</li>
     * </ul>
     * </li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the invocation fails, Success returns false and Code returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter validation failed. The specific validation error message is returned in Message.</li>
     * <li><strong>ASSET_NOT_FOUND</strong>: The asset does not exist.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system error occurred.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API call is throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a single 5G message asset.</p>
     * 
     * @param request QueryRCSAssetDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryRCSAssetDetailResponse
     */
    public QueryRCSAssetDetailResponse queryRCSAssetDetailWithOptions(QueryRCSAssetDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.assetCode)) {
            query.put("AssetCode", request.assetCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryRCSAssetDetail"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryRCSAssetDetailResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>You have uploaded a 5G message asset by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
     * <h3>Operation description</h3>
     * <ul>
     * <li>Returns basic asset information, including the file type, file size, download URL, and expiration status. The file size is in kB.</li>
     * <li>Returns a list of review statuses aggregated by carrier and product type. Review failure information is returned only when the review fails.</li>
     * <li>The download URLs for asset files and thumbnails include signatures and expiration times. Use them promptly.</li>
     * </ul>
     * <h3>Asset validity period and limits</h3>
     * <ul>
     * <li>If an asset is not used for more than one month, it changes to the expired status. Expired assets do not count toward the asset quantity or storage capacity quota.</li>
     * <li>Assets under a single signature are subject to the following limits:<ul>
     * <li>The total number of assets cannot exceed 100.</li>
     * <li>The total size of assets cannot exceed 450 MB.</li>
     * </ul>
     * </li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the invocation fails, Success returns false and Code returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter validation failed. The specific validation error message is returned in Message.</li>
     * <li><strong>ASSET_NOT_FOUND</strong>: The asset does not exist.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system error occurred.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API call is throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a single 5G message asset.</p>
     * 
     * @param request QueryRCSAssetDetailRequest
     * @return QueryRCSAssetDetailResponse
     */
    public QueryRCSAssetDetailResponse queryRCSAssetDetail(QueryRCSAssetDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryRCSAssetDetailWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>You have uploaded 5G message assets by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
     * <h3>Operation description</h3>
     * <ul>
     * <li>This operation performs a paged query of the asset list by signature with paging. It returns the total number of assets, total size, and the review status of each asset with aggregation by carrier and product type. The file size in the list items is in kB.</li>
     * <li>You can filter assets by expiration status. If you do not specify ExpireStatus, all assets are returned.</li>
     * <li>The download URLs for asset files and thumbnails contain signatures and expiration times. Use them promptly.</li>
     * </ul>
     * <h3>Asset validity period and limits</h3>
     * <ul>
     * <li>An asset that has not been used for more than one month becomes expired. Expired assets do not count toward the asset quantity or storage capacity quota.</li>
     * <li>Assets under a single signature are subject to the following limits:<ul>
     * <li>The total number of assets cannot exceed 100.</li>
     * <li>The total size of assets cannot exceed 450 MB.</li>
     * </ul>
     * </li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the invoke fails, Success returns false and Code returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter validation failed. The Message field returns the specific validation error message.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system fault occurred.</li>
     * </ul>
     * <h3>Rate limit</h3>
     * <p>The single-user queries per second (QPS) limit for this operation is 50. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of 5G message assets in batches.</p>
     * 
     * @param request QueryRCSAssetListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryRCSAssetListResponse
     */
    public QueryRCSAssetListResponse queryRCSAssetListWithOptions(QueryRCSAssetListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.assetCode)) {
            query.put("AssetCode", request.assetCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireStatus)) {
            query.put("ExpireStatus", request.expireStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryRCSAssetList"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryRCSAssetListResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>You have uploaded 5G message assets by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
     * <h3>Operation description</h3>
     * <ul>
     * <li>This operation performs a paged query of the asset list by signature with paging. It returns the total number of assets, total size, and the review status of each asset with aggregation by carrier and product type. The file size in the list items is in kB.</li>
     * <li>You can filter assets by expiration status. If you do not specify ExpireStatus, all assets are returned.</li>
     * <li>The download URLs for asset files and thumbnails contain signatures and expiration times. Use them promptly.</li>
     * </ul>
     * <h3>Asset validity period and limits</h3>
     * <ul>
     * <li>An asset that has not been used for more than one month becomes expired. Expired assets do not count toward the asset quantity or storage capacity quota.</li>
     * <li>Assets under a single signature are subject to the following limits:<ul>
     * <li>The total number of assets cannot exceed 100.</li>
     * <li>The total size of assets cannot exceed 450 MB.</li>
     * </ul>
     * </li>
     * </ul>
     * <h3>Error codes</h3>
     * <p>If the invoke fails, Success returns false and Code returns the corresponding error code:</p>
     * <ul>
     * <li><strong>ILLEGAL_PARAM</strong>: Parameter validation failed. The Message field returns the specific validation error message.</li>
     * <li><strong>SYSTEM_ERROR</strong>: A system fault occurred.</li>
     * </ul>
     * <h3>Rate limit</h3>
     * <p>The single-user queries per second (QPS) limit for this operation is 50. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of 5G message assets in batches.</p>
     * 
     * @param request QueryRCSAssetListRequest
     * @return QueryRCSAssetListResponse
     */
    public QueryRCSAssetListResponse queryRCSAssetList(QueryRCSAssetListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryRCSAssetListWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have created a 5G message template by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation.</li>
     * </ul>
     * <h2>Usage notes</h2>
     * <ul>
     * <li>The query results are returned synchronously in the API response.</li>
     * <li>You can query up to 100 mobile phone numbers at a time. Separate multiple mobile phone numbers with commas (,).</li>
     * <li>The response includes four lists of mobile phone numbers: supported, not supported, unknown, and invalid.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The queries per second (QPS) limit per user for this API operation is 5. If the limit is exceeded, API calls are throttled. This may affect your business. Call the operation at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Synchronously queries the 5G message compatibility of terminals in batches.</p>
     * 
     * @param request QueryRCSMobileCapableRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryRCSMobileCapableResponse
     */
    public QueryRCSMobileCapableResponse queryRCSMobileCapableWithOptions(QueryRCSMobileCapableRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumbers)) {
            query.put("PhoneNumbers", request.phoneNumbers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryRCSMobileCapable"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryRCSMobileCapableResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have created a 5G message template by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation.</li>
     * </ul>
     * <h2>Usage notes</h2>
     * <ul>
     * <li>The query results are returned synchronously in the API response.</li>
     * <li>You can query up to 100 mobile phone numbers at a time. Separate multiple mobile phone numbers with commas (,).</li>
     * <li>The response includes four lists of mobile phone numbers: supported, not supported, unknown, and invalid.</li>
     * </ul>
     * <h2>QPS limits</h2>
     * <p>The queries per second (QPS) limit per user for this API operation is 5. If the limit is exceeded, API calls are throttled. This may affect your business. Call the operation at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Synchronously queries the 5G message compatibility of terminals in batches.</p>
     * 
     * @param request QueryRCSMobileCapableRequest
     * @return QueryRCSMobileCapableResponse
     */
    public QueryRCSMobileCapableResponse queryRCSMobileCapable(QueryRCSMobileCapableRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryRCSMobileCapableWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Call the QueryRCSMobileCapableTaskResult operation to query the execution result of an asynchronous task.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>After you create a task by calling the CreateRCSMobileCapableTask operation, use this operation to poll the result.</li>
     * <li>When Finished is set to true, it indicates that the task is completed, and the result is returned as a Base64-encoded TXT file.</li>
     * <li>The task takes up to 1 hour to complete.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled. Use the API properly.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the result of the terminal 5G compatibility check task.</p>
     * 
     * @param request QueryRCSMobileCapableTaskResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryRCSMobileCapableTaskResultResponse
     */
    public QueryRCSMobileCapableTaskResultResponse queryRCSMobileCapableTaskResultWithOptions(QueryRCSMobileCapableTaskResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryRCSMobileCapableTaskResult"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryRCSMobileCapableTaskResultResponse());
    }

    /**
     * <b>description</b> :
     * <p>Call the QueryRCSMobileCapableTaskResult operation to query the execution result of an asynchronous task.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>After you create a task by calling the CreateRCSMobileCapableTask operation, use this operation to poll the result.</li>
     * <li>When Finished is set to true, it indicates that the task is completed, and the result is returned as a Base64-encoded TXT file.</li>
     * <li>The task takes up to 1 hour to complete.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 50 calls per second. If the limit is exceeded, API calls are throttled. Use the API properly.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the result of the terminal 5G compatibility check task.</p>
     * 
     * @param request QueryRCSMobileCapableTaskResultRequest
     * @return QueryRCSMobileCapableTaskResultResponse
     */
    public QueryRCSMobileCapableTaskResultResponse queryRCSMobileCapableTaskResult(QueryRCSMobileCapableTaskResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryRCSMobileCapableTaskResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the sending details of 5G messages.</p>
     * 
     * @param request QueryRCSSendRecordsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryRCSSendRecordsResponse
     */
    public QueryRCSSendRecordsResponse queryRCSSendRecordsWithOptions(QueryRCSSendRecordsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizId)) {
            query.put("BizId", request.bizId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumber)) {
            query.put("PhoneNumber", request.phoneNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rcsId)) {
            query.put("RcsId", request.rcsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.readStatus)) {
            query.put("ReadStatus", request.readStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sendStatus)) {
            query.put("SendStatus", request.sendStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sendTimeEnd)) {
            query.put("SendTimeEnd", request.sendTimeEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sendTimeStart)) {
            query.put("SendTimeStart", request.sendTimeStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sendType)) {
            query.put("SendType", request.sendType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateFormat)) {
            query.put("TemplateFormat", request.templateFormat);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryRCSSendRecords"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryRCSSendRecordsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the sending details of 5G messages.</p>
     * 
     * @param request QueryRCSSendRecordsRequest
     * @return QueryRCSSendRecordsResponse
     */
    public QueryRCSSendRecordsResponse queryRCSSendRecords(QueryRCSSendRecordsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryRCSSendRecordsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>A 5G message template has been created by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation.</p>
     * <h3>Description</h3>
     * <p>You can query the complete information of a template by template code, including the template content, variable rules, floating menu, review status, and validity status.</p>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API call is throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a 5G message template.</p>
     * 
     * @param request QueryRCSTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryRCSTemplateResponse
     */
    public QueryRCSTemplateResponse queryRCSTemplateWithOptions(QueryRCSTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryRCSTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryRCSTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <p>A 5G message template has been created by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation.</p>
     * <h3>Description</h3>
     * <p>You can query the complete information of a template by template code, including the template content, variable rules, floating menu, review status, and validity status.</p>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API call is throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a 5G message template.</p>
     * 
     * @param request QueryRCSTemplateRequest
     * @return QueryRCSTemplateResponse
     */
    public QueryRCSTemplateResponse queryRCSTemplate(QueryRCSTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryRCSTemplateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of upstream 5G messages.</p>
     * 
     * @param request QueryRCSUpRecordsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryRCSUpRecordsResponse
     */
    public QueryRCSUpRecordsResponse queryRCSUpRecordsWithOptions(QueryRCSUpRecordsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inReplyToRcsId)) {
            query.put("InReplyToRcsId", request.inReplyToRcsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumber)) {
            query.put("PhoneNumber", request.phoneNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sendTimeEnd)) {
            query.put("SendTimeEnd", request.sendTimeEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sendTimeStart)) {
            query.put("SendTimeStart", request.sendTimeStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.upType)) {
            query.put("UpType", request.upType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryRCSUpRecords"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryRCSUpRecordsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of upstream 5G messages.</p>
     * 
     * @param request QueryRCSUpRecordsRequest
     * @return QueryRCSUpRecordsResponse
     */
    public QueryRCSUpRecordsResponse queryRCSUpRecords(QueryRCSUpRecordsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryRCSUpRecordsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation, and created a fixed menu by calling the <a href="~~AddRcsSignMenu~~">AddRcsSignMenu</a> operation.</p>
     * <h2>Usage notes</h2>
     * <p>You can only query the most recently submitted version, as well as versions that are partially or fully effective.</p>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit for a single user calling this operation is 50. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a 5G message fixed menu for a specified version.</p>
     * 
     * @param request QueryRcsSignMenuByVersionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryRcsSignMenuByVersionResponse
     */
    public QueryRcsSignMenuByVersionResponse queryRcsSignMenuByVersionWithOptions(QueryRcsSignMenuByVersionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.rcsMenuVersion)) {
            query.put("RcsMenuVersion", request.rcsMenuVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryRcsSignMenuByVersion"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryRcsSignMenuByVersionResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation, and created a fixed menu by calling the <a href="~~AddRcsSignMenu~~">AddRcsSignMenu</a> operation.</p>
     * <h2>Usage notes</h2>
     * <p>You can only query the most recently submitted version, as well as versions that are partially or fully effective.</p>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit for a single user calling this operation is 50. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a 5G message fixed menu for a specified version.</p>
     * 
     * @param request QueryRcsSignMenuByVersionRequest
     * @return QueryRcsSignMenuByVersionResponse
     */
    public QueryRcsSignMenuByVersionResponse queryRcsSignMenuByVersion(QueryRcsSignMenuByVersionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryRcsSignMenuByVersionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries the details of SMS messages sent to a specific phone number on a specified date. You can also specify the sending serial number (BizId) to query a specific sending record for the phone number.</li>
     * <li>This operation only supports querying the sending details of a single phone number. To view the sending details of SMS messages in batches, call the <a href="https://help.aliyun.com/document_detail/419276.html">QuerySendStatistics</a> operation to query the statistical details of SMS sending, or log on to the <a href="https://dysms.console.aliyun.com/record">Sending Record Query</a> page in the console.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 5,000 requests per second. If the limit is exceeded, API calls are throttled. Use the API properly.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the SMS sending records and sending status of a single phone number.</p>
     * 
     * @param request QuerySendDetailsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySendDetailsResponse
     */
    public QuerySendDetailsResponse querySendDetailsWithOptions(QuerySendDetailsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bizId)) {
            query.put("BizId", request.bizId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.currentPage)) {
            query.put("CurrentPage", request.currentPage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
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

        if (!com.aliyun.teautil.Common.isUnset(request.sendDate)) {
            query.put("SendDate", request.sendDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySendDetails"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySendDetailsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries the details of SMS messages sent to a specific phone number on a specified date. You can also specify the sending serial number (BizId) to query a specific sending record for the phone number.</li>
     * <li>This operation only supports querying the sending details of a single phone number. To view the sending details of SMS messages in batches, call the <a href="https://help.aliyun.com/document_detail/419276.html">QuerySendStatistics</a> operation to query the statistical details of SMS sending, or log on to the <a href="https://dysms.console.aliyun.com/record">Sending Record Query</a> page in the console.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for a single user is 5,000 requests per second. If the limit is exceeded, API calls are throttled. Use the API properly.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the SMS sending records and sending status of a single phone number.</p>
     * 
     * @param request QuerySendDetailsRequest
     * @return QuerySendDetailsResponse
     */
    public QuerySendDetailsResponse querySendDetails(QuerySendDetailsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySendDetailsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>If the selected time range is long, you can view the records by page. Specify the number of SMS details to display on each page and the page number to view the sending records by page.</li>
     * <li>You can log on to the <a href="https://dysms.console.aliyun.com/dysms.htm#/overview">Short Message Service console</a> and choose <strong>Business Statistics</strong> &gt; <strong>Sending Records</strong> to query the sending details.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of SMS sending statistics, including the sending time, the number of successfully sent messages, and the number of received receipts.</p>
     * 
     * @param request QuerySendStatisticsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySendStatisticsResponse
     */
    public QuerySendStatisticsResponse querySendStatisticsWithOptions(QuerySendStatisticsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("EndDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isGlobe)) {
            query.put("IsGlobe", request.isGlobe);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("PageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skuCode)) {
            query.put("SkuCode", request.skuCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("StartDate", request.startDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateType)) {
            query.put("TemplateType", request.templateType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySendStatistics"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySendStatisticsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>If the selected time range is long, you can view the records by page. Specify the number of SMS details to display on each page and the page number to view the sending records by page.</li>
     * <li>You can log on to the <a href="https://dysms.console.aliyun.com/dysms.htm#/overview">Short Message Service console</a> and choose <strong>Business Statistics</strong> &gt; <strong>Sending Records</strong> to query the sending details.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of SMS sending statistics, including the sending time, the number of successfully sent messages, and the number of received receipts.</p>
     * 
     * @param request QuerySendStatisticsRequest
     * @return QuerySendStatisticsResponse
     */
    public QuerySendStatisticsResponse querySendStatistics(QuerySendStatisticsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySendStatisticsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Short Message Service (SMS) does not support this operation.</p>
     * </blockquote>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 20 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status of a short URL to determine whether the short URL is available.</p>
     * 
     * @param request QueryShortUrlRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryShortUrlResponse
     */
    public QueryShortUrlResponse queryShortUrlWithOptions(QueryShortUrlRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.shortUrl)) {
            body.put("ShortUrl", request.shortUrl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryShortUrl"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryShortUrlResponse());
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Short Message Service (SMS) does not support this operation.</p>
     * </blockquote>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 20 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status of a short URL to determine whether the short URL is available.</p>
     * 
     * @param request QueryShortUrlRequest
     * @return QueryShortUrlResponse
     */
    public QueryShortUrlResponse queryShortUrl(QueryShortUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryShortUrlWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries the details of a single qualification, including enterprise information, legal representative information, and administrator information.</li>
     * <li>To query all qualifications under your current account or to query review details, call <a href="~~QuerySmsQualificationRecord~~">Query qualification list</a>.</li>
     * <li>Due to the real-name registration requirements for SMS signatures, the volume of qualification review tickets is growing rapidly, and the review time may be extended. Please be patient. The review is expected to be completed within 2 business days (review working hours: Monday to Sunday, 09:00 to 19:00, postponed on statutory holidays). In special cases, the review time may be further extended. Please be patient.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a single SMS qualification.</p>
     * 
     * @param request QuerySingleSmsQualificationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySingleSmsQualificationResponse
     */
    public QuerySingleSmsQualificationResponse querySingleSmsQualificationWithOptions(QuerySingleSmsQualificationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.orderId)) {
            query.put("OrderId", request.orderId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualificationGroupId)) {
            query.put("QualificationGroupId", request.qualificationGroupId);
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
            new TeaPair("action", "QuerySingleSmsQualification"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySingleSmsQualificationResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries the details of a single qualification, including enterprise information, legal representative information, and administrator information.</li>
     * <li>To query all qualifications under your current account or to query review details, call <a href="~~QuerySmsQualificationRecord~~">Query qualification list</a>.</li>
     * <li>Due to the real-name registration requirements for SMS signatures, the volume of qualification review tickets is growing rapidly, and the review time may be extended. Please be patient. The review is expected to be completed within 2 business days (review working hours: Monday to Sunday, 09:00 to 19:00, postponed on statutory holidays). In special cases, the review time may be further extended. Please be patient.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a single SMS qualification.</p>
     * 
     * @param request QuerySingleSmsQualificationRequest
     * @return QuerySingleSmsQualificationResponse
     */
    public QuerySingleSmsQualificationResponse querySingleSmsQualification(QuerySingleSmsQualificationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySingleSmsQualificationWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of ICP filings based on a list of ICP filing IDs. For example, you can obtain ICP filing IDs by calling signature query operations such as QuerySmsSignList or GetSmsSign, and then use this operation to query the details.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of ICP filings.</p>
     * 
     * @param tmpReq QuerySmsAppIcpRecordRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySmsAppIcpRecordResponse
     */
    public QuerySmsAppIcpRecordResponse querySmsAppIcpRecordWithOptions(QuerySmsAppIcpRecordRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QuerySmsAppIcpRecordShrinkRequest request = new QuerySmsAppIcpRecordShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.appIcpRecordIdList)) {
            request.appIcpRecordIdListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.appIcpRecordIdList, "AppIcpRecordIdList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appIcpRecordIdListShrink)) {
            query.put("AppIcpRecordIdList", request.appIcpRecordIdListShrink);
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
            new TeaPair("action", "QuerySmsAppIcpRecord"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySmsAppIcpRecordResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of ICP filings based on a list of ICP filing IDs. For example, you can obtain ICP filing IDs by calling signature query operations such as QuerySmsSignList or GetSmsSign, and then use this operation to query the details.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of ICP filings.</p>
     * 
     * @param request QuerySmsAppIcpRecordRequest
     * @return QuerySmsAppIcpRecordResponse
     */
    public QuerySmsAppIcpRecordResponse querySmsAppIcpRecord(QuerySmsAppIcpRecordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySmsAppIcpRecordWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supports full query or conditional query:<ul>
     * <li><strong>Full query</strong>: Queries all authorization letters under your current account. No parameters are required. This is the default query mode.</li>
     * <li><strong>Conditional query</strong>: Supports querying by authorization letter ID, signature name, and authorization letter review status. Specify the parameters that you want to use for filtering.</li>
     * </ul>
     * </li>
     * <li>Review time: Due to the real-name registration requirements for SMS signatures, the volume of qualification verification tickets is increasing rapidly, which may extend the review time. The review is expected to be completed within two business days. SMS signatures and templates are expected to be reviewed within 2 hours after submission. If government or enterprise entities are involved, the review is generally completed within two business days. In case of upgraded verification, a large number of review tasks, or non-working hours, the review time may be extended (review working hours: Monday to Sunday, 09:00 to 19:00, postponed on statutory holidays).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries created authorization letters to view the review status and authorized signature scope.</p>
     * 
     * @param tmpReq QuerySmsAuthorizationLetterRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySmsAuthorizationLetterResponse
     */
    public QuerySmsAuthorizationLetterResponse querySmsAuthorizationLetterWithOptions(QuerySmsAuthorizationLetterRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QuerySmsAuthorizationLetterShrinkRequest request = new QuerySmsAuthorizationLetterShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.authorizationLetterIdList)) {
            request.authorizationLetterIdListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.authorizationLetterIdList, "AuthorizationLetterIdList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.authorizationLetterIdListShrink)) {
            query.put("AuthorizationLetterIdList", request.authorizationLetterIdListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.organizationCode)) {
            query.put("OrganizationCode", request.organizationCode);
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

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.state)) {
            query.put("State", request.state);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySmsAuthorizationLetter"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySmsAuthorizationLetterResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supports full query or conditional query:<ul>
     * <li><strong>Full query</strong>: Queries all authorization letters under your current account. No parameters are required. This is the default query mode.</li>
     * <li><strong>Conditional query</strong>: Supports querying by authorization letter ID, signature name, and authorization letter review status. Specify the parameters that you want to use for filtering.</li>
     * </ul>
     * </li>
     * <li>Review time: Due to the real-name registration requirements for SMS signatures, the volume of qualification verification tickets is increasing rapidly, which may extend the review time. The review is expected to be completed within two business days. SMS signatures and templates are expected to be reviewed within 2 hours after submission. If government or enterprise entities are involved, the review is generally completed within two business days. In case of upgraded verification, a large number of review tasks, or non-working hours, the review time may be extended (review working hours: Monday to Sunday, 09:00 to 19:00, postponed on statutory holidays).</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries created authorization letters to view the review status and authorized signature scope.</p>
     * 
     * @param request QuerySmsAuthorizationLetterRequest
     * @return QuerySmsAuthorizationLetterResponse
     */
    public QuerySmsAuthorizationLetterResponse querySmsAuthorizationLetter(QuerySmsAuthorizationLetterRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySmsAuthorizationLetterWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supports full or conditional queries:<ul>
     * <li><strong>Full query</strong>: Queries all SMS qualifications under your current account. No parameters are required. This is the default query mode.</li>
     * <li><strong>Conditional query</strong>: Queries SMS qualifications based on the qualification name, enterprise name, legal representative name, review status, review ticket ID, or qualification purpose. Specify the parameters you want to filter by.</li>
     * </ul>
     * </li>
     * <li>This operation is used to query qualifications and their review information. To query the specific information of a single qualification, such as enterprise information, legal representative information, and administrator information, call the <a href="~~QuerySingleSmsQualification~~">Query the details of a single SMS qualification</a> operation.</li>
     * <li>Due to the real-name registration requirements for SMS signatures, the number of qualification verification tickets is growing rapidly, and the qualification verification time may be extended. Please wait patiently. The qualification verification is expected to be completed within 2 business days (qualification verification business hours: Monday to Sunday, 09:00 to 19:00, extended on statutory holidays). In special cases, the qualification verification time may be further extended. Please wait patiently.</li>
     * <li>If a qualification fails the qualification verification, the qualification verification remark <code>AuditRemark</code> returns the reason for the failure. Refer to <a href="~~2384377#a96cc318b94x1~~">Suggestions for handling qualification verification failures</a>, call the <a href="~~UpdateSmsQualification~~">Update an SMS qualification</a> operation, or modify the qualification information on the <a href="https://dysms.console.aliyun.com/domestic/text/qualification">Qualification Management</a> page in the console, and then resubmit the qualification for verification.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of SMS qualifications and their qualification verification details, and supports conditional filtered queries.</p>
     * 
     * @param request QuerySmsQualificationRecordRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySmsQualificationRecordResponse
     */
    public QuerySmsQualificationRecordResponse querySmsQualificationRecordWithOptions(QuerySmsQualificationRecordRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.companyName)) {
            query.put("CompanyName", request.companyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonName)) {
            query.put("LegalPersonName", request.legalPersonName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualificationGroupName)) {
            query.put("QualificationGroupName", request.qualificationGroupName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.state)) {
            query.put("State", request.state);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useBySelf)) {
            query.put("UseBySelf", request.useBySelf);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workOrderId)) {
            query.put("WorkOrderId", request.workOrderId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySmsQualificationRecord"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySmsQualificationRecordResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supports full or conditional queries:<ul>
     * <li><strong>Full query</strong>: Queries all SMS qualifications under your current account. No parameters are required. This is the default query mode.</li>
     * <li><strong>Conditional query</strong>: Queries SMS qualifications based on the qualification name, enterprise name, legal representative name, review status, review ticket ID, or qualification purpose. Specify the parameters you want to filter by.</li>
     * </ul>
     * </li>
     * <li>This operation is used to query qualifications and their review information. To query the specific information of a single qualification, such as enterprise information, legal representative information, and administrator information, call the <a href="~~QuerySingleSmsQualification~~">Query the details of a single SMS qualification</a> operation.</li>
     * <li>Due to the real-name registration requirements for SMS signatures, the number of qualification verification tickets is growing rapidly, and the qualification verification time may be extended. Please wait patiently. The qualification verification is expected to be completed within 2 business days (qualification verification business hours: Monday to Sunday, 09:00 to 19:00, extended on statutory holidays). In special cases, the qualification verification time may be further extended. Please wait patiently.</li>
     * <li>If a qualification fails the qualification verification, the qualification verification remark <code>AuditRemark</code> returns the reason for the failure. Refer to <a href="~~2384377#a96cc318b94x1~~">Suggestions for handling qualification verification failures</a>, call the <a href="~~UpdateSmsQualification~~">Update an SMS qualification</a> operation, or modify the qualification information on the <a href="https://dysms.console.aliyun.com/domestic/text/qualification">Qualification Management</a> page in the console, and then resubmit the qualification for verification.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of SMS qualifications and their qualification verification details, and supports conditional filtered queries.</p>
     * 
     * @param request QuerySmsQualificationRecordRequest
     * @return QuerySmsQualificationRecordResponse
     */
    public QuerySmsQualificationRecordResponse querySmsQualificationRecord(QuerySmsQualificationRecordRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySmsQualificationRecordWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology and the <a href="https://help.aliyun.com/document_detail/2806975.html">relevant requirements</a> of carriers, Alibaba Cloud has upgraded the features of signature-related API operations. Use the new <a href="https://help.aliyun.com/document_detail/2807429.html">GetSmsSign - Query signature details</a> operation. The response parameters of the new operation return more signature details than the original operation.</li>
     * <li>Review time: Generally, Alibaba Cloud completes the review within 2 hours after a signature is submitted. The review working hours are from 09:00 to 19:00 (UTC+8) Monday to Sunday, excluding public holidays. Submit your application before 18:00.</li>
     * <li>If a signature fails the review, the reason for the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, call the <a href="https://help.aliyun.com/document_detail/419287.html">ModifySmsTemplate</a> operation, or modify the SMS signature on the <a href="https://dysms.console.aliyun.com/domestic/text">Signature Management</a> page.</li>
     * <li>This operation queries the review details of a single signature by signature name. You can call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsSignList</a> operation to query the details of all signatures under your current account.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the review status of a signature.</p>
     * 
     * @param request QuerySmsSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySmsSignResponse
     */
    public QuerySmsSignResponse querySmsSignWithOptions(QuerySmsSignRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySmsSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySmsSignResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology and the <a href="https://help.aliyun.com/document_detail/2806975.html">relevant requirements</a> of carriers, Alibaba Cloud has upgraded the features of signature-related API operations. Use the new <a href="https://help.aliyun.com/document_detail/2807429.html">GetSmsSign - Query signature details</a> operation. The response parameters of the new operation return more signature details than the original operation.</li>
     * <li>Review time: Generally, Alibaba Cloud completes the review within 2 hours after a signature is submitted. The review working hours are from 09:00 to 19:00 (UTC+8) Monday to Sunday, excluding public holidays. Submit your application before 18:00.</li>
     * <li>If a signature fails the review, the reason for the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, call the <a href="https://help.aliyun.com/document_detail/419287.html">ModifySmsTemplate</a> operation, or modify the SMS signature on the <a href="https://dysms.console.aliyun.com/domestic/text">Signature Management</a> page.</li>
     * <li>This operation queries the review details of a single signature by signature name. You can call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsSignList</a> operation to query the details of all signatures under your current account.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the review status of a signature.</p>
     * 
     * @param request QuerySmsSignRequest
     * @return QuerySmsSignResponse
     */
    public QuerySmsSignResponse querySmsSign(QuerySmsSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySmsSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation queries the signature details that were <strong>initially created</strong> or <strong>most recently approved</strong> under your current account. To query additional information such as common scenarios content or file materials uploaded during the application, invoke the <a href="~~GetSmsSign~~">GetSmsSign</a> operation to query the approval details of a single signature by signature name.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries all signatures under your account, allowing you to view signature details, including the signature approval status, signature type, and signature name.</p>
     * 
     * @param request QuerySmsSignListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySmsSignListResponse
     */
    public QuerySmsSignListResponse querySmsSignListWithOptions(QuerySmsSignListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("PageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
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
            new TeaPair("action", "QuerySmsSignList"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySmsSignListResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation queries the signature details that were <strong>initially created</strong> or <strong>most recently approved</strong> under your current account. To query additional information such as common scenarios content or file materials uploaded during the application, invoke the <a href="~~GetSmsSign~~">GetSmsSign</a> operation to query the approval details of a single signature by signature name.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries all signatures under your account, allowing you to view signature details, including the signature approval status, signature type, and signature name.</p>
     * 
     * @param request QuerySmsSignListRequest
     * @return QuerySmsSignListResponse
     */
    public QuerySmsSignListResponse querySmsSignList(QuerySmsSignListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySmsSignListWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and the <a href="https://help.aliyun.com/document_detail/2806975.html">relevant requirements</a> of carriers, Alibaba Cloud has upgraded the features of template-related API operations. Use the new <a href="https://help.aliyun.com/document_detail/2807433.html">GetSmsTemplate - Query template review details</a> API operation. The new API operation returns more template details in the response parameters than the original API operation.</li>
     * <li>Review time: In most cases, Alibaba Cloud completes the review within 2 hours after a template is submitted. The review working hours are from 09:00 to 19:00 from Monday to Sunday, and the time is extended for statutory holidays. Submit your application before 18:00.</li>
     * <li>If a template fails the review, the cause of the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, call the <a href="https://help.aliyun.com/document_detail/419287.html">ModifySmsTemplate</a> API operation, or modify the SMS template on the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page.</li>
     * <li>The QuerySmsTemplate API operation queries the review details of a single template by template code. The <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsTemplateList</a> API operation queries the details of all templates under your current account.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @deprecated OpenAPI QuerySmsTemplate is deprecated, please use Dysmsapi::2017-05-25::GetSmsTemplate instead.
     * 
     * @param request QuerySmsTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySmsTemplateResponse
     */
    @Deprecated
    // Deprecated
    public QuerySmsTemplateResponse querySmsTemplateWithOptions(QuerySmsTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySmsTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySmsTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>In accordance with the regulations of the Ministry of Industry and Information Technology (MIIT) and the <a href="https://help.aliyun.com/document_detail/2806975.html">relevant requirements</a> of carriers, Alibaba Cloud has upgraded the features of template-related API operations. Use the new <a href="https://help.aliyun.com/document_detail/2807433.html">GetSmsTemplate - Query template review details</a> API operation. The new API operation returns more template details in the response parameters than the original API operation.</li>
     * <li>Review time: In most cases, Alibaba Cloud completes the review within 2 hours after a template is submitted. The review working hours are from 09:00 to 19:00 from Monday to Sunday, and the time is extended for statutory holidays. Submit your application before 18:00.</li>
     * <li>If a template fails the review, the cause of the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, call the <a href="https://help.aliyun.com/document_detail/419287.html">ModifySmsTemplate</a> API operation, or modify the SMS template on the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page.</li>
     * <li>The QuerySmsTemplate API operation queries the review details of a single template by template code. The <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsTemplateList</a> API operation queries the details of all templates under your current account.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>This API operation is offline.</p>
     * 
     * @deprecated OpenAPI QuerySmsTemplate is deprecated, please use Dysmsapi::2017-05-25::GetSmsTemplate instead.
     * 
     * @param request QuerySmsTemplateRequest
     * @return QuerySmsTemplateResponse
     */
    @Deprecated
    // Deprecated
    public QuerySmsTemplateResponse querySmsTemplate(QuerySmsTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySmsTemplateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries the details of all templates under your current account. If you need to query more information such as the template variable content and the file materials uploaded during the application, you can call the <a href="~~GetSmsTemplate~~">GetSmsTemplate</a> operation to query the review details of a single template by template code.</li>
     * <li>You can also log on to the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page in the Short Message Service console to view the details of all templates under your current account.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries all templates under your account to facilitate viewing template details, including the review status, templatetype, and template content.</p>
     * 
     * @param request QuerySmsTemplateListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySmsTemplateListResponse
     */
    public QuerySmsTemplateListResponse querySmsTemplateListWithOptions(QuerySmsTemplateListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("PageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skuCode)) {
            query.put("SkuCode", request.skuCode);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySmsTemplateList"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySmsTemplateListResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation queries the details of all templates under your current account. If you need to query more information such as the template variable content and the file materials uploaded during the application, you can call the <a href="~~GetSmsTemplate~~">GetSmsTemplate</a> operation to query the review details of a single template by template code.</li>
     * <li>You can also log on to the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page in the Short Message Service console to view the details of all templates under your current account.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries all templates under your account to facilitate viewing template details, including the review status, templatetype, and template content.</p>
     * 
     * @param request QuerySmsTemplateListRequest
     * @return QuerySmsTemplateListResponse
     */
    public QuerySmsTemplateListResponse querySmsTemplateList(QuerySmsTemplateListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySmsTemplateListWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Pass in a list of trademark IDs to retrieve trademark details.
     * If you call a signature query operation (QuerySmsSignList/GetSmsSign), the response returns trademark IDs. You can then use this operation to query the details.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of trademark entities.</p>
     * 
     * @param tmpReq QuerySmsTrademarkRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QuerySmsTrademarkResponse
     */
    public QuerySmsTrademarkResponse querySmsTrademarkWithOptions(QuerySmsTrademarkRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        QuerySmsTrademarkShrinkRequest request = new QuerySmsTrademarkShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.trademarkIdList)) {
            request.trademarkIdListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.trademarkIdList, "TrademarkIdList", "json");
        }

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

        if (!com.aliyun.teautil.Common.isUnset(request.trademarkIdListShrink)) {
            query.put("TrademarkIdList", request.trademarkIdListShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QuerySmsTrademark"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QuerySmsTrademarkResponse());
    }

    /**
     * <b>description</b> :
     * <p>Pass in a list of trademark IDs to retrieve trademark details.
     * If you call a signature query operation (QuerySmsSignList/GetSmsSign), the response returns trademark IDs. You can then use this operation to query the details.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of trademark entities.</p>
     * 
     * @param request QuerySmsTrademarkRequest
     * @return QuerySmsTrademarkResponse
     */
    public QuerySmsTrademarkResponse querySmsTrademark(QuerySmsTrademarkRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.querySmsTrademarkWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>After receiving the phone verification code, pass it to the <code>CertifyCode</code> parameter of the <a href="~~SubmitSmsQualification~~">Apply for SMS qualifications</a> or <a href="~~UpdateSmsQualification~~">Update SMS qualifications</a> operation.</li>
     * <li>You can call the <a href="~~ValidPhoneCode~~">ValidPhoneCode</a> operation to check whether the SMS verification code is correct.</li>
     * <li>This operation has <a href="~~44335#section-0wh-xn6-0t7~~">rate limits</a> for obtaining SMS verification codes. Do not call this operation frequently. A maximum of 1 message per minute, 5 messages per hour, and 10 messages per day can be sent to the same phone number.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Obtains an SMS verification code for verifying the administrator phone number when applying for SMS qualifications.</p>
     * 
     * @param request RequiredPhoneCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RequiredPhoneCodeResponse
     */
    public RequiredPhoneCodeResponse requiredPhoneCodeWithOptions(RequiredPhoneCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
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

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RequiredPhoneCode"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RequiredPhoneCodeResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>After receiving the phone verification code, pass it to the <code>CertifyCode</code> parameter of the <a href="~~SubmitSmsQualification~~">Apply for SMS qualifications</a> or <a href="~~UpdateSmsQualification~~">Update SMS qualifications</a> operation.</li>
     * <li>You can call the <a href="~~ValidPhoneCode~~">ValidPhoneCode</a> operation to check whether the SMS verification code is correct.</li>
     * <li>This operation has <a href="~~44335#section-0wh-xn6-0t7~~">rate limits</a> for obtaining SMS verification codes. Do not call this operation frequently. A maximum of 1 message per minute, 5 messages per hour, and 10 messages per day can be sent to the same phone number.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Obtains an SMS verification code for verifying the administrator phone number when applying for SMS qualifications.</p>
     * 
     * @param request RequiredPhoneCodeRequest
     * @return RequiredPhoneCodeResponse
     */
    public RequiredPhoneCodeResponse requiredPhoneCode(RequiredPhoneCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.requiredPhoneCodeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Sending card messages is a billable operation. You are not charged if the card message fails to be sent or rendered. For more information, see <a href="https://help.aliyun.com/document_detail/437951.html">Multimedia message pricing</a>.</li>
     * <li>Card messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213219fcSn2Ykj#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Set the timeout period for card messages to 3 seconds or more. If a timeout failure occurs, check the receipt status before deciding whether to retry. Do not enable the SDK retry logic when calling this operation. Otherwise, the message may be sent multiple times. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">Timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">Retry mechanism</a>.</li>
     * <li>Domestic messages, international messages, and multimedia messages do not support idempotence. Implement idempotence control to prevent duplicate operations caused by multiple retries.</li>
     * <li>Before sending card messages, add a card message template and ensure it passes the review. This operation verifies whether the phone number supports card messages. If the phone number does not support card messages, you can configure fallback to digital messages or text messages to improve the delivery rate.</li>
     * <li>When sending card messages in a batch, each phone number can use a different signature and a different fallback. You can send card messages to up to 100 phone numbers in a single request.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends card messages to multiple recipients in a batch.</p>
     * 
     * @param request SendBatchCardSmsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendBatchCardSmsResponse
     */
    public SendBatchCardSmsResponse sendBatchCardSmsWithOptions(SendBatchCardSmsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cardTemplateCode)) {
            query.put("CardTemplateCode", request.cardTemplateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cardTemplateParamJson)) {
            query.put("CardTemplateParamJson", request.cardTemplateParamJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.digitalTemplateCode)) {
            query.put("DigitalTemplateCode", request.digitalTemplateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.digitalTemplateParamJson)) {
            query.put("DigitalTemplateParamJson", request.digitalTemplateParamJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fallbackType)) {
            query.put("FallbackType", request.fallbackType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumberJson)) {
            query.put("PhoneNumberJson", request.phoneNumberJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signNameJson)) {
            query.put("SignNameJson", request.signNameJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsTemplateCode)) {
            query.put("SmsTemplateCode", request.smsTemplateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsTemplateParamJson)) {
            query.put("SmsTemplateParamJson", request.smsTemplateParamJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsUpExtendCodeJson)) {
            query.put("SmsUpExtendCodeJson", request.smsUpExtendCodeJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateParamJson)) {
            query.put("TemplateParamJson", request.templateParamJson);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendBatchCardSms"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendBatchCardSmsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Sending card messages is a billable operation. You are not charged if the card message fails to be sent or rendered. For more information, see <a href="https://help.aliyun.com/document_detail/437951.html">Multimedia message pricing</a>.</li>
     * <li>Card messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213219fcSn2Ykj#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Set the timeout period for card messages to 3 seconds or more. If a timeout failure occurs, check the receipt status before deciding whether to retry. Do not enable the SDK retry logic when calling this operation. Otherwise, the message may be sent multiple times. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">Timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">Retry mechanism</a>.</li>
     * <li>Domestic messages, international messages, and multimedia messages do not support idempotence. Implement idempotence control to prevent duplicate operations caused by multiple retries.</li>
     * <li>Before sending card messages, add a card message template and ensure it passes the review. This operation verifies whether the phone number supports card messages. If the phone number does not support card messages, you can configure fallback to digital messages or text messages to improve the delivery rate.</li>
     * <li>When sending card messages in a batch, each phone number can use a different signature and a different fallback. You can send card messages to up to 100 phone numbers in a single request.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends card messages to multiple recipients in a batch.</p>
     * 
     * @param request SendBatchCardSmsRequest
     * @return SendBatchCardSmsResponse
     */
    public SendBatchCardSmsResponse sendBatchCardSms(SendBatchCardSmsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendBatchCardSmsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Basic information</h3>
     * <ul>
     * <li>You can send messages to a maximum of 100 phone numbers in a single call.</li>
     * <li>The global <a href="https://help.aliyun.com/document_detail/419270.html">endpoint</a> is <code>dysmsapi.aliyuncs.com</code>. For a list of region-specific endpoints, see <a href="https://help.aliyun.com/document_detail/419270.html">Endpoints</a>.</li>
     * </ul>
     * <h3>API calls</h3>
     * <ul>
     * <li>We recommend calling this operation using an SDK. For more information, see <a href="https://help.aliyun.com/document_detail/2841024.html">Make your first API call</a>.</li>
     * <li>To send messages from the console, see <a href="https://help.aliyun.com/document_detail/108266.html">Send group messages</a>.</li>
     * <li>To build your own API requests, see <a href="https://help.aliyun.com/document_detail/2593177.html">V3 request body and signature mechanism</a>.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>For domestic SMS, we recommend setting the timeout period to 1 second or longer. If a timeout occurs, check the delivery receipt status before you retry the request. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">retry mechanism</a>.</li>
     * <li>This operation does not support idempotence for domestic SMS, international SMS, or Multimedia Messaging Service (MMS) messages. You must implement your own idempotence controls to prevent duplicate operations caused by multiple retries.</li>
     * <li>This is a billable operation. For domestic SMS, you are charged based on the delivery receipt status from the carrier. You are not charged for messages that are successfully submitted but fail carrier delivery. For more information, see <a href="https://help.aliyun.com/document_detail/44340.html">Billing overview</a>.<blockquote>
     * <p>Warning: 
     * Batch message delivery may be delayed due to system capacity limits. For time-sensitive messages, such as verification codes or alert notifications, use the SendSms operation to send messages individually.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The Queries Per Second (QPS) limit for a single user is 5,000. Calls that exceed this limit are throttled. Plan your usage accordingly.</p>
     * 
     * <b>summary</b> : 
     * <p>This operation sends messages to different phone numbers using a single template, with different signatures and template variables for each recipient.</p>
     * 
     * @param request SendBatchSmsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendBatchSmsResponse
     */
    public SendBatchSmsResponse sendBatchSmsWithOptions(SendBatchSmsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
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

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumberJson)) {
            body.put("PhoneNumberJson", request.phoneNumberJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signNameJson)) {
            body.put("SignNameJson", request.signNameJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsUpExtendCodeJson)) {
            body.put("SmsUpExtendCodeJson", request.smsUpExtendCodeJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateParamJson)) {
            body.put("TemplateParamJson", request.templateParamJson);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendBatchSms"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendBatchSmsResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Basic information</h3>
     * <ul>
     * <li>You can send messages to a maximum of 100 phone numbers in a single call.</li>
     * <li>The global <a href="https://help.aliyun.com/document_detail/419270.html">endpoint</a> is <code>dysmsapi.aliyuncs.com</code>. For a list of region-specific endpoints, see <a href="https://help.aliyun.com/document_detail/419270.html">Endpoints</a>.</li>
     * </ul>
     * <h3>API calls</h3>
     * <ul>
     * <li>We recommend calling this operation using an SDK. For more information, see <a href="https://help.aliyun.com/document_detail/2841024.html">Make your first API call</a>.</li>
     * <li>To send messages from the console, see <a href="https://help.aliyun.com/document_detail/108266.html">Send group messages</a>.</li>
     * <li>To build your own API requests, see <a href="https://help.aliyun.com/document_detail/2593177.html">V3 request body and signature mechanism</a>.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>For domestic SMS, we recommend setting the timeout period to 1 second or longer. If a timeout occurs, check the delivery receipt status before you retry the request. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">retry mechanism</a>.</li>
     * <li>This operation does not support idempotence for domestic SMS, international SMS, or Multimedia Messaging Service (MMS) messages. You must implement your own idempotence controls to prevent duplicate operations caused by multiple retries.</li>
     * <li>This is a billable operation. For domestic SMS, you are charged based on the delivery receipt status from the carrier. You are not charged for messages that are successfully submitted but fail carrier delivery. For more information, see <a href="https://help.aliyun.com/document_detail/44340.html">Billing overview</a>.<blockquote>
     * <p>Warning: 
     * Batch message delivery may be delayed due to system capacity limits. For time-sensitive messages, such as verification codes or alert notifications, use the SendSms operation to send messages individually.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The Queries Per Second (QPS) limit for a single user is 5,000. Calls that exceed this limit are throttled. Plan your usage accordingly.</p>
     * 
     * <b>summary</b> : 
     * <p>This operation sends messages to different phone numbers using a single template, with different signatures and template variables for each recipient.</p>
     * 
     * @param request SendBatchSmsRequest
     * @return SendBatchSmsResponse
     */
    public SendBatchSmsResponse sendBatchSms(SendBatchSmsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendBatchSmsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Sending card short messages is a billable operation. You are not charged if the card short message fails to be sent or rendered. For more information, see <a href="https://help.aliyun.com/document_detail/437951.html">Multimedia message pricing</a>.</li>
     * <li>Card short messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213219fcSn2Ykj#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Set the timeout period for card short messages to 3 seconds or more. If a timeout failure occurs, check the receipt status before deciding whether to retry. Do not enable the SDK retry logic when calling this operation. Otherwise, the message may be sent multiple times. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">Timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">Retry mechanism</a>.</li>
     * <li>Domestic messages, international messages, and multimedia messages do not support idempotence. Implement idempotence control to prevent duplicate operations caused by multiple retries.</li>
     * <li>Before sending a card short message, add a card short message template and ensure that the template passes the review. This operation verifies whether the phone number supports card short messages. If the phone number does not support card short messages, you can specify whether to fall back to a digital short message or a text short message to improve the delivery rate.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends a card short message.</p>
     * 
     * @param request SendCardSmsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendCardSmsResponse
     */
    public SendCardSmsResponse sendCardSmsWithOptions(SendCardSmsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cardObjects)) {
            query.put("CardObjects", request.cardObjects);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cardTemplateCode)) {
            query.put("CardTemplateCode", request.cardTemplateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.digitalTemplateCode)) {
            query.put("DigitalTemplateCode", request.digitalTemplateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.digitalTemplateParam)) {
            query.put("DigitalTemplateParam", request.digitalTemplateParam);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fallbackType)) {
            query.put("FallbackType", request.fallbackType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsTemplateCode)) {
            query.put("SmsTemplateCode", request.smsTemplateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smsTemplateParam)) {
            query.put("SmsTemplateParam", request.smsTemplateParam);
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

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendCardSms"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendCardSmsResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Sending card short messages is a billable operation. You are not charged if the card short message fails to be sent or rendered. For more information, see <a href="https://help.aliyun.com/document_detail/437951.html">Multimedia message pricing</a>.</li>
     * <li>Card short messages are currently in the internal invitation phase. Contact your Alibaba Cloud account manager to apply for activation or contact <a href="https://help.aliyun.com/document_detail/464625.html?spm=a2c4g.11186623.0.0.213219fcSn2Ykj#section-81n-72q-ybm">Alibaba Cloud pre-sales consultation</a>.</li>
     * <li>Set the timeout period for card short messages to 3 seconds or more. If a timeout failure occurs, check the receipt status before deciding whether to retry. Do not enable the SDK retry logic when calling this operation. Otherwise, the message may be sent multiple times. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">Timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">Retry mechanism</a>.</li>
     * <li>Domestic messages, international messages, and multimedia messages do not support idempotence. Implement idempotence control to prevent duplicate operations caused by multiple retries.</li>
     * <li>Before sending a card short message, add a card short message template and ensure that the template passes the review. This operation verifies whether the phone number supports card short messages. If the phone number does not support card short messages, you can specify whether to fall back to a digital short message or a text short message to improve the delivery rate.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends a card short message.</p>
     * 
     * @param request SendCardSmsRequest
     * @return SendCardSmsResponse
     */
    public SendCardSmsResponse sendCardSms(SendCardSmsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendCardSmsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>发送物流短信</p>
     * 
     * @param request SendLogisticsSmsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendLogisticsSmsResponse
     */
    public SendLogisticsSmsResponse sendLogisticsSmsWithOptions(SendLogisticsSmsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expressCompanyCode)) {
            query.put("ExpressCompanyCode", request.expressCompanyCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mailNo)) {
            query.put("MailNo", request.mailNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platformCompanyCode)) {
            query.put("PlatformCompanyCode", request.platformCompanyCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateParam)) {
            query.put("TemplateParam", request.templateParam);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendLogisticsSms"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendLogisticsSmsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>发送物流短信</p>
     * 
     * @param request SendLogisticsSmsRequest
     * @return SendLogisticsSmsResponse
     */
    public SendLogisticsSmsResponse sendLogisticsSms(SendLogisticsSmsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendLogisticsSmsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have created a 5G message template by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation, and the template has been approved.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Supports sending 5G message templates such as plain text and rich media cards.</li>
     * <li>Initial outbound messages do not need to be associated with an inbound message ID.</li>
     * <li>If the terminal does not support 5G messages, the message automatically falls back to a text message.</li>
     * <li>Delivery results are pushed through receipt messages, which carry the BizId and OutId.</li>
     * </ul>
     * <h3>Supported scope</h3>
     * <ul>
     * <li>Supported carriers: China Mobile, China Unicom, and China Telecom.</li>
     * <li>Supported terminals: Requires support from the terminal operating system or SMS app, and the corresponding switches must be enabled. Supported terminal operating systems and SMS apps include:<ul>
     * <li>iPhone 11 and later, with iOS 18.1 and later.</li>
     * <li>Huawei HarmonyOS 2.0, or EMUI 9.0 to 11.0, with Messages app version 11.1.0.551 and later.</li>
     * <li>Xiaomi 2 to 15, with SMS app version 12.3.2.7.</li>
     * <li>Honor Magic OS or Magic UI 4.0 and later, with Smart SMS plugin 8.0.1.300 and later.</li>
     * <li>vivo Android 7.0 and later, FuntouchOS or OriginOS, with Quick App framework version 1.09.40900 and later, and SMS app 6.0.0 and later.</li>
     * <li>OPPO ColorOS 11 and later, or ColorOS 7.0 and later with Android 10 to 11, Quick App 5.7 and later, and SMS app 5.17 and later.</li>
     * <li>Samsung OneUI 4.1 and later, with SMS app 13.2.20.13.</li>
     * </ul>
     * </li>
     * <li>Mobile terminals must also enable switches for 5G, RCS messaging, smart SMS recognition, rich text SMS, smart information services, and information card display based on the device model.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <ul>
     * <li>The QPS limit for a single user calling this operation is 1,000 requests per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</li>
     * <li>The maximum message sending rate is 300 messages per second. Messages that exceed the maximum sending rate are queued and sent one by one.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends an initial outbound 5G message.</p>
     * 
     * @param request SendRCSRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendRCSResponse
     */
    public SendRCSResponse sendRCSWithOptions(SendRCSRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fallbackStrategy)) {
            query.put("FallbackStrategy", request.fallbackStrategy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumbers)) {
            query.put("PhoneNumbers", request.phoneNumbers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateParam)) {
            query.put("TemplateParam", request.templateParam);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendRCS"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendRCSResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have created a 5G message template by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation, and the template has been approved.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Supports sending 5G message templates such as plain text and rich media cards.</li>
     * <li>Initial outbound messages do not need to be associated with an inbound message ID.</li>
     * <li>If the terminal does not support 5G messages, the message automatically falls back to a text message.</li>
     * <li>Delivery results are pushed through receipt messages, which carry the BizId and OutId.</li>
     * </ul>
     * <h3>Supported scope</h3>
     * <ul>
     * <li>Supported carriers: China Mobile, China Unicom, and China Telecom.</li>
     * <li>Supported terminals: Requires support from the terminal operating system or SMS app, and the corresponding switches must be enabled. Supported terminal operating systems and SMS apps include:<ul>
     * <li>iPhone 11 and later, with iOS 18.1 and later.</li>
     * <li>Huawei HarmonyOS 2.0, or EMUI 9.0 to 11.0, with Messages app version 11.1.0.551 and later.</li>
     * <li>Xiaomi 2 to 15, with SMS app version 12.3.2.7.</li>
     * <li>Honor Magic OS or Magic UI 4.0 and later, with Smart SMS plugin 8.0.1.300 and later.</li>
     * <li>vivo Android 7.0 and later, FuntouchOS or OriginOS, with Quick App framework version 1.09.40900 and later, and SMS app 6.0.0 and later.</li>
     * <li>OPPO ColorOS 11 and later, or ColorOS 7.0 and later with Android 10 to 11, Quick App 5.7 and later, and SMS app 5.17 and later.</li>
     * <li>Samsung OneUI 4.1 and later, with SMS app 13.2.20.13.</li>
     * </ul>
     * </li>
     * <li>Mobile terminals must also enable switches for 5G, RCS messaging, smart SMS recognition, rich text SMS, smart information services, and information card display based on the device model.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <ul>
     * <li>The QPS limit for a single user calling this operation is 1,000 requests per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</li>
     * <li>The maximum message sending rate is 300 messages per second. Messages that exceed the maximum sending rate are queued and sent one by one.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends an initial outbound 5G message.</p>
     * 
     * @param request SendRCSRequest
     * @return SendRCSResponse
     */
    public SendRCSResponse sendRCS(SendRCSRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendRCSWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have created a 5G message template by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation, and the template has been approved.</li>
     * <li>You have received the upstream message receipt from the user and obtained the rcs_id from the receipt.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>An interactive downstream message must be associated with the RcsID of the user\&quot;s upstream message.</li>
     * <li>You can only specify the rcs_id of the user\&quot;s upstream message for InReplyToRcsID. Do not specify the ID of a downstream message.</li>
     * <li>The sending result is pushed through a receipt message. The receipt contains BizId and OutId.</li>
     * </ul>
     * <h3>Supported scope</h3>
     * <ul>
     * <li>Supported carriers: China Mobile, China Unicom, and China Telecom.</li>
     * <li>Supported devices: The device operating system or SMS app must support 5G messages, and the corresponding switches must be turned on. Supported operating systems and SMS apps include:<ul>
     * <li>iPhone 11 or later with iOS 18.1 or later.</li>
     * <li>Huawei HarmonyOS 2.0, or EMUI 9.0 to 11.0, with Messages app version 11.1.0.551 or later.</li>
     * <li>Xiaomi 2 to 15 with SMS app version 12.3.2.7.</li>
     * <li>Honor Magic OS or Magic UI 4.0 or later with Smart SMS plugin 8.0.1.300 or later.</li>
     * <li>vivo devices with Android 7.0 or later, running FuntouchOS or OriginOS, with Quick App framework version 1.09.40900 or later and SMS app 6.0.0 or later.</li>
     * <li>OPPO devices with ColorOS 11 or later, or ColorOS 7.0 or later with Android 10 to 11, Quick App 5.7 or later, and SMS app 5.17 or later.</li>
     * <li>Samsung devices with One UI 4.1 or later and SMS app 13.2.20.13.</li>
     * </ul>
     * </li>
     * <li>You must also turn on switches for 5G, RCS messages, smart SMS recognition, rich media SMS, smart information services, and information card display on the mobile device based on the device model.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <ul>
     * <li>The queries per second (QPS) limit per user for this operation is 1,000. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</li>
     * <li>The maximum message sending rate is 300 messages per second. If the maximum rate is exceeded, messages are queued and sent one by one.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends an interactive downstream 5G message to reply to an upstream message from a user.</p>
     * 
     * @param request SendRCSReplyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendRCSReplyResponse
     */
    public SendRCSReplyResponse sendRCSReplyWithOptions(SendRCSReplyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.inReplyToRcsID)) {
            query.put("InReplyToRcsID", request.inReplyToRcsID);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumbers)) {
            query.put("PhoneNumbers", request.phoneNumbers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateParam)) {
            query.put("TemplateParam", request.templateParam);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendRCSReply"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendRCSReplyResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Before you begin</h3>
     * <ul>
     * <li>You have upgraded a text message signature to a 5G message signature by calling the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation.</li>
     * <li>You have created a 5G message template by calling the <a href="~~CreateRCSTemplate~~">CreateRCSTemplate</a> operation, and the template has been approved.</li>
     * <li>You have received the upstream message receipt from the user and obtained the rcs_id from the receipt.</li>
     * </ul>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>An interactive downstream message must be associated with the RcsID of the user\&quot;s upstream message.</li>
     * <li>You can only specify the rcs_id of the user\&quot;s upstream message for InReplyToRcsID. Do not specify the ID of a downstream message.</li>
     * <li>The sending result is pushed through a receipt message. The receipt contains BizId and OutId.</li>
     * </ul>
     * <h3>Supported scope</h3>
     * <ul>
     * <li>Supported carriers: China Mobile, China Unicom, and China Telecom.</li>
     * <li>Supported devices: The device operating system or SMS app must support 5G messages, and the corresponding switches must be turned on. Supported operating systems and SMS apps include:<ul>
     * <li>iPhone 11 or later with iOS 18.1 or later.</li>
     * <li>Huawei HarmonyOS 2.0, or EMUI 9.0 to 11.0, with Messages app version 11.1.0.551 or later.</li>
     * <li>Xiaomi 2 to 15 with SMS app version 12.3.2.7.</li>
     * <li>Honor Magic OS or Magic UI 4.0 or later with Smart SMS plugin 8.0.1.300 or later.</li>
     * <li>vivo devices with Android 7.0 or later, running FuntouchOS or OriginOS, with Quick App framework version 1.09.40900 or later and SMS app 6.0.0 or later.</li>
     * <li>OPPO devices with ColorOS 11 or later, or ColorOS 7.0 or later with Android 10 to 11, Quick App 5.7 or later, and SMS app 5.17 or later.</li>
     * <li>Samsung devices with One UI 4.1 or later and SMS app 13.2.20.13.</li>
     * </ul>
     * </li>
     * <li>You must also turn on switches for 5G, RCS messages, smart SMS recognition, rich media SMS, smart information services, and information card display on the mobile device based on the device model.</li>
     * </ul>
     * <h3>QPS limits</h3>
     * <ul>
     * <li>The queries per second (QPS) limit per user for this operation is 1,000. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</li>
     * <li>The maximum message sending rate is 300 messages per second. If the maximum rate is exceeded, messages are queued and sent one by one.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends an interactive downstream 5G message to reply to an upstream message from a user.</p>
     * 
     * @param request SendRCSReplyRequest
     * @return SendRCSReplyResponse
     */
    public SendRCSReplyResponse sendRCSReply(SendRCSReplyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendRCSReplyWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Use this API to send an SMS message to a single mobile number. This API also supports sending messages with the same signature and template variables to multiple mobile numbers, up to 1,000 per request. Note that bulk sending may experience some latency. If you need to send messages with different signatures or template variables to multiple recipients, use the <a href="https://help.aliyun.com/document_detail/419274.html">SendBatchSms</a> API, which supports up to 100 mobile numbers per request.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>For SMS messages sent to the Chinese mainland, we recommend setting the timeout period to 1 second or longer. If a timeout occurs, check the delivery receipt status before retrying the request. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">Timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">Retry mechanism</a>.</li>
     * <li>This API does not support idempotence for domestic, international, or multimedia SMS messages. You must implement your own idempotence controls to prevent sending duplicate messages during retries.</li>
     * <li>This is a billable API. For messages sent to the Chinese mainland, billing is based on the delivery receipt status from the carrier. You are not charged if the API call is successful but the carrier fails to deliver the message. For more information, see <a href="https://help.aliyun.com/document_detail/44340.html">Billing</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>This API has a queries per second (QPS) limit of 5,000 for each user. The system throttles calls that exceed this limit. To avoid throttling, use this API within the specified limit.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends an SMS message to one or more specified mobile numbers.</p>
     * 
     * @param request SendSmsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendSmsResponse
     */
    public SendSmsResponse sendSmsWithOptions(SendSmsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.outId)) {
            query.put("OutId", request.outId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneNumbers)) {
            query.put("PhoneNumbers", request.phoneNumbers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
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

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendSms"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendSmsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Use this API to send an SMS message to a single mobile number. This API also supports sending messages with the same signature and template variables to multiple mobile numbers, up to 1,000 per request. Note that bulk sending may experience some latency. If you need to send messages with different signatures or template variables to multiple recipients, use the <a href="https://help.aliyun.com/document_detail/419274.html">SendBatchSms</a> API, which supports up to 100 mobile numbers per request.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>For SMS messages sent to the Chinese mainland, we recommend setting the timeout period to 1 second or longer. If a timeout occurs, check the delivery receipt status before retrying the request. For more information about timeout and retry settings, see <a href="https://help.aliyun.com/document_detail/262079.html">Timeout mechanism</a> and <a href="https://help.aliyun.com/document_detail/262080.html">Retry mechanism</a>.</li>
     * <li>This API does not support idempotence for domestic, international, or multimedia SMS messages. You must implement your own idempotence controls to prevent sending duplicate messages during retries.</li>
     * <li>This is a billable API. For messages sent to the Chinese mainland, billing is based on the delivery receipt status from the carrier. You are not charged if the API call is successful but the carrier fails to deliver the message. For more information, see <a href="https://help.aliyun.com/document_detail/44340.html">Billing</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>This API has a queries per second (QPS) limit of 5,000 for each user. The system throttles calls that exceed this limit. To avoid throttling, use this API within the specified limit.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends an SMS message to one or more specified mobile numbers.</p>
     * 
     * @param request SendSmsRequest
     * @return SendSmsResponse
     */
    public SendSmsResponse sendSms(SendSmsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendSmsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sends a test verification code SMS message.</p>
     * 
     * @param request SendTestVerificationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendTestVerificationResponse
     */
    public SendTestVerificationResponse sendTestVerificationWithOptions(SendTestVerificationRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.phone)) {
            query.put("Phone", request.phone);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendTestVerification"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendTestVerificationResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sends a test verification code SMS message.</p>
     * 
     * @param request SendTestVerificationRequest
     * @return SendTestVerificationResponse
     */
    public SendTestVerificationResponse sendTestVerification(SendTestVerificationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendTestVerificationWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Metric description:</p>
     * <ul>
     * <li>OTP send volume: The number of verification codes sent.</li>
     * <li>OTP conversion volume: The number of verification codes converted. (The user successfully receives the verification code and reports it back.)
     * Conversion rate = OTP conversion volume / OTP send volume.<blockquote>
     * <p>The conversion rate feedback feature is somewhat intrusive to your business system. To prevent jitter in conversion rate API calls from affecting your business logic, consider the following:  - Use an asynchronous mode (such as a queue or event-driven approach) to call the API.  - Add a degradable solution to protect your business logic (such as manual degradation or automatic degradation using a circuit breaker).</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Reports the delivery status of each message (by MessageId) to the Alibaba Cloud international SMS platform.</p>
     * 
     * @param request SmsConversionIntlRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SmsConversionIntlResponse
     */
    public SmsConversionIntlResponse smsConversionIntlWithOptions(SmsConversionIntlRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.conversionTime)) {
            query.put("ConversionTime", request.conversionTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.delivered)) {
            query.put("Delivered", request.delivered);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messageId)) {
            query.put("MessageId", request.messageId);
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
            new TeaPair("action", "SmsConversionIntl"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SmsConversionIntlResponse());
    }

    /**
     * <b>description</b> :
     * <p>Metric description:</p>
     * <ul>
     * <li>OTP send volume: The number of verification codes sent.</li>
     * <li>OTP conversion volume: The number of verification codes converted. (The user successfully receives the verification code and reports it back.)
     * Conversion rate = OTP conversion volume / OTP send volume.<blockquote>
     * <p>The conversion rate feedback feature is somewhat intrusive to your business system. To prevent jitter in conversion rate API calls from affecting your business logic, consider the following:  - Use an asynchronous mode (such as a queue or event-driven approach) to call the API.  - Add a degradable solution to protect your business logic (such as manual degradation or automatic degradation using a circuit breaker).</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Reports the delivery status of each message (by MessageId) to the Alibaba Cloud international SMS platform.</p>
     * 
     * @param request SmsConversionIntlRequest
     * @return SmsConversionIntlResponse
     */
    public SmsConversionIntlResponse smsConversionIntl(SmsConversionIntlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.smsConversionIntlWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before submitting an application, read the <a href="https://help.aliyun.com/document_detail/2384377.html">Qualification material instructions</a> and prepare the relevant qualification materials.</li>
     * <li>Currently, only users who have completed <strong>verify your identity - Enterprise account</strong> can use the API to apply for SMS qualifications. If your current Alibaba Cloud account has completed <strong>verify your identity - Individual account</strong>, apply for qualifications through the SMS Service <a href="https://dysms.console.aliyun.com/domestic/text/qualification/add">console</a>, or <a href="https://help.aliyun.com/document_detail/37178.html">upgrade to verify your identity - Enterprise account</a>. <a href="https://myaccount.console.aliyun.com/cert-info">View my account verification type</a></li>
     * <li>Batch applications for SMS qualifications are not supported. Leave an interval of at least 5 seconds between applications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Applies for an SMS qualification. According to the real-name registration requirements of the Ministry of Industry and Information Technology (MIIT) and carriers, qualification certificate information of the signature owner is required for domestic SMS messages. Apply for an SMS qualification before applying for signatures and templates.</p>
     * 
     * @param tmpReq SubmitSmsQualificationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitSmsQualificationResponse
     */
    public SubmitSmsQualificationResponse submitSmsQualificationWithOptions(SubmitSmsQualificationRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SubmitSmsQualificationShrinkRequest request = new SubmitSmsQualificationShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.businessLicensePics)) {
            request.businessLicensePicsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.businessLicensePics, "BusinessLicensePics", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.otherFiles)) {
            request.otherFilesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.otherFiles, "OtherFiles", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adminIDCardExpDate)) {
            query.put("AdminIDCardExpDate", request.adminIDCardExpDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminIDCardFrontFace)) {
            query.put("AdminIDCardFrontFace", request.adminIDCardFrontFace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminIDCardNo)) {
            query.put("AdminIDCardNo", request.adminIDCardNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminIDCardPic)) {
            query.put("AdminIDCardPic", request.adminIDCardPic);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminIDCardType)) {
            query.put("AdminIDCardType", request.adminIDCardType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminName)) {
            query.put("AdminName", request.adminName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminPhoneNo)) {
            query.put("AdminPhoneNo", request.adminPhoneNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessLicensePicsShrink)) {
            query.put("BusinessLicensePics", request.businessLicensePicsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bussinessLicenseExpDate)) {
            query.put("BussinessLicenseExpDate", request.bussinessLicenseExpDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.certifyCode)) {
            query.put("CertifyCode", request.certifyCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.companyName)) {
            query.put("CompanyName", request.companyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.companyType)) {
            query.put("CompanyType", request.companyType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonIDCardNo)) {
            query.put("LegalPersonIDCardNo", request.legalPersonIDCardNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonIDCardType)) {
            query.put("LegalPersonIDCardType", request.legalPersonIDCardType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonIdCardBackSide)) {
            query.put("LegalPersonIdCardBackSide", request.legalPersonIdCardBackSide);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonIdCardEffTime)) {
            query.put("LegalPersonIdCardEffTime", request.legalPersonIdCardEffTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonIdCardFrontSide)) {
            query.put("LegalPersonIdCardFrontSide", request.legalPersonIdCardFrontSide);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonName)) {
            query.put("LegalPersonName", request.legalPersonName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.organizationCode)) {
            query.put("OrganizationCode", request.organizationCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherFilesShrink)) {
            query.put("OtherFiles", request.otherFilesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualificationName)) {
            query.put("QualificationName", request.qualificationName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useBySelf)) {
            query.put("UseBySelf", request.useBySelf);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.whetherShare)) {
            query.put("WhetherShare", request.whetherShare);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitSmsQualification"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitSmsQualificationResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before submitting an application, read the <a href="https://help.aliyun.com/document_detail/2384377.html">Qualification material instructions</a> and prepare the relevant qualification materials.</li>
     * <li>Currently, only users who have completed <strong>verify your identity - Enterprise account</strong> can use the API to apply for SMS qualifications. If your current Alibaba Cloud account has completed <strong>verify your identity - Individual account</strong>, apply for qualifications through the SMS Service <a href="https://dysms.console.aliyun.com/domestic/text/qualification/add">console</a>, or <a href="https://help.aliyun.com/document_detail/37178.html">upgrade to verify your identity - Enterprise account</a>. <a href="https://myaccount.console.aliyun.com/cert-info">View my account verification type</a></li>
     * <li>Batch applications for SMS qualifications are not supported. Leave an interval of at least 5 seconds between applications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Applies for an SMS qualification. According to the real-name registration requirements of the Ministry of Industry and Information Technology (MIIT) and carriers, qualification certificate information of the signature owner is required for domestic SMS messages. Apply for an SMS qualification before applying for signatures and templates.</p>
     * 
     * @param request SubmitSmsQualificationRequest
     * @return SubmitSmsQualificationResponse
     */
    public SubmitSmsQualificationResponse submitSmsQualification(SubmitSmsQualificationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.submitSmsQualificationWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Each template can have up to 20 tags attached.</li>
     * <li>Tag keys must be unique for the same template. If two tags with the same key but different values are set for a template, the new value overwrites the old value.</li>
     * <li>This feature applies only to China site domestic text messages of Short Message Service.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API call is throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Tags can mark resources, allowing enterprises or individuals to categorize templates of the same type for easier search and resource aggregation. Calls this operation to attach tags to SMS templates.</p>
     * 
     * @param request TagResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResourcesWithOptions(TagResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prodCode)) {
            query.put("ProdCode", request.prodCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TagResources"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TagResourcesResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Each template can have up to 20 tags attached.</li>
     * <li>Tag keys must be unique for the same template. If two tags with the same key but different values are set for a template, the new value overwrites the old value.</li>
     * <li>This feature applies only to China site domestic text messages of Short Message Service.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 50 calls per second. If this limit is exceeded, the API call is throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * <b>summary</b> : 
     * <p>Tags can mark resources, allowing enterprises or individuals to categorize templates of the same type for easier search and resource aggregation. Calls this operation to attach tags to SMS templates.</p>
     * 
     * @param request TagResourcesRequest
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResources(TagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.tagResourcesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user for this operation is 50 calls per second. If the limit is exceeded, API calls will be throttled, which may affect your business. Please call the operation reasonably.</p>
     * 
     * <b>summary</b> : 
     * <p>Tags can mark resources, allowing enterprises or individuals to categorize templates of the same type for easier search and resource aggregation. If a template is no longer applicable to its currently bound tags, you can unbind the tags from the template. You can delete a single tag or delete tags in batches.</p>
     * 
     * @param request UntagResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResourcesWithOptions(UntagResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.all)) {
            query.put("All", request.all);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.prodCode)) {
            query.put("ProdCode", request.prodCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagKey)) {
            query.put("TagKey", request.tagKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UntagResources"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UntagResourcesResponse());
    }

    /**
     * <b>description</b> :
     * <h3>QPS limit</h3>
     * <p>The QPS limit per user for this operation is 50 calls per second. If the limit is exceeded, API calls will be throttled, which may affect your business. Please call the operation reasonably.</p>
     * 
     * <b>summary</b> : 
     * <p>Tags can mark resources, allowing enterprises or individuals to categorize templates of the same type for easier search and resource aggregation. If a template is no longer applicable to its currently bound tags, you can unbind the tags from the template. You can delete a single tag or delete tags in batches.</p>
     * 
     * @param request UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResources(UntagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.untagResourcesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>修改验证码签名</p>
     * 
     * @param request UpdateExtCodeSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateExtCodeSignResponse
     */
    public UpdateExtCodeSignResponse updateExtCodeSignWithOptions(UpdateExtCodeSignRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.existExtCode)) {
            query.put("ExistExtCode", request.existExtCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.newExtCode)) {
            query.put("NewExtCode", request.newExtCode);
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

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateExtCodeSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateExtCodeSignResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>修改验证码签名</p>
     * 
     * @param request UpdateExtCodeSignRequest
     * @return UpdateExtCodeSignResponse
     */
    public UpdateExtCodeSignResponse updateExtCodeSign(UpdateExtCodeSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateExtCodeSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Use the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation to upgrade a text SMS signature to a 5G message signature.</p>
     * <h2>Instructions</h2>
     * <ul>
     * <li>The edited signature information is resubmitted for review and takes effect after approval.</li>
     * <li>The signature name SignName cannot be modified. It is used only to locate the 5G signature to edit.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for this operation is 50 calls per second per user. Requests that exceed this limit are throttled. Use this operation responsibly.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the signature information of an existing 5G message signature.</p>
     * 
     * @param request UpdateRCSSignatureRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateRCSSignatureResponse
     */
    public UpdateRCSSignatureResponse updateRCSSignatureWithOptions(UpdateRCSSignatureRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.category)) {
            query.put("Category", request.category);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.latitude)) {
            query.put("Latitude", request.latitude);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.logo)) {
            query.put("Logo", request.logo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.longitude)) {
            query.put("Longitude", request.longitude);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.officeAddress)) {
            query.put("OfficeAddress", request.officeAddress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceEmail)) {
            query.put("ServiceEmail", request.serviceEmail);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.servicePhone)) {
            query.put("ServicePhone", request.servicePhone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceTerms)) {
            query.put("ServiceTerms", request.serviceTerms);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceWebsite)) {
            query.put("ServiceWebsite", request.serviceWebsite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateRCSSignature"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateRCSSignatureResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <p>Use the <a href="~~UpgradeToRCSSignature~~">UpgradeToRCSSignature</a> operation to upgrade a text SMS signature to a 5G message signature.</p>
     * <h2>Instructions</h2>
     * <ul>
     * <li>The edited signature information is resubmitted for review and takes effect after approval.</li>
     * <li>The signature name SignName cannot be modified. It is used only to locate the 5G signature to edit.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The QPS limit for this operation is 50 calls per second per user. Requests that exceed this limit are throttled. Use this operation responsibly.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the signature information of an existing 5G message signature.</p>
     * 
     * @param request UpdateRCSSignatureRequest
     * @return UpdateRCSSignatureResponse
     */
    public UpdateRCSSignatureResponse updateRCSSignature(UpdateRCSSignatureRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateRCSSignatureWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Qualifications under review cannot be modified. Wait for the review process to finish or <a href="https://dysms.console.aliyun.com/domestic/text/qualification">withdraw the application</a> in the Short Message Service console before making modifications.</li>
     * <li>Modified SMS qualifications <strong>must be reviewed again</strong> (including approved qualifications). Upload materials that meet the specifications according to the <a href="https://help.aliyun.com/document_detail/2384377.html">qualification material instructions</a>.</li>
     * <li>You <strong>cannot modify</strong> the qualification name, application purpose, or unified social credit code.</li>
     * <li>Batch modification of SMS qualifications is not supported. Leave an interval of at least 5 seconds between modifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits a modification request to update SMS qualification information. The qualification re-enters the review process after submission.</p>
     * 
     * @param tmpReq UpdateSmsQualificationRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSmsQualificationResponse
     */
    public UpdateSmsQualificationResponse updateSmsQualificationWithOptions(UpdateSmsQualificationRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateSmsQualificationShrinkRequest request = new UpdateSmsQualificationShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.businessLicensePics)) {
            request.businessLicensePicsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.businessLicensePics, "BusinessLicensePics", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.otherFiles)) {
            request.otherFilesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.otherFiles, "OtherFiles", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adminIDCardExpDate)) {
            query.put("AdminIDCardExpDate", request.adminIDCardExpDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminIDCardFrontFace)) {
            query.put("AdminIDCardFrontFace", request.adminIDCardFrontFace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminIDCardNo)) {
            query.put("AdminIDCardNo", request.adminIDCardNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminIDCardPic)) {
            query.put("AdminIDCardPic", request.adminIDCardPic);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminIDCardType)) {
            query.put("AdminIDCardType", request.adminIDCardType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminName)) {
            query.put("AdminName", request.adminName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.adminPhoneNo)) {
            query.put("AdminPhoneNo", request.adminPhoneNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessLicensePicsShrink)) {
            query.put("BusinessLicensePics", request.businessLicensePicsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bussinessLicenseExpDate)) {
            query.put("BussinessLicenseExpDate", request.bussinessLicenseExpDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.certifyCode)) {
            query.put("CertifyCode", request.certifyCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.companyName)) {
            query.put("CompanyName", request.companyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonIDCardNo)) {
            query.put("LegalPersonIDCardNo", request.legalPersonIDCardNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonIDCardType)) {
            query.put("LegalPersonIDCardType", request.legalPersonIDCardType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonIdCardBackSide)) {
            query.put("LegalPersonIdCardBackSide", request.legalPersonIdCardBackSide);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonIdCardEffTime)) {
            query.put("LegalPersonIdCardEffTime", request.legalPersonIdCardEffTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonIdCardFrontSide)) {
            query.put("LegalPersonIdCardFrontSide", request.legalPersonIdCardFrontSide);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.legalPersonName)) {
            query.put("LegalPersonName", request.legalPersonName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderId)) {
            query.put("OrderId", request.orderId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.otherFilesShrink)) {
            query.put("OtherFiles", request.otherFilesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualificationGroupId)) {
            query.put("QualificationGroupId", request.qualificationGroupId);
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
            new TeaPair("action", "UpdateSmsQualification"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSmsQualificationResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Qualifications under review cannot be modified. Wait for the review process to finish or <a href="https://dysms.console.aliyun.com/domestic/text/qualification">withdraw the application</a> in the Short Message Service console before making modifications.</li>
     * <li>Modified SMS qualifications <strong>must be reviewed again</strong> (including approved qualifications). Upload materials that meet the specifications according to the <a href="https://help.aliyun.com/document_detail/2384377.html">qualification material instructions</a>.</li>
     * <li>You <strong>cannot modify</strong> the qualification name, application purpose, or unified social credit code.</li>
     * <li>Batch modification of SMS qualifications is not supported. Leave an interval of at least 5 seconds between modifications.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Submits a modification request to update SMS qualification information. The qualification re-enters the review process after submission.</p>
     * 
     * @param request UpdateSmsQualificationRequest
     * @return UpdateSmsQualificationResponse
     */
    public UpdateSmsQualificationResponse updateSmsQualification(UpdateSmsQualificationRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateSmsQualificationWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original API operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating the signature and template API operations of Short Message Service</a>.</li>
     * <li>You can modify signatures that <strong>failed the review</strong> or <strong>have been approved</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>. Call this API operation to modify the signature and resubmit it for review.</li>
     * <li>This API operation does not support editing the name of a signature that <strong>failed the review</strong>. To edit the name, go to the console. <a href="https://dysms.console.aliyun.com/domestic/text/sign">Short Message Service signature console</a>.</li>
     * <li>Signature information applied for through API operations is synchronized to the Short Message Service console. For related operations on signatures in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Modifies SMS signatures that have failed the review or have been approved. After the modification, an autocommit is performed to commit the signature for review, and the signature enters the pending review state.</p>
     * 
     * @param tmpReq UpdateSmsSignRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSmsSignResponse
     */
    public UpdateSmsSignResponse updateSmsSignWithOptions(UpdateSmsSignRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateSmsSignShrinkRequest request = new UpdateSmsSignShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.moreData)) {
            request.moreDataShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.moreData, "MoreData", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appIcpRecordId)) {
            query.put("AppIcpRecordId", request.appIcpRecordId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.applySceneContent)) {
            query.put("ApplySceneContent", request.applySceneContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authorizationLetterId)) {
            query.put("AuthorizationLetterId", request.authorizationLetterId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.moreDataShrink)) {
            query.put("MoreData", request.moreDataShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualificationId)) {
            query.put("QualificationId", request.qualificationId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signSource)) {
            query.put("SignSource", request.signSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signType)) {
            query.put("SignType", request.signType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.thirdParty)) {
            query.put("ThirdParty", request.thirdParty);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trademarkId)) {
            query.put("TrademarkId", request.trademarkId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSmsSign"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSmsSignResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original API operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating the signature and template API operations of Short Message Service</a>.</li>
     * <li>You can modify signatures that <strong>failed the review</strong> or <strong>have been approved</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>. Call this API operation to modify the signature and resubmit it for review.</li>
     * <li>This API operation does not support editing the name of a signature that <strong>failed the review</strong>. To edit the name, go to the console. <a href="https://dysms.console.aliyun.com/domestic/text/sign">Short Message Service signature console</a>.</li>
     * <li>Signature information applied for through API operations is synchronized to the Short Message Service console. For related operations on signatures in the console, see <a href="https://help.aliyun.com/document_detail/108073.html">SMS signatures</a>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Modifies SMS signatures that have failed the review or have been approved. After the modification, an autocommit is performed to commit the signature for review, and the signature enters the pending review state.</p>
     * 
     * @param request UpdateSmsSignRequest
     * @return UpdateSmsSignResponse
     */
    public UpdateSmsSignResponse updateSmsSign(UpdateSmsSignRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateSmsSignWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating signature and Related operations for Short Message Service</a>.</li>
     * <li>Only templates that failed the review can be modified. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, modify the template by calling this operation, and resubmit it for review.</li>
     * <li>Template modifications made through this operation are synchronized to the Short Message Service console. For console-based Related operations, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies an SMS template that failed the review. The modified template is automatically submitted for review after this operation is called.</p>
     * 
     * @param tmpReq UpdateSmsTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateSmsTemplateResponse
     */
    public UpdateSmsTemplateResponse updateSmsTemplateWithOptions(UpdateSmsTemplateRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateSmsTemplateShrinkRequest request = new UpdateSmsTemplateShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.moreData)) {
            request.moreDataShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.moreData, "MoreData", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.applySceneContent)) {
            query.put("ApplySceneContent", request.applySceneContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.intlType)) {
            query.put("IntlType", request.intlType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.moreDataShrink)) {
            query.put("MoreData", request.moreDataShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.relatedSignName)) {
            query.put("RelatedSignName", request.relatedSignName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remark)) {
            query.put("Remark", request.remark);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerAccount)) {
            query.put("ResourceOwnerAccount", request.resourceOwnerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceOwnerId)) {
            query.put("ResourceOwnerId", request.resourceOwnerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.saleSkuCode)) {
            query.put("SaleSkuCode", request.saleSkuCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateCode)) {
            query.put("TemplateCode", request.templateCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateContent)) {
            query.put("TemplateContent", request.templateContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateName)) {
            query.put("TemplateName", request.templateName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateRule)) {
            query.put("TemplateRule", request.templateRule);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.templateType)) {
            query.put("TemplateType", request.templateType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.trafficDriving)) {
            query.put("TrafficDriving", request.trafficDriving);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateSmsTemplate"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateSmsTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For details about the changes between the new and original operations, see <a href="https://help.aliyun.com/document_detail/2806975.html">Announcement on updating signature and Related operations for Short Message Service</a>.</li>
     * <li>Only templates that failed the review can be modified. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, modify the template by calling this operation, and resubmit it for review.</li>
     * <li>Template modifications made through this operation are synchronized to the Short Message Service console. For console-based Related operations, see <a href="https://help.aliyun.com/document_detail/108085.html">SMS templates</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The single-user QPS limit for this operation is 1,000 calls per second. If this limit is exceeded, the API calls are throttled, which may affect your business. Call this operation as appropriate.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies an SMS template that failed the review. The modified template is automatically submitted for review after this operation is called.</p>
     * 
     * @param request UpdateSmsTemplateRequest
     * @return UpdateSmsTemplateResponse
     */
    public UpdateSmsTemplateResponse updateSmsTemplate(UpdateSmsTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateSmsTemplateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Upgrades an approved SMS signature to a 5G message signature. After a successful upgrade, the system assigns a unique SignId and ChatbotCode to the signature for use in subsequent 5G message sending.</p>
     * <h2>Before you begin</h2>
     * <ul>
     * <li>You have created an SMS signature in the SMS console, and the signature approval status is <strong>Approved</strong>.</li>
     * <li>You have activated the 5G message service.</li>
     * </ul>
     * <h2>Usage notes</h2>
     * <ul>
     * <li>After you submit a signature upgrade, the carrier must review it.</li>
     * <li>The fileKey for the Logo and BackgroundImage parameters must be obtained by uploading files through the <a href="~~GetOSSInfoForUploadFile~~">GetOSSInfoForUploadFile</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Upgrades an approved SMS signature to a 5G message signature.</p>
     * 
     * @param request UpgradeToRCSSignatureRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpgradeToRCSSignatureResponse
     */
    public UpgradeToRCSSignatureResponse upgradeToRCSSignatureWithOptions(UpgradeToRCSSignatureRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.category)) {
            query.put("Category", request.category);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.latitude)) {
            query.put("Latitude", request.latitude);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.logo)) {
            query.put("Logo", request.logo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.longitude)) {
            query.put("Longitude", request.longitude);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.officeAddress)) {
            query.put("OfficeAddress", request.officeAddress);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceEmail)) {
            query.put("ServiceEmail", request.serviceEmail);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.servicePhone)) {
            query.put("ServicePhone", request.servicePhone);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceTerms)) {
            query.put("ServiceTerms", request.serviceTerms);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serviceWebsite)) {
            query.put("ServiceWebsite", request.serviceWebsite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.signName)) {
            query.put("SignName", request.signName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpgradeToRCSSignature"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpgradeToRCSSignatureResponse());
    }

    /**
     * <b>description</b> :
     * <p>Upgrades an approved SMS signature to a 5G message signature. After a successful upgrade, the system assigns a unique SignId and ChatbotCode to the signature for use in subsequent 5G message sending.</p>
     * <h2>Before you begin</h2>
     * <ul>
     * <li>You have created an SMS signature in the SMS console, and the signature approval status is <strong>Approved</strong>.</li>
     * <li>You have activated the 5G message service.</li>
     * </ul>
     * <h2>Usage notes</h2>
     * <ul>
     * <li>After you submit a signature upgrade, the carrier must review it.</li>
     * <li>The fileKey for the Logo and BackgroundImage parameters must be obtained by uploading files through the <a href="~~GetOSSInfoForUploadFile~~">GetOSSInfoForUploadFile</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Upgrades an approved SMS signature to a 5G message signature.</p>
     * 
     * @param request UpgradeToRCSSignatureRequest
     * @return UpgradeToRCSSignatureResponse
     */
    public UpgradeToRCSSignatureResponse upgradeToRCSSignature(UpgradeToRCSSignatureRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.upgradeToRCSSignatureWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Call the <a href="~~RequiredPhoneCode~~">Get phone verification code</a> operation first. Alibaba Cloud will send an SMS verification code to the phone number you provided.</li>
     * <li>This operation does not affect the SMS qualification application process and is only used to verify the SMS verification code. When actually applying, pass the verification code in the <code>CertifyCode</code> parameter of the <a href="~~SubmitSmsQualification~~">Apply for SMS qualification</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Verifies the phone number and the verification code received when applying for SMS qualifications, which requires administrator phone number verification.</p>
     * 
     * @param request ValidPhoneCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ValidPhoneCodeResponse
     */
    public ValidPhoneCodeResponse validPhoneCodeWithOptions(ValidPhoneCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.certifyCode)) {
            query.put("CertifyCode", request.certifyCode);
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

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ValidPhoneCode"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ValidPhoneCodeResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Call the <a href="~~RequiredPhoneCode~~">Get phone verification code</a> operation first. Alibaba Cloud will send an SMS verification code to the phone number you provided.</li>
     * <li>This operation does not affect the SMS qualification application process and is only used to verify the SMS verification code. When actually applying, pass the verification code in the <code>CertifyCode</code> parameter of the <a href="~~SubmitSmsQualification~~">Apply for SMS qualification</a> operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Verifies the phone number and the verification code received when applying for SMS qualifications, which requires administrator phone number verification.</p>
     * 
     * @param request ValidPhoneCodeRequest
     * @return ValidPhoneCodeResponse
     */
    public ValidPhoneCodeResponse validPhoneCode(ValidPhoneCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.validPhoneCodeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>物流短信运单号校验</p>
     * 
     * @param request VerifyLogisticsSmsMailNoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return VerifyLogisticsSmsMailNoResponse
     */
    public VerifyLogisticsSmsMailNoResponse verifyLogisticsSmsMailNoWithOptions(VerifyLogisticsSmsMailNoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expressCompanyCode)) {
            query.put("ExpressCompanyCode", request.expressCompanyCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mailNo)) {
            query.put("MailNo", request.mailNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ownerId)) {
            query.put("OwnerId", request.ownerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.platformCompanyCode)) {
            query.put("PlatformCompanyCode", request.platformCompanyCode);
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
            new TeaPair("action", "VerifyLogisticsSmsMailNo"),
            new TeaPair("version", "2017-05-25"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VerifyLogisticsSmsMailNoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>物流短信运单号校验</p>
     * 
     * @param request VerifyLogisticsSmsMailNoRequest
     * @return VerifyLogisticsSmsMailNoResponse
     */
    public VerifyLogisticsSmsMailNoResponse verifyLogisticsSmsMailNo(VerifyLogisticsSmsMailNoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.verifyLogisticsSmsMailNoWithOptions(request, runtime);
    }
}
