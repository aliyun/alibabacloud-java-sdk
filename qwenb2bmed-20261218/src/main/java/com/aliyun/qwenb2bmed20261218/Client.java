// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bmed20261218;

import com.aliyun.tea.*;
import com.aliyun.qwenb2bmed20261218.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "QwenB2BMed";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("qwenb2bmed", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <li>This operation is designed for the Qwen Health agent and uses Alibaba Cloud OpenAPI authentication. Before calling this operation, you must activate the Qwen Health service through QwenB2BMed/OpenService.</li>
     * <li>Non-streaming mode (responseStreaming: false) returns a complete JSON response, while streaming mode (responseStreaming: true) returns a Server-Sent Events (SSE) stream. Extended capabilities such as params.outputAudio are available only when activated for your account.</li>
     * </ul>
     * <h2>Medical scenario selection (params.directAgent)</h2>
     * <ul>
     * <li><strong>med_qa (Medical Q&amp;A)</strong>: Supports plain text or image-text messages, multi-turn conversations, and the optional deepthink feature based on your authorization.</li>
     * <li><strong>medical_report (Single-turn PDF health report interpretation)</strong>: <strong>Supports only single-turn PDF interpretation</strong>. Use a <strong>new sessionId</strong> and submit only one user message. The content array must contain both a non-empty text block and at least one file_url block. The fileUrl object must contain only the url field, which specifies a URL ending with .pdf that is accessible during service processing and can include signature parameters. <strong>Images, historical messages, or requests with only files and no questions are not supported. The deepthink parameter is ignored.</strong></li>
     * </ul>
     * <h2>Minimum request and independent response examples</h2>
     * <blockquote>
     * <p>Note: The automatic examples in the portal aggregate fields for various scenarios. Follow the examples below. When audio output is enabled, non-streaming responses may contain both audioFrames and a top-level error. For streaming responses, if an audio frame with type=&quot;error&quot; is received, treat the audio stream as failed. The example links use fictitious data.
     * Plain text request for medical Q&amp;A (med_qa):</p>
     * </blockquote>
     * <pre><code class="language-json">{
     *   &quot;communication&quot;: { &quot;appId&quot;: &quot;my-app&quot;, &quot;requestId&quot;: &quot;med-qa-001&quot;, &quot;sessionId&quot;: &quot;med-qa-session-001&quot;, &quot;historyOwner&quot;: &quot;GATEWAY&quot; },
     *   &quot;data&quot;: { &quot;messages&quot;: [{ &quot;role&quot;: &quot;user&quot;, &quot;content&quot;: &quot;What is the normal resting heart rate for adults?&quot; }] },
     *   &quot;params&quot;: { &quot;directAgent&quot;: &quot;med_qa&quot;, &quot;responseStreaming&quot;: false }
     * }
     * </code></pre>
     * <p>Single-turn PDF report interpretation request (medical_report. We recommend using a new sessionId with CLIENT and no history):</p>
     * <pre><code class="language-json">{
     *   &quot;communication&quot;: { &quot;appId&quot;: &quot;my-app&quot;, &quot;requestId&quot;: &quot;med-report-001&quot;, &quot;sessionId&quot;: &quot;med-report-session-001&quot;, &quot;historyOwner&quot;: &quot;CLIENT&quot; },
     *   &quot;data&quot;: {
     *     &quot;messages&quot;: [{
     *       &quot;role&quot;: &quot;user&quot;,
     *       &quot;content&quot;: [
     *         { &quot;type&quot;: &quot;text&quot;, &quot;text&quot;: &quot;Please help me interpret the abnormal indicators in this health report.&quot; },
     *         { &quot;type&quot;: &quot;file_url&quot;, &quot;fileUrl&quot;: { &quot;url&quot;: &quot;https://example.com/medical-report.pdf&quot; } }
     *       ]
     *     }]
     *   },
     *   &quot;params&quot;: { &quot;directAgent&quot;: &quot;medical_report&quot;, &quot;responseStreaming&quot;: false }
     * }
     * </code></pre>
     * <p>Successful non-streaming response (med_qa, HTTP 200):</p>
     * <pre><code class="language-json">{
     *   &quot;communication&quot;: { &quot;requestId&quot;: &quot;med-qa-001&quot;, &quot;sessionId&quot;: &quot;med-qa-session-001&quot;, &quot;responseId&quot;: 0 },
     *   &quot;data&quot;: {
     *     &quot;messages&quot;: [
     *       { &quot;mimeType&quot;: &quot;multi_load/iframe&quot;, &quot;status&quot;: &quot;complete&quot;, &quot;content&quot;: &quot;The normal resting heart rate for adults is typically 60 to 100 beats per minute.&quot;, &quot;metaData&quot;: { &quot;multiLoad&quot;: [] } }
     *     ]
     *   }
     * }
     * </code></pre>
     * <p>Successful message snippet for report interpretation (the final frame of data.messages[] for medical_report. The placeholder corresponds to the card sourceSeq. Use content.display_list[].cdn_url to open the HTML report and preview_image_url to display the preview image. The three inner keys retain underscores):</p>
     * <pre><code class="language-json">{
     *   &quot;mimeType&quot;: &quot;multi_load/iframe&quot;,
     *   &quot;status&quot;: &quot;complete&quot;,
     *   &quot;content&quot;: &quot;The test report has been generated. [(claw_report_1)]&quot;,
     *   &quot;metaData&quot;: {
     *     &quot;multiLoad&quot;: [
     *       {
     *         &quot;type&quot;: &quot;claw_report&quot;,
     *         &quot;sourceSeq&quot;: &quot;claw_report_1&quot;,
     *         &quot;content&quot;: {
     *           &quot;display_list&quot;: [
     *             {
     *               &quot;cdn_url&quot;: &quot;https://cdn.example.com/report.html&quot;,
     *               &quot;preview_image_url&quot;: &quot;https://cdn.example.com/preview.png&quot;
     *             }
     *           ]
     *         }
     *       }
     *     ]
     *   }
     * }
     * </code></pre>
     * <p>SSE streaming response (use only the new snapshot to overwrite the same body):</p>
     * <pre><code class="language-text">data: {&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;processing&quot;,&quot;content&quot;:&quot;The normal resting heart rate for adults&quot;}]}}
     * event: complete
     * data: {&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;complete&quot;,&quot;content&quot;:&quot;The normal resting heart rate for adults is typically 60 to 100 beats per minute.&quot;}]}}
     * </code></pre>
     * <p>Failed response (such as HTTP 400):</p>
     * <pre><code class="language-json">{
     *   &quot;error&quot;: { &quot;code&quot;: &quot;INVALID_REQUEST_ERROR&quot;, &quot;message&quot;: &quot;params.directAgent is required&quot;, &quot;requestId&quot;: &quot;med-qa-001&quot; }
     * }
     * </code></pre>
     * <h2>Conversation history, report cards, and content block rules</h2>
     * <ul>
     * <li><strong>Conversation history (applies only to med_qa. medical_report is a single-turn call)</strong>:<ul>
     * <li><strong>CLIENT</strong>: The client maintains the conversation context. Submit the most recent N complete user/assistant Q&amp;A pairs in chronological order in data.messages, and append the current user message (which is not counted in the history turns. assistant messages contain only plain text). The upper limit is subject to the current application configuration. If the limit is exceeded, remove the earliest complete Q&amp;A pair.</li>
     * <li><strong>GATEWAY</strong>: Submit only one user message for the current turn. The server manages and selects the most recent history based on the configuration. For follow-up conversations, keep historyOwner unchanged (switching it returns 409). Send requests serially for the same session.</li>
     * </ul>
     * </li>
     * <li><strong>Report card output</strong>: The placeholder in the medical_report body (such as [(claw_report_1)]) corresponds to the claw_report card with the same sourceSeq in the final frame metaData.multiLoad[]. Retain the final frame, and display the HTML report by using content.display_list[].cdn_url and the PNG preview by using preview_image_url.</li>
     * <li><strong>Streaming and audio</strong>: The SSE body is typically a cumulative snapshot. Use only the new snapshot to overwrite the same body. Retain the displayed body when encountering progress, cards, audio, or empty completion events. Do not use messages[].status to determine completion. You must process the event: complete data before ending the stream. If event: error is received, treat it as a failure immediately.</li>
     * <li><strong>Content block fields</strong>:<table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Applicable scenario</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>content[].type</td>
     * <td>String</td>
     * <td>Required when content blocks are used</td>
     * <td>Set to text for text, image_url for images (only for med_qa), and file_url for PDFs (only for medical_report).</td>
     * </tr>
     * <tr>
     * <td>content[].text</td>
     * <td>String</td>
     * <td>Required when type=text</td>
     * <td>The text question. For medical_report, both non-empty text and file_url must be included.</td>
     * </tr>
     * <tr>
     * <td>content[].imageUrl</td>
     * <td>String / Object</td>
     * <td>Required when type=image_url</td>
     * <td>An HTTPS image URL or Base64 data URL accessible by the service. You can also pass {&quot;url&quot;: &quot;...&quot;}.</td>
     * </tr>
     * <tr>
     * <td>content[].fileUrl</td>
     * <td>Object</td>
     * <td>Required when type=file_url</td>
     * <td>Contains only the url field. Specify a .pdf link accessible during service processing.</td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ul>
     * <h2>Error code reference</h2>
     * <p>Determine business failures based on error.code instead of matching the text in error.message. For Alibaba Cloud POP faults, check Code, Message, and the x-acs-request-id response header.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>HTTP status</th>
     * <th>Error code</th>
     * <th>Description and troubleshooting suggestions</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>400, 404, 413</td>
     * <td>INVALID_REQUEST_ERROR</td>
     * <td>Check the field types, params.directAgent, request ID, and image/PDF formats and paths. If the body or media is too large, reduce the size before you commit.</td>
     * </tr>
     * <tr>
     * <td>401</td>
     * <td>AUTHENTICATION_ERROR</td>
     * <td>Authentication failed. Check your Alibaba Cloud AccessKey ID/AccessKey secret or STS credentials, request signature, UNIX timestamp, and nonce.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td>PERMISSION_ERROR</td>
     * <td>Check the service activation status, appId, med_qa/medical_report authorization, and session ownership. Make sure that the account is not disabled.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td>INVALID_REQUEST_ERROR</td>
     * <td>Check for missing or out-of-bounds parameters and content security moderation results. Correct the issues before resending.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td>INVALID_REQUEST_ERROR</td>
     * <td>Wait for the in-flight request of the same session to complete. Check historyOwner (which cannot be switched) and duplicate commit situations.</td>
     * </tr>
     * <tr>
     * <td>429</td>
     * <td>QUOTA_EXCEED_ERROR</td>
     * <td>Throttling or quota limit is triggered. Reduce the rate or concurrent requests, or check your quota.</td>
     * </tr>
     * <tr>
     * <td>429, 500, 504</td>
     * <td>SERVER_ERROR</td>
     * <td>The service is temporarily not active, processing failed, or a timeout occurred. Record communication.requestId and x-acs-request-id, confirm the status of the original request, rewind, and perform a backoff retry. If Retry-After is present, wait for the specified number of seconds.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Sends a query to the Qwen medical agent and retrieves the response.</p>
     * 
     * @param request MedicalAgentChatRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return MedicalAgentChatResponse
     */
    public MedicalAgentChatResponse medicalAgentChatWithOptions(MedicalAgentChatRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.communication)) {
            body.put("communication", request.communication);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.data)) {
            body.put("data", request.data);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.params)) {
            body.put("params", request.params);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MedicalAgentChat"),
            new TeaPair("version", "2026-12-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api/medicalQa"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MedicalAgentChatResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation is designed for the Qwen Health agent and uses Alibaba Cloud OpenAPI authentication. Before calling this operation, you must activate the Qwen Health service through QwenB2BMed/OpenService.</li>
     * <li>Non-streaming mode (responseStreaming: false) returns a complete JSON response, while streaming mode (responseStreaming: true) returns a Server-Sent Events (SSE) stream. Extended capabilities such as params.outputAudio are available only when activated for your account.</li>
     * </ul>
     * <h2>Medical scenario selection (params.directAgent)</h2>
     * <ul>
     * <li><strong>med_qa (Medical Q&amp;A)</strong>: Supports plain text or image-text messages, multi-turn conversations, and the optional deepthink feature based on your authorization.</li>
     * <li><strong>medical_report (Single-turn PDF health report interpretation)</strong>: <strong>Supports only single-turn PDF interpretation</strong>. Use a <strong>new sessionId</strong> and submit only one user message. The content array must contain both a non-empty text block and at least one file_url block. The fileUrl object must contain only the url field, which specifies a URL ending with .pdf that is accessible during service processing and can include signature parameters. <strong>Images, historical messages, or requests with only files and no questions are not supported. The deepthink parameter is ignored.</strong></li>
     * </ul>
     * <h2>Minimum request and independent response examples</h2>
     * <blockquote>
     * <p>Note: The automatic examples in the portal aggregate fields for various scenarios. Follow the examples below. When audio output is enabled, non-streaming responses may contain both audioFrames and a top-level error. For streaming responses, if an audio frame with type=&quot;error&quot; is received, treat the audio stream as failed. The example links use fictitious data.
     * Plain text request for medical Q&amp;A (med_qa):</p>
     * </blockquote>
     * <pre><code class="language-json">{
     *   &quot;communication&quot;: { &quot;appId&quot;: &quot;my-app&quot;, &quot;requestId&quot;: &quot;med-qa-001&quot;, &quot;sessionId&quot;: &quot;med-qa-session-001&quot;, &quot;historyOwner&quot;: &quot;GATEWAY&quot; },
     *   &quot;data&quot;: { &quot;messages&quot;: [{ &quot;role&quot;: &quot;user&quot;, &quot;content&quot;: &quot;What is the normal resting heart rate for adults?&quot; }] },
     *   &quot;params&quot;: { &quot;directAgent&quot;: &quot;med_qa&quot;, &quot;responseStreaming&quot;: false }
     * }
     * </code></pre>
     * <p>Single-turn PDF report interpretation request (medical_report. We recommend using a new sessionId with CLIENT and no history):</p>
     * <pre><code class="language-json">{
     *   &quot;communication&quot;: { &quot;appId&quot;: &quot;my-app&quot;, &quot;requestId&quot;: &quot;med-report-001&quot;, &quot;sessionId&quot;: &quot;med-report-session-001&quot;, &quot;historyOwner&quot;: &quot;CLIENT&quot; },
     *   &quot;data&quot;: {
     *     &quot;messages&quot;: [{
     *       &quot;role&quot;: &quot;user&quot;,
     *       &quot;content&quot;: [
     *         { &quot;type&quot;: &quot;text&quot;, &quot;text&quot;: &quot;Please help me interpret the abnormal indicators in this health report.&quot; },
     *         { &quot;type&quot;: &quot;file_url&quot;, &quot;fileUrl&quot;: { &quot;url&quot;: &quot;https://example.com/medical-report.pdf&quot; } }
     *       ]
     *     }]
     *   },
     *   &quot;params&quot;: { &quot;directAgent&quot;: &quot;medical_report&quot;, &quot;responseStreaming&quot;: false }
     * }
     * </code></pre>
     * <p>Successful non-streaming response (med_qa, HTTP 200):</p>
     * <pre><code class="language-json">{
     *   &quot;communication&quot;: { &quot;requestId&quot;: &quot;med-qa-001&quot;, &quot;sessionId&quot;: &quot;med-qa-session-001&quot;, &quot;responseId&quot;: 0 },
     *   &quot;data&quot;: {
     *     &quot;messages&quot;: [
     *       { &quot;mimeType&quot;: &quot;multi_load/iframe&quot;, &quot;status&quot;: &quot;complete&quot;, &quot;content&quot;: &quot;The normal resting heart rate for adults is typically 60 to 100 beats per minute.&quot;, &quot;metaData&quot;: { &quot;multiLoad&quot;: [] } }
     *     ]
     *   }
     * }
     * </code></pre>
     * <p>Successful message snippet for report interpretation (the final frame of data.messages[] for medical_report. The placeholder corresponds to the card sourceSeq. Use content.display_list[].cdn_url to open the HTML report and preview_image_url to display the preview image. The three inner keys retain underscores):</p>
     * <pre><code class="language-json">{
     *   &quot;mimeType&quot;: &quot;multi_load/iframe&quot;,
     *   &quot;status&quot;: &quot;complete&quot;,
     *   &quot;content&quot;: &quot;The test report has been generated. [(claw_report_1)]&quot;,
     *   &quot;metaData&quot;: {
     *     &quot;multiLoad&quot;: [
     *       {
     *         &quot;type&quot;: &quot;claw_report&quot;,
     *         &quot;sourceSeq&quot;: &quot;claw_report_1&quot;,
     *         &quot;content&quot;: {
     *           &quot;display_list&quot;: [
     *             {
     *               &quot;cdn_url&quot;: &quot;https://cdn.example.com/report.html&quot;,
     *               &quot;preview_image_url&quot;: &quot;https://cdn.example.com/preview.png&quot;
     *             }
     *           ]
     *         }
     *       }
     *     ]
     *   }
     * }
     * </code></pre>
     * <p>SSE streaming response (use only the new snapshot to overwrite the same body):</p>
     * <pre><code class="language-text">data: {&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;processing&quot;,&quot;content&quot;:&quot;The normal resting heart rate for adults&quot;}]}}
     * event: complete
     * data: {&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;complete&quot;,&quot;content&quot;:&quot;The normal resting heart rate for adults is typically 60 to 100 beats per minute.&quot;}]}}
     * </code></pre>
     * <p>Failed response (such as HTTP 400):</p>
     * <pre><code class="language-json">{
     *   &quot;error&quot;: { &quot;code&quot;: &quot;INVALID_REQUEST_ERROR&quot;, &quot;message&quot;: &quot;params.directAgent is required&quot;, &quot;requestId&quot;: &quot;med-qa-001&quot; }
     * }
     * </code></pre>
     * <h2>Conversation history, report cards, and content block rules</h2>
     * <ul>
     * <li><strong>Conversation history (applies only to med_qa. medical_report is a single-turn call)</strong>:<ul>
     * <li><strong>CLIENT</strong>: The client maintains the conversation context. Submit the most recent N complete user/assistant Q&amp;A pairs in chronological order in data.messages, and append the current user message (which is not counted in the history turns. assistant messages contain only plain text). The upper limit is subject to the current application configuration. If the limit is exceeded, remove the earliest complete Q&amp;A pair.</li>
     * <li><strong>GATEWAY</strong>: Submit only one user message for the current turn. The server manages and selects the most recent history based on the configuration. For follow-up conversations, keep historyOwner unchanged (switching it returns 409). Send requests serially for the same session.</li>
     * </ul>
     * </li>
     * <li><strong>Report card output</strong>: The placeholder in the medical_report body (such as [(claw_report_1)]) corresponds to the claw_report card with the same sourceSeq in the final frame metaData.multiLoad[]. Retain the final frame, and display the HTML report by using content.display_list[].cdn_url and the PNG preview by using preview_image_url.</li>
     * <li><strong>Streaming and audio</strong>: The SSE body is typically a cumulative snapshot. Use only the new snapshot to overwrite the same body. Retain the displayed body when encountering progress, cards, audio, or empty completion events. Do not use messages[].status to determine completion. You must process the event: complete data before ending the stream. If event: error is received, treat it as a failure immediately.</li>
     * <li><strong>Content block fields</strong>:<table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Applicable scenario</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>content[].type</td>
     * <td>String</td>
     * <td>Required when content blocks are used</td>
     * <td>Set to text for text, image_url for images (only for med_qa), and file_url for PDFs (only for medical_report).</td>
     * </tr>
     * <tr>
     * <td>content[].text</td>
     * <td>String</td>
     * <td>Required when type=text</td>
     * <td>The text question. For medical_report, both non-empty text and file_url must be included.</td>
     * </tr>
     * <tr>
     * <td>content[].imageUrl</td>
     * <td>String / Object</td>
     * <td>Required when type=image_url</td>
     * <td>An HTTPS image URL or Base64 data URL accessible by the service. You can also pass {&quot;url&quot;: &quot;...&quot;}.</td>
     * </tr>
     * <tr>
     * <td>content[].fileUrl</td>
     * <td>Object</td>
     * <td>Required when type=file_url</td>
     * <td>Contains only the url field. Specify a .pdf link accessible during service processing.</td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ul>
     * <h2>Error code reference</h2>
     * <p>Determine business failures based on error.code instead of matching the text in error.message. For Alibaba Cloud POP faults, check Code, Message, and the x-acs-request-id response header.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>HTTP status</th>
     * <th>Error code</th>
     * <th>Description and troubleshooting suggestions</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>400, 404, 413</td>
     * <td>INVALID_REQUEST_ERROR</td>
     * <td>Check the field types, params.directAgent, request ID, and image/PDF formats and paths. If the body or media is too large, reduce the size before you commit.</td>
     * </tr>
     * <tr>
     * <td>401</td>
     * <td>AUTHENTICATION_ERROR</td>
     * <td>Authentication failed. Check your Alibaba Cloud AccessKey ID/AccessKey secret or STS credentials, request signature, UNIX timestamp, and nonce.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td>PERMISSION_ERROR</td>
     * <td>Check the service activation status, appId, med_qa/medical_report authorization, and session ownership. Make sure that the account is not disabled.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td>INVALID_REQUEST_ERROR</td>
     * <td>Check for missing or out-of-bounds parameters and content security moderation results. Correct the issues before resending.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td>INVALID_REQUEST_ERROR</td>
     * <td>Wait for the in-flight request of the same session to complete. Check historyOwner (which cannot be switched) and duplicate commit situations.</td>
     * </tr>
     * <tr>
     * <td>429</td>
     * <td>QUOTA_EXCEED_ERROR</td>
     * <td>Throttling or quota limit is triggered. Reduce the rate or concurrent requests, or check your quota.</td>
     * </tr>
     * <tr>
     * <td>429, 500, 504</td>
     * <td>SERVER_ERROR</td>
     * <td>The service is temporarily not active, processing failed, or a timeout occurred. Record communication.requestId and x-acs-request-id, confirm the status of the original request, rewind, and perform a backoff retry. If Retry-After is present, wait for the specified number of seconds.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Sends a query to the Qwen medical agent and retrieves the response.</p>
     * 
     * @param request MedicalAgentChatRequest
     * @return MedicalAgentChatResponse
     */
    public MedicalAgentChatResponse medicalAgentChat(MedicalAgentChatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.medicalAgentChatWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request instructions</h2>
     * <ul>
     * <li>Directly invokes the Qwen healthcare large language model for text or image-text inference by using Alibaba Cloud OpenAPI authentication. Before you call this API, you must activate the Qwen healthcare service by using <code>QwenB2BMed / OpenService</code>.</li>
     * <li>In non-streaming mode (<code>responseStreaming: false</code>), a complete JSON object is returned. In streaming mode (<code>responseStreaming: true</code>), a Server-Sent Events (SSE) event stream is returned. For the types and usage of each field in <code>params</code>, see Appendix A.</li>
     * </ul>
     * <h2>Model selection and parameter limits</h2>
     * <ul>
     * <li><strong><code>params.modelName</code> is required</strong>: Specify the full name of a model activated for your account. Do not include leading or trailing spaces. The list of available models depends on your activation status or service support. Example values are not guaranteed to be activated by default for all accounts. <strong>Do not specify <code>params.directAgent</code> at the same time.</strong></li>
     * <li><strong>Model differences and parameter boundaries</strong>: Capabilities vary across models. For example, <code>med_qwen4-vl-125</code> returns text responses and ignores the deep thinking switch. Do not directly apply the sampling, agent, or extension parameters of <code>Chat</code> to this API. Capabilities such as <code>outputAudio</code> depend on the services activated for your account.</li>
     * </ul>
     * <h2>Minimum request and standalone response examples</h2>
     * <blockquote>
     * <p>Note: The automatic examples in the console summarize fields for various scenarios. Follow the examples below. When audio output is enabled, non-streaming responses may contain both <code>audioFrames</code> and a top-level <code>error</code>. For streaming responses, if an audio frame with <code>type=&quot;error&quot;</code> is received, treat the audio stream as failed.
     * Minimum plain text inference request:</p>
     * </blockquote>
     * <pre><code class="language-json">{
     *   &quot;communication&quot;: { &quot;appId&quot;: &quot;my-app&quot;, &quot;requestId&quot;: &quot;med-model-001&quot;, &quot;sessionId&quot;: &quot;med-model-session-001&quot;, &quot;historyOwner&quot;: &quot;GATEWAY&quot; },
     *   &quot;data&quot;: { &quot;messages&quot;: [{ &quot;role&quot;: &quot;user&quot;, &quot;content&quot;: &quot;What are the common causes of low hemoglobin in a complete blood count?&quot; }] },
     *   &quot;params&quot;: { &quot;modelName&quot;: &quot;med_qwen4-vl-125&quot;, &quot;responseStreaming&quot;: false }
     * }
     * </code></pre>
     * <p>Successful non-streaming response (HTTP <code>200</code>. For standard inference, focus only on the <code>content</code> in the body):</p>
     * <pre><code class="language-json">{
     *   &quot;communication&quot;: { &quot;requestId&quot;: &quot;med-model-001&quot;, &quot;sessionId&quot;: &quot;med-model-session-001&quot;, &quot;responseId&quot;: 0 },
     *   &quot;data&quot;: {
     *     &quot;messages&quot;: [
     *       { &quot;mimeType&quot;: &quot;multi_load/iframe&quot;, &quot;status&quot;: &quot;complete&quot;, &quot;content&quot;: &quot;Low hemoglobin is commonly seen in iron deficiency anemia, blood loss, or abnormal hematopoietic function. It is recommended to consult a doctor with the complete test report.&quot; }
     *     ]
     *   }
     * }
     * </code></pre>
     * <p>SSE streaming response (only new snapshots are used to overwrite the same body text):</p>
     * <pre><code class="language-text">data: {&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;processing&quot;,&quot;content&quot;:&quot;Low hemoglobin is commonly seen in&quot;}]}}
     * event: complete
     * data: {&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;complete&quot;,&quot;content&quot;:&quot;Low hemoglobin is commonly seen in conditions such as iron deficiency anemia.&quot;}]}}
     * </code></pre>
     * <p>Failed response (such as HTTP <code>400</code>):</p>
     * <pre><code class="language-json">{
     *   &quot;error&quot;: { &quot;code&quot;: &quot;INVALID_REQUEST_ERROR&quot;, &quot;message&quot;: &quot;params.modelName is required&quot;, &quot;requestId&quot;: &quot;med-model-001&quot; }
     * }
     * </code></pre>
     * <h2>Conversation history, image-text content blocks, and streaming rules</h2>
     * <ul>
     * <li><strong>System prompt (optional)</strong>: Customizes the response style. You can pass at most one <code>system</code> message per request. It must be placed at the beginning of <code>data.messages</code> and only supports non-empty plain text, such as <code>{&quot;role&quot;:&quot;system&quot;,&quot;content&quot;:&quot;Please answer point by point in plain language.&quot;}</code>. This message is not counted in the history turns. To reuse it, pass it in every turn.</li>
     * <li><strong>Conversation history (<code>communication.historyOwner</code>)</strong>: If set to <code>CLIENT</code>, the client submits the most recent N complete <code>user</code>/<code>assistant</code> Q&amp;A pairs in chronological order in <code>data.messages</code>, and appends the current <code>user</code> message. The current <code>user</code> message is not counted in the history turns, and <code>assistant</code> messages must be plain text only. The upper limit depends on the current application configuration, and the earliest complete Q&amp;A pair is removed if the limit is exceeded. If set to <code>GATEWAY</code>, except for the optional <code>system</code> message, only the current <code>user</code> message is passed. The server manages and selects the most recent history based on the configuration. To continue a conversation, keep <code>historyOwner</code> unchanged. Switching it returns <code>409</code>. Send requests for the same session serially.</li>
     * <li><strong>Streaming and audio</strong>: The SSE body is usually a cumulative snapshot, and only new snapshots are used to overwrite the same body text. The displayed body text is retained when progress, card, audio, or empty end events are encountered. Do not use <code>messages[].status</code> to determine the end. You must process the <code>event: complete</code> data before ending. If <code>event: error</code> is received, treat it as a failure immediately.</li>
     * <li><strong>Image-text content blocks</strong>: When image understanding is involved, you can change <code>data.messages[].content</code> to an array of content blocks. Images support HTTPS URLs accessible by the service or Base64 data URLs. <code>imageUrl</code> can be passed as a string or <code>{&quot;url&quot;: &quot;...&quot;}</code>:</li>
     * </ul>
     * <pre><code class="language-json">[
     *   { &quot;type&quot;: &quot;text&quot;, &quot;text&quot;: &quot;Please provide a brief explanation based on the lab report values.&quot; },
     *   { &quot;type&quot;: &quot;image_url&quot;, &quot;imageUrl&quot;: { &quot;url&quot;: &quot;https://example.com/lab-result.png&quot; } }
     * ]
     * </code></pre>
     * <h2>Error code reference</h2>
     * <p>Determine business failures based on <code>error.code</code> instead of matching the text in <code>error.message</code>. For Alibaba Cloud POP faults, check <code>Code</code>, <code>Message</code>, and the <code>x-acs-request-id</code> response header.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>HTTP status</th>
     * <th>Error code</th>
     * <th>Description and troubleshooting suggestions</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>400, 404, 413</td>
     * <td><code>INVALID_REQUEST_ERROR</code></td>
     * <td>Check the field types, <code>params.modelName</code> (do not pass <code>directAgent</code>), request ID, image encoding, and path. If the body or media is too large, reduce the size before committing.</td>
     * </tr>
     * <tr>
     * <td>401</td>
     * <td><code>AUTHENTICATION_ERROR</code></td>
     * <td>Authentication fault. Check your Alibaba Cloud AccessKey ID/AccessKey Secret or STS credentials, request signature, UNIX timestamp, and nonce.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td><code>PERMISSION_ERROR</code></td>
     * <td>Check the service activation status, <code>appId</code>, model authorization, and session ownership. Ensure that the account is not disabled.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td><code>INVALID_REQUEST_ERROR</code></td>
     * <td>Check for missing or out-of-bounds parameters and content moderation results. Correct the issues before resending.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>INVALID_REQUEST_ERROR</code></td>
     * <td>Wait for the in-flight request of the same session to finish. Check <code>historyOwner</code> (cannot be switched) and duplicate commits.</td>
     * </tr>
     * <tr>
     * <td>429</td>
     * <td><code>QUOTA_EXCEED_ERROR</code></td>
     * <td>Throttling or quota limit triggered. Reduce the rate or concurrent requests, or check your quota.</td>
     * </tr>
     * <tr>
     * <td>429, 500, 504</td>
     * <td><code>SERVER_ERROR</code></td>
     * <td>The service is temporarily not active, processing failed, or a timeout occurred. Record <code>communication.requestId</code> and <code>x-acs-request-id</code>, confirm the status of the original request, rewind, and perform a backoff retry (if <code>Retry-After</code> is present, wait for the specified seconds).</td>
     * </tr>
     * </tbody></table>
     * <h2>Appendix A: Model inference parameters (<code>params</code>)</h2>
     * <p>Only <code>modelName</code> is required. Specify other parameters directly in <code>params</code> at the same level as <code>modelName</code>.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Parameter</th>
     * <th align="left">Type</th>
     * <th align="left">Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>modelName</code></td>
     * <td align="left">String</td>
     * <td align="left"><strong>Required</strong>. Select one activated model for each request. For Plus, specify <code>med_qwen4-vl-125</code>. For Flash, specify <code>qwen3-vl-32-fec7xzpvec</code>. The model name is case-sensitive and cannot contain leading or trailing whitespace. Do not specify <code>params.directAgent</code>.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>responseStreaming</code></td>
     * <td align="left">Boolean</td>
     * <td align="left">The response mode. <code>true</code> returns an SSE event stream, and <code>false</code> returns a complete JSON object. Explicit values take precedence. If omitted, you can select SSE by using the <code>Accept: text/event-stream</code> request header.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>outputAudio</code></td>
     * <td align="left">Boolean</td>
     * <td align="left">Specifies whether to read the response aloud. Accounts with audio output activated can pass <code>true</code> to request audio. If <code>false</code> is passed or this parameter is omitted, no audio is returned.</td>
     * </tr>
     * </tbody></table>
     * <h3>Optional generation parameters</h3>
     * <p>The following parameters take effect only for the current request. Recommended values are provided for debugging reference. For the first four parameters, pass JSON numbers. The server ignores values with type errors or out-of-bounds values on an item-by-item basis. For <code>reasoningEffort</code>, pass a string.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Parameter</th>
     * <th align="left">Server-side range</th>
     * <th align="left">Recommended value</th>
     * <th align="left">Meaning and tuning impact</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>temperature</code></td>
     * <td align="left">Finite number, ≥ 0</td>
     * <td align="left"><code>0.1</code></td>
     * <td align="left">Controls the randomness of sampling. A lower value favors high-probability candidates, but different responses may still be generated.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>topP</code></td>
     * <td align="left">(0, 1]</td>
     * <td align="left"><code>0.9</code></td>
     * <td align="left">Retains candidate tokens whose cumulative probability reaches the threshold, sorted by probability in descending order. Lowering the threshold narrows the candidate range.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>repetitionPenalty</code></td>
     * <td align="left">(0, 2]</td>
     * <td align="left"><code>1.02</code></td>
     * <td align="left">Adjusts the scores of appeared tokens proportionally. 1 means no penalty, and a value greater than 1 suppresses repetition. An excessively high value may affect the necessary reuse of medical terms.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>presencePenalty</code></td>
     * <td align="left">[-2, 2]</td>
     * <td align="left"><code>0.0</code></td>
     * <td align="left">Applies a fixed score adjustment to appeared tokens, which does not accumulate with the number of occurrences. A positive value encourages new content, a negative value encourages reuse, and 0 is neutral.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>reasoningEffort</code></td>
     * <td align="left"><code>low</code>, <code>medium</code>, <code>xhigh</code></td>
     * <td align="left"><code>medium</code></td>
     * <td align="left">Controls the thinking intensity, which may affect the time consumed and generation length. Takes effect only when thinking is enabled for Flash. Passing this parameter alone does not enable thinking. <code>high</code> is an invalid value and is ignored by the server.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Performs inference using a specified medical model.</p>
     * 
     * @param request MedicalModelInferenceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return MedicalModelInferenceResponse
     */
    public MedicalModelInferenceResponse medicalModelInferenceWithOptions(MedicalModelInferenceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.communication)) {
            body.put("communication", request.communication);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.data)) {
            body.put("data", request.data);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.params)) {
            body.put("params", request.params);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MedicalModelInference"),
            new TeaPair("version", "2026-12-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api/directModel"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MedicalModelInferenceResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request instructions</h2>
     * <ul>
     * <li>Directly invokes the Qwen healthcare large language model for text or image-text inference by using Alibaba Cloud OpenAPI authentication. Before you call this API, you must activate the Qwen healthcare service by using <code>QwenB2BMed / OpenService</code>.</li>
     * <li>In non-streaming mode (<code>responseStreaming: false</code>), a complete JSON object is returned. In streaming mode (<code>responseStreaming: true</code>), a Server-Sent Events (SSE) event stream is returned. For the types and usage of each field in <code>params</code>, see Appendix A.</li>
     * </ul>
     * <h2>Model selection and parameter limits</h2>
     * <ul>
     * <li><strong><code>params.modelName</code> is required</strong>: Specify the full name of a model activated for your account. Do not include leading or trailing spaces. The list of available models depends on your activation status or service support. Example values are not guaranteed to be activated by default for all accounts. <strong>Do not specify <code>params.directAgent</code> at the same time.</strong></li>
     * <li><strong>Model differences and parameter boundaries</strong>: Capabilities vary across models. For example, <code>med_qwen4-vl-125</code> returns text responses and ignores the deep thinking switch. Do not directly apply the sampling, agent, or extension parameters of <code>Chat</code> to this API. Capabilities such as <code>outputAudio</code> depend on the services activated for your account.</li>
     * </ul>
     * <h2>Minimum request and standalone response examples</h2>
     * <blockquote>
     * <p>Note: The automatic examples in the console summarize fields for various scenarios. Follow the examples below. When audio output is enabled, non-streaming responses may contain both <code>audioFrames</code> and a top-level <code>error</code>. For streaming responses, if an audio frame with <code>type=&quot;error&quot;</code> is received, treat the audio stream as failed.
     * Minimum plain text inference request:</p>
     * </blockquote>
     * <pre><code class="language-json">{
     *   &quot;communication&quot;: { &quot;appId&quot;: &quot;my-app&quot;, &quot;requestId&quot;: &quot;med-model-001&quot;, &quot;sessionId&quot;: &quot;med-model-session-001&quot;, &quot;historyOwner&quot;: &quot;GATEWAY&quot; },
     *   &quot;data&quot;: { &quot;messages&quot;: [{ &quot;role&quot;: &quot;user&quot;, &quot;content&quot;: &quot;What are the common causes of low hemoglobin in a complete blood count?&quot; }] },
     *   &quot;params&quot;: { &quot;modelName&quot;: &quot;med_qwen4-vl-125&quot;, &quot;responseStreaming&quot;: false }
     * }
     * </code></pre>
     * <p>Successful non-streaming response (HTTP <code>200</code>. For standard inference, focus only on the <code>content</code> in the body):</p>
     * <pre><code class="language-json">{
     *   &quot;communication&quot;: { &quot;requestId&quot;: &quot;med-model-001&quot;, &quot;sessionId&quot;: &quot;med-model-session-001&quot;, &quot;responseId&quot;: 0 },
     *   &quot;data&quot;: {
     *     &quot;messages&quot;: [
     *       { &quot;mimeType&quot;: &quot;multi_load/iframe&quot;, &quot;status&quot;: &quot;complete&quot;, &quot;content&quot;: &quot;Low hemoglobin is commonly seen in iron deficiency anemia, blood loss, or abnormal hematopoietic function. It is recommended to consult a doctor with the complete test report.&quot; }
     *     ]
     *   }
     * }
     * </code></pre>
     * <p>SSE streaming response (only new snapshots are used to overwrite the same body text):</p>
     * <pre><code class="language-text">data: {&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;processing&quot;,&quot;content&quot;:&quot;Low hemoglobin is commonly seen in&quot;}]}}
     * event: complete
     * data: {&quot;data&quot;:{&quot;messages&quot;:[{&quot;mimeType&quot;:&quot;multi_load/iframe&quot;,&quot;status&quot;:&quot;complete&quot;,&quot;content&quot;:&quot;Low hemoglobin is commonly seen in conditions such as iron deficiency anemia.&quot;}]}}
     * </code></pre>
     * <p>Failed response (such as HTTP <code>400</code>):</p>
     * <pre><code class="language-json">{
     *   &quot;error&quot;: { &quot;code&quot;: &quot;INVALID_REQUEST_ERROR&quot;, &quot;message&quot;: &quot;params.modelName is required&quot;, &quot;requestId&quot;: &quot;med-model-001&quot; }
     * }
     * </code></pre>
     * <h2>Conversation history, image-text content blocks, and streaming rules</h2>
     * <ul>
     * <li><strong>System prompt (optional)</strong>: Customizes the response style. You can pass at most one <code>system</code> message per request. It must be placed at the beginning of <code>data.messages</code> and only supports non-empty plain text, such as <code>{&quot;role&quot;:&quot;system&quot;,&quot;content&quot;:&quot;Please answer point by point in plain language.&quot;}</code>. This message is not counted in the history turns. To reuse it, pass it in every turn.</li>
     * <li><strong>Conversation history (<code>communication.historyOwner</code>)</strong>: If set to <code>CLIENT</code>, the client submits the most recent N complete <code>user</code>/<code>assistant</code> Q&amp;A pairs in chronological order in <code>data.messages</code>, and appends the current <code>user</code> message. The current <code>user</code> message is not counted in the history turns, and <code>assistant</code> messages must be plain text only. The upper limit depends on the current application configuration, and the earliest complete Q&amp;A pair is removed if the limit is exceeded. If set to <code>GATEWAY</code>, except for the optional <code>system</code> message, only the current <code>user</code> message is passed. The server manages and selects the most recent history based on the configuration. To continue a conversation, keep <code>historyOwner</code> unchanged. Switching it returns <code>409</code>. Send requests for the same session serially.</li>
     * <li><strong>Streaming and audio</strong>: The SSE body is usually a cumulative snapshot, and only new snapshots are used to overwrite the same body text. The displayed body text is retained when progress, card, audio, or empty end events are encountered. Do not use <code>messages[].status</code> to determine the end. You must process the <code>event: complete</code> data before ending. If <code>event: error</code> is received, treat it as a failure immediately.</li>
     * <li><strong>Image-text content blocks</strong>: When image understanding is involved, you can change <code>data.messages[].content</code> to an array of content blocks. Images support HTTPS URLs accessible by the service or Base64 data URLs. <code>imageUrl</code> can be passed as a string or <code>{&quot;url&quot;: &quot;...&quot;}</code>:</li>
     * </ul>
     * <pre><code class="language-json">[
     *   { &quot;type&quot;: &quot;text&quot;, &quot;text&quot;: &quot;Please provide a brief explanation based on the lab report values.&quot; },
     *   { &quot;type&quot;: &quot;image_url&quot;, &quot;imageUrl&quot;: { &quot;url&quot;: &quot;https://example.com/lab-result.png&quot; } }
     * ]
     * </code></pre>
     * <h2>Error code reference</h2>
     * <p>Determine business failures based on <code>error.code</code> instead of matching the text in <code>error.message</code>. For Alibaba Cloud POP faults, check <code>Code</code>, <code>Message</code>, and the <code>x-acs-request-id</code> response header.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>HTTP status</th>
     * <th>Error code</th>
     * <th>Description and troubleshooting suggestions</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>400, 404, 413</td>
     * <td><code>INVALID_REQUEST_ERROR</code></td>
     * <td>Check the field types, <code>params.modelName</code> (do not pass <code>directAgent</code>), request ID, image encoding, and path. If the body or media is too large, reduce the size before committing.</td>
     * </tr>
     * <tr>
     * <td>401</td>
     * <td><code>AUTHENTICATION_ERROR</code></td>
     * <td>Authentication fault. Check your Alibaba Cloud AccessKey ID/AccessKey Secret or STS credentials, request signature, UNIX timestamp, and nonce.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td><code>PERMISSION_ERROR</code></td>
     * <td>Check the service activation status, <code>appId</code>, model authorization, and session ownership. Ensure that the account is not disabled.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td><code>INVALID_REQUEST_ERROR</code></td>
     * <td>Check for missing or out-of-bounds parameters and content moderation results. Correct the issues before resending.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>INVALID_REQUEST_ERROR</code></td>
     * <td>Wait for the in-flight request of the same session to finish. Check <code>historyOwner</code> (cannot be switched) and duplicate commits.</td>
     * </tr>
     * <tr>
     * <td>429</td>
     * <td><code>QUOTA_EXCEED_ERROR</code></td>
     * <td>Throttling or quota limit triggered. Reduce the rate or concurrent requests, or check your quota.</td>
     * </tr>
     * <tr>
     * <td>429, 500, 504</td>
     * <td><code>SERVER_ERROR</code></td>
     * <td>The service is temporarily not active, processing failed, or a timeout occurred. Record <code>communication.requestId</code> and <code>x-acs-request-id</code>, confirm the status of the original request, rewind, and perform a backoff retry (if <code>Retry-After</code> is present, wait for the specified seconds).</td>
     * </tr>
     * </tbody></table>
     * <h2>Appendix A: Model inference parameters (<code>params</code>)</h2>
     * <p>Only <code>modelName</code> is required. Specify other parameters directly in <code>params</code> at the same level as <code>modelName</code>.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Parameter</th>
     * <th align="left">Type</th>
     * <th align="left">Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>modelName</code></td>
     * <td align="left">String</td>
     * <td align="left"><strong>Required</strong>. Select one activated model for each request. For Plus, specify <code>med_qwen4-vl-125</code>. For Flash, specify <code>qwen3-vl-32-fec7xzpvec</code>. The model name is case-sensitive and cannot contain leading or trailing whitespace. Do not specify <code>params.directAgent</code>.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>responseStreaming</code></td>
     * <td align="left">Boolean</td>
     * <td align="left">The response mode. <code>true</code> returns an SSE event stream, and <code>false</code> returns a complete JSON object. Explicit values take precedence. If omitted, you can select SSE by using the <code>Accept: text/event-stream</code> request header.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>outputAudio</code></td>
     * <td align="left">Boolean</td>
     * <td align="left">Specifies whether to read the response aloud. Accounts with audio output activated can pass <code>true</code> to request audio. If <code>false</code> is passed or this parameter is omitted, no audio is returned.</td>
     * </tr>
     * </tbody></table>
     * <h3>Optional generation parameters</h3>
     * <p>The following parameters take effect only for the current request. Recommended values are provided for debugging reference. For the first four parameters, pass JSON numbers. The server ignores values with type errors or out-of-bounds values on an item-by-item basis. For <code>reasoningEffort</code>, pass a string.</p>
     * <table>
     * <thead>
     * <tr>
     * <th align="left">Parameter</th>
     * <th align="left">Server-side range</th>
     * <th align="left">Recommended value</th>
     * <th align="left">Meaning and tuning impact</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td align="left"><code>temperature</code></td>
     * <td align="left">Finite number, ≥ 0</td>
     * <td align="left"><code>0.1</code></td>
     * <td align="left">Controls the randomness of sampling. A lower value favors high-probability candidates, but different responses may still be generated.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>topP</code></td>
     * <td align="left">(0, 1]</td>
     * <td align="left"><code>0.9</code></td>
     * <td align="left">Retains candidate tokens whose cumulative probability reaches the threshold, sorted by probability in descending order. Lowering the threshold narrows the candidate range.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>repetitionPenalty</code></td>
     * <td align="left">(0, 2]</td>
     * <td align="left"><code>1.02</code></td>
     * <td align="left">Adjusts the scores of appeared tokens proportionally. 1 means no penalty, and a value greater than 1 suppresses repetition. An excessively high value may affect the necessary reuse of medical terms.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>presencePenalty</code></td>
     * <td align="left">[-2, 2]</td>
     * <td align="left"><code>0.0</code></td>
     * <td align="left">Applies a fixed score adjustment to appeared tokens, which does not accumulate with the number of occurrences. A positive value encourages new content, a negative value encourages reuse, and 0 is neutral.</td>
     * </tr>
     * <tr>
     * <td align="left"><code>reasoningEffort</code></td>
     * <td align="left"><code>low</code>, <code>medium</code>, <code>xhigh</code></td>
     * <td align="left"><code>medium</code></td>
     * <td align="left">Controls the thinking intensity, which may affect the time consumed and generation length. Takes effect only when thinking is enabled for Flash. Passing this parameter alone does not enable thinking. <code>high</code> is an invalid value and is ignored by the server.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Performs inference using a specified medical model.</p>
     * 
     * @param request MedicalModelInferenceRequest
     * @return MedicalModelInferenceResponse
     */
    public MedicalModelInferenceResponse medicalModelInference(MedicalModelInferenceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.medicalModelInferenceWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <ul>
     * <li>This API operation is used to apply for the activation of Qwen Health service for the current Alibaba Cloud account (<strong>activated independently from the Internet-connected agent service</strong>).</li>
     * <li>Only Alibaba Cloud OpenAPI authentication (<code>qwenb2bmed:OpenService</code>) is required. It supports calls from the Alibaba Cloud account or authorized RAM users (<strong>STS temporary roles are not supported</strong>). The current version does not return additional service keys.</li>
     * <li>The request body can be left empty or set to <code>{}</code> (when passing <code>{}</code>, include <code>Content-Type: application/json</code>). Do not include query parameters or extra fields. <strong>Calling this API operation submits an activation application</strong>.</li>
     * <li>After activation takes effect: Call <code>MedicalAgentChat</code> for medical Q&amp;A or single-turn PDF health check report interpretation, and call <code>MedicalModelInference</code> to directly invoke authorized medical large language models.</li>
     * </ul>
     * <h2>Response status, progress check, and independent response examples</h2>
     * <blockquote>
     * <p>Note: Handle responses according to the following scenario examples. <code>orderId</code> and <code>spInstanceId</code> may be omitted depending on the status (<code>OPENING</code> does not necessarily include <code>spInstanceId</code>, and <code>ALREADY_OPENED</code> may only return <code>status</code>).</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Status value</th>
     * <th>Description and what to do next</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>OPENING</code></td>
     * <td>The activation application has been accepted and is being processed. The health product does not have an independent entitlement query API operation. After an acceptance record is generated, you can invoke this API operation again at intervals to check the progress (returns the original order if still processing, and returns <code>ALREADY_OPENED</code> after taking effect. Do not treat this as a side-effect-free query, and do not invoke the Internet-connected version <code>ManageAgentEntitlements</code>).</td>
     * </tr>
     * <tr>
     * <td><code>ACTIVE</code></td>
     * <td>The service is activated and takes effect.</td>
     * </tr>
     * <tr>
     * <td><code>ALREADY_OPENED</code></td>
     * <td>The current account has already completed the activation. No need to apply again.</td>
     * </tr>
     * <tr>
     * <td><code>ORDER_UNKNOWN</code></td>
     * <td>The order status is temporarily unknown. Verify the order or contact service support. Do not commit repeatedly in succession.</td>
     * </tr>
     * <tr>
     * <td><code>REJECTED</code></td>
     * <td>The activation application was not approved. Verify the account qualifications or contact service support.</td>
     * </tr>
     * <tr>
     * <td>Accepted response (HTTP <code>200</code>):</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * </blockquote>
     * <pre><code class="language-json">{&quot;status&quot;:&quot;OPENING&quot;,&quot;orderId&quot;:&quot;2000000000000001&quot;}
     * </code></pre>
     * <p>Activated response (HTTP <code>200</code>):</p>
     * <pre><code class="language-json">{&quot;status&quot;:&quot;ALREADY_OPENED&quot;}
     * </code></pre>
     * <p>Failed response (such as HTTP <code>400</code>. The associate ID field in the fault body is <code>error.request_id</code>. Judge by <code>error.code</code>. <code>message</code> is for illustration only):</p>
     * <pre><code class="language-json">{&quot;error&quot;:{&quot;code&quot;:&quot;INVALID_REQUEST&quot;,&quot;message&quot;:&quot;service activation failed&quot;,&quot;request_id&quot;:&quot;open-med-001&quot;}}
     * </code></pre>
     * <h2>Error codes</h2>
     * <p>For business failures, read <code>error.code</code> and <code>error.message</code>. For troubleshooting, keep <code>error.request_id</code> and the response header <code>x-acs-request-id</code>.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>HTTP status</th>
     * <th>Error code</th>
     * <th>Description and handling suggestions</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>400</td>
     * <td><code>INVALID_REQUEST</code></td>
     * <td>Keep the request body empty or <code>{}</code>. Do not pass extra fields, query parameters, or invalid JSON.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td><code>NANTIANMEN_ACCOUNT_UNVERIFIED</code></td>
     * <td>Account identity verification failed. Use the Alibaba Cloud account or an authorized RAM user (<strong>STS temporary roles are not supported</strong>), and ensure that you have the <code>qwenb2bmed:OpenService</code> permission.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>NANTIANMEN_ACCOUNT_ALREADY_BOUND</code></td>
     * <td>The current account already has an associated activation record. Contact service support for verification.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code></td>
     * <td>The order conflicts with the ownership of the current account. Provide the order ID and <code>x-acs-request-id</code> to contact service support.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>NANTIANMEN_ORDER_MISMATCH</code></td>
     * <td>The order information does not match. Keep the request ID and order ID to contact service support.</td>
     * </tr>
     * <tr>
     * <td>413</td>
     * <td><code>PAYLOAD_TOO_LARGE</code></td>
     * <td>The request body exceeds the size limit. Send an empty body or <code>{}</code>.</td>
     * </tr>
     * <tr>
     * <td>415</td>
     * <td><code>UNSUPPORTED_MEDIA_TYPE</code></td>
     * <td><code>Content-Type</code> must be <code>application/json</code>.</td>
     * </tr>
     * <tr>
     * <td>503</td>
     * <td><code>NANTIANMEN_ORDER_UNAVAILABLE</code></td>
     * <td>The order status cannot be confirmed temporarily. Check again later. Do not submit applications repeatedly in succession.</td>
     * </tr>
     * <tr>
     * <td>503</td>
     * <td><code>NANTIANMEN_OPEN_UNAVAILABLE</code></td>
     * <td>The activation service is temporarily unavailable or busy with concurrent requests. Try again later.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Submits an activation request for the Qwen Health service for the current Alibaba Cloud account.</p>
     * 
     * @param request OpenServiceRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return OpenServiceResponse
     */
    public OpenServiceResponse openServiceWithOptions(OpenServiceRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "OpenService"),
            new TeaPair("version", "2026-12-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/v1/api/medical/openService"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new OpenServiceResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <ul>
     * <li>This API operation is used to apply for the activation of Qwen Health service for the current Alibaba Cloud account (<strong>activated independently from the Internet-connected agent service</strong>).</li>
     * <li>Only Alibaba Cloud OpenAPI authentication (<code>qwenb2bmed:OpenService</code>) is required. It supports calls from the Alibaba Cloud account or authorized RAM users (<strong>STS temporary roles are not supported</strong>). The current version does not return additional service keys.</li>
     * <li>The request body can be left empty or set to <code>{}</code> (when passing <code>{}</code>, include <code>Content-Type: application/json</code>). Do not include query parameters or extra fields. <strong>Calling this API operation submits an activation application</strong>.</li>
     * <li>After activation takes effect: Call <code>MedicalAgentChat</code> for medical Q&amp;A or single-turn PDF health check report interpretation, and call <code>MedicalModelInference</code> to directly invoke authorized medical large language models.</li>
     * </ul>
     * <h2>Response status, progress check, and independent response examples</h2>
     * <blockquote>
     * <p>Note: Handle responses according to the following scenario examples. <code>orderId</code> and <code>spInstanceId</code> may be omitted depending on the status (<code>OPENING</code> does not necessarily include <code>spInstanceId</code>, and <code>ALREADY_OPENED</code> may only return <code>status</code>).</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Status value</th>
     * <th>Description and what to do next</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>OPENING</code></td>
     * <td>The activation application has been accepted and is being processed. The health product does not have an independent entitlement query API operation. After an acceptance record is generated, you can invoke this API operation again at intervals to check the progress (returns the original order if still processing, and returns <code>ALREADY_OPENED</code> after taking effect. Do not treat this as a side-effect-free query, and do not invoke the Internet-connected version <code>ManageAgentEntitlements</code>).</td>
     * </tr>
     * <tr>
     * <td><code>ACTIVE</code></td>
     * <td>The service is activated and takes effect.</td>
     * </tr>
     * <tr>
     * <td><code>ALREADY_OPENED</code></td>
     * <td>The current account has already completed the activation. No need to apply again.</td>
     * </tr>
     * <tr>
     * <td><code>ORDER_UNKNOWN</code></td>
     * <td>The order status is temporarily unknown. Verify the order or contact service support. Do not commit repeatedly in succession.</td>
     * </tr>
     * <tr>
     * <td><code>REJECTED</code></td>
     * <td>The activation application was not approved. Verify the account qualifications or contact service support.</td>
     * </tr>
     * <tr>
     * <td>Accepted response (HTTP <code>200</code>):</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * </blockquote>
     * <pre><code class="language-json">{&quot;status&quot;:&quot;OPENING&quot;,&quot;orderId&quot;:&quot;2000000000000001&quot;}
     * </code></pre>
     * <p>Activated response (HTTP <code>200</code>):</p>
     * <pre><code class="language-json">{&quot;status&quot;:&quot;ALREADY_OPENED&quot;}
     * </code></pre>
     * <p>Failed response (such as HTTP <code>400</code>. The associate ID field in the fault body is <code>error.request_id</code>. Judge by <code>error.code</code>. <code>message</code> is for illustration only):</p>
     * <pre><code class="language-json">{&quot;error&quot;:{&quot;code&quot;:&quot;INVALID_REQUEST&quot;,&quot;message&quot;:&quot;service activation failed&quot;,&quot;request_id&quot;:&quot;open-med-001&quot;}}
     * </code></pre>
     * <h2>Error codes</h2>
     * <p>For business failures, read <code>error.code</code> and <code>error.message</code>. For troubleshooting, keep <code>error.request_id</code> and the response header <code>x-acs-request-id</code>.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>HTTP status</th>
     * <th>Error code</th>
     * <th>Description and handling suggestions</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>400</td>
     * <td><code>INVALID_REQUEST</code></td>
     * <td>Keep the request body empty or <code>{}</code>. Do not pass extra fields, query parameters, or invalid JSON.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td><code>NANTIANMEN_ACCOUNT_UNVERIFIED</code></td>
     * <td>Account identity verification failed. Use the Alibaba Cloud account or an authorized RAM user (<strong>STS temporary roles are not supported</strong>), and ensure that you have the <code>qwenb2bmed:OpenService</code> permission.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>NANTIANMEN_ACCOUNT_ALREADY_BOUND</code></td>
     * <td>The current account already has an associated activation record. Contact service support for verification.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code></td>
     * <td>The order conflicts with the ownership of the current account. Provide the order ID and <code>x-acs-request-id</code> to contact service support.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>NANTIANMEN_ORDER_MISMATCH</code></td>
     * <td>The order information does not match. Keep the request ID and order ID to contact service support.</td>
     * </tr>
     * <tr>
     * <td>413</td>
     * <td><code>PAYLOAD_TOO_LARGE</code></td>
     * <td>The request body exceeds the size limit. Send an empty body or <code>{}</code>.</td>
     * </tr>
     * <tr>
     * <td>415</td>
     * <td><code>UNSUPPORTED_MEDIA_TYPE</code></td>
     * <td><code>Content-Type</code> must be <code>application/json</code>.</td>
     * </tr>
     * <tr>
     * <td>503</td>
     * <td><code>NANTIANMEN_ORDER_UNAVAILABLE</code></td>
     * <td>The order status cannot be confirmed temporarily. Check again later. Do not submit applications repeatedly in succession.</td>
     * </tr>
     * <tr>
     * <td>503</td>
     * <td><code>NANTIANMEN_OPEN_UNAVAILABLE</code></td>
     * <td>The activation service is temporarily unavailable or busy with concurrent requests. Try again later.</td>
     * </tr>
     * </tbody></table>
     * 
     * <b>summary</b> : 
     * <p>Submits an activation request for the Qwen Health service for the current Alibaba Cloud account.</p>
     * 
     * @param request OpenServiceRequest
     * @return OpenServiceResponse
     */
    public OpenServiceResponse openService(OpenServiceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.openServiceWithOptions(request, headers, runtime);
    }
}
