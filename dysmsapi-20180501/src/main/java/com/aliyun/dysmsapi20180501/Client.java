// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501;

import com.aliyun.tea.*;
import com.aliyun.dysmsapi20180501.models.*;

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
     * <b>description</b> :
     * <ul>
     * <li>This operation does not support sending text messages to the Chinese mainland.</li>
     * <li>The BatchSendMessageToGlobe operation is mainly used for sending small batches of promotional and notification text messages. To send text messages in large batches, use the quick send feature in the Short Message Service (SMS) console.</li>
     * <li>If you have requirements for text message timeliness, use the <a href="https://www.alibabacloud.com/help/zh/sms/developer-reference/api-dysmsapi-2018-05-01-batchsendmessagetoglobe">SendMessageToGlobe</a> operation.</li>
     * <li>In a single request, you can send text messages to up to 1,000 mobile phone numbers.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The queries per second (QPS) limit for a single user (the same Alibaba Cloud account) is 1 call per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends text messages in batches to destinations outside the Chinese mainland.</p>
     * 
     * @param request BatchSendMessageToGlobeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchSendMessageToGlobeResponse
     */
    public BatchSendMessageToGlobeResponse batchSendMessageToGlobeWithOptions(BatchSendMessageToGlobeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channelId)) {
            query.put("ChannelId", request.channelId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            query.put("From", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.message)) {
            query.put("Message", request.message);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            query.put("To", request.to);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.validityPeriod)) {
            query.put("ValidityPeriod", request.validityPeriod);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchSendMessageToGlobe"),
            new TeaPair("version", "2018-05-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchSendMessageToGlobeResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation does not support sending text messages to the Chinese mainland.</li>
     * <li>The BatchSendMessageToGlobe operation is mainly used for sending small batches of promotional and notification text messages. To send text messages in large batches, use the quick send feature in the Short Message Service (SMS) console.</li>
     * <li>If you have requirements for text message timeliness, use the <a href="https://www.alibabacloud.com/help/zh/sms/developer-reference/api-dysmsapi-2018-05-01-batchsendmessagetoglobe">SendMessageToGlobe</a> operation.</li>
     * <li>In a single request, you can send text messages to up to 1,000 mobile phone numbers.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The queries per second (QPS) limit for a single user (the same Alibaba Cloud account) is 1 call per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends text messages in batches to destinations outside the Chinese mainland.</p>
     * 
     * @param request BatchSendMessageToGlobeRequest
     * @return BatchSendMessageToGlobeResponse
     */
    public BatchSendMessageToGlobeResponse batchSendMessageToGlobe(BatchSendMessageToGlobeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.batchSendMessageToGlobeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Metric descriptions:</p>
     * <ul>
     * <li>OTP sent: The number of OTP messages sent.</li>
     * <li>OTP conversions: The number of OTP conversions. (The user successfully receives the verification code, and the event is reported back.)
     * Conversion rate = OTP conversions / OTP sent.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Reports SMS conversion rate statistics to the Alibaba Cloud international SMS platform.</p>
     * 
     * @param request ConversionDataRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ConversionDataResponse
     */
    public ConversionDataResponse conversionDataWithOptions(ConversionDataRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.conversionRate)) {
            body.put("ConversionRate", request.conversionRate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportTime)) {
            body.put("ReportTime", request.reportTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ConversionData"),
            new TeaPair("version", "2018-05-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ConversionDataResponse());
    }

    /**
     * <b>description</b> :
     * <p>Metric descriptions:</p>
     * <ul>
     * <li>OTP sent: The number of OTP messages sent.</li>
     * <li>OTP conversions: The number of OTP conversions. (The user successfully receives the verification code, and the event is reported back.)
     * Conversion rate = OTP conversions / OTP sent.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Reports SMS conversion rate statistics to the Alibaba Cloud international SMS platform.</p>
     * 
     * @param request ConversionDataRequest
     * @return ConversionDataResponse
     */
    public ConversionDataResponse conversionData(ConversionDataRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.conversionDataWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>QPS limits</h3>
     * <p>The queries per second (QPS) limit on this API operation for a single user (within the same Alibaba Cloud account) is 300 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this API operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the SMS delivery records by using the message ID.</p>
     * 
     * @param request QueryMessageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryMessageResponse
     */
    public QueryMessageResponse queryMessageWithOptions(QueryMessageRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.messageId)) {
            query.put("MessageId", request.messageId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryMessage"),
            new TeaPair("version", "2018-05-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryMessageResponse());
    }

    /**
     * <b>description</b> :
     * <h3>QPS limits</h3>
     * <p>The queries per second (QPS) limit on this API operation for a single user (within the same Alibaba Cloud account) is 300 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this API operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the SMS delivery records by using the message ID.</p>
     * 
     * @param request QueryMessageRequest
     * @return QueryMessageResponse
     */
    public QueryMessageResponse queryMessage(QueryMessageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryMessageWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can invoke this operation to send text messages to Hong Kong (China), Macao (China), Taiwan (China), and regions outside the Chinese mainland, or manually send text messages on the <a href="https://sms.console.alibabacloud.com/batch">Send node</a> interface.</li>
     * <li>This operation does not support sending text messages to the Chinese mainland.</li>
     * <li>Resource plans cannot be used when your account has an overdue payment. Check your <a href="https://home.console.alibabacloud.com/home/dashboard/ProductAndService">account balance</a> and <a href="https://sms-intl.console.aliyun.com/expense">resource plan balance</a> before you invoke this operation.</li>
     * <li>Short Message Service (SMS) on the international site is billed based on the commit status of text messages. You are still charged even if the carrier receipt indicates &quot;failed&quot;. For details about resource plans and the pay-as-you-go billing method, see <a href="https://www.alibabacloud.com/help/zh/sms/product-overview/pricing">Billing</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The queries per second (QPS) limit for a single user (the same Alibaba Cloud account) on this operation is 2,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends a text message to Hong Kong (China), Macao (China), Taiwan (China), and regions outside the Chinese mainland.</p>
     * 
     * @param request SendMessageToGlobeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendMessageToGlobeResponse
     */
    public SendMessageToGlobeResponse sendMessageToGlobeWithOptions(SendMessageToGlobeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channelId)) {
            query.put("ChannelId", request.channelId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            query.put("From", request.from);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.message)) {
            query.put("Message", request.message);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            query.put("To", request.to);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.validityPeriod)) {
            query.put("ValidityPeriod", request.validityPeriod);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendMessageToGlobe"),
            new TeaPair("version", "2018-05-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendMessageToGlobeResponse());
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can invoke this operation to send text messages to Hong Kong (China), Macao (China), Taiwan (China), and regions outside the Chinese mainland, or manually send text messages on the <a href="https://sms.console.alibabacloud.com/batch">Send node</a> interface.</li>
     * <li>This operation does not support sending text messages to the Chinese mainland.</li>
     * <li>Resource plans cannot be used when your account has an overdue payment. Check your <a href="https://home.console.alibabacloud.com/home/dashboard/ProductAndService">account balance</a> and <a href="https://sms-intl.console.aliyun.com/expense">resource plan balance</a> before you invoke this operation.</li>
     * <li>Short Message Service (SMS) on the international site is billed based on the commit status of text messages. You are still charged even if the carrier receipt indicates &quot;failed&quot;. For details about resource plans and the pay-as-you-go billing method, see <a href="https://www.alibabacloud.com/help/zh/sms/product-overview/pricing">Billing</a>.</li>
     * </ul>
     * <h3>QPS limit</h3>
     * <p>The queries per second (QPS) limit for a single user (the same Alibaba Cloud account) on this operation is 2,000 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation at a reasonable frequency.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends a text message to Hong Kong (China), Macao (China), Taiwan (China), and regions outside the Chinese mainland.</p>
     * 
     * @param request SendMessageToGlobeRequest
     * @return SendMessageToGlobeResponse
     */
    public SendMessageToGlobeResponse sendMessageToGlobe(SendMessageToGlobeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendMessageToGlobeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <p>The SendMessageWithTemplate operation only supports sending text messages to the Chinese mainland.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends a text message by using a message template. This operation supports sending text messages only to the Chinese mainland.</p>
     * 
     * @param request SendMessageWithTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendMessageWithTemplateResponse
     */
    public SendMessageWithTemplateResponse sendMessageWithTemplateWithOptions(SendMessageWithTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channelId)) {
            query.put("ChannelId", request.channelId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.from)) {
            query.put("From", request.from);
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

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            query.put("To", request.to);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.validityPeriod)) {
            query.put("ValidityPeriod", request.validityPeriod);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendMessageWithTemplate"),
            new TeaPair("version", "2018-05-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendMessageWithTemplateResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <p>The SendMessageWithTemplate operation only supports sending text messages to the Chinese mainland.</p>
     * 
     * <b>summary</b> : 
     * <p>Sends a text message by using a message template. This operation supports sending text messages only to the Chinese mainland.</p>
     * 
     * @param request SendMessageWithTemplateRequest
     * @return SendMessageWithTemplateResponse
     */
    public SendMessageWithTemplateResponse sendMessageWithTemplate(SendMessageWithTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendMessageWithTemplateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Sends an RCS text, image, video, standalone card, or carousel message to an international mobile phone number. This operation is only supported for international site customers who have activated the international SMS and RCS services. Before calling this operation, ensure that the agent used for sending is registered in the target country or region and the carrier network. The operation synchronously returns the acceptance result. Confirm the delivery and read statuses through receipts.</p>
     * 
     * @param tmpReq SendRcsMessageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendRcsMessageResponse
     */
    public SendRcsMessageResponse sendRcsMessageWithOptions(SendRcsMessageRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SendRcsMessageShrinkRequest request = new SendRcsMessageShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.content)) {
            request.contentShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.content, "Content", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            query.put("AgentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contentShrink)) {
            query.put("Content", request.contentShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.extra)) {
            query.put("Extra", request.extra);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recipient)) {
            query.put("Recipient", request.recipient);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendRcsMessage"),
            new TeaPair("version", "2018-05-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendRcsMessageResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Sends an RCS text, image, video, standalone card, or carousel message to an international mobile phone number. This operation is only supported for international site customers who have activated the international SMS and RCS services. Before calling this operation, ensure that the agent used for sending is registered in the target country or region and the carrier network. The operation synchronously returns the acceptance result. Confirm the delivery and read statuses through receipts.</p>
     * 
     * @param request SendRcsMessageRequest
     * @return SendRcsMessageResponse
     */
    public SendRcsMessageResponse sendRcsMessage(SendRcsMessageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendRcsMessageWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Metric description:</p>
     * <ul>
     * <li>OTP sent: The number of verification codes sent.</li>
     * <li>OTP conversions: The number of verification codes successfully received and reported back by users.
     * Conversion rate = OTP conversions / OTP sent.<blockquote>
     * <p>The conversion rate feedback feature may intrude on your business system to some extent. To prevent API call fluctuations from affecting your business logic, consider the following measures:</p>
     * </blockquote>
     * </li>
     * <li>Use an asynchronous mode, such as a queue or event-driven approach, to call the API.</li>
     * <li>Implement a fallback mechanism to protect your business logic, such as manual fallback or automatic fallback by using a circuit breaker.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Reports the delivery status of the SMS message corresponding to each message ID to the Alibaba Cloud international SMS platform.</p>
     * 
     * @param request SmsConversionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SmsConversionResponse
     */
    public SmsConversionResponse smsConversionWithOptions(SmsConversionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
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

        if (!com.aliyun.teautil.Common.isUnset(request.to)) {
            query.put("To", request.to);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SmsConversion"),
            new TeaPair("version", "2018-05-01"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SmsConversionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Metric description:</p>
     * <ul>
     * <li>OTP sent: The number of verification codes sent.</li>
     * <li>OTP conversions: The number of verification codes successfully received and reported back by users.
     * Conversion rate = OTP conversions / OTP sent.<blockquote>
     * <p>The conversion rate feedback feature may intrude on your business system to some extent. To prevent API call fluctuations from affecting your business logic, consider the following measures:</p>
     * </blockquote>
     * </li>
     * <li>Use an asynchronous mode, such as a queue or event-driven approach, to call the API.</li>
     * <li>Implement a fallback mechanism to protect your business logic, such as manual fallback or automatic fallback by using a circuit breaker.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Reports the delivery status of the SMS message corresponding to each message ID to the Alibaba Cloud international SMS platform.</p>
     * 
     * @param request SmsConversionRequest
     * @return SmsConversionResponse
     */
    public SmsConversionResponse smsConversion(SmsConversionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.smsConversionWithOptions(request, runtime);
    }
}
