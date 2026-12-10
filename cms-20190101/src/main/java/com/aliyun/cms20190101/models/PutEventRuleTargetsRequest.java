// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class PutEventRuleTargetsRequest extends TeaModel {
    /**
     * <p>The alert contact group notification method.</p>
     */
    @NameInMap("ContactParameters")
    public java.util.List<PutEventRuleTargetsRequestContactParameters> contactParameters;

    /**
     * <p>The Function Compute notification method.</p>
     */
    @NameInMap("FcParameters")
    public java.util.List<PutEventRuleTargetsRequestFcParameters> fcParameters;

    /**
     * <p>The Simple Message Queue (formerly MNS) notification method.</p>
     */
    @NameInMap("MnsParameters")
    public java.util.List<PutEventRuleTargetsRequestMnsParameters> mnsParameters;

    /**
     * <p>The list of API callback notification parameters.</p>
     */
    @NameInMap("OpenApiParameters")
    public java.util.List<PutEventRuleTargetsRequestOpenApiParameters> openApiParameters;

    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The name of the alert rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testEventRule</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    /**
     * <p>The Simple Log Service (SLS) notification method.</p>
     */
    @NameInMap("SlsParameters")
    public java.util.List<PutEventRuleTargetsRequestSlsParameters> slsParameters;

    /**
     * <p>The webhook URL notification method.</p>
     */
    @NameInMap("WebhookParameters")
    public java.util.List<PutEventRuleTargetsRequestWebhookParameters> webhookParameters;

    public static PutEventRuleTargetsRequest build(java.util.Map<String, ?> map) throws Exception {
        PutEventRuleTargetsRequest self = new PutEventRuleTargetsRequest();
        return TeaModel.build(map, self);
    }

    public PutEventRuleTargetsRequest setContactParameters(java.util.List<PutEventRuleTargetsRequestContactParameters> contactParameters) {
        this.contactParameters = contactParameters;
        return this;
    }
    public java.util.List<PutEventRuleTargetsRequestContactParameters> getContactParameters() {
        return this.contactParameters;
    }

    public PutEventRuleTargetsRequest setFcParameters(java.util.List<PutEventRuleTargetsRequestFcParameters> fcParameters) {
        this.fcParameters = fcParameters;
        return this;
    }
    public java.util.List<PutEventRuleTargetsRequestFcParameters> getFcParameters() {
        return this.fcParameters;
    }

    public PutEventRuleTargetsRequest setMnsParameters(java.util.List<PutEventRuleTargetsRequestMnsParameters> mnsParameters) {
        this.mnsParameters = mnsParameters;
        return this;
    }
    public java.util.List<PutEventRuleTargetsRequestMnsParameters> getMnsParameters() {
        return this.mnsParameters;
    }

    public PutEventRuleTargetsRequest setOpenApiParameters(java.util.List<PutEventRuleTargetsRequestOpenApiParameters> openApiParameters) {
        this.openApiParameters = openApiParameters;
        return this;
    }
    public java.util.List<PutEventRuleTargetsRequestOpenApiParameters> getOpenApiParameters() {
        return this.openApiParameters;
    }

    public PutEventRuleTargetsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public PutEventRuleTargetsRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public PutEventRuleTargetsRequest setSlsParameters(java.util.List<PutEventRuleTargetsRequestSlsParameters> slsParameters) {
        this.slsParameters = slsParameters;
        return this;
    }
    public java.util.List<PutEventRuleTargetsRequestSlsParameters> getSlsParameters() {
        return this.slsParameters;
    }

    public PutEventRuleTargetsRequest setWebhookParameters(java.util.List<PutEventRuleTargetsRequestWebhookParameters> webhookParameters) {
        this.webhookParameters = webhookParameters;
        return this;
    }
    public java.util.List<PutEventRuleTargetsRequestWebhookParameters> getWebhookParameters() {
        return this.webhookParameters;
    }

    public static class PutEventRuleTargetsRequestContactParameters extends TeaModel {
        /**
         * <p>The name of the alert contact group. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>Default alert contact group</p>
         */
        @NameInMap("ContactGroupName")
        public String contactGroupName;

        /**
         * <p>The unique identifier of the notification target for the rule. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The alert notification level. Valid values of N: 1 to 5. Valid values:</p>
         * <p>&lt;props=&quot;china&quot;&gt;- 2: phone call, text message, DingTalk, and email</p>
         * <p>&lt;props=&quot;china&quot;&gt;- 3: text message, DingTalk, and email</p>
         * <p>&lt;props=&quot;china&quot;&gt;- 4: DingTalk and email</p>
         * <p>&lt;props=&quot;intl&quot;&gt;4: DingTalk and email</p>
         * <p>&lt;props=&quot;partner&quot;&gt;4: DingTalk and email</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("Level")
        public String level;

        public static PutEventRuleTargetsRequestContactParameters build(java.util.Map<String, ?> map) throws Exception {
            PutEventRuleTargetsRequestContactParameters self = new PutEventRuleTargetsRequestContactParameters();
            return TeaModel.build(map, self);
        }

        public PutEventRuleTargetsRequestContactParameters setContactGroupName(String contactGroupName) {
            this.contactGroupName = contactGroupName;
            return this;
        }
        public String getContactGroupName() {
            return this.contactGroupName;
        }

        public PutEventRuleTargetsRequestContactParameters setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public PutEventRuleTargetsRequestContactParameters setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

    }

    public static class PutEventRuleTargetsRequestFcParameters extends TeaModel {
        /**
         * <p>The name of the function. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>fc-test</p>
         */
        @NameInMap("FunctionName")
        public String functionName;

        /**
         * <p>The unique identifier of the notification target for the rule. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The region where the Function Compute service resides. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The service name of the Function Compute service. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>fc-test</p>
         */
        @NameInMap("ServiceName")
        public String serviceName;

        public static PutEventRuleTargetsRequestFcParameters build(java.util.Map<String, ?> map) throws Exception {
            PutEventRuleTargetsRequestFcParameters self = new PutEventRuleTargetsRequestFcParameters();
            return TeaModel.build(map, self);
        }

        public PutEventRuleTargetsRequestFcParameters setFunctionName(String functionName) {
            this.functionName = functionName;
            return this;
        }
        public String getFunctionName() {
            return this.functionName;
        }

        public PutEventRuleTargetsRequestFcParameters setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public PutEventRuleTargetsRequestFcParameters setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public PutEventRuleTargetsRequestFcParameters setServiceName(String serviceName) {
            this.serviceName = serviceName;
            return this;
        }
        public String getServiceName() {
            return this.serviceName;
        }

    }

    public static class PutEventRuleTargetsRequestMnsParameters extends TeaModel {
        /**
         * <p>The unique identifier of the notification target for the rule. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The name of the queue. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>queue1</p>
         */
        @NameInMap("Queue")
        public String queue;

        /**
         * <p>The region where Simple Message Queue (formerly MNS) resides. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The topic of Simple Message Queue (formerly MNS).</p>
         * 
         * <strong>example:</strong>
         * <p>topic_sample</p>
         */
        @NameInMap("Topic")
        public String topic;

        public static PutEventRuleTargetsRequestMnsParameters build(java.util.Map<String, ?> map) throws Exception {
            PutEventRuleTargetsRequestMnsParameters self = new PutEventRuleTargetsRequestMnsParameters();
            return TeaModel.build(map, self);
        }

        public PutEventRuleTargetsRequestMnsParameters setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public PutEventRuleTargetsRequestMnsParameters setQueue(String queue) {
            this.queue = queue;
            return this;
        }
        public String getQueue() {
            return this.queue;
        }

        public PutEventRuleTargetsRequestMnsParameters setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public PutEventRuleTargetsRequestMnsParameters setTopic(String topic) {
            this.topic = topic;
            return this;
        }
        public String getTopic() {
            return this.topic;
        }

    }

    public static class PutEventRuleTargetsRequestOpenApiParameters extends TeaModel {
        /**
         * <p>The name of the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>PutLogs</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>The ARN of the resource. Valid values of N: 1 to 5.
         * Format: <code>arn:acs:${Service}:${Region}:${Account}:${ResourceType}/${ResourceId}</code>. The fields are described as follows:</p>
         * <ul>
         * <li>Service: the Alibaba Cloud service.</li>
         * <li>Region: the region ID.</li>
         * <li>Account: the Alibaba Cloud account ID.</li>
         * <li>ResourceType: the resource type.</li>
         * <li>ResourceId: the resource ID.</li>
         * </ul>
         */
        @NameInMap("Arn")
        public String arn;

        /**
         * <p>The unique identifier of the API callback notification method.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The JSON-formatted parameters for the alert callback.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;customField1&quot;:&quot;value1&quot;,&quot;customField2&quot;:&quot;$.name&quot;}</p>
         */
        @NameInMap("JsonParams")
        public String jsonParams;

        /**
         * <p>The ID of the Alibaba Cloud service corresponding to the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>log</p>
         */
        @NameInMap("Product")
        public String product;

        /**
         * <p>The region where the resource resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The name of the role.</p>
         * 
         * <strong>example:</strong>
         * <p>MyRole</p>
         */
        @NameInMap("Role")
        public String role;

        /**
         * <p>The version of the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>2019-01-01</p>
         */
        @NameInMap("Version")
        public String version;

        public static PutEventRuleTargetsRequestOpenApiParameters build(java.util.Map<String, ?> map) throws Exception {
            PutEventRuleTargetsRequestOpenApiParameters self = new PutEventRuleTargetsRequestOpenApiParameters();
            return TeaModel.build(map, self);
        }

        public PutEventRuleTargetsRequestOpenApiParameters setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public PutEventRuleTargetsRequestOpenApiParameters setArn(String arn) {
            this.arn = arn;
            return this;
        }
        public String getArn() {
            return this.arn;
        }

        public PutEventRuleTargetsRequestOpenApiParameters setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public PutEventRuleTargetsRequestOpenApiParameters setJsonParams(String jsonParams) {
            this.jsonParams = jsonParams;
            return this;
        }
        public String getJsonParams() {
            return this.jsonParams;
        }

        public PutEventRuleTargetsRequestOpenApiParameters setProduct(String product) {
            this.product = product;
            return this;
        }
        public String getProduct() {
            return this.product;
        }

        public PutEventRuleTargetsRequestOpenApiParameters setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public PutEventRuleTargetsRequestOpenApiParameters setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public PutEventRuleTargetsRequestOpenApiParameters setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class PutEventRuleTargetsRequestSlsParameters extends TeaModel {
        /**
         * <p>The unique identifier of the notification target for the rule. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The Logstore of Simple Log Service. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>testlogstore</p>
         */
        @NameInMap("LogStore")
        public String logStore;

        /**
         * <p>The project of Simple Log Service. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>testproject</p>
         */
        @NameInMap("Project")
        public String project;

        /**
         * <p>The region where Simple Log Service resides. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        public static PutEventRuleTargetsRequestSlsParameters build(java.util.Map<String, ?> map) throws Exception {
            PutEventRuleTargetsRequestSlsParameters self = new PutEventRuleTargetsRequestSlsParameters();
            return TeaModel.build(map, self);
        }

        public PutEventRuleTargetsRequestSlsParameters setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public PutEventRuleTargetsRequestSlsParameters setLogStore(String logStore) {
            this.logStore = logStore;
            return this;
        }
        public String getLogStore() {
            return this.logStore;
        }

        public PutEventRuleTargetsRequestSlsParameters setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public PutEventRuleTargetsRequestSlsParameters setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

    }

    public static class PutEventRuleTargetsRequestWebhookParameters extends TeaModel {
        /**
         * <p>The unique identifier of the notification target for the rule. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The HTTP request method for the webhook. Valid values of N: 1 to 5.</p>
         * <p>Only GET and POST are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>GET</p>
         */
        @NameInMap("Method")
        public String method;

        /**
         * <p>The name of the protocol. Valid values of N: 1 to 5. Valid values:</p>
         * <ul>
         * <li>http</li>
         * <li>telnet</li>
         * <li>ping</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>http</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        /**
         * <p>The webhook URL. Valid values of N: 1 to 5.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyun.com">http://www.aliyun.com</a></p>
         */
        @NameInMap("Url")
        public String url;

        public static PutEventRuleTargetsRequestWebhookParameters build(java.util.Map<String, ?> map) throws Exception {
            PutEventRuleTargetsRequestWebhookParameters self = new PutEventRuleTargetsRequestWebhookParameters();
            return TeaModel.build(map, self);
        }

        public PutEventRuleTargetsRequestWebhookParameters setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public PutEventRuleTargetsRequestWebhookParameters setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public PutEventRuleTargetsRequestWebhookParameters setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public PutEventRuleTargetsRequestWebhookParameters setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

}
