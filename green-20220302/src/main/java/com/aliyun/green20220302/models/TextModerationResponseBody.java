// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220302.models;

import com.aliyun.tea.*;

public class TextModerationResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>The moderation result data.</p>
     */
    @NameInMap("Data")
    public TextModerationResponseBodyData data;

    /**
     * <p>The response message of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAAA-BBBB-CCCCC-DDDD-EEEEEEEE****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static TextModerationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TextModerationResponseBody self = new TextModerationResponseBody();
        return TeaModel.build(map, self);
    }

    public TextModerationResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public TextModerationResponseBody setData(TextModerationResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TextModerationResponseBodyData getData() {
        return this.data;
    }

    public TextModerationResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public TextModerationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class TextModerationResponseBodyDataExtLlmContent extends TeaModel {
        /**
         * <p>The output content.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal. No risky content in the text</p>
         */
        @NameInMap("outputText")
        public String outputText;

        public static TextModerationResponseBodyDataExtLlmContent build(java.util.Map<String, ?> map) throws Exception {
            TextModerationResponseBodyDataExtLlmContent self = new TextModerationResponseBodyDataExtLlmContent();
            return TeaModel.build(map, self);
        }

        public TextModerationResponseBodyDataExtLlmContent setOutputText(String outputText) {
            this.outputText = outputText;
            return this;
        }
        public String getOutputText() {
            return this.outputText;
        }

    }

    public static class TextModerationResponseBodyDataExt extends TeaModel {
        /**
         * <p>The output content of the large language model.</p>
         */
        @NameInMap("llmContent")
        public TextModerationResponseBodyDataExtLlmContent llmContent;

        public static TextModerationResponseBodyDataExt build(java.util.Map<String, ?> map) throws Exception {
            TextModerationResponseBodyDataExt self = new TextModerationResponseBodyDataExt();
            return TeaModel.build(map, self);
        }

        public TextModerationResponseBodyDataExt setLlmContent(TextModerationResponseBodyDataExtLlmContent llmContent) {
            this.llmContent = llmContent;
            return this;
        }
        public TextModerationResponseBodyDataExtLlmContent getLlmContent() {
            return this.llmContent;
        }

    }

    public static class TextModerationResponseBodyData extends TeaModel {
        /**
         * <p>The account ID passed in the request parameters by the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("accountId")
        public String accountId;

        /**
         * <p>The data ID of the moderated object.</p>
         * <blockquote>
         * <p>If the dataId parameter is passed in the request parameters, the corresponding data ID is returned here.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>text1234</p>
         */
        @NameInMap("dataId")
        public String dataId;

        /**
         * <p>The label description.</p>
         * 
         * <strong>example:</strong>
         * <p>Suspected advertising content</p>
         */
        @NameInMap("descriptions")
        public String descriptions;

        /**
         * <p>The device ID passed in the request parameters by the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>device-demo-001</p>
         */
        @NameInMap("deviceId")
        public String deviceId;

        /**
         * <p>The auxiliary reference information for the text.</p>
         */
        @NameInMap("ext")
        public TextModerationResponseBodyDataExt ext;

        /**
         * <p>The labels. Multiple labels are separated by commas (,). Valid values:</p>
         * <ul>
         * <li>ad: advertising</li>
         * <li>profanity: abuse</li>
         * <li>contraband: contraband</li>
         * <li>sexual_content: pornography</li>
         * <li>violence: violence and terrorism</li>
         * <li>nonsense: spamming</li>
         * <li>spam: spam</li>
         * <li>negative_content: negative scenario</li>
         * <li>cyberbullying: cyberbullying</li>
         * <li>C_customized: custom library hit</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>porn</p>
         */
        @NameInMap("labels")
        public String labels;

        /**
         * <p>The ID of the manual moderation task.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxxx-xxxxx</p>
         */
        @NameInMap("manualTaskId")
        public String manualTaskId;

        /**
         * <p>The JSON string for cause location. The string contains the following fields:</p>
         * <ol>
         * <li>riskTips: the fine-grained labels</li>
         * <li>riskWords: the hit risk words</li>
         * <li>adNums: the hit advertising accounts</li>
         * <li>customizedWords: the hit custom words</li>
         * <li>customizedLibs: the names of the hit custom word libraries</li>
         * <li>riskLevel: the risk level, which is returned based on the risk level recommended by the system. Valid values:</li>
         * </ol>
         * <ul>
         * <li>high: high risk</li>
         * <li>medium: medium risk</li>
         * <li>low: low risk</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;riskLevel&quot;:&quot;high&quot;,&quot;riskTips&quot;:&quot;Pornography_Vulgar words&quot;,&quot;riskWords&quot;:&quot;Pornographic services&quot;}</p>
         */
        @NameInMap("reason")
        public String reason;

        public static TextModerationResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TextModerationResponseBodyData self = new TextModerationResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TextModerationResponseBodyData setAccountId(String accountId) {
            this.accountId = accountId;
            return this;
        }
        public String getAccountId() {
            return this.accountId;
        }

        public TextModerationResponseBodyData setDataId(String dataId) {
            this.dataId = dataId;
            return this;
        }
        public String getDataId() {
            return this.dataId;
        }

        public TextModerationResponseBodyData setDescriptions(String descriptions) {
            this.descriptions = descriptions;
            return this;
        }
        public String getDescriptions() {
            return this.descriptions;
        }

        public TextModerationResponseBodyData setDeviceId(String deviceId) {
            this.deviceId = deviceId;
            return this;
        }
        public String getDeviceId() {
            return this.deviceId;
        }

        public TextModerationResponseBodyData setExt(TextModerationResponseBodyDataExt ext) {
            this.ext = ext;
            return this;
        }
        public TextModerationResponseBodyDataExt getExt() {
            return this.ext;
        }

        public TextModerationResponseBodyData setLabels(String labels) {
            this.labels = labels;
            return this;
        }
        public String getLabels() {
            return this.labels;
        }

        public TextModerationResponseBodyData setManualTaskId(String manualTaskId) {
            this.manualTaskId = manualTaskId;
            return this;
        }
        public String getManualTaskId() {
            return this.manualTaskId;
        }

        public TextModerationResponseBodyData setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

    }

}
